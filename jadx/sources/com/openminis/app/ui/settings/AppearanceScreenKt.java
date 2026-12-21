package com.openminis.app.ui.settings;

import android.app.Activity;
import android.app.LocaleManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.outlined.KeyboardReturnKt;
import androidx.compose.material.icons.automirrored.outlined.SendKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.outlined.BoltKt;
import androidx.compose.material.icons.outlined.BrightnessAutoKt;
import androidx.compose.material.icons.outlined.ChatBubbleOutlineKt;
import androidx.compose.material.icons.outlined.DarkModeKt;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.FormatSizeKt;
import androidx.compose.material.icons.outlined.HistoryKt;
import androidx.compose.material.icons.outlined.HomeKt;
import androidx.compose.material.icons.outlined.KeyboardKt;
import androidx.compose.material.icons.outlined.LightModeKt;
import androidx.compose.material.icons.outlined.PsychologyKt;
import androidx.compose.material.icons.outlined.ScreenLockPortraitKt;
import androidx.compose.material.icons.outlined.StopCircleKt;
import androidx.compose.material.icons.outlined.UnfoldLessKt;
import androidx.compose.material.icons.outlined.VisibilityKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableKt;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.repository.AppIconRepository;
import com.openminis.app.diagnostics.HangDetector;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.theme.ThemeKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AppearanceScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u000e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u000e\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u000e\u0010%\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u000e\u0010'\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u0016\u0010(\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u0001\u001a\u000e\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u001e\u001a1\u0010,\u001a\u00020-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0/2\u0014\b\u0002\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020-01H\u0007¢\u0006\u0002\u00102\u001a9\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u001e2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020-012\u0006\u00106\u001a\u00020\tH\u0003¢\u0006\u0002\u00107\u001a\u001f\u00108\u001a\u00020-2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0003¢\u0006\u0004\b=\u0010>\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001b\"\u0016\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?²\u0006\n\u0010@\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010C\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010F\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010L\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010M\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010O\u001a\u00020PX\u008a\u008e\u0002²\u0006\n\u0010Q\u001a\u00020\"X\u008a\u008e\u0002"}, d2 = {"PREF_APPEARANCE", "", "KEY_THEME_MODE", "KEY_LAUNCH_SESSION", "KEY_RETURN_KEY_BEHAVIOR", "KEY_KEEP_SCREEN_AWAKE", "KEY_TOOL_PREVIEW", "KEY_FOLD_TOOLS", "FOLD_TOOLS_DEFAULT", "", "KEY_AUTO_FOCUS_AFTER_REPLY", "KEY_SHOW_CHAT_TITLE", "KEY_AUTO_EXPAND_THINKING", "KEY_AUTO_GROUPING", "KEY_FONT_CHAT_INPUT", "KEY_FONT_MESSAGE", "KEY_FONT_APP_BASE", "KEY_LANGUAGE", "returnKeySendsMessage", "context", "Landroid/content/Context;", "keepScreenAwakeEnabled", AppearanceScreenKt.KEY_AUTO_GROUPING, "showChatTitleEnabled", "autoExpandThinkingEnabled", "APP_ICON_TILE_MAX_WIDTH", "Landroidx/compose/ui/unit/Dp;", "F", "fontScaleLabelRes", "", "", "fontScaleCodes", "fontScaleValues", "fontScaleMultipliers", "", "languageOptions", "Lcom/openminis/app/ui/settings/LanguageOption;", "getAppearancePrefs", "Landroid/content/SharedPreferences;", "getThemeMode", "getFontScale", "key", "fontScaleForLevel", "level", "AppearanceScreen", "", "onBack", "Lkotlin/Function0;", "onThemeChanged", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "FontScaleSliderRow", "label", "onLevelChange", "showDivider", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;I)V", "AppearanceRowIcon", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "tint", "Landroidx/compose/ui/graphics/Color;", "AppearanceRowIcon-RPmYEkk", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLandroidx/compose/runtime/Composer;I)V", "app_githubDebug", "themeMode", "launchSession", AppearanceScreenKt.KEY_RETURN_KEY_BEHAVIOR, "keepScreenAwake", "toolPreview", "foldTools", "autoFocusAfterReply", "confirmBeforeStopping", "autoExpandThinking", "showChatTitle", "autoGrouping", "chatInputLevel", "messageLevel", "appBaseLevel", "selectedLanguage", "selectedAppIcon", "Lcom/openminis/app/data/repository/AppIconRepository$Variant;", "sliderPos"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class AppearanceScreenKt {
    public static final boolean FOLD_TOOLS_DEFAULT = true;
    public static final String KEY_AUTO_EXPAND_THINKING = "chat.autoExpandThinking";
    public static final String KEY_AUTO_FOCUS_AFTER_REPLY = "chat.autoFocusAfterReply";
    public static final String KEY_AUTO_GROUPING = "autoGroupingEnabled";
    public static final String KEY_FOLD_TOOLS = "fold_consecutive_tools";
    public static final String KEY_FONT_APP_BASE = "font_app_base";
    public static final String KEY_FONT_CHAT_INPUT = "font_chat_input";
    public static final String KEY_FONT_MESSAGE = "font_message";
    public static final String KEY_KEEP_SCREEN_AWAKE = "keepScreenAwakeDuringTasks";
    public static final String KEY_LANGUAGE = "app_language";
    public static final String KEY_LAUNCH_SESSION = "launch_session";
    public static final String KEY_RETURN_KEY_BEHAVIOR = "returnKeyBehavior";
    public static final String KEY_SHOW_CHAT_TITLE = "appearance.show_chat_title";
    public static final String KEY_THEME_MODE = "theme_mode";
    public static final String KEY_TOOL_PREVIEW = "tool_preview";
    public static final String PREF_APPEARANCE = "appearance_prefs";
    private static final float APP_ICON_TILE_MAX_WIDTH = Dp.constructor-impl(192);
    private static final List<Integer> fontScaleLabelRes = CollectionsKt.listOf(new Integer[]{null, Integer.valueOf(R.string.appearance_font_scale_small), Integer.valueOf(R.string.common_default), Integer.valueOf(R.string.appearance_font_scale_medium), Integer.valueOf(R.string.appearance_font_scale_large), null});
    private static final List<String> fontScaleCodes = CollectionsKt.listOf(new String[]{"XS", "", "", "", "", "XL"});
    private static final List<Integer> fontScaleValues = CollectionsKt.listOf(new Integer[]{-2, -1, 0, 1, 2, 3});
    private static final List<Float> fontScaleMultipliers = CollectionsKt.listOf(new Float[]{Float.valueOf(0.88f), Float.valueOf(0.94f), Float.valueOf(1.0f), Float.valueOf(1.06f), Float.valueOf(1.12f), Float.valueOf(1.21f)});
    private static final List<LanguageOption> languageOptions = CollectionsKt.listOf(new LanguageOption[]{new LanguageOption("", "🌐", ""), new LanguageOption("en", "🇺🇸", "English"), new LanguageOption("zh", "🇨🇳", "简体中文"), new LanguageOption("zh-Hant", "🇭🇰", "繁體中文"), new LanguageOption("ja", "🇯🇵", "日本語"), new LanguageOption("ko", "🇰🇷", "한국어"), new LanguageOption("fr", "🇫🇷", "Français"), new LanguageOption("de", "🇩🇪", "Deutsch"), new LanguageOption("ru", "🇷🇺", "Русский"), new LanguageOption("es", "🇪🇸", "Español"), new LanguageOption("id", "🇮🇩", "Bahasa Indonesia"), new LanguageOption("ms", "🇲🇾", "Bahasa Melayu"), new LanguageOption("fil", "🇵🇭", "Filipino"), new LanguageOption("th", "🇹🇭", "ไทย"), new LanguageOption("tr", "🇹🇷", "Türkçe"), new LanguageOption("pl", "🇵🇱", "Polski"), new LanguageOption("ro", "🇷🇴", "Română"), new LanguageOption("pt-BR", "🇧🇷", "Português (Brasil)"), new LanguageOption("hr", "🇭🇷", "Hrvatski"), new LanguageOption("it", "🇮🇹", "Italiano"), new LanguageOption("nl", "🇳🇱", "Nederlands"), new LanguageOption("hu", "🇭🇺", "Magyar"), new LanguageOption("cs", "🇨🇿", "Čeština"), new LanguageOption("fa", "🇮🇷", "فارسی")});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceRowIcon_RPmYEkk$lambda$64(ImageVector imageVector, long j, int i, Composer composer, int i2) {
        m129AppearanceRowIconRPmYEkk(imageVector, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceScreen$lambda$51(Function0 function0, Function1 function1, int i, int i2, Composer composer, int i3) {
        AppearanceScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FontScaleSliderRow$lambda$63(String str, int i, Function1 function1, boolean z, int i2, Composer composer, int i3) {
        FontScaleSliderRow(str, i, function1, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final boolean returnKeySendsMessage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getAppearancePrefs(context).getInt(KEY_RETURN_KEY_BEHAVIOR, 0) == 1;
    }

    public static final boolean keepScreenAwakeEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getAppearancePrefs(context).getBoolean(KEY_KEEP_SCREEN_AWAKE, false);
    }

    public static final boolean autoGroupingEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getAppearancePrefs(context).getBoolean(KEY_AUTO_GROUPING, true);
    }

    public static final boolean showChatTitleEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getAppearancePrefs(context).getBoolean(KEY_SHOW_CHAT_TITLE, true);
    }

    public static final boolean autoExpandThinkingEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getAppearancePrefs(context).getBoolean(KEY_AUTO_EXPAND_THINKING, true);
    }

    public static final SharedPreferences getAppearancePrefs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_APPEARANCE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public static final int getThemeMode(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getAppearancePrefs(context).getInt(KEY_THEME_MODE, 0);
    }

    public static final float getFontScale(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return fontScaleForLevel(getAppearancePrefs(context).getInt(key, 0));
    }

    public static final float fontScaleForLevel(int level) {
        int idx = RangesKt.coerceIn(fontScaleValues.indexOf(Integer.valueOf(level)), 0, CollectionsKt.getLastIndex(fontScaleMultipliers));
        return fontScaleMultipliers.get(idx).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceScreen$lambda$1$lambda$0(int it) {
        return Unit.INSTANCE;
    }

    public static final void AppearanceScreen(final Function0<Unit> function0, Function1<? super Integer, Unit> function1, Composer $composer, final int $changed, final int i) {
        final Function1<? super Integer, Unit> function2;
        Function1<? super Integer, Unit> function3;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(470686172);
        ComposerKt.sourceInformation($composer2, "C(AppearanceScreen)281@16270L2,283@16309L7,284@16333L40,286@16396L63,287@16485L67,288@16582L72,289@16682L75,290@16781L69,291@16872L81,292@16985L79,293@17098L176,296@17305L77,297@17408L72,298@17505L70,299@17602L68,300@17695L65,301@17785L66,302@17880L68,303@17976L63,308@18265L7,309@18332L10,316@18746L41,316@18806L24908,316@18721L24993:AppearanceScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            function2 = function1;
        } else if (($changed & 48) == 0) {
            function2 = function1;
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        } else {
            function2 = function1;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (i2 != 0) {
                $composer2.startReplaceGroup(793439321);
                ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return AppearanceScreenKt.AppearanceScreen$lambda$1$lambda$0(((Integer) obj).intValue());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                function3 = (Function1) it$iv;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(470686172, $dirty2, -1, "com.openminis.app.ui.settings.AppearanceScreen (AppearanceScreen.kt:282)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            $composer2.startReplaceGroup(793441375);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = getAppearancePrefs(context);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final SharedPreferences prefs = (SharedPreferences) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793443414);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotIntStateKt.mutableIntStateOf(prefs.getInt(KEY_THEME_MODE, 0));
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableIntState themeMode$delegate = (MutableIntState) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793446266);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotIntStateKt.mutableIntStateOf(prefs.getInt(KEY_LAUNCH_SESSION, 0));
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableIntState launchSession$delegate = (MutableIntState) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793449375);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotIntStateKt.mutableIntStateOf(prefs.getInt(KEY_RETURN_KEY_BEHAVIOR, 0));
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            final MutableIntState returnKeyBehavior$delegate = (MutableIntState) it$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793452578);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs.getBoolean(KEY_KEEP_SCREEN_AWAKE, false)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            final MutableState keepScreenAwake$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793455740);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs.getBoolean(KEY_TOOL_PREVIEW, true)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            final MutableState toolPreview$delegate = (MutableState) it$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793458664);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs.getBoolean(KEY_FOLD_TOOLS, true)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            final MutableState foldTools$delegate = (MutableState) it$iv8;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793462278);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs.getBoolean(KEY_AUTO_FOCUS_AFTER_REPLY, true)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv9);
                it$iv9 = value$iv9;
            }
            final MutableState autoFocusAfterReply$delegate = (MutableState) it$iv9;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793465991);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs.getBoolean("chat.confirmBeforeStopping", false)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv10);
                it$iv10 = value$iv10;
            }
            final MutableState confirmBeforeStopping$delegate = (MutableState) it$iv10;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793472516);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs.getBoolean(KEY_AUTO_EXPAND_THINKING, true)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv11);
                it$iv11 = value$iv11;
            }
            final MutableState autoExpandThinking$delegate = (MutableState) it$iv11;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793475807);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv12 = $composer2.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv12 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs.getBoolean(KEY_SHOW_CHAT_TITLE, true)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv12);
                it$iv12 = value$iv12;
            }
            final MutableState showChatTitle$delegate = (MutableState) it$iv12;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793478909);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv13 = $composer2.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv13 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs.getBoolean(KEY_AUTO_GROUPING, true)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv13);
                it$iv13 = value$iv13;
            }
            final MutableState autoGrouping$delegate = (MutableState) it$iv13;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793482011);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv14 = $composer2.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv14 = SnapshotIntStateKt.mutableIntStateOf(prefs.getInt(KEY_FONT_CHAT_INPUT, 0));
                $composer2.updateRememberedValue(value$iv14);
                it$iv14 = value$iv14;
            }
            final MutableIntState chatInputLevel$delegate = (MutableIntState) it$iv14;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793484984);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv15 = $composer2.rememberedValue();
            if (it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv15 = SnapshotIntStateKt.mutableIntStateOf(prefs.getInt(KEY_FONT_MESSAGE, 0));
                $composer2.updateRememberedValue(value$iv15);
                it$iv15 = value$iv15;
            }
            final MutableIntState messageLevel$delegate = (MutableIntState) it$iv15;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793487865);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv16 = $composer2.rememberedValue();
            if (it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv16 = SnapshotIntStateKt.mutableIntStateOf(prefs.getInt(KEY_FONT_APP_BASE, 0));
                $composer2.updateRememberedValue(value$iv16);
                it$iv16 = value$iv16;
            }
            final MutableIntState appBaseLevel$delegate = (MutableIntState) it$iv16;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793490907);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv17 = $composer2.rememberedValue();
            if (it$iv17 == Composer.Companion.getEmpty()) {
                String string = prefs.getString(KEY_LANGUAGE, "");
                Object value$iv17 = SnapshotStateKt.mutableStateOf$default(string != null ? string : "", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv17);
                it$iv17 = value$iv17;
            }
            final MutableState selectedLanguage$delegate = (MutableState) it$iv17;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(793493974);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            Object it$iv18 = $composer2.rememberedValue();
            if (it$iv18 == Composer.Companion.getEmpty()) {
                Object value$iv18 = SnapshotStateKt.mutableStateOf$default(AppIconRepository.INSTANCE.current(context), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv18);
                it$iv18 = value$iv18;
            }
            final MutableState selectedAppIcon$delegate = (MutableState) it$iv18;
            $composer2.endReplaceGroup();
            final boolean fontsModified = (AppearanceScreen$lambda$37(chatInputLevel$delegate) == 0 && AppearanceScreen$lambda$40(messageLevel$delegate) == 0 && AppearanceScreen$lambda$43(appBaseLevel$delegate) == 0) ? false : true;
            CompositionLocal this_$iv2 = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean mibotUi = ((Boolean) objConsume2).booleanValue();
            long muted = MibotTokens.INSTANCE.iconTint-WaAFU9c($composer2, 6);
            final long tilePurple = mibotUi ? muted : OmegaTokens.INSTANCE.getAccent2-0d7_KjU();
            final long tileBlue = mibotUi ? muted : OmegaTokens.INSTANCE.getAccent-0d7_KjU();
            final long tileOrange = mibotUi ? muted : OmegaTokens.INSTANCE.getWarn-0d7_KjU();
            final long tileGreen = mibotUi ? muted : OmegaTokens.INSTANCE.getOk-0d7_KjU();
            final long tileTeal = mibotUi ? muted : ColorKt.Color(4284139770L);
            final Function1<? super Integer, Unit> function4 = function3;
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.appearance_title, $composer2, 0), function0, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(321007934, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt.AppearanceScreen.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer3, "C324@19159L49,325@19231L48,326@19291L1091,323@19121L1261,355@20660L50,356@20733L49,357@20794L1164,354@20622L1336,386@22351L54,387@22428L53,388@22493L1126,385@22313L1306,420@23983L54,421@24060L53,422@24125L486,419@23945L666,438@24692L56,439@24771L55,440@24838L466,437@24654L650,458@25546L42,459@25611L49,460@25672L454,457@25508L618,480@26525L57,481@26605L63,482@26680L498,479@26487L691,500@27425L66,501@27514L65,502@27591L500,499@27387L704,521@28430L66,522@28508L560,520@28392L676,541@29388L54,542@29465L58,543@29535L566,540@29350L751,562@30346L52,563@30421L56,564@30489L547,561@30308L728,581@31111L53,582@31187L52,583@31251L2335,580@31073L2513,651@34249L52,652@34324L51,653@34387L7300,650@34211L7476,800@41761L52,801@41836L51,802@41899L1769,799@41723L1945,836@43678L30:AppearanceScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(321007934, $changed2, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous> (AppearanceScreen.kt:323)");
                        }
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_theme, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_theme_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(301607002, true, new AnonymousClass1(tilePurple, tileOrange, prefs, function4, themeMode$delegate), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_launch, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_launch_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-1238394365, true, new C00142(tileBlue, tileTeal, tileGreen, prefs, launchSession$delegate), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_return_key, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_return_key_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-1583310110, true, new AnonymousClass3(prefs, returnKeyBehavior$delegate, tilePurple, tileGreen), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_keep_awake, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_keep_awake_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-1928225855, true, new AnonymousClass4(prefs, tileGreen, keepScreenAwake$delegate), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_tool_preview, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_tool_preview_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(2021825696, true, new AnonymousClass5(prefs, tileTeal, toolPreview$delegate), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.tool_fold_section, $composer3, 0), StringResources_androidKt.stringResource(R.string.tool_fold_setting_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(1676909951, true, new AnonymousClass6(prefs, tileTeal, foldTools$delegate), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_deep_thinking, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_auto_expand_thinking_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(1331994206, true, new AnonymousClass7(prefs, tilePurple, autoExpandThinking$delegate), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_auto_focus_after_reply, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_auto_focus_after_reply_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(987078461, true, new AnonymousClass8(prefs, tileBlue, autoFocusAfterReply$delegate), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.appearance_confirm_before_stopping_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(642162716, true, new AnonymousClass9(prefs, confirmBeforeStopping$delegate), $composer3, 54), $composer3, 3072, 5);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_chat_title, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_show_chat_title_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(297246971, true, new AnonymousClass10(prefs, tileBlue, showChatTitle$delegate), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_grouping, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_auto_grouping_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(157439719, true, new AnonymousClass11(prefs, tileBlue, autoGrouping$delegate), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_font_size, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_font_size_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-187476026, true, new AnonymousClass12(tileOrange, prefs, fontsModified, chatInputLevel$delegate, messageLevel$delegate, appBaseLevel$delegate), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_app_icon, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_app_icon_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-532391771, true, new AnonymousClass13(context, selectedAppIcon$delegate), $composer3, 54), $composer3, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.appearance_section_language, $composer3, 0), StringResources_androidKt.stringResource(R.string.appearance_language_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-877307516, true, new AnonymousClass14(prefs, context, selectedLanguage$delegate), $composer3, 54), $composer3, 3072, 4);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer3, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Function1<Integer, Unit> $onThemeChanged;
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ MutableIntState $themeMode$delegate;
                    final /* synthetic */ long $tileOrange;
                    final /* synthetic */ long $tilePurple;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(long j, long j2, SharedPreferences sharedPreferences, Function1<? super Integer, Unit> function1, MutableIntState mutableIntState) {
                        this.$tilePurple = j;
                        this.$tileOrange = j2;
                        this.$prefs = sharedPreferences;
                        this.$onThemeChanged = function1;
                        this.$themeMode$delegate = mutableIntState;
                    }

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$1$ThemeRow, reason: from toString */
                    /* JADX INFO: compiled from: AppearanceScreen.kt */
                    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000e\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ,\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"com/openminis/app/ui/settings/AppearanceScreenKt$AppearanceScreen$2$1$ThemeRow", "", "label", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "tint", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getTint", "()J", "J", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;J)Lcom/openminis/app/ui/settings/AppearanceScreenKt$AppearanceScreen$2$1$ThemeRow;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                    public static final /* data */ class ThemeRow {
                        private final ImageVector icon;
                        private final String label;
                        private final long tint;

                        public /* synthetic */ ThemeRow(String str, ImageVector imageVector, long j, DefaultConstructorMarker defaultConstructorMarker) {
                            this(str, imageVector, j);
                        }

                        public static /* synthetic */ ThemeRow copy$default(ThemeRow themeRow, String str, ImageVector imageVector, long j, int i, Object obj) {
                            if ((i & 1) != 0) {
                                str = themeRow.label;
                            }
                            if ((i & 2) != 0) {
                                imageVector = themeRow.icon;
                            }
                            if ((i & 4) != 0) {
                                j = themeRow.tint;
                            }
                            return themeRow.copy(str, imageVector, j);
                        }

                        /* JADX INFO: renamed from: component1, reason: from getter */
                        public final String getLabel() {
                            return this.label;
                        }

                        /* JADX INFO: renamed from: component2, reason: from getter */
                        public final ImageVector getIcon() {
                            return this.icon;
                        }

                        /* JADX INFO: renamed from: component3, reason: from getter */
                        public final long getTint() {
                            return this.tint;
                        }

                        public final ThemeRow copy(String label, ImageVector icon, long tint) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(icon, "icon");
                            return new ThemeRow(label, icon, tint, null);
                        }

                        public boolean equals(Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof ThemeRow)) {
                                return false;
                            }
                            ThemeRow themeRow = (ThemeRow) other;
                            return Intrinsics.areEqual(this.label, themeRow.label) && Intrinsics.areEqual(this.icon, themeRow.icon) && Color.equals-impl0(this.tint, themeRow.tint);
                        }

                        public int hashCode() {
                            return (((this.label.hashCode() * 31) + this.icon.hashCode()) * 31) + Color.hashCode-impl(this.tint);
                        }

                        public String toString() {
                            return "ThemeRow(label=" + this.label + ", icon=" + this.icon + ", tint=" + Color.toString-impl(this.tint) + ")";
                        }

                        private ThemeRow(String label, ImageVector icon, long tint) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(icon, "icon");
                            this.label = label;
                            this.icon = icon;
                            this.tint = tint;
                        }

                        public final ImageVector getIcon() {
                            return this.icon;
                        }

                        public final String getLabel() {
                            return this.label;
                        }

                        public final long getTint() {
                            return this.tint;
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C329@19445L48,330@19564L47,331@19677L46,*337@19982L180,342@20194L85,334@19844L514:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(301607002, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:327)");
                            }
                            boolean z = false;
                            boolean z2 = true;
                            List themeRows = CollectionsKt.listOf(new ThemeRow[]{new ThemeRow(StringResources_androidKt.stringResource(R.string.appearance_theme_system, $composer, 0), BrightnessAutoKt.getBrightnessAuto(Icons.Outlined.INSTANCE), this.$tilePurple, null), new ThemeRow(StringResources_androidKt.stringResource(R.string.appearance_theme_light, $composer, 0), LightModeKt.getLightMode(Icons.Outlined.INSTANCE), this.$tileOrange, null), new ThemeRow(StringResources_androidKt.stringResource(R.string.appearance_theme_dark, $composer, 0), DarkModeKt.getDarkMode(Icons.Outlined.INSTANCE), this.$tilePurple, null)});
                            List $this$forEachIndexed$iv = themeRows;
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final Function1<Integer, Unit> function1 = this.$onThemeChanged;
                            final MutableIntState mutableIntState = this.$themeMode$delegate;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final ThemeRow row = (ThemeRow) item$iv;
                                final int idx = index$iv;
                                String label = row.getLabel();
                                boolean z3 = AppearanceScreenKt.AppearanceScreen$lambda$4(mutableIntState) == idx ? z2 : z;
                                $composer.startReplaceGroup(753201160);
                                ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(idx) | $composer.changedInstance(sharedPreferences) | $composer.changed(function1);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$1$$ExternalSyntheticLambda0
                                        public final Object invoke() {
                                            return AppearanceScreenKt.AnonymousClass2.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(idx, sharedPreferences, function1, mutableIntState);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                Function0 function0 = (Function0) it$iv;
                                $composer.endReplaceGroup();
                                SharedPreferences sharedPreferences2 = sharedPreferences;
                                SettingsComponentsKt.SettingsChoiceRow(label, z3, function0, ComposableLambdaKt.rememberComposableLambda(428794120, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$1$1$2
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer2, int $changed2) {
                                        ComposerKt.sourceInformation($composer2, "C343@20220L37:AppearanceScreen.kt#jsbuih");
                                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(428794120, $changed2, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppearanceScreen.kt:343)");
                                            }
                                            AppearanceScreenKt.m129AppearanceRowIconRPmYEkk(row.getIcon(), row.getTint(), $composer2, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer2.skipToGroupEnd();
                                    }
                                }, $composer, 54), idx < themeRows.size() - 1, $composer, 3072, 0);
                                mutableIntState = mutableIntState;
                                sharedPreferences = sharedPreferences2;
                                index$iv = index$iv2;
                                z2 = true;
                                function1 = function1;
                                z = false;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(int $idx, SharedPreferences $prefs, Function1 $onThemeChanged, MutableIntState $themeMode$delegate) {
                        AppearanceScreenKt.AppearanceScreen$lambda$5($themeMode$delegate, $idx);
                        $prefs.edit().putInt(AppearanceScreenKt.KEY_THEME_MODE, $idx).apply();
                        $onThemeChanged.invoke(Integer.valueOf($idx));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class C00142 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableIntState $launchSession$delegate;
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ long $tileBlue;
                    final /* synthetic */ long $tileGreen;
                    final /* synthetic */ long $tileTeal;

                    C00142(long j, long j2, long j3, SharedPreferences sharedPreferences, MutableIntState mutableIntState) {
                        this.$tileBlue = j;
                        this.$tileTeal = j2;
                        this.$tileGreen = j3;
                        this.$prefs = sharedPreferences;
                        this.$launchSession$delegate = mutableIntState;
                    }

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$2$LaunchRow, reason: from toString */
                    /* JADX INFO: compiled from: AppearanceScreen.kt */
                    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000e\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ,\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"com/openminis/app/ui/settings/AppearanceScreenKt$AppearanceScreen$2$2$LaunchRow", "", "label", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "tint", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getTint", "()J", "J", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;J)Lcom/openminis/app/ui/settings/AppearanceScreenKt$AppearanceScreen$2$2$LaunchRow;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                    public static final /* data */ class LaunchRow {
                        private final ImageVector icon;
                        private final String label;
                        private final long tint;

                        public /* synthetic */ LaunchRow(String str, ImageVector imageVector, long j, DefaultConstructorMarker defaultConstructorMarker) {
                            this(str, imageVector, j);
                        }

                        public static /* synthetic */ LaunchRow copy$default(LaunchRow launchRow, String str, ImageVector imageVector, long j, int i, Object obj) {
                            if ((i & 1) != 0) {
                                str = launchRow.label;
                            }
                            if ((i & 2) != 0) {
                                imageVector = launchRow.icon;
                            }
                            if ((i & 4) != 0) {
                                j = launchRow.tint;
                            }
                            return launchRow.copy(str, imageVector, j);
                        }

                        /* JADX INFO: renamed from: component1, reason: from getter */
                        public final String getLabel() {
                            return this.label;
                        }

                        /* JADX INFO: renamed from: component2, reason: from getter */
                        public final ImageVector getIcon() {
                            return this.icon;
                        }

                        /* JADX INFO: renamed from: component3, reason: from getter */
                        public final long getTint() {
                            return this.tint;
                        }

                        public final LaunchRow copy(String label, ImageVector icon, long tint) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(icon, "icon");
                            return new LaunchRow(label, icon, tint, null);
                        }

                        public boolean equals(Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof LaunchRow)) {
                                return false;
                            }
                            LaunchRow launchRow = (LaunchRow) other;
                            return Intrinsics.areEqual(this.label, launchRow.label) && Intrinsics.areEqual(this.icon, launchRow.icon) && Color.equals-impl0(this.tint, launchRow.tint);
                        }

                        public int hashCode() {
                            return (((this.label.hashCode() * 31) + this.icon.hashCode()) * 31) + Color.hashCode-impl(this.tint);
                        }

                        public String toString() {
                            return "LaunchRow(label=" + this.label + ", icon=" + this.icon + ", tint=" + Color.toString-impl(this.tint) + ")";
                        }

                        private LaunchRow(String label, ImageVector icon, long tint) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(icon, "icon");
                            this.label = label;
                            this.icon = icon;
                            this.tint = tint;
                        }

                        public final ImageVector getIcon() {
                            return this.icon;
                        }

                        public final String getLabel() {
                            return this.label;
                        }

                        public final long getTint() {
                            return this.tint;
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C360@20951L47,361@21058L47,362@21168L46,363@21288L47,*369@21593L144,373@21769L85,366@21451L483:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1238394365, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:358)");
                        }
                        boolean z = false;
                        boolean z2 = true;
                        List launchRows = CollectionsKt.listOf(new LaunchRow[]{new LaunchRow(StringResources_androidKt.stringResource(R.string.appearance_launch_auto, $composer, 0), BoltKt.getBolt(Icons.Outlined.INSTANCE), this.$tileBlue, null), new LaunchRow(StringResources_androidKt.stringResource(R.string.appearance_launch_last, $composer, 0), HistoryKt.getHistory(Icons.Outlined.INSTANCE), this.$tileTeal, null), new LaunchRow(StringResources_androidKt.stringResource(R.string.appearance_launch_new, $composer, 0), ChatBubbleOutlineKt.getChatBubbleOutline(Icons.Outlined.INSTANCE), this.$tileGreen, null), new LaunchRow(StringResources_androidKt.stringResource(R.string.appearance_launch_home, $composer, 0), HomeKt.getHome(Icons.Outlined.INSTANCE), this.$tileBlue, null)});
                        List $this$forEachIndexed$iv = launchRows;
                        final SharedPreferences sharedPreferences = this.$prefs;
                        final MutableIntState mutableIntState = this.$launchSession$delegate;
                        int index$iv = 0;
                        for (Object item$iv : $this$forEachIndexed$iv) {
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final LaunchRow row = (LaunchRow) item$iv;
                            final int idx = index$iv;
                            String label = row.getLabel();
                            boolean z3 = AppearanceScreenKt.AppearanceScreen$lambda$7(mutableIntState) == idx ? z2 : z;
                            $composer.startReplaceGroup(753252676);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(idx) | $composer.changedInstance(sharedPreferences);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$2$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return AppearanceScreenKt.AnonymousClass2.C00142.invoke$lambda$2$lambda$1$lambda$0(idx, sharedPreferences, mutableIntState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            Function0 function0 = (Function0) it$iv;
                            $composer.endReplaceGroup();
                            z2 = true;
                            SettingsComponentsKt.SettingsChoiceRow(label, z3, function0, ComposableLambdaKt.rememberComposableLambda(-673370629, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$2$1$2
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer2, int $changed2) {
                                    ComposerKt.sourceInformation($composer2, "C374@21795L37:AppearanceScreen.kt#jsbuih");
                                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-673370629, $changed2, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppearanceScreen.kt:374)");
                                        }
                                        AppearanceScreenKt.m129AppearanceRowIconRPmYEkk(row.getIcon(), row.getTint(), $composer2, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer2.skipToGroupEnd();
                                }
                            }, $composer, 54), idx < launchRows.size() - 1, $composer, 3072, 0);
                            sharedPreferences = sharedPreferences;
                            index$iv = index$iv2;
                            mutableIntState = mutableIntState;
                            z = false;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(int $idx, SharedPreferences $prefs, MutableIntState $launchSession$delegate) {
                        AppearanceScreenKt.AppearanceScreen$lambda$8($launchSession$delegate, $idx);
                        $prefs.edit().putInt(AppearanceScreenKt.KEY_LAUNCH_SESSION, $idx).apply();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$3, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ MutableIntState $returnKeyBehavior$delegate;
                    final /* synthetic */ long $tileGreen;
                    final /* synthetic */ long $tilePurple;

                    AnonymousClass3(SharedPreferences sharedPreferences, MutableIntState mutableIntState, long j, long j2) {
                        this.$prefs = sharedPreferences;
                        this.$returnKeyBehavior$delegate = mutableIntState;
                        this.$tilePurple = j;
                        this.$tileGreen = j2;
                    }

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$3$ReturnRow, reason: from toString */
                    /* JADX INFO: compiled from: AppearanceScreen.kt */
                    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\"\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"com/openminis/app/ui/settings/AppearanceScreenKt$AppearanceScreen$2$3$ReturnRow", "", "label", "", "value", "", "<init>", "(Ljava/lang/String;I)V", "getLabel", "()Ljava/lang/String;", "getValue", "()I", "component1", "component2", "copy", "(Ljava/lang/String;I)Lcom/openminis/app/ui/settings/AppearanceScreenKt$AppearanceScreen$2$3$ReturnRow;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                    public static final /* data */ class ReturnRow {
                        private final String label;
                        private final int value;

                        public static /* synthetic */ ReturnRow copy$default(ReturnRow returnRow, String str, int i, int i2, Object obj) {
                            if ((i2 & 1) != 0) {
                                str = returnRow.label;
                            }
                            if ((i2 & 2) != 0) {
                                i = returnRow.value;
                            }
                            return returnRow.copy(str, i);
                        }

                        /* JADX INFO: renamed from: component1, reason: from getter */
                        public final String getLabel() {
                            return this.label;
                        }

                        /* JADX INFO: renamed from: component2, reason: from getter */
                        public final int getValue() {
                            return this.value;
                        }

                        public final ReturnRow copy(String label, int value) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            return new ReturnRow(label, value);
                        }

                        public boolean equals(Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof ReturnRow)) {
                                return false;
                            }
                            ReturnRow returnRow = (ReturnRow) other;
                            return Intrinsics.areEqual(this.label, returnRow.label) && this.value == returnRow.value;
                        }

                        public int hashCode() {
                            return (this.label.hashCode() * 31) + Integer.hashCode(this.value);
                        }

                        public String toString() {
                            return "ReturnRow(label=" + this.label + ", value=" + this.value + ")";
                        }

                        public ReturnRow(String label, int value) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            this.label = label;
                            this.value = value;
                        }

                        public final String getLabel() {
                            return this.label;
                        }

                        public final int getValue() {
                            return this.value;
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:31:0x0101  */
                    /* JADX WARN: Code duplicated, block: B:32:0x0103  */
                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        int idx;
                        final int idx2;
                        boolean z;
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C391@22626L54,392@22712L51,*398@23003L165,402@23200L315,395@22851L744:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1583310110, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:389)");
                            }
                            List returnRows = CollectionsKt.listOf(new ReturnRow[]{new ReturnRow(StringResources_androidKt.stringResource(R.string.appearance_return_key_newline, $composer, 0), 0), new ReturnRow(StringResources_androidKt.stringResource(R.string.appearance_return_key_send, $composer, 0), 1)});
                            List $this$forEachIndexed$iv = returnRows;
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final MutableIntState mutableIntState = this.$returnKeyBehavior$delegate;
                            long j = this.$tilePurple;
                            long j2 = this.$tileGreen;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final ReturnRow row = (ReturnRow) item$iv;
                                String label = row.getLabel();
                                boolean z2 = AppearanceScreenKt.AppearanceScreen$lambda$10(mutableIntState) == row.getValue();
                                $composer.startReplaceGroup(753297817);
                                ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(row) | $composer.changedInstance(sharedPreferences);
                                Object value$iv = $composer.rememberedValue();
                                if (!invalid$iv) {
                                    idx = index$iv;
                                    if (value$iv == Composer.Companion.getEmpty()) {
                                    }
                                    Function0 function0 = (Function0) value$iv;
                                    $composer.endReplaceGroup();
                                    idx2 = idx;
                                    final long j3 = j2;
                                    final long j4 = j;
                                    long j5 = j;
                                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1057301673, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$3$1$2
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                            invoke((Composer) p1, ((Number) p2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer2, int $changed2) {
                                            ComposerKt.sourceInformation($composer2, "C:AppearanceScreen.kt#jsbuih");
                                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1057301673, $changed2, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppearanceScreen.kt:403)");
                                                }
                                                if (idx2 == 0) {
                                                    $composer2.startReplaceGroup(-1202890898);
                                                    ComposerKt.sourceInformation($composer2, "404@23270L73");
                                                    AppearanceScreenKt.m129AppearanceRowIconRPmYEkk(KeyboardReturnKt.getKeyboardReturn(Icons.AutoMirrored.Outlined.INSTANCE), j4, $composer2, 0);
                                                    $composer2.endReplaceGroup();
                                                } else {
                                                    $composer2.startReplaceGroup(-1202757319);
                                                    ComposerKt.sourceInformation($composer2, "406@23405L62");
                                                    AppearanceScreenKt.m129AppearanceRowIconRPmYEkk(SendKt.getSend(Icons.AutoMirrored.Outlined.INSTANCE), j3, $composer2, 0);
                                                    $composer2.endReplaceGroup();
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer2.skipToGroupEnd();
                                        }
                                    }, $composer, 54);
                                    if (idx2 < returnRows.size() - 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    SettingsComponentsKt.SettingsChoiceRow(label, z2, function0, function2RememberComposableLambda, z, $composer, 3072, 0);
                                    mutableIntState = mutableIntState;
                                    index$iv = index$iv2;
                                    sharedPreferences = sharedPreferences;
                                    j2 = j3;
                                    j = j5;
                                } else {
                                    idx = index$iv;
                                }
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$3$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(row, sharedPreferences, mutableIntState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                Function0 function1 = (Function0) value$iv;
                                $composer.endReplaceGroup();
                                idx2 = idx;
                                final long j6 = j2;
                                final long j7 = j;
                                long j8 = j;
                                Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1057301673, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$3$1$2
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer2, int $changed2) {
                                        ComposerKt.sourceInformation($composer2, "C:AppearanceScreen.kt#jsbuih");
                                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1057301673, $changed2, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppearanceScreen.kt:403)");
                                            }
                                            if (idx2 == 0) {
                                                $composer2.startReplaceGroup(-1202890898);
                                                ComposerKt.sourceInformation($composer2, "404@23270L73");
                                                AppearanceScreenKt.m129AppearanceRowIconRPmYEkk(KeyboardReturnKt.getKeyboardReturn(Icons.AutoMirrored.Outlined.INSTANCE), j7, $composer2, 0);
                                                $composer2.endReplaceGroup();
                                            } else {
                                                $composer2.startReplaceGroup(-1202757319);
                                                ComposerKt.sourceInformation($composer2, "406@23405L62");
                                                AppearanceScreenKt.m129AppearanceRowIconRPmYEkk(SendKt.getSend(Icons.AutoMirrored.Outlined.INSTANCE), j6, $composer2, 0);
                                                $composer2.endReplaceGroup();
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer2.skipToGroupEnd();
                                    }
                                }, $composer, 54);
                                if (idx2 < returnRows.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                SettingsComponentsKt.SettingsChoiceRow(label, z2, function1, function2RememberComposableLambda2, z, $composer, 3072, 0);
                                mutableIntState = mutableIntState;
                                index$iv = index$iv2;
                                sharedPreferences = sharedPreferences;
                                j2 = j6;
                                j = j8;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(ReturnRow $row, SharedPreferences $prefs, MutableIntState $returnKeyBehavior$delegate) {
                        AppearanceScreenKt.AppearanceScreen$lambda$11($returnKeyBehavior$delegate, $row.getValue());
                        $prefs.edit().putInt(AppearanceScreenKt.KEY_RETURN_KEY_BEHAVIOR, $row.getValue()).apply();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$4, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $keepScreenAwake$delegate;
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ long $tileGreen;

                    AnonymousClass4(SharedPreferences sharedPreferences, long j, MutableState<Boolean> mutableState) {
                        this.$prefs = sharedPreferences;
                        this.$tileGreen = j;
                        this.$keepScreenAwake$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C426@24279L52,428@24410L139,423@24139L462:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1928225855, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:423)");
                            }
                            ImageVector screenLockPortrait = ScreenLockPortraitKt.getScreenLockPortrait(Icons.Outlined.INSTANCE);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.appearance_keep_awake_title, $composer, 0);
                            boolean zAppearanceScreen$lambda$13 = AppearanceScreenKt.AppearanceScreen$lambda$13(this.$keepScreenAwake$delegate);
                            $composer.startReplaceGroup(1014681312);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$prefs);
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final MutableState<Boolean> mutableState = this.$keepScreenAwake$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$4$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass4.invoke$lambda$1$lambda$0(sharedPreferences, mutableState, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, zAppearanceScreen$lambda$13, (Function1) it$iv, screenLockPortrait, this.$tileGreen, false, false, $composer, 12582912, 66);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SharedPreferences $prefs, MutableState $keepScreenAwake$delegate, boolean it) {
                        AppearanceScreenKt.AppearanceScreen$lambda$14($keepScreenAwake$delegate, it);
                        $prefs.edit().putBoolean(AppearanceScreenKt.KEY_KEEP_SCREEN_AWAKE, it).apply();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$5, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ long $tileTeal;
                    final /* synthetic */ MutableState<Boolean> $toolPreview$delegate;

                    AnonymousClass5(SharedPreferences sharedPreferences, long j, MutableState<Boolean> mutableState) {
                        this.$prefs = sharedPreferences;
                        this.$tileTeal = j;
                        this.$toolPreview$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C444@24983L54,446@25112L130,441@24852L442:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2021825696, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:441)");
                            }
                            ImageVector visibility = VisibilityKt.getVisibility(Icons.Outlined.INSTANCE);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.appearance_tool_preview_title, $composer, 0);
                            boolean zAppearanceScreen$lambda$16 = AppearanceScreenKt.AppearanceScreen$lambda$16(this.$toolPreview$delegate);
                            $composer.startReplaceGroup(1014703767);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$prefs);
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final MutableState<Boolean> mutableState = this.$toolPreview$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$5$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass5.invoke$lambda$1$lambda$0(sharedPreferences, mutableState, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, zAppearanceScreen$lambda$16, (Function1) it$iv, visibility, this.$tileTeal, false, false, $composer, 12582912, 66);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SharedPreferences $prefs, MutableState $toolPreview$delegate, boolean it) {
                        AppearanceScreenKt.AppearanceScreen$lambda$17($toolPreview$delegate, it);
                        $prefs.edit().putBoolean(AppearanceScreenKt.KEY_TOOL_PREVIEW, it).apply();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$6, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $foldTools$delegate;
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ long $tileTeal;

                    AnonymousClass6(SharedPreferences sharedPreferences, long j, MutableState<Boolean> mutableState) {
                        this.$prefs = sharedPreferences;
                        this.$tileTeal = j;
                        this.$foldTools$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C464@25817L48,466@25938L126,461@25686L430:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1676909951, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:461)");
                            }
                            ImageVector unfoldLess = UnfoldLessKt.getUnfoldLess(Icons.Outlined.INSTANCE);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.tool_fold_setting_title, $composer, 0);
                            boolean zAppearanceScreen$lambda$19 = AppearanceScreenKt.AppearanceScreen$lambda$19(this.$foldTools$delegate);
                            $composer.startReplaceGroup(1014730195);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$prefs);
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final MutableState<Boolean> mutableState = this.$foldTools$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$6$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass6.invoke$lambda$1$lambda$0(sharedPreferences, mutableState, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, zAppearanceScreen$lambda$19, (Function1) it$iv, unfoldLess, this.$tileTeal, false, false, $composer, 12582912, 66);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SharedPreferences $prefs, MutableState $foldTools$delegate, boolean it) {
                        AppearanceScreenKt.AppearanceScreen$lambda$20($foldTools$delegate, it);
                        $prefs.edit().putBoolean(AppearanceScreenKt.KEY_FOLD_TOOLS, it).apply();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$7, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass7 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $autoExpandThinking$delegate;
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ long $tilePurple;

                    AnonymousClass7(SharedPreferences sharedPreferences, long j, MutableState<Boolean> mutableState) {
                        this.$prefs = sharedPreferences;
                        this.$tilePurple = j;
                        this.$autoExpandThinking$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C486@26827L62,488@26971L145,483@26694L474:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1331994206, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:483)");
                            }
                            ImageVector psychology = PsychologyKt.getPsychology(Icons.Outlined.INSTANCE);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.appearance_auto_expand_thinking_title, $composer, 0);
                            boolean zAppearanceScreen$lambda$28 = AppearanceScreenKt.AppearanceScreen$lambda$28(this.$autoExpandThinking$delegate);
                            $composer.startReplaceGroup(1014763270);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$prefs);
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final MutableState<Boolean> mutableState = this.$autoExpandThinking$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$7$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass7.invoke$lambda$1$lambda$0(sharedPreferences, mutableState, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, zAppearanceScreen$lambda$28, (Function1) it$iv, psychology, this.$tilePurple, false, false, $composer, 12582912, 66);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SharedPreferences $prefs, MutableState $autoExpandThinking$delegate, boolean it) {
                        AppearanceScreenKt.AppearanceScreen$lambda$29($autoExpandThinking$delegate, it);
                        $prefs.edit().putBoolean(AppearanceScreenKt.KEY_AUTO_EXPAND_THINKING, it).apply();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$8, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass8 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $autoFocusAfterReply$delegate;
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ long $tileBlue;

                    AnonymousClass8(SharedPreferences sharedPreferences, long j, MutableState<Boolean> mutableState) {
                        this.$prefs = sharedPreferences;
                        this.$tileBlue = j;
                        this.$autoFocusAfterReply$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C506@27734L64,508@27881L148,503@27605L476:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(987078461, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:503)");
                            }
                            ImageVector keyboard = KeyboardKt.getKeyboard(Icons.Outlined.INSTANCE);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.appearance_auto_focus_after_reply_title, $composer, 0);
                            boolean zAppearanceScreen$lambda$22 = AppearanceScreenKt.AppearanceScreen$lambda$22(this.$autoFocusAfterReply$delegate);
                            $composer.startReplaceGroup(1014792393);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$prefs);
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final MutableState<Boolean> mutableState = this.$autoFocusAfterReply$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$8$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass8.invoke$lambda$1$lambda$0(sharedPreferences, mutableState, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, zAppearanceScreen$lambda$22, (Function1) it$iv, keyboard, this.$tileBlue, false, false, $composer, 12582912, 66);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SharedPreferences $prefs, MutableState $autoFocusAfterReply$delegate, boolean it) {
                        AppearanceScreenKt.AppearanceScreen$lambda$23($autoFocusAfterReply$delegate, it);
                        $prefs.edit().putBoolean(AppearanceScreenKt.KEY_AUTO_FOCUS_AFTER_REPLY, it).apply();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$9, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass9 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $confirmBeforeStopping$delegate;
                    final /* synthetic */ SharedPreferences $prefs;

                    AnonymousClass9(SharedPreferences sharedPreferences, MutableState<Boolean> mutableState) {
                        this.$prefs = sharedPreferences;
                        this.$confirmBeforeStopping$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C526@28676L65,528@28826L180,523@28522L536:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(642162716, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:523)");
                            }
                            ImageVector stopCircle = StopCircleKt.getStopCircle(Icons.Outlined.INSTANCE);
                            long j = OmegaTokens.INSTANCE.getBad-0d7_KjU();
                            String strStringResource = StringResources_androidKt.stringResource(R.string.appearance_confirm_before_stopping_title, $composer, 0);
                            boolean zAppearanceScreen$lambda$25 = AppearanceScreenKt.AppearanceScreen$lambda$25(this.$confirmBeforeStopping$delegate);
                            $composer.startReplaceGroup(1014822665);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$prefs);
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final MutableState<Boolean> mutableState = this.$confirmBeforeStopping$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$9$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass9.invoke$lambda$1$lambda$0(sharedPreferences, mutableState, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, zAppearanceScreen$lambda$25, (Function1) it$iv, stopCircle, j, false, false, $composer, 12582912, 66);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SharedPreferences $prefs, MutableState $confirmBeforeStopping$delegate, boolean it) {
                        AppearanceScreenKt.AppearanceScreen$lambda$26($confirmBeforeStopping$delegate, it);
                        $prefs.edit().putBoolean("chat.confirmBeforeStopping", it).apply();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$10, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass10 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ MutableState<Boolean> $showChatTitle$delegate;
                    final /* synthetic */ long $tileBlue;

                    AnonymousClass10(SharedPreferences sharedPreferences, long j, MutableState<Boolean> mutableState) {
                        this.$prefs = sharedPreferences;
                        this.$tileBlue = j;
                        this.$showChatTitle$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C547@29687L51,548@29767L60,550@29904L135,544@29549L542:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(297246971, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:544)");
                            }
                            ImageVector chatBubbleOutline = ChatBubbleOutlineKt.getChatBubbleOutline(Icons.Outlined.INSTANCE);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.appearance_show_chat_title, $composer, 0);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.appearance_show_chat_title_subtitle, $composer, 0);
                            boolean zAppearanceScreen$lambda$31 = AppearanceScreenKt.AppearanceScreen$lambda$31(this.$showChatTitle$delegate);
                            $composer.startReplaceGroup(1014857116);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$prefs);
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final MutableState<Boolean> mutableState = this.$showChatTitle$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$10$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass10.invoke$lambda$1$lambda$0(sharedPreferences, mutableState, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, strStringResource2, zAppearanceScreen$lambda$31, (Function1) it$iv, chatBubbleOutline, this.$tileBlue, false, false, $composer, 12582912, 64);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SharedPreferences $prefs, MutableState $showChatTitle$delegate, boolean it) {
                        AppearanceScreenKt.AppearanceScreen$lambda$32($showChatTitle$delegate, it);
                        $prefs.edit().putBoolean(AppearanceScreenKt.KEY_SHOW_CHAT_TITLE, it).apply();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$11, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass11 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $autoGrouping$delegate;
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ long $tileBlue;

                    AnonymousClass11(SharedPreferences sharedPreferences, long j, MutableState<Boolean> mutableState) {
                        this.$prefs = sharedPreferences;
                        this.$tileBlue = j;
                        this.$autoGrouping$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C568@30630L49,569@30708L58,571@30842L132,565@30503L523:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(157439719, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:565)");
                            }
                            ImageVector folder = FolderKt.getFolder(Icons.Outlined.INSTANCE);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.appearance_auto_grouping, $composer, 0);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.appearance_auto_grouping_subtitle, $composer, 0);
                            boolean zAppearanceScreen$lambda$34 = AppearanceScreenKt.AppearanceScreen$lambda$34(this.$autoGrouping$delegate);
                            $composer.startReplaceGroup(1014887129);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$prefs);
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final MutableState<Boolean> mutableState = this.$autoGrouping$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$11$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass11.invoke$lambda$1$lambda$0(sharedPreferences, mutableState, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, strStringResource2, zAppearanceScreen$lambda$34, (Function1) it$iv, folder, this.$tileBlue, false, false, $composer, 12582912, 64);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SharedPreferences $prefs, MutableState $autoGrouping$delegate, boolean it) {
                        AppearanceScreenKt.AppearanceScreen$lambda$35($autoGrouping$delegate, it);
                        $prefs.edit().putBoolean(AppearanceScreenKt.KEY_AUTO_GROUPING, it).apply();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$12, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass12 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableIntState $appBaseLevel$delegate;
                    final /* synthetic */ MutableIntState $chatInputLevel$delegate;
                    final /* synthetic */ boolean $fontsModified;
                    final /* synthetic */ MutableIntState $messageLevel$delegate;
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ long $tileOrange;

                    AnonymousClass12(long j, SharedPreferences sharedPreferences, boolean z, MutableIntState mutableIntState, MutableIntState mutableIntState2, MutableIntState mutableIntState3) {
                        this.$tileOrange = j;
                        this.$prefs = sharedPreferences;
                        this.$fontsModified = z;
                        this.$chatInputLevel$delegate = mutableIntState;
                        this.$messageLevel$delegate = mutableIntState2;
                        this.$appBaseLevel$delegate = mutableIntState3;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C587@31392L52,588@31473L55,584@31265L383,594@31705L51,596@31830L132,593@31661L352,603@32070L48,605@32190L127,602@32026L342,612@32425L49,614@32546L128,611@32381L353,621@32784L778:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-187476026, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:584)");
                            }
                            SettingsComponentsKt.m682SettingsRowGQfvpZY(StringResources_androidKt.stringResource(R.string.appearance_font_scale_title, $composer, 0), StringResources_androidKt.stringResource(R.string.appearance_font_scale_subtitle, $composer, 0), FormatSizeKt.getFormatSize(Icons.Outlined.INSTANCE), this.$tileOrange, null, false, true, 0L, null, 0.0f, null, $composer, 1794048, 0, 1920);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.appearance_font_chat_input, $composer, 0);
                            int iAppearanceScreen$lambda$37 = AppearanceScreenKt.AppearanceScreen$lambda$37(this.$chatInputLevel$delegate);
                            $composer.startReplaceGroup(1014918745);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$prefs);
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final MutableIntState mutableIntState = this.$chatInputLevel$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$12$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass12.invoke$lambda$1$lambda$0(sharedPreferences, mutableIntState, ((Integer) obj).intValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            AppearanceScreenKt.FontScaleSliderRow(strStringResource, iAppearanceScreen$lambda$37, (Function1) it$iv, true, $composer, 3072);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.appearance_font_message, $composer, 0);
                            int iAppearanceScreen$lambda$40 = AppearanceScreenKt.AppearanceScreen$lambda$40(this.$messageLevel$delegate);
                            $composer.startReplaceGroup(1014930260);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changedInstance(this.$prefs);
                            final SharedPreferences sharedPreferences2 = this.$prefs;
                            final MutableIntState mutableIntState2 = this.$messageLevel$delegate;
                            Object it$iv2 = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$12$$ExternalSyntheticLambda1
                                    public final Object invoke(Object obj) {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass12.invoke$lambda$3$lambda$2(sharedPreferences2, mutableIntState2, ((Integer) obj).intValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            AppearanceScreenKt.FontScaleSliderRow(strStringResource2, iAppearanceScreen$lambda$40, (Function1) it$iv2, true, $composer, 3072);
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.appearance_font_app_base, $composer, 0);
                            int iAppearanceScreen$lambda$43 = AppearanceScreenKt.AppearanceScreen$lambda$43(this.$appBaseLevel$delegate);
                            $composer.startReplaceGroup(1014941653);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv3 = $composer.changedInstance(this.$prefs);
                            final SharedPreferences sharedPreferences3 = this.$prefs;
                            final MutableIntState mutableIntState3 = this.$appBaseLevel$delegate;
                            Object it$iv3 = $composer.rememberedValue();
                            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$12$$ExternalSyntheticLambda2
                                    public final Object invoke(Object obj) {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass12.invoke$lambda$5$lambda$4(sharedPreferences3, mutableIntState3, ((Integer) obj).intValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                                it$iv3 = value$iv3;
                            }
                            $composer.endReplaceGroup();
                            AppearanceScreenKt.FontScaleSliderRow(strStringResource3, iAppearanceScreen$lambda$43, (Function1) it$iv3, this.$fontsModified, $composer, 0);
                            if (this.$fontsModified) {
                                Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 1, (Object) null);
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
                                final SharedPreferences sharedPreferences4 = this.$prefs;
                                final MutableIntState mutableIntState4 = this.$chatInputLevel$delegate;
                                final MutableIntState mutableIntState5 = this.$messageLevel$delegate;
                                final MutableIntState mutableIntState6 = this.$appBaseLevel$delegate;
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                int $changed$iv$iv = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                                Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer.startReusableNode();
                                if ($composer.getInserting()) {
                                    factory$iv$iv$iv = factory$iv$iv$iv2;
                                    $composer.createNode(factory$iv$iv$iv);
                                } else {
                                    factory$iv$iv$iv = factory$iv$iv$iv2;
                                    $composer.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope = RowScopeInstance.INSTANCE;
                                int i2 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, 1887347687, "C627@33050L351,627@33024L520:AppearanceScreen.kt#jsbuih");
                                $composer.startReplaceGroup(753619507);
                                ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                                boolean invalid$iv4 = $composer.changedInstance(sharedPreferences4);
                                Object it$iv4 = $composer.rememberedValue();
                                if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$12$$ExternalSyntheticLambda3
                                        public final Object invoke() {
                                            return AppearanceScreenKt.AnonymousClass2.AnonymousClass12.invoke$lambda$8$lambda$7$lambda$6(sharedPreferences4, mutableIntState4, mutableIntState5, mutableIntState6);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv4);
                                    it$iv4 = value$iv4;
                                }
                                $composer.endReplaceGroup();
                                MinisButtonKt.MinisTextButton((Function0) it$iv4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$AppearanceScreenKt.INSTANCE.m175getLambda1$app_githubDebug(), $composer, 805306368, 510);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SharedPreferences $prefs, MutableIntState $chatInputLevel$delegate, int it) {
                        AppearanceScreenKt.AppearanceScreen$lambda$38($chatInputLevel$delegate, it);
                        $prefs.edit().putInt(AppearanceScreenKt.KEY_FONT_CHAT_INPUT, it).apply();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(SharedPreferences $prefs, MutableIntState $messageLevel$delegate, int it) {
                        AppearanceScreenKt.AppearanceScreen$lambda$41($messageLevel$delegate, it);
                        $prefs.edit().putInt(AppearanceScreenKt.KEY_FONT_MESSAGE, it).apply();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(SharedPreferences $prefs, MutableIntState $appBaseLevel$delegate, int it) {
                        AppearanceScreenKt.AppearanceScreen$lambda$44($appBaseLevel$delegate, it);
                        $prefs.edit().putInt(AppearanceScreenKt.KEY_FONT_APP_BASE, it).apply();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$8$lambda$7$lambda$6(SharedPreferences $prefs, MutableIntState $chatInputLevel$delegate, MutableIntState $messageLevel$delegate, MutableIntState $appBaseLevel$delegate) {
                        AppearanceScreenKt.AppearanceScreen$lambda$38($chatInputLevel$delegate, 0);
                        AppearanceScreenKt.AppearanceScreen$lambda$41($messageLevel$delegate, 0);
                        AppearanceScreenKt.AppearanceScreen$lambda$44($appBaseLevel$delegate, 0);
                        $prefs.edit().putInt(AppearanceScreenKt.KEY_FONT_CHAT_INPUT, 0).putInt(AppearanceScreenKt.KEY_FONT_MESSAGE, 0).putInt(AppearanceScreenKt.KEY_FONT_APP_BASE, 0).apply();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$13, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass13 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ MutableState<AppIconRepository.Variant> $selectedAppIcon$delegate;

                    AnonymousClass13(Context context, MutableState<AppIconRepository.Variant> mutableState) {
                        this.$context = context;
                        this.$selectedAppIcon$delegate = mutableState;
                    }

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$13$IconOption, reason: from toString */
                    /* JADX INFO: compiled from: AppearanceScreen.kt */
                    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J,\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"com/openminis/app/ui/settings/AppearanceScreenKt$AppearanceScreen$2$13$IconOption", "", "variant", "Lcom/openminis/app/data/repository/AppIconRepository$Variant;", "titleRes", "", "mipmapRes", "<init>", "(Lcom/openminis/app/data/repository/AppIconRepository$Variant;II)V", "getVariant", "()Lcom/openminis/app/data/repository/AppIconRepository$Variant;", "getTitleRes", "()I", "getMipmapRes", "component1", "component2", "component3", "copy", "(Lcom/openminis/app/data/repository/AppIconRepository$Variant;II)Lcom/openminis/app/ui/settings/AppearanceScreenKt$AppearanceScreen$2$13$IconOption;", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                    public static final /* data */ class IconOption {
                        private final int mipmapRes;
                        private final int titleRes;
                        private final AppIconRepository.Variant variant;

                        public static /* synthetic */ IconOption copy$default(IconOption iconOption, AppIconRepository.Variant variant, int i, int i2, int i3, Object obj) {
                            if ((i3 & 1) != 0) {
                                variant = iconOption.variant;
                            }
                            if ((i3 & 2) != 0) {
                                i = iconOption.titleRes;
                            }
                            if ((i3 & 4) != 0) {
                                i2 = iconOption.mipmapRes;
                            }
                            return iconOption.copy(variant, i, i2);
                        }

                        /* JADX INFO: renamed from: component1, reason: from getter */
                        public final AppIconRepository.Variant getVariant() {
                            return this.variant;
                        }

                        /* JADX INFO: renamed from: component2, reason: from getter */
                        public final int getTitleRes() {
                            return this.titleRes;
                        }

                        /* JADX INFO: renamed from: component3, reason: from getter */
                        public final int getMipmapRes() {
                            return this.mipmapRes;
                        }

                        public final IconOption copy(AppIconRepository.Variant variant, int titleRes, int mipmapRes) {
                            Intrinsics.checkNotNullParameter(variant, "variant");
                            return new IconOption(variant, titleRes, mipmapRes);
                        }

                        public boolean equals(Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof IconOption)) {
                                return false;
                            }
                            IconOption iconOption = (IconOption) other;
                            return this.variant == iconOption.variant && this.titleRes == iconOption.titleRes && this.mipmapRes == iconOption.mipmapRes;
                        }

                        public int hashCode() {
                            return (((this.variant.hashCode() * 31) + Integer.hashCode(this.titleRes)) * 31) + Integer.hashCode(this.mipmapRes);
                        }

                        public String toString() {
                            return "IconOption(variant=" + this.variant + ", titleRes=" + this.titleRes + ", mipmapRes=" + this.mipmapRes + ")";
                        }

                        public IconOption(AppIconRepository.Variant variant, int titleRes, int mipmapRes) {
                            Intrinsics.checkNotNullParameter(variant, "variant");
                            this.variant = variant;
                            this.titleRes = titleRes;
                            this.mipmapRes = mipmapRes;
                        }

                        public final AppIconRepository.Variant getVariant() {
                            return this.variant;
                        }

                        public final int getTitleRes() {
                            return this.titleRes;
                        }

                        public final int getMipmapRes() {
                            return this.mipmapRes;
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        BitmapPainter bitmapPainter;
                        Object value$iv;
                        Function0 factory$iv$iv$iv2;
                        long j;
                        Function0 factory$iv$iv$iv3;
                        long j2;
                        Function0 factory$iv$iv$iv4;
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C690@36123L5554:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-532391771, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:654)");
                        }
                        List iconOptions = CollectionsKt.listOf(new IconOption[]{new IconOption(AppIconRepository.Variant.Auto, R.string.appearance_app_icon_auto, R.mipmap.ic_launcher), new IconOption(AppIconRepository.Variant.ClassicLight, R.string.appearance_app_icon_light, R.mipmap.ic_launcher_classic_light), new IconOption(AppIconRepository.Variant.ClassicDark, R.string.appearance_app_icon_dark, R.mipmap.ic_launcher_classic_dark)});
                        Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(12));
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(12), Alignment.Companion.getCenterHorizontally());
                        final Context context = this.$context;
                        final MutableState<AppIconRepository.Variant> mutableState = this.$selectedAppIcon$delegate;
                        int $changed$iv = 54;
                        int $i$f$Row = 0;
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv = (54 << 3) & 112;
                        String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                        Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv5;
                            $composer.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv5;
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        Composer $composer$iv = $composer;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int $changed2 = ((54 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u246 = RowScopeInstance.INSTANCE;
                        Composer $composer2 = $composer$iv;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1890899450, "C:AppearanceScreen.kt#jsbuih");
                        $composer2.startReplaceGroup(753733417);
                        ComposerKt.sourceInformation($composer2, "*701@36606L1041,731@38279L292,722@37668L3977");
                        Iterator it = iconOptions.iterator();
                        while (it.hasNext()) {
                            final IconOption option = (IconOption) it.next();
                            Iterator it2 = it;
                            List iconOptions2 = iconOptions;
                            boolean isSelected = AppearanceScreenKt.AppearanceScreen$lambda$49(mutableState) == option.getVariant();
                            int mipmapRes = option.getMipmapRes();
                            int $changed3 = $changed2;
                            $composer2.startReplaceGroup(753733989);
                            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv = $composer2.changed(mipmapRes);
                            Composer $this$cache$iv = $composer2;
                            MeasurePolicy measurePolicy$iv2 = measurePolicy$iv;
                            Object it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), option.getMipmapRes(), context.getTheme());
                                if (drawable != null) {
                                    bitmapPainter = new BitmapPainter(AndroidImageBitmap_androidKt.asImageBitmap(DrawableKt.toBitmap$default(drawable, 192, 192, (Bitmap.Config) null, 4, (Object) null)), 0L, 0L, 6, (DefaultConstructorMarker) null);
                                } else {
                                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                                    bitmapPainter = new BitmapPainter(AndroidImageBitmap_androidKt.asImageBitmap(bitmapCreateBitmap), 0L, 0L, 6, (DefaultConstructorMarker) null);
                                }
                                value$iv = bitmapPainter;
                                $this$cache$iv.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            $composer2.endReplaceGroup();
                            Painter iconPainter = (BitmapPainter) value$iv;
                            Arrangement.Horizontal horizontalArrangement$iv2 = horizontalArrangement$iv;
                            RowScope $this$invoke_u24lambda_u247 = $this$invoke_u24lambda_u246;
                            int $changed$iv2 = $changed$iv;
                            Modifier modifier = SizeKt.widthIn-VpY3zN4$default($this$invoke_u24lambda_u246.weight(Modifier.Companion, 1.0f, false), 0.0f, AppearanceScreenKt.APP_ICON_TILE_MAX_WIDTH, 1, (Object) null);
                            $composer2.startReplaceGroup(753786776);
                            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
                            boolean invalid$iv2 = $composer2.changed(option) | $composer2.changedInstance(context);
                            Composer $this$cache$iv2 = $composer2;
                            Object it$iv2 = $this$cache$iv2.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$13$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return AppearanceScreenKt.AnonymousClass2.AnonymousClass13.invoke$lambda$6$lambda$2$lambda$1(option, context, mutableState);
                                    }
                                };
                                $this$cache$iv2.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer2.endReplaceGroup();
                            Modifier modifier$iv$iv = ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv2, 15, (Object) null);
                            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(vertical, centerHorizontally, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv2 = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                            Context context2 = context;
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str2);
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                factory$iv$iv$iv2 = factory$iv$iv$iv6;
                                $composer2.createNode(factory$iv$iv$iv2);
                            } else {
                                factory$iv$iv$iv2 = factory$iv$iv$iv6;
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                            MutableState<AppIconRepository.Variant> mutableState2 = mutableState;
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                            int i2 = ($changed$iv$iv$iv2 >> 6) & 14;
                            Composer $composer$iv2 = $composer2;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            int i3 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1187399732, "C740@38771L2306,784@41136L31,785@41219L10,783@41102L521:AppearanceScreen.kt#jsbuih");
                            Modifier modifierClip = ClipKt.clip(AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getCard-D9Ej5fM()));
                            float f = isSelected ? Dp.constructor-impl(2) : Dp.constructor-impl((float) 0.5d);
                            if (isSelected) {
                                $composer$iv2.startReplaceGroup(-1187067010);
                                ComposerKt.sourceInformation($composer$iv2, "748@39248L11");
                                j = MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getPrimary-0d7_KjU();
                                $composer$iv2.endReplaceGroup();
                            } else {
                                $composer$iv2.startReplaceGroup(-1186948745);
                                ComposerKt.sourceInformation($composer$iv2, "750@39367L11");
                                j = MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU();
                                $composer$iv2.endReplaceGroup();
                            }
                            Modifier modifier$iv2 = BorderKt.border-xT4_qwU(modifierClip, f, j, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getCard-D9Ej5fM()));
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv3 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str);
                            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                            CompositionLocalMap localMap$iv$iv3 = $composer$iv2.getCurrentCompositionLocalMap();
                            int $i$f$Row2 = $i$f$Row;
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv2);
                            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            Composer $composer$iv3 = $composer$iv;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str2);
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                factory$iv$iv$iv3 = factory$iv$iv$iv7;
                                $composer$iv2.createNode(factory$iv$iv$iv3);
                            } else {
                                factory$iv$iv$iv3 = factory$iv$iv$iv7;
                                $composer$iv2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                            Composer $composer3 = $composer2;
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                            int i4 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            int i5 = ((0 >> 6) & 112) | 6;
                            BoxScope $this$invoke_u24lambda_u246_u24lambda_u245_u24lambda_u244 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1758388356, "C755@39622L350:AppearanceScreen.kt#jsbuih");
                            ImageKt.Image(iconPainter, (String) null, ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getCard-D9Ej5fM())), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, $composer$iv2, 48, HangDetector.STALL_STACK_DEPTH);
                            $composer$iv2.startReplaceGroup(81836876);
                            ComposerKt.sourceInformation($composer$iv2, "763@40051L970");
                            if (isSelected) {
                                Modifier modifier$iv3 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs($this$invoke_u24lambda_u246_u24lambda_u245_u24lambda_u244.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(4)), Dp.constructor-impl(22)), Color.Companion.getWhite-0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                                Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                                int $changed$iv$iv4 = (48 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str);
                                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                                CompositionLocalMap localMap$iv$iv4 = $composer$iv2.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv3);
                                Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str2);
                                if (!($composer$iv2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer$iv2.startReusableNode();
                                if ($composer$iv2.getInserting()) {
                                    factory$iv$iv$iv4 = factory$iv$iv$iv8;
                                    $composer$iv2.createNode(factory$iv$iv$iv4);
                                } else {
                                    factory$iv$iv$iv4 = factory$iv$iv$iv8;
                                    $composer$iv2.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer$iv2);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                                int i6 = ($changed$iv$iv$iv4 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                                int i7 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -476714457, "C777@40856L11,774@40656L331:AppearanceScreen.kt#jsbuih");
                                IconKt.Icon-ww6aTOc(CheckCircleKt.getCheckCircle(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer$iv2, 432, 0);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            }
                            $composer$iv2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            String strStringResource = StringResources_androidKt.stringResource(option.getTitleRes(), $composer$iv2, 0);
                            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodySmall();
                            FontWeight.Companion companion = FontWeight.Companion;
                            FontWeight semiBold = isSelected ? companion.getSemiBold() : companion.getNormal();
                            if (isSelected) {
                                $composer$iv2.startReplaceGroup(-1184883122);
                                ComposerKt.sourceInformation($composer$iv2, "788@41442L11");
                                j2 = MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getPrimary-0d7_KjU();
                                $composer$iv2.endReplaceGroup();
                            } else {
                                $composer$iv2.startReplaceGroup(-1184780884);
                                ComposerKt.sourceInformation($composer$iv2, "790@41545L11");
                                j2 = MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                                $composer$iv2.endReplaceGroup();
                            }
                            TextKt.Text--4IGK_g(strStringResource, (Modifier) null, j2, 0L, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, bodySmall, $composer$iv2, 0, 0, 65498);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            it = it2;
                            iconOptions = iconOptions2;
                            $changed2 = $changed3;
                            horizontalArrangement$iv = horizontalArrangement$iv2;
                            measurePolicy$iv = measurePolicy$iv2;
                            $this$invoke_u24lambda_u246 = $this$invoke_u24lambda_u247;
                            $changed$iv = $changed$iv2;
                            localMap$iv$iv = localMap$iv$iv;
                            str = str;
                            context = context2;
                            mutableState = mutableState2;
                            $i$f$Row = $i$f$Row2;
                            $composer$iv = $composer$iv3;
                            $composer2 = $composer3;
                            str2 = str2;
                        }
                        Composer $composer4 = $composer2;
                        $composer4.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$6$lambda$2$lambda$1(IconOption $option, Context $context, MutableState $selectedAppIcon$delegate) {
                        if (AppearanceScreenKt.AppearanceScreen$lambda$49($selectedAppIcon$delegate) != $option.getVariant()) {
                            AppearanceScreenKt.AppearanceScreen$lambda$50($selectedAppIcon$delegate, $option.getVariant());
                            AppIconRepository.INSTANCE.apply($context, $option.getVariant());
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$14, reason: invalid class name */
                /* JADX INFO: compiled from: AppearanceScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass14 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ SharedPreferences $prefs;
                    final /* synthetic */ MutableState<String> $selectedLanguage$delegate;

                    AnonymousClass14(SharedPreferences sharedPreferences, Context context, MutableState<String> mutableState) {
                        this.$prefs = sharedPreferences;
                        this.$context = context;
                        this.$selectedLanguage$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C*807@42206L1206,828@43444L115,804@41975L1669:AppearanceScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-877307516, $changed, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous> (AppearanceScreen.kt:803)");
                            }
                            Iterable $this$forEachIndexed$iv = AppearanceScreenKt.languageOptions;
                            final SharedPreferences sharedPreferences = this.$prefs;
                            final Context context = this.$context;
                            final MutableState<String> mutableState = this.$selectedLanguage$delegate;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final LanguageOption lang = (LanguageOption) item$iv;
                                int idx = index$iv;
                                $composer.startReplaceGroup(1015244846);
                                ComposerKt.sourceInformation($composer, "805@42047L48");
                                String strStringResource = lang.getCode().length() == 0 ? StringResources_androidKt.stringResource(R.string.appearance_theme_system, $composer, 0) : lang.getLabel();
                                $composer.endReplaceGroup();
                                boolean zAreEqual = Intrinsics.areEqual(AppearanceScreenKt.AppearanceScreen$lambda$46(mutableState), lang.getCode());
                                $composer.startReplaceGroup(753913354);
                                ComposerKt.sourceInformation($composer, "CC(remember):AppearanceScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(lang) | $composer.changedInstance(sharedPreferences) | $composer.changedInstance(context);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$14$$ExternalSyntheticLambda0
                                        public final Object invoke() {
                                            return AppearanceScreenKt.AnonymousClass2.AnonymousClass14.invoke$lambda$2$lambda$1$lambda$0(lang, sharedPreferences, context, mutableState);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                Function0 function0 = (Function0) it$iv;
                                $composer.endReplaceGroup();
                                SettingsComponentsKt.SettingsChoiceRow(strStringResource, zAreEqual, function0, ComposableLambdaKt.rememberComposableLambda(316431282, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$AppearanceScreen$2$14$1$2
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer2, int $changed2) {
                                        ComposerKt.sourceInformation($composer2, "C829@43470L67:AppearanceScreen.kt#jsbuih");
                                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(316431282, $changed2, -1, "com.openminis.app.ui.settings.AppearanceScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppearanceScreen.kt:829)");
                                            }
                                            TextKt.Text--4IGK_g(lang.getFlag(), SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), 0L, TextUnitKt.getSp(22), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 131060);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer2.skipToGroupEnd();
                                    }
                                }, $composer, 54), idx < AppearanceScreenKt.languageOptions.size() - 1, $composer, 3072, 0);
                                index$iv = index$iv2;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(LanguageOption $lang, SharedPreferences $prefs, Context $context, MutableState $selectedLanguage$delegate) {
                        LocaleList localeListForLanguageTags;
                        AppearanceScreenKt.AppearanceScreen$lambda$47($selectedLanguage$delegate, $lang.getCode());
                        $prefs.edit().putString(AppearanceScreenKt.KEY_LANGUAGE, $lang.getCode()).apply();
                        if (Build.VERSION.SDK_INT >= 33) {
                            LocaleManager lm = (LocaleManager) $context.getSystemService(LocaleManager.class);
                            if (lm != null) {
                                if ($lang.getCode().length() == 0) {
                                    localeListForLanguageTags = LocaleList.getEmptyLocaleList();
                                } else {
                                    localeListForLanguageTags = LocaleList.forLanguageTags($lang.getCode());
                                }
                                lm.setApplicationLocales(localeListForLanguageTags);
                            }
                        } else {
                            Activity activity = $context instanceof Activity ? (Activity) $context : null;
                            if (activity != null) {
                                activity.recreate();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return AppearanceScreenKt.AppearanceScreen$lambda$51(function0, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AppearanceScreen$lambda$4(MutableIntState $themeMode$delegate) {
        IntState $this$getValue$iv = (IntState) $themeMode$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$5(MutableIntState $themeMode$delegate, int i) {
        $themeMode$delegate.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AppearanceScreen$lambda$7(MutableIntState $launchSession$delegate) {
        IntState $this$getValue$iv = (IntState) $launchSession$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$8(MutableIntState $launchSession$delegate, int i) {
        $launchSession$delegate.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AppearanceScreen$lambda$10(MutableIntState $returnKeyBehavior$delegate) {
        IntState $this$getValue$iv = (IntState) $returnKeyBehavior$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$11(MutableIntState $returnKeyBehavior$delegate, int i) {
        $returnKeyBehavior$delegate.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppearanceScreen$lambda$13(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppearanceScreen$lambda$16(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppearanceScreen$lambda$19(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppearanceScreen$lambda$22(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppearanceScreen$lambda$25(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppearanceScreen$lambda$28(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppearanceScreen$lambda$31(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$32(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppearanceScreen$lambda$34(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$35(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AppearanceScreen$lambda$37(MutableIntState $chatInputLevel$delegate) {
        IntState $this$getValue$iv = (IntState) $chatInputLevel$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$38(MutableIntState $chatInputLevel$delegate, int i) {
        $chatInputLevel$delegate.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AppearanceScreen$lambda$40(MutableIntState $messageLevel$delegate) {
        IntState $this$getValue$iv = (IntState) $messageLevel$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$41(MutableIntState $messageLevel$delegate, int i) {
        $messageLevel$delegate.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AppearanceScreen$lambda$43(MutableIntState $appBaseLevel$delegate) {
        IntState $this$getValue$iv = (IntState) $appBaseLevel$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$44(MutableIntState $appBaseLevel$delegate, int i) {
        $appBaseLevel$delegate.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AppearanceScreen$lambda$46(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$47(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppIconRepository.Variant AppearanceScreen$lambda$49(MutableState<AppIconRepository.Variant> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (AppIconRepository.Variant) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppearanceScreen$lambda$50(MutableState<AppIconRepository.Variant> mutableState, AppIconRepository.Variant variant) {
        mutableState.setValue(variant);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0504 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x05da  */
    /* JADX WARN: Code duplicated, block: B:110:0x05e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x0612  */
    /* JADX WARN: Code duplicated, block: B:115:0x0614  */
    /* JADX WARN: Code duplicated, block: B:118:0x061f  */
    /* JADX WARN: Code duplicated, block: B:122:0x062b  */
    /* JADX WARN: Code duplicated, block: B:125:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:128:0x0719  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:79:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x0309  */
    /* JADX WARN: Code duplicated, block: B:86:0x031c  */
    /* JADX WARN: Code duplicated, block: B:87:0x031f  */
    /* JADX WARN: Code duplicated, block: B:91:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:94:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:95:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:98:0x04ee  */
    public static final void FontScaleSliderRow(final String label, final int level, final Function1<? super Integer, Unit> function1, final boolean showDivider, Composer $composer, final int $changed) {
        String strStringResource;
        Function0 factory$iv$iv$iv;
        String str;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        Function0 factory$iv$iv$iv4;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean invalid$iv;
        Object it$iv;
        boolean z;
        boolean invalid$iv2;
        Object it$iv2;
        Composer $composer2 = $composer.startRestartGroup(403369882);
        ComposerKt.sourceInformation($composer2, "C(FontScaleSliderRow)848@43966L54,852@44213L1393,885@45671L11,886@45760L206:AppearanceScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(level) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(showDivider) ? 2048 : 1024;
        }
        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(403369882, $dirty, -1, "com.openminis.app.ui.settings.FontScaleSliderRow (AppearanceScreen.kt:846)");
            }
            int idx = RangesKt.coerceIn(fontScaleValues.indexOf(Integer.valueOf(level)), 0, CollectionsKt.getLastIndex(fontScaleValues));
            $composer2.startReplaceGroup(798316699);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppearanceScreen.kt#9igjgp");
            boolean invalid$iv3 = ($dirty & 112) == 32;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv = PrimitiveSnapshotStateKt.mutableFloatStateOf(idx);
                $composer2.updateRememberedValue(value$iv);
                it$iv3 = value$iv;
            }
            final MutableFloatState sliderPos$delegate = (MutableFloatState) it$iv3;
            $composer2.endReplaceGroup();
            int labelIdx = RangesKt.coerceIn(MathKt.roundToInt(FontScaleSliderRow$lambda$53(sliderPos$delegate)), 0, CollectionsKt.getLastIndex(fontScaleCodes));
            Integer num = fontScaleLabelRes.get(labelIdx);
            $composer2.startReplaceGroup(798322655);
            ComposerKt.sourceInformation($composer2, "*850@44159L18");
            if (num == null) {
                strStringResource = null;
            } else {
                int it = num.intValue();
                strStringResource = StringResources_androidKt.stringResource(it, $composer2, 0);
            }
            $composer2.endReplaceGroup();
            if (strStringResource == null) {
                strStringResource = fontScaleCodes.get(labelIdx);
            }
            String currentLabel = strStringResource;
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int idx2 = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = (idx2 & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                str = "CC(remember):AppearanceScreen.kt#9igjgp";
            } else {
                str = "CC(remember):AppearanceScreen.kt#9igjgp";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 891104839, "C853@44296L446,865@44751L849:AppearanceScreen.kt#jsbuih");
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv2 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                    factory$iv$iv$iv4 = factory$iv$iv$iv;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    factory$iv$iv$iv4 = factory$iv$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    int i4 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 702776339, "C858@44529L10,858@44495L56,861@44638L10,862@44698L11,859@44564L168:AppearanceScreen.kt#jsbuih");
                    String str2 = str;
                    TextKt.Text--4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, $dirty & 14, 0, 65534);
                    TextKt.Text--4IGK_g(currentLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, centerVertically, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv3 = (390 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.createNode(factory$iv$iv$iv6);
                    } else {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i6 = ((390 >> 6) & 112) | 6;
                    RowScope $this$FontScaleSliderRow_u24lambda_u2462_u24lambda_u2461 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 703146975, "C866@44903L11,866@44853L79,869@45020L18,870@45080L222,867@44945L553,881@45561L11,881@45511L79:AppearanceScreen.kt#jsbuih");
                    TextKt.Text--4IGK_g("A", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3078, 0, 131058);
                    float fFontScaleSliderRow$lambda$53 = FontScaleSliderRow$lambda$53(sliderPos$delegate);
                    ClosedFloatingPointRange closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 5.0f);
                    Modifier modifier = PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FontScaleSliderRow_u24lambda_u2462_u24lambda_u2461, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8), 0.0f, 2, (Object) null);
                    $composer2.startReplaceGroup(-392955211);
                    ComposerKt.sourceInformation($composer2, str2);
                    invalid$iv = $composer2.changed(sliderPos$delegate);
                    it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return AppearanceScreenKt.FontScaleSliderRow$lambda$62$lambda$61$lambda$58$lambda$57(sliderPos$delegate, ((Float) obj).floatValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv2);
                        it$iv = value$iv2;
                    }
                    Function1 function2 = (Function1) it$iv;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-392953087);
                    ComposerKt.sourceInformation($composer2, str2);
                    boolean zChanged = $composer2.changed(sliderPos$delegate);
                    if (($dirty & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv2 = zChanged | z;
                    it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return AppearanceScreenKt.FontScaleSliderRow$lambda$62$lambda$61$lambda$60$lambda$59(function1, sliderPos$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv2 = value$iv3;
                    }
                    $composer2.endReplaceGroup();
                    SliderKt.Slider(fFontScaleSliderRow$lambda$53, function2, modifier, false, closedFloatingPointRangeRangeTo, 4, (Function0) it$iv2, (SliderColors) null, (MutableInteractionSource) null, $composer2, 196608, 392);
                    TextKt.Text--4IGK_g("A", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3078, 0, 131058);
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
                    if (showDivider) {
                        long dividerColor = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), dividerColor, (Shape) null, 2, (Object) null), $composer2, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i8 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 702776339, "C858@44529L10,858@44495L56,861@44638L10,862@44698L11,859@44564L168:AppearanceScreen.kt#jsbuih");
                String str3 = str;
                TextKt.Text--4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, $dirty & 14, 0, 65534);
                TextKt.Text--4IGK_g(currentLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, centerVertically2, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv4 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer2.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i10 = ((390 >> 6) & 112) | 6;
                RowScope $this$FontScaleSliderRow_u24lambda_u2462_u24lambda_u2462 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 703146975, "C866@44903L11,866@44853L79,869@45020L18,870@45080L222,867@44945L553,881@45561L11,881@45511L79:AppearanceScreen.kt#jsbuih");
                TextKt.Text--4IGK_g("A", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3078, 0, 131058);
                float fFontScaleSliderRow$lambda$54 = FontScaleSliderRow$lambda$53(sliderPos$delegate);
                ClosedFloatingPointRange closedFloatingPointRangeRangeTo2 = RangesKt.rangeTo(0.0f, 5.0f);
                Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FontScaleSliderRow_u24lambda_u2462_u24lambda_u2462, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8), 0.0f, 2, (Object) null);
                $composer2.startReplaceGroup(-392955211);
                ComposerKt.sourceInformation($composer2, str3);
                invalid$iv = $composer2.changed(sliderPos$delegate);
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return AppearanceScreenKt.FontScaleSliderRow$lambda$62$lambda$61$lambda$58$lambda$57(sliderPos$delegate, ((Float) obj).floatValue());
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv = value$iv4;
                Function1 function3 = (Function1) it$iv;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-392953087);
                ComposerKt.sourceInformation($composer2, str3);
                boolean zChanged2 = $composer2.changed(sliderPos$delegate);
                if (($dirty & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv2 = zChanged2 | z;
                it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return AppearanceScreenKt.FontScaleSliderRow$lambda$62$lambda$61$lambda$60$lambda$59(function1, sliderPos$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv2 = value$iv5;
                } else {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return AppearanceScreenKt.FontScaleSliderRow$lambda$62$lambda$61$lambda$60$lambda$59(function1, sliderPos$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv2 = value$iv6;
                }
                $composer2.endReplaceGroup();
                SliderKt.Slider(fFontScaleSliderRow$lambda$54, function3, modifier2, false, closedFloatingPointRangeRangeTo2, 4, (Function0) it$iv2, (SliderColors) null, (MutableInteractionSource) null, $composer2, 196608, 392);
                TextKt.Text--4IGK_g("A", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3078, 0, 131058);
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
                if (showDivider) {
                    long dividerColor2 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), dividerColor2, (Shape) null, 2, (Object) null), $composer2, 0);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i12 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 891104839, "C853@44296L446,865@44751L849:AppearanceScreen.kt#jsbuih");
            Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv2, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv5 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                factory$iv$iv$iv4 = factory$iv$iv$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                int i14 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 702776339, "C858@44529L10,858@44495L56,861@44638L10,862@44698L11,859@44564L168:AppearanceScreen.kt#jsbuih");
                String str4 = str;
                TextKt.Text--4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, $dirty & 14, 0, 65534);
                TextKt.Text--4IGK_g(currentLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, centerVertically3, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv6 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv3);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer2.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv6);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i16 = ((390 >> 6) & 112) | 6;
                RowScope $this$FontScaleSliderRow_u24lambda_u2462_u24lambda_u2463 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 703146975, "C866@44903L11,866@44853L79,869@45020L18,870@45080L222,867@44945L553,881@45561L11,881@45511L79:AppearanceScreen.kt#jsbuih");
                TextKt.Text--4IGK_g("A", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3078, 0, 131058);
                float fFontScaleSliderRow$lambda$55 = FontScaleSliderRow$lambda$53(sliderPos$delegate);
                ClosedFloatingPointRange closedFloatingPointRangeRangeTo3 = RangesKt.rangeTo(0.0f, 5.0f);
                Modifier modifier3 = PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FontScaleSliderRow_u24lambda_u2462_u24lambda_u2463, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8), 0.0f, 2, (Object) null);
                $composer2.startReplaceGroup(-392955211);
                ComposerKt.sourceInformation($composer2, str4);
                invalid$iv = $composer2.changed(sliderPos$delegate);
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return AppearanceScreenKt.FontScaleSliderRow$lambda$62$lambda$61$lambda$58$lambda$57(sliderPos$delegate, ((Float) obj).floatValue());
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                it$iv = value$iv7;
                Function1 function4 = (Function1) it$iv;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-392953087);
                ComposerKt.sourceInformation($composer2, str4);
                boolean zChanged3 = $composer2.changed(sliderPos$delegate);
                if (($dirty & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv2 = zChanged3 | z;
                it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return AppearanceScreenKt.FontScaleSliderRow$lambda$62$lambda$61$lambda$60$lambda$59(function1, sliderPos$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    it$iv2 = value$iv8;
                } else {
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return AppearanceScreenKt.FontScaleSliderRow$lambda$62$lambda$61$lambda$60$lambda$59(function1, sliderPos$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    it$iv2 = value$iv9;
                }
                $composer2.endReplaceGroup();
                SliderKt.Slider(fFontScaleSliderRow$lambda$55, function4, modifier3, false, closedFloatingPointRangeRangeTo3, 4, (Function0) it$iv2, (SliderColors) null, (MutableInteractionSource) null, $composer2, 196608, 392);
                TextKt.Text--4IGK_g("A", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3078, 0, 131058);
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
                if (showDivider) {
                    long dividerColor3 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), dividerColor3, (Shape) null, 2, (Object) null), $composer2, 0);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
                factory$iv$iv$iv4 = factory$iv$iv$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i17 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            int i18 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 702776339, "C858@44529L10,858@44495L56,861@44638L10,862@44698L11,859@44564L168:AppearanceScreen.kt#jsbuih");
            String str5 = str;
            TextKt.Text--4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, $dirty & 14, 0, 65534);
            TextKt.Text--4IGK_g(currentLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Alignment.Vertical centerVertically4 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv$iv4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, centerVertically4, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv7 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv4);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer2.createNode(factory$iv$iv$iv6);
            } else {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i19 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i110 = ((390 >> 6) & 112) | 6;
            RowScope $this$FontScaleSliderRow_u24lambda_u2462_u24lambda_u2464 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 703146975, "C866@44903L11,866@44853L79,869@45020L18,870@45080L222,867@44945L553,881@45561L11,881@45511L79:AppearanceScreen.kt#jsbuih");
            TextKt.Text--4IGK_g("A", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3078, 0, 131058);
            float fFontScaleSliderRow$lambda$56 = FontScaleSliderRow$lambda$53(sliderPos$delegate);
            ClosedFloatingPointRange closedFloatingPointRangeRangeTo4 = RangesKt.rangeTo(0.0f, 5.0f);
            Modifier modifier4 = PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FontScaleSliderRow_u24lambda_u2462_u24lambda_u2464, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8), 0.0f, 2, (Object) null);
            $composer2.startReplaceGroup(-392955211);
            ComposerKt.sourceInformation($composer2, str5);
            invalid$iv = $composer2.changed(sliderPos$delegate);
            it$iv = $composer2.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return AppearanceScreenKt.FontScaleSliderRow$lambda$62$lambda$61$lambda$58$lambda$57(sliderPos$delegate, ((Float) obj).floatValue());
                }
            };
            $composer2.updateRememberedValue(value$iv10);
            it$iv = value$iv10;
            Function1 function5 = (Function1) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-392953087);
            ComposerKt.sourceInformation($composer2, str5);
            boolean zChanged4 = $composer2.changed(sliderPos$delegate);
            if (($dirty & 896) == 256) {
                z = true;
            } else {
                z = false;
            }
            invalid$iv2 = zChanged4 | z;
            it$iv2 = $composer2.rememberedValue();
            if (!invalid$iv2) {
                Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return AppearanceScreenKt.FontScaleSliderRow$lambda$62$lambda$61$lambda$60$lambda$59(function1, sliderPos$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv11);
                it$iv2 = value$iv11;
            } else {
                Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return AppearanceScreenKt.FontScaleSliderRow$lambda$62$lambda$61$lambda$60$lambda$59(function1, sliderPos$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv12);
                it$iv2 = value$iv12;
            }
            $composer2.endReplaceGroup();
            SliderKt.Slider(fFontScaleSliderRow$lambda$56, function5, modifier4, false, closedFloatingPointRangeRangeTo4, 4, (Function0) it$iv2, (SliderColors) null, (MutableInteractionSource) null, $composer2, 196608, 392);
            TextKt.Text--4IGK_g("A", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3078, 0, 131058);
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
            if (showDivider) {
                long dividerColor4 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), dividerColor4, (Shape) null, 2, (Object) null), $composer2, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return AppearanceScreenKt.FontScaleSliderRow$lambda$63(label, level, function1, showDivider, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float FontScaleSliderRow$lambda$53(MutableFloatState $sliderPos$delegate) {
        FloatState $this$getValue$iv = (FloatState) $sliderPos$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FontScaleSliderRow$lambda$62$lambda$61$lambda$58$lambda$57(MutableFloatState $sliderPos$delegate, float it) {
        $sliderPos$delegate.setFloatValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FontScaleSliderRow$lambda$62$lambda$61$lambda$60$lambda$59(Function1 $onLevelChange, MutableFloatState $sliderPos$delegate) {
        int newIdx = RangesKt.coerceIn(MathKt.roundToInt(FontScaleSliderRow$lambda$53($sliderPos$delegate)), 0, CollectionsKt.getLastIndex(fontScaleValues));
        $sliderPos$delegate.setFloatValue(newIdx);
        $onLevelChange.invoke(fontScaleValues.get(newIdx));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: AppearanceRowIcon-RPmYEkk, reason: not valid java name */
    public static final void m129AppearanceRowIconRPmYEkk(final ImageVector icon, final long tint, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-2030868433);
        ComposerKt.sourceInformation($composer2, "C(AppearanceRowIcon)P(!,1:c#ui.graphics.Color)899@46188L7:AppearanceScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(tint) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2030868433, $dirty2, -1, "com.openminis.app.ui.settings.AppearanceRowIcon (AppearanceScreen.kt:898)");
            }
            CompositionLocal this_$iv = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (((Boolean) objConsume).booleanValue()) {
                $composer2.startReplaceGroup(-1490842217);
                ComposerKt.sourceInformation($composer2, "900@46238L20");
                MibotUiKt.IconChip-7njIho0(icon, tint, 0.0f, false, 0.0f, $composer2, ($dirty2 & 14) | ($dirty2 & 112), 28);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1490768995);
                ComposerKt.sourceInformation($composer2, "902@46307L50");
                IconKt.Icon-ww6aTOc(icon, (String) null, (Modifier) null, tint, $composer2, ($dirty2 & 14) | 48 | (($dirty2 << 6) & 7168), 4);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AppearanceScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return AppearanceScreenKt.AppearanceRowIcon_RPmYEkk$lambda$64(icon, tint, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
