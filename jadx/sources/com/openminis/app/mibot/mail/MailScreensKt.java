package com.openminis.app.mibot.mail;

import android.app.KeyguardManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.mibot.plugins.DshToolPolicy;
import com.openminis.app.mibot.plugins.PluginCategories;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: MailScreens.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010\u0005\u001a\u001e\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0000\u001a \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0002\u001a\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010\u0015\u001a#\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0003¢\u0006\u0002\u0010\u0019\u001a/\u0010\u001a\u001a\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u001dH\u0007¢\u0006\u0002\u0010\u001e\u001a+\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010 \u001a\u00020!2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0003¢\u0006\u0002\u0010\"\u001a\r\u0010#\u001a\u00020\fH\u0003¢\u0006\u0002\u0010$\u001a#\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0007¢\u0006\u0002\u0010\u0019¨\u0006'²\u0006\u0010\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\u0010\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u008a\u0084\u0002²\u0006\u0010\u00103\u001a\b\u0012\u0004\u0012\u0002040)X\u008a\u008e\u0002²\u0006\f\u00105\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020!X\u008a\u008e\u0002²\u0006\u0018\u00107\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020/X\u008a\u008e\u0002"}, d2 = {"fmt", "", "kotlin.jvm.PlatformType", "t", "", "(J)Ljava/lang/String;", "probeChip", "Lkotlin/Pair;", "Lcom/openminis/app/mibot/design/ChipKind;", "r", "Lcom/openminis/app/mibot/mail/ProbeResult;", "copy", "", "ctx", "Landroid/content/Context;", "label", "v", "Mono", "text", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SmallLink", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MailLedgerScreen", "onBack", "onOpen", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "StatusChipButton", "on", "", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ProviderConfig", "(Landroidx/compose/runtime/Composer;I)V", "MailBoxScreen", "id", "app_githubDebug", "boxes", "", "Lcom/openminis/app/mibot/mail/Mailbox;", "tab", "busy", "keep", "hours", "", "cliIn", "cliOut", AbstractCircuitBreaker.PROPERTY_NAME, "msgs", "Lcom/openminis/app/mibot/mail/MailMessage;", NotificationCompat.CATEGORY_ERROR, "revealed", "opened", "to", "subject", ChatSearchUnits.BODY, "tick"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MailScreensKt {

    /* JADX INFO: compiled from: MailScreens.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProbeStatus.values().length];
            try {
                iArr[ProbeStatus.OK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProbeStatus.TOKEN_EXPIRED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProbeStatus.RATE_LIMITED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ProbeStatus.NEEDS_CONFIG.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MailBoxScreen$lambda$66(String str, Function0 function0, int i, Composer composer, int i2) throws Throwable {
        MailBoxScreen(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MailLedgerScreen$lambda$26(Function0 function0, Function1 function1, int i, Composer composer, int i2) throws Throwable {
        MailLedgerScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Mono$lambda$0(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Mono(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderConfig$lambda$33(int i, Composer composer, int i2) {
        ProviderConfig(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderConfig$lambda$35(int i, Composer composer, int i2) {
        ProviderConfig(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmallLink$lambda$1(String str, Function0 function0, int i, Composer composer, int i2) {
        SmallLink(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusChipButton$lambda$27(String str, boolean z, Function0 function0, int i, Composer composer, int i2) {
        StatusChipButton(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fmt(long t) {
        return t <= 0 ? "—" : new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(new Date(t));
    }

    public static final Pair<String, ChipKind> probeChip(ProbeResult r) {
        ProbeStatus status = r != null ? r.getStatus() : null;
        switch (status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
            case -1:
                return TuplesKt.to("未探测", ChipKind.NEUTRAL);
            case 0:
            default:
                return TuplesKt.to(r.getStatus().getZh(), ChipKind.ERR);
            case 1:
                return TuplesKt.to("正常 · " + r.getMs() + "ms", ChipKind.OK);
            case 2:
            case 3:
            case 4:
                return TuplesKt.to(r.getStatus().getZh(), ChipKind.WARN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copy(Context ctx, String label, String v) {
        Object systemService = ctx.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(label, v));
        Toast.makeText(ctx, "已复制" + label, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mono(final String text, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1217418935);
        ComposerKt.sourceInformation($composer3, "C(Mono)P(1)90@4098L11,90@3971L149:MailScreens.kt#7bfk9c");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            Modifier modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1217418935, $dirty2, -1, "com.openminis.app.mibot.mail.Mono (MailScreens.kt:89)");
            }
            $composer2 = $composer3;
            Modifier modifier4 = modifier3;
            TextKt.m3225Text4IGK_g(text, modifier4, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(15), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 3072 | ($dirty2 & 112), 6, 129968);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.mail.MailScreensKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MailScreensKt.Mono$lambda$0(text, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmallLink(final String text, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-48480306);
        ComposerKt.sourceInformation($composer3, "C(SmallLink)P(1)95@4291L8,95@4199L226:MailScreens.kt#7bfk9c");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-48480306, $dirty2, -1, "com.openminis.app.mibot.mail.SmallLink (MailScreens.kt:94)");
            }
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(4)), MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 199680, 0, 131024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.mail.MailScreensKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MailScreensKt.SmallLink$lambda$1(text, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x02fd  */
    public static final void MailLedgerScreen(final Function0<Unit> onBack, Function1<? super String, Unit> onOpen, Composer $composer, final int $changed) throws Throwable {
        Composer $composer2;
        final Function1<? super String, Unit> function1;
        boolean z;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Composer $composer3 = $composer.startRestartGroup(2077047571);
        ComposerKt.sourceInformation($composer3, "C(MailLedgerScreen)101@4625L7,102@4649L24,103@4691L32,103@4724L16,104@4756L58,105@4831L42,106@4890L55,107@4963L53,108@5034L66,109@5118L65,110@5202L31,121@5751L237,121@5730L258,132@6267L5576,132@6220L5623:MailScreens.kt#7bfk9c");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onOpen) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            function1 = onOpen;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2077047571, $dirty2, -1, "com.openminis.app.mibot.mail.MailLedgerScreen (MailScreens.kt:100)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-842191478);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = MailCore.INSTANCE.boxes(ctx);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            State boxes$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv, null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-842189372);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                String pendingTab = MailRoutes.INSTANCE.getPendingTab();
                if (pendingTab == null) {
                    pendingTab = PluginCategories.ALL;
                }
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(pendingTab, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState tab$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-842186988);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState busy$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-842185087);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(MailKeepAlive.INSTANCE.enabled(ctx)), null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState keep$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-842182753);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(MailKeepAlive.INSTANCE.hours(ctx)), null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState hours$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-842180468);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateListOf();
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            SnapshotStateList probes = (SnapshotStateList) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-842177781);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                String pendingCli = MailRoutes.INSTANCE.getPendingCli();
                if (pendingCli == null) {
                    pendingCli = Routes.PROVIDER_LIST;
                }
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(pendingCli, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            MutableState cliIn$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-842175127);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            MutableState cliOut$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-842157353);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(scope) | $composer3.changedInstance(ctx);
            Object value$iv9 = $composer3.rememberedValue();
            if (invalid$iv || value$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = new MailScreensKt$MailLedgerScreen$1$1(probes, ctx, scope, cliIn$delegate, cliOut$delegate, null);
                $composer3.updateRememberedValue(value$iv9);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv9, $composer3, 6);
            Iterable $this$filter$iv = MailLedgerScreen$lambda$3(boxes$delegate);
            int $i$f$filter = 0;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Mailbox b = (Mailbox) element$iv$iv;
                Iterable $this$filter$iv2 = $this$filter$iv;
                MailProvider p = MailProviders.INSTANCE.get(ctx, b.getProvider());
                String strMailLedgerScreen$lambda$5 = MailLedgerScreen$lambda$5(tab$delegate);
                int $i$f$filter2 = $i$f$filter;
                if (!Intrinsics.areEqual(strMailLedgerScreen$lambda$5, "AI 邮箱")) {
                    if (Intrinsics.areEqual(strMailLedgerScreen$lambda$5, "临时邮箱")) {
                        if (p != null && p.getCanSend()) {
                            z = false;
                        }
                    }
                    z = true;
                } else if (p == null || !p.getCanSend()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = $this$filter$iv2;
                $i$f$filter = $i$f$filter2;
            }
            Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
            List shown = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Mailbox it = (Mailbox) t2;
                    Mailbox it2 = (Mailbox) t;
                    return ComparisonsKt.compareValues(Long.valueOf(it.getCreatedAt()), Long.valueOf(it2.getCreatedAt()));
                }
            });
            $composer2 = $composer3;
            function1 = onOpen;
            MibotUiKt.m9842MibotScaffoldWHejsw("邮箱台账", onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1317375086, true, new C16192(shown, probes, tab$delegate, scope, ctx, busy$delegate, onOpen, hours$delegate, keep$delegate, cliIn$delegate, cliOut$delegate), $composer3, 54), $composer3, (($dirty2 << 3) & 112) | 196614, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.mail.MailScreensKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MailScreensKt.MailLedgerScreen$lambda$26(onBack, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<Mailbox> MailLedgerScreen$lambda$3(State<? extends List<Mailbox>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MailLedgerScreen$lambda$5(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MailLedgerScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MailLedgerScreen$lambda$8(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MailLedgerScreen$lambda$9(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MailLedgerScreen$lambda$11(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MailLedgerScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MailLedgerScreen$lambda$14(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MailLedgerScreen$lambda$15(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MailLedgerScreen$lambda$18(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MailLedgerScreen$lambda$19(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MailLedgerScreen$lambda$21(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MailLedgerScreen$runCli(CoroutineScope scope, MutableState<String> mutableState, MutableState<String> mutableState2, Context ctx, String cmd) {
        mutableState.setValue(cmd);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new MailScreensKt$MailLedgerScreen$runCli$1(cmd, mutableState2, ctx, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MailScreens.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C16192 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $busy$delegate;
        final /* synthetic */ MutableState<String> $cliIn$delegate;
        final /* synthetic */ MutableState<String> $cliOut$delegate;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ MutableState<Integer> $hours$delegate;
        final /* synthetic */ MutableState<Boolean> $keep$delegate;
        final /* synthetic */ Function1<String, Unit> $onOpen;
        final /* synthetic */ SnapshotStateList<Pair<MailProvider, ProbeResult>> $probes;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ List<Mailbox> $shown;
        final /* synthetic */ MutableState<String> $tab$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C16192(List<Mailbox> list, SnapshotStateList<Pair<MailProvider, ProbeResult>> snapshotStateList, MutableState<String> mutableState, CoroutineScope coroutineScope, Context context, MutableState<String> mutableState2, Function1<? super String, Unit> function1, MutableState<Integer> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6) {
            this.$shown = list;
            this.$probes = snapshotStateList;
            this.$tab$delegate = mutableState;
            this.$scope = coroutineScope;
            this.$ctx = context;
            this.$busy$delegate = mutableState2;
            this.$onOpen = function1;
            this.$hours$delegate = mutableState3;
            this.$keep$delegate = mutableState4;
            this.$cliIn$delegate = mutableState5;
            this.$cliOut$delegate = mutableState6;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $tab$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MailScreensKt.MailLedgerScreen$lambda$6($tab$delegate, it);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotScaffold, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            int i;
            Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
            ComposerKt.sourceInformation($composer, "C133@6330L12,133@6277L65,134@6351L825,145@7185L40,146@7244L1569,146@7234L1579,167@8823L24,168@8929L916,168@8856L989,184@9855L85,185@9959L818,185@9949L828,198@10786L16,200@10812L48,201@10911L790,201@10869L832,212@11710L127:MailScreens.kt#7bfk9c");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1317375086, $changed, -1, "com.openminis.app.mibot.mail.MailLedgerScreen.<anonymous> (MailScreens.kt:133)");
            }
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{PluginCategories.ALL, "AI 邮箱", "临时邮箱"});
            String strMailLedgerScreen$lambda$5 = MailScreensKt.MailLedgerScreen$lambda$5(this.$tab$delegate);
            $composer.startReplaceGroup(1419312469);
            ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
            final MutableState<String> mutableState = this.$tab$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MailScreensKt.C16192.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotFilterChips(listListOf, strMailLedgerScreen$lambda$5, (Function1) it$iv, $composer, 390);
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(6));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            final CoroutineScope coroutineScope = this.$scope;
            final Context context = this.$ctx;
            final MutableState<String> mutableState2 = this.$busy$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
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
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((54 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u246 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 287146200, "C135@6610L269,135@6491L389,141@7026L139,141@6893L273:MailScreens.kt#7bfk9c");
            String str = Intrinsics.areEqual(MailScreensKt.MailLedgerScreen$lambda$8(mutableState2), "new") ? "建箱中…" : "新建临时邮箱";
            boolean z = MailScreensKt.MailLedgerScreen$lambda$8(mutableState2) == null;
            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer.startReplaceGroup(-1653301803);
            ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MailScreensKt.C16192.invoke$lambda$6$lambda$3$lambda$2(coroutineScope, mutableState2, context);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv2;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(str, (Function0) value$iv, modifierWeight$default, z, false, false, $composer, 0, 48);
            String str2 = Intrinsics.areEqual(MailScreensKt.MailLedgerScreen$lambda$8(mutableState2), "probe") ? "探测中…" : "全部探测";
            boolean z2 = MailScreensKt.MailLedgerScreen$lambda$8(mutableState2) == null;
            Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer.startReplaceGroup(-1653288621);
            ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context);
            Object value$iv3 = $composer.rememberedValue();
            if (invalid$iv2 || value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MailScreensKt.C16192.invoke$lambda$6$lambda$5$lambda$4(coroutineScope, mutableState2, context);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(str2, (Function0) value$iv3, modifierWeight$default2, z2, true, false, $composer, CpioConstants.C_ISBLK, 32);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            MibotUiKt.MibotSectionHeader("邮箱 · " + this.$shown.size(), null, null, $composer, 0, 6);
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(654480143, true, new AnonymousClass3(this.$shown, this.$ctx, this.$onOpen), $composer, 54), $composer, 3072, 7);
            MibotUiKt.MibotSectionHeader("保活", null, null, $composer, 6, 6);
            MibotUiKt.MibotCard(null, null, PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10)), ComposableLambdaKt.rememberComposableLambda(-1350382330, true, new AnonymousClass4(this.$ctx, this.$hours$delegate, this.$keep$delegate), $composer, 54), $composer, 3456, 3);
            Iterable $this$count$iv = this.$probes;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                i = 0;
            } else {
                int count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    if ((((Pair) element$iv).getSecond().getStatus() == ProbeStatus.OK) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i = count$iv;
            }
            MibotUiKt.MibotSectionHeader("平台 · " + i + " 个在线", null, null, $composer, 0, 6);
            final SnapshotStateList<Pair<MailProvider, ProbeResult>> snapshotStateList = this.$probes;
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(1130792263, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.mail.MailScreensKt.MailLedgerScreen.2.6
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MibotCard, Composer $composer2, int $changed2) {
                    Function0<ComposeUiNode> function1;
                    Function0<ComposeUiNode> function2;
                    Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                    ComposerKt.sourceInformation($composer2, "C*188@10075L608:MailScreens.kt#7bfk9c");
                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1130792263, $changed2, -1, "com.openminis.app.mibot.mail.MailLedgerScreen.<anonymous>.<anonymous> (MailScreens.kt:186)");
                        }
                        Iterable $this$forEachIndexed$iv = snapshotStateList;
                        SnapshotStateList<Pair<MailProvider, ProbeResult>> snapshotStateList2 = snapshotStateList;
                        int $i$f$forEachIndexed = 0;
                        int index$iv = 0;
                        Iterator<Pair<MailProvider, ProbeResult>> it = $this$forEachIndexed$iv.iterator();
                        while (it.hasNext()) {
                            Object item$iv = it.next();
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Pair<MailProvider, ProbeResult> pair = (Pair) item$iv;
                            MailProvider p = pair.component1();
                            ProbeResult r = pair.component2();
                            Pair<String, ChipKind> pairProbeChip = MailScreensKt.probeChip(r);
                            String label = pairProbeChip.component1();
                            ChipKind kind = pairProbeChip.component2();
                            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(8));
                            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv2 = (390 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                            Iterator<Pair<MailProvider, ProbeResult>> it2 = it;
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
                            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i5 = ((390 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u243_u24lambda_u242 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1046274721, "C189@10219L402,193@10642L23:MailScreens.kt#7bfk9c");
                            Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u243_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv3 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            int i6 = index$iv;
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
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i8 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1048471816, "C190@10375L11,190@10273L124,191@10522L11,191@10422L177:MailScreens.kt#7bfk9c");
                            TextKt.m3225Text4IGK_g(p.getName() + (p.getCanSend() ? " · 可发信" : " · 仅收件"), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                            String detail = r.getDetail();
                            if (StringsKt.isBlank(detail)) {
                                String verified = p.getVerified();
                                if (verified == null) {
                                    verified = "";
                                }
                                detail = verified;
                            }
                            TextKt.m3225Text4IGK_g(detail, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120818);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            MibotUiKt.StatusChip(label, kind, $composer2, 0);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.startReplaceGroup(-1653171139);
                            ComposerKt.sourceInformation($composer2, "195@10726L27");
                            if (i6 < CollectionsKt.getLastIndex(snapshotStateList2)) {
                                MibotControlsKt.m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(14), $composer2, 6, 0);
                            }
                            $composer2.endReplaceGroup();
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                            it = it2;
                            index$iv = index$iv2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 3072, 7);
            MailScreensKt.ProviderConfig($composer, 0);
            MibotUiKt.MibotSectionHeader("命令行（与沙箱里的 mibot-mail 同一实现）", null, null, $composer, 6, 6);
            MibotUiKt.MibotCard(null, null, PaddingKt.m828PaddingValues0680j_4(Dp.m7946constructorimpl(12)), ComposableLambdaKt.rememberComposableLambda(-683000440, true, new AnonymousClass7(this.$scope, this.$ctx, this.$cliIn$delegate, this.$cliOut$delegate), $composer, 54), $composer, 3456, 3);
            MibotUiKt.MibotFootnote("临时邮箱平台只能收信；公开收件箱（Maildrop / Inboxes / TempMail.plus）任何人都能读，别用于重要账号。有的服务会拒绝一次性邮箱域名，Omega 会如实告诉你。不解验证码，不接短信接码平台。", $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$3$lambda$2(CoroutineScope $scope, MutableState $busy$delegate, Context $ctx) {
            MailScreensKt.MailLedgerScreen$lambda$9($busy$delegate, "new");
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MailScreensKt$MailLedgerScreen$2$2$1$1$1($ctx, $busy$delegate, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(CoroutineScope $scope, MutableState $busy$delegate, Context $ctx) {
            MailScreensKt.MailLedgerScreen$lambda$9($busy$delegate, "probe");
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MailScreensKt$MailLedgerScreen$2$2$2$1$1($ctx, $busy$delegate, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: MailScreens.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $ctx;
            final /* synthetic */ Function1<String, Unit> $onOpen;
            final /* synthetic */ List<Mailbox> $shown;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass3(List<Mailbox> list, Context context, Function1<? super String, Unit> function1) {
                this.$shown = list;
                this.$ctx = context;
                this.$onOpen = function1;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                Function0<ComposeUiNode> function1;
                String provider;
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C*152@7696L16,152@7658L1062:MailScreens.kt#7bfk9c");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(654480143, $changed, -1, "com.openminis.app.mibot.mail.MailLedgerScreen.<anonymous>.<anonymous> (MailScreens.kt:147)");
                }
                $composer.startReplaceGroup(-1653281110);
                ComposerKt.sourceInformation($composer, "148@7419L11,147@7279L205");
                if (this.$shown.isEmpty()) {
                    TextKt.m3225Text4IGK_g("还没有邮箱。新建一个临时邮箱，或在「平台」里配置 AgentMail / 自建 Worker 后创建可发信的 AI 邮箱。", PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3126, 0, 131056);
                }
                $composer.endReplaceGroup();
                Iterable $this$forEachIndexed$iv = this.$shown;
                final Context context = this.$ctx;
                final Function1<String, Unit> function2 = this.$onOpen;
                List<Mailbox> list = this.$shown;
                int $i$f$forEachIndexed = 0;
                int index$iv = 0;
                Iterator it = $this$forEachIndexed$iv.iterator();
                while (it.hasNext()) {
                    Object item$iv = it.next();
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final Mailbox b = (Mailbox) item$iv;
                    MailProvider p = MailProviders.INSTANCE.get(context, b.getProvider());
                    Pair<String, ChipKind> pairProbeChip = MailScreensKt.probeChip(b.getProbe());
                    String label = pairProbeChip.component1();
                    ChipKind kind = pairProbeChip.component2();
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer.startReplaceGroup(1073142423);
                    ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(function2) | $composer.changedInstance(b);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MailScreensKt.C16192.AnonymousClass3.invoke$lambda$8$lambda$1$lambda$0(function2, b);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    Iterator it2 = it;
                    Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierFillMaxWidth$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(9));
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    int i = index$iv;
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
                    List<Mailbox> list2 = list;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i3 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u248_u24lambda_u247 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1048632364, "C153@7829L713,159@8563L28,160@8628L30,160@8612L46,161@8679L23:MailScreens.kt#7bfk9c");
                    Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u248_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv2 = (0 << 3) & 112;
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
                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i5 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1050833055, "C154@8062L11,154@7883L201,157@8443L11,155@8109L411:MailScreens.kt#7bfk9c");
                    String address = b.getAddress();
                    long jM9824getBodyXSAIIZE = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                    FontWeight medium = MibotType.INSTANCE.getMedium();
                    GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
                    int iM7854getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    int $changed$iv$iv$iv3 = MaterialTheme.$stable;
                    TextKt.m3225Text4IGK_g(address, (Modifier) null, materialTheme.getColorScheme($composer, $changed$iv$iv$iv3).getOnSurface(), jM9824getBodyXSAIIZE, (FontStyle) null, medium, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 3120, 120722);
                    String[] strArr = new String[5];
                    if (p == null || (provider = p.getName()) == null) {
                        provider = b.getProvider();
                    }
                    strArr[0] = provider;
                    strArr[1] = p != null && p.getCanSend() ? "可收发" : "仅收件";
                    strArr[2] = b.getMessageCount() + " 封";
                    List<String> linked = b.getLinked();
                    if (linked.isEmpty()) {
                        linked = null;
                    }
                    strArr[3] = linked != null ? CollectionsKt.joinToString$default(linked, null, "用于 ", null, 0, null, null, 61, null) : null;
                    String it3 = b.getLastCode();
                    strArr[4] = it3 != null ? "最近码 " + it3 : null;
                    TextKt.m3225Text4IGK_g(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 3120, 120818);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                    $composer.startReplaceGroup(1628765860);
                    ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(context) | $composer.changedInstance(b);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MailScreensKt.C16192.AnonymousClass3.invoke$lambda$8$lambda$7$lambda$6$lambda$5(context, b);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    MailScreensKt.SmallLink("复制", (Function0) it$iv2, $composer, 6);
                    MibotUiKt.StatusChip(label, kind, $composer, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.startReplaceGroup(-1653233956);
                    ComposerKt.sourceInformation($composer, "163@8762L27");
                    if (i < CollectionsKt.getLastIndex(list2)) {
                        MibotControlsKt.m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(14), $composer, 6, 0);
                    }
                    $composer.endReplaceGroup();
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    it = it2;
                    index$iv = index$iv2;
                    function2 = function2;
                    list = list2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$1$lambda$0(Function1 $onOpen, Mailbox $b) {
                $onOpen.invoke($b.getId());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7$lambda$6$lambda$5(Context $ctx, Mailbox $b) {
                MailScreensKt.copy($ctx, "地址", $b.getAddress());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: MailScreens.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $ctx;
            final /* synthetic */ MutableState<Integer> $hours$delegate;
            final /* synthetic */ MutableState<Boolean> $keep$delegate;

            AnonymousClass4(Context context, MutableState<Integer> mutableState, MutableState<Boolean> mutableState2) {
                this.$ctx = context;
                this.$hours$delegate = mutableState;
                this.$keep$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                Function0<ComposeUiNode> function1;
                Function0<ComposeUiNode> function2;
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C169@8943L594,177@9550L285:MailScreens.kt#7bfk9c");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1350382330, $changed, -1, "com.openminis.app.mibot.mail.MailLedgerScreen.<anonymous>.<anonymous> (MailScreens.kt:169)");
                    }
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    final Context context = this.$ctx;
                    final MutableState<Integer> mutableState = this.$hours$delegate;
                    final MutableState<Boolean> mutableState2 = this.$keep$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv = (384 << 3) & 112;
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
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i2 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1091001474, "C170@9013L417,175@9465L57,175@9447L76:MailScreens.kt#7bfk9c");
                    Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    int $changed$iv$iv2 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $changed$iv$iv2);
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i4 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1047424480, "C171@9136L11,171@9063L95,173@9383L11,172@9179L233:MailScreens.kt#7bfk9c");
                    TextKt.m3225Text4IGK_g("每 " + MailScreensKt.MailLedgerScreen$lambda$14(mutableState) + " 小时自动保活", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                    TextKt.m3225Text4IGK_g("刷新 token / 用保存的密码重新登录、读一次收件箱、快过期时提醒；失败发通知。上次：" + MailScreensKt.fmt(MailKeepAlive.INSTANCE.lastRun(context)), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 6, 130034);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean zMailLedgerScreen$lambda$11 = MailScreensKt.MailLedgerScreen$lambda$11(mutableState2);
                    $composer.startReplaceGroup(1073199072);
                    String str = "CC(remember):MailScreens.kt#9igjgp";
                    ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(context);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MailScreensKt.C16192.AnonymousClass4.invoke$lambda$3$lambda$2$lambda$1(context, mutableState2, mutableState, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    MibotControlsKt.MibotSwitch(zMailLedgerScreen$lambda$11, (Function1) it$iv, false, $composer, 0, 4);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    Modifier modifier$iv3 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null);
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    final Context context2 = this.$ctx;
                    final MutableState<Integer> mutableState3 = this.$hours$delegate;
                    final MutableState<Boolean> mutableState4 = this.$keep$delegate;
                    int $changed$iv = 54;
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv4 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function2 = constructor3;
                        $composer.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i6 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1090376235, "C:MailScreens.kt#7bfk9c");
                    $composer.startReplaceGroup(1073205974);
                    ComposerKt.sourceInformation($composer, "*179@9751L52,179@9713L90");
                    Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new Integer[]{1, 3, 6, 12, 24});
                    for (Object element$iv : $this$forEach$iv) {
                        final int h = ((Number) element$iv).intValue();
                        Iterable $this$forEach$iv2 = $this$forEach$iv;
                        int $changed$iv$iv$iv4 = $changed$iv$iv$iv3;
                        String str2 = h + "h";
                        boolean z = h == MailScreensKt.MailLedgerScreen$lambda$14(mutableState3);
                        int $changed$iv2 = $changed$iv;
                        $composer.startReplaceGroup(1628801818);
                        ComposerKt.sourceInformation($composer, str);
                        boolean invalid$iv2 = $composer.changed(h) | $composer.changedInstance(context2);
                        String str3 = str;
                        Object value$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$4$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MailScreensKt.C16192.AnonymousClass4.invoke$lambda$7$lambda$6$lambda$5$lambda$4(h, context2, mutableState3, mutableState4);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                        }
                        $composer.endReplaceGroup();
                        MailScreensKt.StatusChipButton(str2, z, (Function0) value$iv2, $composer, 0);
                        $this$forEach$iv = $this$forEach$iv2;
                        $changed$iv$iv$iv3 = $changed$iv$iv$iv4;
                        $changed$iv = $changed$iv2;
                        str = str3;
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2$lambda$1(Context $ctx, MutableState $keep$delegate, MutableState $hours$delegate, boolean v) {
                MailScreensKt.MailLedgerScreen$lambda$12($keep$delegate, v);
                MailKeepAlive.INSTANCE.configure($ctx, v, MailScreensKt.MailLedgerScreen$lambda$14($hours$delegate));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4(int $h, Context $ctx, MutableState $hours$delegate, MutableState $keep$delegate) {
                MailScreensKt.MailLedgerScreen$lambda$15($hours$delegate, $h);
                MailKeepAlive.INSTANCE.configure($ctx, MailScreensKt.MailLedgerScreen$lambda$11($keep$delegate), $h);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$7, reason: invalid class name */
        /* JADX INFO: compiled from: MailScreens.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass7 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $cliIn$delegate;
            final /* synthetic */ MutableState<String> $cliOut$delegate;
            final /* synthetic */ Context $ctx;
            final /* synthetic */ CoroutineScope $scope;

            AnonymousClass7(CoroutineScope coroutineScope, Context context, MutableState<String> mutableState, MutableState<String> mutableState2) {
                this.$scope = coroutineScope;
                this.$ctx = context;
                this.$cliIn$delegate = mutableState;
                this.$cliOut$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                Function0<ComposeUiNode> function1;
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C202@10925L554,209@11637L6,209@11535L142:MailScreens.kt#7bfk9c");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-683000440, $changed, -1, "com.openminis.app.mibot.mail.MailLedgerScreen.<anonymous>.<anonymous> (MailScreens.kt:202)");
                }
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                final CoroutineScope coroutineScope = this.$scope;
                final Context context = this.$ctx;
                final MutableState<String> mutableState = this.$cliIn$delegate;
                final MutableState<String> mutableState2 = this.$cliOut$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $i$f$Row = $changed$iv$iv << 6;
                int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u244 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1089036570, "C203@11092L11,203@10995L126,205@11344L11,205@11405L8,204@11160L14,204@11138L277,206@11448L17,206@11432L33:MailScreens.kt#7bfk9c");
                GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
                long sp = TextUnitKt.getSp(12);
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                int $changed$iv$iv$iv2 = MaterialTheme.$stable;
                TextKt.m3225Text4IGK_g("$ mibot-mail ", (Modifier) null, materialTheme.getColorScheme($composer, $changed$iv$iv$iv2).getOnSurfaceVariant(), sp, (FontStyle) null, (FontWeight) null, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 130994);
                String strMailLedgerScreen$lambda$18 = MailScreensKt.MailLedgerScreen$lambda$18(mutableState);
                Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                TextStyle textStyle = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null);
                SolidColor solidColor = new SolidColor(MibotTokens.INSTANCE.m9795accentWaAFU9c($composer, 6), null);
                $composer.startReplaceGroup(1073253269);
                ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                Object value$iv = $composer.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$7$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MailScreensKt.C16192.AnonymousClass7.invoke$lambda$4$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                BasicTextFieldKt.BasicTextField(strMailLedgerScreen$lambda$18, (Function1<? super String, Unit>) value$iv, modifierWeight$default, false, false, textStyle, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer, 100663344, 0, 48856);
                $composer.startReplaceGroup(1073262488);
                ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$7$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MailScreensKt.C16192.AnonymousClass7.invoke$lambda$4$lambda$3$lambda$2(mutableState, coroutineScope, mutableState2, context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer.endReplaceGroup();
                MailScreensKt.SmallLink("运行", (Function0) it$iv, $composer, 6);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (MailScreensKt.MailLedgerScreen$lambda$21(this.$cliOut$delegate).length() > 0) {
                    Modifier modifier$iv2 = PaddingKt.m835padding3ABfNKs(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 13, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), MibotTokens.INSTANCE.m9821tileWaAFU9c($composer, 6), null, 2, null), Dp.m7946constructorimpl(10));
                    MutableState<String> mutableState3 = this.$cliOut$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                    int i3 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i4 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1088388112, "C209@11663L12:MailScreens.kt#7bfk9c");
                    MailScreensKt.Mono(MailScreensKt.MailLedgerScreen$lambda$21(mutableState3), null, $composer, 0, 2);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState $cliIn$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                MailScreensKt.MailLedgerScreen$lambda$19($cliIn$delegate, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $cliIn$delegate, CoroutineScope $scope, MutableState $cliOut$delegate, Context $ctx) {
                MailScreensKt.MailLedgerScreen$runCli($scope, $cliIn$delegate, $cliOut$delegate, $ctx, MailScreensKt.MailLedgerScreen$lambda$18($cliIn$delegate));
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StatusChipButton(final String text, final boolean on, final Function0<Unit> function0, Composer $composer, final int $changed) {
        long onSurfaceVariant;
        long jM9821tileWaAFU9c;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1472556063);
        ComposerKt.sourceInformation($composer3, "C(StatusChipButton)P(2)218@11942L377:MailScreens.kt#7bfk9c");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(on) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1472556063, $dirty2, -1, "com.openminis.app.mibot.mail.StatusChipButton (MailScreens.kt:217)");
            }
            long jM9827getCaptionXSAIIZE = MibotType.INSTANCE.m9827getCaptionXSAIIZE();
            FontWeight semi = MibotType.INSTANCE.getSemi();
            if (on) {
                $composer3.startReplaceGroup(1978444214);
                ComposerKt.sourceInformation($composer3, "219@12048L8");
                onSurfaceVariant = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6);
            } else {
                $composer3.startReplaceGroup(1978445502);
                ComposerKt.sourceInformation($composer3, "219@12076L11");
                onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
            }
            $composer3.endReplaceGroup();
            long j = onSurfaceVariant;
            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)));
            if (on) {
                $composer3.startReplaceGroup(1978448952);
                ComposerKt.sourceInformation($composer3, "220@12196L10");
                jM9821tileWaAFU9c = MibotTokens.INSTANCE.m9820selectedWaAFU9c($composer3, 6);
            } else {
                $composer3.startReplaceGroup(1978449844);
                ComposerKt.sourceInformation($composer3, "220@12224L6");
                jM9821tileWaAFU9c = MibotTokens.INSTANCE.m9821tileWaAFU9c($composer3, 6);
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, jM9821tileWaAFU9c, null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4)), j, jM9827getCaptionXSAIIZE, (FontStyle) null, semi, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 199680, 0, 131024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.mail.MailScreensKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MailScreensKt.StatusChipButton$lambda$27(text, on, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderConfig(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1377053757);
        ComposerKt.sourceInformation($composer2, "C(ProviderConfig)226@12393L7,227@12417L34,228@12541L16,228@12456L101,231@12700L1474,231@12658L1516:MailScreens.kt#7bfk9c");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1377053757, $changed, -1, "com.openminis.app.mibot.mail.ProviderConfig (MailScreens.kt:225)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            $composer2.startReplaceGroup(235825939);
            ComposerKt.sourceInformation($composer2, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState open$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            String str = ProviderConfig$lambda$29(open$delegate) ? "收起" : "展开";
            $composer2.startReplaceGroup(235829889);
            ComposerKt.sourceInformation($composer2, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MailScreensKt.ProviderConfig$lambda$32$lambda$31(open$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            MibotUiKt.MibotSectionHeader("平台配置（AgentMail / 自建 Worker / Key 平台）", str, (Function0) it$iv2, $composer2, 390, 0);
            if (!ProviderConfig$lambda$29(open$delegate)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.mail.MailScreensKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MailScreensKt.ProviderConfig$lambda$33($changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Iterable $this$filter$iv = MailProviders.INSTANCE.all(ctx);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                MailProvider it = (MailProvider) element$iv$iv;
                if (!it.getNeeds().isEmpty()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List needing = (List) destination$iv$iv;
            MibotUiKt.MibotCard(null, null, PaddingKt.m828PaddingValues0680j_4(Dp.m7946constructorimpl(12)), ComposableLambdaKt.rememberComposableLambda(-1038158528, true, new AnonymousClass3(needing, ctx), $composer2, 54), $composer2, 3456, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.mibot.mail.MailScreensKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MailScreensKt.ProviderConfig$lambda$35($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ProviderConfig$lambda$29(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void ProviderConfig$lambda$30(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderConfig$lambda$32$lambda$31(MutableState $open$delegate) {
        ProviderConfig$lambda$30($open$delegate, !ProviderConfig$lambda$29($open$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailScreensKt$ProviderConfig$3, reason: invalid class name */
    /* JADX INFO: compiled from: MailScreens.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ List<MailProvider> $needing;

        AnonymousClass3(List<MailProvider> list, Context context) {
            this.$needing = list;
            this.$ctx = context;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Composer composer = $composer;
            Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation(composer, "C246@14098L11,246@14011L157:MailScreens.kt#7bfk9c");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1038158528, $changed, -1, "com.openminis.app.mibot.mail.ProviderConfig.<anonymous> (MailScreens.kt:232)");
            }
            composer.startReplaceGroup(1899570708);
            ComposerKt.sourceInformation(composer, "*233@12836L11,233@12745L154");
            Iterable $this$forEach$iv = this.$needing;
            Context context = this.$ctx;
            for (Object element$iv : $this$forEach$iv) {
                MailProvider p = (MailProvider) element$iv;
                MailProvider p2 = p;
                Context context2 = context;
                TextKt.m3225Text4IGK_g(p.getName(), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199728, 0, 131024);
                composer = $composer;
                composer.startReplaceGroup(1899576960);
                ComposerKt.sourceInformation(composer, "*235@12960L40,237@13086L892");
                Iterable $this$forEach$iv2 = p2.getNeeds();
                int $i$f$forEach = 0;
                Iterator it = $this$forEach$iv2.iterator();
                while (it.hasNext()) {
                    Object element$iv2 = it.next();
                    final String k = (String) element$iv2;
                    Object id = p2.getId();
                    composer.startReplaceGroup(813485302);
                    ComposerKt.sourceInformation(composer, "CC(remember):MailScreens.kt#9igjgp");
                    boolean invalid$iv = composer.changed(id) | composer.changed(k);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    final MutableState v$delegate = (MutableState) it$iv;
                    $composer.endReplaceGroup();
                    final Context context3 = context2;
                    boolean has = MailProviders.INSTANCE.config(context3, p2.getId(), k) != null;
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifier$iv$iv = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv = (390 << 3) & 112;
                    int $i$f$forEach2 = $i$f$forEach;
                    Iterator it2 = it;
                    ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(composer, modifier$iv$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function0 = constructor;
                        composer.createNode(function0);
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
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i2 = ((390 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u249_u24lambda_u248_u24lambda_u247 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -833883745, "C238@13296L11,238@13201L158,239@13514L7,240@13573L10,241@13742L11,241@13803L8,239@13398L10,239@13380L433,242@13884L76,242@13834L126:MailScreens.kt#7bfk9c");
                    TextKt.m3225Text4IGK_g(k, SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(84)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 130992);
                    String strInvoke$lambda$9$lambda$8$lambda$1 = invoke$lambda$9$lambda$8$lambda$1(v$delegate);
                    Modifier modifierM836paddingVpY3zN4 = PaddingKt.m836paddingVpY3zN4(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u248_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), MibotTokens.INSTANCE.m9798fieldWaAFU9c($composer, 6), null, 2, null), Dp.m7946constructorimpl(1), MibotTokens.INSTANCE.m9817hairlineWaAFU9c($composer, 6), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(6));
                    TextStyle textStyle = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
                    SolidColor solidColor = new SolidColor(MibotTokens.INSTANCE.m9795accentWaAFU9c($composer, 6), null);
                    $composer.startReplaceGroup(-303988585);
                    ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changed(v$delegate);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.mail.MailScreensKt$ProviderConfig$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MailScreensKt.AnonymousClass3.invoke$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(v$delegate, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    BasicTextFieldKt.BasicTextField(strInvoke$lambda$9$lambda$8$lambda$1, (Function1<? super String, Unit>) it$iv2, modifierM836paddingVpY3zN4, false, false, textStyle, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer, 100663296, 0, 48856);
                    String str = (has && StringsKt.isBlank(invoke$lambda$9$lambda$8$lambda$1(v$delegate))) ? "已存" : "保存";
                    $composer.startReplaceGroup(-303972967);
                    ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                    final MailProvider p3 = p2;
                    boolean invalid$iv3 = $composer.changed(v$delegate) | $composer.changedInstance(context3) | $composer.changedInstance(p3) | $composer.changed(k);
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$ProviderConfig$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MailScreensKt.AnonymousClass3.invoke$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(context3, p3, k, v$delegate);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    MailScreensKt.SmallLink(str, (Function0) it$iv3, $composer, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    p2 = p3;
                    context2 = context3;
                    $this$forEach$iv2 = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    it = it2;
                }
                $composer.endReplaceGroup();
                context = context2;
            }
            $composer.endReplaceGroup();
            TextKt.m3225Text4IGK_g("加密保存在本机（Android Keystore）。", PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3126, 0, 131056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        private static final String invoke$lambda$9$lambda$8$lambda$1(MutableState<String> mutableState) {
            MutableState<String> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(MutableState $v$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            $v$delegate.setValue(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Context $ctx, MailProvider $p, String $k, MutableState $v$delegate) {
            if (!StringsKt.isBlank(invoke$lambda$9$lambda$8$lambda$1($v$delegate))) {
                MailProviders.INSTANCE.setConfig($ctx, $p.getId(), $k, invoke$lambda$9$lambda$8$lambda$1($v$delegate));
                $v$delegate.setValue("");
            }
            return Unit.INSTANCE;
        }
    }

    public static final void MailBoxScreen(final String id, final Function0<Unit> onBack, Composer $composer, final int $changed) throws Throwable {
        Object next;
        String strSubstringBefore$default;
        Composer $composer2;
        String address;
        Mailbox it;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(1274419951);
        ComposerKt.sourceInformation($composer3, "C(MailBoxScreen)253@14373L7,254@14397L24,255@14439L32,255@14472L16,257@14544L59,258@14619L42,259@14682L34,260@14735L61,261@14811L31,262@14862L31,263@14910L31,264@14958L30,265@15088L64,265@15004L148,266@15182L184,266@15157L209,270@15452L8831,270@15371L8912:MailScreens.kt#7bfk9c");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(id) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1274419951, $dirty2, -1, "com.openminis.app.mibot.mail.MailBoxScreen (MailScreens.kt:252)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(1078424674);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = MailCore.INSTANCE.boxes(ctx);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            State boxes$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv, null, $composer3, 0, 1);
            Iterator<T> it2 = MailBoxScreen$lambda$37(boxes$delegate).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    it = (Mailbox) next;
                }
            } while (!Intrinsics.areEqual(it.getId(), id));
            final Mailbox b = (Mailbox) next;
            $composer3.startReplaceGroup(1078428061);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState msgs$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1078430444);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState err$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1078432452);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState revealed$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1078434175);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv5 = mutableStateMutableStateOf$default;
            }
            final MutableState opened$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1078436577);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv6 = mutableStateMutableStateOf$default2;
            }
            final MutableState to$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1078438209);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default3);
                it$iv7 = mutableStateMutableStateOf$default3;
            }
            final MutableState subject$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1078439745);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv8 = value$iv5;
            }
            final MutableState body$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1078441280);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv9 = value$iv6;
            }
            final MutableState tick$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            ActivityResultContracts.StartActivityForResult startActivityForResult = new ActivityResultContracts.StartActivityForResult();
            $composer3.startReplaceGroup(1078445474);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function1() { // from class: com.openminis.app.mibot.mail.MailScreensKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MailScreensKt.MailBoxScreen$lambda$64$lambda$63(revealed$delegate, (ActivityResult) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                it$iv10 = value$iv7;
            }
            $composer3.endReplaceGroup();
            final ManagedActivityResultLauncher auth = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult, (Function1) it$iv10, $composer3, 48);
            Integer numValueOf = Integer.valueOf(MailBoxScreen$lambda$61(tick$delegate));
            $composer3.startReplaceGroup(1078448602);
            ComposerKt.sourceInformation($composer3, "CC(remember):MailScreens.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(ctx) | (($dirty2 & 14) == 4);
            Object value$iv8 = $composer3.rememberedValue();
            if (invalid$iv || value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = new MailScreensKt$MailBoxScreen$1$1(ctx, id, msgs$delegate, err$delegate, null);
                $composer3.updateRememberedValue(value$iv8);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(id, numValueOf, (Function2) value$iv8, $composer3, $dirty2 & 14);
            if (b == null || (address = b.getAddress()) == null || (strSubstringBefore$default = StringsKt.substringBefore$default(address, '@', (String) null, 2, (Object) null)) == null) {
                strSubstringBefore$default = "邮箱";
            }
            $composer2 = $composer3;
            MibotUiKt.m9842MibotScaffoldWHejsw(strSubstringBefore$default, onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(941317806, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.mail.MailScreensKt.MailBoxScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MibotScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
                    ComposerKt.sourceInformation($composer4, "C273@15627L2868,273@15585L2910,356@22425L40,357@22484L1793,357@22474L1803:MailScreens.kt#7bfk9c");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(941317806, $changed2, -1, "com.openminis.app.mibot.mail.MailBoxScreen.<anonymous> (MailScreens.kt:271)");
                        }
                        $composer4.startReplaceGroup(1274491744);
                        ComposerKt.sourceInformation($composer4, "271@15479L22");
                        if (b == null) {
                            MibotUiKt.MibotFootnote("邮箱已删除", $composer4, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            $composer4.endReplaceGroup();
                            return;
                        }
                        $composer4.endReplaceGroup();
                        MailProvider p = MailProviders.INSTANCE.get(ctx, b.getProvider());
                        MibotUiKt.MibotCard(null, null, PaddingKt.m828PaddingValues0680j_4(Dp.m7946constructorimpl(14)), ComposableLambdaKt.rememberComposableLambda(-2145640469, true, new AnonymousClass1(b, ctx, p, revealed$delegate, auth, scope, onBack, tick$delegate), $composer4, 54), $composer4, 3456, 3);
                        $composer4.startReplaceGroup(1274592937);
                        ComposerKt.sourceInformation($composer4, "309@18542L42,310@18607L606,310@18597L616,319@19226L24,320@19305L1353,320@19263L1395,337@20716L32,338@20775L1617,338@20765L1627");
                        boolean z = false;
                        if (p != null && p.getCanSend()) {
                            z = true;
                        }
                        if (z) {
                            MibotUiKt.MibotSectionHeader("自动化：" + b.getAutonomy().getZh(), null, null, $composer4, 0, 6);
                            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(1544558013, true, new C01912(ctx, b), $composer4, 54), $composer4, 3072, 7);
                            MibotUiKt.MibotSectionHeader("写信", null, null, $composer4, 6, 6);
                            MibotUiKt.MibotCard(null, null, PaddingKt.m828PaddingValues0680j_4(Dp.m7946constructorimpl(12)), ComposableLambdaKt.rememberComposableLambda(-773539212, true, new AnonymousClass3(ctx, b, to$delegate, subject$delegate, body$delegate), $composer4, 54), $composer4, 3456, 3);
                            if (!b.getOutbox().isEmpty()) {
                                MibotUiKt.MibotSectionHeader("发件记录（完整内容）", null, null, $composer4, 6, 6);
                                MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1382283624, true, new AnonymousClass4(b, ctx), $composer4, 54), $composer4, 3072, 7);
                            }
                        }
                        $composer4.endReplaceGroup();
                        MibotUiKt.MibotSectionHeader("收件箱 · " + MailScreensKt.MailBoxScreen$lambda$40(msgs$delegate).size(), null, null, $composer4, 0, 6);
                        MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(334552866, true, new AnonymousClass5(err$delegate, msgs$delegate, scope, ctx, b, opened$delegate), $composer4, 54), $composer4, 3072, 7);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: MailScreens.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ ManagedActivityResultLauncher<Intent, ActivityResult> $auth;
                    final /* synthetic */ Mailbox $b;
                    final /* synthetic */ Context $ctx;
                    final /* synthetic */ Function0<Unit> $onBack;
                    final /* synthetic */ MailProvider $p;
                    final /* synthetic */ MutableState<Boolean> $revealed$delegate;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ MutableState<Integer> $tick$delegate;

                    AnonymousClass1(Mailbox mailbox, Context context, MailProvider mailProvider, MutableState<Boolean> mutableState, ManagedActivityResultLauncher<Intent, ActivityResult> managedActivityResultLauncher, CoroutineScope coroutineScope, Function0<Unit> function0, MutableState<Integer> mutableState2) {
                        this.$b = mailbox;
                        this.$ctx = context;
                        this.$p = mailProvider;
                        this.$revealed$delegate = mutableState;
                        this.$auth = managedActivityResultLauncher;
                        this.$scope = coroutineScope;
                        this.$onBack = function0;
                        this.$tick$delegate = mutableState2;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:102:0x05c2  */
                    /* JADX WARN: Code duplicated, block: B:103:0x05c5  */
                    /* JADX WARN: Code duplicated, block: B:107:0x05e2  */
                    /* JADX WARN: Code duplicated, block: B:109:0x0689  */
                    /* JADX WARN: Code duplicated, block: B:112:0x0695  */
                    /* JADX WARN: Code duplicated, block: B:113:0x069b  */
                    /* JADX WARN: Code duplicated, block: B:125:0x089c  */
                    /* JADX WARN: Code duplicated, block: B:128:0x08a8  */
                    /* JADX WARN: Code duplicated, block: B:129:0x08ae  */
                    /* JADX WARN: Code duplicated, block: B:140:0x0953  */
                    /* JADX WARN: Code duplicated, block: B:144:0x095d  */
                    /* JADX WARN: Code duplicated, block: B:146:0x0980  */
                    /* JADX WARN: Code duplicated, block: B:150:0x098e A[ADDED_TO_REGION] */
                    /* JADX WARN: Code duplicated, block: B:153:0x09ac  */
                    /* JADX WARN: Code duplicated, block: B:166:0x0a0e  */
                    /* JADX WARN: Code duplicated, block: B:177:0x0a79  */
                    /* JADX WARN: Code duplicated, block: B:189:0x0b00  */
                    /* JADX WARN: Code duplicated, block: B:193:0x0597 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:89:0x052f  */
                    /* JADX WARN: Code duplicated, block: B:92:0x0544  */
                    /* JADX WARN: Code duplicated, block: B:96:0x057e  */
                    /* JADX WARN: Code duplicated, block: B:98:0x0594  */
                    public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function1;
                        String provider;
                        String tok;
                        String str;
                        String strJoinToString$default;
                        String lastCode;
                        Iterable $this$filter$iv;
                        Collection destination$iv$iv;
                        String strJoinToString$default2;
                        Iterable $this$forEach$iv;
                        int $i$f$forEach;
                        Iterator it;
                        final String pass;
                        final Context context;
                        final ManagedActivityResultLauncher<Intent, ActivityResult> managedActivityResultLauncher;
                        final MutableState<Boolean> mutableState;
                        final MutableState<Integer> mutableState2;
                        int compositeKeyHash$iv$iv;
                        Function0<ComposeUiNode> constructor;
                        Composer $this$Layout_u24lambda_u240$iv$iv;
                        String str2;
                        boolean invalid$iv;
                        Object it$iv;
                        Object it$iv2;
                        boolean invalid$iv2;
                        Object it$iv3;
                        boolean invalid$iv3;
                        Object it$iv4;
                        int compositeKeyHash$iv$iv2;
                        Function0<ComposeUiNode> constructor2;
                        Function0<ComposeUiNode> function2;
                        Composer $this$Layout_u24lambda_u240$iv$iv2;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C274@15641L330,278@16034L21,278@15984L490,295@17648L837:MailScreens.kt#7bfk9c");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2145640469, $changed, -1, "com.openminis.app.mibot.mail.MailBoxScreen.<anonymous>.<anonymous> (MailScreens.kt:274)");
                        }
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        final Mailbox mailbox = this.$b;
                        final Context context2 = this.$ctx;
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function0 = constructor3;
                            $composer.createNode(function0);
                        } else {
                            function0 = constructor3;
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i2 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, 791722222, "C275@15840L11,275@15711L183,276@15927L30,276@15911L46:MailScreens.kt#7bfk9c");
                        String address = mailbox.getAddress();
                        GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
                        long jM9824getBodyXSAIIZE = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                        FontWeight semi = MibotType.INSTANCE.getSemi();
                        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                        int $changed$iv = MaterialTheme.$stable;
                        TextKt.m3225Text4IGK_g(address, RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), materialTheme.getColorScheme($composer, $changed$iv).getOnSurface(), jM9824getBodyXSAIIZE, (FontStyle) null, semi, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 130960);
                        $composer.startReplaceGroup(-1498474531);
                        ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                        boolean invalid$iv4 = $composer.changedInstance(context2) | $composer.changedInstance(mailbox);
                        Object it$iv5 = $composer.rememberedValue();
                        if (invalid$iv4 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MailScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(context2, mailbox);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv5 = value$iv;
                        }
                        $composer.endReplaceGroup();
                        MailScreensKt.SmallLink("复制", (Function0) it$iv5, $composer, 6);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        Modifier modifier$iv2 = ScrollKt.horizontalScroll$default(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        MailProvider mailProvider = this.$p;
                        Mailbox mailbox2 = this.$b;
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv2 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function1 = constructor4;
                            $composer.createNode(function1);
                        } else {
                            function1 = constructor4;
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i4 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 792138552, "C279@16128L51,280@16196L115:MailScreens.kt#7bfk9c");
                        if (mailProvider == null || (provider = mailProvider.getName()) == null) {
                            provider = mailbox2.getProvider();
                        }
                        MibotUiKt.StatusChip(provider, ChipKind.NEUTRAL, $composer, 48);
                        MibotUiKt.StatusChip(mailProvider != null && mailProvider.getCanSend() ? "可收发" : "仅收件", mailProvider != null && mailProvider.getCanSend() ? ChipKind.ACCENT : ChipKind.NEUTRAL, $composer, 0);
                        $composer.startReplaceGroup(-1498461087);
                        ComposerKt.sourceInformation($composer, "*281@16363L16");
                        Pair<String, ChipKind> pairProbeChip = MailScreensKt.probeChip(mailbox2.getProbe());
                        String l = pairProbeChip.component1();
                        ChipKind k = pairProbeChip.component2();
                        MibotUiKt.StatusChip(l, k, $composer, 0);
                        Unit unit = Unit.INSTANCE;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1498459427);
                        ComposerKt.sourceInformation($composer, "282@16426L34");
                        if (mailProvider != null && mailProvider.getPublicInbox()) {
                            MibotUiKt.StatusChip("公开收件箱", ChipKind.WARN, $composer, 54);
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        String pass2 = MailCore.INSTANCE.reveal(this.$b.getPassEnc());
                        String tok2 = MailCore.INSTANCE.reveal(this.$b.getTokenEnc());
                        $composer.startReplaceGroup(-1724004283);
                        ComposerKt.sourceInformation($composer, "*290@17250L371");
                        Pair[] pairArr = new Pair[11];
                        pairArr[0] = TuplesKt.to("密码", invoke$mask(this.$revealed$delegate, pass2));
                        pairArr[1] = TuplesKt.to("Token / JWT", invoke$mask(this.$revealed$delegate, tok2));
                        pairArr[2] = TuplesKt.to("Token 到期", MailScreensKt.fmt(this.$b.getTokenExpiry()));
                        pairArr[3] = TuplesKt.to("邮箱到期", MailScreensKt.fmt(this.$b.getLifetimeEnd()));
                        pairArr[4] = TuplesKt.to("创建", MailScreensKt.fmt(this.$b.getCreatedAt()));
                        pairArr[5] = TuplesKt.to("上次登录", MailScreensKt.fmt(this.$b.getLastLogin()));
                        ProbeResult it2 = this.$b.getProbe();
                        String str3 = "—";
                        if (it2 != null) {
                            tok = tok2;
                            str = MailScreensKt.fmt(it2.getAt()) + ScheduledTaskDetailModel.CARD_SEPARATOR + it2.getStatus().getZh() + ScheduledTaskDetailModel.CARD_SEPARATOR + it2.getMs() + "ms";
                            if (str == null) {
                            }
                            pairArr[6] = TuplesKt.to("上次探测", str);
                            pairArr[7] = TuplesKt.to("邮件数", String.valueOf(this.$b.getMessageCount()));
                            strJoinToString$default = CollectionsKt.joinToString$default(this.$b.getLinked(), null, null, null, 0, null, null, 63, null);
                            if (StringsKt.isBlank(strJoinToString$default)) {
                                strJoinToString$default = "—";
                            }
                            pairArr[8] = TuplesKt.to("用于注册", strJoinToString$default);
                            lastCode = this.$b.getLastCode();
                            if (lastCode == null) {
                                lastCode = "—";
                            }
                            pairArr[9] = TuplesKt.to("最近验证码", lastCode);
                            $this$filter$iv = CollectionsKt.plus((Collection) CollectionsKt.listOf(this.$b.getNotes()), (Iterable) this.$b.getTags());
                            destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filter$iv) {
                                Iterable $this$filter$iv2 = $this$filter$iv;
                                if (!StringsKt.isBlank((String) element$iv$iv)) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                $this$filter$iv = $this$filter$iv2;
                            }
                            strJoinToString$default2 = CollectionsKt.joinToString$default((List) destination$iv$iv, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                            if (StringsKt.isBlank(strJoinToString$default2)) {
                                str3 = strJoinToString$default2;
                            }
                            pairArr[10] = TuplesKt.to("备注 / 标签", str3);
                            $this$forEach$iv = CollectionsKt.listOf((Object[]) pairArr);
                            $i$f$forEach = 0;
                            it = $this$forEach$iv.iterator();
                            while (it.hasNext()) {
                                Object element$iv = it.next();
                                Pair pair = (Pair) element$iv;
                                String k2 = (String) pair.component1();
                                String v = (String) pair.component2();
                                Iterable $this$forEach$iv2 = $this$forEach$iv;
                                Modifier modifier$iv3 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(5), 0.0f, 0.0f, 13, null);
                                int $i$f$forEach2 = $i$f$forEach;
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                                Iterator it3 = it;
                                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                int $changed$iv$iv3 = (6 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer.startReusableNode();
                                if ($composer.getInserting()) {
                                    function2 = constructor2;
                                    $composer.createNode(function2);
                                } else {
                                    function2 = constructor2;
                                    $composer.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                                String pass3 = pass2;
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int i6 = ((6 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u2410_u24lambda_u249 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer, 137521180, "C291@17368L11,291@17306L125,292@17549L11,292@17452L151:MailScreens.kt#7bfk9c");
                                TextKt.m3225Text4IGK_g(k2, SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(92)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 131056);
                                TextKt.m3225Text4IGK_g(v, RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 130992);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $this$forEach$iv = $this$forEach$iv2;
                                $i$f$forEach = $i$f$forEach2;
                                it = it3;
                                pass2 = pass3;
                            }
                            pass = pass2;
                            $composer.endReplaceGroup();
                            Modifier modifier$iv$iv = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 13, null);
                            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
                            context = this.$ctx;
                            managedActivityResultLauncher = this.$auth;
                            final CoroutineScope coroutineScope = this.$scope;
                            final Mailbox mailbox3 = this.$b;
                            final Function0<Unit> function3 = this.$onBack;
                            mutableState = this.$revealed$delegate;
                            mutableState2 = this.$tick$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv4 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                $composer.createNode(constructor);
                            } else {
                                $composer.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            int i8 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 793761557, "C303@18298L43,303@18282L59,304@18374L10,304@18358L26,305@18417L54,305@18401L70:MailScreens.kt#7bfk9c");
                            $composer.startReplaceGroup(-1498415738);
                            ComposerKt.sourceInformation($composer, "296@17824L351,296@17800L375");
                            if (!MailScreensKt.MailBoxScreen$lambda$46(mutableState)) {
                                str2 = "CC(remember):MailScreens.kt#9igjgp";
                            } else if (pass == null || tok != null) {
                                $composer.startReplaceGroup(-1498413506);
                                str2 = "CC(remember):MailScreens.kt#9igjgp";
                                ComposerKt.sourceInformation($composer, str2);
                                invalid$iv3 = $composer.changedInstance(context) | $composer.changedInstance(managedActivityResultLauncher);
                                it$iv4 = $composer.rememberedValue();
                                if (!invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MailScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$21$lambda$12$lambda$11(context, managedActivityResultLauncher, mutableState);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv4 = value$iv2;
                                }
                                $composer.endReplaceGroup();
                                MailScreensKt.SmallLink("显示密码/Token", (Function0) it$iv4, $composer, 6);
                            } else {
                                str2 = "CC(remember):MailScreens.kt#9igjgp";
                            }
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(-1498402008);
                            ComposerKt.sourceInformation($composer, "302@18240L25,302@18222L43");
                            if (!MailScreensKt.MailBoxScreen$lambda$46(mutableState) && pass != null) {
                                $composer.startReplaceGroup(-1498400520);
                                ComposerKt.sourceInformation($composer, str2);
                                boolean invalid$iv5 = $composer.changedInstance(context) | $composer.changed(pass);
                                Object it$iv6 = $composer.rememberedValue();
                                if (invalid$iv5 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MailScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$21$lambda$14$lambda$13(context, pass);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv3);
                                    it$iv6 = value$iv3;
                                }
                                $composer.endReplaceGroup();
                                MailScreensKt.SmallLink("复制密码", (Function0) it$iv6, $composer, 6);
                            }
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(-1498398646);
                            ComposerKt.sourceInformation($composer, str2);
                            invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changedInstance(mailbox3);
                            it$iv = $composer.rememberedValue();
                            if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv4 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MailScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$21$lambda$16$lambda$15(coroutineScope, context, mailbox3);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv4);
                                it$iv = value$iv4;
                            }
                            $composer.endReplaceGroup();
                            MailScreensKt.SmallLink("探测", (Function0) it$iv, $composer, 6);
                            $composer.startReplaceGroup(-1498396247);
                            ComposerKt.sourceInformation($composer, str2);
                            it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv5 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MailScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$21$lambda$18$lambda$17(mutableState2);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv5);
                                it$iv2 = value$iv5;
                            }
                            $composer.endReplaceGroup();
                            MailScreensKt.SmallLink("刷新", (Function0) it$iv2, $composer, 54);
                            $composer.startReplaceGroup(-1498394827);
                            ComposerKt.sourceInformation($composer, str2);
                            invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changedInstance(mailbox3) | $composer.changed(function3);
                            it$iv3 = $composer.rememberedValue();
                            if (!invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv6 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MailScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$21$lambda$20$lambda$19(coroutineScope, context, mailbox3, function3);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv6);
                                it$iv3 = value$iv6;
                            }
                            $composer.endReplaceGroup();
                            MailScreensKt.SmallLink("删除", (Function0) it$iv3, $composer, 6);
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
                        tok = tok2;
                        str = "—";
                        pairArr[6] = TuplesKt.to("上次探测", str);
                        pairArr[7] = TuplesKt.to("邮件数", String.valueOf(this.$b.getMessageCount()));
                        strJoinToString$default = CollectionsKt.joinToString$default(this.$b.getLinked(), null, null, null, 0, null, null, 63, null);
                        if (StringsKt.isBlank(strJoinToString$default)) {
                            strJoinToString$default = "—";
                        }
                        pairArr[8] = TuplesKt.to("用于注册", strJoinToString$default);
                        lastCode = this.$b.getLastCode();
                        if (lastCode == null) {
                            lastCode = "—";
                        }
                        pairArr[9] = TuplesKt.to("最近验证码", lastCode);
                        $this$filter$iv = CollectionsKt.plus((Collection) CollectionsKt.listOf(this.$b.getNotes()), (Iterable) this.$b.getTags());
                        destination$iv$iv = new ArrayList();
                        while (r15.hasNext()) {
                            Iterable $this$filter$iv3 = $this$filter$iv;
                            if (!StringsKt.isBlank((String) element$iv$iv)) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                            $this$filter$iv = $this$filter$iv3;
                        }
                        strJoinToString$default2 = CollectionsKt.joinToString$default((List) destination$iv$iv, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                        if (StringsKt.isBlank(strJoinToString$default2)) {
                            str3 = strJoinToString$default2;
                        }
                        pairArr[10] = TuplesKt.to("备注 / 标签", str3);
                        $this$forEach$iv = CollectionsKt.listOf((Object[]) pairArr);
                        $i$f$forEach = 0;
                        it = $this$forEach$iv.iterator();
                        while (it.hasNext()) {
                            Object element$iv2 = it.next();
                            Pair pair2 = (Pair) element$iv2;
                            String k3 = (String) pair2.component1();
                            String v2 = (String) pair2.component2();
                            Iterable $this$forEach$iv3 = $this$forEach$iv;
                            Modifier modifier$iv4 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(5), 0.0f, 0.0f, 13, null);
                            int $i$f$forEach3 = $i$f$forEach;
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                            Iterator it4 = it;
                            Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                            int $changed$iv$iv5 = (6 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function2 = constructor2;
                                $composer.createNode(function2);
                            } else {
                                function2 = constructor2;
                                $composer.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                            String pass4 = pass2;
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                            int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i10 = ((6 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u2410_u24lambda_u2410 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 137521180, "C291@17368L11,291@17306L125,292@17549L11,292@17452L151:MailScreens.kt#7bfk9c");
                            TextKt.m3225Text4IGK_g(k3, SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(92)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 131056);
                            TextKt.m3225Text4IGK_g(v2, RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u2410, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 130992);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $this$forEach$iv = $this$forEach$iv3;
                            $i$f$forEach = $i$f$forEach3;
                            it = it4;
                            pass2 = pass4;
                        }
                        pass = pass2;
                        $composer.endReplaceGroup();
                        Modifier modifier$iv$iv2 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 13, null);
                        Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
                        context = this.$ctx;
                        managedActivityResultLauncher = this.$auth;
                        final CoroutineScope coroutineScope2 = this.$scope;
                        final Mailbox mailbox4 = this.$b;
                        final Function0 function4 = this.$onBack;
                        mutableState = this.$revealed$delegate;
                        mutableState2 = this.$tick$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv6 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            $composer.createNode(constructor);
                        } else {
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash6);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        int i12 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 793761557, "C303@18298L43,303@18282L59,304@18374L10,304@18358L26,305@18417L54,305@18401L70:MailScreens.kt#7bfk9c");
                        $composer.startReplaceGroup(-1498415738);
                        ComposerKt.sourceInformation($composer, "296@17824L351,296@17800L375");
                        if (!MailScreensKt.MailBoxScreen$lambda$46(mutableState)) {
                            str2 = "CC(remember):MailScreens.kt#9igjgp";
                        } else if (pass == null) {
                            $composer.startReplaceGroup(-1498413506);
                            str2 = "CC(remember):MailScreens.kt#9igjgp";
                            ComposerKt.sourceInformation($composer, str2);
                            invalid$iv3 = $composer.changedInstance(context) | $composer.changedInstance(managedActivityResultLauncher);
                            it$iv4 = $composer.rememberedValue();
                            if (!invalid$iv3) {
                            }
                            Object value$iv7 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MailScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$21$lambda$12$lambda$11(context, managedActivityResultLauncher, mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv7);
                            it$iv4 = value$iv7;
                            $composer.endReplaceGroup();
                            MailScreensKt.SmallLink("显示密码/Token", (Function0) it$iv4, $composer, 6);
                        } else {
                            $composer.startReplaceGroup(-1498413506);
                            str2 = "CC(remember):MailScreens.kt#9igjgp";
                            ComposerKt.sourceInformation($composer, str2);
                            invalid$iv3 = $composer.changedInstance(context) | $composer.changedInstance(managedActivityResultLauncher);
                            it$iv4 = $composer.rememberedValue();
                            if (!invalid$iv3) {
                            }
                            Object value$iv8 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MailScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$21$lambda$12$lambda$11(context, managedActivityResultLauncher, mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv8);
                            it$iv4 = value$iv8;
                            $composer.endReplaceGroup();
                            MailScreensKt.SmallLink("显示密码/Token", (Function0) it$iv4, $composer, 6);
                        }
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1498402008);
                        ComposerKt.sourceInformation($composer, "302@18240L25,302@18222L43");
                        if (!MailScreensKt.MailBoxScreen$lambda$46(mutableState)) {
                        }
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1498398646);
                        ComposerKt.sourceInformation($composer, str2);
                        invalid$iv = $composer.changedInstance(coroutineScope2) | $composer.changedInstance(context) | $composer.changedInstance(mailbox4);
                        it$iv = $composer.rememberedValue();
                        if (!invalid$iv) {
                        }
                        Object value$iv9 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MailScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$21$lambda$16$lambda$15(coroutineScope2, context, mailbox4);
                            }
                        };
                        $composer.updateRememberedValue(value$iv9);
                        it$iv = value$iv9;
                        $composer.endReplaceGroup();
                        MailScreensKt.SmallLink("探测", (Function0) it$iv, $composer, 6);
                        $composer.startReplaceGroup(-1498396247);
                        ComposerKt.sourceInformation($composer, str2);
                        it$iv2 = $composer.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv10 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MailScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$21$lambda$18$lambda$17(mutableState2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv10);
                            it$iv2 = value$iv10;
                        }
                        $composer.endReplaceGroup();
                        MailScreensKt.SmallLink("刷新", (Function0) it$iv2, $composer, 54);
                        $composer.startReplaceGroup(-1498394827);
                        ComposerKt.sourceInformation($composer, str2);
                        invalid$iv2 = $composer.changedInstance(coroutineScope2) | $composer.changedInstance(context) | $composer.changedInstance(mailbox4) | $composer.changed(function4);
                        it$iv3 = $composer.rememberedValue();
                        if (!invalid$iv2) {
                        }
                        Object value$iv11 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$1$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MailScreensKt.AnonymousClass2.AnonymousClass1.invoke$lambda$21$lambda$20$lambda$19(coroutineScope2, context, mailbox4, function4);
                            }
                        };
                        $composer.updateRememberedValue(value$iv11);
                        it$iv3 = value$iv11;
                        $composer.endReplaceGroup();
                        MailScreensKt.SmallLink("删除", (Function0) it$iv3, $composer, 6);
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
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Context $ctx, Mailbox $b) {
                        MailScreensKt.copy($ctx, "地址", $b.getAddress());
                        return Unit.INSTANCE;
                    }

                    private static final String invoke$mask(MutableState<Boolean> mutableState, String s) {
                        if (s == null) {
                            return "—";
                        }
                        if (MailScreensKt.MailBoxScreen$lambda$46(mutableState)) {
                            return s;
                        }
                        return DshToolPolicy.MASK + StringsKt.takeLast(s, 4);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$21$lambda$12$lambda$11(Context $ctx, ManagedActivityResultLauncher $auth, MutableState $revealed$delegate) {
                        Object systemService = $ctx.getSystemService("keyguard");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
                        KeyguardManager km = (KeyguardManager) systemService;
                        Intent i = km.isDeviceSecure() ? km.createConfirmDeviceCredentialIntent("查看邮箱凭据", "验证身份后显示") : null;
                        if (i != null) {
                            $auth.launch(i);
                        } else {
                            MailScreensKt.MailBoxScreen$lambda$47($revealed$delegate, true);
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$21$lambda$14$lambda$13(Context $ctx, String $pass) {
                        MailScreensKt.copy($ctx, "密码", $pass);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$21$lambda$16$lambda$15(CoroutineScope $scope, Context $ctx, Mailbox $b) {
                        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MailScreensKt$MailBoxScreen$2$1$8$3$1$1($ctx, $b, null), 3, null);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$21$lambda$18$lambda$17(MutableState $tick$delegate) {
                        MailScreensKt.MailBoxScreen$lambda$62($tick$delegate, MailScreensKt.MailBoxScreen$lambda$61($tick$delegate) + 1);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$21$lambda$20$lambda$19(CoroutineScope $scope, Context $ctx, Mailbox $b, Function0 $onBack) {
                        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MailScreensKt$MailBoxScreen$2$1$8$5$1$1($ctx, $b, $onBack, null), 3, null);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: MailScreens.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C01912 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Mailbox $b;
                    final /* synthetic */ Context $ctx;

                    C01912(Context context, Mailbox mailbox) {
                        this.$ctx = context;
                        this.$b = mailbox;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C*312@18730L56,312@18692L430:MailScreens.kt#7bfk9c");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1544558013, $changed, -1, "com.openminis.app.mibot.mail.MailBoxScreen.<anonymous>.<anonymous> (MailScreens.kt:311)");
                        }
                        MailAutonomy[] mailAutonomyArrValues = MailAutonomy.values();
                        final Context context = this.$ctx;
                        final Mailbox mailbox = this.$b;
                        int $i$f$forEachIndexed = 0;
                        int index$iv = 0;
                        int length = mailAutonomyArrValues.length;
                        int i = 0;
                        while (i < length) {
                            final MailAutonomy mailAutonomy = mailAutonomyArrValues[i];
                            int index$iv2 = index$iv + 1;
                            MailAutonomy[] mailAutonomyArr = mailAutonomyArrValues;
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            $composer.startReplaceGroup(-1498384809);
                            ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(context) | $composer.changedInstance(mailbox) | $composer.changed(mailAutonomy);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MailScreensKt.AnonymousClass2.C01912.invoke$lambda$4$lambda$2$lambda$1(context, mailbox, mailAutonomy);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierFillMaxWidth$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(9));
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Context context2 = context;
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            int i2 = length;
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
                            int i3 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i4 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u244_u24lambda_u243 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 139106148, "C313@18967L11,313@18907L114:MailScreens.kt#7bfk9c");
                            TextKt.m3225Text4IGK_g(mailAutonomy.getZh(), RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131056);
                            $composer.startReplaceGroup(4491604);
                            ComposerKt.sourceInformation($composer, "314@19067L33");
                            if (mailbox.getAutonomy() == mailAutonomy) {
                                MibotUiKt.StatusChip("当前", ChipKind.ACCENT, $composer, 54);
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.startReplaceGroup(-1723942938);
                            ComposerKt.sourceInformation($composer, "316@19154L27");
                            if (index$iv < 2) {
                                MibotControlsKt.m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(14), $composer, 6, 0);
                            }
                            $composer.endReplaceGroup();
                            i++;
                            index$iv = index$iv2;
                            mailAutonomyArrValues = mailAutonomyArr;
                            context = context2;
                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                            length = i2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$2$lambda$1(Context $ctx, Mailbox $b, final MailAutonomy $a) throws Throwable {
                        MailCore.INSTANCE.update($ctx, $b.getId(), new Function1() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MailScreensKt.AnonymousClass2.C01912.invoke$lambda$4$lambda$2$lambda$1$lambda$0($a, (Mailbox) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Mailbox invoke$lambda$4$lambda$2$lambda$1$lambda$0(MailAutonomy $a, Mailbox it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return it.copy((522239 & 1) != 0 ? it.id : null, (522239 & 2) != 0 ? it.provider : null, (522239 & 4) != 0 ? it.address : null, (522239 & 8) != 0 ? it.passEnc : null, (522239 & 16) != 0 ? it.tokenEnc : null, (522239 & 32) != 0 ? it.varsEnc : null, (522239 & 64) != 0 ? it.tokenExpiry : 0L, (522239 & 128) != 0 ? it.lifetimeEnd : 0L, (522239 & 256) != 0 ? it.createdAt : 0L, (522239 & 512) != 0 ? it.lastLogin : 0L, (522239 & 1024) != 0 ? it.probe : null, (522239 & 2048) != 0 ? it.messageCount : 0, (522239 & 4096) != 0 ? it.linked : null, (522239 & 8192) != 0 ? it.notes : null, (522239 & 16384) != 0 ? it.tags : null, (522239 & 32768) != 0 ? it.lastCode : null, (522239 & 65536) != 0 ? it.lastCodeAt : 0L, (522239 & 131072) != 0 ? it.autonomy : $a, (522239 & 262144) != 0 ? it.outbox : null);
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$3, reason: invalid class name */
                /* JADX INFO: compiled from: MailScreens.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Mailbox $b;
                    final /* synthetic */ MutableState<String> $body$delegate;
                    final /* synthetic */ Context $ctx;
                    final /* synthetic */ MutableState<String> $subject$delegate;
                    final /* synthetic */ MutableState<String> $to$delegate;

                    AnonymousClass3(Context context, Mailbox mailbox, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3) {
                        this.$ctx = context;
                        this.$b = mailbox;
                        this.$to$delegate = mutableState;
                        this.$subject$delegate = mutableState2;
                        this.$body$delegate = mutableState3;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C329@20192L29,330@20356L287,330@20238L406:MailScreens.kt#7bfk9c");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-773539212, $changed, -1, "com.openminis.app.mibot.mail.MailBoxScreen.<anonymous>.<anonymous> (MailScreens.kt:321)");
                        }
                        $composer.startReplaceGroup(-1723934783);
                        ComposerKt.sourceInformation($composer, "*322@19424L733");
                        Iterable $this$forEachIndexed$iv = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("收件人", MailScreensKt.MailBoxScreen$lambda$52(this.$to$delegate)), TuplesKt.to("主题", MailScreensKt.MailBoxScreen$lambda$55(this.$subject$delegate)), TuplesKt.to("正文", MailScreensKt.MailBoxScreen$lambda$58(this.$body$delegate))});
                        final MutableState<String> mutableState = this.$to$delegate;
                        final MutableState<String> mutableState2 = this.$subject$delegate;
                        final MutableState<String> mutableState3 = this.$body$delegate;
                        int $i$f$forEachIndexed = 0;
                        final int index$iv = 0;
                        Iterator it = $this$forEachIndexed$iv.iterator();
                        while (it.hasNext()) {
                            Object item$iv = it.next();
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Pair pair = (Pair) item$iv;
                            String k = (String) pair.component1();
                            String v = (String) pair.component2();
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(3), 1, null);
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv = (390 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            Iterator it2 = it;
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
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i2 = ((390 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u243_u24lambda_u242 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 139754234, "C323@19610L11,323@19548L125,325@19920L7,326@20064L11,326@20125L8,324@19716L69,324@19698L437:MailScreens.kt#7bfk9c");
                            TextKt.m3225Text4IGK_g(k, SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(56)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 131056);
                            boolean z = index$iv < 2;
                            Modifier modifierM836paddingVpY3zN4 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(RowScope.weight$default($this$invoke_u24lambda_u243_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), MibotTokens.INSTANCE.m9798fieldWaAFU9c($composer, 6), null, 2, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(6));
                            TextStyle textStyle = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
                            SolidColor solidColor = new SolidColor(MibotTokens.INSTANCE.m9795accentWaAFU9c($composer, 6), null);
                            $composer.startReplaceGroup(4513059);
                            ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(index$iv);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return MailScreensKt.AnonymousClass2.AnonymousClass3.invoke$lambda$3$lambda$2$lambda$1$lambda$0(index$iv, mutableState, mutableState2, mutableState3, (String) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            BasicTextFieldKt.BasicTextField(v, (Function1<? super String, Unit>) it$iv, modifierM836paddingVpY3zN4, false, false, textStyle, (KeyboardOptions) null, (KeyboardActions) null, z, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer, 0, 0, 48856);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            index$iv = index$iv2;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                            it = it2;
                        }
                        $composer.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                        boolean zContains$default = StringsKt.contains$default((CharSequence) MailScreensKt.MailBoxScreen$lambda$52(this.$to$delegate), '@', false, 2, (Object) null);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        $composer.startReplaceGroup(-1723903873);
                        ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance(this.$ctx) | $composer.changedInstance(this.$b);
                        final Context context = this.$ctx;
                        final Mailbox mailbox = this.$b;
                        final MutableState<String> mutableState4 = this.$to$delegate;
                        final MutableState<String> mutableState5 = this.$subject$delegate;
                        final MutableState<String> mutableState6 = this.$body$delegate;
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$3$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MailScreensKt.AnonymousClass2.AnonymousClass3.invoke$lambda$5$lambda$4(context, mailbox, mutableState4, mutableState5, mutableState6);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        $composer.endReplaceGroup();
                        MibotUiKt.MibotButton("发送（10 秒可撤销）", (Function0) it$iv2, modifierFillMaxWidth$default, zContains$default, false, false, $composer, 384, 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(int $i, MutableState $to$delegate, MutableState $subject$delegate, MutableState $body$delegate, String n) {
                        Intrinsics.checkNotNullParameter(n, "n");
                        switch ($i) {
                            case 0:
                                MailScreensKt.MailBoxScreen$lambda$53($to$delegate, n);
                                break;
                            case 1:
                                MailScreensKt.MailBoxScreen$lambda$56($subject$delegate, n);
                                break;
                            default:
                                MailScreensKt.MailBoxScreen$lambda$59($body$delegate, n);
                                break;
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(Context $ctx, Mailbox $b, MutableState $to$delegate, MutableState $subject$delegate, MutableState $body$delegate) throws Throwable {
                        MailOutbox.Result r = MailOutbox.INSTANCE.submit($ctx, $b, StringsKt.trim((CharSequence) MailScreensKt.MailBoxScreen$lambda$52($to$delegate)).toString(), MailScreensKt.MailBoxScreen$lambda$55($subject$delegate), MailScreensKt.MailBoxScreen$lambda$58($body$delegate), (128 & 32) != 0 ? "send" : null, (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? false : false);
                        Toast.makeText($ctx, r.getMessage(), 1).show();
                        if (!Intrinsics.areEqual(r.getRecord().getState(), "blocked")) {
                            MailScreensKt.MailBoxScreen$lambda$56($subject$delegate, "");
                            MailScreensKt.MailBoxScreen$lambda$59($body$delegate, "");
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$4, reason: invalid class name */
                /* JADX INFO: compiled from: MailScreens.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Mailbox $b;
                    final /* synthetic */ Context $ctx;

                    AnonymousClass4(Mailbox mailbox, Context context) {
                        this.$b = mailbox;
                        this.$ctx = context;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:70:0x038d  */
                    /* JADX WARN: Code duplicated, block: B:88:0x03bd  */
                    /* JADX WARN: Code duplicated, block: B:89:0x03c0  */
                    public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function1;
                        String str;
                        ChipKind chipKind;
                        Function0<ComposeUiNode> function2;
                        Composer composer = $composer;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation(composer, "C*340@20875L1386:MailScreens.kt#7bfk9c");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1382283624, $changed, -1, "com.openminis.app.mibot.mail.MailBoxScreen.<anonymous>.<anonymous> (MailScreens.kt:339)");
                        }
                        Iterable $this$forEachIndexed$iv = CollectionsKt.take(CollectionsKt.reversed(this.$b.getOutbox()), 20);
                        final Mailbox mailbox = this.$b;
                        final Context context = this.$ctx;
                        int $i$f$forEachIndexed = 0;
                        int index$iv = 0;
                        Iterator it = $this$forEachIndexed$iv.iterator();
                        while (it.hasNext()) {
                            Object item$iv = it.next();
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final SendRecord r = (SendRecord) item$iv;
                            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(8));
                            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            int $i$f$Column = ((6 >> 3) & 14) | ((6 >> 3) & 112);
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, composer, $i$f$Column);
                            int $changed$iv$iv = (6 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                            Iterator it2 = it;
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(composer, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function0 = constructor;
                                composer.createNode(function0);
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
                            ComposerKt.sourceInformationMarkerStart($composer, 141197408, "C341@20982L636,346@21756L11,346@21647L138:MailScreens.kt#7bfk9c");
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Modifier modifier$iv2 = Modifier.INSTANCE;
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv2 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            int i3 = index$iv;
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
                            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i5 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u249_u24lambda_u248_u24lambda_u240 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -1160482882, "C342@21169L11,342@21068L169,343@21270L318:MailScreens.kt#7bfk9c");
                            TextKt.m3225Text4IGK_g("→ " + r.getTo(), RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u248_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 3072, 122832);
                            switch (r.getState()) {
                                case "queued":
                                    str = "发送中";
                                    break;
                                case "undone":
                                    str = "已撤销";
                                    break;
                                case "blocked":
                                    str = "已拦截";
                                    break;
                                case "sent":
                                    str = "已发送";
                                    break;
                                case "needs_confirm":
                                    str = "待确认";
                                    break;
                                default:
                                    str = "失败";
                                    break;
                            }
                            switch (r.getState()) {
                                case "queued":
                                    chipKind = ChipKind.WARN;
                                    break;
                                case "undone":
                                    chipKind = ChipKind.NEUTRAL;
                                    break;
                                case "sent":
                                    chipKind = ChipKind.OK;
                                    break;
                                case "needs_confirm":
                                    chipKind = ChipKind.WARN;
                                    break;
                                default:
                                    chipKind = ChipKind.ERR;
                                    break;
                            }
                            MibotUiKt.StatusChip(str, chipKind, $composer, 0);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            TextKt.m3225Text4IGK_g(StringsKt.take(MailScreensKt.fmt(r.getAt()) + ScheduledTaskDetailModel.CARD_SEPARATOR + r.getSubject() + StringUtils.LF + r.getText(), 400), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                            $composer.startReplaceGroup(4580277);
                            ComposerKt.sourceInformation($composer, "347@21846L119");
                            if (Intrinsics.areEqual(r.getState(), "needs_confirm")) {
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Modifier modifier$iv$iv = Modifier.INSTANCE;
                                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv3 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer.startReusableNode();
                                if ($composer.getInserting()) {
                                    function2 = constructor3;
                                    $composer.createNode(function2);
                                } else {
                                    function2 = constructor3;
                                    $composer.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                int i7 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159717833, "C347@21870L39,347@21852L57,347@21927L36,347@21911L52:MailScreens.kt#7bfk9c");
                                $composer.startReplaceGroup(793874244);
                                ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                                boolean invalid$iv = $composer.changedInstance(context) | $composer.changedInstance(mailbox) | $composer.changed(r);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MailScreensKt.AnonymousClass2.AnonymousClass4.invoke$lambda$9$lambda$8$lambda$5$lambda$2$lambda$1(context, mailbox, r);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                MailScreensKt.SmallLink("确认发送", (Function0) it$iv, $composer, 6);
                                $composer.startReplaceGroup(793876065);
                                ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                                boolean invalid$iv2 = $composer.changedInstance(context) | $composer.changedInstance(mailbox) | $composer.changed(r);
                                Object it$iv2 = $composer.rememberedValue();
                                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$4$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MailScreensKt.AnonymousClass2.AnonymousClass4.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(context, mailbox, r);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv2 = value$iv2;
                                }
                                $composer.endReplaceGroup();
                                MailScreensKt.SmallLink("取消", (Function0) it$iv2, $composer, 6);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                            }
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(4585963);
                            ComposerKt.sourceInformation($composer, "348@22035L36,348@22019L52");
                            if (Intrinsics.areEqual(r.getState(), "queued")) {
                                $composer.startReplaceGroup(4587234);
                                ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                                boolean invalid$iv3 = $composer.changedInstance(context) | $composer.changedInstance(mailbox) | $composer.changed(r);
                                Object it$iv3 = $composer.rememberedValue();
                                if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$4$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MailScreensKt.AnonymousClass2.AnonymousClass4.invoke$lambda$9$lambda$8$lambda$7$lambda$6(context, mailbox, r);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv3);
                                    it$iv3 = value$iv3;
                                }
                                $composer.endReplaceGroup();
                                MailScreensKt.SmallLink("撤销", (Function0) it$iv3, $composer, 6);
                            }
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(4589413);
                            ComposerKt.sourceInformation($composer, "349@22217L11,349@22150L85");
                            if (!StringsKt.isBlank(r.getDetail()) && Intrinsics.areEqual(r.getState(), "failed")) {
                                TextKt.m3225Text4IGK_g(r.getDetail(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            composer = $composer;
                            composer.startReplaceGroup(-1723842334);
                            ComposerKt.sourceInformation(composer, "351@22325L27");
                            if (i3 < Math.min(19, CollectionsKt.getLastIndex(mailbox.getOutbox()))) {
                                MibotControlsKt.m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(14), composer, 6, 0);
                            }
                            $composer.endReplaceGroup();
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                            it = it2;
                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                            index$iv = index$iv2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$9$lambda$8$lambda$5$lambda$2$lambda$1(Context $ctx, Mailbox $b, SendRecord $r) throws Throwable {
                        MailOutbox.INSTANCE.confirm($ctx, $b.getId(), $r.getId());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(Context $ctx, Mailbox $b, SendRecord $r) throws Throwable {
                        MailOutbox.INSTANCE.undo($ctx, $b.getId(), $r.getId());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(Context $ctx, Mailbox $b, SendRecord $r) throws Throwable {
                        MailOutbox.INSTANCE.undo($ctx, $b.getId(), $r.getId());
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$5, reason: invalid class name */
                /* JADX INFO: compiled from: MailScreens.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Mailbox $b;
                    final /* synthetic */ Context $ctx;
                    final /* synthetic */ MutableState<String> $err$delegate;
                    final /* synthetic */ MutableState<List<MailMessage>> $msgs$delegate;
                    final /* synthetic */ MutableState<Pair<MailMessage, String>> $opened$delegate;
                    final /* synthetic */ CoroutineScope $scope;

                    AnonymousClass5(MutableState<String> mutableState, MutableState<List<MailMessage>> mutableState2, CoroutineScope coroutineScope, Context context, Mailbox mailbox, MutableState<Pair<MailMessage, String>> mutableState3) {
                        this.$err$delegate = mutableState;
                        this.$msgs$delegate = mutableState2;
                        this.$scope = coroutineScope;
                        this.$ctx = context;
                        this.$b = mailbox;
                        this.$opened$delegate = mutableState3;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                        Object value$iv;
                        String str;
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function1;
                        MailMessage mailMessage;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C*361@22908L59,361@22867L1318:MailScreens.kt#7bfk9c");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(334552866, $changed, -1, "com.openminis.app.mibot.mail.MailBoxScreen.<anonymous>.<anonymous> (MailScreens.kt:358)");
                        }
                        String it = MailScreensKt.MailBoxScreen$lambda$43(this.$err$delegate);
                        $composer.startReplaceGroup(-1723835331);
                        ComposerKt.sourceInformation($composer, "*358@22572L11,358@22509L117");
                        if (it != null) {
                            TextKt.m3225Text4IGK_g(it, PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 131056);
                            Unit unit = Unit.INSTANCE;
                            Unit unit2 = Unit.INSTANCE;
                        }
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1723830873);
                        ComposerKt.sourceInformation($composer, "359@22743L11,359@22676L132");
                        if (MailScreensKt.MailBoxScreen$lambda$40(this.$msgs$delegate).isEmpty() && MailScreensKt.MailBoxScreen$lambda$43(this.$err$delegate) == null) {
                            TextKt.m3225Text4IGK_g("暂无邮件", PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3126, 0, 131056);
                        }
                        $composer.endReplaceGroup();
                        Iterable $this$forEachIndexed$iv = MailScreensKt.MailBoxScreen$lambda$40(this.$msgs$delegate);
                        CoroutineScope coroutineScope = this.$scope;
                        final Context context = this.$ctx;
                        Mailbox mailbox = this.$b;
                        MutableState<Pair<MailMessage, String>> mutableState = this.$opened$delegate;
                        MutableState<List<MailMessage>> mutableState2 = this.$msgs$delegate;
                        int $i$f$forEachIndexed = 0;
                        int index$iv = 0;
                        Iterator it2 = $this$forEachIndexed$iv.iterator();
                        while (it2.hasNext()) {
                            Object item$iv = it2.next();
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final MailMessage m = (MailMessage) item$iv;
                            int i = index$iv;
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            $composer.startReplaceGroup(-1498251110);
                            ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changed(m) | $composer.changedInstance(context) | $composer.changedInstance(mailbox);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                str = null;
                                final Mailbox mailbox2 = mailbox;
                                final MutableState<Pair<MailMessage, String>> mutableState3 = mutableState;
                                value$iv = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$5$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MailScreensKt.AnonymousClass2.AnonymousClass5.invoke$lambda$12$lambda$2$lambda$1(coroutineScope2, m, context, mailbox2, mutableState3);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                str = null;
                                value$iv = it$iv;
                            }
                            $composer.endReplaceGroup();
                            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierFillMaxWidth$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) value$iv), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(8));
                            ComposerKt.sourceInformationMarkerStart(r4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, r4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart(r4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r4, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(r4, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            Mailbox mailbox3 = mailbox;
                            ComposerKt.sourceInformationMarkerStart(r4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                            Iterator it3 = it2;
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i2 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i3 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 143231194, "C362@23200L11,362@23036L186,363@23373L11,363@23243L159:MailScreens.kt#7bfk9c");
                            String subject = m.getSubject();
                            if (StringsKt.isBlank(subject)) {
                                subject = "(无主题)";
                            }
                            TextKt.m3225Text4IGK_g(subject, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 3120, 120786);
                            TextKt.m3225Text4IGK_g(m.getFrom() + ScheduledTaskDetailModel.CARD_SEPARATOR + m.getDate(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 3120, 120818);
                            $composer.startReplaceGroup(4632358);
                            ComposerKt.sourceInformation($composer, "367@23616L327,371@24082L11,371@23968L177");
                            Pair pairMailBoxScreen$lambda$49 = MailScreensKt.MailBoxScreen$lambda$49(mutableState);
                            if (Intrinsics.areEqual((pairMailBoxScreen$lambda$49 == null || (mailMessage = (MailMessage) pairMailBoxScreen$lambda$49.getFirst()) == null) ? str : mailMessage.getId(), m.getId())) {
                                Pair pairMailBoxScreen$lambda$410 = MailScreensKt.MailBoxScreen$lambda$49(mutableState);
                                Intrinsics.checkNotNull(pairMailBoxScreen$lambda$410);
                                String text = (String) pairMailBoxScreen$lambda$410.getSecond();
                                Pair<String, String> pairExtract = MailCore.INSTANCE.extract(m.getSubject() + StringUtils.LF + text);
                                final String code = pairExtract.component1();
                                final String link = pairExtract.component2();
                                Modifier modifier$iv2 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null);
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                int $changed$iv$iv2 = (54 << 3) & 112;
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
                                int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                int i5 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -1157850579, "C:MailScreens.kt#7bfk9c");
                                $composer.startReplaceGroup(793934072);
                                ComposerKt.sourceInformation($composer, "*368@23749L37,368@23804L23,368@23788L39");
                                if (code != null) {
                                    MibotUiKt.StatusChip("验证码 " + code, ChipKind.ACCENT, $composer, 48);
                                    $composer.startReplaceGroup(-1433690253);
                                    ComposerKt.sourceInformation($composer, r3);
                                    boolean invalid$iv2 = $composer.changedInstance(context) | $composer.changed(code);
                                    Object it$iv2 = $composer.rememberedValue();
                                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$5$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return MailScreensKt.AnonymousClass2.AnonymousClass5.invoke$lambda$12$lambda$11$lambda$10$lambda$6$lambda$5$lambda$4(context, code);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                        it$iv2 = value$iv2;
                                    }
                                    $composer.endReplaceGroup();
                                    MailScreensKt.SmallLink("复制", (Function0) it$iv2, $composer, 6);
                                    Unit unit3 = Unit.INSTANCE;
                                    Unit unit4 = Unit.INSTANCE;
                                }
                                $composer.endReplaceGroup();
                                $composer.startReplaceGroup(793938066);
                                ComposerKt.sourceInformation($composer, "*369@23893L22,369@23875L40");
                                if (link != null) {
                                    $composer.startReplaceGroup(-1433687406);
                                    ComposerKt.sourceInformation($composer, "CC(remember):MailScreens.kt#9igjgp");
                                    boolean invalid$iv3 = $composer.changedInstance(context) | $composer.changed(link);
                                    Object it$iv3 = $composer.rememberedValue();
                                    if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$5$$ExternalSyntheticLambda2
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return MailScreensKt.AnonymousClass2.AnonymousClass5.invoke$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(context, link);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv3);
                                        it$iv3 = value$iv3;
                                    }
                                    $composer.endReplaceGroup();
                                    MailScreensKt.SmallLink("复制链接", (Function0) it$iv3, $composer, 6);
                                    Unit unit5 = Unit.INSTANCE;
                                    Unit unit6 = Unit.INSTANCE;
                                }
                                $composer.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                TextKt.m3225Text4IGK_g(StringsKt.take(text, 3000), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 6, 130032);
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            r4.startReplaceGroup(-1723781037);
                            ComposerKt.sourceInformation(r4, "374@24226L27");
                            if (i < CollectionsKt.getLastIndex(MailScreensKt.MailBoxScreen$lambda$40(mutableState2))) {
                                MibotControlsKt.m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(14), r4, 6, 0);
                            }
                            $composer.endReplaceGroup();
                            index$iv = index$iv2;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                            coroutineScope = coroutineScope;
                            $i$f$forEachIndexed = $i$f$forEachIndexed;
                            mailbox = mailbox3;
                            it2 = it3;
                            mutableState = mutableState;
                            mutableState2 = mutableState2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$12$lambda$2$lambda$1(CoroutineScope $scope, MailMessage $m, Context $ctx, Mailbox $b, MutableState $opened$delegate) {
                        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MailScreensKt$MailBoxScreen$2$5$2$1$1$1($m, $ctx, $b, $opened$delegate, null), 3, null);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$12$lambda$11$lambda$10$lambda$6$lambda$5$lambda$4(Context $ctx, String $c) {
                        MailScreensKt.copy($ctx, "验证码", $c);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(Context $ctx, String $l) {
                        MailScreensKt.copy($ctx, "链接", $l);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, ($dirty2 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.mail.MailScreensKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MailScreensKt.MailBoxScreen$lambda$66(id, onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<Mailbox> MailBoxScreen$lambda$37(State<? extends List<Mailbox>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MailMessage> MailBoxScreen$lambda$40(MutableState<List<MailMessage>> mutableState) {
        MutableState<List<MailMessage>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MailBoxScreen$lambda$43(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MailBoxScreen$lambda$46(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MailBoxScreen$lambda$47(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<MailMessage, String> MailBoxScreen$lambda$49(MutableState<Pair<MailMessage, String>> mutableState) {
        MutableState<Pair<MailMessage, String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MailBoxScreen$lambda$52(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MailBoxScreen$lambda$53(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MailBoxScreen$lambda$55(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MailBoxScreen$lambda$56(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MailBoxScreen$lambda$58(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MailBoxScreen$lambda$59(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MailBoxScreen$lambda$61(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MailBoxScreen$lambda$62(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MailBoxScreen$lambda$64$lambda$63(MutableState $revealed$delegate, ActivityResult r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (r.getResultCode() == -1) {
            MailBoxScreen$lambda$47($revealed$delegate, true);
        }
        return Unit.INSTANCE;
    }
}
