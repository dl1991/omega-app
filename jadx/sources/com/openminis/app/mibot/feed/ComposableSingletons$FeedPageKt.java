package com.openminis.app.mibot.feed;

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
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedPage.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$FeedPageKt {
    public static final ComposableSingletons$FeedPageKt INSTANCE = new ComposableSingletons$FeedPageKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f147lambda1 = ComposableLambdaKt.composableLambdaInstance(-1418123139, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C93@4278L15,93@4295L62,93@4263L95:FeedPage.kt#7bb67r");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1418123139, $changed, -1, "com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt.lambda-1.<anonymous> (FeedPage.kt:93)");
            }
            MibotUiKt.MibotPageTitle(LangKt.t("动态", "Feed", $composer, 54), LangKt.t("应用里发生的事，最新的在最上面", "What happened in the app, newest first", $composer, 54), $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f148lambda2 = ComposableLambdaKt.composableLambdaInstance(-1870203048, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C95@4413L11:FeedPage.kt#7bb67r");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1870203048, $changed, -1, "com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt.lambda-2.<anonymous> (FeedPage.kt:95)");
            }
            FeedPageKt.FeedEmpty($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f149lambda3 = ComposableLambdaKt.composableLambdaInstance(57468626, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C128@5904L17,128@5945L11,128@5899L64:FeedPage.kt#7bb67r");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(57468626, $changed, -1, "com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt.lambda-3.<anonymous> (FeedPage.kt:128)");
            }
            TextKt.m3225Text4IGK_g(LangKt.t("删除", "Delete", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f150lambda4 = ComposableLambdaKt.composableLambdaInstance(-1310991984, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C131@6081L17,131@6076L23:FeedPage.kt#7bb67r");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1310991984, $changed, -1, "com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt.lambda-4.<anonymous> (FeedPage.kt:131)");
            }
            TextKt.m3225Text4IGK_g(LangKt.t("取消", "Cancel", $composer, 54), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f151lambda5 = ComposableLambdaKt.composableLambdaInstance(1529543659, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C124@5639L34,124@5634L40:FeedPage.kt#7bb67r");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1529543659, $changed, -1, "com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt.lambda-5.<anonymous> (FeedPage.kt:124)");
            }
            TextKt.m3225Text4IGK_g(LangKt.t("删除这条动态？", "Delete this entry?", $composer, 54), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f152lambda6 = ComposableLambdaKt.composableLambdaInstance(-2019824188, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x033d A[PHI: r35 r57 r58
          0x033d: PHI (r35v8 java.lang.String) = (r35v2 java.lang.String), (r35v3 java.lang.String), (r35v6 java.lang.String), (r35v9 java.lang.String) binds: [B:41:0x031f, B:37:0x02f7, B:34:0x02c3, B:31:0x02b5] A[DONT_GENERATE, DONT_INLINE]
          0x033d: PHI (r57v7 '$i$f$Column' int) = (r57v2 '$i$f$Column' int), (r57v3 '$i$f$Column' int), (r57v5 '$i$f$Column' int), (r57v8 '$i$f$Column' int) binds: [B:41:0x031f, B:37:0x02f7, B:34:0x02c3, B:31:0x02b5] A[DONT_GENERATE, DONT_INLINE]
          0x033d: PHI (r58v7 'verticalArrangement$iv' androidx.compose.foundation.layout.Arrangement$Vertical) = 
          (r58v2 'verticalArrangement$iv' androidx.compose.foundation.layout.Arrangement$Vertical)
          (r58v3 'verticalArrangement$iv' androidx.compose.foundation.layout.Arrangement$Vertical)
          (r58v5 'verticalArrangement$iv' androidx.compose.foundation.layout.Arrangement$Vertical)
          (r58v8 'verticalArrangement$iv' androidx.compose.foundation.layout.Arrangement$Vertical)
         binds: [B:41:0x031f, B:37:0x02f7, B:34:0x02c3, B:31:0x02b5] A[DONT_GENERATE, DONT_INLINE]] */
        public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            String str;
            int $i$f$Column;
            Arrangement.Vertical verticalArrangement$iv;
            String line;
            Function0<ComposeUiNode> function1;
            String str2;
            Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation($composer, "C164@7407L2147:FeedPage.kt#7bb67r");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2019824188, $changed, -1, "com.openminis.app.mibot.feed.ComposableSingletons$FeedPageKt.lambda-6.<anonymous> (FeedPage.kt:164)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(28));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
            int $changed$iv = 390;
            int $i$f$Column2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            String str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            int i2 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1237379665, "C168@7648L11,168@7586L91,169@7690L30,170@7738L30,170@7849L11,170@7733L138,171@7884L29,173@7948L47,175@8083L11,172@7926L246,178@8185L30,193@9229L30,195@9294L73,197@9455L11,194@9272L272:FeedPage.kt#7bb67r");
            MibotIconsKt.m9782Glyph1WOgKVk(LineIcons.INSTANCE.getNewspaper(), null, Dp.m7946constructorimpl(40), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer, 384, 50);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
            TextKt.m3225Text4IGK_g(LangKt.t("还没有动态", "Nothing here yet", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9834getTitleXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
            TextKt.m3225Text4IGK_g(LangKt.t("这里会自动出现：", "Things that will show up here:", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 130546);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
            $composer.startReplaceGroup(1207033159);
            ComposerKt.sourceInformation($composer, "*187@8850L352");
            String str5 = FeedKind.TASK_RESULT;
            String str6 = FeedKind.KEY_ACQUIRED;
            String str7 = FeedKind.PLUGIN_EVENT;
            Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new String[]{FeedKind.TASK_RESULT, FeedKind.KEY_ACQUIRED, FeedKind.PLUGIN_EVENT, FeedKind.GROUP_SUMMARY});
            for (Object element$iv : $this$forEach$iv) {
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                String k = (String) element$iv;
                int $changed$iv2 = $changed$iv;
                KindStyle s = FeedPageKt.kindStyle(k);
                switch (k.hashCode()) {
                    case 174524462:
                        str = str7;
                        $i$f$Column = $i$f$Column2;
                        verticalArrangement$iv = verticalArrangement$iv2;
                        if (k.equals(str6)) {
                            $composer.startReplaceGroup(1295991987);
                            ComposerKt.sourceInformation($composer, "183@8564L70");
                            String strT = LangKt.t("保险库里新保存的密钥（只显示服务名）", "Keys saved to the vault (service name only)", $composer, 54);
                            $composer.endReplaceGroup();
                            line = strT;
                        } else {
                            $composer.startReplaceGroup(1295998337);
                            ComposerKt.sourceInformation($composer, "185@8763L52");
                            String strT2 = LangKt.t("群聊里 Bot 们的新回复", "New bot replies in group chats", $composer, 54);
                            $composer.endReplaceGroup();
                            line = strT2;
                        }
                        break;
                    case 1997422615:
                        str = str7;
                        $i$f$Column = $i$f$Column2;
                        verticalArrangement$iv = verticalArrangement$iv2;
                        if (k.equals(str5)) {
                            $composer.startReplaceGroup(1295988678);
                            ComposerKt.sourceInformation($composer, "182@8461L57");
                            String strT3 = LangKt.t("定时任务跑完后的结果", "Results when a scheduled task finishes", $composer, 54);
                            $composer.endReplaceGroup();
                            line = strT3;
                        } else {
                            $composer.startReplaceGroup(1295998337);
                            ComposerKt.sourceInformation($composer, "185@8763L52");
                            String strT4 = LangKt.t("群聊里 Bot 们的新回复", "New bot replies in group chats", $composer, 54);
                            $composer.endReplaceGroup();
                            line = strT4;
                        }
                        break;
                    case 2037961358:
                        if (k.equals(str7)) {
                            str = str7;
                            $composer.startReplaceGroup(1295995683);
                            ComposerKt.sourceInformation($composer, "184@8680L54");
                            $i$f$Column = $i$f$Column2;
                            verticalArrangement$iv = verticalArrangement$iv2;
                            String strT5 = LangKt.t("插件安装、启动、停止", "Plugins installed, started, stopped", $composer, 54);
                            $composer.endReplaceGroup();
                            line = strT5;
                        } else {
                            str = str7;
                            $i$f$Column = $i$f$Column2;
                            verticalArrangement$iv = verticalArrangement$iv2;
                            $composer.startReplaceGroup(1295998337);
                            ComposerKt.sourceInformation($composer, "185@8763L52");
                            String strT6 = LangKt.t("群聊里 Bot 们的新回复", "New bot replies in group chats", $composer, 54);
                            $composer.endReplaceGroup();
                            line = strT6;
                        }
                        break;
                    default:
                        str = str7;
                        $i$f$Column = $i$f$Column2;
                        verticalArrangement$iv = verticalArrangement$iv2;
                        $composer.startReplaceGroup(1295998337);
                        ComposerKt.sourceInformation($composer, "185@8763L52");
                        String strT7 = LangKt.t("群聊里 Bot 们的新回复", "New bot replies in group chats", $composer, 54);
                        $composer.endReplaceGroup();
                        line = strT7;
                        break;
                }
                String str8 = str5;
                Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str3);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                String str9 = str3;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str4);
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
                String str10 = str4;
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    str2 = str6;
                } else {
                    str2 = str6;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i4 = ((390 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -297164603, "C188@8974L14,189@9009L29,190@9162L11,190@9059L125:FeedPage.kt#7bb67r");
                    FeedPageKt.KindDot(s, 24, $composer, 48);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                    TextKt.m3225Text4IGK_g(line, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 6, 130034);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    str5 = str8;
                    $this$forEach$iv = $this$forEach$iv2;
                    str7 = str;
                    str4 = str10;
                    str3 = str9;
                    str6 = str2;
                    $changed$iv = $changed$iv2;
                    $i$f$Column2 = $i$f$Column;
                    verticalArrangement$iv2 = verticalArrangement$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i6 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -297164603, "C188@8974L14,189@9009L29,190@9162L11,190@9059L125:FeedPage.kt#7bb67r");
                FeedPageKt.KindDot(s, 24, $composer, 48);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                TextKt.m3225Text4IGK_g(line, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 6, 130034);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                str5 = str8;
                $this$forEach$iv = $this$forEach$iv2;
                str7 = str;
                str4 = str10;
                str3 = str9;
                str6 = str2;
                $changed$iv = $changed$iv2;
                $i$f$Column2 = $i$f$Column;
                verticalArrangement$iv2 = verticalArrangement$iv;
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
            TextKt.m3225Text4IGK_g(LangKt.t("点 讨论 可以把任意一条带进新对话。", "Tap Discuss to take any entry into a new chat.", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 130546);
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
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m9846getLambda1$app_githubDebug() {
        return f147lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m9847getLambda2$app_githubDebug() {
        return f148lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9848getLambda3$app_githubDebug() {
        return f149lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9849getLambda4$app_githubDebug() {
        return f150lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9850getLambda5$app_githubDebug() {
        return f151lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m9851getLambda6$app_githubDebug() {
        return f152lambda6;
    }
}
