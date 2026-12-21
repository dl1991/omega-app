package com.openminis.app.ui.theme;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.omegabot.ui.OmegaSkins;
import com.omegabot.ui.OmegaThemeUnifyKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: ChatColors.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0011\u0010\u0003\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u0011\u0010\u0006\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\"\u001b\u0010\b\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\t\u0010\u0005\"\u001b\u0010\f\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\u0005\"\u0011\u0010\u000f\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005\"\u0011\u0010\u0011\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0005\"\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0011\u0010\u0017\u001a\u00020\u00018G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"MinisLightChatPaletteLegacy", "Lcom/openminis/app/ui/theme/ChatPalette;", "MinisDarkChatPaletteLegacy", "MibotLightChatPalette", "getMibotLightChatPalette", "()Lcom/openminis/app/ui/theme/ChatPalette;", "MibotDarkChatPalette", "getMibotDarkChatPalette", "OmegaLightChatPalette", "getOmegaLightChatPalette", "OmegaLightChatPalette$delegate", "Lkotlin/Lazy;", "OmegaDarkChatPalette", "getOmegaDarkChatPalette", "OmegaDarkChatPalette$delegate", "LightChatPalette", "getLightChatPalette", "DarkChatPalette", "getDarkChatPalette", "LocalChatPalette", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalChatPalette", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "ChatColors", "getChatColors", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/theme/ChatPalette;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatColorsKt {
    private static final ChatPalette MinisLightChatPaletteLegacy = new ChatPalette(false, Color.INSTANCE.m5240getWhite0d7_KjU(), ColorKt.Color(4294111991L), Color.INSTANCE.m5240getWhite0d7_KjU(), ColorKt.Color(4294111991L), Color.INSTANCE.m5238getTransparent0d7_KjU(), ColorKt.Color(1295793219), ColorKt.Color(4278190080L), ColorKt.Color(2570861635L), ColorKt.Color(1295793219), ColorKt.Color(775699523), ColorKt.Color(511211648), ColorKt.Color(4294111991L), ColorKt.Color(335544320), ColorKt.Color(4294111991L), ColorKt.Color(1295793219), ColorKt.Color(4278190080L), ColorKt.Color(775699523), ColorKt.Color(4278190080L), ColorKt.Color(4281648985L), ColorKt.Color(4294111991L), ColorKt.Color(4294939904L), ColorKt.Color(4278221567L), ColorKt.Color(2164233472L), ColorKt.Color(4278221567L), ColorKt.Color(352294144), ColorKt.Color(1929379840), ColorKt.Color(520093696), Color.INSTANCE.m5238getTransparent0d7_KjU(), ColorKt.Color(771783423), ColorKt.Color(864059520), ColorKt.Color(4294967295L), ColorKt.Color(436207616), ColorKt.Color(4290228118L), null);
    private static final ChatPalette MinisDarkChatPaletteLegacy = new ChatPalette(true, ColorKt.Color(4278190080L), ColorKt.Color(4280690218L), ColorKt.Color(4281084976L), ColorKt.Color(4280032286L), ColorKt.Color(4284045657L), ColorKt.Color(1079268440), ColorKt.Color(4294967295L), ColorKt.Color(2582375413L), ColorKt.Color(1307306997), ColorKt.Color(787213301), ColorKt.Color(4281285212L), ColorKt.Color(4282006079L), ColorKt.Color(1079268440), ColorKt.Color(4280821804L), ColorKt.Color(2572440664L), ColorKt.Color(4294967295L), ColorKt.Color(787213301), ColorKt.Color(4280690214L), ColorKt.Color(4287427468L), ColorKt.Color(4281611322L), ColorKt.Color(4294942474L), ColorKt.Color(4278879487L), ColorKt.Color(2164236042L), ColorKt.Color(4278879487L), ColorKt.Color(352296714), ColorKt.Color(1946157055), ColorKt.Color(4281874490L), ColorKt.Color(2147483648L), ColorKt.Color(772441343), ColorKt.Color(542397528), ColorKt.Color(4281084974L), ColorKt.Color(872415231), ColorKt.Color(4283452482L), null);
    private static final Lazy OmegaLightChatPalette$delegate = LazyKt.lazy(new Function0() { // from class: com.openminis.app.ui.theme.ChatColorsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ChatColorsKt.OmegaLightChatPalette_delegate$lambda$0();
        }
    });
    private static final Lazy OmegaDarkChatPalette$delegate = LazyKt.lazy(new Function0() { // from class: com.openminis.app.ui.theme.ChatColorsKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ChatColorsKt.OmegaDarkChatPalette_delegate$lambda$1();
        }
    });
    private static final ProvidableCompositionLocal<ChatPalette> LocalChatPalette = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.openminis.app.ui.theme.ChatColorsKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ChatColorsKt.getOmegaLightChatPalette();
        }
    }, 1, null);

    public static final ChatPalette getMibotLightChatPalette() {
        return getOmegaLightChatPalette();
    }

    public static final ChatPalette getMibotDarkChatPalette() {
        return getOmegaDarkChatPalette();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatPalette OmegaLightChatPalette_delegate$lambda$0() {
        return OmegaThemeUnifyKt.m9399omegaChatPaletteWkMShQ$default(OmegaSkins.INSTANCE.getOpenBotDay(), 0L, 0L, 6, null);
    }

    public static final ChatPalette getOmegaLightChatPalette() {
        return (ChatPalette) OmegaLightChatPalette$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatPalette OmegaDarkChatPalette_delegate$lambda$1() {
        return OmegaThemeUnifyKt.m9399omegaChatPaletteWkMShQ$default(OmegaSkins.INSTANCE.getOpenBot(), 0L, 0L, 6, null);
    }

    public static final ChatPalette getOmegaDarkChatPalette() {
        return (ChatPalette) OmegaDarkChatPalette$delegate.getValue();
    }

    public static final ChatPalette getLightChatPalette() {
        return getOmegaLightChatPalette();
    }

    public static final ChatPalette getDarkChatPalette() {
        return getOmegaDarkChatPalette();
    }

    public static final ProvidableCompositionLocal<ChatPalette> getLocalChatPalette() {
        return LocalChatPalette;
    }

    public static final ChatPalette getChatColors(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 1429863265, "C(<get-ChatColors>)175@7139L7:ChatColors.kt#fn1pr9");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1429863265, $changed, -1, "com.openminis.app.ui.theme.<get-ChatColors> (ChatColors.kt:175)");
        }
        ProvidableCompositionLocal<ChatPalette> providableCompositionLocal = LocalChatPalette;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ChatPalette chatPalette = (ChatPalette) objConsume;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return chatPalette;
    }
}
