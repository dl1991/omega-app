package com.openminis.app.ui.terminal;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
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
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeftKt;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.automirrored.filled.KeyboardTabKt;
import androidx.compose.material.icons.filled.BrushKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.EjectKt;
import androidx.compose.material.icons.filled.KeyboardArrowDownKt;
import androidx.compose.material.icons.filled.KeyboardArrowUpKt;
import androidx.compose.material.icons.filled.KeyboardHideKt;
import androidx.compose.material.icons.outlined.CancelKt;
import androidx.compose.material.icons.outlined.ContentCopyKt;
import androidx.compose.material.icons.outlined.KeyboardKt;
import androidx.compose.material.icons.outlined.PauseCircleKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import com.google.common.base.Ascii;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.sandbox.TerminalSession;
import com.openminis.app.terminal.MinisOpenUrlBroker;
import com.openminis.app.ui.components.HardwareKeyboardKt;
import com.openminis.app.ui.components.UrlPreviewSheetKt;
import com.openminis.app.ui.terminal.canvas.TerminalInputController;
import com.openminis.app.ui.terminal.canvas.TerminalInputViewKt;
import com.openminis.app.ui.terminal.canvas.TerminalNativeViewKt;
import com.openminis.app.ui.terminal.emulator.TerminalEmulator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: TerminalScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a;\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0012\u001a#\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0014\"\u0004\b\u0000\u0010\u0015*\b\u0012\u0004\u0012\u0002H\u00150\u0016H\u0003¢\u0006\u0002\u0010\u0017\u001a)\u0010\u0018\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0003¢\u0006\u0002\u0010\u001b\u001a5\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0003¢\u0006\u0004\b\"\u0010#\u001a\u0018\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002\u001ao\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\n012\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\n01H\u0003¢\u0006\u0002\u00105\u001aE\u00106\u001a\u00020\n2\u0006\u00107\u001a\u00020\u00102\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u00109\u001a\u00020+2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0003¢\u0006\u0002\u0010:\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006;²\u0006\n\u0010*\u001a\u00020+X\u008a\u008e\u0002²\u0006\n\u0010<\u001a\u00020=X\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u0004\u0018\u00010\u0010X\u008a\u008e\u0002²\u0006\f\u0010?\u001a\u0004\u0018\u00010@X\u008a\u0084\u0002"}, d2 = {"TerminalBg", "Landroidx/compose/ui/graphics/Color;", "J", "TerminalFg", "TerminalGreen", "AccessoryBg", "AccButtonBg", "AccButtonActive", "TopButtonBg", "TerminalScreen", "", "terminalSession", "Lcom/openminis/app/sandbox/TerminalSession;", "onBack", "Lkotlin/Function0;", "initCommand", "", "sessionId", "(Lcom/openminis/app/sandbox/TerminalSession;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "collectAsStateEffect", "Landroidx/compose/runtime/State;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/StateFlow;", "(Lkotlinx/coroutines/flow/StateFlow;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "TerminalTopBar", "onClose", "onClear", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CircularIconButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "contentDescription", "tint", "onClick", "CircularIconButton-FNF3uiM", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "copyAllToClipboard", "context", "Landroid/content/Context;", "emulator", "Lcom/openminis/app/ui/terminal/emulator/TerminalEmulator;", "KeyboardAccessoryBar", "ctrlActive", "", "keyboardVisible", "onCtrlToggle", "onToggleKeyboard", "onCopyAll", "onSendRaw", "Lkotlin/Function1;", "", "onArrow", "", "(ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "QuickCommandButton", "label", "iconText", "isActive", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "clearVersion", "", "previewUrl", "pendingUrl", "Landroid/net/Uri;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TerminalScreenKt {
    private static final long TerminalBg = ColorKt.Color(4278190080L);
    private static final long TerminalFg = ColorKt.Color(4292138196L);
    private static final long TerminalGreen = OmegaTokens.INSTANCE.m9415getOk0d7_KjU();
    private static final long AccessoryBg = ColorKt.Color(4280229663L);
    private static final long AccButtonBg = ColorKt.Color(4282400832L);
    private static final long AccButtonActive = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
    private static final long TopButtonBg = ColorKt.Color(4281084974L);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircularIconButton_FNF3uiM$lambda$58(ImageVector imageVector, String str, long j, Function0 function0, int i, Composer composer, int i2) {
        m12650CircularIconButtonFNF3uiM(imageVector, str, j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeyboardAccessoryBar$lambda$84(boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, Function1 function3, Function1 function4, int i, Composer composer, int i2) {
        KeyboardAccessoryBar(z, z2, function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickCommandButton$lambda$86(String str, ImageVector imageVector, String str2, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        QuickCommandButton(str, imageVector, str2, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$52(TerminalSession terminalSession, Function0 function0, String str, String str2, int i, int i2, Composer composer, int i3) {
        TerminalScreen(terminalSession, function0, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalTopBar$lambda$56(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        TerminalTopBar(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x037b  */
    /* JADX WARN: Code duplicated, block: B:133:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:134:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:145:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:148:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:149:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:152:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:155:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:156:0x0502  */
    /* JADX WARN: Code duplicated, block: B:160:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:163:0x0603  */
    /* JADX WARN: Code duplicated, block: B:164:0x0609  */
    /* JADX WARN: Code duplicated, block: B:167:0x063c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0652 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:175:0x0733  */
    /* JADX WARN: Code duplicated, block: B:178:0x073f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0745  */
    /* JADX WARN: Code duplicated, block: B:182:0x0778  */
    /* JADX WARN: Code duplicated, block: B:185:0x078b  */
    /* JADX WARN: Code duplicated, block: B:186:0x078e  */
    /* JADX WARN: Code duplicated, block: B:190:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:194:0x0808 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:198:0x083a  */
    /* JADX WARN: Code duplicated, block: B:202:0x0846 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:210:0x08bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:214:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:217:0x09d1  */
    /* JADX WARN: Code duplicated, block: B:218:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:221:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:225:0x0a20 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:0x0a8b  */
    /* JADX WARN: Code duplicated, block: B:230:0x0a8d  */
    /* JADX WARN: Code duplicated, block: B:233:0x0a9c  */
    /* JADX WARN: Code duplicated, block: B:237:0x0aab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x0ae4  */
    /* JADX WARN: Code duplicated, block: B:245:0x0af3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:249:0x0bab  */
    /* JADX WARN: Code duplicated, block: B:252:0x0bb7  */
    /* JADX WARN: Code duplicated, block: B:253:0x0bbd  */
    /* JADX WARN: Code duplicated, block: B:256:0x0bee  */
    /* JADX WARN: Code duplicated, block: B:260:0x0c04 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:264:0x0c7a  */
    /* JADX WARN: Code duplicated, block: B:265:0x0c8c  */
    /* JADX WARN: Code duplicated, block: B:268:0x0cb6  */
    /* JADX WARN: Code duplicated, block: B:272:0x0cc6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x0d03  */
    /* JADX WARN: Code duplicated, block: B:280:0x0d0f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:284:0x0d45  */
    /* JADX WARN: Code duplicated, block: B:288:0x0d51 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:292:0x0d85  */
    /* JADX WARN: Code duplicated, block: B:296:0x0d91 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:300:0x0dd7  */
    /* JADX WARN: Code duplicated, block: B:301:0x0dda  */
    /* JADX WARN: Code duplicated, block: B:303:0x0df4  */
    /* JADX WARN: Code duplicated, block: B:304:0x0e02  */
    /* JADX WARN: Code duplicated, block: B:308:0x0e34  */
    public static final void TerminalScreen(final TerminalSession terminalSession, final Function0<Unit> onBack, String initCommand, String sessionId, Composer $composer, final int $changed, final int i) {
        String str;
        String str2;
        String sessionId2;
        String initCommand2;
        boolean invalid$iv;
        Object it$iv;
        Object it$iv2;
        Object it$iv3;
        final MutableState previewUrl$delegate;
        boolean invalid$iv2;
        TerminalScreenKt$TerminalScreen$8$1 value$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        CompositionLocalMap localMap$iv$iv2;
        boolean invalid$iv3;
        Object value$iv2;
        boolean invalid$iv4;
        Object value$iv3;
        boolean invalid$iv5;
        Object it$iv4;
        final MutableState ctrlActive$delegate;
        MutableState ctrlActive$delegate2;
        int compositeKeyHash$iv$iv4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        Composer $composer2;
        boolean z;
        boolean invalid$iv6;
        Object value$iv4;
        boolean invalid$iv7;
        Object value$iv5;
        int compositeKeyHash$iv$iv5;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv5;
        Object value$iv6;
        final MutableState ctrlActive$delegate3;
        boolean invalid$iv8;
        Object it$iv5;
        boolean invalid$iv9;
        Object it$iv6;
        boolean invalid$iv10;
        Object value$iv7;
        boolean invalid$iv11;
        Object it$iv7;
        String url;
        Object it$iv8;
        Intrinsics.checkNotNullParameter(terminalSession, "terminalSession");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-168475164);
        ComposerKt.sourceInformation($composer3, "C(TerminalScreen)P(3,1)97@4408L31,98@4471L7,99@4505L33,100@4555L24,101@4602L34,104@4709L105,104@4677L137,111@4923L133,111@4879L177,117@5167L22,118@5223L122,118@5194L151,125@5417L316,125@5396L337,160@7551L29,161@7621L71,161@7585L107,165@7721L52,165@7698L75,172@8026L126,172@8003L149,183@8623L42,184@8718L22,185@8772L206,185@8745L233,204@9631L4938:TerminalScreen.kt#7zctgg");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(terminalSession) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            str = initCommand;
        } else if (($changed & 384) == 0) {
            str = initCommand;
            $dirty |= $composer3.changed(str) ? 256 : 128;
        } else {
            str = initCommand;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            str2 = sessionId;
        } else if (($changed & 3072) == 0) {
            str2 = sessionId;
            $dirty |= $composer3.changed(str2) ? 2048 : 1024;
        } else {
            str2 = sessionId;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            initCommand2 = str;
            sessionId2 = str2;
            $composer2 = $composer3;
        } else {
            String initCommand3 = i2 != 0 ? null : str;
            sessionId2 = i3 != 0 ? null : str2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-168475164, $dirty2, -1, "com.openminis.app.ui.terminal.TerminalScreen (TerminalScreen.kt:96)");
            }
            $composer3.startReplaceGroup(-200088491);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = new TerminalEmulator(0, 0, 3, null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv9 = value$iv8;
            }
            final TerminalEmulator emulator = (TerminalEmulator) it$iv9;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            final TerminalInputController inputController = TerminalInputViewKt.rememberTerminalInputController($composer3, 0);
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-200082280);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv9);
                it$iv10 = value$iv9;
            }
            MutableState ctrlActive$delegate4 = (MutableState) it$iv10;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-200078785);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv12 = $composer3.changedInstance(terminalSession) | $composer3.changedInstance(emulator);
            Object it$iv11 = $composer3.rememberedValue();
            if (invalid$iv12 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = (Function2) new TerminalScreenKt$TerminalScreen$1$1(terminalSession, emulator, null);
                $composer3.updateRememberedValue(value$iv10);
                it$iv11 = value$iv10;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(terminalSession, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv11, $composer3, $dirty2 & 14);
            $composer3.startReplaceGroup(-200071909);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv13 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
            Object it$iv12 = $composer3.rememberedValue();
            if (invalid$iv13 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                Object value$iv11 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$8$lambda$7(emulator, terminalSession, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv11);
                it$iv12 = value$iv11;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(terminalSession, emulator, (Function1) it$iv12, $composer3, $dirty2 & 14);
            State clearVersion$delegate = collectAsStateEffect(terminalSession.getClearVersion(), $composer3, 0);
            Integer numValueOf = Integer.valueOf(TerminalScreen$lambda$9(clearVersion$delegate));
            $composer3.startReplaceGroup(-200062320);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv14 = $composer3.changed(clearVersion$delegate) | $composer3.changedInstance(emulator);
            Object it$iv13 = $composer3.rememberedValue();
            if (invalid$iv14 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = (Function2) new TerminalScreenKt$TerminalScreen$3$1(emulator, clearVersion$delegate, null);
                $composer3.updateRememberedValue(value$iv12);
                it$iv13 = value$iv12;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv13, $composer3, 0);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-200055918);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv15 = $composer3.changedInstance(terminalSession) | (($dirty2 & 7168) == 2048) | (($dirty2 & 896) == 256);
            TerminalScreenKt$TerminalScreen$4$1 value$iv13 = $composer3.rememberedValue();
            if (invalid$iv15 || value$iv13 == Composer.INSTANCE.getEmpty()) {
                value$iv13 = new TerminalScreenKt$TerminalScreen$4$1(terminalSession, sessionId2, initCommand3, null);
                $composer3.updateRememberedValue(value$iv13);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv13, $composer3, 6);
            boolean hasHardwareKeyboard = HardwareKeyboardKt.rememberHasHardwareKeyboard($composer3, 0);
            Boolean boolValueOf = Boolean.valueOf(hasHardwareKeyboard);
            $composer3.startReplaceGroup(-199985635);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv16 = $composer3.changed(hasHardwareKeyboard) | $composer3.changedInstance(inputController);
            Object it$iv14 = $composer3.rememberedValue();
            if (invalid$iv16) {
                initCommand2 = initCommand3;
            } else {
                initCommand2 = initCommand3;
                if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv14, $composer3, 0);
                Unit unit2 = Unit.INSTANCE;
                $composer3.startReplaceGroup(-199982454);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(terminalSession);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv14 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TerminalScreenKt.TerminalScreen$lambda$15$lambda$14(terminalSession, (DisposableEffectScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv14);
                    it$iv = value$iv14;
                }
                $composer3.endReplaceGroup();
                EffectsKt.DisposableEffect(unit2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv, $composer3, 6);
                Unit unit3 = Unit.INSTANCE;
                $composer3.startReplaceGroup(-199972620);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv15 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TerminalScreenKt.TerminalScreen$lambda$18$lambda$17((DisposableEffectScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv15);
                    it$iv2 = value$iv15;
                }
                $composer3.endReplaceGroup();
                EffectsKt.DisposableEffect(unit3, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv2, $composer3, 54);
                $composer3.startReplaceGroup(-199953600);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(value$iv16);
                    it$iv3 = value$iv16;
                }
                previewUrl$delegate = (MutableState) it$iv3;
                $composer3.endReplaceGroup();
                State pendingUrl$delegate = collectAsStateEffect(MinisOpenUrlBroker.INSTANCE.getPendingUrl(), $composer3, 0);
                Uri uriTerminalScreen$lambda$22 = TerminalScreen$lambda$22(pendingUrl$delegate);
                $composer3.startReplaceGroup(-199948668);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv2 = $composer3.changed(pendingUrl$delegate);
                value$iv = $composer3.rememberedValue();
                if (!invalid$iv2 || value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new TerminalScreenKt$TerminalScreen$8$1(pendingUrl$delegate, previewUrl$delegate, null);
                    $composer3.updateRememberedValue(value$iv);
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(uriTerminalScreen$lambda$22, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 0);
                float accessoryBarHeightDp = Dp.m7946constructorimpl(40);
                Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), TerminalBg, null, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function0 = constructor;
                    $composer3.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i4 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i5 = ((6 >> 6) & 112) | 6;
                    BoxScope $this$TerminalScreen_u24lambda_u2451 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -529994480, "C210@9950L10,207@9829L1986,254@12044L10,250@11882L941,284@13312L14,279@13116L1250:TerminalScreen.kt#7zctgg");
                    Modifier modifier$iv2 = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6))), 0.0f, 0.0f, 0.0f, accessoryBarHeightDp, 7, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function1 = constructor2;
                        $composer3.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    int i7 = ((0 >> 6) & 112) | 6;
                    ColumnScope $this$TerminalScreen_u24lambda_u2451_u24lambda_u2431 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1959913579, "C214@10073L41,215@10127L1678:TerminalScreen.kt#7zctgg");
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(52)), $composer3, 6);
                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$TerminalScreen_u24lambda_u2451_u24lambda_u2431, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        localMap$iv$iv2 = localMap$iv$iv;
                    } else {
                        localMap$iv$iv2 = localMap$iv$iv;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i9 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1552092275, "C222@10607L155,226@10792L34,220@10508L337,229@10911L683,228@10862L929:TerminalScreen.kt#7zctgg");
                        $composer3.startReplaceGroup(-1296991442);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        invalid$iv3 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                        value$iv2 = $composer3.rememberedValue();
                        if (!invalid$iv3 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$25$lambda$24(emulator, terminalSession, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                                }
                            };
                            $composer3.updateRememberedValue(value$iv2);
                        }
                        Function2 function5 = (Function2) value$iv2;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1296985643);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        invalid$iv4 = $composer3.changedInstance(inputController);
                        value$iv3 = $composer3.rememberedValue();
                        if (!invalid$iv4 || value$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$27$lambda$26(inputController);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        }
                        $composer3.endReplaceGroup();
                        TerminalNativeViewKt.TerminalNativeViewCompose(emulator, null, 0.0f, function5, (Function0) value$iv3, $composer3, 0, 6);
                        boolean applicationCursorKeys = emulator.getApplicationCursorKeys();
                        Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(1));
                        $composer3.startReplaceGroup(-1296981186);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        invalid$iv5 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                        it$iv4 = $composer3.rememberedValue();
                        if (!invalid$iv5 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                            ctrlActive$delegate = ctrlActive$delegate4;
                            Object value$iv17 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$29$lambda$28(emulator, terminalSession, ctrlActive$delegate, (byte[]) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv17);
                            it$iv4 = value$iv17;
                        } else {
                            ctrlActive$delegate = ctrlActive$delegate4;
                        }
                        $composer3.endReplaceGroup();
                        ctrlActive$delegate2 = ctrlActive$delegate;
                        TerminalInputViewKt.TerminalInputView((Function1) it$iv4, applicationCursorKeys, modifierM887size3ABfNKs, inputController, $composer3, 384, 0);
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
                        Modifier modifier$iv4 = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding($this$TerminalScreen_u24lambda_u2451.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getTopStart()), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6)), Dp.m7946constructorimpl(52)), TerminalBg, null, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                        int $changed$iv$iv4 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i11 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1961942746, "C259@12194L91,263@12313L485,258@12152L661:TerminalScreen.kt#7zctgg");
                        $composer3.startReplaceGroup(1587309903);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        $composer2 = $composer3;
                        boolean zChangedInstance = $composer2.changedInstance(terminalSession);
                        if (($dirty2 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        invalid$iv6 = zChangedInstance | z;
                        Object it$iv15 = $composer3.rememberedValue();
                        if (!invalid$iv6 || it$iv15 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$33$lambda$32(terminalSession, onBack);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv15;
                        }
                        Function0 function6 = (Function0) value$iv4;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1587314105);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        invalid$iv7 = $composer2.changedInstance(terminalSession) | $composer2.changedInstance(emulator);
                        Object it$iv16 = $composer3.rememberedValue();
                        if (!invalid$iv7 || it$iv16 == Composer.INSTANCE.getEmpty()) {
                            value$iv5 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$35$lambda$34(terminalSession, emulator);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        } else {
                            value$iv5 = it$iv16;
                        }
                        $composer3.endReplaceGroup();
                        TerminalTopBar(function6, (Function0) value$iv5, $composer3, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        Modifier modifier$iv5 = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPadding_androidKt.imePadding($this$TerminalScreen_u24lambda_u2451.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomCenter())), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer3, 6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function4 = constructor5;
                            $composer3.createNode(function4);
                        } else {
                            function4 = constructor5;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        int i13 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1963144740, "C289@13508L28,290@13573L155,294@13758L41,295@13829L130,299@13987L354,286@13353L1003:TerminalScreen.kt#7zctgg");
                        boolean zTerminalScreen$lambda$2 = TerminalScreen$lambda$2(ctrlActive$delegate2);
                        boolean zIsFocused = inputController.isFocused();
                        $composer3.startReplaceGroup(1587351888);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        value$iv6 = $composer3.rememberedValue();
                        if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                            ctrlActive$delegate3 = ctrlActive$delegate2;
                            value$iv6 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$38$lambda$37(ctrlActive$delegate3);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv6);
                        } else {
                            ctrlActive$delegate3 = ctrlActive$delegate2;
                        }
                        Function0 function7 = (Function0) value$iv6;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1587354095);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        invalid$iv8 = $composer3.changedInstance(inputController);
                        it$iv5 = $composer3.rememberedValue();
                        if (!invalid$iv8 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$40$lambda$39(inputController);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv18);
                            it$iv5 = value$iv18;
                        }
                        Function0 function8 = (Function0) it$iv5;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1587359901);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        invalid$iv9 = $composer3.changedInstance(context) | $composer3.changedInstance(emulator);
                        it$iv6 = $composer3.rememberedValue();
                        if (!invalid$iv9 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda25
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$42$lambda$41(context, emulator);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv19);
                            it$iv6 = value$iv19;
                        }
                        Function0 function9 = (Function0) it$iv6;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1587362262);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        invalid$iv10 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                        value$iv7 = $composer3.rememberedValue();
                        if (!invalid$iv10 || value$iv7 == Composer.INSTANCE.getEmpty()) {
                            value$iv7 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda26
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$44$lambda$43(emulator, terminalSession, (byte[]) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv7);
                        }
                        Function1 function10 = (Function1) value$iv7;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1587367542);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        invalid$iv11 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                        it$iv7 = $composer3.rememberedValue();
                        if (!invalid$iv11 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv20 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda27
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$46$lambda$45(emulator, terminalSession, ((Character) obj).charValue());
                                }
                            };
                            $composer3.updateRememberedValue(value$iv20);
                            it$iv7 = value$iv20;
                        }
                        $composer3.endReplaceGroup();
                        KeyboardAccessoryBar(zTerminalScreen$lambda$2, zIsFocused, function7, function8, function9, function10, (Function1) it$iv7, $composer3, 384);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        url = TerminalScreen$lambda$20(previewUrl$delegate);
                        $composer3.startReplaceGroup(-848239260);
                        ComposerKt.sourceInformation($composer3, "*312@14517L21,310@14445L108");
                        if (url == null) {
                            $composer3.startReplaceGroup(1587384169);
                            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                            it$iv8 = $composer3.rememberedValue();
                            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv21 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda28
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$50$lambda$49$lambda$48(previewUrl$delegate);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv21);
                                it$iv8 = value$iv21;
                            }
                            $composer3.endReplaceGroup();
                            UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv8, $composer3, 48);
                            Unit unit4 = Unit.INSTANCE;
                            Unit unit5 = Unit.INSTANCE;
                        }
                        $composer3.endReplaceGroup();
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
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i14 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    int i15 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1552092275, "C222@10607L155,226@10792L34,220@10508L337,229@10911L683,228@10862L929:TerminalScreen.kt#7zctgg");
                    $composer3.startReplaceGroup(-1296991442);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv3 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                    value$iv2 = $composer3.rememberedValue();
                    if (!invalid$iv3) {
                    }
                    value$iv2 = new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$25$lambda$24(emulator, terminalSession, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    Function2 function11 = (Function2) value$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1296985643);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv4 = $composer3.changedInstance(inputController);
                    value$iv3 = $composer3.rememberedValue();
                    if (!invalid$iv4) {
                    }
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$27$lambda$26(inputController);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                    $composer3.endReplaceGroup();
                    TerminalNativeViewKt.TerminalNativeViewCompose(emulator, null, 0.0f, function11, (Function0) value$iv3, $composer3, 0, 6);
                    boolean applicationCursorKeys2 = emulator.getApplicationCursorKeys();
                    Modifier modifierM887size3ABfNKs2 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(1));
                    $composer3.startReplaceGroup(-1296981186);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv5 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                    it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv5) {
                    }
                    ctrlActive$delegate = ctrlActive$delegate4;
                    Object value$iv110 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$29$lambda$28(emulator, terminalSession, ctrlActive$delegate, (byte[]) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv110);
                    it$iv4 = value$iv110;
                    $composer3.endReplaceGroup();
                    ctrlActive$delegate2 = ctrlActive$delegate;
                    TerminalInputViewKt.TerminalInputView((Function1) it$iv4, applicationCursorKeys2, modifierM887size3ABfNKs2, inputController, $composer3, 384, 0);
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
                    Modifier modifier$iv6 = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding($this$TerminalScreen_u24lambda_u2451.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getTopStart()), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6)), Dp.m7946constructorimpl(52)), TerminalBg, null, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv5 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                    int $changed$iv$iv6 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i16 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i17 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1961942746, "C259@12194L91,263@12313L485,258@12152L661:TerminalScreen.kt#7zctgg");
                    $composer3.startReplaceGroup(1587309903);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    $composer2 = $composer3;
                    boolean zChangedInstance2 = $composer2.changedInstance(terminalSession);
                    if (($dirty2 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv6 = zChangedInstance2 | z;
                    Object it$iv17 = $composer3.rememberedValue();
                    if (invalid$iv6) {
                    }
                    value$iv4 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$33$lambda$32(terminalSession, onBack);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    Function0 function12 = (Function0) value$iv4;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587314105);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv7 = $composer2.changedInstance(terminalSession) | $composer2.changedInstance(emulator);
                    Object it$iv18 = $composer3.rememberedValue();
                    if (invalid$iv7) {
                    }
                    value$iv5 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$35$lambda$34(terminalSession, emulator);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                    $composer3.endReplaceGroup();
                    TerminalTopBar(function12, (Function0) value$iv5, $composer3, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    Modifier modifier$iv7 = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPadding_androidKt.imePadding($this$TerminalScreen_u24lambda_u2451.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomCenter())), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer3, 6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv6 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                    int $changed$iv$iv7 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function4 = constructor5;
                        $composer3.createNode(function4);
                    } else {
                        function4 = constructor5;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash7);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i18 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    int i19 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1963144740, "C289@13508L28,290@13573L155,294@13758L41,295@13829L130,299@13987L354,286@13353L1003:TerminalScreen.kt#7zctgg");
                    boolean zTerminalScreen$lambda$3 = TerminalScreen$lambda$2(ctrlActive$delegate2);
                    boolean zIsFocused2 = inputController.isFocused();
                    $composer3.startReplaceGroup(1587351888);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    value$iv6 = $composer3.rememberedValue();
                    if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                        ctrlActive$delegate3 = ctrlActive$delegate2;
                        value$iv6 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$38$lambda$37(ctrlActive$delegate3);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv6);
                    } else {
                        ctrlActive$delegate3 = ctrlActive$delegate2;
                    }
                    Function0 function13 = (Function0) value$iv6;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587354095);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv8 = $composer3.changedInstance(inputController);
                    it$iv5 = $composer3.rememberedValue();
                    if (!invalid$iv8) {
                    }
                    Object value$iv111 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$40$lambda$39(inputController);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv111);
                    it$iv5 = value$iv111;
                    Function0 function14 = (Function0) it$iv5;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587359901);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv9 = $composer3.changedInstance(context) | $composer3.changedInstance(emulator);
                    it$iv6 = $composer3.rememberedValue();
                    if (!invalid$iv9) {
                    }
                    Object value$iv112 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$42$lambda$41(context, emulator);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv112);
                    it$iv6 = value$iv112;
                    Function0 function15 = (Function0) it$iv6;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587362262);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv10 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                    value$iv7 = $composer3.rememberedValue();
                    if (!invalid$iv10) {
                    }
                    value$iv7 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$44$lambda$43(emulator, terminalSession, (byte[]) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv7);
                    Function1 function16 = (Function1) value$iv7;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587367542);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv11 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                    it$iv7 = $composer3.rememberedValue();
                    if (!invalid$iv11) {
                    }
                    Object value$iv22 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$46$lambda$45(emulator, terminalSession, ((Character) obj).charValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv22);
                    it$iv7 = value$iv22;
                    $composer3.endReplaceGroup();
                    KeyboardAccessoryBar(zTerminalScreen$lambda$3, zIsFocused2, function13, function14, function15, function16, (Function1) it$iv7, $composer3, 384);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    url = TerminalScreen$lambda$20(previewUrl$delegate);
                    $composer3.startReplaceGroup(-848239260);
                    ComposerKt.sourceInformation($composer3, "*312@14517L21,310@14445L108");
                    if (url == null) {
                        $composer3.startReplaceGroup(1587384169);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        it$iv8 = $composer3.rememberedValue();
                        if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv23 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda28
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$50$lambda$49$lambda$48(previewUrl$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv23);
                            it$iv8 = value$iv23;
                        }
                        $composer3.endReplaceGroup();
                        UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv8, $composer3, 48);
                        Unit unit6 = Unit.INSTANCE;
                        Unit unit7 = Unit.INSTANCE;
                    }
                    $composer3.endReplaceGroup();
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
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i20 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i21 = ((6 >> 6) & 112) | 6;
                BoxScope $this$TerminalScreen_u24lambda_u2452 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -529994480, "C210@9950L10,207@9829L1986,254@12044L10,250@11882L941,284@13312L14,279@13116L1250:TerminalScreen.kt#7zctgg");
                Modifier modifier$iv8 = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6))), 0.0f, 0.0f, 0.0f, accessoryBarHeightDp, 7, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv8 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor2;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash8);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                int i22 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i23 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$TerminalScreen_u24lambda_u2451_u24lambda_u2432 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1959913579, "C214@10073L41,215@10127L1678:TerminalScreen.kt#7zctgg");
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(52)), $composer3, 6);
                Modifier modifier$iv9 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$TerminalScreen_u24lambda_u2451_u24lambda_u2432, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv7 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                int $changed$iv$iv9 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i110 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    int i111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1552092275, "C222@10607L155,226@10792L34,220@10508L337,229@10911L683,228@10862L929:TerminalScreen.kt#7zctgg");
                    $composer3.startReplaceGroup(-1296991442);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv3 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                    value$iv2 = $composer3.rememberedValue();
                    if (!invalid$iv3) {
                    }
                    value$iv2 = new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$25$lambda$24(emulator, terminalSession, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    Function2 function17 = (Function2) value$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1296985643);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv4 = $composer3.changedInstance(inputController);
                    value$iv3 = $composer3.rememberedValue();
                    if (!invalid$iv4) {
                    }
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$27$lambda$26(inputController);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                    $composer3.endReplaceGroup();
                    TerminalNativeViewKt.TerminalNativeViewCompose(emulator, null, 0.0f, function17, (Function0) value$iv3, $composer3, 0, 6);
                    boolean applicationCursorKeys3 = emulator.getApplicationCursorKeys();
                    Modifier modifierM887size3ABfNKs3 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(1));
                    $composer3.startReplaceGroup(-1296981186);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv5 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                    it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv5) {
                    }
                    ctrlActive$delegate = ctrlActive$delegate4;
                    Object value$iv113 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$29$lambda$28(emulator, terminalSession, ctrlActive$delegate, (byte[]) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv113);
                    it$iv4 = value$iv113;
                    $composer3.endReplaceGroup();
                    ctrlActive$delegate2 = ctrlActive$delegate;
                    TerminalInputViewKt.TerminalInputView((Function1) it$iv4, applicationCursorKeys3, modifierM887size3ABfNKs3, inputController, $composer3, 384, 0);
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
                    Modifier modifier$iv10 = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding($this$TerminalScreen_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getTopStart()), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6)), Dp.m7946constructorimpl(52)), TerminalBg, null, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv8 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                    int $changed$iv$iv10 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash10);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i112 = ($changed$iv$iv$iv10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    int i113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1961942746, "C259@12194L91,263@12313L485,258@12152L661:TerminalScreen.kt#7zctgg");
                    $composer3.startReplaceGroup(1587309903);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    $composer2 = $composer3;
                    boolean zChangedInstance3 = $composer2.changedInstance(terminalSession);
                    if (($dirty2 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv6 = zChangedInstance3 | z;
                    Object it$iv19 = $composer3.rememberedValue();
                    if (invalid$iv6) {
                    }
                    value$iv4 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$33$lambda$32(terminalSession, onBack);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    Function0 function18 = (Function0) value$iv4;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587314105);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv7 = $composer2.changedInstance(terminalSession) | $composer2.changedInstance(emulator);
                    Object it$iv110 = $composer3.rememberedValue();
                    if (invalid$iv7) {
                    }
                    value$iv5 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$35$lambda$34(terminalSession, emulator);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                    $composer3.endReplaceGroup();
                    TerminalTopBar(function18, (Function0) value$iv5, $composer3, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    Modifier modifier$iv11 = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPadding_androidKt.imePadding($this$TerminalScreen_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomCenter())), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer3, 6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv9 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                    int $changed$iv$iv11 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function4 = constructor5;
                        $composer3.createNode(function4);
                    } else {
                        function4 = constructor5;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash11);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                    int i114 = ($changed$iv$iv$iv11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                    int i115 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1963144740, "C289@13508L28,290@13573L155,294@13758L41,295@13829L130,299@13987L354,286@13353L1003:TerminalScreen.kt#7zctgg");
                    boolean zTerminalScreen$lambda$4 = TerminalScreen$lambda$2(ctrlActive$delegate2);
                    boolean zIsFocused3 = inputController.isFocused();
                    $composer3.startReplaceGroup(1587351888);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    value$iv6 = $composer3.rememberedValue();
                    if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                        ctrlActive$delegate3 = ctrlActive$delegate2;
                        value$iv6 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$38$lambda$37(ctrlActive$delegate3);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv6);
                    } else {
                        ctrlActive$delegate3 = ctrlActive$delegate2;
                    }
                    Function0 function19 = (Function0) value$iv6;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587354095);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv8 = $composer3.changedInstance(inputController);
                    it$iv5 = $composer3.rememberedValue();
                    if (!invalid$iv8) {
                    }
                    Object value$iv114 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$40$lambda$39(inputController);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv114);
                    it$iv5 = value$iv114;
                    Function0 function110 = (Function0) it$iv5;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587359901);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv9 = $composer3.changedInstance(context) | $composer3.changedInstance(emulator);
                    it$iv6 = $composer3.rememberedValue();
                    if (!invalid$iv9) {
                    }
                    Object value$iv115 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$42$lambda$41(context, emulator);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv115);
                    it$iv6 = value$iv115;
                    Function0 function111 = (Function0) it$iv6;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587362262);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv10 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                    value$iv7 = $composer3.rememberedValue();
                    if (!invalid$iv10) {
                    }
                    value$iv7 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$44$lambda$43(emulator, terminalSession, (byte[]) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv7);
                    Function1 function112 = (Function1) value$iv7;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587367542);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv11 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                    it$iv7 = $composer3.rememberedValue();
                    if (!invalid$iv11) {
                    }
                    Object value$iv24 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$46$lambda$45(emulator, terminalSession, ((Character) obj).charValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv24);
                    it$iv7 = value$iv24;
                    $composer3.endReplaceGroup();
                    KeyboardAccessoryBar(zTerminalScreen$lambda$4, zIsFocused3, function19, function110, function111, function112, (Function1) it$iv7, $composer3, 384);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    url = TerminalScreen$lambda$20(previewUrl$delegate);
                    $composer3.startReplaceGroup(-848239260);
                    ComposerKt.sourceInformation($composer3, "*312@14517L21,310@14445L108");
                    if (url == null) {
                        $composer3.startReplaceGroup(1587384169);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        it$iv8 = $composer3.rememberedValue();
                        if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv25 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda28
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$50$lambda$49$lambda$48(previewUrl$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv25);
                            it$iv8 = value$iv25;
                        }
                        $composer3.endReplaceGroup();
                        UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv8, $composer3, 48);
                        Unit unit8 = Unit.INSTANCE;
                        Unit unit9 = Unit.INSTANCE;
                    }
                    $composer3.endReplaceGroup();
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
                    localMap$iv$iv2 = localMap$iv$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash9);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i116 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                int i117 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1552092275, "C222@10607L155,226@10792L34,220@10508L337,229@10911L683,228@10862L929:TerminalScreen.kt#7zctgg");
                $composer3.startReplaceGroup(-1296991442);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv3 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                value$iv2 = $composer3.rememberedValue();
                if (!invalid$iv3) {
                }
                value$iv2 = new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$25$lambda$24(emulator, terminalSession, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                Function2 function113 = (Function2) value$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1296985643);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv4 = $composer3.changedInstance(inputController);
                value$iv3 = $composer3.rememberedValue();
                if (!invalid$iv4) {
                }
                value$iv3 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$27$lambda$26(inputController);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                $composer3.endReplaceGroup();
                TerminalNativeViewKt.TerminalNativeViewCompose(emulator, null, 0.0f, function113, (Function0) value$iv3, $composer3, 0, 6);
                boolean applicationCursorKeys4 = emulator.getApplicationCursorKeys();
                Modifier modifierM887size3ABfNKs4 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(1));
                $composer3.startReplaceGroup(-1296981186);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv5 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv5) {
                }
                ctrlActive$delegate = ctrlActive$delegate4;
                Object value$iv116 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$29$lambda$28(emulator, terminalSession, ctrlActive$delegate, (byte[]) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv116);
                it$iv4 = value$iv116;
                $composer3.endReplaceGroup();
                ctrlActive$delegate2 = ctrlActive$delegate;
                TerminalInputViewKt.TerminalInputView((Function1) it$iv4, applicationCursorKeys4, modifierM887size3ABfNKs4, inputController, $composer3, 384, 0);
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
                Modifier modifier$iv12 = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding($this$TerminalScreen_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getTopStart()), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6)), Dp.m7946constructorimpl(52)), TerminalBg, null, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv10 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv13 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                int $changed$iv$iv12 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv12);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function3 = constructor4;
                    $composer3.createNode(function3);
                } else {
                    function3 = constructor4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash12);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                int i118 = ($changed$iv$iv$iv12 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                int i119 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1961942746, "C259@12194L91,263@12313L485,258@12152L661:TerminalScreen.kt#7zctgg");
                $composer3.startReplaceGroup(1587309903);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                $composer2 = $composer3;
                boolean zChangedInstance4 = $composer2.changedInstance(terminalSession);
                if (($dirty2 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv6 = zChangedInstance4 | z;
                Object it$iv111 = $composer3.rememberedValue();
                if (invalid$iv6) {
                }
                value$iv4 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$33$lambda$32(terminalSession, onBack);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                Function0 function114 = (Function0) value$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587314105);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv7 = $composer2.changedInstance(terminalSession) | $composer2.changedInstance(emulator);
                Object it$iv112 = $composer3.rememberedValue();
                if (invalid$iv7) {
                }
                value$iv5 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$35$lambda$34(terminalSession, emulator);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                $composer3.endReplaceGroup();
                TerminalTopBar(function114, (Function0) value$iv5, $composer3, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Modifier modifier$iv13 = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPadding_androidKt.imePadding($this$TerminalScreen_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomCenter())), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer3, 6));
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv11 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv11, false);
                int $changed$iv$iv13 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function4 = constructor5;
                    $composer3.createNode(function4);
                } else {
                    function4 = constructor5;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash13);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                int i1110 = ($changed$iv$iv$iv13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                int i1111 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1963144740, "C289@13508L28,290@13573L155,294@13758L41,295@13829L130,299@13987L354,286@13353L1003:TerminalScreen.kt#7zctgg");
                boolean zTerminalScreen$lambda$5 = TerminalScreen$lambda$2(ctrlActive$delegate2);
                boolean zIsFocused4 = inputController.isFocused();
                $composer3.startReplaceGroup(1587351888);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                value$iv6 = $composer3.rememberedValue();
                if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                    ctrlActive$delegate3 = ctrlActive$delegate2;
                    value$iv6 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$38$lambda$37(ctrlActive$delegate3);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                } else {
                    ctrlActive$delegate3 = ctrlActive$delegate2;
                }
                Function0 function115 = (Function0) value$iv6;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587354095);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv8 = $composer3.changedInstance(inputController);
                it$iv5 = $composer3.rememberedValue();
                if (!invalid$iv8) {
                }
                Object value$iv117 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$40$lambda$39(inputController);
                    }
                };
                $composer3.updateRememberedValue(value$iv117);
                it$iv5 = value$iv117;
                Function0 function116 = (Function0) it$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587359901);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv9 = $composer3.changedInstance(context) | $composer3.changedInstance(emulator);
                it$iv6 = $composer3.rememberedValue();
                if (!invalid$iv9) {
                }
                Object value$iv118 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$42$lambda$41(context, emulator);
                    }
                };
                $composer3.updateRememberedValue(value$iv118);
                it$iv6 = value$iv118;
                Function0 function117 = (Function0) it$iv6;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587362262);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv10 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                value$iv7 = $composer3.rememberedValue();
                if (!invalid$iv10) {
                }
                value$iv7 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$44$lambda$43(emulator, terminalSession, (byte[]) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                Function1 function118 = (Function1) value$iv7;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587367542);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv11 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                it$iv7 = $composer3.rememberedValue();
                if (!invalid$iv11) {
                }
                Object value$iv26 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$46$lambda$45(emulator, terminalSession, ((Character) obj).charValue());
                    }
                };
                $composer3.updateRememberedValue(value$iv26);
                it$iv7 = value$iv26;
                $composer3.endReplaceGroup();
                KeyboardAccessoryBar(zTerminalScreen$lambda$5, zIsFocused4, function115, function116, function117, function118, (Function1) it$iv7, $composer3, 384);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                url = TerminalScreen$lambda$20(previewUrl$delegate);
                $composer3.startReplaceGroup(-848239260);
                ComposerKt.sourceInformation($composer3, "*312@14517L21,310@14445L108");
                if (url == null) {
                    $composer3.startReplaceGroup(1587384169);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    it$iv8 = $composer3.rememberedValue();
                    if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv27 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TerminalScreenKt.TerminalScreen$lambda$51$lambda$50$lambda$49$lambda$48(previewUrl$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv27);
                        it$iv8 = value$iv27;
                    }
                    $composer3.endReplaceGroup();
                    UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv8, $composer3, 48);
                    Unit unit10 = Unit.INSTANCE;
                    Unit unit11 = Unit.INSTANCE;
                }
                $composer3.endReplaceGroup();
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
            Object value$iv28 = (Function2) new TerminalScreenKt$TerminalScreen$5$1(hasHardwareKeyboard, inputController, null);
            $composer3.updateRememberedValue(value$iv28);
            it$iv14 = value$iv28;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv14, $composer3, 0);
            Unit unit12 = Unit.INSTANCE;
            $composer3.startReplaceGroup(-199982454);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            invalid$iv = $composer3.changedInstance(terminalSession);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv119 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TerminalScreenKt.TerminalScreen$lambda$15$lambda$14(terminalSession, (DisposableEffectScope) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv119);
            it$iv = value$iv119;
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(unit12, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv, $composer3, 6);
            Unit unit13 = Unit.INSTANCE;
            $composer3.startReplaceGroup(-199972620);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv120 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$18$lambda$17((DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv120);
                it$iv2 = value$iv120;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(unit13, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv2, $composer3, 54);
            $composer3.startReplaceGroup(-199953600);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv121 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv121);
                it$iv3 = value$iv121;
            }
            previewUrl$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            State pendingUrl$delegate2 = collectAsStateEffect(MinisOpenUrlBroker.INSTANCE.getPendingUrl(), $composer3, 0);
            Uri uriTerminalScreen$lambda$23 = TerminalScreen$lambda$22(pendingUrl$delegate2);
            $composer3.startReplaceGroup(-199948668);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            invalid$iv2 = $composer3.changed(pendingUrl$delegate2);
            value$iv = $composer3.rememberedValue();
            if (!invalid$iv2) {
            }
            value$iv = new TerminalScreenKt$TerminalScreen$8$1(pendingUrl$delegate2, previewUrl$delegate, null);
            $composer3.updateRememberedValue(value$iv);
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(uriTerminalScreen$lambda$23, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 0);
            float accessoryBarHeightDp2 = Dp.m7946constructorimpl(40);
            Modifier modifier$iv14 = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), TerminalBg, null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv12 = Alignment.INSTANCE.getTopStart();
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv12, false);
            int $changed$iv$iv14 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv14 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv14);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                int i24 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i25 = ((6 >> 6) & 112) | 6;
                BoxScope $this$TerminalScreen_u24lambda_u2453 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -529994480, "C210@9950L10,207@9829L1986,254@12044L10,250@11882L941,284@13312L14,279@13116L1250:TerminalScreen.kt#7zctgg");
                Modifier modifier$iv15 = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6))), 0.0f, 0.0f, 0.0f, accessoryBarHeightDp2, 7, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv15 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv15 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer3, modifier$iv15);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor2;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash15);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                int i26 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i27 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$TerminalScreen_u24lambda_u2451_u24lambda_u2433 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1959913579, "C214@10073L41,215@10127L1678:TerminalScreen.kt#7zctgg");
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(52)), $composer3, 6);
                Modifier modifier$iv16 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$TerminalScreen_u24lambda_u2451_u24lambda_u2433, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv13 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv13, false);
                int $changed$iv$iv16 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer3, modifier$iv16);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv16, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1112 = ($changed$iv$iv$iv16 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                    int i1113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1552092275, "C222@10607L155,226@10792L34,220@10508L337,229@10911L683,228@10862L929:TerminalScreen.kt#7zctgg");
                    $composer3.startReplaceGroup(-1296991442);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv3 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                    value$iv2 = $composer3.rememberedValue();
                    if (!invalid$iv3) {
                    }
                    value$iv2 = new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$25$lambda$24(emulator, terminalSession, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    Function2 function119 = (Function2) value$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1296985643);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv4 = $composer3.changedInstance(inputController);
                    value$iv3 = $composer3.rememberedValue();
                    if (!invalid$iv4) {
                    }
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$27$lambda$26(inputController);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                    $composer3.endReplaceGroup();
                    TerminalNativeViewKt.TerminalNativeViewCompose(emulator, null, 0.0f, function119, (Function0) value$iv3, $composer3, 0, 6);
                    boolean applicationCursorKeys5 = emulator.getApplicationCursorKeys();
                    Modifier modifierM887size3ABfNKs5 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(1));
                    $composer3.startReplaceGroup(-1296981186);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv5 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                    it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv5) {
                    }
                    ctrlActive$delegate = ctrlActive$delegate4;
                    Object value$iv1110 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$29$lambda$28(emulator, terminalSession, ctrlActive$delegate, (byte[]) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1110);
                    it$iv4 = value$iv1110;
                    $composer3.endReplaceGroup();
                    ctrlActive$delegate2 = ctrlActive$delegate;
                    TerminalInputViewKt.TerminalInputView((Function1) it$iv4, applicationCursorKeys5, modifierM887size3ABfNKs5, inputController, $composer3, 384, 0);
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
                    Modifier modifier$iv17 = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding($this$TerminalScreen_u24lambda_u2453.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getTopStart()), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6)), Dp.m7946constructorimpl(52)), TerminalBg, null, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv14 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv17 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv14, false);
                    int $changed$iv$iv17 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv16 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer3, modifier$iv17);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash17);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv17, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1114 = ($changed$iv$iv$iv17 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                    int i1115 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1961942746, "C259@12194L91,263@12313L485,258@12152L661:TerminalScreen.kt#7zctgg");
                    $composer3.startReplaceGroup(1587309903);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    $composer2 = $composer3;
                    boolean zChangedInstance5 = $composer2.changedInstance(terminalSession);
                    if (($dirty2 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv6 = zChangedInstance5 | z;
                    Object it$iv113 = $composer3.rememberedValue();
                    if (invalid$iv6) {
                    }
                    value$iv4 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$33$lambda$32(terminalSession, onBack);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    Function0 function1110 = (Function0) value$iv4;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587314105);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv7 = $composer2.changedInstance(terminalSession) | $composer2.changedInstance(emulator);
                    Object it$iv114 = $composer3.rememberedValue();
                    if (invalid$iv7) {
                    }
                    value$iv5 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$35$lambda$34(terminalSession, emulator);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                    $composer3.endReplaceGroup();
                    TerminalTopBar(function1110, (Function0) value$iv5, $composer3, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    Modifier modifier$iv18 = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPadding_androidKt.imePadding($this$TerminalScreen_u24lambda_u2453.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomCenter())), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer3, 6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv15 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv18 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv15, false);
                    int $changed$iv$iv18 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv17 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer3, modifier$iv18);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function4 = constructor5;
                        $composer3.createNode(function4);
                    } else {
                        function4 = constructor5;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash18);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv18, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1116 = ($changed$iv$iv$iv18 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                    int i1117 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1963144740, "C289@13508L28,290@13573L155,294@13758L41,295@13829L130,299@13987L354,286@13353L1003:TerminalScreen.kt#7zctgg");
                    boolean zTerminalScreen$lambda$6 = TerminalScreen$lambda$2(ctrlActive$delegate2);
                    boolean zIsFocused5 = inputController.isFocused();
                    $composer3.startReplaceGroup(1587351888);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    value$iv6 = $composer3.rememberedValue();
                    if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                        ctrlActive$delegate3 = ctrlActive$delegate2;
                        value$iv6 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$38$lambda$37(ctrlActive$delegate3);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv6);
                    } else {
                        ctrlActive$delegate3 = ctrlActive$delegate2;
                    }
                    Function0 function1111 = (Function0) value$iv6;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587354095);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv8 = $composer3.changedInstance(inputController);
                    it$iv5 = $composer3.rememberedValue();
                    if (!invalid$iv8) {
                    }
                    Object value$iv1111 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$40$lambda$39(inputController);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1111);
                    it$iv5 = value$iv1111;
                    Function0 function1112 = (Function0) it$iv5;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587359901);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv9 = $composer3.changedInstance(context) | $composer3.changedInstance(emulator);
                    it$iv6 = $composer3.rememberedValue();
                    if (!invalid$iv9) {
                    }
                    Object value$iv1112 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$42$lambda$41(context, emulator);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1112);
                    it$iv6 = value$iv1112;
                    Function0 function1113 = (Function0) it$iv6;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587362262);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv10 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                    value$iv7 = $composer3.rememberedValue();
                    if (!invalid$iv10) {
                    }
                    value$iv7 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$44$lambda$43(emulator, terminalSession, (byte[]) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv7);
                    Function1 function1114 = (Function1) value$iv7;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1587367542);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    invalid$iv11 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                    it$iv7 = $composer3.rememberedValue();
                    if (!invalid$iv11) {
                    }
                    Object value$iv29 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$46$lambda$45(emulator, terminalSession, ((Character) obj).charValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv29);
                    it$iv7 = value$iv29;
                    $composer3.endReplaceGroup();
                    KeyboardAccessoryBar(zTerminalScreen$lambda$6, zIsFocused5, function1111, function1112, function1113, function1114, (Function1) it$iv7, $composer3, 384);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    url = TerminalScreen$lambda$20(previewUrl$delegate);
                    $composer3.startReplaceGroup(-848239260);
                    ComposerKt.sourceInformation($composer3, "*312@14517L21,310@14445L108");
                    if (url == null) {
                        $composer3.startReplaceGroup(1587384169);
                        ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                        it$iv8 = $composer3.rememberedValue();
                        if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv210 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda28
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$50$lambda$49$lambda$48(previewUrl$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv210);
                            it$iv8 = value$iv210;
                        }
                        $composer3.endReplaceGroup();
                        UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv8, $composer3, 48);
                        Unit unit14 = Unit.INSTANCE;
                        Unit unit15 = Unit.INSTANCE;
                    }
                    $composer3.endReplaceGroup();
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
                    localMap$iv$iv2 = localMap$iv$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash16);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv16, ComposeUiNode.INSTANCE.getSetModifier());
                int i1118 = ($changed$iv$iv$iv16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
                int i1119 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1552092275, "C222@10607L155,226@10792L34,220@10508L337,229@10911L683,228@10862L929:TerminalScreen.kt#7zctgg");
                $composer3.startReplaceGroup(-1296991442);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv3 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                value$iv2 = $composer3.rememberedValue();
                if (!invalid$iv3) {
                }
                value$iv2 = new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$25$lambda$24(emulator, terminalSession, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                Function2 function1115 = (Function2) value$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1296985643);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv4 = $composer3.changedInstance(inputController);
                value$iv3 = $composer3.rememberedValue();
                if (!invalid$iv4) {
                }
                value$iv3 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$27$lambda$26(inputController);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                $composer3.endReplaceGroup();
                TerminalNativeViewKt.TerminalNativeViewCompose(emulator, null, 0.0f, function1115, (Function0) value$iv3, $composer3, 0, 6);
                boolean applicationCursorKeys6 = emulator.getApplicationCursorKeys();
                Modifier modifierM887size3ABfNKs6 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(1));
                $composer3.startReplaceGroup(-1296981186);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv5 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv5) {
                }
                ctrlActive$delegate = ctrlActive$delegate4;
                Object value$iv1113 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$29$lambda$28(emulator, terminalSession, ctrlActive$delegate, (byte[]) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv1113);
                it$iv4 = value$iv1113;
                $composer3.endReplaceGroup();
                ctrlActive$delegate2 = ctrlActive$delegate;
                TerminalInputViewKt.TerminalInputView((Function1) it$iv4, applicationCursorKeys6, modifierM887size3ABfNKs6, inputController, $composer3, 384, 0);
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
                Modifier modifier$iv19 = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding($this$TerminalScreen_u24lambda_u2453.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getTopStart()), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6)), Dp.m7946constructorimpl(52)), TerminalBg, null, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv16 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv19 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv16, false);
                int $changed$iv$iv19 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv18 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer3, modifier$iv19);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv19 = (($changed$iv$iv19 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function3 = constructor4;
                    $composer3.createNode(function3);
                } else {
                    function3 = constructor4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash19);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv19, ComposeUiNode.INSTANCE.getSetModifier());
                int i11110 = ($changed$iv$iv$iv19 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.INSTANCE;
                int i11111 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1961942746, "C259@12194L91,263@12313L485,258@12152L661:TerminalScreen.kt#7zctgg");
                $composer3.startReplaceGroup(1587309903);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                $composer2 = $composer3;
                boolean zChangedInstance6 = $composer2.changedInstance(terminalSession);
                if (($dirty2 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv6 = zChangedInstance6 | z;
                Object it$iv115 = $composer3.rememberedValue();
                if (invalid$iv6) {
                }
                value$iv4 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$33$lambda$32(terminalSession, onBack);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                Function0 function1116 = (Function0) value$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587314105);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv7 = $composer2.changedInstance(terminalSession) | $composer2.changedInstance(emulator);
                Object it$iv116 = $composer3.rememberedValue();
                if (invalid$iv7) {
                }
                value$iv5 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$35$lambda$34(terminalSession, emulator);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                $composer3.endReplaceGroup();
                TerminalTopBar(function1116, (Function0) value$iv5, $composer3, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Modifier modifier$iv110 = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPadding_androidKt.imePadding($this$TerminalScreen_u24lambda_u2453.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomCenter())), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer3, 6));
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv17 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv17, false);
                int $changed$iv$iv110 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv19 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv110);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv110 = (($changed$iv$iv110 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function4 = constructor5;
                    $composer3.createNode(function4);
                } else {
                    function4 = constructor5;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash110);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv110, ComposeUiNode.INSTANCE.getSetModifier());
                int i11112 = ($changed$iv$iv$iv110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.INSTANCE;
                int i11113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1963144740, "C289@13508L28,290@13573L155,294@13758L41,295@13829L130,299@13987L354,286@13353L1003:TerminalScreen.kt#7zctgg");
                boolean zTerminalScreen$lambda$7 = TerminalScreen$lambda$2(ctrlActive$delegate2);
                boolean zIsFocused6 = inputController.isFocused();
                $composer3.startReplaceGroup(1587351888);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                value$iv6 = $composer3.rememberedValue();
                if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                    ctrlActive$delegate3 = ctrlActive$delegate2;
                    value$iv6 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$38$lambda$37(ctrlActive$delegate3);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                } else {
                    ctrlActive$delegate3 = ctrlActive$delegate2;
                }
                Function0 function1117 = (Function0) value$iv6;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587354095);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv8 = $composer3.changedInstance(inputController);
                it$iv5 = $composer3.rememberedValue();
                if (!invalid$iv8) {
                }
                Object value$iv1114 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$40$lambda$39(inputController);
                    }
                };
                $composer3.updateRememberedValue(value$iv1114);
                it$iv5 = value$iv1114;
                Function0 function1118 = (Function0) it$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587359901);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv9 = $composer3.changedInstance(context) | $composer3.changedInstance(emulator);
                it$iv6 = $composer3.rememberedValue();
                if (!invalid$iv9) {
                }
                Object value$iv1115 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$42$lambda$41(context, emulator);
                    }
                };
                $composer3.updateRememberedValue(value$iv1115);
                it$iv6 = value$iv1115;
                Function0 function1119 = (Function0) it$iv6;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587362262);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv10 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                value$iv7 = $composer3.rememberedValue();
                if (!invalid$iv10) {
                }
                value$iv7 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$44$lambda$43(emulator, terminalSession, (byte[]) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                Function1 function11110 = (Function1) value$iv7;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587367542);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv11 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                it$iv7 = $composer3.rememberedValue();
                if (!invalid$iv11) {
                }
                Object value$iv211 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$46$lambda$45(emulator, terminalSession, ((Character) obj).charValue());
                    }
                };
                $composer3.updateRememberedValue(value$iv211);
                it$iv7 = value$iv211;
                $composer3.endReplaceGroup();
                KeyboardAccessoryBar(zTerminalScreen$lambda$7, zIsFocused6, function1117, function1118, function1119, function11110, (Function1) it$iv7, $composer3, 384);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                url = TerminalScreen$lambda$20(previewUrl$delegate);
                $composer3.startReplaceGroup(-848239260);
                ComposerKt.sourceInformation($composer3, "*312@14517L21,310@14445L108");
                if (url == null) {
                    $composer3.startReplaceGroup(1587384169);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    it$iv8 = $composer3.rememberedValue();
                    if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv212 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TerminalScreenKt.TerminalScreen$lambda$51$lambda$50$lambda$49$lambda$48(previewUrl$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv212);
                        it$iv8 = value$iv212;
                    }
                    $composer3.endReplaceGroup();
                    UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv8, $composer3, 48);
                    Unit unit16 = Unit.INSTANCE;
                    Unit unit17 = Unit.INSTANCE;
                }
                $composer3.endReplaceGroup();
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
                measurePolicy$iv2 = measurePolicy$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash14);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
            int i28 = ($changed$iv$iv$iv14 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i29 = ((6 >> 6) & 112) | 6;
            BoxScope $this$TerminalScreen_u24lambda_u2454 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -529994480, "C210@9950L10,207@9829L1986,254@12044L10,250@11882L941,284@13312L14,279@13116L1250:TerminalScreen.kt#7zctgg");
            Modifier modifier$iv111 = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6))), 0.0f, 0.0f, 0.0f, accessoryBarHeightDp2, 7, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv111 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv110 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv111 = (($changed$iv$iv111 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor2;
                $composer3.createNode(function1);
            } else {
                function1 = constructor2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash111);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv111, ComposeUiNode.INSTANCE.getSetModifier());
            int i210 = ($changed$iv$iv$iv111 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i211 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$TerminalScreen_u24lambda_u2451_u24lambda_u2434 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1959913579, "C214@10073L41,215@10127L1678:TerminalScreen.kt#7zctgg");
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(52)), $composer3, 6);
            Modifier modifier$iv112 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$TerminalScreen_u24lambda_u2451_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv18 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv18, false);
            int $changed$iv$iv112 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv112);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv112 = (($changed$iv$iv112 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor3;
                $composer3.createNode(function2);
            } else {
                function2 = constructor3;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv112, ComposeUiNode.INSTANCE.getSetModifier());
                int i11114 = ($changed$iv$iv$iv112 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.INSTANCE;
                int i11115 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1552092275, "C222@10607L155,226@10792L34,220@10508L337,229@10911L683,228@10862L929:TerminalScreen.kt#7zctgg");
                $composer3.startReplaceGroup(-1296991442);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv3 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                value$iv2 = $composer3.rememberedValue();
                if (!invalid$iv3) {
                }
                value$iv2 = new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$25$lambda$24(emulator, terminalSession, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                Function2 function11111 = (Function2) value$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1296985643);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv4 = $composer3.changedInstance(inputController);
                value$iv3 = $composer3.rememberedValue();
                if (!invalid$iv4) {
                }
                value$iv3 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$27$lambda$26(inputController);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                $composer3.endReplaceGroup();
                TerminalNativeViewKt.TerminalNativeViewCompose(emulator, null, 0.0f, function11111, (Function0) value$iv3, $composer3, 0, 6);
                boolean applicationCursorKeys7 = emulator.getApplicationCursorKeys();
                Modifier modifierM887size3ABfNKs7 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(1));
                $composer3.startReplaceGroup(-1296981186);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv5 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv5) {
                }
                ctrlActive$delegate = ctrlActive$delegate4;
                Object value$iv1116 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$29$lambda$28(emulator, terminalSession, ctrlActive$delegate, (byte[]) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv1116);
                it$iv4 = value$iv1116;
                $composer3.endReplaceGroup();
                ctrlActive$delegate2 = ctrlActive$delegate;
                TerminalInputViewKt.TerminalInputView((Function1) it$iv4, applicationCursorKeys7, modifierM887size3ABfNKs7, inputController, $composer3, 384, 0);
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
                Modifier modifier$iv113 = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding($this$TerminalScreen_u24lambda_u2454.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getTopStart()), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6)), Dp.m7946constructorimpl(52)), TerminalBg, null, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv19 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv113 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv19, false);
                int $changed$iv$iv113 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv113);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv113 = (($changed$iv$iv113 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function3 = constructor4;
                    $composer3.createNode(function3);
                } else {
                    function3 = constructor4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash113);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv113, ComposeUiNode.INSTANCE.getSetModifier());
                int i11116 = ($changed$iv$iv$iv113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.INSTANCE;
                int i11117 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1961942746, "C259@12194L91,263@12313L485,258@12152L661:TerminalScreen.kt#7zctgg");
                $composer3.startReplaceGroup(1587309903);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                $composer2 = $composer3;
                boolean zChangedInstance7 = $composer2.changedInstance(terminalSession);
                if (($dirty2 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv6 = zChangedInstance7 | z;
                Object it$iv117 = $composer3.rememberedValue();
                if (invalid$iv6) {
                }
                value$iv4 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$33$lambda$32(terminalSession, onBack);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                Function0 function11112 = (Function0) value$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587314105);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv7 = $composer2.changedInstance(terminalSession) | $composer2.changedInstance(emulator);
                Object it$iv118 = $composer3.rememberedValue();
                if (invalid$iv7) {
                }
                value$iv5 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$35$lambda$34(terminalSession, emulator);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                $composer3.endReplaceGroup();
                TerminalTopBar(function11112, (Function0) value$iv5, $composer3, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Modifier modifier$iv114 = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPadding_androidKt.imePadding($this$TerminalScreen_u24lambda_u2454.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomCenter())), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer3, 6));
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv110 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv110, false);
                int $changed$iv$iv114 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv112 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv114);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv114 = (($changed$iv$iv114 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function4 = constructor5;
                    $composer3.createNode(function4);
                } else {
                    function4 = constructor5;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash114);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv114, ComposeUiNode.INSTANCE.getSetModifier());
                int i11118 = ($changed$iv$iv$iv114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance111 = BoxScopeInstance.INSTANCE;
                int i11119 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1963144740, "C289@13508L28,290@13573L155,294@13758L41,295@13829L130,299@13987L354,286@13353L1003:TerminalScreen.kt#7zctgg");
                boolean zTerminalScreen$lambda$8 = TerminalScreen$lambda$2(ctrlActive$delegate2);
                boolean zIsFocused7 = inputController.isFocused();
                $composer3.startReplaceGroup(1587351888);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                value$iv6 = $composer3.rememberedValue();
                if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                    ctrlActive$delegate3 = ctrlActive$delegate2;
                    value$iv6 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$38$lambda$37(ctrlActive$delegate3);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                } else {
                    ctrlActive$delegate3 = ctrlActive$delegate2;
                }
                Function0 function11113 = (Function0) value$iv6;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587354095);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv8 = $composer3.changedInstance(inputController);
                it$iv5 = $composer3.rememberedValue();
                if (!invalid$iv8) {
                }
                Object value$iv1117 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$40$lambda$39(inputController);
                    }
                };
                $composer3.updateRememberedValue(value$iv1117);
                it$iv5 = value$iv1117;
                Function0 function11114 = (Function0) it$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587359901);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv9 = $composer3.changedInstance(context) | $composer3.changedInstance(emulator);
                it$iv6 = $composer3.rememberedValue();
                if (!invalid$iv9) {
                }
                Object value$iv1118 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$42$lambda$41(context, emulator);
                    }
                };
                $composer3.updateRememberedValue(value$iv1118);
                it$iv6 = value$iv1118;
                Function0 function11115 = (Function0) it$iv6;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587362262);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv10 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                value$iv7 = $composer3.rememberedValue();
                if (!invalid$iv10) {
                }
                value$iv7 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$44$lambda$43(emulator, terminalSession, (byte[]) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                Function1 function11116 = (Function1) value$iv7;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1587367542);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                invalid$iv11 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
                it$iv7 = $composer3.rememberedValue();
                if (!invalid$iv11) {
                }
                Object value$iv213 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$46$lambda$45(emulator, terminalSession, ((Character) obj).charValue());
                    }
                };
                $composer3.updateRememberedValue(value$iv213);
                it$iv7 = value$iv213;
                $composer3.endReplaceGroup();
                KeyboardAccessoryBar(zTerminalScreen$lambda$8, zIsFocused7, function11113, function11114, function11115, function11116, (Function1) it$iv7, $composer3, 384);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                url = TerminalScreen$lambda$20(previewUrl$delegate);
                $composer3.startReplaceGroup(-848239260);
                ComposerKt.sourceInformation($composer3, "*312@14517L21,310@14445L108");
                if (url == null) {
                    $composer3.startReplaceGroup(1587384169);
                    ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                    it$iv8 = $composer3.rememberedValue();
                    if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv214 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TerminalScreenKt.TerminalScreen$lambda$51$lambda$50$lambda$49$lambda$48(previewUrl$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv214);
                        it$iv8 = value$iv214;
                    }
                    $composer3.endReplaceGroup();
                    UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv8, $composer3, 48);
                    Unit unit18 = Unit.INSTANCE;
                    Unit unit19 = Unit.INSTANCE;
                }
                $composer3.endReplaceGroup();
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
                localMap$iv$iv2 = localMap$iv$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash112);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv112, ComposeUiNode.INSTANCE.getSetModifier());
            int i111110 = ($changed$iv$iv$iv112 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance112 = BoxScopeInstance.INSTANCE;
            int i111111 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1552092275, "C222@10607L155,226@10792L34,220@10508L337,229@10911L683,228@10862L929:TerminalScreen.kt#7zctgg");
            $composer3.startReplaceGroup(-1296991442);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            invalid$iv3 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
            value$iv2 = $composer3.rememberedValue();
            if (!invalid$iv3) {
            }
            value$iv2 = new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$25$lambda$24(emulator, terminalSession, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            };
            $composer3.updateRememberedValue(value$iv2);
            Function2 function11117 = (Function2) value$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1296985643);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            invalid$iv4 = $composer3.changedInstance(inputController);
            value$iv3 = $composer3.rememberedValue();
            if (!invalid$iv4) {
            }
            value$iv3 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$27$lambda$26(inputController);
                }
            };
            $composer3.updateRememberedValue(value$iv3);
            $composer3.endReplaceGroup();
            TerminalNativeViewKt.TerminalNativeViewCompose(emulator, null, 0.0f, function11117, (Function0) value$iv3, $composer3, 0, 6);
            boolean applicationCursorKeys8 = emulator.getApplicationCursorKeys();
            Modifier modifierM887size3ABfNKs8 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(1));
            $composer3.startReplaceGroup(-1296981186);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            invalid$iv5 = $composer3.changedInstance(emulator) | $composer3.changedInstance(terminalSession);
            it$iv4 = $composer3.rememberedValue();
            if (invalid$iv5) {
            }
            ctrlActive$delegate = ctrlActive$delegate4;
            Object value$iv1119 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$29$lambda$28(emulator, terminalSession, ctrlActive$delegate, (byte[]) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv1119);
            it$iv4 = value$iv1119;
            $composer3.endReplaceGroup();
            ctrlActive$delegate2 = ctrlActive$delegate;
            TerminalInputViewKt.TerminalInputView((Function1) it$iv4, applicationCursorKeys8, modifierM887size3ABfNKs8, inputController, $composer3, 384, 0);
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
            Modifier modifier$iv115 = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding($this$TerminalScreen_u24lambda_u2454.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getTopStart()), WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, $composer3, 6)), Dp.m7946constructorimpl(52)), TerminalBg, null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv111 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv115 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv111, false);
            int $changed$iv$iv115 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv113 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv115);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv115 = (($changed$iv$iv115 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function3 = constructor4;
                $composer3.createNode(function3);
            } else {
                function3 = constructor4;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash115);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv115, ComposeUiNode.INSTANCE.getSetModifier());
            int i111112 = ($changed$iv$iv$iv115 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance113 = BoxScopeInstance.INSTANCE;
            int i111113 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1961942746, "C259@12194L91,263@12313L485,258@12152L661:TerminalScreen.kt#7zctgg");
            $composer3.startReplaceGroup(1587309903);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            $composer2 = $composer3;
            boolean zChangedInstance8 = $composer2.changedInstance(terminalSession);
            if (($dirty2 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            invalid$iv6 = zChangedInstance8 | z;
            Object it$iv119 = $composer3.rememberedValue();
            if (invalid$iv6) {
            }
            value$iv4 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$33$lambda$32(terminalSession, onBack);
                }
            };
            $composer3.updateRememberedValue(value$iv4);
            Function0 function11118 = (Function0) value$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1587314105);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            invalid$iv7 = $composer2.changedInstance(terminalSession) | $composer2.changedInstance(emulator);
            Object it$iv1110 = $composer3.rememberedValue();
            if (invalid$iv7) {
            }
            value$iv5 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$36$lambda$35$lambda$34(terminalSession, emulator);
                }
            };
            $composer3.updateRememberedValue(value$iv5);
            $composer3.endReplaceGroup();
            TerminalTopBar(function11118, (Function0) value$iv5, $composer3, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier$iv116 = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPadding_androidKt.imePadding($this$TerminalScreen_u24lambda_u2454.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomCenter())), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer3, 6));
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv112 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv112, false);
            int $changed$iv$iv116 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv114 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv116);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv116 = (($changed$iv$iv116 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function4 = constructor5;
                $composer3.createNode(function4);
            } else {
                function4 = constructor5;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash116);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv116, ComposeUiNode.INSTANCE.getSetModifier());
            int i111114 = ($changed$iv$iv$iv116 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance114 = BoxScopeInstance.INSTANCE;
            int i111115 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1963144740, "C289@13508L28,290@13573L155,294@13758L41,295@13829L130,299@13987L354,286@13353L1003:TerminalScreen.kt#7zctgg");
            boolean zTerminalScreen$lambda$9 = TerminalScreen$lambda$2(ctrlActive$delegate2);
            boolean zIsFocused8 = inputController.isFocused();
            $composer3.startReplaceGroup(1587351888);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            value$iv6 = $composer3.rememberedValue();
            if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                ctrlActive$delegate3 = ctrlActive$delegate2;
                value$iv6 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$38$lambda$37(ctrlActive$delegate3);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
            } else {
                ctrlActive$delegate3 = ctrlActive$delegate2;
            }
            Function0 function11119 = (Function0) value$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1587354095);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            invalid$iv8 = $composer3.changedInstance(inputController);
            it$iv5 = $composer3.rememberedValue();
            if (!invalid$iv8) {
            }
            Object value$iv11110 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$40$lambda$39(inputController);
                }
            };
            $composer3.updateRememberedValue(value$iv11110);
            it$iv5 = value$iv11110;
            Function0 function111110 = (Function0) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1587359901);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            invalid$iv9 = $composer3.changedInstance(context) | $composer3.changedInstance(emulator);
            it$iv6 = $composer3.rememberedValue();
            if (!invalid$iv9) {
            }
            Object value$iv11111 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$42$lambda$41(context, emulator);
                }
            };
            $composer3.updateRememberedValue(value$iv11111);
            it$iv6 = value$iv11111;
            Function0 function111111 = (Function0) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1587362262);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            invalid$iv10 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
            value$iv7 = $composer3.rememberedValue();
            if (!invalid$iv10) {
            }
            value$iv7 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$44$lambda$43(emulator, terminalSession, (byte[]) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv7);
            Function1 function111112 = (Function1) value$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1587367542);
            ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
            invalid$iv11 = $composer2.changedInstance(emulator) | $composer2.changedInstance(terminalSession);
            it$iv7 = $composer3.rememberedValue();
            if (!invalid$iv11) {
            }
            Object value$iv215 = new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TerminalScreenKt.TerminalScreen$lambda$51$lambda$47$lambda$46$lambda$45(emulator, terminalSession, ((Character) obj).charValue());
                }
            };
            $composer3.updateRememberedValue(value$iv215);
            it$iv7 = value$iv215;
            $composer3.endReplaceGroup();
            KeyboardAccessoryBar(zTerminalScreen$lambda$9, zIsFocused8, function11119, function111110, function111111, function111112, (Function1) it$iv7, $composer3, 384);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            url = TerminalScreen$lambda$20(previewUrl$delegate);
            $composer3.startReplaceGroup(-848239260);
            ComposerKt.sourceInformation($composer3, "*312@14517L21,310@14445L108");
            if (url == null) {
                $composer3.startReplaceGroup(1587384169);
                ComposerKt.sourceInformation($composer3, "CC(remember):TerminalScreen.kt#9igjgp");
                it$iv8 = $composer3.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv216 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TerminalScreenKt.TerminalScreen$lambda$51$lambda$50$lambda$49$lambda$48(previewUrl$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv216);
                    it$iv8 = value$iv216;
                }
                $composer3.endReplaceGroup();
                UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv8, $composer3, 48);
                Unit unit110 = Unit.INSTANCE;
                Unit unit111 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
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
            final String str3 = initCommand2;
            final String str4 = sessionId2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.TerminalScreen$lambda$52(terminalSession, onBack, str3, str4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean TerminalScreen$lambda$2(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void TerminalScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult TerminalScreen$lambda$8$lambda$7(final TerminalEmulator $emulator, final TerminalSession $terminalSession, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        $emulator.setOnResponse(new Function1() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TerminalScreenKt.TerminalScreen$lambda$8$lambda$7$lambda$5($terminalSession, (byte[]) obj);
            }
        });
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$TerminalScreen$lambda$8$lambda$7$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $emulator.setOnResponse(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$8$lambda$7$lambda$5(TerminalSession $terminalSession, byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        $terminalSession.sendRawBytes(data);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TerminalScreen$lambda$9(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult TerminalScreen$lambda$15$lambda$14(final TerminalSession $terminalSession, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$TerminalScreen$lambda$15$lambda$14$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $terminalSession.stop();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult TerminalScreen$lambda$18$lambda$17(DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        MinisOpenUrlBroker.INSTANCE.setTerminalVisible(true);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$TerminalScreen$lambda$18$lambda$17$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                MinisOpenUrlBroker.INSTANCE.setTerminalVisible(false);
            }
        };
    }

    private static final String TerminalScreen$lambda$20(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri TerminalScreen$lambda$22(State<? extends Uri> state) {
        Object thisObj$iv = state.getValue();
        return (Uri) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$25$lambda$24(TerminalEmulator $emulator, TerminalSession $terminalSession, int cols, int rows) {
        $emulator.resize(cols, rows);
        $terminalSession.setWindowSize(cols, rows);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$27$lambda$26(TerminalInputController $inputController) {
        $inputController.requestFocus();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$51$lambda$31$lambda$30$lambda$29$lambda$28(TerminalEmulator $emulator, TerminalSession $terminalSession, MutableState $ctrlActive$delegate, byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        $emulator.setScrollOffset(0);
        if (TerminalScreen$lambda$2($ctrlActive$delegate) && bytes.length == 1) {
            char ch = Character.toUpperCase((char) bytes[0]);
            if ('A' <= ch && ch < '[') {
                $terminalSession.sendRawBytes(new byte[]{(byte) ((ch - 'A') + 1)});
                TerminalScreen$lambda$3($ctrlActive$delegate, false);
                return Unit.INSTANCE;
            }
        }
        $terminalSession.sendRawBytes(bytes);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$51$lambda$36$lambda$33$lambda$32(TerminalSession $terminalSession, Function0 $onBack) {
        $terminalSession.stop();
        $onBack.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$51$lambda$36$lambda$35$lambda$34(TerminalSession $terminalSession, TerminalEmulator $emulator) {
        $terminalSession.sendRawBytes(new byte[]{Ascii.NAK});
        $terminalSession.clearOutput();
        byte[] bytes = "\u001bc".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        TerminalEmulator.feed$default($emulator, bytes, 0, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$51$lambda$47$lambda$38$lambda$37(MutableState $ctrlActive$delegate) {
        TerminalScreen$lambda$3($ctrlActive$delegate, !TerminalScreen$lambda$2($ctrlActive$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$51$lambda$47$lambda$40$lambda$39(TerminalInputController $inputController) {
        if ($inputController.isFocused()) {
            $inputController.clearFocus();
        } else {
            $inputController.requestFocus();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$51$lambda$47$lambda$42$lambda$41(Context $context, TerminalEmulator $emulator) {
        copyAllToClipboard($context, $emulator);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$51$lambda$47$lambda$44$lambda$43(TerminalEmulator $emulator, TerminalSession $terminalSession, byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        $emulator.setScrollOffset(0);
        $terminalSession.sendRawBytes(bytes);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$51$lambda$47$lambda$46$lambda$45(TerminalEmulator $emulator, TerminalSession $terminalSession, char dir) {
        byte[] prefix;
        $emulator.setScrollOffset(0);
        if ($emulator.getApplicationCursorKeys()) {
            prefix = new byte[]{Ascii.ESC, 79};
        } else {
            prefix = new byte[]{Ascii.ESC, 91};
        }
        $terminalSession.sendRawBytes(ArraysKt.plus(prefix, new byte[]{(byte) dir}));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$51$lambda$50$lambda$49$lambda$48(MutableState $previewUrl$delegate) {
        $previewUrl$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final <T> State<T> collectAsStateEffect(StateFlow<? extends T> stateFlow, Composer $composer, int $changed) {
        $composer.startReplaceGroup(-553478288);
        ComposerKt.sourceInformation($composer, "C(collectAsStateEffect)321@14812L59,322@14897L32,322@14876L53:TerminalScreen.kt#7zctgg");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-553478288, $changed, -1, "com.openminis.app.ui.terminal.collectAsStateEffect (TerminalScreen.kt:320)");
        }
        $composer.startReplaceGroup(-73570897);
        ComposerKt.sourceInformation($composer, "CC(remember):TerminalScreen.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(stateFlow.getValue(), null, 2, null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        MutableState state = (MutableState) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-73568204);
        ComposerKt.sourceInformation($composer, "CC(remember):TerminalScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(stateFlow);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = (Function2) new TerminalScreenKt$collectAsStateEffect$1$1(stateFlow, state, null);
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        $composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(stateFlow, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv2, $composer, $changed & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return state;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x029c  */
    private static final void TerminalTopBar(final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(1553215604);
        ComposerKt.sourceInformation($composer2, "C(TerminalTopBar)P(1)333@15131L991:TerminalScreen.kt#7zctgg");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1553215604, $dirty2, -1, "com.openminis.app.ui.terminal.TerminalTopBar (TerminalScreen.kt:332)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), TerminalBg, null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((390 >> 6) & 112) | 6;
                RowScope $this$TerminalTopBar_u24lambda_u2455 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1857874969, "C342@15452L37,340@15359L203,346@15571L38,348@15636L39,347@15618L234,355@15861L38,358@16001L39,356@15908L208:TerminalScreen.kt#7zctgg");
                m12650CircularIconButtonFNF3uiM(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.common_close, $composer2, 0), TerminalFg, function0, $composer2, (($dirty2 << 9) & 7168) | 384);
                SpacerKt.Spacer(RowScope.weight$default($this$TerminalTopBar_u24lambda_u2455, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.terminal_title, $composer2, 0), (Modifier) null, TerminalFg, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, TerminalFontsKt.getJetBrainsMonoFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null), $composer2, 384, 0, 65530);
                SpacerKt.Spacer(RowScope.weight$default($this$TerminalTopBar_u24lambda_u2455, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
                m12650CircularIconButtonFNF3uiM(BrushKt.getBrush(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.terminal_clear, $composer2, 0), TerminalGreen, function1, $composer2, (($dirty2 << 6) & 7168) | 384);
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
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((390 >> 6) & 112) | 6;
            RowScope $this$TerminalTopBar_u24lambda_u2456 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1857874969, "C342@15452L37,340@15359L203,346@15571L38,348@15636L39,347@15618L234,355@15861L38,358@16001L39,356@15908L208:TerminalScreen.kt#7zctgg");
            m12650CircularIconButtonFNF3uiM(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.common_close, $composer2, 0), TerminalFg, function0, $composer2, (($dirty2 << 9) & 7168) | 384);
            SpacerKt.Spacer(RowScope.weight$default($this$TerminalTopBar_u24lambda_u2456, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.terminal_title, $composer2, 0), (Modifier) null, TerminalFg, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, TerminalFontsKt.getJetBrainsMonoFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null), $composer2, 384, 0, 65530);
            SpacerKt.Spacer(RowScope.weight$default($this$TerminalTopBar_u24lambda_u2456, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
            m12650CircularIconButtonFNF3uiM(BrushKt.getBrush(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.terminal_clear, $composer2, 0), TerminalGreen, function1, $composer2, (($dirty2 << 6) & 7168) | 384);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.TerminalTopBar$lambda$56(function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: CircularIconButton-FNF3uiM, reason: not valid java name */
    private static final void m12650CircularIconButtonFNF3uiM(final ImageVector icon, final String contentDescription, final long tint, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1522417570);
        ComposerKt.sourceInformation($composer2, "C(CircularIconButton)P(1!1,3:c#ui.graphics.Color)372@16275L406:TerminalScreen.kt#7zctgg");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(contentDescription) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(tint) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1522417570, $dirty, -1, "com.openminis.app.ui.terminal.CircularIconButton (TerminalScreen.kt:371)");
            }
            Modifier modifier$iv = ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), TopButtonBg, null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -2128261726, "C380@16505L170:TerminalScreen.kt#7zctgg");
            IconKt.m2682Iconww6aTOc(icon, contentDescription, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), tint, $composer2, ($dirty & 14) | 384 | ($dirty & 112) | (($dirty << 3) & 7168), 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.CircularIconButton_FNF3uiM$lambda$58(icon, contentDescription, tint, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void copyAllToClipboard(Context context, TerminalEmulator emulator) {
        Object objM13175constructorimpl;
        String text = emulator.copyableText();
        if (text.length() == 0) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager cb = (ClipboardManager) systemService;
            cb.setPrimaryClip(ClipData.newPlainText("Omega Shell", text));
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13182isSuccessimpl(objM13175constructorimpl)) {
            Toast.makeText(context, R.string.terminal_copied_all, 0).show();
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.error("TerminalScreen", "copy all (" + text.length() + " chars) failed: " + it);
            int i = R.string.image_copy_failed_toast;
            String message = it.getMessage();
            if (message == null) {
                message = it.getClass().getSimpleName();
            }
            Toast.makeText(context, context.getString(i, message), 0).show();
        }
    }

    private static final void KeyboardAccessoryBar(final boolean ctrlActive, final boolean keyboardVisible, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function1<? super byte[], Unit> function3, final Function1<? super Character, Unit> function4, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function5;
        Function0<ComposeUiNode> function6;
        Composer $composer2 = $composer.startRestartGroup(1447584160);
        ComposerKt.sourceInformation($composer2, "C(KeyboardAccessoryBar)P(!2,4,6,3,5)428@18250L21,429@18276L2576:TerminalScreen.kt#7zctgg");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(ctrlActive) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(keyboardVisible) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 1048576 : 524288;
        }
        int $dirty2 = $dirty;
        if ((599187 & $dirty2) != 599186 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1447584160, $dirty2, -1, "com.openminis.app.ui.terminal.KeyboardAccessoryBar (TerminalScreen.kt:427)");
            }
            ScrollState scrollState = ScrollKt.rememberScrollState(0, $composer2, 0, 1);
            Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), AccessoryBg, null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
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
                function5 = constructor;
                $composer2.createNode(function5);
            } else {
                function5 = constructor;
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
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1291861274, "C436@18502L2344:TerminalScreen.kt#7zctgg");
            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(ScrollKt.horizontalScroll$default(Modifier.INSTANCE, scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(6));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv2 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function6 = constructor2;
                $composer2.createNode(function6);
            } else {
                function6 = constructor2;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -872501451, "C444@18834L105,443@18794L293,451@19277L42,450@19237L173,455@19461L32,455@19419L74,456@19574L32,456@19502L104,462@20013L32,462@19973L72,463@20054L89,464@20219L16,464@20152L83,465@20313L16,465@20244L85,466@20419L16,466@20338L97,467@20526L16,467@20444L98,468@20607L32,468@20551L88,469@20702L32,469@20648L86,470@20804L32,470@20743L93:TerminalScreen.kt#7zctgg");
            QuickCommandButton(StringResources_androidKt.stringResource(keyboardVisible ? R.string.terminal_hide_keyboard : R.string.terminal_show_keyboard, $composer2, 0), keyboardVisible ? KeyboardHideKt.getKeyboardHide(Icons.INSTANCE.getDefault()) : KeyboardKt.getKeyboard(Icons.Outlined.INSTANCE), null, false, function1, $composer2, ($dirty2 << 3) & 57344, 12);
            QuickCommandButton(StringResources_androidKt.stringResource(R.string.terminal_copy_all, $composer2, 0), ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE), null, false, function2, $composer2, $dirty2 & 57344, 12);
            $composer2.startReplaceGroup(-1967788524);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 458752) == 131072;
            Object value$iv = $composer2.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.KeyboardAccessoryBar$lambda$83$lambda$82$lambda$63$lambda$62(function3);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            }
            $composer2.endReplaceGroup();
            QuickCommandButton("Esc", null, "⎋", false, (Function0) value$iv, $composer2, 390, 10);
            ImageVector keyboardTab = KeyboardTabKt.getKeyboardTab(Icons.AutoMirrored.Filled.INSTANCE);
            $composer2.startReplaceGroup(-1967784908);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 458752) == 131072;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.KeyboardAccessoryBar$lambda$83$lambda$82$lambda$65$lambda$64(function3);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer2.endReplaceGroup();
            QuickCommandButton("Tab", keyboardTab, null, false, (Function0) it$iv, $composer2, 6, 12);
            $composer2.startReplaceGroup(-1967770860);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv3 = ($dirty2 & 458752) == 131072;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.KeyboardAccessoryBar$lambda$83$lambda$82$lambda$67$lambda$66(function3);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            $composer2.endReplaceGroup();
            QuickCommandButton("⏎", null, "⏎", false, (Function0) it$iv2, $composer2, 390, 10);
            QuickCommandButton("Ctrl", null, "^", ctrlActive, function0, $composer2, (($dirty2 << 9) & 7168) | 390 | (($dirty2 << 6) & 57344), 2);
            ImageVector keyboardArrowUp = KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault());
            $composer2.startReplaceGroup(-1967764284);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv4 = ($dirty2 & 3670016) == 1048576;
            Object value$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || value$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.KeyboardAccessoryBar$lambda$83$lambda$82$lambda$69$lambda$68(function4);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
            }
            $composer2.endReplaceGroup();
            QuickCommandButton("↑", keyboardArrowUp, null, false, (Function0) value$iv4, $composer2, 6, 12);
            ImageVector keyboardArrowDown = KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault());
            $composer2.startReplaceGroup(-1967761276);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv5 = ($dirty2 & 3670016) == 1048576;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.KeyboardAccessoryBar$lambda$83$lambda$82$lambda$71$lambda$70(function4);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv3 = value$iv5;
            }
            $composer2.endReplaceGroup();
            QuickCommandButton("↓", keyboardArrowDown, null, false, (Function0) it$iv3, $composer2, 6, 12);
            ImageVector keyboardArrowLeft = KeyboardArrowLeftKt.getKeyboardArrowLeft(Icons.AutoMirrored.Filled.INSTANCE);
            $composer2.startReplaceGroup(-1967757884);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv6 = ($dirty2 & 3670016) == 1048576;
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.KeyboardAccessoryBar$lambda$83$lambda$82$lambda$73$lambda$72(function4);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                it$iv4 = value$iv6;
            }
            $composer2.endReplaceGroup();
            QuickCommandButton("←", keyboardArrowLeft, null, false, (Function0) it$iv4, $composer2, 6, 12);
            ImageVector keyboardArrowRight = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
            $composer2.startReplaceGroup(-1967754460);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv7 = (3670016 & $dirty2) == 1048576;
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.KeyboardAccessoryBar$lambda$83$lambda$82$lambda$75$lambda$74(function4);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                it$iv5 = value$iv7;
            }
            $composer2.endReplaceGroup();
            QuickCommandButton("→", keyboardArrowRight, null, false, (Function0) it$iv5, $composer2, 6, 12);
            ImageVector cancel = CancelKt.getCancel(Icons.Outlined.INSTANCE);
            $composer2.startReplaceGroup(-1967751852);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv8 = ($dirty2 & 458752) == 131072;
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.KeyboardAccessoryBar$lambda$83$lambda$82$lambda$77$lambda$76(function3);
                    }
                };
                $composer2.updateRememberedValue(value$iv8);
                it$iv6 = value$iv8;
            }
            $composer2.endReplaceGroup();
            QuickCommandButton("C-c", cancel, null, false, (Function0) it$iv6, $composer2, 6, 12);
            ImageVector eject = EjectKt.getEject(Icons.INSTANCE.getDefault());
            $composer2.startReplaceGroup(-1967748812);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv9 = ($dirty2 & 458752) == 131072;
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv9 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.KeyboardAccessoryBar$lambda$83$lambda$82$lambda$79$lambda$78(function3);
                    }
                };
                $composer2.updateRememberedValue(value$iv9);
                it$iv7 = value$iv9;
            }
            $composer2.endReplaceGroup();
            QuickCommandButton("C-d", eject, null, false, (Function0) it$iv7, $composer2, 6, 12);
            ImageVector pauseCircle = PauseCircleKt.getPauseCircle(Icons.Outlined.INSTANCE);
            $composer2.startReplaceGroup(-1967745548);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv10 = ($dirty2 & 458752) == 131072;
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv10 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.KeyboardAccessoryBar$lambda$83$lambda$82$lambda$81$lambda$80(function3);
                    }
                };
                $composer2.updateRememberedValue(value$iv10);
                it$iv8 = value$iv10;
            }
            $composer2.endReplaceGroup();
            QuickCommandButton("C-z", pauseCircle, null, false, (Function0) it$iv8, $composer2, 6, 12);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.KeyboardAccessoryBar$lambda$84(ctrlActive, keyboardVisible, function0, function1, function2, function3, function4, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeyboardAccessoryBar$lambda$83$lambda$82$lambda$63$lambda$62(Function1 $onSendRaw) {
        $onSendRaw.invoke(new byte[]{Ascii.ESC});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeyboardAccessoryBar$lambda$83$lambda$82$lambda$65$lambda$64(Function1 $onSendRaw) {
        $onSendRaw.invoke(new byte[]{9});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeyboardAccessoryBar$lambda$83$lambda$82$lambda$67$lambda$66(Function1 $onSendRaw) {
        $onSendRaw.invoke(new byte[]{Ascii.CR});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeyboardAccessoryBar$lambda$83$lambda$82$lambda$69$lambda$68(Function1 $onArrow) {
        $onArrow.invoke('A');
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeyboardAccessoryBar$lambda$83$lambda$82$lambda$71$lambda$70(Function1 $onArrow) {
        $onArrow.invoke('B');
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeyboardAccessoryBar$lambda$83$lambda$82$lambda$73$lambda$72(Function1 $onArrow) {
        $onArrow.invoke('D');
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeyboardAccessoryBar$lambda$83$lambda$82$lambda$75$lambda$74(Function1 $onArrow) {
        $onArrow.invoke('C');
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeyboardAccessoryBar$lambda$83$lambda$82$lambda$77$lambda$76(Function1 $onSendRaw) {
        $onSendRaw.invoke(new byte[]{3});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeyboardAccessoryBar$lambda$83$lambda$82$lambda$79$lambda$78(Function1 $onSendRaw) {
        $onSendRaw.invoke(new byte[]{4});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeyboardAccessoryBar$lambda$83$lambda$82$lambda$81$lambda$80(Function1 $onSendRaw) {
        $onSendRaw.invoke(new byte[]{Ascii.SUB});
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0280  */
    /* JADX WARN: Code duplicated, block: B:102:0x0284  */
    /* JADX WARN: Code duplicated, block: B:103:0x0303  */
    /* JADX WARN: Code duplicated, block: B:106:0x039d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0247  */
    private static final void QuickCommandButton(final String label, ImageVector icon, String iconText, boolean isActive, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        ImageVector imageVector;
        String str;
        boolean z;
        boolean isActive2;
        ImageVector icon2;
        String iconText2;
        Composer $composer2 = $composer.startRestartGroup(2004914952);
        ComposerKt.sourceInformation($composer2, "C(QuickCommandButton)P(3)485@21162L714:TerminalScreen.kt#7zctgg");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            imageVector = icon;
        } else if (($changed & 48) == 0) {
            imageVector = icon;
            $dirty |= $composer2.changed(imageVector) ? 32 : 16;
        } else {
            imageVector = icon;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            str = iconText;
        } else if (($changed & 384) == 0) {
            str = iconText;
            $dirty |= $composer2.changed(str) ? 256 : 128;
        } else {
            str = iconText;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            z = isActive;
        } else if (($changed & 3072) == 0) {
            z = isActive;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = isActive;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            icon2 = imageVector;
            isActive2 = z;
            iconText2 = str;
        } else {
            ImageVector icon3 = i2 != 0 ? null : imageVector;
            String iconText3 = i3 != 0 ? null : str;
            boolean isActive3 = i4 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2004914952, $dirty, -1, "com.openminis.app.ui.terminal.QuickCommandButton (TerminalScreen.kt:482)");
            }
            long bg = isActive3 ? AccButtonActive : AccButtonBg;
            long fg = isActive3 ? Color.INSTANCE.m5240getWhite0d7_KjU() : TerminalGreen;
            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), bg, null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(10), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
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
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                isActive2 = isActive3;
            } else {
                isActive2 = isActive3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i6 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 121988574, "C499@21758L112:TerminalScreen.kt#7zctgg");
                if (icon3 != null) {
                    $composer2.startReplaceGroup(122013993);
                    ComposerKt.sourceInformation($composer2, "496@21545L60");
                    IconKt.m2682Iconww6aTOc(icon3, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), fg, $composer2, (($dirty >> 3) & 14) | 432, 0);
                    $composer2.endReplaceGroup();
                } else if (iconText3 != null) {
                    $composer2.startReplaceGroup(1943601602);
                    ComposerKt.sourceInformation($composer2, "497@21638L101");
                    TextKt.m3225Text4IGK_g(iconText3, (Modifier) null, fg, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, TerminalFontsKt.getJetBrainsMonoFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null), $composer2, ($dirty >> 6) & 14, 0, 65530);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(122214501);
                    $composer2.endReplaceGroup();
                }
                TextKt.m3225Text4IGK_g(label, (Modifier) null, fg, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, TerminalFontsKt.getJetBrainsMonoFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null), $composer2, $dirty & 14, 3072, 57338);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                icon2 = icon3;
                iconText2 = iconText3;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i8 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 121988574, "C499@21758L112:TerminalScreen.kt#7zctgg");
            if (icon3 != null) {
                $composer2.startReplaceGroup(122013993);
                ComposerKt.sourceInformation($composer2, "496@21545L60");
                IconKt.m2682Iconww6aTOc(icon3, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), fg, $composer2, (($dirty >> 3) & 14) | 432, 0);
                $composer2.endReplaceGroup();
            } else if (iconText3 != null) {
                $composer2.startReplaceGroup(1943601602);
                ComposerKt.sourceInformation($composer2, "497@21638L101");
                TextKt.m3225Text4IGK_g(iconText3, (Modifier) null, fg, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, TerminalFontsKt.getJetBrainsMonoFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null), $composer2, ($dirty >> 6) & 14, 0, 65530);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(122214501);
                $composer2.endReplaceGroup();
            }
            TextKt.m3225Text4IGK_g(label, (Modifier) null, fg, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, TerminalFontsKt.getJetBrainsMonoFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null), $composer2, $dirty & 14, 3072, 57338);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            icon2 = icon3;
            iconText2 = iconText3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final ImageVector imageVector2 = icon2;
            final String str2 = iconText2;
            final boolean z2 = isActive2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.QuickCommandButton$lambda$86(label, imageVector2, str2, z2, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
