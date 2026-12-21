package com.openminis.app.ui.browser;

import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebStorage;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.common.Scopes;
import com.openminis.app.R;
import com.openminis.app.agent.userask.UserAskSettingsSpec;
import com.openminis.app.browser.BrowserHistoryStore;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.SiteCookieCleaner;
import com.openminis.app.browser.UserAgentProfile;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.util.BringIntoViewOnFocusKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: BrowserSettingsSheet.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002\u001a±\u0001\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00192\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010$H\u0003¢\u0006\u0002\u0010%\u001a\u001a\u0010&\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\bH\u0002\u001a\u0015\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\bH\u0003¢\u0006\u0002\u0010)\"\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"&\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*²\u0006\n\u0010\u0015\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u000b\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010/\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\f\u00104\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\f\u00105\u001a\u0004\u0018\u000106X\u008a\u0084\u0002"}, d2 = {"BrowserSettingsSheet", "", "tabPool", "Lcom/openminis/app/browser/BrowserTabPool;", "onDismiss", "Lkotlin/Function0;", "(Lcom/openminis/app/browser/BrowserTabPool;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "displayUA", "", Scopes.PROFILE, "Lcom/openminis/app/browser/UserAgentProfile;", "customUA", "notSetPlaceholder", "VIEWPORT_MIN", "", "VIEWPORT_MAX", "VIEWPORT_UA_BREAKPOINT", "viewportPresets", "", "Lkotlin/Triple;", "ViewportSection", "selectedProfile", "viewportMode", "Lcom/openminis/app/ui/browser/ViewportMode;", "isCustomActive", "", "widthText", "heightText", "showEditor", "onWidthChange", "Lkotlin/Function1;", "onHeightChange", "onSelectDefault", "onSelectCustom", "onApply", "onPreset", "Lkotlin/Function2;", "(Lcom/openminis/app/browser/BrowserTabPool;Lcom/openminis/app/browser/UserAgentProfile;Lcom/openminis/app/ui/browser/ViewportMode;ZLjava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "uaMismatchWarning", "UaMismatchBanner", "message", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "showClearConfirm", "idleTimeoutText", "customWidthFromPool", "customHeightFromPool", "viewportWidthText", "viewportHeightText", "showCustomViewportEditor", "cookieFilterText", "cookieRevision", "cookieDeleteFailed", "cookieSection", "Lcom/openminis/app/browser/SiteCookieCleaner$SectionState;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BrowserSettingsSheetKt {
    private static final int VIEWPORT_MAX = 4096;
    private static final int VIEWPORT_MIN = 200;
    private static final int VIEWPORT_UA_BREAKPOINT = 768;
    private static final List<Triple<String, Integer, Integer>> viewportPresets = CollectionsKt.listOf((Object[]) new Triple[]{new Triple("Phone", 412, 915), new Triple("Phone Pro", 430, 932), new Triple("Tablet", 820, 1180), new Triple("Laptop", 1280, 800), new Triple("Desktop", Integer.valueOf(UserAskSettingsSpec.MAX_TIMEOUT_MINUTES), 900), new Triple("Full HD", 1920, 1080)});

    /* JADX INFO: compiled from: BrowserSettingsSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserAgentProfile.values().length];
            try {
                iArr[UserAgentProfile.CUSTOM.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UserAgentProfile.MOBILE_CHROME.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UserAgentProfile.DESKTOP_CHROME.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserSettingsSheet$lambda$42(BrowserTabPool browserTabPool, Function0 function0, int i, Composer composer, int i2) {
        BrowserSettingsSheet(browserTabPool, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UaMismatchBanner$lambda$54(String str, int i, Composer composer, int i2) {
        UaMismatchBanner(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewportSection$lambda$52(BrowserTabPool browserTabPool, UserAgentProfile userAgentProfile, ViewportMode viewportMode, boolean z, String str, String str2, boolean z2, Function1 function1, Function1 function2, Function0 function0, Function0 function3, Function0 function4, Function2 function5, int i, int i2, Composer composer, int i3) {
        ViewportSection(browserTabPool, userAgentProfile, viewportMode, z, str, str2, z2, function1, function2, function0, function3, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    public static final void BrowserSettingsSheet(final BrowserTabPool tabPool, final Function0<Unit> onDismiss, Composer $composer, final int $changed) {
        Composer $composer2;
        final MutableState showClearConfirm$delegate;
        UserAgentProfile userAgentProfileValueOf;
        Intrinsics.checkNotNullParameter(tabPool, "tabPool");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(455314239);
        ComposerKt.sourceInformation($composer3, "C(BrowserSettingsSheet)P(1)77@3411L59,78@3502L7,79@3526L96,81@3651L260,88@3932L75,89@4036L34,90@4098L220,98@4344L24,102@4590L16,103@4668L16,104@4714L129,107@4874L132,115@5427L138,118@5602L51,121@5753L31,128@6195L33,129@6259L42,130@6326L79,131@6514L116,131@6431L199,138@6731L15025,135@6636L15120,448@21838L28,451@22089L1142,472@23261L165,447@21794L1643:BrowserSettingsSheet.kt#3hn1to");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(tabPool) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(455314239, $dirty2, -1, "com.openminis.app.ui.browser.BrowserSettingsSheet (BrowserSettingsSheet.kt:76)");
            }
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer3, 6, 2);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            $composer3.startReplaceGroup(495896606);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = context.getSharedPreferences("browser_prefs", 0);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            SharedPreferences prefs = (SharedPreferences) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(495900770);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                String it = prefs.getString("user_agent_profile", "MOBILE_CHROME");
                if (it != null) {
                    try {
                        userAgentProfileValueOf = UserAgentProfile.valueOf(it);
                    } catch (Exception e) {
                        userAgentProfileValueOf = null;
                    }
                    if (userAgentProfileValueOf == null) {
                        userAgentProfileValueOf = UserAgentProfile.MOBILE_CHROME;
                    }
                } else {
                    userAgentProfileValueOf = UserAgentProfile.MOBILE_CHROME;
                }
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(userAgentProfileValueOf, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState selectedProfile$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(495909577);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                String string = prefs.getString("custom_user_agent", "");
                if (string == null) {
                    string = "";
                }
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(string, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState customUA$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(495912864);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState showClearConfirm$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(495915034);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(prefs.getInt(BrowserTabPool.PREF_IDLE_TIMEOUT_MINUTES, 15)), null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState idleTimeoutText$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer3.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
            }
            CoroutineScope coroutineScope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            State customWidthFromPool$delegate = SnapshotStateKt.collectAsState(tabPool.getCustomViewportWidth(), null, $composer3, 0, 1);
            State customHeightFromPool$delegate = SnapshotStateKt.collectAsState(tabPool.getCustomViewportHeight(), null, $composer3, 0, 1);
            int iBrowserSettingsSheet$lambda$14 = BrowserSettingsSheet$lambda$14(customWidthFromPool$delegate);
            $composer3.startReplaceGroup(495934655);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(iBrowserSettingsSheet$lambda$14);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(BrowserSettingsSheet$lambda$14(customWidthFromPool$delegate) > 0 ? String.valueOf(BrowserSettingsSheet$lambda$14(customWidthFromPool$delegate)) : "", null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            MutableState viewportWidthText$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            int iBrowserSettingsSheet$lambda$15 = BrowserSettingsSheet$lambda$15(customHeightFromPool$delegate);
            $composer3.startReplaceGroup(495939778);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(iBrowserSettingsSheet$lambda$15);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(BrowserSettingsSheet$lambda$15(customHeightFromPool$delegate) > 0 ? String.valueOf(BrowserSettingsSheet$lambda$15(customHeightFromPool$delegate)) : "", null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            MutableState viewportHeightText$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            boolean isCustomViewportActive = BrowserSettingsSheet$lambda$14(customWidthFromPool$delegate) > 0 && BrowserSettingsSheet$lambda$15(customHeightFromPool$delegate) > 0;
            $composer3.startReplaceGroup(495957480);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(isCustomViewportActive);
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(isCustomViewportActive ? ViewportMode.CUSTOM : ViewportMode.DEFAULT, null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            MutableState viewportMode$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(495962993);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(isCustomViewportActive), null, 2, null);
                $composer3.updateRememberedValue(value$iv9);
                it$iv9 = value$iv9;
            }
            MutableState showCustomViewportEditor$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(495967805);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv10);
                it$iv10 = value$iv10;
            }
            MutableState cookieFilterText$delegate = (MutableState) it$iv10;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(495981951);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object it$iv11 = $composer3.rememberedValue();
            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv11 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(value$iv11);
                it$iv11 = value$iv11;
            }
            MutableIntState cookieRevision$delegate = (MutableIntState) it$iv11;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(495984008);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object it$iv12 = $composer3.rememberedValue();
            if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv12);
                it$iv12 = value$iv12;
            }
            MutableState cookieDeleteFailed$delegate = (MutableState) it$iv12;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(495986189);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object it$iv13 = $composer3.rememberedValue();
            if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                Object value$iv13 = BrowserHistoryStore.INSTANCE.getInstance(context);
                $composer3.updateRememberedValue(value$iv13);
                it$iv13 = value$iv13;
            }
            BrowserHistoryStore cookieHistory = (BrowserHistoryStore) it$iv13;
            $composer3.endReplaceGroup();
            Integer numValueOf = Integer.valueOf(BrowserSettingsSheet$lambda$32(cookieRevision$delegate));
            $composer3.startReplaceGroup(495992242);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changedInstance(cookieHistory);
            Object it$iv14 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv14 == Composer.INSTANCE.getEmpty()) {
                Object value$iv14 = (Function2) new BrowserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1(cookieHistory, null);
                $composer3.updateRememberedValue(value$iv14);
                it$iv14 = value$iv14;
            }
            $composer3.endReplaceGroup();
            State cookieSection$delegate = SnapshotStateKt.produceState((Object) null, numValueOf, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) it$iv14, $composer3, 6);
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetState, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1808781118, true, new AnonymousClass1(prefs, tabPool, isCustomViewportActive, viewportWidthText$delegate, viewportHeightText$delegate, viewportMode$delegate, coroutineScope, onDismiss, customUA$delegate, selectedProfile$delegate, showCustomViewportEditor$delegate, idleTimeoutText$delegate, cookieSection$delegate, cookieFilterText$delegate, cookieDeleteFailed$delegate, cookieRevision$delegate, showClearConfirm$delegate2), $composer3, 54), $composer3, ($dirty2 >> 3) & 14, 384, 4090);
            if (BrowserSettingsSheet$lambda$9(showClearConfirm$delegate2)) {
                $composer3.startReplaceGroup(496482522);
                ComposerKt.sourceInformation($composer3, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
                Object it$iv15 = $composer3.rememberedValue();
                if (it$iv15 == Composer.INSTANCE.getEmpty()) {
                    showClearConfirm$delegate = showClearConfirm$delegate2;
                    Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$41$lambda$40(showClearConfirm$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv15);
                    it$iv15 = value$iv15;
                } else {
                    showClearConfirm$delegate = showClearConfirm$delegate2;
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv15, ComposableLambdaKt.rememberComposableLambda(-574680628, true, new AnonymousClass3(coroutineScope, showClearConfirm$delegate, cookieDeleteFailed$delegate, cookieRevision$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(1322298830, true, new AnonymousClass4(showClearConfirm$delegate), $composer3, 54), null, ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10287getLambda10$app_githubDebug(), ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10288getLambda11$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            } else {
                $composer2 = $composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$42(tabPool, onDismiss, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserAgentProfile BrowserSettingsSheet$lambda$3(MutableState<UserAgentProfile> mutableState) {
        MutableState<UserAgentProfile> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSettingsSheet$lambda$4(MutableState<UserAgentProfile> mutableState, UserAgentProfile userAgentProfile) {
        mutableState.setValue(userAgentProfile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BrowserSettingsSheet$lambda$6(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSettingsSheet$lambda$7(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSettingsSheet$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean BrowserSettingsSheet$lambda$9(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BrowserSettingsSheet$lambda$12(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSettingsSheet$lambda$13(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final int BrowserSettingsSheet$lambda$14(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    private static final int BrowserSettingsSheet$lambda$15(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BrowserSettingsSheet$lambda$17(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSettingsSheet$lambda$18(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BrowserSettingsSheet$lambda$20(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSettingsSheet$lambda$21(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewportMode BrowserSettingsSheet$lambda$23(MutableState<ViewportMode> mutableState) {
        MutableState<ViewportMode> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSettingsSheet$lambda$24(MutableState<ViewportMode> mutableState, ViewportMode viewportMode) {
        mutableState.setValue(viewportMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BrowserSettingsSheet$lambda$26(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSettingsSheet$lambda$27(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BrowserSettingsSheet$lambda$29(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserSettingsSheet$lambda$30(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BrowserSettingsSheet$lambda$32(MutableIntState $cookieRevision$delegate) {
        MutableIntState $this$getValue$iv = $cookieRevision$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BrowserSettingsSheet$lambda$35(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SiteCookieCleaner.SectionState BrowserSettingsSheet$lambda$39(State<SiteCookieCleaner.SectionState> state) {
        Object thisObj$iv = state.getValue();
        return (SiteCookieCleaner.SectionState) thisObj$iv;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserSettingsSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $cookieDeleteFailed$delegate;
        final /* synthetic */ MutableState<String> $cookieFilterText$delegate;
        final /* synthetic */ MutableIntState $cookieRevision$delegate;
        final /* synthetic */ State<SiteCookieCleaner.SectionState> $cookieSection$delegate;
        final /* synthetic */ CoroutineScope $coroutineScope;
        final /* synthetic */ MutableState<String> $customUA$delegate;
        final /* synthetic */ MutableState<String> $idleTimeoutText$delegate;
        final /* synthetic */ boolean $isCustomViewportActive;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ SharedPreferences $prefs;
        final /* synthetic */ MutableState<UserAgentProfile> $selectedProfile$delegate;
        final /* synthetic */ MutableState<Boolean> $showClearConfirm$delegate;
        final /* synthetic */ MutableState<Boolean> $showCustomViewportEditor$delegate;
        final /* synthetic */ BrowserTabPool $tabPool;
        final /* synthetic */ MutableState<String> $viewportHeightText$delegate;
        final /* synthetic */ MutableState<ViewportMode> $viewportMode$delegate;
        final /* synthetic */ MutableState<String> $viewportWidthText$delegate;

        /* JADX INFO: renamed from: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$WhenMappings */
        /* JADX INFO: compiled from: BrowserSettingsSheet.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[UserAgentProfile.values().length];
                try {
                    iArr[UserAgentProfile.MOBILE_CHROME.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[UserAgentProfile.DESKTOP_CHROME.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[UserAgentProfile.CUSTOM.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        AnonymousClass1(SharedPreferences sharedPreferences, BrowserTabPool browserTabPool, boolean z, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<ViewportMode> mutableState3, CoroutineScope coroutineScope, Function0<Unit> function0, MutableState<String> mutableState4, MutableState<UserAgentProfile> mutableState5, MutableState<Boolean> mutableState6, MutableState<String> mutableState7, State<SiteCookieCleaner.SectionState> state, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableIntState mutableIntState, MutableState<Boolean> mutableState10) {
            this.$prefs = sharedPreferences;
            this.$tabPool = browserTabPool;
            this.$isCustomViewportActive = z;
            this.$viewportWidthText$delegate = mutableState;
            this.$viewportHeightText$delegate = mutableState2;
            this.$viewportMode$delegate = mutableState3;
            this.$coroutineScope = coroutineScope;
            this.$onDismiss = function0;
            this.$customUA$delegate = mutableState4;
            this.$selectedProfile$delegate = mutableState5;
            this.$showCustomViewportEditor$delegate = mutableState6;
            this.$idleTimeoutText$delegate = mutableState7;
            this.$cookieSection$delegate = state;
            this.$cookieFilterText$delegate = mutableState8;
            this.$cookieDeleteFailed$delegate = mutableState9;
            this.$cookieRevision$delegate = mutableIntState;
            this.$showClearConfirm$delegate = mutableState10;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:68:0x057e  */
        /* JADX WARN: Code duplicated, block: B:69:0x0581  */
        /* JADX WARN: Code duplicated, block: B:80:0x06c1  */
        /* JADX WARN: Code duplicated, block: B:83:0x06cd  */
        /* JADX WARN: Code duplicated, block: B:84:0x06d3  */
        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            final BrowserTabPool browserTabPool;
            final MutableState<ViewportMode> mutableState;
            Function0<ComposeUiNode> function2;
            final MutableState<String> mutableState2;
            List allDomains;
            List value$iv;
            final MutableState<String> mutableState3;
            final MutableState<String> mutableState4;
            String str;
            int i;
            Function0<ComposeUiNode> function3;
            CompositionLocalMap localMap$iv$iv;
            MeasurePolicy measurePolicy$iv;
            boolean z;
            final BrowserTabPool browserTabPool2;
            boolean invalid$iv;
            Object value$iv2;
            BrowserTabPool browserTabPool3;
            int compositeKeyHash$iv$iv;
            Function0<ComposeUiNode> constructor;
            Function0<ComposeUiNode> function4;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C151@7447L21,139@6741L15009:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1808781118, $changed, -1, "com.openminis.app.ui.browser.BrowserSettingsSheet.<anonymous> (BrowserSettingsSheet.kt:139)");
            }
            Modifier modifier$iv = WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.imePadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(32), 7, null));
            final SharedPreferences sharedPreferences = this.$prefs;
            BrowserTabPool browserTabPool4 = this.$tabPool;
            boolean z2 = this.$isCustomViewportActive;
            MutableState<String> mutableState5 = this.$viewportWidthText$delegate;
            final MutableState<String> mutableState6 = this.$viewportHeightText$delegate;
            MutableState<ViewportMode> mutableState7 = this.$viewportMode$delegate;
            CoroutineScope coroutineScope = this.$coroutineScope;
            Function0<Unit> function5 = this.$onDismiss;
            final MutableState<String> mutableState8 = this.$customUA$delegate;
            final MutableState<UserAgentProfile> mutableState9 = this.$selectedProfile$delegate;
            final MutableState<Boolean> mutableState10 = this.$showCustomViewportEditor$delegate;
            MutableState<String> mutableState11 = this.$idleTimeoutText$delegate;
            State<SiteCookieCleaner.SectionState> state = this.$cookieSection$delegate;
            MutableState<String> mutableState12 = this.$cookieFilterText$delegate;
            MutableState<String> mutableState13 = this.$cookieDeleteFailed$delegate;
            final MutableIntState mutableIntState = this.$cookieRevision$delegate;
            final MutableState<Boolean> mutableState14 = this.$showClearConfirm$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            CoroutineScope coroutineScope2 = coroutineScope;
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            String str2 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            MutableState<String> mutableState15 = mutableState5;
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor2;
                $composer.createNode(function0);
            } else {
                function0 = constructor2;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
            MutableState<ViewportMode> mutableState16 = mutableState7;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -473121673, "C157@7644L541,170@8199L30,174@8297L52,175@8389L10,173@8275L200,178@8488L29,180@8555L52,237@11355L30,238@11398L19,239@11430L30,250@11948L64,251@12047L65,252@12148L505,263@12688L722,276@13438L778,291@14245L396,242@11560L3096,302@14670L30,303@14713L19,304@14745L30,308@14850L54,309@14944L10,307@14828L202,312@15043L29,314@15107L59,317@15412L10,318@15472L11,313@15085L430,320@15528L29,321@15570L1376,346@16960L30,347@17003L19,348@17035L30,352@17145L55,353@17240L10,351@17123L203,356@17339L29,361@17604L212,435@21435L29,438@21521L27,437@21478L262:BrowserSettingsSheet.kt#3hn1to");
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            Function0<ComposeUiNode> function6 = function0;
            String str4 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Object obj = "C89@4557L9:Column.kt#2w3rfo";
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor3;
                $composer.createNode(function1);
            } else {
                function1 = constructor3;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
            BrowserTabPool browserTabPool5 = browserTabPool4;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
            String str5 = "C101@5233L9:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i5 = ((390 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2441_u24lambda_u240 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 594552722, "C162@7823L47,163@7914L10,161@7797L264,167@8078L93:BrowserSettingsSheet.kt#3hn1to");
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_title, $composer, 0), RowScope.weight$default($this$invoke_u24lambda_u2441_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65500);
            MinisButtonKt.MinisTextButton(function5, null, false, null, null, null, null, null, null, ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10286getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_user_agent, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            String notSetPlaceholder = StringResources_androidKt.stringResource(R.string.browser_settings_ua_not_set, $composer, 0);
            $composer.startReplaceGroup(1647324986);
            ComposerKt.sourceInformation($composer, "*182@8692L329,188@9119L1341");
            Iterator<UserAgentProfile> it = UserAgentProfile.getEntries().iterator();
            while (it.hasNext()) {
                final UserAgentProfile profile = it.next();
                switch (WhenMappings.$EnumSwitchMapping$0[profile.ordinal()]) {
                    case 1:
                        i = R.string.browser_settings_ua_mobile_chrome;
                        break;
                    case 2:
                        i = R.string.browser_settings_ua_desktop_chrome;
                        break;
                    case 3:
                        i = R.string.browser_settings_ua_custom;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                String label = StringResources_androidKt.stringResource(i, $composer, 0);
                String uaSubtitle = BrowserSettingsSheetKt.displayUA(profile, BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$6(mutableState8), notSetPlaceholder);
                String notSetPlaceholder2 = notSetPlaceholder;
                Modifier modifier$iv3 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, str4);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv3 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                Iterator<UserAgentProfile> it2 = it;
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                String str6 = str4;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str3);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor4;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor4;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
                String str7 = str3;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    localMap$iv$iv = localMap$iv$iv4;
                    measurePolicy$iv = measurePolicy$iv4;
                } else {
                    localMap$iv$iv = localMap$iv$iv4;
                    measurePolicy$iv = measurePolicy$iv4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str5);
                    int i7 = ((390 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2441_u24lambda_u244 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 596128049, "C196@9473L366,194@9363L499,204@9883L559:BrowserSettingsSheet.kt#3hn1to");
                    if (BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$3(mutableState9) == profile) {
                        z = true;
                    } else {
                        z = false;
                    }
                    $composer.startReplaceGroup(1127611401);
                    ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
                    browserTabPool2 = browserTabPool5;
                    invalid$iv = $composer.changed(profile) | $composer.changedInstance(sharedPreferences) | $composer.changedInstance(browserTabPool2);
                    Object it$iv = $composer.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        browserTabPool3 = browserTabPool2;
                        value$iv2 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$4$lambda$2$lambda$1(profile, sharedPreferences, browserTabPool2, mutableState9, mutableState8);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    } else {
                        browserTabPool3 = browserTabPool2;
                        value$iv2 = it$iv;
                    }
                    r10.endReplaceGroup();
                    RadioButtonKt.RadioButton(z, (Function0) value$iv2, null, false, null, null, r10, 0, 60);
                    Modifier modifier$iv4 = RowScope.weight$default($this$invoke_u24lambda_u2441_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                    String str8 = str2;
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, str8);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv4 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function4 = constructor;
                        $composer.createNode(function4);
                    } else {
                        function4 = constructor;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i8 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, obj);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i9 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 179736817, "C205@9982L10,205@9948L56,208@10125L10,210@10261L11,206@10029L391:BrowserSettingsSheet.kt#3hn1to");
                    TextKt.m3225Text4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65534);
                    TextKt.m3225Text4IGK_g(uaSubtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 3120, 55226);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    coroutineScope2 = coroutineScope2;
                    it = it2;
                    function6 = function6;
                    obj = obj;
                    notSetPlaceholder = notSetPlaceholder2;
                    str2 = str8;
                    mutableState16 = mutableState16;
                    str5 = str5;
                    mutableState15 = mutableState15;
                    str4 = str6;
                    browserTabPool5 = browserTabPool3;
                    str3 = str7;
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str5);
                int i11 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2441_u24lambda_u245 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 596128049, "C196@9473L366,194@9363L499,204@9883L559:BrowserSettingsSheet.kt#3hn1to");
                if (BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$3(mutableState9) == profile) {
                    z = true;
                } else {
                    z = false;
                }
                $composer.startReplaceGroup(1127611401);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
                browserTabPool2 = browserTabPool5;
                invalid$iv = $composer.changed(profile) | $composer.changedInstance(sharedPreferences) | $composer.changedInstance(browserTabPool2);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv) {
                }
                browserTabPool3 = browserTabPool2;
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$4$lambda$2$lambda$1(profile, sharedPreferences, browserTabPool2, mutableState9, mutableState8);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                r10.endReplaceGroup();
                RadioButtonKt.RadioButton(z, (Function0) value$iv2, null, false, null, null, r10, 0, 60);
                Modifier modifier$iv5 = RowScope.weight$default($this$invoke_u24lambda_u2441_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                String str9 = str2;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, str9);
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv5 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str7);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, obj);
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i13 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 179736817, "C205@9982L10,205@9948L56,208@10125L10,210@10261L11,206@10029L391:BrowserSettingsSheet.kt#3hn1to");
                TextKt.m3225Text4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65534);
                TextKt.m3225Text4IGK_g(uaSubtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 3120, 55226);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                coroutineScope2 = coroutineScope2;
                it = it2;
                function6 = function6;
                obj = obj;
                notSetPlaceholder = notSetPlaceholder2;
                str2 = str9;
                mutableState16 = mutableState16;
                str5 = str5;
                mutableState15 = mutableState15;
                str4 = str6;
                browserTabPool5 = browserTabPool3;
                str3 = str7;
            }
            String str10 = str5;
            String str11 = str3;
            String str12 = str4;
            final CoroutineScope coroutineScope3 = coroutineScope2;
            final MutableState<ViewportMode> mutableState17 = mutableState16;
            final MutableState<String> mutableState18 = mutableState15;
            BrowserTabPool browserTabPool6 = browserTabPool5;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1647383761);
            ComposerKt.sourceInformation($composer, "228@11049L10,221@10647L141,219@10554L534,230@11131L101,230@11105L222");
            if (BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$3(mutableState9) == UserAgentProfile.CUSTOM) {
                String strBrowserSettingsSheet$lambda$6 = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$6(mutableState8);
                Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 13, null);
                TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                $composer.startReplaceGroup(1647388137);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(sharedPreferences);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$6$lambda$5(sharedPreferences, mutableState8, (String) obj2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strBrowserSettingsSheet$lambda$6, (Function1<? super String, Unit>) it$iv3, modifierM839paddingqDBjuR0$default, false, false, bodySmall, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10292getLambda2$app_githubDebug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573248, 12582912, 0, 8257432);
                $composer.startReplaceGroup(1647403585);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
                browserTabPool = browserTabPool6;
                boolean invalid$iv3 = $composer.changedInstance(browserTabPool);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$8$lambda$7(browserTabPool, mutableState8);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) it$iv4, null, false, null, null, null, null, null, null, ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10293getLambda3$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            } else {
                browserTabPool = browserTabPool6;
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer, 6);
            DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
            UserAgentProfile userAgentProfileBrowserSettingsSheet$lambda$3 = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$3(mutableState9);
            ViewportMode viewportModeBrowserSettingsSheet$lambda$23 = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$23(mutableState17);
            String strBrowserSettingsSheet$lambda$17 = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$17(mutableState18);
            String strBrowserSettingsSheet$lambda$20 = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$20(mutableState6);
            boolean zBrowserSettingsSheet$lambda$26 = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$26(mutableState10);
            $composer.startReplaceGroup(1647429692);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv4 = $composer.changed(mutableState18);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$11$lambda$10(mutableState18, (String) obj2);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            Function1 function7 = (Function1) it$iv5;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1647432861);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv5 = $composer.changed(mutableState6);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$14$lambda$13(mutableState6, (String) obj2);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            Function1 function8 = (Function1) it$iv6;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1647436533);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv6 = $composer.changed(mutableState17) | $composer.changedInstance(coroutineScope3) | $composer.changedInstance(browserTabPool) | $composer.changed(mutableState18) | $composer.changed(mutableState6);
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                final BrowserTabPool browserTabPool7 = browserTabPool;
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$16$lambda$15(coroutineScope3, mutableState17, browserTabPool7, mutableState18, mutableState6, mutableState10);
                    }
                };
                $composer.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            Function0 function9 = (Function0) it$iv7;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1647454030);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv7 = $composer.changed(mutableState17) | $composer.changed(mutableState18) | $composer.changed(mutableState6) | $composer.changedInstance(coroutineScope3) | $composer.changedInstance(browserTabPool);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                final BrowserTabPool browserTabPool8 = browserTabPool;
                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$18$lambda$17(coroutineScope3, mutableState17, mutableState10, mutableState18, mutableState6, browserTabPool8);
                    }
                };
                $composer.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            Function0 function10 = (Function0) it$iv8;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1647478086);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv8 = $composer.changed(mutableState18) | $composer.changed(mutableState6) | $composer.changed(mutableState17) | $composer.changedInstance(coroutineScope3) | $composer.changedInstance(browserTabPool);
            Object value$iv9 = $composer.rememberedValue();
            if (invalid$iv8 || value$iv9 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState17;
                final BrowserTabPool browserTabPool9 = browserTabPool;
                value$iv9 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$20$lambda$19(coroutineScope3, mutableState18, mutableState6, mutableState, browserTabPool9);
                    }
                };
                $composer.updateRememberedValue(value$iv9);
            } else {
                mutableState = mutableState17;
            }
            Function0 function11 = (Function0) value$iv9;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1647503528);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean zChanged = $composer.changed(r14) | $composer.changed(r13);
            final MutableState<ViewportMode> mutableState19 = mutableState;
            boolean invalid$iv9 = zChanged | $composer.changed(mutableState19) | $composer.changedInstance(coroutineScope3) | $composer.changedInstance(browserTabPool);
            Object value$iv10 = $composer.rememberedValue();
            if (invalid$iv9 || value$iv10 == Composer.INSTANCE.getEmpty()) {
                final BrowserTabPool browserTabPool10 = browserTabPool;
                value$iv10 = new Function2() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$22$lambda$21(coroutineScope3, mutableState18, mutableState6, mutableState19, browserTabPool10, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                    }
                };
                $composer.updateRememberedValue(value$iv10);
            }
            $composer.endReplaceGroup();
            BrowserSettingsSheetKt.ViewportSection(browserTabPool, userAgentProfileBrowserSettingsSheet$lambda$3, viewportModeBrowserSettingsSheet$lambda$23, z2, strBrowserSettingsSheet$lambda$17, strBrowserSettingsSheet$lambda$20, zBrowserSettingsSheet$lambda$26, function7, function8, function9, function10, function11, (Function2) value$iv10, $composer, 0, 0);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer, 6);
            DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_idle_timeout, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_idle_timeout_desc, $composer, 0) + " (default 15, range 1–240).", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, str12);
            Modifier modifier$iv6 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv6 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str11);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor5;
                $composer.createNode(function2);
            } else {
                function2 = constructor5;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash6);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str10);
            int i15 = ((384 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2441_u24lambda_u2428 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 602361436, "C332@16333L10,324@15740L64,322@15640L733,334@16390L27,336@16481L374,335@16434L498:BrowserSettingsSheet.kt#3hn1to");
            String strBrowserSettingsSheet$lambda$12 = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$12(mutableState11);
            Modifier modifierBringIntoViewOnFocus = BringIntoViewOnFocusKt.bringIntoViewOnFocus(RowScope.weight$default($this$invoke_u24lambda_u2441_u24lambda_u2428, Modifier.INSTANCE, 1.0f, false, 2, null));
            TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
            $composer.startReplaceGroup(1127811643);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object value$iv11 = $composer.rememberedValue();
            if (value$iv11 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState11;
                value$iv11 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$28$lambda$25$lambda$24(mutableState2, (String) obj2);
                    }
                };
                $composer.updateRememberedValue(value$iv11);
            } else {
                mutableState2 = mutableState11;
            }
            $composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strBrowserSettingsSheet$lambda$12, (Function1<? super String, Unit>) value$iv11, modifierBringIntoViewOnFocus, false, false, bodyMedium, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10294getLambda4$app_githubDebug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1572912, 12582912, 0, 8257432);
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            $composer.startReplaceGroup(1127835665);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv10 = $composer.changedInstance(browserTabPool);
            Object it$iv9 = $composer.rememberedValue();
            if (invalid$iv10 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$28$lambda$27$lambda$26(browserTabPool, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv12);
                it$iv9 = value$iv12;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv9, null, false, null, null, null, null, null, null, ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10295getLambda5$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer, 6);
            DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer, 0, 7);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_cookies_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            SiteCookieCleaner.SectionState sectionStateBrowserSettingsSheet$lambda$39 = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$39(state);
            boolean hasCookies = sectionStateBrowserSettingsSheet$lambda$39 != null ? sectionStateBrowserSettingsSheet$lambda$39.getHasCookies() : false;
            SiteCookieCleaner.SectionState sectionStateBrowserSettingsSheet$lambda$310 = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$39(state);
            if (sectionStateBrowserSettingsSheet$lambda$310 == null || (allDomains = sectionStateBrowserSettingsSheet$lambda$310.getDomains()) == null) {
                allDomains = CollectionsKt.emptyList();
            }
            Object objBrowserSettingsSheet$lambda$29 = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$29(mutableState12);
            $composer.startReplaceGroup(1647610832);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv11 = $composer.changed(objBrowserSettingsSheet$lambda$29) | $composer.changed(allDomains);
            int $i$f$cache = 0;
            Object it$iv10 = $composer.rememberedValue();
            int i16 = 0;
            if (invalid$iv11 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                if (StringsKt.isBlank(BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$29(mutableState12))) {
                    value$iv = allDomains;
                } else {
                    List $this$filter$iv = allDomains;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        boolean invalid$iv12 = invalid$iv11;
                        String it3 = (String) element$iv$iv;
                        int $i$f$cache2 = $i$f$cache;
                        Object it$iv11 = it$iv10;
                        int i17 = i16;
                        if (StringsKt.contains((CharSequence) it3, (CharSequence) StringsKt.trim((CharSequence) BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$29(mutableState12)).toString(), true)) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        invalid$iv11 = invalid$iv12;
                        $i$f$cache = $i$f$cache2;
                        i16 = i17;
                        it$iv10 = it$iv11;
                    }
                    value$iv = (List) destination$iv$iv;
                }
                $composer.updateRememberedValue(value$iv);
                it$iv10 = value$iv;
            }
            final List domains = (List) it$iv10;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1647618342);
            ComposerKt.sourceInformation($composer, "373@18267L10,369@17978L25,367@17877L429");
            if (allDomains.isEmpty()) {
                mutableState3 = mutableState12;
            } else {
                String strBrowserSettingsSheet$lambda$29 = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$29(mutableState12);
                Modifier modifierM839paddingqDBjuR0$default2 = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(8), 7, null);
                TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                $composer.startReplaceGroup(1647622613);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
                Object it$iv12 = $composer.rememberedValue();
                if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                    mutableState3 = mutableState12;
                    Object value$iv13 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$32$lambda$31(mutableState3, (String) obj2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv13);
                    it$iv12 = value$iv13;
                } else {
                    mutableState3 = mutableState12;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strBrowserSettingsSheet$lambda$29, (Function1<? super String, Unit>) it$iv12, modifierM839paddingqDBjuR0$default2, false, false, bodySmall2, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10296getLambda6$app_githubDebug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257432);
            }
            $composer.endReplaceGroup();
            if (BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$39(state) == null) {
                $composer.startReplaceGroup(-462924379);
                $composer.endReplaceGroup();
                mutableState4 = mutableState13;
            } else if (domains.isEmpty()) {
                $composer.startReplaceGroup(-462785189);
                ComposerKt.sourceInformation($composer, "386@18917L10,387@18981L11,380@18505L523");
                if (!StringsKt.isBlank(BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$29(mutableState3))) {
                    $composer.startReplaceGroup(1647642408);
                    ComposerKt.sourceInformation($composer, "382@18595L76");
                    String strStringResource = StringResources_androidKt.stringResource(R.string.browser_settings_no_domains_match, new Object[]{BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$29(mutableState3)}, $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource;
                } else if (hasCookies) {
                    $composer.startReplaceGroup(1647646068);
                    ComposerKt.sourceInformation($composer, "383@18710L56");
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.browser_settings_cookies_stored, $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource2;
                } else {
                    $composer.startReplaceGroup(1647648912);
                    ComposerKt.sourceInformation($composer, "384@18799L52");
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.browser_settings_no_cookies, $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource3;
                }
                TextKt.m3225Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                $composer.endReplaceGroup();
                mutableState4 = mutableState13;
            } else {
                $composer.startReplaceGroup(-462184254);
                ComposerKt.sourceInformation($composer, "390@19145L1877,390@19066L1956");
                Modifier.Companion companion = Modifier.INSTANCE;
                int $this$dp$iv = RangesKt.coerceAtMost(domains.size(), 6) * 44;
                Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(companion, Dp.m7946constructorimpl($this$dp$iv));
                $composer.startReplaceGroup(1647661809);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
                boolean invalid$iv13 = $composer.changedInstance(domains) | $composer.changedInstance(coroutineScope3);
                Object it$iv13 = $composer.rememberedValue();
                if (invalid$iv13 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                    mutableState4 = mutableState13;
                    Object value$iv14 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$37$lambda$36(domains, coroutineScope3, mutableState4, mutableIntState, (LazyListScope) obj2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv14);
                    it$iv13 = value$iv14;
                } else {
                    mutableState4 = mutableState13;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierM873height3ABfNKs, null, null, false, null, null, null, false, null, (Function1) it$iv13, $composer, 0, 510);
                $composer.endReplaceGroup();
            }
            String failed = BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$35(mutableState4);
            $composer.startReplaceGroup(1647721883);
            ComposerKt.sourceInformation($composer, "*428@21128L74,429@21246L10,430@21310L11,427@21102L305");
            if (failed != null) {
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_clear_cookies_for_failed, new Object[]{failed}, $composer, 0), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            $composer.startReplaceGroup(1647735991);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            Object it$iv14 = $composer.rememberedValue();
            if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserSettingsSheetKt.AnonymousClass1.invoke$lambda$41$lambda$40$lambda$39(mutableState14);
                    }
                };
                $composer.updateRememberedValue(value$iv15);
                it$iv14 = value$iv15;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv14, null, hasCookies, null, null, null, null, null, null, ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10297getLambda7$app_githubDebug(), $composer, 805306374, 506);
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
        public static final Unit invoke$lambda$41$lambda$4$lambda$2$lambda$1(UserAgentProfile $profile, SharedPreferences $prefs, BrowserTabPool $tabPool, MutableState $selectedProfile$delegate, MutableState $customUA$delegate) {
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$4($selectedProfile$delegate, $profile);
            $prefs.edit().putString("user_agent_profile", $profile.name()).apply();
            $tabPool.setUserAgentFromUI($profile, $profile == UserAgentProfile.CUSTOM ? BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$6($customUA$delegate) : null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$6$lambda$5(SharedPreferences $prefs, MutableState $customUA$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$7($customUA$delegate, it);
            $prefs.edit().putString("custom_user_agent", it).apply();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$8$lambda$7(BrowserTabPool $tabPool, MutableState $customUA$delegate) {
            $tabPool.setUserAgentFromUI(UserAgentProfile.CUSTOM, BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$6($customUA$delegate));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$11$lambda$10(MutableState $viewportWidthText$delegate, String it) throws IOException {
            Intrinsics.checkNotNullParameter(it, "it");
            String $this$filterTo$iv$iv = it;
            Appendable destination$iv$iv = new StringBuilder();
            int length = $this$filterTo$iv$iv.length();
            for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                if (Character.isDigit(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$18($viewportWidthText$delegate, StringsKt.take($this$filter$iv, 5));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$14$lambda$13(MutableState $viewportHeightText$delegate, String it) throws IOException {
            Intrinsics.checkNotNullParameter(it, "it");
            String $this$filterTo$iv$iv = it;
            Appendable destination$iv$iv = new StringBuilder();
            int length = $this$filterTo$iv$iv.length();
            for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                if (Character.isDigit(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$21($viewportHeightText$delegate, StringsKt.take($this$filter$iv, 5));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$16$lambda$15(CoroutineScope $coroutineScope, MutableState $viewportMode$delegate, BrowserTabPool $tabPool, MutableState $viewportWidthText$delegate, MutableState $viewportHeightText$delegate, MutableState $showCustomViewportEditor$delegate) {
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$24($viewportMode$delegate, ViewportMode.DEFAULT);
            AppLogger.INSTANCE.info("BrowserSettings", "viewportMode → DEFAULT");
            BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$7$1$1($tabPool, null), 3, null);
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$18($viewportWidthText$delegate, "");
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$21($viewportHeightText$delegate, "");
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$27($showCustomViewportEditor$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$18$lambda$17(CoroutineScope $coroutineScope, MutableState $viewportMode$delegate, MutableState $showCustomViewportEditor$delegate, MutableState $viewportWidthText$delegate, MutableState $viewportHeightText$delegate, BrowserTabPool $tabPool) {
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$24($viewportMode$delegate, ViewportMode.CUSTOM);
            AppLogger.INSTANCE.info("BrowserSettings", "viewportMode → CUSTOM");
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$27($showCustomViewportEditor$delegate, true);
            Integer w = StringsKt.toIntOrNull(BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$17($viewportWidthText$delegate));
            Integer h = StringsKt.toIntOrNull(BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$20($viewportHeightText$delegate));
            if (w != null && h != null && w.intValue() > 0 && h.intValue() > 0) {
                BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$8$1$1($tabPool, w, h, null), 3, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$20$lambda$19(CoroutineScope $coroutineScope, MutableState $viewportWidthText$delegate, MutableState $viewportHeightText$delegate, MutableState $viewportMode$delegate, BrowserTabPool $tabPool) {
            Integer w = StringsKt.toIntOrNull(BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$17($viewportWidthText$delegate));
            Integer h = StringsKt.toIntOrNull(BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$20($viewportHeightText$delegate));
            if (w != null && h != null && w.intValue() > 0 && h.intValue() > 0) {
                int cw = RangesKt.coerceIn(w.intValue(), 200, 4096);
                int ch = RangesKt.coerceIn(h.intValue(), 200, 4096);
                BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$18($viewportWidthText$delegate, String.valueOf(cw));
                BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$21($viewportHeightText$delegate, String.valueOf(ch));
                BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$24($viewportMode$delegate, ViewportMode.CUSTOM);
                BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$9$1$1($tabPool, cw, ch, null), 3, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$22$lambda$21(CoroutineScope $coroutineScope, MutableState $viewportWidthText$delegate, MutableState $viewportHeightText$delegate, MutableState $viewportMode$delegate, BrowserTabPool $tabPool, int w, int h) {
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$18($viewportWidthText$delegate, String.valueOf(w));
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$21($viewportHeightText$delegate, String.valueOf(h));
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$24($viewportMode$delegate, ViewportMode.CUSTOM);
            BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$10$1$1($tabPool, w, h, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$28$lambda$25$lambda$24(MutableState $idleTimeoutText$delegate, String str) throws IOException {
            Intrinsics.checkNotNullParameter(str, "new");
            String $this$filterTo$iv$iv = str;
            Appendable destination$iv$iv = new StringBuilder();
            int length = $this$filterTo$iv$iv.length();
            for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                if (Character.isDigit(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$13($idleTimeoutText$delegate, StringsKt.take($this$filter$iv, 3));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$28$lambda$27$lambda$26(BrowserTabPool $tabPool, MutableState $idleTimeoutText$delegate) {
            Integer intOrNull = StringsKt.toIntOrNull(BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$12($idleTimeoutText$delegate));
            int minutes = intOrNull != null ? intOrNull.intValue() : 15;
            $tabPool.setIdleTimeoutMinutes(minutes);
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$13($idleTimeoutText$delegate, String.valueOf($tabPool.getIdleTimeoutMinutes()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$32$lambda$31(MutableState $cookieFilterText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$30($cookieFilterText$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$37$lambda$36(final List $domains, final CoroutineScope $coroutineScope, final MutableState $cookieDeleteFailed$delegate, final MutableIntState $cookieRevision$delegate, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$invoke$lambda$41$lambda$37$lambda$36$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke((String) p1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(String str) {
                    return null;
                }
            };
            LazyColumn.items($domains.size(), null, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$invoke$lambda$41$lambda$37$lambda$36$$inlined$items$default$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke($domains.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$invoke$lambda$41$lambda$37$lambda$36$$inlined$items$default$4
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                    Function0<ComposeUiNode> function0;
                    ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it) ? 32 : 16;
                    }
                    if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                        }
                        int $changed2 = $dirty & 14;
                        final String domain = (String) $domains.get(it);
                        $composer.startReplaceGroup(835306374);
                        ComposerKt.sourceInformation($composer, "C*392@19218L1764:BrowserSettingsSheet.kt#3hn1to");
                        Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null);
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                        int $changed$iv$iv = (390 << 3) & 112;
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
                        int i2 = ((390 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2441_u24lambda_u2437_u24lambda_u2436_u24lambda_u2435_u24lambda_u2434 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, 775293987, "C398@19544L10,396@19444L216,402@19743L684,413@20524L432,401@19689L1267:BrowserSettingsSheet.kt#3hn1to");
                        TextKt.m3225Text4IGK_g(domain, RowScope.weight$default($this$invoke_u24lambda_u2441_u24lambda_u2437_u24lambda_u2436_u24lambda_u2435_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, ($changed2 >> 3) & 14, 0, 65532);
                        $composer.startReplaceGroup(717754884);
                        ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance($coroutineScope) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(domain)) || ($changed2 & 48) == 32);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            final CoroutineScope coroutineScope = $coroutineScope;
                            final MutableState mutableState = $cookieDeleteFailed$delegate;
                            final MutableIntState mutableIntState = $cookieRevision$delegate;
                            Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$13$1$1$1$1$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$13$1$1$1$1$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: BrowserSettingsSheet.kt */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                                @DebugMetadata(c = "com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$13$1$1$1$1$1$1", f = "BrowserSettingsSheet.kt", i = {}, l = {408}, m = "invokeSuspend", n = {}, s = {})
                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ MutableState<String> $cookieDeleteFailed$delegate;
                                    final /* synthetic */ MutableIntState $cookieRevision$delegate;
                                    final /* synthetic */ String $domain;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(String str, MutableState<String> mutableState, MutableIntState mutableIntState, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$domain = str;
                                        this.$cookieDeleteFailed$delegate = mutableState;
                                        this.$cookieRevision$delegate = mutableIntState;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new AnonymousClass1(this.$domain, this.$cookieDeleteFailed$delegate, this.$cookieRevision$delegate, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object $result) {
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0:
                                                ResultKt.throwOnFailure($result);
                                                this.label = 1;
                                                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$13$1$1$1$1$1$1$result$1(this.$domain, null), this);
                                                if (objWithContext == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                $result = objWithContext;
                                                break;
                                            case 1:
                                                ResultKt.throwOnFailure($result);
                                                break;
                                            default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        SiteCookieCleaner.Result result = (SiteCookieCleaner.Result) $result;
                                        this.$cookieDeleteFailed$delegate.setValue(result.getCleared() ? null : this.$domain);
                                        this.$cookieRevision$delegate.setIntValue(BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$32(this.$cookieRevision$delegate) + 1);
                                        return Unit.INSTANCE;
                                    }
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(domain, mutableState, mutableIntState, null), 3, null);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        IconButtonKt.IconButton((Function0) it$iv, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(32)), false, null, null, ComposableLambdaKt.rememberComposableLambda(411792939, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$13$1$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed3) {
                                ComposerKt.sourceInformation($composer2, "C416@20679L67,417@20805L11,414@20558L368:BrowserSettingsSheet.kt#3hn1to");
                                if (($changed3 & 3) != 2 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(411792939, $changed3, -1, "com.openminis.app.ui.browser.BrowserSettingsSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrowserSettingsSheet.kt:414)");
                                    }
                                    IconKt.m2682Iconww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.browser_settings_clear_cookies_for, new Object[]{domain}, $composer2, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError(), $composer2, 384, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer2.skipToGroupEnd();
                            }
                        }, $composer, 54), $composer, 196656, 28);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$41$lambda$40$lambda$39(MutableState $showClearConfirm$delegate) {
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$10($showClearConfirm$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserSettingsSheet$lambda$41$lambda$40(MutableState $showClearConfirm$delegate) {
        BrowserSettingsSheet$lambda$10($showClearConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$3, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserSettingsSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $cookieDeleteFailed$delegate;
        final /* synthetic */ MutableIntState $cookieRevision$delegate;
        final /* synthetic */ CoroutineScope $coroutineScope;
        final /* synthetic */ MutableState<Boolean> $showClearConfirm$delegate;

        AnonymousClass3(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableIntState mutableIntState) {
            this.$coroutineScope = coroutineScope;
            this.$showClearConfirm$delegate = mutableState;
            this.$cookieDeleteFailed$delegate = mutableState2;
            this.$cookieRevision$delegate = mutableIntState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C452@22133L948,452@22107L1110:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-574680628, $changed, -1, "com.openminis.app.ui.browser.BrowserSettingsSheet.<anonymous> (BrowserSettingsSheet.kt:452)");
            }
            $composer.startReplaceGroup(1750898257);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$coroutineScope);
            final MutableState<Boolean> mutableState = this.$showClearConfirm$delegate;
            final CoroutineScope coroutineScope = this.$coroutineScope;
            final MutableState<String> mutableState2 = this.$cookieDeleteFailed$delegate;
            final MutableIntState mutableIntState = this.$cookieRevision$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserSettingsSheetKt.AnonymousClass3.invoke$lambda$2$lambda$1(mutableState, coroutineScope, mutableState2, mutableIntState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10298getLambda8$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MutableState $showClearConfirm$delegate, final CoroutineScope $coroutineScope, final MutableState $cookieDeleteFailed$delegate, final MutableIntState $cookieRevision$delegate) {
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$10($showClearConfirm$delegate, false);
            WebStorage.getInstance().deleteAllData();
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$3$$ExternalSyntheticLambda0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    BrowserSettingsSheetKt.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0($coroutineScope, $cookieDeleteFailed$delegate, $cookieRevision$delegate, (Boolean) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2$lambda$1$lambda$0(CoroutineScope $coroutineScope, MutableState $cookieDeleteFailed$delegate, MutableIntState $cookieRevision$delegate, Boolean removed) {
            CookieManager.getInstance().flush();
            AppLogger.INSTANCE.info("BrowserSettings", "removeAllCookies done removed=" + removed);
            BuildersKt__Builders_commonKt.launch$default($coroutineScope, Dispatchers.getMain(), null, new BrowserSettingsSheetKt$BrowserSettingsSheet$3$1$1$1$1($cookieDeleteFailed$delegate, $cookieRevision$delegate, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$4, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserSettingsSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showClearConfirm$delegate;

        AnonymousClass4(MutableState<Boolean> mutableState) {
            this.$showClearConfirm$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showClearConfirm$delegate) {
            BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$10($showClearConfirm$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C473@23305L28,473@23279L133:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1322298830, $changed, -1, "com.openminis.app.ui.browser.BrowserSettingsSheet.<anonymous> (BrowserSettingsSheet.kt:473)");
            }
            $composer.startReplaceGroup(1750934841);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showClearConfirm$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserSettingsSheetKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10299getLambda9$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayUA(UserAgentProfile profile, String customUA, String notSetPlaceholder) {
        if (WhenMappings.$EnumSwitchMapping$0[profile.ordinal()] != 1) {
            String userAgentString = profile.getUserAgentString();
            return userAgentString == null ? "" : userAgentString;
        }
        String str = customUA;
        if (StringsKt.isBlank(str)) {
            str = notSetPlaceholder;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ViewportSection(final BrowserTabPool tabPool, final UserAgentProfile selectedProfile, final ViewportMode viewportMode, final boolean isCustomActive, final String widthText, final String heightText, final boolean showEditor, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function0<Unit> function0, final Function0<Unit> function3, final Function0<Unit> function4, final Function2<? super Integer, ? super Integer, Unit> function5, Composer $composer, final int $changed, final int $changed1) {
        Function0<ComposeUiNode> function6;
        int $dirty;
        Function0<ComposeUiNode> function7;
        int $dirty1;
        Function0<ComposeUiNode> function8;
        Function0<ComposeUiNode> function9;
        String str;
        Function0<ComposeUiNode> function10;
        Function0<ComposeUiNode> function11;
        long bg;
        final long fg;
        Integer intOrNull;
        Composer $composer2 = $composer.startRestartGroup(-2005477892);
        ComposerKt.sourceInformation($composer2, "C(ViewportSection)P(10,8,11,1,12!1,9,7,3,6,5)537@25681L10,535@25621L130,540@25756L29,543@25810L696,565@26530L636,683@31381L29,691@31732L10,692@31784L11,685@31469L350:BrowserSettingsSheet.kt#3hn1to");
        int $dirty2 = $changed;
        int $dirty3 = $changed1;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(tabPool) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changed(selectedProfile) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changed(viewportMode) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changed(isCustomActive) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer2.changed(widthText) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer2.changed(heightText) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty2 |= $composer2.changed(showEditor) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty2 |= $composer2.changedInstance(function1) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty2 |= $composer2.changedInstance(function2) ? 67108864 : 33554432;
        }
        if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty3 |= $composer2.changedInstance(function3) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty3 |= $composer2.changedInstance(function4) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            $dirty3 |= $composer2.changedInstance(function5) ? 256 : 128;
        }
        if ((306783379 & $dirty2) != 306783378 || ($dirty3 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2005477892, $dirty2, $dirty3, "com.openminis.app.ui.browser.ViewportSection (BrowserSettingsSheet.kt:534)");
            }
            TextKt.m3225Text4IGK_g("Web Viewport", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleSmall(), $composer2, 196614, 0, 65502);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(2), 1, null);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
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
                function6 = constructor;
                $composer2.createNode(function6);
            } else {
                function6 = constructor;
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
            int i2 = ((390 >> 6) & 112) | 6;
            RowScope $this$ViewportSection_u24lambda_u2445 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1673072873, "C549@25982L122,553@26113L387:BrowserSettingsSheet.kt#3hn1to");
            RadioButtonKt.RadioButton(viewportMode == ViewportMode.DEFAULT, function0, null, false, null, null, $composer2, ($dirty2 >> 24) & 112, 60);
            Modifier modifier$iv2 = RowScope.weight$default($this$ViewportSection_u24lambda_u2445, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            $dirty = $dirty2;
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function7 = constructor2;
                $composer2.createNode(function7);
            } else {
                function7 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            $dirty1 = $dirty3;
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
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -339788212, "C554@26217L10,554@26166L73,558@26387L10,559@26447L11,556@26310L180:BrowserSettingsSheet.kt#3hn1to");
            TextKt.m3225Text4IGK_g("Default (auto by UA)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 6, 0, 65534);
            Pair<Integer, Integer> viewportSize = selectedProfile.getViewportSize();
            int uaW = viewportSize.component1().intValue();
            int uaH = viewportSize.component2().intValue();
            String str2 = uaW + " × " + uaH;
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            int uaH2 = MaterialTheme.$stable;
            TextKt.m3225Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, materialTheme.getTypography($composer2, uaH2).getBodySmall(), $composer2, 0, 0, 65530);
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
            Modifier modifier$iv3 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(2), 1, null);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv3 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function8 = constructor3;
                $composer2.createNode(function8);
            } else {
                function8 = constructor3;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((390 >> 6) & 112) | 6;
            RowScope $this$ViewportSection_u24lambda_u2447 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1673785253, "C571@26702L120,575@26831L329:BrowserSettingsSheet.kt#3hn1to");
            RadioButtonKt.RadioButton(viewportMode == ViewportMode.CUSTOM, function3, null, false, null, null, $composer2, ($dirty1 << 3) & 112, 60);
            Modifier modifier$iv4 = RowScope.weight$default($this$ViewportSection_u24lambda_u2447, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            int $changed$iv$iv$iv4 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, $changed$iv$iv$iv4);
            int $changed$iv$iv4 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function9 = constructor4;
                $composer2.createNode(function9);
            } else {
                function9 = constructor4;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -339077754, "C576@26921L10,576@26884L59,579@27047L10,580@27107L11,577@26956L194:BrowserSettingsSheet.kt#3hn1to");
            TextKt.m3225Text4IGK_g("Custom", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 6, 0, 65534);
            TextKt.m3225Text4IGK_g("Set your own width × height", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 6, 0, 65530);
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
            $composer2.startReplaceGroup(135467776);
            ComposerKt.sourceInformation($composer2, "586@27198L30,587@27237L1760,629@29259L30,632@29363L10,633@29421L11,630@29298L162,635@29469L29,639@29610L21,636@29507L1862");
            if (showEditor) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv5 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function10 = constructor5;
                    $composer2.createNode(function10);
                } else {
                    function10 = constructor5;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i10 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1674541498, "C601@27916L10,592@27430L649,604@28092L27,605@28164L11,605@28132L61,606@28206L27,615@28679L10,607@28246L596,618@28855L27,619@28895L92:BrowserSettingsSheet.kt#3hn1to");
                Modifier modifierBringIntoViewOnFocus = BringIntoViewOnFocusKt.bringIntoViewOnFocus(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(110)));
                TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium();
                OutlinedTextFieldKt.OutlinedTextField(widthText, function1, modifierBringIntoViewOnFocus, false, false, bodyMedium.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodyMedium.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodyMedium.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium.paragraphStyle.getTextMotion() : null), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10289getLambda12$app_githubDebug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7619getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer2, (($dirty >> 12) & 14) | 1572864 | (($dirty >> 18) & 112), 12779520, 0, 8224664);
                SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                TextKt.m3225Text4IGK_g("×", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 6, 0, 131066);
                SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                Modifier modifierBringIntoViewOnFocus2 = BringIntoViewOnFocusKt.bringIntoViewOnFocus(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(110)));
                TextStyle bodyMedium2 = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium();
                OutlinedTextFieldKt.OutlinedTextField(heightText, function2, modifierBringIntoViewOnFocus2, false, false, bodyMedium2.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodyMedium2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium2.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodyMedium2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium2.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium2.paragraphStyle.getTextMotion() : null), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10290getLambda13$app_githubDebug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7619getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer2, (($dirty >> 15) & 14) | 1572864 | (($dirty >> 21) & 112), 12779520, 0, 8224664);
                SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                MinisButtonKt.MinisTextButton(function4, null, false, null, null, null, null, null, null, ComposableSingletons$BrowserSettingsSheetKt.INSTANCE.m10291getLambda14$app_githubDebug(), $composer2, (($dirty1 >> 3) & 14) | LZMA2Options.DICT_SIZE_MAX, 510);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                String warning = uaMismatchWarning(selectedProfile, widthText);
                $composer2.startReplaceGroup(135526565);
                ComposerKt.sourceInformation($composer2, "625@29172L29,626@29214L25");
                if (warning != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                    UaMismatchBanner(warning, $composer2, 0);
                }
                $composer2.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                TextKt.m3225Text4IGK_g("Quick Set", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelMedium(), $composer2, 6, 0, 65530);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                Modifier modifier$iv6 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null);
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv6 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function11 = constructor6;
                    $composer2.createNode(function11);
                } else {
                    function11 = constructor6;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv7 >> 6) & 14;
                int i12 = 0;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int $changed2 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1676875302, "C:BrowserSettingsSheet.kt#3hn1to");
                $composer2.startReplaceGroup(1578113405);
                ComposerKt.sourceInformation($composer2, "*659@30514L18,660@30552L793,655@30346L999");
                Iterator<Triple<String, Integer, Integer>> it = viewportPresets.iterator();
                while (it.hasNext()) {
                    Triple<String, Integer, Integer> next = it.next();
                    final String label = next.component1();
                    Iterator<Triple<String, Integer, Integer>> it2 = it;
                    final int w = next.component2().intValue();
                    final int h = next.component3().intValue();
                    Integer intOrNull2 = StringsKt.toIntOrNull(widthText);
                    Modifier materialized$iv$iv7 = materialized$iv$iv6;
                    boolean active = intOrNull2 != null && intOrNull2.intValue() == w && (intOrNull = StringsKt.toIntOrNull(heightText)) != null && intOrNull.intValue() == h;
                    if (active) {
                        $composer2.startReplaceGroup(1676996945);
                        ComposerKt.sourceInformation($composer2, "646@29987L11");
                        long primary = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
                        long jM5201copywmQWz5c = Color.m5201copywmQWz5c(primary, (14 & 1) != 0 ? Color.m5205getAlphaimpl(primary) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(primary) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(primary) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(primary) : 0.0f);
                        $composer2.endReplaceGroup();
                        bg = jM5201copywmQWz5c;
                    } else {
                        $composer2.startReplaceGroup(1677094750);
                        ComposerKt.sourceInformation($composer2, "648@30086L11");
                        long surfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant();
                        $composer2.endReplaceGroup();
                        bg = surfaceVariant;
                    }
                    if (active) {
                        $composer2.startReplaceGroup(1677211589);
                        ComposerKt.sourceInformation($composer2, "651@30204L11");
                        long primary2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
                        $composer2.endReplaceGroup();
                        fg = primary2;
                    } else {
                        $composer2.startReplaceGroup(1677290236);
                        ComposerKt.sourceInformation($composer2, "653@30283L11");
                        long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                        $composer2.endReplaceGroup();
                        fg = onSurfaceVariant;
                    }
                    Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                    $composer2.startReplaceGroup(1578135270);
                    ComposerKt.sourceInformation($composer2, "CC(remember):BrowserSettingsSheet.kt#9igjgp");
                    int $dirty4 = $dirty1;
                    boolean invalid$iv = (($dirty4 & 896) == 256) | $composer2.changed(w) | $composer2.changed(h);
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        $dirty1 = $dirty4;
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                        }
                        $composer2.endReplaceGroup();
                        SurfaceKt.m3078Surfaceo_FOJdg((Function0) it$iv, modifierClip, false, null, bg, 0L, 0.0f, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(-365715134, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$ViewportSection$4$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed3) {
                                ComposerKt.sourceInformation($composer3, "C661@30574L753:BrowserSettingsSheet.kt#3hn1to");
                                if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(114816190, $changed3, -1, "com.openminis.app.ui.browser.ViewportSection.<anonymous>.<anonymous> (BrowserSettingsSheet.kt:661)");
                                    }
                                    Modifier modifier$iv7 = PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(6));
                                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getCenterHorizontally();
                                    String str3 = label;
                                    long j = fg;
                                    int i13 = w;
                                    int i14 = h;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                                    MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                    int $changed$iv$iv7 = (390 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                    CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                                    Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv8 = (($changed$iv$iv7 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        $composer3.createNode(constructor7);
                                    } else {
                                        $composer3.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer3);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                                        $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                                        $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash7);
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i15 = ($changed$iv$iv$iv8 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                    int i16 = ((390 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 483466324, "C667@30887L10,665@30796L238,673@31154L10,671@31059L246:BrowserSettingsSheet.kt#3hn1to");
                                    TextKt.m3225Text4IGK_g(str3, (Modifier) null, j, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                    TextKt.m3225Text4IGK_g(i13 + " × " + i14, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65466);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer3.skipToGroupEnd();
                            }
                        }, $composer2, 54), $composer2, 0, 6, PointerIconCompat.TYPE_WAIT);
                        it = it2;
                        materialized$iv$iv6 = materialized$iv$iv7;
                        $changed$iv$iv$iv7 = $changed$iv$iv$iv7;
                        i12 = i12;
                        $changed2 = $changed2;
                    } else {
                        $dirty1 = $dirty4;
                    }
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserSettingsSheetKt.ViewportSection$lambda$51$lambda$50$lambda$49(function5, w, h);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                    $composer2.endReplaceGroup();
                    SurfaceKt.m3078Surfaceo_FOJdg((Function0) it$iv, modifierClip, false, null, bg, 0L, 0.0f, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(-365715134, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$ViewportSection$4$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed3) {
                            ComposerKt.sourceInformation($composer3, "C661@30574L753:BrowserSettingsSheet.kt#3hn1to");
                            if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(114816190, $changed3, -1, "com.openminis.app.ui.browser.ViewportSection.<anonymous>.<anonymous> (BrowserSettingsSheet.kt:661)");
                                }
                                Modifier modifier$iv7 = PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(6));
                                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getCenterHorizontally();
                                String str3 = label;
                                long j = fg;
                                int i13 = w;
                                int i14 = h;
                                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv7 = (390 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                                Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv8 = (($changed$iv$iv7 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    $composer3.createNode(constructor7);
                                } else {
                                    $composer3.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer3);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                                    $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                                    $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash7);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                                int i15 = ($changed$iv$iv$iv8 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                int i16 = ((390 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, 483466324, "C667@30887L10,665@30796L238,673@31154L10,671@31059L246:BrowserSettingsSheet.kt#3hn1to");
                                TextKt.m3225Text4IGK_g(str3, (Modifier) null, j, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                TextKt.m3225Text4IGK_g(i13 + " × " + i14, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65466);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }, $composer2, 54), $composer2, 0, 6, PointerIconCompat.TYPE_WAIT);
                    it = it2;
                    materialized$iv$iv6 = materialized$iv$iv7;
                    $changed$iv$iv$iv7 = $changed$iv$iv$iv7;
                    i12 = i12;
                    $changed2 = $changed2;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            }
            $composer2.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            Pair<Integer, Integer> pairResolvedViewportSize = tabPool.resolvedViewportSize();
            int resW = pairResolvedViewportSize.component1().intValue();
            int resH = pairResolvedViewportSize.component2().intValue();
            if (isCustomActive) {
                str = "Using custom viewport " + resW + " × " + resH + ". Tap Default to revert to the UA default.";
            } else {
                str = "Using UA default " + resW + " × " + resH + ". Set a custom size to override.";
            }
            TextKt.m3225Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            $dirty = $dirty2;
            $dirty1 = $dirty3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserSettingsSheetKt.ViewportSection$lambda$52(tabPool, selectedProfile, viewportMode, isCustomActive, widthText, heightText, showEditor, function1, function2, function0, function3, function4, function5, $changed, $changed1, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewportSection$lambda$51$lambda$50$lambda$49(Function2 $onPreset, int $w, int $h) {
        $onPreset.invoke(Integer.valueOf($w), Integer.valueOf($h));
        return Unit.INSTANCE;
    }

    private static final String uaMismatchWarning(UserAgentProfile profile, String widthText) {
        int width;
        Integer intOrNull = StringsKt.toIntOrNull(widthText);
        if (intOrNull == null || (width = intOrNull.intValue()) <= 0) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[profile.ordinal()]) {
            case 1:
            case 2:
                if (width >= VIEWPORT_UA_BREAKPOINT) {
                    return "Viewport ≥768px while UA is Mobile — sites may serve a desktop layout that renders awkwardly. Consider switching UA to Desktop.";
                }
                return null;
            case 3:
                if (width < VIEWPORT_UA_BREAKPOINT) {
                    return "Viewport <768px while UA is Desktop — sites may serve a mobile layout that renders awkwardly. Consider switching UA to Mobile.";
                }
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final void UaMismatchBanner(final String message, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1300812437);
        ComposerKt.sourceInformation($composer3, "C(UaMismatchBanner)719@32859L11,715@32716L668:BrowserSettingsSheet.kt#3hn1to");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(message) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1300812437, $dirty2, -1, "com.openminis.app.ui.browser.UaMismatchBanner (BrowserSettingsSheet.kt:714)");
            }
            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
            long tertiaryContainer = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getTertiaryContainer();
            Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(tertiaryContainer, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tertiaryContainer) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(tertiaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tertiaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tertiaryContainer) : 0.0f), null, 2, null), Dp.m7946constructorimpl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1428994410, "C727@33153L11,723@32996L188,729@33193L27,732@33290L10,733@33346L11,730@33229L149:BrowserSettingsSheet.kt#3hn1to");
            IconKt.m2682Iconww6aTOc(WarningKt.getWarning(Icons.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getTertiary(), $composer3, 432, 0);
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(message, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, $dirty2 & 14, 0, 65530);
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
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.browser.BrowserSettingsSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserSettingsSheetKt.UaMismatchBanner$lambda$54(message, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
