package com.omegabot.ui;

import androidx.compose.ui.text.font.FontWeight;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: OmegaFonts.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\" \u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"fontSpecs", "", "Lcom/omegabot/ui/OmegaUiFont;", "", "Lcom/omegabot/ui/FontFileSpec;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaFontsKt {
    private static final Map<OmegaUiFont, List<FontFileSpec>> fontSpecs = MapsKt.mapOf(TuplesKt.to(OmegaUiFont.HARMONY, CollectionsKt.listOf((Object[]) new FontFileSpec[]{new FontFileSpec("harmony-regular.ttf", FontWeight.INSTANCE.getNormal(), new FontSource(CollectionsKt.listOf("https://developer.huawei.com/images/download/general/HarmonyOS-Sans.zip"), "HarmonyOS Sans/HarmonyOS_Sans_SC/HarmonyOS_Sans_SC_Regular.ttf"), false, 8, null), new FontFileSpec("harmony-bold.ttf", FontWeight.INSTANCE.getBold(), new FontSource(CollectionsKt.listOf("https://developer.huawei.com/images/download/general/HarmonyOS-Sans.zip"), "HarmonyOS Sans/HarmonyOS_Sans_SC/HarmonyOS_Sans_SC_Bold.ttf"), false, 8, null)})), TuplesKt.to(OmegaUiFont.MISANS, CollectionsKt.listOf((Object[]) new FontFileSpec[]{new FontFileSpec("misans-regular.ttf", FontWeight.INSTANCE.getNormal(), new FontSource(CollectionsKt.listOf("https://cdn.cnbj1.fds.api.mi-img.com/vipmlmodel/font/MiSans/MiSans.zip"), "MiSans-Regular.ttf"), false, 8, null), new FontFileSpec("misans-bold.ttf", FontWeight.INSTANCE.getBold(), new FontSource(CollectionsKt.listOf("https://cdn.cnbj1.fds.api.mi-img.com/vipmlmodel/font/MiSans/MiSans.zip"), "MiSans-Bold.ttf"), false, 8, null)})), TuplesKt.to(OmegaUiFont.NOTO, CollectionsKt.listOf(new FontFileSpec("noto-sc-vf.ttf", FontWeight.INSTANCE.getNormal(), new FontSource(CollectionsKt.listOf((Object[]) new String[]{"https://cdn.jsdelivr.net/gh/google/fonts@main/ofl/notosanssc/NotoSansSC%5Bwght%5D.ttf", "https://fastly.jsdelivr.net/gh/google/fonts@main/ofl/notosanssc/NotoSansSC%5Bwght%5D.ttf", "https://raw.githubusercontent.com/google/fonts/main/ofl/notosanssc/NotoSansSC%5Bwght%5D.ttf"}), null, 2, null), true))), TuplesKt.to(OmegaUiFont.WENKAI, CollectionsKt.listOf(new FontFileSpec("wenkai-regular.ttf", FontWeight.INSTANCE.getNormal(), new FontSource(CollectionsKt.listOf((Object[]) new String[]{"https://github.com/lxgw/LxgwWenKai/releases/download/v1.530/LXGWWenKai-Regular.ttf", "https://ghfast.top/https://github.com/lxgw/LxgwWenKai/releases/download/v1.530/LXGWWenKai-Regular.ttf", "https://gh-proxy.com/https://github.com/lxgw/LxgwWenKai/releases/download/v1.530/LXGWWenKai-Regular.ttf"}), null, 2, null), false, 8, null))));
}
