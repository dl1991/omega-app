package com.openminis.app.mibot.providers;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.BoltKt;
import androidx.compose.material.icons.outlined.CloudKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.TuneKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: PresetUi.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0004\u001a!\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0002\u0010\t\u001a?\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0002\u0010\u0011\u001a\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0006H\u0003¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {AppsAfterTask.KEY_NOTE, "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/openminis/app/mibot/providers/ProviderPreset;", "(Lcom/openminis/app/mibot/providers/ProviderPreset;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "PresetSections", "", "onSelect", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PresetGroup", ChatSearchUnits.TITLE, "list", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "pick", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/graphics/vector/ImageVector;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PresetInfoCard", "(Lcom/openminis/app/mibot/providers/ProviderPreset;Landroidx/compose/runtime/Composer;I)V", "keepImports", "(Landroidx/compose/runtime/Composer;I)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PresetUiKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetGroup$lambda$10(String str, List list, ImageVector imageVector, Function1 function1, int i, Composer composer, int i2) {
        PresetGroup(str, list, imageVector, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetGroup$lambda$11(String str, List list, ImageVector imageVector, Function1 function1, int i, Composer composer, int i2) {
        PresetGroup(str, list, imageVector, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetInfoCard$lambda$12(ProviderPreset providerPreset, int i, Composer composer, int i2) {
        PresetInfoCard(providerPreset, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetSections$lambda$9(Function1 function1, int i, Composer composer, int i2) {
        PresetSections(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit keepImports$lambda$14(int i, Composer composer, int i2) {
        keepImports(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String note(ProviderPreset p, Composer $composer, int $changed) {
        $composer.startReplaceGroup(310325703);
        ComposerKt.sourceInformation($composer, "C(note)*37@1597L57:PresetUi.kt#5c0k0n");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(310325703, $changed, -1, "com.openminis.app.mibot.providers.note (PresetUi.kt:37)");
        }
        String noteZh = p.getNoteZh();
        if (noteZh == null && (noteZh = p.getNoteEn()) == null) {
            noteZh = "";
        }
        String noteEn = p.getNoteEn();
        String strT = LangKt.t(noteZh, (noteEn == null && (noteEn = p.getNoteZh()) == null) ? "" : noteEn, $composer, 0);
        if (StringsKt.isBlank(strT)) {
            strT = null;
        }
        String str = strT;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return str;
    }

    public static final void PresetSections(final Function1<? super ProviderPreset, Unit> onSelect, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Composer $composer2 = $composer.startRestartGroup(-543862680);
        ComposerKt.sourceInformation($composer2, "C(PresetSections)42@1837L7,43@1863L37,49@2118L24,49@2204L6,49@2106L105,50@2228L28,50@2323L6,50@2216L114,52@2355L50,52@2336L70,54@2478L976,54@2468L986,74@3528L35,74@3594L6,74@3516L85,75@3606L27:PresetUi.kt#5c0k0n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onSelect) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-543862680, $dirty2, -1, "com.openminis.app.mibot.providers.PresetSections (PresetUi.kt:41)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            $composer2.startReplaceGroup(-915456841);
            ComposerKt.sourceInformation($composer2, "CC(remember):PresetUi.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = ProviderPresets.INSTANCE.all(ctx);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Iterable presets = (List) it$iv;
            $composer2.endReplaceGroup();
            String strT = LangKt.t("免费可用", "Free to use", $composer2, 54);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : presets) {
                ProviderPreset it = (ProviderPreset) element$iv$iv;
                if (Intrinsics.areEqual(it.getGroup(), "free")) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            ArrayList arrayList = (List) destination$iv$iv;
            ImageVector bolt = BoltKt.getBolt(Icons.Outlined.INSTANCE);
            $composer2.startReplaceGroup(-915445960);
            ComposerKt.sourceInformation($composer2, "CC(remember):PresetUi.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | $composer2.changedInstance(ctx);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (KFunction) new PresetUiKt$PresetSections$2$1(onSelect, ctx);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            PresetGroup(strT, arrayList, bolt, (Function1) ((KFunction) it$iv2), $composer2, 0);
            String strT2 = LangKt.t("官方 API", "Official APIs", $composer2, 54);
            Iterable $this$filter$iv = presets;
            int $i$f$filter = 0;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv) {
                ProviderPreset it2 = (ProviderPreset) element$iv$iv2;
                Iterable $this$filter$iv2 = $this$filter$iv;
                int $i$f$filter2 = $i$f$filter;
                if (Intrinsics.areEqual(it2.getGroup(), "official")) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                $this$filter$iv = $this$filter$iv2;
                $i$f$filter = $i$f$filter2;
            }
            ArrayList arrayList2 = (List) destination$iv$iv2;
            ImageVector cloud = CloudKt.getCloud(Icons.Outlined.INSTANCE);
            $composer2.startReplaceGroup(-915442152);
            ComposerKt.sourceInformation($composer2, "CC(remember):PresetUi.kt#9igjgp");
            boolean invalid$iv2 = (($dirty2 & 14) == 4) | $composer2.changedInstance(ctx);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (KFunction) new PresetUiKt$PresetSections$4$1(onSelect, ctx);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            PresetGroup(strT2, arrayList2, cloud, (Function1) ((KFunction) it$iv3), $composer2, 0);
            MibotUiKt.MibotSectionHeader(LangKt.t("网页登录接入（非官方）", "Web-login capture (unofficial)", $composer2, 54), null, null, $composer2, 0, 6);
            Iterable $this$filter$iv3 = presets;
            int $i$f$filter3 = 0;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                ProviderPreset it3 = (ProviderPreset) element$iv$iv3;
                Iterable $this$filter$iv4 = $this$filter$iv3;
                int $i$f$filter4 = $i$f$filter3;
                if (Intrinsics.areEqual(it3.getGroup(), "web_login")) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
                $this$filter$iv3 = $this$filter$iv4;
                $i$f$filter3 = $i$f$filter4;
            }
            List web = (List) destination$iv$iv3;
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-443461941, true, new AnonymousClass5(web, onSelect, ctx), $composer2, 54), $composer2, 3072, 7);
            Iterable $this$filter$iv5 = presets;
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv4 : $this$filter$iv5) {
                ProviderPreset it4 = (ProviderPreset) element$iv$iv4;
                Iterable $this$filter$iv6 = $this$filter$iv5;
                if (Intrinsics.areEqual(it4.getGroup(), "custom")) {
                    destination$iv$iv4.add(element$iv$iv4);
                }
                $this$filter$iv5 = $this$filter$iv6;
            }
            List custom = (List) destination$iv$iv4;
            String strT3 = LangKt.t("我的自定义清单", "My custom manifests", $composer2, 54);
            ImageVector tune = TuneKt.getTune(Icons.Outlined.INSTANCE);
            $composer2.startReplaceGroup(-915401480);
            ComposerKt.sourceInformation($composer2, "CC(remember):PresetUi.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(ctx) | (($dirty2 & 14) == 4);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = (KFunction) new PresetUiKt$PresetSections$6$1(onSelect, ctx);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            PresetGroup(strT3, custom, tune, (Function1) ((KFunction) it$iv4), $composer2, 0);
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.providers.PresetUiKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PresetUiKt.PresetSections$lambda$9(onSelect, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PresetSections$pick(Function1<? super ProviderPreset, Unit> function1, Context ctx, ProviderPreset p) {
        if (!p.getSupported()) {
            Toast.makeText(ctx, LangKt.tc(ctx, "该接入方式即将支持（需要适配器）", "Coming soon (needs an adapter)"), 0).show();
        } else {
            function1.invoke(p);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.providers.PresetUiKt$PresetSections$5, reason: invalid class name */
    /* JADX INFO: compiled from: PresetUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ Function1<ProviderPreset, Unit> $onSelect;
        final /* synthetic */ List<ProviderPreset> $web;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(List<ProviderPreset> list, Function1<? super ProviderPreset, Unit> function1, Context context) {
            this.$web = list;
            this.$onSelect = function1;
            this.$ctx = context;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation($composer, "C63@2850L43,64@2918L407,62@2820L628:PresetUi.kt#5c0k0n");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-443461941, $changed, -1, "com.openminis.app.mibot.providers.PresetSections.<anonymous> (PresetUi.kt:55)");
                }
                $composer.startReplaceGroup(-863054992);
                ComposerKt.sourceInformation($composer, "*57@2582L7,58@2673L11,56@2529L272");
                Iterable $this$forEachIndexed$iv = this.$web;
                final Function1<ProviderPreset, Unit> function1 = this.$onSelect;
                final Context context = this.$ctx;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final ProviderPreset p = (ProviderPreset) item$iv;
                    String name = p.getName();
                    String strNote = PresetUiKt.note(p, $composer, 0);
                    ImageVector language = LanguageKt.getLanguage(Icons.Outlined.INSTANCE);
                    long jColor = ColorKt.Color(p.getColor());
                    $composer.startReplaceGroup(-2122798757);
                    ComposerKt.sourceInformation($composer, "CC(remember):PresetUi.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(context) | $composer.changedInstance(p);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.mibot.providers.PresetUiKt$PresetSections$5$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PresetUiKt.AnonymousClass5.invoke$lambda$2$lambda$1$lambda$0(p, function1, context);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.m9841MibotRow8r3B23s(name, strNote, language, jColor, (Function0) it$iv, true, ComposableSingletons$PresetUiKt.INSTANCE.m9990getLambda1$app_githubDebug(), false, $composer, 1769472, 128);
                    function1 = function1;
                    index$iv = index$iv2;
                    context = context;
                }
                $composer.endReplaceGroup();
                MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("让 AI 帮我接入", "Ask the AI to wire one up", $composer, 54), LangKt.t("在对话里给 AI 一个网址或文档，它会用 provider_manage 生成清单、测试并在你确认后保存。网页登录接入属于非官方方式，可能违反服务条款或导致封号，风险自负；不内置任何验证码绕过。", "Give the AI a URL or docs in chat; it drafts a manifest with provider_manage, tests it and saves after you confirm. Web-login capture is unofficial and may break a service's ToS or get the account banned — at your own risk. No captcha bypass is included.", $composer, 54), LanguageKt.getLanguage(Icons.Outlined.INSTANCE), ColorKt.Color(4287270809L), null, false, null, false, $composer, 12585984, 112);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(ProviderPreset $p, Function1 $onSelect, Context $ctx) {
            PresetUiKt.PresetSections$pick($onSelect, $ctx, $p);
            return Unit.INSTANCE;
        }
    }

    private static final void PresetGroup(final String title, final List<ProviderPreset> list, final ImageVector icon, final Function1<? super ProviderPreset, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-983681570);
        ComposerKt.sourceInformation($composer2, "C(PresetGroup)P(3,1)87@3860L25,88@3900L807,88@3890L817:PresetUi.kt#5c0k0n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(icon) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-983681570, $dirty2, -1, "com.openminis.app.mibot.providers.PresetGroup (PresetUi.kt:85)");
            }
            if (list.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.providers.PresetUiKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PresetUiKt.PresetGroup$lambda$10(title, list, icon, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            MibotUiKt.MibotSectionHeader(title, null, null, $composer2, $dirty2 & 14, 6);
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1893457061, true, new AnonymousClass2(list, icon, function1), $composer2, 54), $composer2, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.mibot.providers.PresetUiKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PresetUiKt.PresetGroup$lambda$11(title, list, icon, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.providers.PresetUiKt$PresetGroup$2, reason: invalid class name */
    /* JADX INFO: compiled from: PresetUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ ImageVector $icon;
        final /* synthetic */ List<ProviderPreset> $list;
        final /* synthetic */ Function1<ProviderPreset, Unit> $pick;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<ProviderPreset> list, ImageVector imageVector, Function1<? super ProviderPreset, Unit> function1) {
            this.$list = list;
            this.$icon = imageVector;
            this.$pick = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
            Pair pair;
            Object value$iv;
            Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation($composer, "C*99@4443L7,102@4547L11,104@4637L39,97@4374L317:PresetUi.kt#5c0k0n");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1893457061, $changed, -1, "com.openminis.app.mibot.providers.PresetGroup.<anonymous> (PresetUi.kt:89)");
                }
                Iterable $this$forEachIndexed$iv = this.$list;
                ImageVector imageVector = this.$icon;
                final Function1<ProviderPreset, Unit> function1 = this.$pick;
                List<ProviderPreset> list = this.$list;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final ProviderPreset p = (ProviderPreset) item$iv;
                    int i = index$iv;
                    if (!p.getSupported()) {
                        $composer.startReplaceGroup(-1405027298);
                        ComposerKt.sourceInformation($composer, "91@4026L17");
                        pair = TuplesKt.to(LangKt.t("即将支持", "Soon", $composer, 54), ChipKind.NEUTRAL);
                        $composer.endReplaceGroup();
                    } else if (Intrinsics.areEqual(p.getAuth(), "oauth_pkce")) {
                        $composer.startReplaceGroup(-1405024732);
                        ComposerKt.sourceInformation($composer, "92@4106L24");
                        pair = TuplesKt.to(LangKt.t("一键登录", "1-tap login", $composer, 54), ChipKind.ACCENT);
                        $composer.endReplaceGroup();
                    } else if (Intrinsics.areEqual(p.getGroup(), "free")) {
                        $composer.startReplaceGroup(-1405022153);
                        ComposerKt.sourceInformation($composer, "93@4187L15");
                        pair = TuplesKt.to(LangKt.t("免费", "Free", $composer, 54), ChipKind.OK);
                        $composer.endReplaceGroup();
                    } else if (p.getRisk()) {
                        $composer.startReplaceGroup(-1405020320);
                        ComposerKt.sourceInformation($composer, "94@4244L22");
                        pair = TuplesKt.to(LangKt.t("非官方", "Unofficial", $composer, 54), ChipKind.WARN);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-1405018272);
                        ComposerKt.sourceInformation($composer, "95@4308L19");
                        pair = TuplesKt.to(LangKt.t("官方", "Official", $composer, 54), ChipKind.NEUTRAL);
                        $composer.endReplaceGroup();
                    }
                    final Pair chip = pair;
                    String name = p.getName();
                    String strNote = PresetUiKt.note(p, $composer, 0);
                    long jColor = ColorKt.Color(p.getColor());
                    $composer.startReplaceGroup(-1405010652);
                    ComposerKt.sourceInformation($composer, "CC(remember):PresetUi.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(p);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function0() { // from class: com.openminis.app.mibot.providers.PresetUiKt$PresetGroup$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PresetUiKt.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, p);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    Function0 function0 = (Function0) value$iv;
                    $composer.endReplaceGroup();
                    MibotUiKt.m9841MibotRow8r3B23s(name, strNote, imageVector, jColor, function0, i < CollectionsKt.getLastIndex(list), ComposableLambdaKt.rememberComposableLambda(-1146589102, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.providers.PresetUiKt$PresetGroup$2$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C104@4639L35:PresetUi.kt#5c0k0n");
                            if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1146589102, $changed2, -1, "com.openminis.app.mibot.providers.PresetGroup.<anonymous>.<anonymous>.<anonymous> (PresetUi.kt:104)");
                            }
                            MibotUiKt.StatusChip(chip.getFirst(), chip.getSecond(), $composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), false, $composer, 1572864, 128);
                    index$iv = index$iv2;
                    list = list;
                    function1 = function1;
                    imageVector = imageVector;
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $pick, ProviderPreset $p) {
            $pick.invoke($p);
            return Unit.INSTANCE;
        }
    }

    public static final void PresetInfoCard(final ProviderPreset p, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(p, "p");
        Composer $composer2 = $composer.startRestartGroup(2111919689);
        ComposerKt.sourceInformation($composer2, "C(PresetInfoCard)113@4865L7,114@4877L27,115@4951L1479,115@4909L1521,146@6590L27:PresetUi.kt#5c0k0n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(p) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2111919689, $dirty2, -1, "com.openminis.app.mibot.providers.PresetInfoCard (PresetUi.kt:112)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            MibotUiKt.MibotCard(null, null, PaddingKt.m828PaddingValues0680j_4(Dp.m7946constructorimpl(16)), ComposableLambdaKt.rememberComposableLambda(346283462, true, new AnonymousClass1(p, ctx), $composer2, 54), $composer2, 3456, 3);
            $composer2.startReplaceGroup(1652783960);
            ComposerKt.sourceInformation($composer2, "144@6488L90,144@6474L105");
            if (StringsKt.contains$default((CharSequence) p.getBaseUrl(), (CharSequence) "{", false, 2, (Object) null)) {
                MibotUiKt.MibotFootnote(LangKt.t("请把地址中的 {…} 占位符替换成你的值。", "Replace the {…} placeholder in the base URL with your value.", $composer2, 54), $composer2, 0);
            }
            $composer2.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.providers.PresetUiKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PresetUiKt.PresetInfoCard$lambda$12(p, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.providers.PresetUiKt$PresetInfoCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: PresetUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ ProviderPreset $p;

        AnonymousClass1(ProviderPreset providerPreset, Context context) {
            this.$p = providerPreset;
            this.$ctx = context;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation($composer, "C116@5060L11,116@4961L121,117@5091L7,128@5774L28,129@5811L613:PresetUi.kt#5c0k0n");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(346283462, $changed, -1, "com.openminis.app.mibot.providers.PresetInfoCard.<anonymous> (PresetUi.kt:116)");
                }
                TextKt.m3225Text4IGK_g(this.$p.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9835getTitleSmallXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                String it = PresetUiKt.note(this.$p, $composer, 0);
                $composer.startReplaceGroup(1522766752);
                ComposerKt.sourceInformation($composer, "*118@5118L27,119@5252L11,119@5158L123");
                if (it != null) {
                    SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                    TextKt.m3225Text4IGK_g(it, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                    Unit unit = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(1522773183);
                ComposerKt.sourceInformation($composer, "122@5342L27,123@5483L11,123@5382L130");
                if (!StringsKt.isBlank(this.$p.getBaseUrl())) {
                    SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                    TextKt.m3225Text4IGK_g(this.$p.getBaseUrl(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(1522780587);
                ComposerKt.sourceInformation($composer, "126@5577L32,126@5726L11,126@5572L183");
                if (!this.$p.getModels().isEmpty()) {
                    TextKt.m3225Text4IGK_g(LangKt.t("推荐模型：", "Suggested models: ", $composer, 54) + CollectionsKt.joinToString$default(this.$p.getModels(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                }
                $composer.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                ProviderPreset providerPreset = this.$p;
                final Context context = this.$ctx;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int $changed2 = ((0 >> 6) & 112) | 6;
                final RowScope $this$invoke_u24lambda_u249 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 84537434, "C:PresetUi.kt#5c0k0n");
                final String url = providerPreset.getKeyUrl();
                $composer.startReplaceGroup(-967104282);
                ComposerKt.sourceInformation($composer, "*131@5880L24,131@5916L157,131@5868L206,134@6091L28");
                if (url != null) {
                    String strT = LangKt.t("获取 Key", "Get a key", $composer, 54);
                    $composer.startReplaceGroup(-2082561028);
                    ComposerKt.sourceInformation($composer, "CC(remember):PresetUi.kt#9igjgp");
                    boolean invalid$iv = (((($changed2 & 14) ^ 6) > 4 && $composer.changed($this$invoke_u24lambda_u249)) || ($changed2 & 6) == 4) | $composer.changedInstance(context) | $composer.changed(url);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.mibot.providers.PresetUiKt$PresetInfoCard$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PresetUiKt.AnonymousClass1.invoke$lambda$9$lambda$4$lambda$3$lambda$2($this$invoke_u24lambda_u249, context, url);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton(strT, (Function0) it$iv, null, false, false, false, $composer, 0, 60);
                    SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                }
                $composer.endReplaceGroup();
                final String url2 = providerPreset.getDocUrl();
                $composer.startReplaceGroup(-967094174);
                ComposerKt.sourceInformation($composer, "*137@6197L19,137@6242L157,137@6185L215");
                if (url2 != null) {
                    String strT2 = LangKt.t("额度说明", "Limits", $composer, 54);
                    $composer.startReplaceGroup(-2082550596);
                    ComposerKt.sourceInformation($composer, "CC(remember):PresetUi.kt#9igjgp");
                    boolean invalid$iv2 = (((($changed2 & 14) ^ 6) > 4 && $composer.changed($this$invoke_u24lambda_u249)) || ($changed2 & 6) == 4) | $composer.changedInstance(context) | $composer.changed(url2);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.providers.PresetUiKt$PresetInfoCard$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PresetUiKt.AnonymousClass1.invoke$lambda$9$lambda$8$lambda$7$lambda$6($this$invoke_u24lambda_u249, context, url2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton(strT2, (Function0) it$iv2, null, false, true, false, $composer, CpioConstants.C_ISBLK, 44);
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
        public static final Unit invoke$lambda$9$lambda$4$lambda$3$lambda$2(RowScope $this_Row, Context $ctx, String $url) {
            try {
                Result.Companion companion = Result.INSTANCE;
                $ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse($url)).addFlags(268435456));
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(RowScope $this_Row, Context $ctx, String $url) {
            try {
                Result.Companion companion = Result.INSTANCE;
                $ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse($url)).addFlags(268435456));
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    private static final void keepImports(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1640563433);
        ComposerKt.sourceInformation($composer2, "C(keepImports)151@6681L48:PresetUi.kt#5c0k0n");
        if ($changed == 0 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1640563433, $changed, -1, "com.openminis.app.mibot.providers.keepImports (PresetUi.kt:151)");
            }
            Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(0));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1552942592, "C:PresetUi.kt#5c0k0n");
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.providers.PresetUiKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PresetUiKt.keepImports$lambda$14($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
