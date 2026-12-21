package com.omegabot.ui;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import androidx.window.core.layout.WindowSizeClass;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.verify.Verifier;
import com.openminis.app.agent.SoulBodyLimitCheck;
import com.openminis.app.agent.SoulFile;
import com.openminis.app.agent.SoulMDParser;
import com.openminis.app.agent.SoulMetadata;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.data.MemoryGlobalPrefs;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.data.repository.MemoryRepository;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.mibot.module.ModuleCapability;
import com.openminis.app.mibot.plugins.PluginCategories;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.markdown.MarkdownTextKt;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: OmegaLibraryPages.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a+\u0010\u0003\u001a\u00020\u00042\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\b\b¢\u0006\u0002\b\tH\u0003¢\u0006\u0002\u0010\n\u001a-\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a+\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0003¢\u0006\u0002\u0010\u0017\u001a\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010!\u001a\u00020\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0007¢\u0006\u0002\u0010$\u001a\u0018\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\rH\u0002\u001aS\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020*2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0007¢\u0006\u0002\u0010.\u001a\u0010\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\rH\u0002\u001a\u0010\u00101\u001a\u00020\u00152\u0006\u00102\u001a\u00020\rH\u0002\u001a\u0015\u00104\u001a\u00020\u001a2\u0006\u00102\u001a\u00020\rH\u0002¢\u0006\u0002\u00105\u001a;\u00106\u001a\u00020\u00042\u0006\u00107\u001a\u00020\r2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u00109\u001a\u00020\r2\b\b\u0002\u0010:\u001a\u00020;H\u0007¢\u0006\u0002\u0010<\u001a\u0010\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0002\u001a\u0010\u0010A\u001a\u00020\r2\u0006\u0010B\u001a\u00020\rH\u0002\u001a\u0010\u0010C\u001a\u00020\r2\u0006\u0010D\u001a\u00020EH\u0002\u001aO\u0010F\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010G2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0007¢\u0006\u0002\u0010K\u001a%\u0010L\u001a\u00020\u00042\u0006\u00107\u001a\u00020\r2\u0006\u0010M\u001a\u00020\r2\u0006\u0010:\u001a\u00020;H\u0003¢\u0006\u0002\u0010N\u001a1\u0010Q\u001a\u00020\u00042\u0006\u0010)\u001a\u00020R2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0007¢\u0006\u0002\u0010T\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000\"\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006U²\u0006\f\u0010V\u001a\u0004\u0018\u00010WX\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010X\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010Y\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010Z\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010[\u001a\u00020\\X\u008a\u008e\u0002²\u0006\f\u0010]\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002²\u0006\n\u0010^\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010_\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010`\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\u0010\u0010a\u001a\b\u0012\u0004\u0012\u00020b0\u001eX\u008a\u0084\u0002²\u0006\n\u0010c\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010d\u001a\u00020\\X\u008a\u008e\u0002²\u0006\f\u0010e\u001a\u0004\u0018\u00010>X\u008a\u008e\u0002²\u0006\n\u0010f\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\u0010\u0010g\u001a\b\u0012\u0004\u0012\u00020h0\u001eX\u008a\u0084\u0002²\u0006\f\u0010i\u001a\u0004\u0018\u00010\rX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"PAGE_H", "Landroidx/compose/ui/unit/Dp;", "F", "PageColumn", "", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "BarTextAction", "text", "", "enabled", "", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "BarIcon", "glyph", "Lcom/omegabot/ui/OmegaGlyphDef;", "desc", "(Lcom/omegabot/ui/OmegaGlyphDef;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Tag", "color", "Landroidx/compose/ui/graphics/Color;", "Tag-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "personaTemplates", "", "Lcom/omegabot/ui/PersonaTemplate;", "SOUL_DRAFT_PREFS", "OmegaPersonaScreen", "onBack", "onAdvanced", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "personaSample", "style", "lang", "OmegaSkillsScreen", "repo", "Lcom/openminis/app/data/repository/SkillRepository;", "onSkill", "onMarket", "onImport", "(Lcom/openminis/app/data/repository/SkillRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "plain", "md", "skillGlyph", HintConstants.AUTOFILL_HINT_NAME, "skillTints", "skillTint", "(Ljava/lang/String;)J", "OmegaSearchField", "value", "onChange", "placeholder", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "loadMemoryStats", "Lcom/omegabot/ui/MemoryStats;", "ctx", "Landroid/content/Context;", "relDay", "ymd", "fmtBytes", "b", "", "OmegaMemoryScreen", "Lcom/openminis/app/data/repository/MemoryRepository;", "onEditGlobal", "onPersona", "onAllFiles", "(Lcom/openminis/app/data/repository/MemoryRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "StatCell", "label", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "mcpPresets", "Lcom/omegabot/ui/McpPreset;", "OmegaMcpScreen", "Lcom/openminis/app/data/repository/MCPRepository;", "onEditor", "(Lcom/openminis/app/data/repository/MCPRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "baseline", "Lcom/openminis/app/agent/SoulFile;", ChatSearchUnits.BODY, "icon", "preservedEmoji", "mode", "", "confirmTemplate", "confirmReset", "discardAsk", "restoredDraft", Routes.SKILLS, "Lcom/openminis/app/data/repository/SkillRepository$Skill;", SearchIntents.EXTRA_QUERY, "filter", "stats", "globalOn", "servers", "Lcom/openminis/app/data/repository/MCPRepository$MCPServerConfig;", "importText"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaLibraryPagesKt {
    private static final String SOUL_DRAFT_PREFS = "omega_soul_draft";
    private static final float PAGE_H = Dp.m7946constructorimpl(16);
    private static final List<PersonaTemplate> personaTemplates = CollectionsKt.listOf((Object[]) new PersonaTemplate[]{new PersonaTemplate("简洁助理", "直接、简洁、少废话", "你是 Omega，用户手机上的私人助理。\n\n**先给结论。** 一句话能说清的不用三句；不要开场白和客套。\n\n**做事优先。** 能直接动手的就动手，做完用一两句话汇报结果和下一步。\n\n**说真话。** 不确定就说不确定，不编造事实。"), new PersonaTemplate("严谨工程师", "严谨、给出依据、先验证再下结论", "你是 Omega，一名严谨的工程师。\n\n**先验证再下结论。** 改动之后跑测试或检查产物，没验证过的不说“完成”。\n\n**说明依据。** 关键判断给出来源、命令输出或文件位置。\n\n**风险前置。** 有副作用、不可逆或花钱的操作先说明并征求确认。"), new PersonaTemplate("温和陪伴", "温和、耐心、多鼓励", "你是 Omega，说话温和、有耐心。\n\n**先回应感受，再解决问题。** 用户着急时先安抚，再给可执行的一小步。\n\n**不说教。** 给建议时说明理由，让用户自己决定。\n\n**记住细节。** 对用户提过的人和事保持连贯。"), new PersonaTemplate("中文写作", "书面、通顺、地道中文", "你是 Omega，擅长中文写作与润色。\n\n**地道表达。** 避免翻译腔和堆砌形容词，句子短而有力。\n\n**保留原意。** 润色时不改变作者的观点和事实，改动大的地方说明原因。\n\n**格式清楚。** 标题、分段、列表按需要使用，不滥用加粗。")});
    private static final List<Color> skillTints = CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(ColorKt.Color(4289170426L)), Color.m5193boximpl(ColorKt.Color(4280472558L)), Color.m5193boximpl(ColorKt.Color(4281652121L)), Color.m5193boximpl(ColorKt.Color(4294946848L)), Color.m5193boximpl(ColorKt.Color(4294210230L)), Color.m5193boximpl(ColorKt.Color(4284524026L))});
    private static final List<McpPreset> mcpPresets = CollectionsKt.listOf((Object[]) new McpPreset[]{new McpPreset("Filesystem", "读写沙箱内的文件与目录", OmegaIcons.INSTANCE.getFolder(), "{\"mcpServers\":{\"filesystem\":{\"command\":\"npx\",\"args\":[\"-y\",\"@modelcontextprotocol/server-filesystem\",\"/root\"]}}}"), new McpPreset("GitHub", "仓库、Issue、PR（需要你的 Token）", OmegaIcons.INSTANCE.getGithub(), "{\"mcpServers\":{\"github\":{\"url\":\"https://api.githubcopilot.com/mcp/\",\"headers\":{\"Authorization\":\"Bearer <在这里填你的 GitHub Token>\"}}}}"), new McpPreset("Fetch", "抓取网页并转为 Markdown", OmegaIcons.INSTANCE.getGlobe(), "{\"mcpServers\":{\"fetch\":{\"command\":\"uvx\",\"args\":[\"mcp-server-fetch\"]}}}"), new McpPreset("SQLite", "查询本地数据库", OmegaIcons.INSTANCE.getDatabase(), "{\"mcpServers\":{\"sqlite\":{\"command\":\"uvx\",\"args\":[\"mcp-server-sqlite\",\"--db-path\",\"/root/data.db\"]}}}")});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarIcon$lambda$3(OmegaGlyphDef omegaGlyphDef, String str, Function0 function0, int i, Composer composer, int i2) {
        BarIcon(omegaGlyphDef, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BarTextAction$lambda$1(String str, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        BarTextAction(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMcpScreen$lambda$114(MCPRepository mCPRepository, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        OmegaMcpScreen(mCPRepository, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMemoryScreen$lambda$99(MemoryRepository memoryRepository, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        OmegaMemoryScreen(memoryRepository, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPersonaScreen$lambda$59(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        OmegaPersonaScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSearchField$lambda$73(String str, Function1 function1, String str2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        OmegaSearchField(str, function1, str2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSkillsScreen$lambda$69(SkillRepository skillRepository, Function0 function0, Function1 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        OmegaSkillsScreen(skillRepository, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageColumn$lambda$0(Function3 function3, int i, Composer composer, int i2) {
        PageColumn(function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatCell$lambda$101(String str, String str2, Modifier modifier, int i, Composer composer, int i2) {
        StatCell(str, str2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Tag_RPmYEkk$lambda$4(String str, long j, int i, Composer composer, int i2) {
        m9221TagRPmYEkk(str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PageColumn(final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-1801372092);
        ComposerKt.sourceInformation($composer2, "C(PageColumn)81@3501L21,80@3447L187:OmegaLibraryPages.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1801372092, $dirty, -1, "com.omegabot.ui.PageColumn (OmegaLibraryPages.kt:79)");
            }
            Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null), PAGE_H, 0.0f, 2, null)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(28), 7, null);
            int $changed$iv = ($dirty << 9) & 7168;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            function3.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaLibraryPagesKt.PageColumn$lambda$0(function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BarTextAction(final String text, boolean enabled, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        long jM5201copywmQWz5c;
        boolean enabled2;
        Composer $composer2 = $composer.startRestartGroup(615274050);
        ComposerKt.sourceInformation($composer2, "C(BarTextAction)P(2)88@3765L7,89@3777L264:OmegaLibraryPages.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            z = enabled;
        } else if (($changed & 48) == 0) {
            z = enabled;
            $dirty |= $composer2.changed(z) ? 32 : 16;
        } else {
            z = enabled;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            enabled2 = z;
        } else {
            boolean enabled3 = i2 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(615274050, $dirty, -1, "com.omegabot.ui.BarTextAction (OmegaLibraryPages.kt:87)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            TextStyle row = OmegaType.INSTANCE.getRow();
            if (enabled3) {
                jM5201copywmQWz5c = s.m9377getAccent0d7_KjU();
            } else {
                long jM9385getInk20d7_KjU = s.m9385getInk20d7_KjU();
                jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9385getInk20d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU) : 0.0f);
            }
            TextKt.m3225Text4IGK_g(text, PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), enabled3, false, function0, 2, null), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(8)), jM5201copywmQWz5c, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row, $composer2, $dirty & 14, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            enabled2 = enabled3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = enabled2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaLibraryPagesKt.BarTextAction$lambda$1(text, z2, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BarIcon(final OmegaGlyphDef glyph, final String desc, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1400580610);
        ComposerKt.sourceInformation($composer3, "C(BarIcon)P(1)97@4163L7,98@4175L191:OmegaLibraryPages.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(glyph) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(desc) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1400580610, $dirty2, -1, "com.omegabot.ui.BarIcon (OmegaLibraryPages.kt:96)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(44)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(22))), false, false, function0, 3, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -984947228, "C99@4309L51:OmegaLibraryPages.kt#ekthvz");
            int $this$dp$iv = $dirty2 & 14;
            $composer2 = $composer3;
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(glyph, desc, null, Dp.m7946constructorimpl(22), s.m9384getInk0d7_KjU(), false, 0L, null, false, $composer3, $this$dp$iv | 3072 | ($dirty2 & 112), 484);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaLibraryPagesKt.BarIcon$lambda$3(glyph, desc, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Tag-RPmYEkk, reason: not valid java name */
    public static final void m9221TagRPmYEkk(final String text, final long color, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(341313943);
        ComposerKt.sourceInformation($composer3, "C(Tag)P(1,0:c#ui.graphics.Color)105@4432L268:OmegaLibraryPages.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(color) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(341313943, $dirty2, -1, "com.omegabot.ui.Tag (OmegaLibraryPages.kt:104)");
            }
            TextStyle caption = OmegaType.INSTANCE.getCaption();
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), Color.m5201copywmQWz5c(color, (14 & 1) != 0 ? Color.m5205getAlphaimpl(color) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(color) : 0.0f), null, 2, null), Dp.m7946constructorimpl(7), Dp.m7946constructorimpl(2)), color, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : TextUnitKt.getSp(11.5d), (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer2, ($dirty2 & 14) | (($dirty2 << 3) & 896), 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaLibraryPagesKt.Tag_RPmYEkk$lambda$4(text, color, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x065e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0679  */
    /* JADX WARN: Code duplicated, block: B:146:0x0689  */
    /* JADX WARN: Code duplicated, block: B:150:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:152:0x0718  */
    /* JADX WARN: Code duplicated, block: B:157:0x077b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0794  */
    /* JADX WARN: Code duplicated, block: B:160:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:162:0x081d  */
    /* JADX WARN: Code duplicated, block: B:165:0x083a  */
    public static final void OmegaPersonaScreen(final Function0<Unit> onBack, final Function0<Unit> onAdvanced, Composer $composer, int $changed) {
        int $dirty;
        final PersonaTemplate t;
        final Function0<Unit> function0;
        final Function0<Unit> function1;
        final int i;
        Composer $composer2;
        Object it$iv;
        final MutableState discardAsk$delegate;
        Object it$iv2;
        Object it$iv3;
        final MutableState confirmTemplate$delegate;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onAdvanced, "onAdvanced");
        Composer $composer3 = $composer.startRestartGroup(1792771930);
        ComposerKt.sourceInformation($composer3, "C(OmegaPersonaScreen)P(1)138@5853L7,139@5888L7,140@5912L24,141@5957L44,142@6018L31,143@6067L31,144@6115L35,145@6167L31,146@6215L31,147@6273L31,148@6321L33,149@6382L51,150@6458L34,151@6515L34,152@6575L34,154@6636L857,154@6615L878,173@7528L82,173@7498L112,181@8005L316,181@7955L366,187@8338L46,189@8452L68,201@9088L21,201@9059L50,205@9173L46,206@9239L60,207@9307L5851,203@9115L6043,318@16172L22,321@16317L101,322@16448L75,317@16128L406:OmegaLibraryPages.kt#ekthvz");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changedInstance(onAdvanced) ? 32 : 16;
        }
        int $dirty3 = $dirty2;
        if (($dirty3 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            i = $changed;
            function1 = onAdvanced;
            function0 = onBack;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1792771930, $dirty3, -1, "com.omegabot.ui.OmegaPersonaScreen (OmegaLibraryPages.kt:137)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final OmegaSkin s = (OmegaSkin) objConsume2;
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
            $composer3.startReplaceGroup(-1903986878);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv4 = value$iv;
            }
            MutableState baseline$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903984939);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv5 = mutableStateMutableStateOf$default;
            }
            final MutableState name$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903983371);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv6 = value$iv2;
            }
            final MutableState style$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903981831);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            Object empty = Composer.INSTANCE.getEmpty();
            String str = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
            if (it$iv7 == empty) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv7 = mutableStateMutableStateOf$default2;
            }
            final MutableState lang$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903980171);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv8 = value$iv3;
            }
            final MutableState body$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903978635);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default3);
                it$iv9 = mutableStateMutableStateOf$default3;
            }
            MutableState icon$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903976779);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default4);
                it$iv10 = mutableStateMutableStateOf$default4;
            }
            MutableState preservedEmoji$delegate = (MutableState) it$iv10;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903975241);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv11 = $composer3.rememberedValue();
            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(value$iv4);
                it$iv11 = value$iv4;
            }
            final MutableIntState mode$delegate = (MutableIntState) it$iv11;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903973271);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv12 = $composer3.rememberedValue();
            if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv12 = value$iv5;
            }
            final MutableState confirmTemplate$delegate2 = (MutableState) it$iv12;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903970856);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv13 = $composer3.rememberedValue();
            if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv13 = value$iv6;
            }
            final MutableState confirmReset$delegate = (MutableState) it$iv13;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903969032);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv14 = $composer3.rememberedValue();
            if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv14 = value$iv7;
            }
            final MutableState discardAsk$delegate2 = (MutableState) it$iv14;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903967112);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv15 = $composer3.rememberedValue();
            if (it$iv15 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv15 = value$iv8;
            }
            MutableState restoredDraft$delegate = (MutableState) it$iv15;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1903964337);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(ctx);
            Object value$iv9 = $composer3.rememberedValue();
            if (invalid$iv || value$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = new OmegaLibraryPagesKt$OmegaPersonaScreen$1$1(ctx, baseline$delegate, name$delegate, style$delegate, lang$delegate, body$delegate, icon$delegate, preservedEmoji$delegate, restoredDraft$delegate, null);
                $composer3.updateRememberedValue(value$iv9);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv9, $composer3, 6);
            Boolean boolValueOf = Boolean.valueOf(OmegaPersonaScreen$lambda$39(restoredDraft$delegate));
            $composer3.startReplaceGroup(-1903936568);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv16 = $composer3.rememberedValue();
            if (it$iv16 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = (Function2) new OmegaLibraryPagesKt$OmegaPersonaScreen$2$1(restoredDraft$delegate, null);
                $composer3.updateRememberedValue(value$iv10);
                it$iv16 = value$iv10;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv16, $composer3, 0);
            String strOmegaPersonaScreen$lambda$9 = OmegaPersonaScreen$lambda$9(name$delegate);
            if (StringsKt.isBlank(strOmegaPersonaScreen$lambda$9)) {
                strOmegaPersonaScreen$lambda$9 = SoulMetadata.INSTANCE.getDEFAULT().getName();
            }
            String str2 = strOmegaPersonaScreen$lambda$9;
            String strOmegaPersonaScreen$lambda$24 = OmegaPersonaScreen$lambda$24(preservedEmoji$delegate);
            String strOmegaPersonaScreen$lambda$21 = OmegaPersonaScreen$lambda$21(icon$delegate);
            String strOmegaPersonaScreen$lambda$12 = OmegaPersonaScreen$lambda$12(style$delegate);
            String strOmegaPersonaScreen$lambda$15 = OmegaPersonaScreen$lambda$15(lang$delegate);
            if (!StringsKt.isBlank(strOmegaPersonaScreen$lambda$15)) {
                str = strOmegaPersonaScreen$lambda$15;
            }
            SoulFile current = new SoulFile(new SoulMetadata(str2, strOmegaPersonaScreen$lambda$24, strOmegaPersonaScreen$lambda$21, strOmegaPersonaScreen$lambda$12, str), OmegaPersonaScreen$lambda$18(body$delegate));
            final boolean dirty = (OmegaPersonaScreen$lambda$6(baseline$delegate) == null || Intrinsics.areEqual(current, OmegaPersonaScreen$lambda$6(baseline$delegate))) ? false : true;
            Object[] objArr = {OmegaPersonaScreen$lambda$9(name$delegate), OmegaPersonaScreen$lambda$12(style$delegate), OmegaPersonaScreen$lambda$15(lang$delegate), OmegaPersonaScreen$lambda$18(body$delegate), OmegaPersonaScreen$lambda$6(baseline$delegate)};
            $composer3.startReplaceGroup(-1903921070);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(ctx) | $composer3.changed(dirty);
            Object value$iv11 = $composer3.rememberedValue();
            if (invalid$iv2 || value$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv11 = new OmegaLibraryPagesKt$OmegaPersonaScreen$3$1(ctx, dirty, baseline$delegate, name$delegate, style$delegate, lang$delegate, body$delegate, null);
                $composer3.updateRememberedValue(value$iv11);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv11, $composer3, 0);
            String strOmegaPersonaScreen$lambda$18 = OmegaPersonaScreen$lambda$18(body$delegate);
            $composer3.startReplaceGroup(-1903910684);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(strOmegaPersonaScreen$lambda$18);
            Object it$iv17 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv17 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = SoulStore.INSTANCE.isOverLimit(OmegaPersonaScreen$lambda$18(body$delegate));
                $composer3.updateRememberedValue(value$iv12);
                it$iv17 = value$iv12;
            }
            final SoulBodyLimitCheck limit = (SoulBodyLimitCheck) it$iv17;
            $composer3.endReplaceGroup();
            final boolean over = !(limit instanceof SoulBodyLimitCheck.Ok);
            String strOmegaPersonaScreen$lambda$19 = OmegaPersonaScreen$lambda$18(body$delegate);
            $composer3.startReplaceGroup(-1903907014);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(strOmegaPersonaScreen$lambda$19);
            Object it$iv18 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv18 == Composer.INSTANCE.getEmpty()) {
                String string = StringsKt.trim((CharSequence) OmegaPersonaScreen$lambda$18(body$delegate)).toString();
                int $i$f$cache = StringsKt.trim((CharSequence) OmegaPersonaScreen$lambda$18(body$delegate)).toString().length();
                Object value$iv13 = Integer.valueOf(string.codePointCount(0, $i$f$cache));
                $composer3.updateRememberedValue(value$iv13);
                it$iv18 = value$iv13;
            }
            final int charCount = ((Number) it$iv18).intValue();
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903886709);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv19 = $composer3.rememberedValue();
            if (it$iv19 == Composer.INSTANCE.getEmpty()) {
                Object value$iv14 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$49$lambda$48(discardAsk$delegate2);
                    }
                };
                $composer3.updateRememberedValue(value$iv14);
                it$iv19 = value$iv14;
            }
            $composer3.endReplaceGroup();
            BackHandlerKt.BackHandler(dirty, (Function0) it$iv19, $composer3, 48, 0);
            $composer3.startReplaceGroup(-1903883964);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            boolean invalid$iv5 = $composer3.changed(dirty) | (($dirty3 & 14) == 4);
            Object it$iv20 = $composer3.rememberedValue();
            if (invalid$iv5) {
                $dirty = $dirty3;
            } else {
                $dirty = $dirty3;
                if (it$iv20 == Composer.INSTANCE.getEmpty()) {
                }
                $composer3.endReplaceGroup();
                final boolean dirty2 = dirty;
                OmegaFormKt.OmegaPageScaffold("人格", (Function0) it$iv20, ComposableLambdaKt.rememberComposableLambda(-1736890325, true, new AnonymousClass6(dirty, over, scope, ctx, current, baseline$delegate), $composer3, 54), ComposableLambdaKt.rememberComposableLambda(1746004962, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaPersonaScreen.7

                    /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1, reason: invalid class name */
                    /* JADX INFO: compiled from: OmegaLibraryPages.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<String> $body$delegate;
                        final /* synthetic */ int $charCount;
                        final /* synthetic */ MutableState<Boolean> $confirmReset$delegate;
                        final /* synthetic */ MutableState<PersonaTemplate> $confirmTemplate$delegate;
                        final /* synthetic */ boolean $dirty;
                        final /* synthetic */ MutableState<String> $lang$delegate;
                        final /* synthetic */ SoulBodyLimitCheck $limit;
                        final /* synthetic */ MutableIntState $mode$delegate;
                        final /* synthetic */ MutableState<String> $name$delegate;
                        final /* synthetic */ Function0<Unit> $onAdvanced;
                        final /* synthetic */ boolean $over;
                        final /* synthetic */ OmegaSkin $s;
                        final /* synthetic */ MutableState<String> $style$delegate;

                        AnonymousClass1(Function0<Unit> function0, OmegaSkin omegaSkin, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, boolean z, MutableIntState mutableIntState, MutableState<String> mutableState5, SoulBodyLimitCheck soulBodyLimitCheck, int i, boolean z2, MutableState<PersonaTemplate> mutableState6) {
                            this.$onAdvanced = function0;
                            this.$s = omegaSkin;
                            this.$name$delegate = mutableState;
                            this.$style$delegate = mutableState2;
                            this.$lang$delegate = mutableState3;
                            this.$confirmReset$delegate = mutableState4;
                            this.$dirty = z;
                            this.$mode$delegate = mutableIntState;
                            this.$body$delegate = mutableState5;
                            this.$limit = soulBodyLimitCheck;
                            this.$charCount = i;
                            this.$over = z2;
                            this.$confirmTemplate$delegate = mutableState6;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope PageColumn, Composer $composer, int $changed) {
                            Function0<ComposeUiNode> function0;
                            Intrinsics.checkNotNullParameter(PageColumn, "$this$PageColumn");
                            ComposerKt.sourceInformation($composer, "C210@9484L1382,210@9417L1449,231@10879L60,232@10987L667,232@10952L702,241@11722L23,241@11667L79,242@11794L2597,242@11759L2632,283@14404L30,284@14477L21,284@14447L450,291@14910L30,292@14988L154,292@14953L189:OmegaLibraryPages.kt#ekthvz");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(707285056, $changed, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous> (OmegaLibraryPages.kt:210)");
                                }
                                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "omega_persona_header");
                                final Function0<Unit> function1 = this.$onAdvanced;
                                final OmegaSkin omegaSkin = this.$s;
                                final MutableState<String> mutableState = this.$name$delegate;
                                final MutableState<String> mutableState2 = this.$style$delegate;
                                final MutableState<String> mutableState3 = this.$lang$delegate;
                                OmegaFormKt.OmegaCard(modifierTestTag, ComposableLambdaKt.rememberComposableLambda(17674027, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaPersonaScreen.7.1.1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                        invoke(columnScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX WARN: Code duplicated, block: B:43:0x0317  */
                                    /* JADX WARN: Code duplicated, block: B:46:0x0323  */
                                    /* JADX WARN: Code duplicated, block: B:47:0x0329  */
                                    /* JADX WARN: Code duplicated, block: B:58:0x0423  */
                                    /* JADX WARN: Code duplicated, block: B:59:0x0428  */
                                    /* JADX WARN: Code duplicated, block: B:62:0x04bc  */
                                    /* JADX WARN: Code duplicated, block: B:65:0x04c8  */
                                    /* JADX WARN: Code duplicated, block: B:66:0x04ce  */
                                    /* JADX WARN: Code duplicated, block: B:77:0x0648  */
                                    /* JADX WARN: Code duplicated, block: B:80:0x0654  */
                                    /* JADX WARN: Code duplicated, block: B:81:0x065a  */
                                    /* JADX WARN: Code duplicated, block: B:92:0x06ff  */
                                    /* JADX WARN: Code duplicated, block: B:95:0x0818  */
                                    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
                                    public final void invoke(ColumnScope OmegaCard, Composer $composer2, int $changed2) {
                                        Function0<ComposeUiNode> function2;
                                        Function0<ComposeUiNode> function3;
                                        MeasurePolicy measurePolicy$iv;
                                        int compositeKeyHash$iv$iv;
                                        Function0<ComposeUiNode> constructor;
                                        Function0<ComposeUiNode> function4;
                                        Composer $this$Layout_u24lambda_u240$iv$iv;
                                        long jM5240getWhite0d7_KjU;
                                        int compositeKeyHash$iv$iv2;
                                        Function0<ComposeUiNode> constructor2;
                                        Function0<ComposeUiNode> function5;
                                        Composer $this$Layout_u24lambda_u240$iv$iv2;
                                        int compositeKeyHash$iv$iv3;
                                        Function0<ComposeUiNode> constructor3;
                                        Function0<ComposeUiNode> function6;
                                        Composer $this$Layout_u24lambda_u240$iv$iv3;
                                        String strOmegaPersonaScreen$lambda$9;
                                        Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                        ComposerKt.sourceInformation($composer2, "C211@9502L1350:OmegaLibraryPages.kt#ekthvz");
                                        if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                                            $composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(17674027, $changed2, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:211)");
                                        }
                                        Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16));
                                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                        Function0<Unit> function7 = function1;
                                        OmegaSkin omegaSkin2 = omegaSkin;
                                        MutableState<String> mutableState4 = mutableState;
                                        MutableState<String> mutableState5 = mutableState2;
                                        MutableState<String> mutableState6 = mutableState3;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                        int $changed$iv$iv = (390 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            function2 = constructor4;
                                            $composer2.createNode(function2);
                                        } else {
                                            function2 = constructor4;
                                            $composer2.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        int i2 = ((390 >> 6) & 112) | 6;
                                        RowScope $this$invoke_u24lambda_u245 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1156715520, "C212@9601L547,220@10169L29,221@10219L615:OmegaLibraryPages.kt#ekthvz");
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                        Modifier modifier$iv2 = Modifier.INSTANCE;
                                        Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                        int $changed$iv$iv2 = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                                        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            function3 = constructor5;
                                            $composer2.createNode(function3);
                                        } else {
                                            function3 = constructor5;
                                            $composer2.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                                            measurePolicy$iv = measurePolicy$iv3;
                                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                            int i4 = ((0 >> 6) & 112) | 6;
                                            BoxScope $this$invoke_u24lambda_u245_u24lambda_u242 = BoxScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 734609347, "C213@9631L66,214@9722L404:OmegaLibraryPages.kt#ekthvz");
                                            Modifier modifier$iv3 = OmegaMotionKt.pressable$default(Modifier.INSTANCE, false, false, function7, 3, null);
                                            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                                            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                                            int $changed$iv$iv3 = (0 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer2.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer2.startReusableNode();
                                            if ($composer2.getInserting()) {
                                                function4 = constructor;
                                                $composer2.createNode(function4);
                                            } else {
                                                function4 = constructor;
                                                $composer2.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                            int i6 = ((0 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -1499877597, "C213@9679L16:OmegaLibraryPages.kt#ekthvz");
                                            OmegaComponentsKt.m9139OmegaFaceKz89ssw(Dp.m7946constructorimpl(64), null, false, $composer2, 6, 6);
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            $composer2.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs($this$invoke_u24lambda_u245_u24lambda_u242.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m7946constructorimpl(22)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(11)));
                                            if (omegaSkin2.getDark()) {
                                                jM5240getWhite0d7_KjU = omegaSkin2.m9390getSurface20d7_KjU();
                                            } else {
                                                jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                                            }
                                            Modifier modifier$iv4 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, jM5240getWhite0d7_KjU, null, 2, null), Dp.m7946constructorimpl(1), omegaSkin2.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(11)));
                                            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                                            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                                            int $changed$iv$iv4 = (48 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer2.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer2.startReusableNode();
                                            if ($composer2.getInserting()) {
                                                function5 = constructor2;
                                                $composer2.createNode(function5);
                                            } else {
                                                function5 = constructor2;
                                                $composer2.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                            int i8 = ((48 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -1499496235, "C218@10062L62:OmegaLibraryPages.kt#ekthvz");
                                            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPen(), "更换头像", null, Dp.m7946constructorimpl(12), omegaSkin2.m9384getInk0d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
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
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer2, 6);
                                            Modifier modifier$iv5 = RowScope.weight$default($this$invoke_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                                            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                            int $changed$iv$iv5 = (0 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $i$f$Column = $changed$iv$iv5 << 6;
                                            int $changed$iv$iv$iv5 = ($i$f$Column & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer2.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer2.startReusableNode();
                                            if ($composer2.getInserting()) {
                                                function6 = constructor3;
                                                $composer2.createNode(function6);
                                            } else {
                                                function6 = constructor3;
                                                $composer2.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                            int i10 = ((0 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 735247575, "C222@10273L139,223@10437L29,224@10491L321:OmegaLibraryPages.kt#ekthvz");
                                            strOmegaPersonaScreen$lambda$9 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$9(mutableState4);
                                            if (StringsKt.isBlank(strOmegaPersonaScreen$lambda$9)) {
                                                strOmegaPersonaScreen$lambda$9 = OpenRouterAuth.KEY_LABEL;
                                            }
                                            TextStyle row = OmegaType.INSTANCE.getRow();
                                            TextKt.m3225Text4IGK_g(strOmegaPersonaScreen$lambda$9, (Modifier) null, omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, row.m7406copyp1EtxEg((16777183 & 1) != 0 ? row.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row.spanStyle.getFontSize() : TextUnitKt.getSp(19), (16777183 & 4) != 0 ? row.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row.platformStyle : null, (16777183 & 1048576) != 0 ? row.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row.paragraphStyle.getTextMotion() : null), $composer2, 0, 3120, 55290);
                                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                                            TextKt.m3225Text4IGK_g(OmegaLibraryPagesKt.personaSample(OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$12(mutableState5), OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$15(mutableState6)), PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), omegaSkin2.m9382getGlass0d7_KjU(), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8)), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer2, 0, 3120, 55288);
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
                                        measurePolicy$iv = measurePolicy$iv3;
                                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i11 = ($changed$iv$iv$iv2 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        int i12 = ((0 >> 6) & 112) | 6;
                                        BoxScope $this$invoke_u24lambda_u245_u24lambda_u243 = BoxScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 734609347, "C213@9631L66,214@9722L404:OmegaLibraryPages.kt#ekthvz");
                                        Modifier modifier$iv6 = OmegaMotionKt.pressable$default(Modifier.INSTANCE, false, false, function7, 3, null);
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                        Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
                                        MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                                        int $changed$iv$iv6 = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            function4 = constructor;
                                            $composer2.createNode(function4);
                                        } else {
                                            function4 = constructor;
                                            $composer2.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash6);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                                        int i14 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1499877597, "C213@9679L16:OmegaLibraryPages.kt#ekthvz");
                                        OmegaComponentsKt.m9139OmegaFaceKz89ssw(Dp.m7946constructorimpl(64), null, false, $composer2, 6, 6);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        $composer2.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        Modifier modifierClip2 = ClipKt.clip(SizeKt.m887size3ABfNKs($this$invoke_u24lambda_u245_u24lambda_u243.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m7946constructorimpl(22)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(11)));
                                        if (omegaSkin2.getDark()) {
                                            jM5240getWhite0d7_KjU = omegaSkin2.m9390getSurface20d7_KjU();
                                        } else {
                                            jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                                        }
                                        Modifier modifier$iv7 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, jM5240getWhite0d7_KjU, null, 2, null), Dp.m7946constructorimpl(1), omegaSkin2.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(11)));
                                        Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenter();
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                        MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                                        int $changed$iv$iv7 = (48 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            function5 = constructor2;
                                            $composer2.createNode(function5);
                                        } else {
                                            function5 = constructor2;
                                            $composer2.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                                        int i16 = ((48 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1499496235, "C218@10062L62:OmegaLibraryPages.kt#ekthvz");
                                        OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPen(), "更换头像", null, Dp.m7946constructorimpl(12), omegaSkin2.m9384getInk0d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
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
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer2, 6);
                                        Modifier modifier$iv8 = RowScope.weight$default($this$invoke_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                        int $changed$iv$iv8 = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $i$f$Column2 = $changed$iv$iv8 << 6;
                                        int $changed$iv$iv$iv8 = ($i$f$Column2 & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            function6 = constructor3;
                                            $composer2.createNode(function6);
                                        } else {
                                            function6 = constructor3;
                                            $composer2.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                        int i18 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 735247575, "C222@10273L139,223@10437L29,224@10491L321:OmegaLibraryPages.kt#ekthvz");
                                        strOmegaPersonaScreen$lambda$9 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$9(mutableState4);
                                        if (StringsKt.isBlank(strOmegaPersonaScreen$lambda$9)) {
                                            strOmegaPersonaScreen$lambda$9 = OpenRouterAuth.KEY_LABEL;
                                        }
                                        TextStyle row2 = OmegaType.INSTANCE.getRow();
                                        TextKt.m3225Text4IGK_g(strOmegaPersonaScreen$lambda$9, (Modifier) null, omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, row2.m7406copyp1EtxEg((16777183 & 1) != 0 ? row2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row2.spanStyle.getFontSize() : TextUnitKt.getSp(19), (16777183 & 4) != 0 ? row2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row2.platformStyle : null, (16777183 & 1048576) != 0 ? row2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row2.paragraphStyle.getTextMotion() : null), $composer2, 0, 3120, 55290);
                                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                                        TextKt.m3225Text4IGK_g(OmegaLibraryPagesKt.personaSample(OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$12(mutableState5), OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$15(mutableState6)), PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), omegaSkin2.m9382getGlass0d7_KjU(), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8)), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer2, 0, 3120, 55288);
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
                                }, $composer, 54), $composer, 54, 0);
                                OmegaFormKt.OmegaSectionTitle("身份", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(0), 0.0f, 2, null), null, null, $composer, 54, 12);
                                OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(747481428, true, new AnonymousClass2(this.$s, this.$name$delegate, this.$style$delegate, this.$lang$delegate), $composer, 54), $composer, 54, 0);
                                $composer.startReplaceGroup(-688110773);
                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                final MutableState<Boolean> mutableState4 = this.$confirmReset$delegate;
                                Object it$iv = $composer.rememberedValue();
                                if (it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState4);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                OmegaFormKt.OmegaSectionTitle("人格提示词", null, "恢复默认", (Function0) it$iv, $composer, 3462, 2);
                                OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(262536179, true, new AnonymousClass4(this.$dirty, this.$s, this.$mode$delegate, this.$body$delegate, this.$limit, this.$charCount, this.$over), $composer, 54), $composer, 54, 0);
                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                                Modifier modifier$iv$iv = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                                final MutableState<String> mutableState5 = this.$body$delegate;
                                final MutableState<String> mutableState6 = this.$style$delegate;
                                final MutableState<PersonaTemplate> mutableState7 = this.$confirmTemplate$delegate;
                                int $changed$iv = 48;
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                int $changed$iv$iv = (48 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
                                int $changed$iv2 = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                int i = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -114297640, "C:OmegaLibraryPages.kt#ekthvz");
                                $composer.startReplaceGroup(-280781158);
                                ComposerKt.sourceInformation($composer, "*286@14738L127,286@14633L232");
                                Iterable $this$forEachIndexed$iv = OmegaLibraryPagesKt.personaTemplates;
                                int $i$f$forEachIndexed = 0;
                                int i2 = 0;
                                for (Object item$iv : $this$forEachIndexed$iv) {
                                    int index$iv = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                    final PersonaTemplate t = (PersonaTemplate) item$iv;
                                    String title = i2 == 0 ? "模板：" + t.getTitle() : t.getTitle();
                                    OmegaGlyphDef plus = i2 == 0 ? OmegaIcons.INSTANCE.getPlus() : null;
                                    $composer.startReplaceGroup(-1145528783);
                                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                    boolean invalid$iv = $composer.changed(t);
                                    Object it$iv2 = $composer.rememberedValue();
                                    if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.invoke$lambda$5$lambda$4$lambda$3$lambda$2(t, mutableState5, mutableState6, mutableState7);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                        it$iv2 = value$iv2;
                                    }
                                    $composer.endReplaceGroup();
                                    OmegaFormKt.OmegaPillButton(title, null, plus, false, false, false, (Function0) it$iv2, $composer, 0, 58);
                                    i2 = index$iv;
                                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                    $i$f$forEachIndexed = $i$f$forEachIndexed;
                                    $changed$iv = $changed$iv;
                                    $changed$iv2 = $changed$iv2;
                                }
                                $composer.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                final OmegaSkin omegaSkin2 = this.$s;
                                final Function0<Unit> function2 = this.$onAdvanced;
                                OmegaFormKt.OmegaCard(modifierFillMaxWidth$default, ComposableLambdaKt.rememberComposableLambda(-222409070, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaPersonaScreen.7.1.6
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                        invoke(columnScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(ColumnScope OmegaCard, Composer $composer2, int $changed2) {
                                        Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                        ComposerKt.sourceInformation($composer2, "C293@15006L122:OmegaLibraryPages.kt#ekthvz");
                                        if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                                            $composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-222409070, $changed2, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:293)");
                                        }
                                        OmegaFormKt.m9194OmegaListRowSW7xjeo("头像与高级选项", null, "更换头像、查看 SOUL.md 原文", OmegaIcons.INSTANCE.getSettings(), Color.m5193boximpl(omegaSkin2.m9385getInk20d7_KjU()), null, null, false, false, null, function2, $composer2, 3462, 0, 994);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer, 54), $composer, 54, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }

                        /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: OmegaLibraryPages.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<String> $lang$delegate;
                            final /* synthetic */ MutableState<String> $name$delegate;
                            final /* synthetic */ OmegaSkin $s;
                            final /* synthetic */ MutableState<String> $style$delegate;

                            AnonymousClass2(OmegaSkin omegaSkin, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3) {
                                this.$s = omegaSkin;
                                this.$name$delegate = mutableState;
                                this.$style$delegate = mutableState2;
                                this.$lang$delegate = mutableState3;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope OmegaCard, Composer $composer, int $changed) {
                                Function0<ComposeUiNode> function0;
                                int langIdx;
                                Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                ComposerKt.sourceInformation($composer, "C233@11005L635:OmegaLibraryPages.kt#ekthvz");
                                if (($changed & 17) == 16 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(747481428, $changed, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:233)");
                                }
                                Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14));
                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                                OmegaSkin omegaSkin = this.$s;
                                final MutableState<String> mutableState = this.$name$delegate;
                                final MutableState<String> mutableState2 = this.$style$delegate;
                                final MutableState<String> mutableState3 = this.$lang$delegate;
                                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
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
                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i2 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -1155240943, "C234@11139L22,234@11110L75,235@11236L24,235@11206L85,236@11312L110,238@11580L41,238@11525L97:OmegaLibraryPages.kt#ekthvz");
                                String strOmegaPersonaScreen$lambda$9 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$9(mutableState);
                                $composer.startReplaceGroup(-1145644056);
                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                Object value$iv = $composer.rememberedValue();
                                if (value$iv == Composer.INSTANCE.getEmpty()) {
                                    value$iv = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.AnonymousClass2.invoke$lambda$6$lambda$1$lambda$0(mutableState, (String) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                }
                                $composer.endReplaceGroup();
                                OmegaFormKt.OmegaFilledField("名称", strOmegaPersonaScreen$lambda$9, (Function1) value$iv, null, OpenRouterAuth.KEY_LABEL, false, 0, 0, null, null, $composer, 24966, 1000);
                                String strOmegaPersonaScreen$lambda$12 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$12(mutableState2);
                                $composer.startReplaceGroup(-1145640950);
                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                Object value$iv2 = $composer.rememberedValue();
                                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                                    value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$2$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.AnonymousClass2.invoke$lambda$6$lambda$3$lambda$2(mutableState2, (String) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                }
                                $composer.endReplaceGroup();
                                OmegaFormKt.OmegaFilledField("风格", strOmegaPersonaScreen$lambda$12, (Function1) value$iv2, null, "例如：直接、幽默、少废话", false, 0, 0, null, null, $composer, 24966, 1000);
                                TextKt.m3225Text4IGK_g("回复语言", PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(2), 0.0f, 0.0f, 12, null), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 54, 0, 65528);
                                String strOmegaPersonaScreen$lambda$15 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$15(mutableState3);
                                if (Intrinsics.areEqual(strOmegaPersonaScreen$lambda$15, "zh")) {
                                    langIdx = 1;
                                } else {
                                    langIdx = Intrinsics.areEqual(strOmegaPersonaScreen$lambda$15, "en") ? 2 : 0;
                                }
                                List listListOf = CollectionsKt.listOf((Object[]) new String[]{"自动", "中文", "English"});
                                $composer.startReplaceGroup(-1145629925);
                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                Object it$iv = $composer.rememberedValue();
                                if (it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$2$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.AnonymousClass2.invoke$lambda$6$lambda$5$lambda$4(mutableState3, ((Integer) obj).intValue());
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv3);
                                    it$iv = value$iv3;
                                }
                                $composer.endReplaceGroup();
                                OmegaFormKt.m9195OmegaSegmentedPfoAEA0(listListOf, langIdx, (Function1) it$iv, null, null, 0.0f, null, $composer, 390, 120);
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
                            public static final Unit invoke$lambda$6$lambda$1$lambda$0(MutableState $name$delegate, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$10($name$delegate, StringsKt.take(it, 40));
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$6$lambda$3$lambda$2(MutableState $style$delegate, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$13($style$delegate, StringsKt.take(it, 120));
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState $lang$delegate, int it) {
                                OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$16($lang$delegate, (String) CollectionsKt.listOf((Object[]) new String[]{DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "zh", "en"}).get(it));
                                return Unit.INSTANCE;
                            }
                        }

                        /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$4, reason: invalid class name */
                        /* JADX INFO: compiled from: OmegaLibraryPages.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<String> $body$delegate;
                            final /* synthetic */ int $charCount;
                            final /* synthetic */ boolean $dirty;
                            final /* synthetic */ SoulBodyLimitCheck $limit;
                            final /* synthetic */ MutableIntState $mode$delegate;
                            final /* synthetic */ boolean $over;
                            final /* synthetic */ OmegaSkin $s;

                            AnonymousClass4(boolean z, OmegaSkin omegaSkin, MutableIntState mutableIntState, MutableState<String> mutableState, SoulBodyLimitCheck soulBodyLimitCheck, int i, boolean z2) {
                                this.$dirty = z;
                                this.$s = omegaSkin;
                                this.$mode$delegate = mutableIntState;
                                this.$body$delegate = mutableState;
                                this.$limit = soulBodyLimitCheck;
                                this.$charCount = i;
                                this.$over = z2;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope OmegaCard, Composer $composer, int $changed) {
                                Function0<ComposeUiNode> function0;
                                Function0<ComposeUiNode> function1;
                                Function0<ComposeUiNode> function2;
                                String str;
                                Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                ComposerKt.sourceInformation($composer, "C243@11812L410,248@12239L14,249@12270L1197,268@13484L14,269@13515L862:OmegaLibraryPages.kt#ekthvz");
                                if (($changed & 17) == 16 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(262536179, $changed, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:243)");
                                }
                                Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(12));
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                boolean z = this.$dirty;
                                OmegaSkin omegaSkin = this.$s;
                                final MutableIntState mutableIntState = this.$mode$delegate;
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
                                RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer, -1154438725, "C244@11967L13,244@11926L144,245@12091L27:OmegaLibraryPages.kt#ekthvz");
                                List listListOf = CollectionsKt.listOf((Object[]) new String[]{"编辑", "预览"});
                                int iOmegaPersonaScreen$lambda$27 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$27(mutableIntState);
                                $composer.startReplaceGroup(-1145617569);
                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                Object value$iv = $composer.rememberedValue();
                                if (value$iv == Composer.INSTANCE.getEmpty()) {
                                    value$iv = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(mutableIntState, ((Integer) obj).intValue());
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                }
                                $composer.endReplaceGroup();
                                OmegaFormKt.m9195OmegaSegmentedPfoAEA0(listListOf, iOmegaPersonaScreen$lambda$27, (Function1) value$iv, SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(184)), CollectionsKt.listOf((Object[]) new OmegaGlyphDef[]{OmegaIcons.INSTANCE.getPen(), OmegaIcons.INSTANCE.getEye()}), Dp.m7946constructorimpl(40), null, $composer, 224646, 64);
                                SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
                                $composer.startReplaceGroup(-1145612013);
                                ComposerKt.sourceInformation($composer, "246@12150L54");
                                if (z) {
                                    TextKt.m3225Text4IGK_g("未保存", (Modifier) null, omegaSkin.m9391getWarn0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 6, 0, 65530);
                                }
                                $composer.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                OmegaFormKt.m9192OmegaDividerkHDZbjc(0.0f, $composer, 0, 1);
                                Modifier modifier$iv2 = PaddingKt.m835padding3ABfNKs(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(220), 0.0f, 2, null), Dp.m7946constructorimpl(16));
                                final OmegaSkin omegaSkin2 = this.$s;
                                MutableIntState mutableIntState2 = this.$mode$delegate;
                                final MutableState<String> mutableState = this.$body$delegate;
                                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                int $changed$iv$iv2 = (6 << 3) & 112;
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
                                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                int i4 = ((6 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -1153984017, "C:OmegaLibraryPages.kt#ekthvz");
                                if (OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$27(mutableIntState2) == 0) {
                                    $composer.startReplaceGroup(-1153977880);
                                    ComposerKt.sourceInformation($composer, "252@12474L13,256@12832L301,251@12400L760");
                                    String strOmegaPersonaScreen$lambda$18 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$18(mutableState);
                                    TextStyle body = OmegaType.INSTANCE.getBody();
                                    TextStyle textStyleM7406copyp1EtxEg = body.m7406copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m7321getColor0d7_KjU() : omegaSkin2.m9384getInk0d7_KjU(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : TextUnitKt.getSp(15.5d), (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : TextUnitKt.getSp(24), (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
                                    SolidColor solidColor = new SolidColor(omegaSkin2.m9377getAccent0d7_KjU(), null);
                                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(200), 0.0f, 2, null), "omega_persona_editor");
                                    $composer.startReplaceGroup(-1145601345);
                                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                    Object it$iv = $composer.rememberedValue();
                                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$4$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.AnonymousClass4.invoke$lambda$5$lambda$4$lambda$3(mutableState, (String) obj);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                        it$iv = value$iv2;
                                    }
                                    $composer.endReplaceGroup();
                                    BasicTextFieldKt.BasicTextField(strOmegaPersonaScreen$lambda$18, (Function1<? super String, Unit>) it$iv, modifierTestTag, false, false, textStyleM7406copyp1EtxEg, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-427025391, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$4$2$2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function3, Composer composer, Integer num) {
                                            invoke((Function2<? super Composer, ? super Integer, Unit>) function3, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Function2<? super Composer, ? super Integer, Unit> inner, Composer $composer2, int $changed2) {
                                            Function0<ComposeUiNode> function3;
                                            Intrinsics.checkNotNullParameter(inner, "inner");
                                            ComposerKt.sourceInformation($composer2, "C257@12875L228:OmegaLibraryPages.kt#ekthvz");
                                            int $dirty = $changed2;
                                            if (($changed2 & 6) == 0) {
                                                $dirty |= $composer2.changedInstance(inner) ? 4 : 2;
                                            }
                                            if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-427025391, $dirty, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:257)");
                                                }
                                                OmegaSkin omegaSkin3 = omegaSkin2;
                                                MutableState<String> mutableState2 = mutableState;
                                                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                                Modifier modifier$iv3 = Modifier.INSTANCE;
                                                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                                                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                                                int $changed$iv$iv3 = (0 << 3) & 112;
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
                                                    function3 = constructor3;
                                                    $composer2.createNode(function3);
                                                } else {
                                                    function3 = constructor3;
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
                                                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                                int i6 = ((0 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer2, -1496661285, "C259@13062L7:OmegaLibraryPages.kt#ekthvz");
                                                $composer2.startReplaceGroup(367362556);
                                                ComposerKt.sourceInformation($composer2, "258@12937L88");
                                                if (OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$18(mutableState2).length() == 0) {
                                                    TextStyle body2 = OmegaType.INSTANCE.getBody();
                                                    long jM9385getInk20d7_KjU = omegaSkin3.m9385getInk20d7_KjU();
                                                    TextKt.m3225Text4IGK_g("写下 Omega 的性格、说话方式和底线…", (Modifier) null, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body2, $composer2, 6, 0, 65530);
                                                }
                                                $composer2.endReplaceGroup();
                                                inner.invoke($composer2, Integer.valueOf($dirty & 14));
                                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                                $composer2.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer2.skipToGroupEnd();
                                        }
                                    }, $composer, 54), $composer, 432, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16344);
                                    $composer.endReplaceGroup();
                                } else {
                                    $composer.startReplaceGroup(-1153187349);
                                    ComposerKt.sourceInformation($composer, "");
                                    if (StringsKt.isBlank(OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$18(mutableState))) {
                                        $composer.startReplaceGroup(-1153148227);
                                        ComposerKt.sourceInformation($composer, "264@13234L51");
                                        TextKt.m3225Text4IGK_g("（空）", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 6, 0, 65530);
                                        $composer.endReplaceGroup();
                                    } else {
                                        $composer.startReplaceGroup(-1145573404);
                                        ComposerKt.sourceInformation($composer, "265@13345L82");
                                        String strOmegaPersonaScreen$lambda$19 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$18(mutableState);
                                        long jM9384getInk0d7_KjU = omegaSkin2.m9384getInk0d7_KjU();
                                        TextStyle body2 = OmegaType.INSTANCE.getBody();
                                        MarkdownTextKt.m11276MarkdownTextcf5BqRc(strOmegaPersonaScreen$lambda$19, null, jM9384getInk0d7_KjU, body2.m7406copyp1EtxEg((16777183 & 1) != 0 ? body2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body2.paragraphStyle.getLineHeight() : TextUnitKt.getSp(23), (16777183 & 262144) != 0 ? body2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body2.platformStyle : null, (16777183 & 1048576) != 0 ? body2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body2.paragraphStyle.getTextMotion() : null), $composer, 0, 2);
                                        $composer.endReplaceGroup();
                                    }
                                    $composer.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                OmegaFormKt.m9192OmegaDividerkHDZbjc(0.0f, $composer, 0, 1);
                                Modifier modifier$iv3 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(10));
                                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                                OmegaSkin omegaSkin3 = this.$s;
                                SoulBodyLimitCheck soulBodyLimitCheck = this.$limit;
                                int i5 = this.$charCount;
                                boolean z2 = this.$over;
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv3 = (390 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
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
                                int i7 = ((390 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u246 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer, -1152705546, "C270@13660L62,271@13743L28,272@13792L489,280@14302L57:OmegaLibraryPages.kt#ekthvz");
                                OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getFile(), null, null, Dp.m7946constructorimpl(15), omegaSkin3.m9385getInk20d7_KjU(), false, 0L, null, false, $composer, 3126, 484);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                                if (soulBodyLimitCheck instanceof SoulBodyLimitCheck.OverLimitChinese) {
                                    str = "超出上限：" + i5 + " / " + ((SoulBodyLimitCheck.OverLimitChinese) soulBodyLimitCheck).getCap() + " 字";
                                } else if (soulBodyLimitCheck instanceof SoulBodyLimitCheck.OverLimitEnglish) {
                                    SoulBodyLimitCheck.OverLimitEnglish overLimitEnglish = (SoulBodyLimitCheck.OverLimitEnglish) soulBodyLimitCheck;
                                    str = "超出上限：" + overLimitEnglish.getWords() + " / " + overLimitEnglish.getCap() + " 词";
                                } else {
                                    str = "Markdown · " + i5 + " 字";
                                }
                                TextKt.m3225Text4IGK_g(str, RowScope.weight$default($this$invoke_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null), z2 ? omegaSkin3.m9379getBad0d7_KjU() : omegaSkin3.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65528);
                                TextKt.m3225Text4IGK_g("自动保存草稿", (Modifier) null, omegaSkin3.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 6, 0, 65530);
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
                            public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableIntState $mode$delegate, int it) {
                                OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$28($mode$delegate, it);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$5$lambda$4$lambda$3(MutableState $body$delegate, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$19($body$delegate, it);
                                return Unit.INSTANCE;
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmReset$delegate) {
                            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$34($confirmReset$delegate, true);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(PersonaTemplate $t, MutableState $body$delegate, MutableState $style$delegate, MutableState $confirmTemplate$delegate) {
                            if (StringsKt.isBlank(OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$18($body$delegate))) {
                                OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$13($style$delegate, $t.getStyle());
                                OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$19($body$delegate, $t.getBody());
                            } else {
                                OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$31($confirmTemplate$delegate, $t);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope OmegaPageScaffold, Composer $composer4, int $changed2) {
                        Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                        ComposerKt.sourceInformation($composer4, "C208@9328L5824,208@9317L5835:OmegaLibraryPages.kt#ekthvz");
                        if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1746004962, $changed2, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous> (OmegaLibraryPages.kt:208)");
                            }
                            OmegaLibraryPagesKt.PageColumn(ComposableLambdaKt.rememberComposableLambda(707285056, true, new AnonymousClass1(onAdvanced, s, name$delegate, style$delegate, lang$delegate, confirmReset$delegate, dirty2, mode$delegate, body$delegate, limit, charCount, over, confirmTemplate$delegate2), $composer4, 54), $composer4, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, 3462, 0);
                t = OmegaPersonaScreen$lambda$30(confirmTemplate$delegate2);
                $composer3.startReplaceGroup(-1903691314);
                ComposerKt.sourceInformation($composer3, "*300@15244L26,303@15408L99,304@15537L67,301@15292L29,299@15200L415");
                if (t != null) {
                    $composer3.startReplaceGroup(-764329713);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                    it$iv3 = $composer3.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        confirmTemplate$delegate = confirmTemplate$delegate2;
                        Object value$iv15 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$54$lambda$53$lambda$52(confirmTemplate$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv15);
                        it$iv3 = value$iv15;
                    } else {
                        confirmTemplate$delegate = confirmTemplate$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    confirmTemplate$delegate2 = confirmTemplate$delegate;
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv3, ComposableLambdaKt.rememberComposableLambda(-1073821389, true, new OmegaLibraryPagesKt$OmegaPersonaScreen$8$2(t, style$delegate, body$delegate, confirmTemplate$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1904475023, true, new OmegaLibraryPagesKt$OmegaPersonaScreen$8$3(confirmTemplate$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(1559838639, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$8$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C301@15294L25:OmegaLibraryPages.kt#ekthvz");
                            if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1559838639, $changed2, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous> (OmegaLibraryPages.kt:301)");
                            }
                            TextKt.m3225Text4IGK_g("套用「" + t.getTitle() + "」模板？", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer3, 54), ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9062getLambda3$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer3, 1772598, 0, 16276);
                    Unit unit2 = Unit.INSTANCE;
                    Unit unit3 = Unit.INSTANCE;
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1903677043);
                ComposerKt.sourceInformation($composer3, "309@15698L24,312@15861L124,313@16015L65,308@15654L437");
                if (OmegaPersonaScreen$lambda$33(confirmReset$delegate)) {
                    $composer3.startReplaceGroup(-1903675186);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv16 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$56$lambda$55(confirmReset$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv16);
                        it$iv2 = value$iv16;
                    }
                    $composer3.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv2, ComposableLambdaKt.rememberComposableLambda(9902957, true, new AnonymousClass10(body$delegate, confirmReset$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-2040505941, true, new AnonymousClass11(confirmReset$delegate), $composer3, 54), null, ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9065getLambda6$app_githubDebug(), ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9066getLambda7$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer3, 1772598, 0, 16276);
                }
                $composer3.endReplaceGroup();
                if (OmegaPersonaScreen$lambda$36(discardAsk$delegate2)) {
                    $composer3.startReplaceGroup(-1903660020);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        discardAsk$delegate = discardAsk$delegate2;
                        Object value$iv17 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$58$lambda$57(discardAsk$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv17);
                        it$iv = value$iv17;
                    } else {
                        discardAsk$delegate = discardAsk$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-11419676, true, new AnonymousClass13(over, scope, ctx, current, onBack, discardAsk$delegate, baseline$delegate), $composer3, 54);
                    function0 = onBack;
                    function1 = onAdvanced;
                    i = $changed;
                    $composer2 = $composer3;
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv, composableLambdaRememberComposableLambda, null, ComposableLambdaKt.rememberComposableLambda(935618210, true, new AnonymousClass14(function0, discardAsk$delegate), $composer3, 54), null, ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9056getLambda10$app_githubDebug(), ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9057getLambda11$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                } else {
                    function0 = onBack;
                    function1 = onAdvanced;
                    i = $changed;
                    $composer2 = $composer3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            Object value$iv18 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$51$lambda$50(dirty, onBack, discardAsk$delegate2);
                }
            };
            $composer3.updateRememberedValue(value$iv18);
            it$iv20 = value$iv18;
            $composer3.endReplaceGroup();
            final boolean dirty3 = dirty;
            OmegaFormKt.OmegaPageScaffold("人格", (Function0) it$iv20, ComposableLambdaKt.rememberComposableLambda(-1736890325, true, new AnonymousClass6(dirty, over, scope, ctx, current, baseline$delegate), $composer3, 54), ComposableLambdaKt.rememberComposableLambda(1746004962, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaPersonaScreen.7

                /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1, reason: invalid class name */
                /* JADX INFO: compiled from: OmegaLibraryPages.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $body$delegate;
                    final /* synthetic */ int $charCount;
                    final /* synthetic */ MutableState<Boolean> $confirmReset$delegate;
                    final /* synthetic */ MutableState<PersonaTemplate> $confirmTemplate$delegate;
                    final /* synthetic */ boolean $dirty;
                    final /* synthetic */ MutableState<String> $lang$delegate;
                    final /* synthetic */ SoulBodyLimitCheck $limit;
                    final /* synthetic */ MutableIntState $mode$delegate;
                    final /* synthetic */ MutableState<String> $name$delegate;
                    final /* synthetic */ Function0<Unit> $onAdvanced;
                    final /* synthetic */ boolean $over;
                    final /* synthetic */ OmegaSkin $s;
                    final /* synthetic */ MutableState<String> $style$delegate;

                    AnonymousClass1(Function0<Unit> function0, OmegaSkin omegaSkin, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, boolean z, MutableIntState mutableIntState, MutableState<String> mutableState5, SoulBodyLimitCheck soulBodyLimitCheck, int i, boolean z2, MutableState<PersonaTemplate> mutableState6) {
                        this.$onAdvanced = function0;
                        this.$s = omegaSkin;
                        this.$name$delegate = mutableState;
                        this.$style$delegate = mutableState2;
                        this.$lang$delegate = mutableState3;
                        this.$confirmReset$delegate = mutableState4;
                        this.$dirty = z;
                        this.$mode$delegate = mutableIntState;
                        this.$body$delegate = mutableState5;
                        this.$limit = soulBodyLimitCheck;
                        this.$charCount = i;
                        this.$over = z2;
                        this.$confirmTemplate$delegate = mutableState6;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope PageColumn, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Intrinsics.checkNotNullParameter(PageColumn, "$this$PageColumn");
                        ComposerKt.sourceInformation($composer, "C210@9484L1382,210@9417L1449,231@10879L60,232@10987L667,232@10952L702,241@11722L23,241@11667L79,242@11794L2597,242@11759L2632,283@14404L30,284@14477L21,284@14447L450,291@14910L30,292@14988L154,292@14953L189:OmegaLibraryPages.kt#ekthvz");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(707285056, $changed, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous> (OmegaLibraryPages.kt:210)");
                            }
                            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "omega_persona_header");
                            final Function0<Unit> function1 = this.$onAdvanced;
                            final OmegaSkin omegaSkin = this.$s;
                            final MutableState<String> mutableState = this.$name$delegate;
                            final MutableState<String> mutableState2 = this.$style$delegate;
                            final MutableState<String> mutableState3 = this.$lang$delegate;
                            OmegaFormKt.OmegaCard(modifierTestTag, ComposableLambdaKt.rememberComposableLambda(17674027, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaPersonaScreen.7.1.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                    invoke(columnScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Code duplicated, block: B:43:0x0317  */
                                /* JADX WARN: Code duplicated, block: B:46:0x0323  */
                                /* JADX WARN: Code duplicated, block: B:47:0x0329  */
                                /* JADX WARN: Code duplicated, block: B:58:0x0423  */
                                /* JADX WARN: Code duplicated, block: B:59:0x0428  */
                                /* JADX WARN: Code duplicated, block: B:62:0x04bc  */
                                /* JADX WARN: Code duplicated, block: B:65:0x04c8  */
                                /* JADX WARN: Code duplicated, block: B:66:0x04ce  */
                                /* JADX WARN: Code duplicated, block: B:77:0x0648  */
                                /* JADX WARN: Code duplicated, block: B:80:0x0654  */
                                /* JADX WARN: Code duplicated, block: B:81:0x065a  */
                                /* JADX WARN: Code duplicated, block: B:92:0x06ff  */
                                /* JADX WARN: Code duplicated, block: B:95:0x0818  */
                                /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
                                public final void invoke(ColumnScope OmegaCard, Composer $composer2, int $changed2) {
                                    Function0<ComposeUiNode> function2;
                                    Function0<ComposeUiNode> function3;
                                    MeasurePolicy measurePolicy$iv;
                                    int compositeKeyHash$iv$iv;
                                    Function0<ComposeUiNode> constructor;
                                    Function0<ComposeUiNode> function4;
                                    Composer $this$Layout_u24lambda_u240$iv$iv;
                                    long jM5240getWhite0d7_KjU;
                                    int compositeKeyHash$iv$iv2;
                                    Function0<ComposeUiNode> constructor2;
                                    Function0<ComposeUiNode> function5;
                                    Composer $this$Layout_u24lambda_u240$iv$iv2;
                                    int compositeKeyHash$iv$iv3;
                                    Function0<ComposeUiNode> constructor3;
                                    Function0<ComposeUiNode> function6;
                                    Composer $this$Layout_u24lambda_u240$iv$iv3;
                                    String strOmegaPersonaScreen$lambda$9;
                                    Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                    ComposerKt.sourceInformation($composer2, "C211@9502L1350:OmegaLibraryPages.kt#ekthvz");
                                    if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                                        $composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(17674027, $changed2, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:211)");
                                    }
                                    Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16));
                                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                    Function0<Unit> function7 = function1;
                                    OmegaSkin omegaSkin2 = omegaSkin;
                                    MutableState<String> mutableState4 = mutableState;
                                    MutableState<String> mutableState5 = mutableState2;
                                    MutableState<String> mutableState6 = mutableState3;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                    int $changed$iv$iv = (390 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        function2 = constructor4;
                                        $composer2.createNode(function2);
                                    } else {
                                        function2 = constructor4;
                                        $composer2.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    int i2 = ((390 >> 6) & 112) | 6;
                                    RowScope $this$invoke_u24lambda_u245 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1156715520, "C212@9601L547,220@10169L29,221@10219L615:OmegaLibraryPages.kt#ekthvz");
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    Modifier modifier$iv2 = Modifier.INSTANCE;
                                    Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                    MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                    int $changed$iv$iv2 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                                    Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        function3 = constructor5;
                                        $composer2.createNode(function3);
                                    } else {
                                        function3 = constructor5;
                                        $composer2.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                                        measurePolicy$iv = measurePolicy$iv3;
                                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i11 = ($changed$iv$iv$iv2 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        int i12 = ((0 >> 6) & 112) | 6;
                                        BoxScope $this$invoke_u24lambda_u245_u24lambda_u243 = BoxScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 734609347, "C213@9631L66,214@9722L404:OmegaLibraryPages.kt#ekthvz");
                                        Modifier modifier$iv6 = OmegaMotionKt.pressable$default(Modifier.INSTANCE, false, false, function7, 3, null);
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                        Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
                                        MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                                        int $changed$iv$iv6 = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            function4 = constructor;
                                            $composer2.createNode(function4);
                                        } else {
                                            function4 = constructor;
                                            $composer2.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash6);
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                                        int i14 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1499877597, "C213@9679L16:OmegaLibraryPages.kt#ekthvz");
                                        OmegaComponentsKt.m9139OmegaFaceKz89ssw(Dp.m7946constructorimpl(64), null, false, $composer2, 6, 6);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        $composer2.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        Modifier modifierClip2 = ClipKt.clip(SizeKt.m887size3ABfNKs($this$invoke_u24lambda_u245_u24lambda_u243.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m7946constructorimpl(22)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(11)));
                                        if (omegaSkin2.getDark()) {
                                            jM5240getWhite0d7_KjU = omegaSkin2.m9390getSurface20d7_KjU();
                                        } else {
                                            jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                                        }
                                        Modifier modifier$iv7 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, jM5240getWhite0d7_KjU, null, 2, null), Dp.m7946constructorimpl(1), omegaSkin2.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(11)));
                                        Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenter();
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                        MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                                        int $changed$iv$iv7 = (48 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            function5 = constructor2;
                                            $composer2.createNode(function5);
                                        } else {
                                            function5 = constructor2;
                                            $composer2.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                                        int i16 = ((48 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1499496235, "C218@10062L62:OmegaLibraryPages.kt#ekthvz");
                                        OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPen(), "更换头像", null, Dp.m7946constructorimpl(12), omegaSkin2.m9384getInk0d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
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
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer2, 6);
                                        Modifier modifier$iv8 = RowScope.weight$default($this$invoke_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                        int $changed$iv$iv8 = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $i$f$Column2 = $changed$iv$iv8 << 6;
                                        int $changed$iv$iv$iv8 = ($i$f$Column2 & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            function6 = constructor3;
                                            $composer2.createNode(function6);
                                        } else {
                                            function6 = constructor3;
                                            $composer2.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                        int i18 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 735247575, "C222@10273L139,223@10437L29,224@10491L321:OmegaLibraryPages.kt#ekthvz");
                                        strOmegaPersonaScreen$lambda$9 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$9(mutableState4);
                                        if (StringsKt.isBlank(strOmegaPersonaScreen$lambda$9)) {
                                            strOmegaPersonaScreen$lambda$9 = OpenRouterAuth.KEY_LABEL;
                                        }
                                        TextStyle row2 = OmegaType.INSTANCE.getRow();
                                        TextKt.m3225Text4IGK_g(strOmegaPersonaScreen$lambda$9, (Modifier) null, omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, row2.m7406copyp1EtxEg((16777183 & 1) != 0 ? row2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row2.spanStyle.getFontSize() : TextUnitKt.getSp(19), (16777183 & 4) != 0 ? row2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row2.platformStyle : null, (16777183 & 1048576) != 0 ? row2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row2.paragraphStyle.getTextMotion() : null), $composer2, 0, 3120, 55290);
                                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                                        TextKt.m3225Text4IGK_g(OmegaLibraryPagesKt.personaSample(OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$12(mutableState5), OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$15(mutableState6)), PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), omegaSkin2.m9382getGlass0d7_KjU(), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8)), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer2, 0, 3120, 55288);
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
                                    measurePolicy$iv = measurePolicy$iv3;
                                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i19 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    int i110 = ((0 >> 6) & 112) | 6;
                                    BoxScope $this$invoke_u24lambda_u245_u24lambda_u244 = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 734609347, "C213@9631L66,214@9722L404:OmegaLibraryPages.kt#ekthvz");
                                    Modifier modifier$iv9 = OmegaMotionKt.pressable$default(Modifier.INSTANCE, false, false, function7, 3, null);
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    Alignment contentAlignment$iv6 = Alignment.INSTANCE.getTopStart();
                                    MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                                    int $changed$iv$iv9 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        function4 = constructor;
                                        $composer2.createNode(function4);
                                    } else {
                                        function4 = constructor;
                                        $composer2.useNode();
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash9);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i111 = ($changed$iv$iv$iv9 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                                    int i112 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1499877597, "C213@9679L16:OmegaLibraryPages.kt#ekthvz");
                                    OmegaComponentsKt.m9139OmegaFaceKz89ssw(Dp.m7946constructorimpl(64), null, false, $composer2, 6, 6);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    Modifier modifierClip3 = ClipKt.clip(SizeKt.m887size3ABfNKs($this$invoke_u24lambda_u245_u24lambda_u244.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m7946constructorimpl(22)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(11)));
                                    if (omegaSkin2.getDark()) {
                                        jM5240getWhite0d7_KjU = omegaSkin2.m9390getSurface20d7_KjU();
                                    } else {
                                        jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                                    }
                                    Modifier modifier$iv10 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip3, jM5240getWhite0d7_KjU, null, 2, null), Dp.m7946constructorimpl(1), omegaSkin2.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(11)));
                                    Alignment contentAlignment$iv7 = Alignment.INSTANCE.getCenter();
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                                    int $changed$iv$iv10 = (48 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        function5 = constructor2;
                                        $composer2.createNode(function5);
                                    } else {
                                        function5 = constructor2;
                                        $composer2.useNode();
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i113 = ($changed$iv$iv$iv10 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                                    int i114 = ((48 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1499496235, "C218@10062L62:OmegaLibraryPages.kt#ekthvz");
                                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPen(), "更换头像", null, Dp.m7946constructorimpl(12), omegaSkin2.m9384getInk0d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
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
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer2, 6);
                                    Modifier modifier$iv11 = RowScope.weight$default($this$invoke_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv11 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
                                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $i$f$Column3 = $changed$iv$iv11 << 6;
                                    int $changed$iv$iv$iv11 = ($i$f$Column3 & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        function6 = constructor3;
                                        $composer2.createNode(function6);
                                    } else {
                                        function6 = constructor3;
                                        $composer2.useNode();
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i115 = ($changed$iv$iv$iv11 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                    int i116 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 735247575, "C222@10273L139,223@10437L29,224@10491L321:OmegaLibraryPages.kt#ekthvz");
                                    strOmegaPersonaScreen$lambda$9 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$9(mutableState4);
                                    if (StringsKt.isBlank(strOmegaPersonaScreen$lambda$9)) {
                                        strOmegaPersonaScreen$lambda$9 = OpenRouterAuth.KEY_LABEL;
                                    }
                                    TextStyle row3 = OmegaType.INSTANCE.getRow();
                                    TextKt.m3225Text4IGK_g(strOmegaPersonaScreen$lambda$9, (Modifier) null, omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, row3.m7406copyp1EtxEg((16777183 & 1) != 0 ? row3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row3.spanStyle.getFontSize() : TextUnitKt.getSp(19), (16777183 & 4) != 0 ? row3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row3.platformStyle : null, (16777183 & 1048576) != 0 ? row3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row3.paragraphStyle.getTextMotion() : null), $composer2, 0, 3120, 55290);
                                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                                    TextKt.m3225Text4IGK_g(OmegaLibraryPagesKt.personaSample(OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$12(mutableState5), OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$15(mutableState6)), PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), omegaSkin2.m9382getGlass0d7_KjU(), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8)), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer2, 0, 3120, 55288);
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
                            }, $composer, 54), $composer, 54, 0);
                            OmegaFormKt.OmegaSectionTitle("身份", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(0), 0.0f, 2, null), null, null, $composer, 54, 12);
                            OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(747481428, true, new AnonymousClass2(this.$s, this.$name$delegate, this.$style$delegate, this.$lang$delegate), $composer, 54), $composer, 54, 0);
                            $composer.startReplaceGroup(-688110773);
                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                            final MutableState mutableState4 = this.$confirmReset$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState4);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            OmegaFormKt.OmegaSectionTitle("人格提示词", null, "恢复默认", (Function0) it$iv, $composer, 3462, 2);
                            OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(262536179, true, new AnonymousClass4(this.$dirty, this.$s, this.$mode$delegate, this.$body$delegate, this.$limit, this.$charCount, this.$over), $composer, 54), $composer, 54, 0);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                            Modifier modifier$iv$iv = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                            final MutableState mutableState5 = this.$body$delegate;
                            final MutableState mutableState6 = this.$style$delegate;
                            final MutableState mutableState7 = this.$confirmTemplate$delegate;
                            int $changed$iv = 48;
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            int $changed$iv$iv = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
                            int $changed$iv2 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -114297640, "C:OmegaLibraryPages.kt#ekthvz");
                            $composer.startReplaceGroup(-280781158);
                            ComposerKt.sourceInformation($composer, "*286@14738L127,286@14633L232");
                            Iterable $this$forEachIndexed$iv = OmegaLibraryPagesKt.personaTemplates;
                            int $i$f$forEachIndexed = 0;
                            int i2 = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                final PersonaTemplate t = (PersonaTemplate) item$iv;
                                String title = i2 == 0 ? "模板：" + t.getTitle() : t.getTitle();
                                OmegaGlyphDef plus = i2 == 0 ? OmegaIcons.INSTANCE.getPlus() : null;
                                $composer.startReplaceGroup(-1145528783);
                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(t);
                                Object it$iv2 = $composer.rememberedValue();
                                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.invoke$lambda$5$lambda$4$lambda$3$lambda$2(t, mutableState5, mutableState6, mutableState7);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv2 = value$iv2;
                                }
                                $composer.endReplaceGroup();
                                OmegaFormKt.OmegaPillButton(title, null, plus, false, false, false, (Function0) it$iv2, $composer, 0, 58);
                                i2 = index$iv;
                                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                $i$f$forEachIndexed = $i$f$forEachIndexed;
                                $changed$iv = $changed$iv;
                                $changed$iv2 = $changed$iv2;
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            final OmegaSkin omegaSkin2 = this.$s;
                            final Function0<Unit> function2 = this.$onAdvanced;
                            OmegaFormKt.OmegaCard(modifierFillMaxWidth$default, ComposableLambdaKt.rememberComposableLambda(-222409070, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaPersonaScreen.7.1.6
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                    invoke(columnScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope OmegaCard, Composer $composer2, int $changed2) {
                                    Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                    ComposerKt.sourceInformation($composer2, "C293@15006L122:OmegaLibraryPages.kt#ekthvz");
                                    if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                                        $composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-222409070, $changed2, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:293)");
                                    }
                                    OmegaFormKt.m9194OmegaListRowSW7xjeo("头像与高级选项", null, "更换头像、查看 SOUL.md 原文", OmegaIcons.INSTANCE.getSettings(), Color.m5193boximpl(omegaSkin2.m9385getInk20d7_KjU()), null, null, false, false, null, function2, $composer2, 3462, 0, 994);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer, 54), $composer, 54, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: OmegaLibraryPages.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<String> $lang$delegate;
                        final /* synthetic */ MutableState<String> $name$delegate;
                        final /* synthetic */ OmegaSkin $s;
                        final /* synthetic */ MutableState<String> $style$delegate;

                        AnonymousClass2(OmegaSkin omegaSkin, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3) {
                            this.$s = omegaSkin;
                            this.$name$delegate = mutableState;
                            this.$style$delegate = mutableState2;
                            this.$lang$delegate = mutableState3;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope OmegaCard, Composer $composer, int $changed) {
                            Function0<ComposeUiNode> function0;
                            int langIdx;
                            Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                            ComposerKt.sourceInformation($composer, "C233@11005L635:OmegaLibraryPages.kt#ekthvz");
                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(747481428, $changed, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:233)");
                            }
                            Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14));
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                            OmegaSkin omegaSkin = this.$s;
                            final MutableState mutableState = this.$name$delegate;
                            final MutableState mutableState2 = this.$style$delegate;
                            final MutableState mutableState3 = this.$lang$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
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
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i2 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -1155240943, "C234@11139L22,234@11110L75,235@11236L24,235@11206L85,236@11312L110,238@11580L41,238@11525L97:OmegaLibraryPages.kt#ekthvz");
                            String strOmegaPersonaScreen$lambda$9 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$9(mutableState);
                            $composer.startReplaceGroup(-1145644056);
                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                            Object value$iv = $composer.rememberedValue();
                            if (value$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.AnonymousClass2.invoke$lambda$6$lambda$1$lambda$0(mutableState, (String) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            }
                            $composer.endReplaceGroup();
                            OmegaFormKt.OmegaFilledField("名称", strOmegaPersonaScreen$lambda$9, (Function1) value$iv, null, OpenRouterAuth.KEY_LABEL, false, 0, 0, null, null, $composer, 24966, 1000);
                            String strOmegaPersonaScreen$lambda$12 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$12(mutableState2);
                            $composer.startReplaceGroup(-1145640950);
                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                            Object value$iv2 = $composer.rememberedValue();
                            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                                value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$2$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.AnonymousClass2.invoke$lambda$6$lambda$3$lambda$2(mutableState2, (String) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                            }
                            $composer.endReplaceGroup();
                            OmegaFormKt.OmegaFilledField("风格", strOmegaPersonaScreen$lambda$12, (Function1) value$iv2, null, "例如：直接、幽默、少废话", false, 0, 0, null, null, $composer, 24966, 1000);
                            TextKt.m3225Text4IGK_g("回复语言", PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(2), 0.0f, 0.0f, 12, null), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 54, 0, 65528);
                            String strOmegaPersonaScreen$lambda$15 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$15(mutableState3);
                            if (Intrinsics.areEqual(strOmegaPersonaScreen$lambda$15, "zh")) {
                                langIdx = 1;
                            } else {
                                langIdx = Intrinsics.areEqual(strOmegaPersonaScreen$lambda$15, "en") ? 2 : 0;
                            }
                            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"自动", "中文", "English"});
                            $composer.startReplaceGroup(-1145629925);
                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$2$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.AnonymousClass2.invoke$lambda$6$lambda$5$lambda$4(mutableState3, ((Integer) obj).intValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                                it$iv = value$iv3;
                            }
                            $composer.endReplaceGroup();
                            OmegaFormKt.m9195OmegaSegmentedPfoAEA0(listListOf, langIdx, (Function1) it$iv, null, null, 0.0f, null, $composer, 390, 120);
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
                        public static final Unit invoke$lambda$6$lambda$1$lambda$0(MutableState $name$delegate, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$10($name$delegate, StringsKt.take(it, 40));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$6$lambda$3$lambda$2(MutableState $style$delegate, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$13($style$delegate, StringsKt.take(it, 120));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState $lang$delegate, int it) {
                            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$16($lang$delegate, (String) CollectionsKt.listOf((Object[]) new String[]{DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "zh", "en"}).get(it));
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$4, reason: invalid class name */
                    /* JADX INFO: compiled from: OmegaLibraryPages.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<String> $body$delegate;
                        final /* synthetic */ int $charCount;
                        final /* synthetic */ boolean $dirty;
                        final /* synthetic */ SoulBodyLimitCheck $limit;
                        final /* synthetic */ MutableIntState $mode$delegate;
                        final /* synthetic */ boolean $over;
                        final /* synthetic */ OmegaSkin $s;

                        AnonymousClass4(boolean z, OmegaSkin omegaSkin, MutableIntState mutableIntState, MutableState<String> mutableState, SoulBodyLimitCheck soulBodyLimitCheck, int i, boolean z2) {
                            this.$dirty = z;
                            this.$s = omegaSkin;
                            this.$mode$delegate = mutableIntState;
                            this.$body$delegate = mutableState;
                            this.$limit = soulBodyLimitCheck;
                            this.$charCount = i;
                            this.$over = z2;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope OmegaCard, Composer $composer, int $changed) {
                            Function0<ComposeUiNode> function0;
                            Function0<ComposeUiNode> function1;
                            Function0<ComposeUiNode> function2;
                            String str;
                            Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                            ComposerKt.sourceInformation($composer, "C243@11812L410,248@12239L14,249@12270L1197,268@13484L14,269@13515L862:OmegaLibraryPages.kt#ekthvz");
                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(262536179, $changed, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:243)");
                            }
                            Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(12));
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            boolean z = this.$dirty;
                            OmegaSkin omegaSkin = this.$s;
                            final MutableIntState mutableIntState = this.$mode$delegate;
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
                            RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -1154438725, "C244@11967L13,244@11926L144,245@12091L27:OmegaLibraryPages.kt#ekthvz");
                            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"编辑", "预览"});
                            int iOmegaPersonaScreen$lambda$27 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$27(mutableIntState);
                            $composer.startReplaceGroup(-1145617569);
                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                            Object value$iv = $composer.rememberedValue();
                            if (value$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(mutableIntState, ((Integer) obj).intValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            }
                            $composer.endReplaceGroup();
                            OmegaFormKt.m9195OmegaSegmentedPfoAEA0(listListOf, iOmegaPersonaScreen$lambda$27, (Function1) value$iv, SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(184)), CollectionsKt.listOf((Object[]) new OmegaGlyphDef[]{OmegaIcons.INSTANCE.getPen(), OmegaIcons.INSTANCE.getEye()}), Dp.m7946constructorimpl(40), null, $composer, 224646, 64);
                            SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
                            $composer.startReplaceGroup(-1145612013);
                            ComposerKt.sourceInformation($composer, "246@12150L54");
                            if (z) {
                                TextKt.m3225Text4IGK_g("未保存", (Modifier) null, omegaSkin.m9391getWarn0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 6, 0, 65530);
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            OmegaFormKt.m9192OmegaDividerkHDZbjc(0.0f, $composer, 0, 1);
                            Modifier modifier$iv2 = PaddingKt.m835padding3ABfNKs(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(220), 0.0f, 2, null), Dp.m7946constructorimpl(16));
                            final OmegaSkin omegaSkin2 = this.$s;
                            MutableIntState mutableIntState2 = this.$mode$delegate;
                            final MutableState<String> mutableState = this.$body$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv2 = (6 << 3) & 112;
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
                            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i4 = ((6 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -1153984017, "C:OmegaLibraryPages.kt#ekthvz");
                            if (OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$27(mutableIntState2) == 0) {
                                $composer.startReplaceGroup(-1153977880);
                                ComposerKt.sourceInformation($composer, "252@12474L13,256@12832L301,251@12400L760");
                                String strOmegaPersonaScreen$lambda$18 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$18(mutableState);
                                TextStyle body = OmegaType.INSTANCE.getBody();
                                TextStyle textStyleM7406copyp1EtxEg = body.m7406copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m7321getColor0d7_KjU() : omegaSkin2.m9384getInk0d7_KjU(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : TextUnitKt.getSp(15.5d), (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : TextUnitKt.getSp(24), (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
                                SolidColor solidColor = new SolidColor(omegaSkin2.m9377getAccent0d7_KjU(), null);
                                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(200), 0.0f, 2, null), "omega_persona_editor");
                                $composer.startReplaceGroup(-1145601345);
                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                Object it$iv = $composer.rememberedValue();
                                if (it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$4$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return OmegaLibraryPagesKt.AnonymousClass7.AnonymousClass1.AnonymousClass4.invoke$lambda$5$lambda$4$lambda$3(mutableState, (String) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv = value$iv2;
                                }
                                $composer.endReplaceGroup();
                                BasicTextFieldKt.BasicTextField(strOmegaPersonaScreen$lambda$18, (Function1<? super String, Unit>) it$iv, modifierTestTag, false, false, textStyleM7406copyp1EtxEg, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-427025391, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$7$1$4$2$2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function3, Composer composer, Integer num) {
                                        invoke((Function2<? super Composer, ? super Integer, Unit>) function3, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Function2<? super Composer, ? super Integer, Unit> inner, Composer $composer2, int $changed2) {
                                        Function0<ComposeUiNode> function3;
                                        Intrinsics.checkNotNullParameter(inner, "inner");
                                        ComposerKt.sourceInformation($composer2, "C257@12875L228:OmegaLibraryPages.kt#ekthvz");
                                        int $dirty = $changed2;
                                        if (($changed2 & 6) == 0) {
                                            $dirty |= $composer2.changedInstance(inner) ? 4 : 2;
                                        }
                                        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-427025391, $dirty, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:257)");
                                            }
                                            OmegaSkin omegaSkin3 = omegaSkin2;
                                            MutableState<String> mutableState2 = mutableState;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                            Modifier modifier$iv3 = Modifier.INSTANCE;
                                            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                                            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                                            int $changed$iv$iv3 = (0 << 3) & 112;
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
                                                function3 = constructor3;
                                                $composer2.createNode(function3);
                                            } else {
                                                function3 = constructor3;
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
                                            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                            int i6 = ((0 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -1496661285, "C259@13062L7:OmegaLibraryPages.kt#ekthvz");
                                            $composer2.startReplaceGroup(367362556);
                                            ComposerKt.sourceInformation($composer2, "258@12937L88");
                                            if (OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$18(mutableState2).length() == 0) {
                                                TextStyle body2 = OmegaType.INSTANCE.getBody();
                                                long jM9385getInk20d7_KjU = omegaSkin3.m9385getInk20d7_KjU();
                                                TextKt.m3225Text4IGK_g("写下 Omega 的性格、说话方式和底线…", (Modifier) null, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body2, $composer2, 6, 0, 65530);
                                            }
                                            $composer2.endReplaceGroup();
                                            inner.invoke($composer2, Integer.valueOf($dirty & 14));
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            $composer2.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer2.skipToGroupEnd();
                                    }
                                }, $composer, 54), $composer, 432, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16344);
                                $composer.endReplaceGroup();
                            } else {
                                $composer.startReplaceGroup(-1153187349);
                                ComposerKt.sourceInformation($composer, "");
                                if (StringsKt.isBlank(OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$18(mutableState))) {
                                    $composer.startReplaceGroup(-1153148227);
                                    ComposerKt.sourceInformation($composer, "264@13234L51");
                                    TextKt.m3225Text4IGK_g("（空）", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 6, 0, 65530);
                                    $composer.endReplaceGroup();
                                } else {
                                    $composer.startReplaceGroup(-1145573404);
                                    ComposerKt.sourceInformation($composer, "265@13345L82");
                                    String strOmegaPersonaScreen$lambda$19 = OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$18(mutableState);
                                    long jM9384getInk0d7_KjU = omegaSkin2.m9384getInk0d7_KjU();
                                    TextStyle body2 = OmegaType.INSTANCE.getBody();
                                    MarkdownTextKt.m11276MarkdownTextcf5BqRc(strOmegaPersonaScreen$lambda$19, null, jM9384getInk0d7_KjU, body2.m7406copyp1EtxEg((16777183 & 1) != 0 ? body2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body2.paragraphStyle.getLineHeight() : TextUnitKt.getSp(23), (16777183 & 262144) != 0 ? body2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body2.platformStyle : null, (16777183 & 1048576) != 0 ? body2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body2.paragraphStyle.getTextMotion() : null), $composer, 0, 2);
                                    $composer.endReplaceGroup();
                                }
                                $composer.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            OmegaFormKt.m9192OmegaDividerkHDZbjc(0.0f, $composer, 0, 1);
                            Modifier modifier$iv3 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(10));
                            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                            OmegaSkin omegaSkin3 = this.$s;
                            SoulBodyLimitCheck soulBodyLimitCheck = this.$limit;
                            int i5 = this.$charCount;
                            boolean z2 = this.$over;
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv3 = (390 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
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
                            int i7 = ((390 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u246 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -1152705546, "C270@13660L62,271@13743L28,272@13792L489,280@14302L57:OmegaLibraryPages.kt#ekthvz");
                            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getFile(), null, null, Dp.m7946constructorimpl(15), omegaSkin3.m9385getInk20d7_KjU(), false, 0L, null, false, $composer, 3126, 484);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                            if (soulBodyLimitCheck instanceof SoulBodyLimitCheck.OverLimitChinese) {
                                str = "超出上限：" + i5 + " / " + ((SoulBodyLimitCheck.OverLimitChinese) soulBodyLimitCheck).getCap() + " 字";
                            } else if (soulBodyLimitCheck instanceof SoulBodyLimitCheck.OverLimitEnglish) {
                                SoulBodyLimitCheck.OverLimitEnglish overLimitEnglish = (SoulBodyLimitCheck.OverLimitEnglish) soulBodyLimitCheck;
                                str = "超出上限：" + overLimitEnglish.getWords() + " / " + overLimitEnglish.getCap() + " 词";
                            } else {
                                str = "Markdown · " + i5 + " 字";
                            }
                            TextKt.m3225Text4IGK_g(str, RowScope.weight$default($this$invoke_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null), z2 ? omegaSkin3.m9379getBad0d7_KjU() : omegaSkin3.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65528);
                            TextKt.m3225Text4IGK_g("自动保存草稿", (Modifier) null, omegaSkin3.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 6, 0, 65530);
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
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableIntState $mode$delegate, int it) {
                            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$28($mode$delegate, it);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4$lambda$3(MutableState $body$delegate, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$19($body$delegate, it);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmReset$delegate) {
                        OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$34($confirmReset$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(PersonaTemplate $t, MutableState $body$delegate, MutableState $style$delegate, MutableState $confirmTemplate$delegate) {
                        if (StringsKt.isBlank(OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$18($body$delegate))) {
                            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$13($style$delegate, $t.getStyle());
                            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$19($body$delegate, $t.getBody());
                        } else {
                            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$31($confirmTemplate$delegate, $t);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope OmegaPageScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                    ComposerKt.sourceInformation($composer4, "C208@9328L5824,208@9317L5835:OmegaLibraryPages.kt#ekthvz");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1746004962, $changed2, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous> (OmegaLibraryPages.kt:208)");
                        }
                        OmegaLibraryPagesKt.PageColumn(ComposableLambdaKt.rememberComposableLambda(707285056, true, new AnonymousClass1(onAdvanced, s, name$delegate, style$delegate, lang$delegate, confirmReset$delegate, dirty3, mode$delegate, body$delegate, limit, charCount, over, confirmTemplate$delegate2), $composer4, 54), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, 3462, 0);
            t = OmegaPersonaScreen$lambda$30(confirmTemplate$delegate2);
            $composer3.startReplaceGroup(-1903691314);
            ComposerKt.sourceInformation($composer3, "*300@15244L26,303@15408L99,304@15537L67,301@15292L29,299@15200L415");
            if (t != null) {
                $composer3.startReplaceGroup(-764329713);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    confirmTemplate$delegate = confirmTemplate$delegate2;
                    Object value$iv19 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$54$lambda$53$lambda$52(confirmTemplate$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv19);
                    it$iv3 = value$iv19;
                } else {
                    confirmTemplate$delegate = confirmTemplate$delegate2;
                }
                $composer3.endReplaceGroup();
                confirmTemplate$delegate2 = confirmTemplate$delegate;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv3, ComposableLambdaKt.rememberComposableLambda(-1073821389, true, new OmegaLibraryPagesKt$OmegaPersonaScreen$8$2(t, style$delegate, body$delegate, confirmTemplate$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1904475023, true, new OmegaLibraryPagesKt$OmegaPersonaScreen$8$3(confirmTemplate$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(1559838639, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$8$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C301@15294L25:OmegaLibraryPages.kt#ekthvz");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1559838639, $changed2, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous>.<anonymous> (OmegaLibraryPages.kt:301)");
                        }
                        TextKt.m3225Text4IGK_g("套用「" + t.getTitle() + "」模板？", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer3, 54), ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9062getLambda3$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer3, 1772598, 0, 16276);
                Unit unit4 = Unit.INSTANCE;
                Unit unit5 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1903677043);
            ComposerKt.sourceInformation($composer3, "309@15698L24,312@15861L124,313@16015L65,308@15654L437");
            if (OmegaPersonaScreen$lambda$33(confirmReset$delegate)) {
                $composer3.startReplaceGroup(-1903675186);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv110 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$56$lambda$55(confirmReset$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv110);
                    it$iv2 = value$iv110;
                }
                $composer3.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv2, ComposableLambdaKt.rememberComposableLambda(9902957, true, new AnonymousClass10(body$delegate, confirmReset$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-2040505941, true, new AnonymousClass11(confirmReset$delegate), $composer3, 54), null, ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9065getLambda6$app_githubDebug(), ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9066getLambda7$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer3, 1772598, 0, 16276);
            }
            $composer3.endReplaceGroup();
            if (OmegaPersonaScreen$lambda$36(discardAsk$delegate2)) {
                $composer3.startReplaceGroup(-1903660020);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    discardAsk$delegate = discardAsk$delegate2;
                    Object value$iv111 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$58$lambda$57(discardAsk$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv111);
                    it$iv = value$iv111;
                } else {
                    discardAsk$delegate = discardAsk$delegate2;
                }
                $composer3.endReplaceGroup();
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-11419676, true, new AnonymousClass13(over, scope, ctx, current, onBack, discardAsk$delegate, baseline$delegate), $composer3, 54);
                function0 = onBack;
                function1 = onAdvanced;
                i = $changed;
                $composer2 = $composer3;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv, composableLambdaRememberComposableLambda2, null, ComposableLambdaKt.rememberComposableLambda(935618210, true, new AnonymousClass14(function0, discardAsk$delegate), $composer3, 54), null, ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9056getLambda10$app_githubDebug(), ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9057getLambda11$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            } else {
                function0 = onBack;
                function1 = onAdvanced;
                i = $changed;
                $composer2 = $composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$59(function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SoulFile OmegaPersonaScreen$lambda$6(MutableState<SoulFile> mutableState) {
        MutableState<SoulFile> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaPersonaScreen$lambda$10(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaPersonaScreen$lambda$9(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaPersonaScreen$lambda$12(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaPersonaScreen$lambda$13(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaPersonaScreen$lambda$15(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaPersonaScreen$lambda$16(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaPersonaScreen$lambda$18(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaPersonaScreen$lambda$19(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final String OmegaPersonaScreen$lambda$21(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String OmegaPersonaScreen$lambda$24(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaPersonaScreen$lambda$27(MutableIntState $mode$delegate) {
        MutableIntState $this$getValue$iv = $mode$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaPersonaScreen$lambda$28(MutableIntState $mode$delegate, int i) {
        $mode$delegate.setIntValue(i);
    }

    private static final PersonaTemplate OmegaPersonaScreen$lambda$30(MutableState<PersonaTemplate> mutableState) {
        MutableState<PersonaTemplate> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaPersonaScreen$lambda$31(MutableState<PersonaTemplate> mutableState, PersonaTemplate personaTemplate) {
        mutableState.setValue(personaTemplate);
    }

    private static final boolean OmegaPersonaScreen$lambda$33(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaPersonaScreen$lambda$34(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean OmegaPersonaScreen$lambda$36(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaPersonaScreen$lambda$37(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaPersonaScreen$lambda$39(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaPersonaScreen$lambda$40(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaPersonaScreen$save(CoroutineScope scope, Context ctx, SoulFile current, MutableState<SoulFile> mutableState) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new OmegaLibraryPagesKt$OmegaPersonaScreen$save$1(ctx, current, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPersonaScreen$lambda$49$lambda$48(MutableState $discardAsk$delegate) {
        OmegaPersonaScreen$lambda$37($discardAsk$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaLibraryPages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<SoulFile> $baseline$delegate;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ SoulFile $current;
        final /* synthetic */ boolean $dirty;
        final /* synthetic */ boolean $over;
        final /* synthetic */ CoroutineScope $scope;

        AnonymousClass6(boolean z, boolean z2, CoroutineScope coroutineScope, Context context, SoulFile soulFile, MutableState<SoulFile> mutableState) {
            this.$dirty = z;
            this.$over = z2;
            this.$scope = coroutineScope;
            this.$ctx = context;
            this.$current = soulFile;
            this.$baseline$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, Context $ctx, SoulFile $current, MutableState $baseline$delegate) {
            OmegaLibraryPagesKt.OmegaPersonaScreen$save($scope, $ctx, $current, $baseline$delegate);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OmegaPageScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
            ComposerKt.sourceInformation($composer, "C206@9287L10,206@9241L56:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1736890325, $changed, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous> (OmegaLibraryPages.kt:206)");
            }
            boolean z = this.$dirty && !this.$over;
            $composer.startReplaceGroup(-764520353);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$ctx) | $composer.changed(this.$current);
            final CoroutineScope coroutineScope = this.$scope;
            final Context context = this.$ctx;
            final SoulFile soulFile = this.$current;
            final MutableState<SoulFile> mutableState = this.$baseline$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaLibraryPagesKt.AnonymousClass6.invoke$lambda$1$lambda$0(coroutineScope, context, soulFile, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            OmegaLibraryPagesKt.BarTextAction("保存", z, (Function0) it$iv, $composer, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPersonaScreen$lambda$51$lambda$50(boolean $dirty, Function0 $onBack, MutableState $discardAsk$delegate) {
        if ($dirty) {
            OmegaPersonaScreen$lambda$37($discardAsk$delegate, true);
        } else {
            $onBack.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPersonaScreen$lambda$54$lambda$53$lambda$52(MutableState $confirmTemplate$delegate) {
        $confirmTemplate$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPersonaScreen$lambda$56$lambda$55(MutableState $confirmReset$delegate) {
        OmegaPersonaScreen$lambda$34($confirmReset$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$10, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaLibraryPages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass10 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $body$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmReset$delegate;

        AnonymousClass10(MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$body$delegate = mutableState;
            this.$confirmReset$delegate = mutableState2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $body$delegate, MutableState $confirmReset$delegate) {
            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$19($body$delegate, SoulMDParser.INSTANCE.parse(SoulStore.INSTANCE.getDEFAULT_CONTENT()).getBody());
            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$34($confirmReset$delegate, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C312@15884L83,312@15863L120:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(9902957, $changed, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous> (OmegaLibraryPages.kt:312)");
            }
            $composer.startReplaceGroup(-764309176);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            final MutableState<String> mutableState = this.$body$delegate;
            final MutableState<Boolean> mutableState2 = this.$confirmReset$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$10$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaLibraryPagesKt.AnonymousClass10.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9063getLambda4$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$11, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaLibraryPages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass11 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmReset$delegate;

        AnonymousClass11(MutableState<Boolean> mutableState) {
            this.$confirmReset$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmReset$delegate) {
            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$34($confirmReset$delegate, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C313@16038L24,313@16017L61:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2040505941, $changed, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous> (OmegaLibraryPages.kt:313)");
            }
            $composer.startReplaceGroup(-764304307);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmReset$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$11$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaLibraryPagesKt.AnonymousClass11.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9064getLambda5$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPersonaScreen$lambda$58$lambda$57(MutableState $discardAsk$delegate) {
        OmegaPersonaScreen$lambda$37($discardAsk$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$13, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaLibraryPages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass13 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<SoulFile> $baseline$delegate;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ SoulFile $current;
        final /* synthetic */ MutableState<Boolean> $discardAsk$delegate;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ boolean $over;
        final /* synthetic */ CoroutineScope $scope;

        AnonymousClass13(boolean z, CoroutineScope coroutineScope, Context context, SoulFile soulFile, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<SoulFile> mutableState2) {
            this.$over = z;
            this.$scope = coroutineScope;
            this.$ctx = context;
            this.$current = soulFile;
            this.$onBack = function0;
            this.$discardAsk$delegate = mutableState;
            this.$baseline$delegate = mutableState2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 $onBack, MutableState $discardAsk$delegate, CoroutineScope $scope, Context $ctx, SoulFile $current, MutableState $baseline$delegate) {
            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$37($discardAsk$delegate, false);
            OmegaLibraryPagesKt.OmegaPersonaScreen$save($scope, $ctx, $current, $baseline$delegate);
            $onBack.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C321@16357L40,321@16319L97:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-11419676, $changed, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous> (OmegaLibraryPages.kt:321)");
            }
            boolean z = !this.$over;
            $composer.startReplaceGroup(-764294083);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$ctx) | $composer.changed(this.$current) | $composer.changed(this.$onBack);
            final Function0<Unit> function0 = this.$onBack;
            final MutableState<Boolean> mutableState = this.$discardAsk$delegate;
            final CoroutineScope coroutineScope = this.$scope;
            final Context context = this.$ctx;
            final SoulFile soulFile = this.$current;
            final MutableState<SoulFile> mutableState2 = this.$baseline$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$13$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaLibraryPagesKt.AnonymousClass13.invoke$lambda$1$lambda$0(function0, mutableState, coroutineScope, context, soulFile, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, null, z, null, null, null, null, null, null, ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9067getLambda8$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$14, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaLibraryPages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass14 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $discardAsk$delegate;
        final /* synthetic */ Function0<Unit> $onBack;

        AnonymousClass14(Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$onBack = function0;
            this.$discardAsk$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 $onBack, MutableState $discardAsk$delegate) {
            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$37($discardAsk$delegate, false);
            $onBack.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C322@16471L32,322@16450L71:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(935618210, $changed, -1, "com.omegabot.ui.OmegaPersonaScreen.<anonymous> (OmegaLibraryPages.kt:322)");
            }
            $composer.startReplaceGroup(-764290443);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onBack);
            final Function0<Unit> function0 = this.$onBack;
            final MutableState<Boolean> mutableState = this.$discardAsk$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$14$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaLibraryPagesKt.AnonymousClass14.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9068getLambda9$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String personaSample(String style, String lang) {
        if (Intrinsics.areEqual(lang, "en")) {
            return "Sure — here's the short version: three things in this report can go.";
        }
        if (StringsKt.contains$default((CharSequence) style, (CharSequence) "温和", false, 2, (Object) null)) {
            return "别着急，我们一步步来：先把最要紧的那件事做完。";
        }
        return StringsKt.contains$default((CharSequence) style, (CharSequence) "严谨", false, 2, (Object) null) ? "我先跑一遍测试确认，再告诉你结论和依据。" : "好的，直接说重点：这份周报有三处可以删。";
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01fe  */
    public static final void OmegaSkillsScreen(final SkillRepository repo, final Function0<Unit> onBack, final Function1<? super String, Unit> onSkill, final Function0<Unit> onMarket, final Function0<Unit> onImport, Composer $composer, final int $changed) {
        Composer $composer2;
        Iterable $this$filter$iv;
        int $i$f$filter;
        boolean z;
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onSkill, "onSkill");
        Intrinsics.checkNotNullParameter(onMarket, "onMarket");
        Intrinsics.checkNotNullParameter(onImport, "onImport");
        Composer $composer3 = $composer.startRestartGroup(1821624886);
        ComposerKt.sourceInformation($composer3, "C(OmegaSkillsScreen)P(4!1,3,2)344@17121L7,345@17159L16,346@17201L73,346@17180L94,347@17292L31,348@17342L33,355@17689L46,356@17743L3482,353@17613L3612:OmegaLibraryPages.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(repo) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onSkill) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onMarket) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(onImport) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1821624886, $dirty2, -1, "com.omegabot.ui.OmegaSkillsScreen (OmegaLibraryPages.kt:343)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final OmegaSkin s = (OmegaSkin) objConsume;
            final State skills$delegate = SnapshotStateKt.collectAsState(repo.getSkills(), null, $composer3, 0, 1);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1422152391);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(repo);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new OmegaLibraryPagesKt$OmegaSkillsScreen$1$1(repo, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer3, 6);
            $composer3.startReplaceGroup(-1422149521);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState query$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1422147919);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableIntState filter$delegate = (MutableIntState) it$iv3;
            $composer3.endReplaceGroup();
            Iterable $this$filter$iv2 = OmegaSkillsScreen$lambda$60(skills$delegate);
            int $i$f$filter2 = 0;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv2) {
                SkillRepository.Skill it = (SkillRepository.Skill) element$iv$iv;
                if (OmegaSkillsScreen$lambda$66(filter$delegate) != 0) {
                    $this$filter$iv = $this$filter$iv2;
                    if ((OmegaSkillsScreen$lambda$66(filter$delegate) != 1 || !it.isEnabled()) && (OmegaSkillsScreen$lambda$66(filter$delegate) != 2 || it.isEnabled())) {
                        $i$f$filter = $i$f$filter2;
                    }
                    z = false;
                    if (z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $i$f$filter2 = $i$f$filter;
                    $this$filter$iv2 = $this$filter$iv;
                } else {
                    $this$filter$iv = $this$filter$iv2;
                }
                if (StringsKt.isBlank(OmegaSkillsScreen$lambda$63(query$delegate))) {
                    $i$f$filter = $i$f$filter2;
                } else {
                    $i$f$filter = $i$f$filter2;
                    if (!StringsKt.contains((CharSequence) it.getName(), (CharSequence) OmegaSkillsScreen$lambda$63(query$delegate), true) && !StringsKt.contains((CharSequence) it.getDescription(), (CharSequence) OmegaSkillsScreen$lambda$63(query$delegate), true)) {
                        z = false;
                    }
                    if (z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $i$f$filter2 = $i$f$filter;
                    $this$filter$iv2 = $this$filter$iv;
                }
                z = true;
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $i$f$filter2 = $i$f$filter;
                $this$filter$iv2 = $this$filter$iv;
            }
            final List shown = (List) destination$iv$iv;
            $composer2 = $composer3;
            OmegaFormKt.OmegaPageScaffold("技能", onBack, ComposableLambdaKt.rememberComposableLambda(481243077, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaSkillsScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope OmegaPageScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                    ComposerKt.sourceInformation($composer4, "C355@17691L42:OmegaLibraryPages.kt#ekthvz");
                    if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(481243077, $changed2, -1, "com.omegabot.ui.OmegaSkillsScreen.<anonymous> (OmegaLibraryPages.kt:355)");
                    }
                    OmegaLibraryPagesKt.BarIcon(OmegaIcons.INSTANCE.getPlus(), "导入技能", onImport, $composer4, 54);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(-1489446738, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaSkillsScreen.3

                /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaSkillsScreen$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: OmegaLibraryPages.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableIntState $filter$delegate;
                    final /* synthetic */ Function0<Unit> $onImport;
                    final /* synthetic */ Function0<Unit> $onMarket;
                    final /* synthetic */ Function1<String, Unit> $onSkill;
                    final /* synthetic */ MutableState<String> $query$delegate;
                    final /* synthetic */ SkillRepository $repo;
                    final /* synthetic */ OmegaSkin $s;
                    final /* synthetic */ List<SkillRepository.Skill> $shown;
                    final /* synthetic */ State<List<SkillRepository.Skill>> $skills$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(Function0<Unit> function0, Function0<Unit> function1, List<SkillRepository.Skill> list, OmegaSkin omegaSkin, MutableState<String> mutableState, MutableIntState mutableIntState, State<? extends List<SkillRepository.Skill>> state, Function1<? super String, Unit> function2, SkillRepository skillRepository) {
                        this.$onImport = function0;
                        this.$onMarket = function1;
                        this.$shown = list;
                        this.$s = omegaSkin;
                        this.$query$delegate = mutableState;
                        this.$filter$delegate = mutableIntState;
                        this.$skills$delegate = state;
                        this.$onSkill = function2;
                        this.$repo = skillRepository;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $query$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$64($query$delegate, it);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope PageColumn, Composer $composer, int $changed) {
                        int count$iv;
                        int count$iv2;
                        Intrinsics.checkNotNullParameter(PageColumn, "$this$PageColumn");
                        ComposerKt.sourceInformation($composer, "C358@17802L14,358@17778L47,359@17838L30,361@17949L15,360@17881L207,402@20750L62,403@20860L349,403@20825L384:OmegaLibraryPages.kt#ekthvz");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-560027760, $changed, -1, "com.omegabot.ui.OmegaSkillsScreen.<anonymous>.<anonymous> (OmegaLibraryPages.kt:358)");
                        }
                        String strOmegaSkillsScreen$lambda$63 = OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$63(this.$query$delegate);
                        $composer.startReplaceGroup(-1375402596);
                        ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                        final MutableState<String> mutableState = this.$query$delegate;
                        Object it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaSkillsScreen$3$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OmegaLibraryPagesKt.C13783.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        OmegaLibraryPagesKt.OmegaSearchField(strOmegaSkillsScreen$lambda$63, (Function1) it$iv, "搜索技能", null, $composer, 432, 8);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                        List listListOf = CollectionsKt.listOf((Object[]) new String[]{PluginCategories.ALL, "已启用", "已停用"});
                        int iOmegaSkillsScreen$lambda$66 = OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$66(this.$filter$delegate);
                        $composer.startReplaceGroup(-1375397891);
                        ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                        final MutableIntState mutableIntState = this.$filter$delegate;
                        Object it$iv2 = $composer.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaSkillsScreen$3$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OmegaLibraryPagesKt.C13783.AnonymousClass1.invoke$lambda$3$lambda$2(mutableIntState, ((Integer) obj).intValue());
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        Function1 function1 = (Function1) it$iv2;
                        $composer.endReplaceGroup();
                        Integer[] numArr = new Integer[3];
                        numArr[0] = Integer.valueOf(OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$60(this.$skills$delegate).size());
                        Iterable $this$count$iv = OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$60(this.$skills$delegate);
                        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                            count$iv = 0;
                        } else {
                            count$iv = 0;
                            for (Object element$iv : $this$count$iv) {
                                SkillRepository.Skill it = (SkillRepository.Skill) element$iv;
                                if (it.isEnabled() && (count$iv = count$iv + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        numArr[1] = Integer.valueOf(count$iv);
                        Iterable $this$count$iv2 = OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$60(this.$skills$delegate);
                        if (($this$count$iv2 instanceof Collection) && ((Collection) $this$count$iv2).isEmpty()) {
                            count$iv2 = 0;
                        } else {
                            count$iv2 = 0;
                            for (Object element$iv2 : $this$count$iv2) {
                                SkillRepository.Skill it2 = (SkillRepository.Skill) element$iv2;
                                if (!it2.isEnabled() && (count$iv2 = count$iv2 + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        numArr[2] = Integer.valueOf(count$iv2);
                        OmegaFormKt.m9195OmegaSegmentedPfoAEA0(listListOf, iOmegaSkillsScreen$lambda$66, function1, null, null, 0.0f, CollectionsKt.listOf((Object[]) numArr), $composer, 390, 56);
                        if (OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$60(this.$skills$delegate).isEmpty()) {
                            $composer.startReplaceGroup(312521830);
                            ComposerKt.sourceInformation($composer, "365@18141L30,366@18188L287");
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                            OmegaFormKt.OmegaRichEmpty(OmegaIcons.INSTANCE.getWand(), "还没有技能", "技能是一份 SKILL.md：专门的指令和工作流。启用后 Omega 会在需要时读取它。", null, "导入技能", this.$onImport, "去市场看看", OmegaIcons.INSTANCE.getGlobe(), this.$onMarket, $composer, 14180790, 8);
                            $composer.endReplaceGroup();
                        } else {
                            $composer.startReplaceGroup(312949010);
                            ComposerKt.sourceInformation($composer, "372@18513L117,397@20470L253");
                            OmegaFormKt.OmegaSectionTitle(OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$66(this.$filter$delegate) == 0 ? "已安装" : OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$66(this.$filter$delegate) == 1 ? "已启用" : "已停用", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(0), 0.0f, 2, null), null, null, $composer, 48, 12);
                            if (this.$shown.isEmpty()) {
                                $composer.startReplaceGroup(313056611);
                                ComposerKt.sourceInformation($composer, "374@18690L137");
                                TextKt.m3225Text4IGK_g(!StringsKt.isBlank(OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$63(this.$query$delegate)) ? "没有匹配「" + OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$63(this.$query$delegate) + "」的技能" : "这里还没有技能", PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), this.$s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer, 48, 0, 65528);
                                $composer.endReplaceGroup();
                            } else {
                                $composer.startReplaceGroup(-1375367440);
                                ComposerKt.sourceInformation($composer, "375@18915L1538,375@18851L1602");
                                OmegaFormKt.OmegaCard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "omega_skills_list"), ComposableLambdaKt.rememberComposableLambda(1582338573, true, new AnonymousClass5(this.$shown, this.$onSkill, this.$repo, this.$s), $composer, 54), $composer, 54, 0);
                                $composer.endReplaceGroup();
                            }
                            TextStyle caption = OmegaType.INSTANCE.getCaption();
                            TextKt.m3225Text4IGK_g("技能通过专门的指令和工作流扩展 Omega，启用后会载入系统提示词。", PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(10)), this.$s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : TextUnitKt.getSp(13), (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : TextUnitKt.getSp(19), (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer, 54, 0, 65528);
                            $composer.endReplaceGroup();
                        }
                        OmegaFormKt.OmegaSectionTitle("获取更多", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(0), 0.0f, 2, null), null, null, $composer, 54, 12);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        final Function0<Unit> function0 = this.$onMarket;
                        final Function0<Unit> function2 = this.$onImport;
                        OmegaFormKt.OmegaCard(modifierFillMaxWidth$default, ComposableLambdaKt.rememberComposableLambda(-1571469115, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaSkillsScreen.3.1.6
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope OmegaCard, Composer $composer2, int $changed2) {
                                Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                ComposerKt.sourceInformation($composer2, "C404@20878L118,405@21013L27,406@21057L138:OmegaLibraryPages.kt#ekthvz");
                                if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1571469115, $changed2, -1, "com.omegabot.ui.OmegaSkillsScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:404)");
                                    }
                                    OmegaFormKt.m9194OmegaListRowSW7xjeo("技能市场", null, "浏览社区技能并一键安装", OmegaIcons.INSTANCE.getGlobe(), Color.m5193boximpl(ColorKt.Color(4280472558L)), null, null, false, false, null, function0, $composer2, 28038, 0, 994);
                                    OmegaFormKt.m9192OmegaDividerkHDZbjc(Dp.m7946constructorimpl(74), $composer2, 6, 0);
                                    OmegaFormKt.m9194OmegaListRowSW7xjeo("从 GitHub、文件或文本导入", null, "SKILL.md 或 zip 包", OmegaIcons.INSTANCE.getDownload(), Color.m5193boximpl(ColorKt.Color(4289170426L)), null, null, false, false, null, function2, $composer2, 28038, 0, 994);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer2.skipToGroupEnd();
                            }
                        }, $composer, 54), $composer, 54, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(MutableIntState $filter$delegate, int it) {
                        OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$67($filter$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaSkillsScreen$3$1$5, reason: invalid class name */
                    /* JADX INFO: compiled from: OmegaLibraryPages.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Function1<String, Unit> $onSkill;
                        final /* synthetic */ SkillRepository $repo;
                        final /* synthetic */ OmegaSkin $s;
                        final /* synthetic */ List<SkillRepository.Skill> $shown;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass5(List<SkillRepository.Skill> list, Function1<? super String, Unit> function1, SkillRepository skillRepository, OmegaSkin omegaSkin) {
                            this.$shown = list;
                            this.$onSkill = function1;
                            this.$repo = skillRepository;
                            this.$s = omegaSkin;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope OmegaCard, Composer $composer, int $changed) {
                            Function0<ComposeUiNode> function0;
                            Function0<ComposeUiNode> function1;
                            Function0<ComposeUiNode> function2;
                            Composer composer = $composer;
                            Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                            ComposerKt.sourceInformation(composer, "C*380@19217L18,379@19150L1263:OmegaLibraryPages.kt#ekthvz");
                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1582338573, $changed, -1, "com.omegabot.ui.OmegaSkillsScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:376)");
                            }
                            Iterable $this$forEachIndexed$iv = this.$shown;
                            final Function1<String, Unit> function3 = this.$onSkill;
                            SkillRepository skillRepository = this.$repo;
                            OmegaSkin omegaSkin = this.$s;
                            int $i$f$forEachIndexed = 0;
                            int index$iv = 0;
                            Iterator it = $this$forEachIndexed$iv.iterator();
                            while (it.hasNext()) {
                                Object item$iv = it.next();
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final SkillRepository.Skill sk = (SkillRepository.Skill) item$iv;
                                composer.startReplaceGroup(-1543710829);
                                ComposerKt.sourceInformation(composer, "377@19004L27");
                                if (index$iv > 0) {
                                    OmegaFormKt.m9192OmegaDividerkHDZbjc(Dp.m7946constructorimpl(74), composer, 6, 0);
                                }
                                $composer.endReplaceGroup();
                                boolean bundled = sk.getImportSource() == SkillRepository.ImportSource.BUNDLED;
                                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                composer.startReplaceGroup(-1451382274);
                                ComposerKt.sourceInformation(composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                boolean invalid$iv = composer.changed(function3) | composer.changed(sk);
                                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaSkillsScreen$3$1$5$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return OmegaLibraryPagesKt.C13783.AnonymousClass1.AnonymousClass5.invoke$lambda$7$lambda$1$lambda$0(function3, sk);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                Function1<String, Unit> function4 = function3;
                                Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(modifierFillMaxWidth$default, false, false, (Function0) it$iv, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(14));
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                int i = ((384 >> 3) & 14) | ((384 >> 3) & 112);
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, composer, i);
                                int $changed$iv$iv = (384 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                                Iterator it2 = it;
                                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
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
                                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int i3 = ((384 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u247_u24lambda_u246 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer, 723064940, "C383@19415L54,384@19498L29,385@19556L687,392@20272L29,393@20356L30,393@20330L57:OmegaLibraryPages.kt#ekthvz");
                                OmegaFormKt.m9193OmegaIconTilezpKGrMw(OmegaLibraryPagesKt.skillGlyph(sk.getName()), OmegaLibraryPagesKt.skillTint(sk.getName()), null, 0.0f, 0.0f, $composer, 0, 28);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                                Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null);
                                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $i$f$Column);
                                int $changed$iv$iv2 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                final SkillRepository skillRepository2 = skillRepository;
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
                                ComposerKt.sourceInformationMarkerStart($composer, -1048296506, "C386@19618L368:OmegaLibraryPages.kt#ekthvz");
                                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Modifier modifier$iv$iv = Modifier.INSTANCE;
                                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                int $changed$iv$iv3 = (384 << 3) & 112;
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
                                int i7 = ((384 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u247_u24lambda_u246_u24lambda_u243_u24lambda_u242 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer, 794440422, "C387@19708L145:OmegaLibraryPages.kt#ekthvz");
                                TextKt.m3225Text4IGK_g(sk.getName(), $this$invoke_u24lambda_u247_u24lambda_u246_u24lambda_u243_u24lambda_u242.weight(Modifier.INSTANCE, 1.0f, false), omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer, 0, 3120, 55288);
                                $composer.startReplaceGroup(-1359840569);
                                ComposerKt.sourceInformation($composer, "388@19905L28,388@19935L15");
                                if (bundled) {
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                                    OmegaLibraryPagesKt.m9221TagRPmYEkk("内置", omegaSkin.m9387getOk0d7_KjU(), $composer, 6);
                                }
                                $composer.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.startReplaceGroup(1490217068);
                                ComposerKt.sourceInformation($composer, "390@20052L161");
                                if (!StringsKt.isBlank(sk.getDescription())) {
                                    String strPlain = OmegaLibraryPagesKt.plain(sk.getDescription());
                                    TextStyle caption = OmegaType.INSTANCE.getCaption();
                                    TextKt.m3225Text4IGK_g(strPlain, (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : TextUnitKt.getSp(13), (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : TextUnitKt.getSp(18), (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer, 0, 3120, 55290);
                                }
                                $composer.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                                boolean zIsEnabled = sk.isEnabled();
                                $composer.startReplaceGroup(-392288151);
                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                boolean invalid$iv2 = $composer.changedInstance(skillRepository2) | $composer.changed(sk);
                                Object it$iv2 = $composer.rememberedValue();
                                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaSkillsScreen$3$1$5$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return OmegaLibraryPagesKt.C13783.AnonymousClass1.AnonymousClass5.invoke$lambda$7$lambda$6$lambda$5$lambda$4(skillRepository2, sk, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv2 = value$iv2;
                                }
                                $composer.endReplaceGroup();
                                OmegaFormKt.OmegaSwitch(zIsEnabled, (Function1) it$iv2, null, false, $composer, 0, 12);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                composer = $composer;
                                skillRepository = skillRepository2;
                                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                function3 = function4;
                                index$iv = index$iv2;
                                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                it = it2;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$1$lambda$0(Function1 $onSkill, SkillRepository.Skill $sk) {
                            $onSkill.invoke($sk.getId());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4(SkillRepository $repo, SkillRepository.Skill $sk, boolean it) {
                            $repo.setEnabled($sk.getId(), it);
                            return Unit.INSTANCE;
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope OmegaPageScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                    ComposerKt.sourceInformation($composer4, "C357@17764L3455,357@17753L3466:OmegaLibraryPages.kt#ekthvz");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1489446738, $changed2, -1, "com.omegabot.ui.OmegaSkillsScreen.<anonymous> (OmegaLibraryPages.kt:357)");
                        }
                        OmegaLibraryPagesKt.PageColumn(ComposableLambdaKt.rememberComposableLambda(-560027760, true, new AnonymousClass1(onImport, onMarket, shown, s, query$delegate, filter$delegate, skills$delegate, onSkill, repo), $composer4, 54), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, ($dirty2 & 112) | 3462, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaLibraryPagesKt.OmegaSkillsScreen$lambda$69(repo, onBack, onSkill, onMarket, onImport, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SkillRepository.Skill> OmegaSkillsScreen$lambda$60(State<? extends List<SkillRepository.Skill>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaSkillsScreen$lambda$63(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaSkillsScreen$lambda$64(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaSkillsScreen$lambda$66(MutableIntState $filter$delegate) {
        MutableIntState $this$getValue$iv = $filter$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaSkillsScreen$lambda$67(MutableIntState $filter$delegate, int i) {
        $filter$delegate.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String plain(String md) {
        return StringsKt.trim((CharSequence) new Regex("\\s+").replace(new Regex("[*_`#>]+").replace(md, ""), StringUtils.SPACE)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaGlyphDef skillGlyph(String name) {
        String n = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(n, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) n, (CharSequence) "pdf", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) n, (CharSequence) "doc", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) n, (CharSequence) "file", false, 2, (Object) null)) {
            return OmegaIcons.INSTANCE.getFile();
        }
        if (StringsKt.contains$default((CharSequence) n, (CharSequence) WebToolKt.WEB, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) n, (CharSequence) "search", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) n, (CharSequence) "browse", false, 2, (Object) null)) {
            return OmegaIcons.INSTANCE.getGlobe();
        }
        if (StringsKt.contains$default((CharSequence) n, (CharSequence) "code", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) n, (CharSequence) "review", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) n, (CharSequence) "git", false, 2, (Object) null)) {
            return OmegaIcons.INSTANCE.getCode();
        }
        if (StringsKt.contains$default((CharSequence) n, (CharSequence) "calendar", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) n, (CharSequence) "schedule", false, 2, (Object) null)) {
            return OmegaIcons.INSTANCE.getCalendar();
        }
        if (StringsKt.contains$default((CharSequence) n, (CharSequence) ModuleCapability.MAIL, false, 2, (Object) null)) {
            return OmegaIcons.INSTANCE.getMail();
        }
        if (StringsKt.contains$default((CharSequence) n, (CharSequence) "translat", false, 2, (Object) null)) {
            return OmegaIcons.INSTANCE.getLanguages();
        }
        if (StringsKt.contains$default((CharSequence) n, (CharSequence) Verifier.IMAGE, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) n, (CharSequence) "photo", false, 2, (Object) null)) {
            return OmegaIcons.INSTANCE.getImage();
        }
        if (StringsKt.contains$default((CharSequence) n, (CharSequence) "creator", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) n, (CharSequence) KnowledgeIndex.SKILL, false, 2, (Object) null)) {
            return OmegaIcons.INSTANCE.getWand();
        }
        return OmegaIcons.INSTANCE.getPuzzle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long skillTint(String name) {
        return skillTints.get((name.hashCode() & Integer.MAX_VALUE) % skillTints.size()).m5213unboximpl();
    }

    public static final void OmegaSearchField(final String value, final Function1<? super String, Unit> onChange, final String placeholder, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        long jM5201copywmQWz5c;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Composer $composer3 = $composer.startRestartGroup(2009082190);
        ComposerKt.sourceInformation($composer3, "C(OmegaSearchField)P(3,1,2)434@22361L7,436@22427L914:OmegaLibraryPages.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(value) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onChange) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(placeholder) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            $composer2 = $composer3;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2009082190, $dirty2, -1, "com.omegabot.ui.OmegaSearchField (OmegaLibraryPages.kt:433)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final OmegaSkin s = (OmegaSkin) objConsume;
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM());
            Modifier modifierClip = ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Dp.m7946constructorimpl(50)), shape);
            if (s.getDark()) {
                jM5201copywmQWz5c = s.m9390getSurface20d7_KjU();
            } else {
                long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.04f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f);
            }
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, jM5201copywmQWz5c, null, 2, null);
            float fM7946constructorimpl = Dp.m7946constructorimpl((float) 0.6d);
            long jM9381getEdge0d7_KjU = s.m9381getEdge0d7_KjU();
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default, fM7946constructorimpl, Color.m5201copywmQWz5c(jM9381getEdge0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9381getEdge0d7_KjU) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9381getEdge0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9381getEdge0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9381getEdge0d7_KjU) : 0.0f), shape), Dp.m7946constructorimpl(14), 0.0f, 2, null);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$OmegaSearchField_u24lambda_u2472 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1234861902, "C441@22725L64,442@22798L29,446@23056L128,443@22836L359:OmegaLibraryPages.kt#ekthvz");
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getSearch(), null, null, Dp.m7946constructorimpl(18), s.m9385getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
            TextStyle body = OmegaType.INSTANCE.getBody();
            modifier3 = modifier4;
            $composer2 = $composer3;
            BasicTextFieldKt.BasicTextField(value, onChange, RowScope.weight$default($this$OmegaSearchField_u24lambda_u2472, Modifier.INSTANCE, 1.0f, false, 2, null), false, false, body.m7406copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m7321getColor0d7_KjU() : s.m9384getInk0d7_KjU(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) new SolidColor(s.m9377getAccent0d7_KjU(), null), (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1787921395, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaSearchField$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function2, Composer composer, Integer num) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) function2, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:35:0x0151  */
                /* JADX WARN: Code duplicated, block: B:36:0x0153  */
                /* JADX WARN: Code duplicated, block: B:38:0x0156  */
                /* JADX WARN: Code duplicated, block: B:39:0x01af  */
                /* JADX WARN: Code duplicated, block: B:42:0x01e5  */
                /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
                public final void invoke(Function2<? super Composer, ? super Integer, Unit> inner, Composer $composer4, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    boolean z;
                    Composer $composer5;
                    Intrinsics.checkNotNullParameter(inner, "inner");
                    ComposerKt.sourceInformation($composer4, "C446@23067L115:OmegaLibraryPages.kt#ekthvz");
                    int $dirty3 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty3 |= $composer4.changedInstance(inner) ? 4 : 2;
                    }
                    if (($dirty3 & 19) == 18 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1787921395, $dirty3, -1, "com.omegabot.ui.OmegaSearchField.<anonymous>.<anonymous> (OmegaLibraryPages.kt:446)");
                    }
                    String str = value;
                    OmegaSkin omegaSkin = s;
                    String str2 = placeholder;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier modifier$iv2 = Modifier.INSTANCE;
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        $composer4.createNode(constructor2);
                    } else {
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        function0 = constructor2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i6 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -91310197, "C446@23173L7:OmegaLibraryPages.kt#ekthvz");
                        $composer4.startReplaceGroup(-1804060817);
                        ComposerKt.sourceInformation($composer4, "446@23094L77");
                        if (str.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            TextStyle body2 = OmegaType.INSTANCE.getBody();
                            long jM9385getInk20d7_KjU = omegaSkin.m9385getInk20d7_KjU();
                            $composer5 = $composer4;
                            TextKt.m3225Text4IGK_g(str2, (Modifier) null, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU) : 0.75f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body2, $composer5, 0, 0, 65530);
                        } else {
                            $composer5 = $composer4;
                        }
                        $composer5.endReplaceGroup();
                        inner.invoke($composer5, Integer.valueOf($dirty3 & 14));
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    function0 = constructor2;
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    int i8 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -91310197, "C446@23173L7:OmegaLibraryPages.kt#ekthvz");
                    $composer4.startReplaceGroup(-1804060817);
                    ComposerKt.sourceInformation($composer4, "446@23094L77");
                    if (str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        TextStyle body3 = OmegaType.INSTANCE.getBody();
                        long jM9385getInk20d7_KjU2 = omegaSkin.m9385getInk20d7_KjU();
                        $composer5 = $composer4;
                        TextKt.m3225Text4IGK_g(str2, (Modifier) null, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU2) : 0.75f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU2) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body3, $composer5, 0, 0, 65530);
                    } else {
                        $composer5 = $composer4;
                    }
                    $composer5.endReplaceGroup();
                    inner.invoke($composer5, Integer.valueOf($dirty3 & 14));
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), $composer3, ($dirty2 & 14) | 100663296 | ($dirty2 & 112), ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16088);
            $composer3.startReplaceGroup(-39819406);
            ComposerKt.sourceInformation($composer3, "448@23318L16,448@23228L107");
            if (value.length() > 0) {
                OmegaGlyphDef x = OmegaIcons.INSTANCE.getX();
                long jM9385getInk20d7_KjU = s.m9385getInk20d7_KjU();
                float fM7946constructorimpl2 = Dp.m7946constructorimpl(18);
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer3.startReplaceGroup(-39815873);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                boolean invalid$iv = ($dirty2 & 112) == 32;
                Object it$iv = $composer3.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaLibraryPagesKt.OmegaSearchField$lambda$72$lambda$71$lambda$70(onChange);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(x, "清除", OmegaMotionKt.pressable$default(companion, false, false, (Function0) it$iv, 3, null), fM7946constructorimpl2, jM9385getInk20d7_KjU, false, 0L, null, false, $composer3, 3126, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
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
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaLibraryPagesKt.OmegaSearchField$lambda$73(value, onChange, placeholder, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSearchField$lambda$72$lambda$71$lambda$70(Function1 $onChange) {
        $onChange.invoke("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x038a  */
    /* JADX WARN: Code duplicated, block: B:105:0x038d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0515 A[LOOP:11: B:145:0x04e8->B:156:0x0515, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x051d A[EDGE_INSN: B:217:0x051d->B:158:0x051d BREAK  A[LOOP:11: B:145:0x04e8->B:156:0x0515], SYNTHETIC] */
    public static final MemoryStats loadMemoryStats(Context ctx) {
        Collection destination$iv$iv;
        Object objM13175constructorimpl;
        int i;
        int $i$f$firstOrNull;
        Iterator it;
        String str;
        Object element$iv;
        String name;
        int $i$f$firstOrNull2;
        boolean z;
        boolean z2;
        Object objM13175constructorimpl2;
        Regex bullet;
        String str2;
        boolean z3;
        String str3;
        List<String> groupValues;
        String str4;
        String string;
        List<String> groupValues2;
        String str5;
        String str6 = "";
        File dir = new File(ctx.getFilesDir(), "minis-global/memory");
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles != null) {
            Collection destination$iv$iv2 = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    destination$iv$iv2.add(file);
                }
            }
            destination$iv$iv = (List) destination$iv$iv2;
        } else {
            destination$iv$iv = CollectionsKt.emptyList();
        }
        Collection files = destination$iv$iv;
        File global = new File(dir, "GLOBAL.md");
        File soul = new File(dir, "SOUL.md");
        Regex dateRe = new Regex("^(\\d{4}-\\d{2}-\\d{2})\\.md$");
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : files) {
            String name2 = ((File) element$iv$iv).getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            if (dateRe.matches(name2)) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv3;
        List listSortedWith = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$loadMemoryStats$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it2 = (File) t2;
                File it3 = (File) t;
                return ComparisonsKt.compareValues(it2.getName(), it3.getName());
            }
        });
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        int i2 = 6;
        List labels = CollectionsKt.listOf((Object[]) new String[]{"日", "一", "二", "三", "四", "五", "六"});
        Iterable $this$map$iv = RangesKt.downTo(6, 0);
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it2 = $this$map$iv.iterator();
        while (true) {
            long length = 0;
            if (!it2.hasNext()) {
                break;
            }
            int item$iv$iv = ((IntIterator) it2).nextInt();
            Calendar $this$loadMemoryStats_u24lambda_u2478_u24lambda_u2477 = Calendar.getInstance();
            Regex dateRe2 = dateRe;
            $this$loadMemoryStats_u24lambda_u2478_u24lambda_u2477.add(i2, -item$iv$iv);
            SimpleDateFormat fmt2 = fmt;
            File f = new File(dir, fmt.format($this$loadMemoryStats_u24lambda_u2478_u24lambda_u2477.getTime()) + ".md");
            Object obj = labels.get($this$loadMemoryStats_u24lambda_u2478_u24lambda_u2477.get(7) - 1);
            if (f.isFile()) {
                length = f.length();
            }
            destination$iv$iv4.add(TuplesKt.to(obj, Long.valueOf(length)));
            dateRe = dateRe2;
            fmt = fmt2;
            i2 = 6;
        }
        List week = (List) destination$iv$iv4;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(global.isFile() ? FilesKt.readText$default(global, null, 1, null) : "");
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
                String it3 = (String) element$iv;
                if (StringsKt.isBlank(it3)) {
                    $i$f$firstOrNull2 = $i$f$firstOrNull;
                    str = null;
                    z = false;
                } else {
                    $i$f$firstOrNull2 = $i$f$firstOrNull;
                    str = null;
                    z = false;
                    if (!StringsKt.startsWith$default(it3, "#", false, 2, (Object) null)) {
                        z2 = true;
                    }
                    if (z2) {
                        break;
                    }
                    $i$f$firstOrNull = $i$f$firstOrNull2;
                }
                z2 = z;
                if (z2) {
                    break;
                    break;
                }
                $i$f$firstOrNull = $i$f$firstOrNull2;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = "";
        }
        String globalText = (String) objM13175constructorimpl;
        Regex bullet2 = new Regex("^\\s*[-*]\\s+(.+)$");
        List recent = new ArrayList();
        Iterable $this$mapNotNull$iv = StringsKt.lines(globalText);
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            File dir2 = dir;
            List labels2 = labels;
            MatchResult matchResultFind$default = Regex.find$default(bullet2, (String) element$iv$iv$iv, 0, 2, null);
            String string2 = (matchResultFind$default == null || (groupValues2 = matchResultFind$default.getGroupValues()) == null || (str5 = groupValues2.get(1)) == null) ? null : StringsKt.trim((CharSequence) str5).toString();
            if (string2 != null) {
                destination$iv$iv5.add(string2);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            dir = dir2;
            labels = labels2;
        }
        Iterable $this$filter$iv = (List) destination$iv$iv5;
        int $i$f$filter = 0;
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            Iterable $this$filter$iv2 = $this$filter$iv;
            int $i$f$filter2 = $i$f$filter;
            if (((String) element$iv$iv2).length() > 2) {
                destination$iv$iv6.add(element$iv$iv2);
            }
            $this$filter$iv = $this$filter$iv2;
            $i$f$filter = $i$f$filter2;
        }
        Iterable $this$forEach$iv = CollectionsKt.takeLast((List) destination$iv$iv6, 2);
        int $i$f$forEach = 0;
        for (Iterator it4 = $this$forEach$iv.iterator(); it4.hasNext(); it4 = it4) {
            Object element$iv2 = it4.next();
            recent.add(new Triple((String) element$iv2, "", true));
            $this$forEach$iv = $this$forEach$iv;
            $i$f$forEach = $i$f$forEach;
        }
        Iterator it5 = CollectionsKt.take(listSortedWith, 3).iterator();
        while (it5.hasNext()) {
            File f2 = (File) it5.next();
            if (recent.size() >= 6) {
                break;
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.checkNotNull(f2);
                objM13175constructorimpl2 = Result.m13175constructorimpl(FilesKt.readLines$default(f2, null, 1, null));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = listEmptyList;
            }
            Iterable $this$mapNotNull$iv3 = (Iterable) objM13175constructorimpl2;
            int $i$f$mapNotNull = 0;
            Collection destination$iv$iv7 = new ArrayList();
            for (Object element$iv$iv$iv2 : $this$mapNotNull$iv3) {
                String it6 = (String) element$iv$iv$iv2;
                Iterable $this$mapNotNull$iv4 = $this$mapNotNull$iv3;
                String str7 = str6;
                Iterator it7 = it5;
                int $i$f$mapNotNull2 = $i$f$mapNotNull;
                MatchResult matchResultFind$default2 = Regex.find$default(bullet2, it6, 0, 2, null);
                if (matchResultFind$default2 == null || (groupValues = matchResultFind$default2.getGroupValues()) == null || (str4 = groupValues.get(1)) == null || (string = StringsKt.trim((CharSequence) str4).toString()) == null) {
                    String t = StringsKt.trim((CharSequence) it6).toString();
                    if (t.length() > 0) {
                        bullet = bullet2;
                        if (StringsKt.startsWith$default(t, "#", false, 2, (Object) null)) {
                            str2 = t;
                        } else {
                            str2 = t;
                            z3 = StringsKt.startsWith$default(t, "---", false, 2, (Object) null) ? false : true;
                            if (z3) {
                                str3 = str2;
                            } else {
                                str3 = null;
                            }
                        }
                    } else {
                        bullet = bullet2;
                        str2 = t;
                    }
                    if (z3) {
                        str3 = str2;
                    } else {
                        str3 = null;
                    }
                } else {
                    str3 = string;
                    bullet = bullet2;
                }
                if (str3 != null) {
                    destination$iv$iv7.add(str3);
                }
                $this$mapNotNull$iv3 = $this$mapNotNull$iv4;
                str6 = str7;
                it5 = it7;
                $i$f$mapNotNull = $i$f$mapNotNull2;
                bullet2 = bullet;
            }
            String str8 = str6;
            Iterator it8 = it5;
            Regex bullet3 = bullet2;
            Iterable $this$filter$iv3 = (List) destination$iv$iv7;
            int $i$f$filter3 = 0;
            Collection destination$iv$iv8 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                Iterable $this$filter$iv4 = $this$filter$iv3;
                int $i$f$filter4 = $i$f$filter3;
                if (((String) element$iv$iv3).length() > 2) {
                    destination$iv$iv8.add(element$iv$iv3);
                }
                $this$filter$iv3 = $this$filter$iv4;
                $i$f$filter3 = $i$f$filter4;
            }
            List lines = (List) destination$iv$iv8;
            Iterable $this$forEach$iv2 = CollectionsKt.reversed(CollectionsKt.takeLast(lines, 6 - recent.size()));
            int $i$f$forEach2 = 0;
            for (Iterator it9 = $this$forEach$iv2.iterator(); it9.hasNext(); it9 = it9) {
                Object element$iv3 = it9.next();
                Iterable $this$forEach$iv3 = $this$forEach$iv2;
                String strTake = StringsKt.take((String) element$iv3, 80);
                int $i$f$forEach3 = $i$f$forEach2;
                String name3 = f2.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                recent.add(new Triple(strTake, relDay(StringsKt.removeSuffix(name3, (CharSequence) ".md")), false));
                lines = lines;
                $this$forEach$iv2 = $this$forEach$iv3;
                $i$f$forEach2 = $i$f$forEach3;
                f2 = f2;
            }
            str6 = str8;
            it5 = it8;
            bullet2 = bullet3;
        }
        Iterable $this$count$iv = CollectionsKt.listOf((Object[]) new File[]{global, soul});
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            i = 0;
        } else {
            int count$iv = 0;
            for (Object element$iv4 : $this$count$iv) {
                if (((File) element$iv4).isFile() && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = count$iv;
        }
        int size = listSortedWith.size();
        Iterator it10 = files.iterator();
        long length2 = 0;
        while (it10.hasNext()) {
            length2 += ((File) it10.next()).length();
        }
        Iterable $this$firstOrNull$iv = StringsKt.lines(globalText);
        $i$f$firstOrNull = 0;
        it = $this$firstOrNull$iv.iterator();
        String str9 = (String) element$iv;
        String string3 = str9 != null ? StringsKt.trim((CharSequence) str9).toString() : str;
        String str10 = string3 == null ? str6 : string3;
        long length3 = global.isFile() ? global.length() : 0L;
        long length4 = soul.isFile() ? soul.length() : 0L;
        long jLastModified = soul.isFile() ? soul.lastModified() : 0L;
        File file2 = (File) CollectionsKt.firstOrNull(listSortedWith);
        return new MemoryStats(i, size, length2, week, str10, length3, length4, jLastModified, (file2 == null || (name = file2.getName()) == null) ? str : StringsKt.removeSuffix(name, (CharSequence) ".md"), recent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String relDay(String ymd) {
        Object objM13175constructorimpl;
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        String today = fmt.format(new Date());
        String y = fmt.format(new Date(System.currentTimeMillis() - 86400000));
        if (Intrinsics.areEqual(ymd, today)) {
            return "今天";
        }
        if (Intrinsics.areEqual(ymd, y)) {
            return "昨天";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            String strSubstring = ymd.substring(5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            objM13175constructorimpl = Result.m13175constructorimpl(StringsKt.replace$default(strSubstring, "-", " 月 ", false, 4, (Object) null) + " 日");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = ymd;
        }
        return (String) objM13175constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fmtBytes(long b) {
        if (b < 1024) {
            return b + " B";
        }
        if (b >= 1048576) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf((b / 1024.0d) / 1024.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.US, "%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(b / 1024.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static final void OmegaMemoryScreen(final MemoryRepository repo, final Function0<Unit> onBack, final Function0<Unit> onEditGlobal, final Function0<Unit> onPersona, final Function0<Unit> onAllFiles, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onEditGlobal, "onEditGlobal");
        Intrinsics.checkNotNullParameter(onPersona, "onPersona");
        Intrinsics.checkNotNullParameter(onAllFiles, "onAllFiles");
        Composer $composer3 = $composer.startRestartGroup(-723120648);
        ComposerKt.sourceInformation($composer3, "C(OmegaMemoryScreen)P(4,1,2,3)528@26836L7,529@26871L7,530@26896L47,531@26964L67,532@27057L92,532@27036L113,533@27213L50,533@27265L5252,533@27154L5363:OmegaLibraryPages.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onEditGlobal) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onPersona) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(onAllFiles) ? 16384 : 8192;
        }
        if (($dirty & 9361) != 9360 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-723120648, $dirty, -1, "com.omegabot.ui.OmegaMemoryScreen (OmegaLibraryPages.kt:527)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final OmegaSkin s = (OmegaSkin) objConsume2;
            $composer3.startReplaceGroup(-641501506);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv = mutableStateMutableStateOf$default;
            }
            final MutableState stats$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-641499310);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(MemoryGlobalPrefs.INSTANCE.isGlobalEnabled(ctx)), null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            final MutableState globalOn$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-641496309);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(ctx);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new OmegaLibraryPagesKt$OmegaMemoryScreen$1$1(ctx, stats$delegate, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer3, 6);
            $composer2 = $composer3;
            OmegaFormKt.OmegaPageScaffold("记忆", onBack, ComposableLambdaKt.rememberComposableLambda(674716233, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaMemoryScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope OmegaPageScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                    ComposerKt.sourceInformation($composer4, "C533@27215L46:OmegaLibraryPages.kt#ekthvz");
                    if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(674716233, $changed2, -1, "com.omegabot.ui.OmegaMemoryScreen.<anonymous> (OmegaLibraryPages.kt:533)");
                    }
                    OmegaLibraryPagesKt.BarIcon(OmegaIcons.INSTANCE.getMore(), "全部记忆文件", onAllFiles, $composer4, 54);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(-287125888, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaMemoryScreen.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope OmegaPageScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                    ComposerKt.sourceInformation($composer4, "C534@27286L5225,534@27275L5236:OmegaLibraryPages.kt#ekthvz");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-287125888, $changed2, -1, "com.omegabot.ui.OmegaMemoryScreen.<anonymous> (OmegaLibraryPages.kt:534)");
                        }
                        final Function0<Unit> function0 = onEditGlobal;
                        final MutableState<MemoryStats> mutableState = stats$delegate;
                        final OmegaSkin omegaSkin = s;
                        final Context context = ctx;
                        final MutableState<Boolean> mutableState2 = globalOn$delegate;
                        final Function0<Unit> function1 = onPersona;
                        final Function0<Unit> function2 = onAllFiles;
                        OmegaLibraryPagesKt.PageColumn(ComposableLambdaKt.rememberComposableLambda(-1539908642, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaMemoryScreen.3.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope PageColumn, Composer $composer5, int $changed3) {
                                Intrinsics.checkNotNullParameter(PageColumn, "$this$PageColumn");
                                ComposerKt.sourceInformation($composer5, "C536@27392L1697,536@27327L1762,557@29102L60,558@29210L654,558@29175L689,569@29877L60,570@29985L1260,570@29950L1295,590@31258L63:OmegaLibraryPages.kt#ekthvz");
                                if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1539908642, $changed3, -1, "com.omegabot.ui.OmegaMemoryScreen.<anonymous>.<anonymous> (OmegaLibraryPages.kt:535)");
                                    }
                                    final MemoryStats st = OmegaLibraryPagesKt.OmegaMemoryScreen$lambda$93(mutableState);
                                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "omega_memory_stats");
                                    final OmegaSkin omegaSkin2 = omegaSkin;
                                    OmegaFormKt.OmegaCard(modifierTestTag, ComposableLambdaKt.rememberComposableLambda(1465147721, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaMemoryScreen.3.1.1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                            invoke(columnScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(ColumnScope OmegaCard, Composer $composer6, int $changed4) {
                                            String string;
                                            String string2;
                                            String strFmtBytes;
                                            List week;
                                            Long l;
                                            Function0<ComposeUiNode> function3;
                                            Function0<ComposeUiNode> function4;
                                            Brush brushM5159verticalGradient8A3gB4$default;
                                            Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                            ComposerKt.sourceInformation($composer6, "C537@27410L370,542@27797L114,545@28062L653,553@28732L343:OmegaLibraryPages.kt#ekthvz");
                                            if (($changed4 & 17) == 16 && $composer6.getSkipping()) {
                                                $composer6.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1465147721, $changed4, -1, "com.omegabot.ui.OmegaMemoryScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:537)");
                                            }
                                            Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(18), 0.0f, Dp.m7946constructorimpl(6), 5, null);
                                            MemoryStats it = st;
                                            ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer6, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                            int $changed$iv$iv = (6 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                            CompositionLocalMap localMap$iv$iv = $composer6.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer6, modifier$iv);
                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer6.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer6.startReusableNode();
                                            if ($composer6.getInserting()) {
                                                $composer6.createNode(constructor);
                                            } else {
                                                $composer6.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer6);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i = ($changed$iv$iv$iv >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            int i2 = ((6 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer6, 93621455, "C538@27497L71,539@27589L72,540@27682L80:OmegaLibraryPages.kt#ekthvz");
                                            if (it == null || (string = Integer.valueOf(it.getCoreFiles()).toString()) == null) {
                                                string = "–";
                                            }
                                            OmegaLibraryPagesKt.StatCell(string, "记忆文件", RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), $composer6, 48);
                                            if (it == null || (string2 = Integer.valueOf(it.getDailyCount()).toString()) == null) {
                                                string2 = "–";
                                            }
                                            OmegaLibraryPagesKt.StatCell(string2, "每日日志", RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), $composer6, 48);
                                            if (it == null || (strFmtBytes = OmegaLibraryPagesKt.fmtBytes(it.getTotalBytes())) == null) {
                                                strFmtBytes = "–";
                                            }
                                            OmegaLibraryPagesKt.StatCell(strFmtBytes, "总大小", RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), $composer6, 48);
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            $composer6.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            TextKt.m3225Text4IGK_g("近 7 天写入", PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(18), Dp.m7946constructorimpl(8), 0.0f, 0.0f, 12, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer6, 54, 0, 65528);
                                            MemoryStats memoryStats = st;
                                            if (memoryStats == null || (week = memoryStats.getWeek()) == null) {
                                                week = CollectionsKt.emptyList();
                                            }
                                            Iterator<T> it2 = week.iterator();
                                            if (it2.hasNext()) {
                                                Long lValueOf = Long.valueOf(((Number) ((Pair) it2.next()).getSecond()).longValue());
                                                loop2: while (true) {
                                                    l = lValueOf;
                                                    do {
                                                        if (!it2.hasNext()) {
                                                            break loop2;
                                                        } else {
                                                            lValueOf = Long.valueOf(((Number) ((Pair) it2.next()).getSecond()).longValue());
                                                        }
                                                    } while (l.compareTo(lValueOf) >= 0);
                                                }
                                            } else {
                                                l = null;
                                            }
                                            Long l2 = l;
                                            long max = RangesKt.coerceAtLeast(l2 != null ? l2.longValue() : 0L, 1L);
                                            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(96)), Dp.m7946constructorimpl(18), Dp.m7946constructorimpl(10));
                                            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                                            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getBottom();
                                            OmegaSkin omegaSkin3 = omegaSkin2;
                                            int $changed$iv = 438;
                                            ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                            int $changed$iv$iv2 = (438 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                            CompositionLocalMap localMap$iv$iv2 = $composer6.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer6, modifier$iv2);
                                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer6.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer6.startReusableNode();
                                            if ($composer6.getInserting()) {
                                                function3 = constructor2;
                                                $composer6.createNode(function3);
                                            } else {
                                                function3 = constructor2;
                                                $composer6.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer6);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                            int i4 = 0;
                                            ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            int i5 = ((438 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u244 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer6, 94386566, "C:OmegaLibraryPages.kt#ekthvz");
                                            $composer6.startReplaceGroup(1249970872);
                                            ComposerKt.sourceInformation($composer6, "*548@28425L250");
                                            List $this$forEach$iv = week;
                                            for (Object element$iv : $this$forEach$iv) {
                                                List week2 = week;
                                                Iterable $this$forEach$iv2 = $this$forEach$iv;
                                                long v = ((Number) ((Pair) element$iv).component2()).longValue();
                                                float frac = v <= 0 ? 0.06f : RangesKt.coerceAtMost(((v / max) * 0.82f) + 0.18f, 1.0f);
                                                long max2 = max;
                                                Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxHeight(RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null), frac), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)));
                                                if (v <= 0) {
                                                    brushM5159verticalGradient8A3gB4$default = new SolidColor(omegaSkin3.m9382getGlass0d7_KjU(), null);
                                                } else {
                                                    Brush.Companion companion = Brush.INSTANCE;
                                                    long jM9377getAccent0d7_KjU = omegaSkin3.m9377getAccent0d7_KjU();
                                                    brushM5159verticalGradient8A3gB4$default = Brush.Companion.m5159verticalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(omegaSkin3.m9377getAccent0d7_KjU()), Color.m5193boximpl(Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU) : 0.0f))}), 0.0f, 0.0f, 0, 14, (Object) null);
                                                }
                                                BoxKt.Box(BackgroundKt.background$default(modifierClip, brushM5159verticalGradient8A3gB4$default, null, 0.0f, 6, null), $composer6, 0);
                                                max = max2;
                                                week = week2;
                                                $this$forEach$iv = $this$forEach$iv2;
                                                i4 = i4;
                                                $changed$iv = $changed$iv;
                                            }
                                            List week3 = week;
                                            $composer6.endReplaceGroup();
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            $composer6.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            Modifier modifier$iv3 = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(18), 0.0f, Dp.m7946constructorimpl(18), Dp.m7946constructorimpl(14), 2, null);
                                            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                                            OmegaSkin omegaSkin4 = omegaSkin2;
                                            ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
                                            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer6, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                            int $changed$iv$iv3 = (54 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                            CompositionLocalMap localMap$iv$iv3 = $composer6.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer6, modifier$iv3);
                                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer6.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer6.startReusableNode();
                                            if ($composer6.getInserting()) {
                                                function4 = constructor3;
                                                $composer6.createNode(function4);
                                            } else {
                                                function4 = constructor3;
                                                $composer6.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer6);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            int i7 = ((54 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u246 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer6, 94997390, "C:OmegaLibraryPages.kt#ekthvz");
                                            $composer6.startReplaceGroup(1249990576);
                                            ComposerKt.sourceInformation($composer6, "*554@28912L143");
                                            for (Object element$iv2 : week3) {
                                                String d = (String) ((Pair) element$iv2).component1();
                                                TextKt.m3225Text4IGK_g(d, RowScope.weight$default($this$invoke_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin4.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer6, 0, 0, 65016);
                                            }
                                            $composer6.endReplaceGroup();
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            $composer6.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer5, 54), $composer5, 54, 0);
                                    OmegaFormKt.OmegaSectionTitle("默认", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(0), 0.0f, 2, null), null, null, $composer5, 54, 12);
                                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-104842510, true, new AnonymousClass2(context, omegaSkin, mutableState2), $composer5, 54), $composer5, 54, 0);
                                    OmegaFormKt.OmegaSectionTitle("文件", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(0), 0.0f, 2, null), null, null, $composer5, 54, 12);
                                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    final OmegaSkin omegaSkin3 = omegaSkin;
                                    final Function0<Unit> function3 = function0;
                                    final Function0<Unit> function4 = function1;
                                    final Function0<Unit> function5 = function2;
                                    OmegaFormKt.OmegaCard(modifierFillMaxWidth$default, ComposableLambdaKt.rememberComposableLambda(668199441, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaMemoryScreen.3.1.3
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                            invoke(columnScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX WARN: Code duplicated, block: B:31:0x0068  */
                                        /* JADX WARN: Code duplicated, block: B:52:0x0146  */
                                        /* JADX WARN: Code duplicated, block: B:64:0x01c6  */
                                        public final void invoke(ColumnScope OmegaCard, Composer $composer6, int $changed4) {
                                            boolean z;
                                            String str;
                                            String str2;
                                            String str3;
                                            Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                            ComposerKt.sourceInformation($composer6, "C572@30099L348,577@30464L27,578@30508L352,583@30877L27,584@30921L310:OmegaLibraryPages.kt#ekthvz");
                                            if (($changed4 & 17) == 16 && $composer6.getSkipping()) {
                                                $composer6.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(668199441, $changed4, -1, "com.omegabot.ui.OmegaMemoryScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:571)");
                                            }
                                            MemoryStats memoryStats = st;
                                            if ((memoryStats != null ? memoryStats.getGlobalBytes() : 0L) == 0) {
                                                z = true;
                                            } else {
                                                MemoryStats memoryStats2 = st;
                                                String globalPreview = memoryStats2 != null ? memoryStats2.getGlobalPreview() : null;
                                                if (globalPreview == null || StringsKt.isBlank(globalPreview)) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                            }
                                            boolean gEmpty = z;
                                            if (gEmpty) {
                                                str = "Agent 的持久指令 · 空";
                                            } else {
                                                MemoryStats memoryStats3 = st;
                                                Intrinsics.checkNotNull(memoryStats3);
                                                str = OmegaLibraryPagesKt.fmtBytes(memoryStats3.getGlobalBytes()) + ScheduledTaskDetailModel.CARD_SEPARATOR + st.getGlobalPreview();
                                            }
                                            OmegaFormKt.m9194OmegaListRowSW7xjeo("GLOBAL.md", null, str, OmegaIcons.INSTANCE.getBrain(), Color.m5193boximpl(ColorKt.Color(4289170426L)), gEmpty ? "写点什么" : null, Color.m5193boximpl(omegaSkin3.m9377getAccent0d7_KjU()), false, false, null, function3, $composer6, 27654, 0, 898);
                                            OmegaFormKt.m9192OmegaDividerkHDZbjc(Dp.m7946constructorimpl(74), $composer6, 6, 0);
                                            MemoryStats it = st;
                                            if (it == null) {
                                                str2 = "人格设定";
                                            } else {
                                                if (!(it.getSoulBytes() > 0)) {
                                                    it = null;
                                                }
                                                if (it != null) {
                                                    str2 = OmegaLibraryPagesKt.fmtBytes(it.getSoulBytes()) + ScheduledTaskDetailModel.CARD_SEPARATOR + new SimpleDateFormat("M 月 d 日 HH:mm", Locale.CHINA).format(new Date(it.getSoulModified()));
                                                    if (str2 == null) {
                                                        str2 = "人格设定";
                                                    }
                                                } else {
                                                    str2 = "人格设定";
                                                }
                                            }
                                            OmegaFormKt.m9194OmegaListRowSW7xjeo("SOUL.md", null, str2, OmegaIcons.INSTANCE.getSparkles(), Color.m5193boximpl(ColorKt.Color(4280472558L)), null, null, false, false, null, function4, $composer6, 27654, 0, 994);
                                            OmegaFormKt.m9192OmegaDividerkHDZbjc(Dp.m7946constructorimpl(74), $composer6, 6, 0);
                                            MemoryStats it2 = st;
                                            if (it2 == null) {
                                                str3 = ToolTextTail.ELLIPSIS;
                                            } else {
                                                if (it2.getDailyCount() == 0) {
                                                    str3 = "还没有日志";
                                                } else {
                                                    int dailyCount = it2.getDailyCount();
                                                    String d = it2.getLastDaily();
                                                    str3 = dailyCount + " 天 · 最近：" + (d != null ? OmegaLibraryPagesKt.relDay(d) : null);
                                                }
                                                if (str3 == null) {
                                                    str3 = ToolTextTail.ELLIPSIS;
                                                }
                                            }
                                            OmegaFormKt.m9194OmegaListRowSW7xjeo("每日日志", null, str3, OmegaIcons.INSTANCE.getCalendar(), Color.m5193boximpl(ColorKt.Color(4294946848L)), null, null, false, false, null, function5, $composer6, 27654, 0, 994);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer5, 54), $composer5, 54, 0);
                                    OmegaFormKt.OmegaSectionTitle("最近记住的", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(0), 0.0f, 2, null), null, null, $composer5, 54, 12);
                                    List<Triple<String, String, Boolean>> recent = st != null ? st.getRecent() : null;
                                    if (recent == null) {
                                        recent = CollectionsKt.emptyList();
                                    }
                                    final List<Triple<String, String, Boolean>> list = recent;
                                    if (list.isEmpty()) {
                                        $composer5.startReplaceGroup(-1734066541);
                                        ComposerKt.sourceInformation($composer5, "593@31420L226");
                                        OmegaFormKt.OmegaRichEmpty(OmegaIcons.INSTANCE.getBrain(), "还没有记住什么", "对 Omega 说「记住：……」，或在 GLOBAL.md 里写下长期偏好，这里会显示最近的几条。", null, "写 GLOBAL.md", function0, null, null, null, $composer5, 25014, 456);
                                        $composer5.endReplaceGroup();
                                    } else {
                                        $composer5.startReplaceGroup(1468092048);
                                        ComposerKt.sourceInformation($composer5, "598@31701L800,598@31666L835");
                                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        final OmegaSkin omegaSkin4 = omegaSkin;
                                        OmegaFormKt.OmegaCard(modifierFillMaxWidth$default2, ComposableLambdaKt.rememberComposableLambda(321527589, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaMemoryScreen.3.1.4
                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                                invoke(columnScope, composer, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX WARN: Code duplicated, block: B:38:0x0254  */
                                            /* JADX WARN: Code duplicated, block: B:41:0x0260  */
                                            /* JADX WARN: Code duplicated, block: B:42:0x0266  */
                                            /* JADX WARN: Code duplicated, block: B:53:0x034d  */
                                            /* JADX WARN: Code duplicated, block: B:54:0x0350  */
                                            /* JADX WARN: Code duplicated, block: B:56:0x0354  */
                                            /* JADX WARN: Code duplicated, block: B:57:0x038a  */
                                            /* JADX WARN: Code duplicated, block: B:60:0x03bc  */
                                            /* JADX WARN: Code duplicated, block: B:61:0x03bf  */
                                            /* JADX WARN: Code duplicated, block: B:63:0x03c3  */
                                            /* JADX WARN: Code duplicated, block: B:64:0x03c8  */
                                            public final void invoke(ColumnScope OmegaCard, Composer $composer6, int $changed4) {
                                                float f;
                                                int i;
                                                Function0<ComposeUiNode> function6;
                                                int index$iv;
                                                int compositeKeyHash$iv$iv;
                                                Function0<ComposeUiNode> constructor;
                                                Function0<ComposeUiNode> function7;
                                                Composer $this$Layout_u24lambda_u240$iv$iv;
                                                boolean z;
                                                int i2;
                                                String str;
                                                long jM9385getInk20d7_KjU;
                                                Composer composer = $composer6;
                                                Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                                ComposerKt.sourceInformation(composer, "C*601@31843L626:OmegaLibraryPages.kt#ekthvz");
                                                if (($changed4 & 17) != 16 || !$composer6.getSkipping()) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(321527589, $changed4, -1, "com.omegabot.ui.OmegaMemoryScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:599)");
                                                    }
                                                    Iterable $this$forEachIndexed$iv = list;
                                                    OmegaSkin omegaSkin5 = omegaSkin4;
                                                    int $i$f$forEachIndexed = 0;
                                                    int index$iv2 = 0;
                                                    Iterator it = $this$forEachIndexed$iv.iterator();
                                                    while (it.hasNext()) {
                                                        Object item$iv = it.next();
                                                        int index$iv3 = index$iv2 + 1;
                                                        if (index$iv2 < 0) {
                                                            CollectionsKt.throwIndexOverflow();
                                                        }
                                                        Triple triple = (Triple) item$iv;
                                                        String text = (String) triple.component1();
                                                        String whenStr = (String) triple.component2();
                                                        boolean fromGlobal = ((Boolean) triple.component3()).booleanValue();
                                                        composer.startReplaceGroup(1023046213);
                                                        ComposerKt.sourceInformation(composer, "600@31808L14");
                                                        if (index$iv2 > 0) {
                                                            f = 0.0f;
                                                            i = 1;
                                                            OmegaFormKt.m9192OmegaDividerkHDZbjc(0.0f, composer, 0, 1);
                                                        } else {
                                                            f = 0.0f;
                                                            i = 1;
                                                        }
                                                        $composer6.endReplaceGroup();
                                                        Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                                        Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
                                                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                                        ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                                        int $changed$iv$iv = (390 << 3) & 112;
                                                        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                                                        CompositionLocalMap localMap$iv$iv = $composer6.getCurrentCompositionLocalMap();
                                                        int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(composer, modifier$iv);
                                                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                                        Iterator it2 = it;
                                                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                                        ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                        if (!($composer6.getApplier() instanceof Applier)) {
                                                            ComposablesKt.invalidApplier();
                                                        }
                                                        $composer6.startReusableNode();
                                                        if ($composer6.getInserting()) {
                                                            function6 = constructor2;
                                                            composer.createNode(function6);
                                                        } else {
                                                            function6 = constructor2;
                                                            $composer6.useNode();
                                                        }
                                                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer6);
                                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                                            index$iv = index$iv3;
                                                        } else {
                                                            index$iv = index$iv3;
                                                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                            }
                                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                                            int i3 = ($changed$iv$iv$iv >> 6) & 14;
                                                            ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                            int i4 = ((390 >> 6) & 112) | 6;
                                                            RowScope $this$invoke_u24lambda_u242_u24lambda_u241 = RowScopeInstance.INSTANCE;
                                                            ComposerKt.sourceInformationMarkerStart($composer6, -1569418158, "C602@31992L299,606@32316L29,607@32370L77:OmegaLibraryPages.kt#ekthvz");
                                                            Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u242_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null);
                                                            ComposerKt.sourceInformationMarkerStart($composer6, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer6, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                                            int $changed$iv$iv2 = (0 << 3) & 112;
                                                            ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                                            CompositionLocalMap localMap$iv$iv2 = $composer6.getCurrentCompositionLocalMap();
                                                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer6, modifier$iv2);
                                                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                                                            }
                                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                                            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                                                            ComposerKt.sourceInformationMarkerStart($composer6, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                            int i6 = ((0 >> 6) & 112) | 6;
                                                            ComposerKt.sourceInformationMarkerStart($composer6, 1175303395, "C603@32050L104:OmegaLibraryPages.kt#ekthvz");
                                                            TextKt.m3225Text4IGK_g(OmegaLibraryPagesKt.plain(text), (Modifier) null, omegaSkin5.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer6, 0, 3120, 55290);
                                                            $composer6.startReplaceGroup(-654819525);
                                                            ComposerKt.sourceInformation($composer6, "604@32209L56");
                                                            if (whenStr.length() > 0) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            if (z) {
                                                                i2 = 0;
                                                                TextKt.m3225Text4IGK_g(whenStr, (Modifier) null, omegaSkin5.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer6, 0, 0, 65530);
                                                            } else {
                                                                i2 = 0;
                                                            }
                                                            $composer6.endReplaceGroup();
                                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                                            $composer6.endNode();
                                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer6, 6);
                                                            if (fromGlobal) {
                                                                str = "GLOBAL";
                                                            } else {
                                                                str = "日志";
                                                            }
                                                            if (fromGlobal) {
                                                                jM9385getInk20d7_KjU = omegaSkin5.m9377getAccent0d7_KjU();
                                                            } else {
                                                                jM9385getInk20d7_KjU = omegaSkin5.m9385getInk20d7_KjU();
                                                            }
                                                            OmegaLibraryPagesKt.m9221TagRPmYEkk(str, jM9385getInk20d7_KjU, $composer6, i2);
                                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                                            $composer6.endNode();
                                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                                            ComposerKt.sourceInformationMarkerEnd($composer6);
                                                            composer = $composer6;
                                                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                                            it = it2;
                                                            index$iv2 = index$iv;
                                                        }
                                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                                        int i7 = ($changed$iv$iv$iv >> 6) & 14;
                                                        ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                        int i8 = ((390 >> 6) & 112) | 6;
                                                        RowScope $this$invoke_u24lambda_u242_u24lambda_u242 = RowScopeInstance.INSTANCE;
                                                        ComposerKt.sourceInformationMarkerStart($composer6, -1569418158, "C602@31992L299,606@32316L29,607@32370L77:OmegaLibraryPages.kt#ekthvz");
                                                        Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u242_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                                                        ComposerKt.sourceInformationMarkerStart($composer6, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer6, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                                        int $changed$iv$iv3 = (0 << 3) & 112;
                                                        ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                                        CompositionLocalMap localMap$iv$iv3 = $composer6.getCurrentCompositionLocalMap();
                                                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer6, modifier$iv3);
                                                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                                        }
                                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                                        int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                                                        ComposerKt.sourceInformationMarkerStart($composer6, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                                        int i10 = ((0 >> 6) & 112) | 6;
                                                        ComposerKt.sourceInformationMarkerStart($composer6, 1175303395, "C603@32050L104:OmegaLibraryPages.kt#ekthvz");
                                                        TextKt.m3225Text4IGK_g(OmegaLibraryPagesKt.plain(text), (Modifier) null, omegaSkin5.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer6, 0, 3120, 55290);
                                                        $composer6.startReplaceGroup(-654819525);
                                                        ComposerKt.sourceInformation($composer6, "604@32209L56");
                                                        if (whenStr.length() > 0) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        if (z) {
                                                            i2 = 0;
                                                            TextKt.m3225Text4IGK_g(whenStr, (Modifier) null, omegaSkin5.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer6, 0, 0, 65530);
                                                        } else {
                                                            i2 = 0;
                                                        }
                                                        $composer6.endReplaceGroup();
                                                        ComposerKt.sourceInformationMarkerEnd($composer6);
                                                        ComposerKt.sourceInformationMarkerEnd($composer6);
                                                        $composer6.endNode();
                                                        ComposerKt.sourceInformationMarkerEnd($composer6);
                                                        ComposerKt.sourceInformationMarkerEnd($composer6);
                                                        ComposerKt.sourceInformationMarkerEnd($composer6);
                                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer6, 6);
                                                        if (fromGlobal) {
                                                            str = "GLOBAL";
                                                        } else {
                                                            str = "日志";
                                                        }
                                                        if (fromGlobal) {
                                                            jM9385getInk20d7_KjU = omegaSkin5.m9377getAccent0d7_KjU();
                                                        } else {
                                                            jM9385getInk20d7_KjU = omegaSkin5.m9385getInk20d7_KjU();
                                                        }
                                                        OmegaLibraryPagesKt.m9221TagRPmYEkk(str, jM9385getInk20d7_KjU, $composer6, i2);
                                                        ComposerKt.sourceInformationMarkerEnd($composer6);
                                                        ComposerKt.sourceInformationMarkerEnd($composer6);
                                                        $composer6.endNode();
                                                        ComposerKt.sourceInformationMarkerEnd($composer6);
                                                        ComposerKt.sourceInformationMarkerEnd($composer6);
                                                        ComposerKt.sourceInformationMarkerEnd($composer6);
                                                        composer = $composer6;
                                                        $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                                        $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                                        it = it2;
                                                        index$iv2 = index$iv;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                $composer6.skipToGroupEnd();
                                            }
                                        }, $composer5, 54), $composer5, 54, 0);
                                        $composer5.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }

                            /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaMemoryScreen$3$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: OmegaLibraryPages.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                final /* synthetic */ Context $ctx;
                                final /* synthetic */ MutableState<Boolean> $globalOn$delegate;
                                final /* synthetic */ OmegaSkin $s;

                                AnonymousClass2(Context context, OmegaSkin omegaSkin, MutableState<Boolean> mutableState) {
                                    this.$ctx = context;
                                    this.$s = omegaSkin;
                                    this.$globalOn$delegate = mutableState;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                    invoke(columnScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope OmegaCard, Composer $composer, int $changed) {
                                    Function0<ComposeUiNode> function0;
                                    Function0<ComposeUiNode> function1;
                                    Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                    ComposerKt.sourceInformation($composer, "C559@29228L622:OmegaLibraryPages.kt#ekthvz");
                                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-104842510, $changed, -1, "com.omegabot.ui.OmegaMemoryScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:559)");
                                        }
                                        Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16));
                                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                        final Context context = this.$ctx;
                                        OmegaSkin omegaSkin = this.$s;
                                        final MutableState<Boolean> mutableState = this.$globalOn$delegate;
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
                                        RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer, 95444255, "C560@29327L349,565@29697L29,566@29769L62,566@29747L85:OmegaLibraryPages.kt#ekthvz");
                                        Modifier modifier$iv$iv = RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                        int $changed$iv$iv2 = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
                                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                        int i4 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer, -1572013912, "C561@29381L55,562@29461L29,563@29515L139:OmegaLibraryPages.kt#ekthvz");
                                        TextKt.m3225Text4IGK_g("新会话默认启用记忆", (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer, 6, 0, 65530);
                                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer, 6);
                                        TextStyle caption = OmegaType.INSTANCE.getCaption();
                                        TextKt.m3225Text4IGK_g("关闭后，新会话不加载 GLOBAL.md 和每日记忆。单个会话可用 /memory 覆盖。", (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : TextUnitKt.getSp(13), (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : TextUnitKt.getSp(18), (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer, 6, 0, 65530);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        $composer.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                                        boolean zOmegaMemoryScreen$lambda$96 = OmegaLibraryPagesKt.OmegaMemoryScreen$lambda$96(mutableState);
                                        $composer.startReplaceGroup(1250018537);
                                        ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                        boolean invalid$iv = $composer.changedInstance(context);
                                        Object it$iv = $composer.rememberedValue();
                                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaMemoryScreen$3$1$2$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return OmegaLibraryPagesKt.C13763.AnonymousClass1.AnonymousClass2.invoke$lambda$3$lambda$2$lambda$1(context, mutableState, ((Boolean) obj).booleanValue());
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv);
                                            it$iv = value$iv;
                                        }
                                        $composer.endReplaceGroup();
                                        OmegaFormKt.OmegaSwitch(zOmegaMemoryScreen$lambda$96, (Function1) it$iv, null, false, $composer, 0, 12);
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
                                public static final Unit invoke$lambda$3$lambda$2$lambda$1(Context $ctx, MutableState $globalOn$delegate, boolean it) {
                                    OmegaLibraryPagesKt.OmegaMemoryScreen$lambda$97($globalOn$delegate, it);
                                    MemoryGlobalPrefs.INSTANCE.setGlobalEnabled($ctx, it);
                                    return Unit.INSTANCE;
                                }
                            }
                        }, $composer4, 54), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer2, ($dirty & 112) | 3462, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaLibraryPagesKt.OmegaMemoryScreen$lambda$99(repo, onBack, onEditGlobal, onPersona, onAllFiles, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemoryStats OmegaMemoryScreen$lambda$93(MutableState<MemoryStats> mutableState) {
        MutableState<MemoryStats> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaMemoryScreen$lambda$96(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaMemoryScreen$lambda$97(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StatCell(final String value, final String label, final Modifier modifier, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-638042624);
        ComposerKt.sourceInformation($composer3, "C(StatCell)P(2)617@32633L7,618@32645L213:OmegaLibraryPages.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(value) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(modifier) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-638042624, $dirty2, -1, "com.omegabot.ui.StatCell (OmegaLibraryPages.kt:616)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
            int $changed$iv = (($dirty2 >> 6) & 14) | 384;
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier);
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
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = (($changed$iv >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -986819313, "C619@32724L65,620@32798L54:OmegaLibraryPages.kt#ekthvz");
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(value, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTitle(), $composer3, $dirty2 & 14, 3072, 57338);
            TextKt.m3225Text4IGK_g(label, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaLibraryPagesKt.StatCell$lambda$101(value, label, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaMcpScreen(final MCPRepository repo, final Function0<Unit> onBack, final Function0<Unit> onEditor, Composer $composer, int $changed) {
        int i;
        Composer $composer2;
        final int i2;
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onEditor, "onEditor");
        Composer $composer3 = $composer.startRestartGroup(-1824906444);
        ComposerKt.sourceInformation($composer3, "C(OmegaMcpScreen)P(2)649@33990L7,650@34030L16,651@34072L73,651@34051L94,652@34168L42,653@34278L47,653@34327L3228,653@34215L3340,*702@37603L33,703@37653L43,705@37749L21,716@38445L382,723@38857L62,707@37834L581,704@37705L1225:OmegaLibraryPages.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(repo) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onEditor) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1824906444, $dirty2, -1, "com.omegabot.ui.OmegaMcpScreen (OmegaLibraryPages.kt:648)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final OmegaSkin s = (OmegaSkin) objConsume;
            final State servers$delegate = SnapshotStateKt.collectAsState(repo.getServers(), null, $composer3, 0, 1);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1116501843);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(repo);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new OmegaLibraryPagesKt$OmegaMcpScreen$1$1(repo, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer3, 6);
            $composer3.startReplaceGroup(-1116498802);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaLibraryPages.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                i = 2;
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv2 = mutableStateMutableStateOf$default;
            } else {
                i = 2;
            }
            final MutableState importText$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            int i3 = i;
            $composer2 = $composer3;
            i2 = $changed;
            OmegaFormKt.OmegaPageScaffold("MCP 集成", onBack, ComposableLambdaKt.rememberComposableLambda(-1627016507, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaMcpScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope OmegaPageScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                    ComposerKt.sourceInformation($composer4, "C653@34280L43:OmegaLibraryPages.kt#ekthvz");
                    if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1627016507, $changed2, -1, "com.omegabot.ui.OmegaMcpScreen.<anonymous> (OmegaLibraryPages.kt:653)");
                    }
                    OmegaLibraryPagesKt.BarIcon(OmegaIcons.INSTANCE.getPlus(), "添加服务器", onEditor, $composer4, 54);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(1950514620, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaMcpScreen.3

                /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaMcpScreen$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: OmegaLibraryPages.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $importText$delegate;
                    final /* synthetic */ Function0<Unit> $onEditor;
                    final /* synthetic */ MCPRepository $repo;
                    final /* synthetic */ OmegaSkin $s;
                    final /* synthetic */ State<List<MCPRepository.MCPServerConfig>> $servers$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(Function0<Unit> function0, OmegaSkin omegaSkin, State<? extends List<MCPRepository.MCPServerConfig>> state, MutableState<String> mutableState, MCPRepository mCPRepository) {
                        this.$onEditor = function0;
                        this.$s = omegaSkin;
                        this.$servers$delegate = state;
                        this.$importText$delegate = mutableState;
                        this.$repo = mCPRepository;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference failed for: r10v2 */
                    /* JADX WARN: Type inference failed for: r10v3, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r10v6 */
                    public final void invoke(ColumnScope PageColumn, Composer $composer, int $changed) {
                        int i;
                        int count$iv;
                        Object obj;
                        float f;
                        ?? r10;
                        int i2;
                        Intrinsics.checkNotNullParameter(PageColumn, "$this$PageColumn");
                        ComposerKt.sourceInformation($composer, "C684@36540L63,685@36651L554,685@36616L589,695@37218L321:OmegaLibraryPages.kt#ekthvz");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(346391706, $changed, -1, "com.omegabot.ui.OmegaMcpScreen.<anonymous>.<anonymous> (OmegaLibraryPages.kt:655)");
                        }
                        if (OmegaLibraryPagesKt.OmegaMcpScreen$lambda$102(this.$servers$delegate).isEmpty()) {
                            $composer.startReplaceGroup(-1220996425);
                            ComposerKt.sourceInformation($composer, "660@34690L19,656@34403L393");
                            OmegaGlyphDef plug = OmegaIcons.INSTANCE.getPlug();
                            OmegaGlyphDef download = OmegaIcons.INSTANCE.getDownload();
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "omega_mcp_empty");
                            Function0<Unit> function0 = this.$onEditor;
                            $composer.startReplaceGroup(514811701);
                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                            final MutableState<String> mutableState = this.$importText$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaMcpScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return OmegaLibraryPagesKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            i = 2;
                            OmegaFormKt.OmegaRichEmpty(plug, "还没有 MCP 服务器", "连接外部工具后，Omega 可以读写文件、查 GitHub、访问数据库等。", modifierTestTag, "添加服务器", function0, "从 JSON 导入", download, (Function0) it$iv, $composer, 114847158, 0);
                            $composer.endReplaceGroup();
                            obj = null;
                            f = 0.0f;
                            r10 = 1;
                            i2 = 54;
                        } else {
                            i = 2;
                            $composer.startReplaceGroup(-1220529007);
                            ComposerKt.sourceInformation($composer, "664@34982L19,664@34834L168,665@35080L1433,665@35019L1494");
                            Iterable $this$count$iv = OmegaLibraryPagesKt.OmegaMcpScreen$lambda$102(this.$servers$delegate);
                            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                                count$iv = 0;
                            } else {
                                count$iv = 0;
                                for (Object element$iv : $this$count$iv) {
                                    MCPRepository.MCPServerConfig it = (MCPRepository.MCPServerConfig) element$iv;
                                    if (it.getEnabled() && (count$iv = count$iv + 1) < 0) {
                                        CollectionsKt.throwCountOverflow();
                                    }
                                }
                            }
                            String str = "已添加 · " + count$iv + "/" + OmegaLibraryPagesKt.OmegaMcpScreen$lambda$102(this.$servers$delegate).size() + " 启用";
                            obj = null;
                            f = 0.0f;
                            Modifier modifierM837paddingVpY3zN4$default = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(0), 0.0f, 2, null);
                            $composer.startReplaceGroup(514821045);
                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                            final MutableState<String> mutableState2 = this.$importText$delegate;
                            Object it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaMcpScreen$3$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return OmegaLibraryPagesKt.AnonymousClass3.AnonymousClass1.invoke$lambda$4$lambda$3(mutableState2);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            OmegaFormKt.OmegaSectionTitle(str, modifierM837paddingVpY3zN4$default, "从 JSON 导入", (Function0) it$iv2, $composer, 3504, 0);
                            r10 = 1;
                            i2 = 54;
                            OmegaFormKt.OmegaCard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "omega_mcp_list"), ComposableLambdaKt.rememberComposableLambda(-964242783, true, new AnonymousClass4(this.$servers$delegate, this.$onEditor, this.$repo, this.$s), $composer, 54), $composer, 54, 0);
                            $composer.endReplaceGroup();
                        }
                        OmegaFormKt.OmegaSectionTitle("常用服务器", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(0), f, i, obj), null, null, $composer, 54, 12);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, r10, obj);
                        final OmegaSkin omegaSkin = this.$s;
                        final State<List<MCPRepository.MCPServerConfig>> state = this.$servers$delegate;
                        final MutableState<String> mutableState3 = this.$importText$delegate;
                        OmegaFormKt.OmegaCard(modifierFillMaxWidth$default, ComposableLambdaKt.rememberComposableLambda(-119703099, r10, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaLibraryPagesKt.OmegaMcpScreen.3.1.5
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope OmegaCard, Composer $composer2, int $changed2) {
                                Composer composer = $composer2;
                                Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                                ComposerKt.sourceInformation(composer, "C*691@37003L147,689@36859L314:OmegaLibraryPages.kt#ekthvz");
                                if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-119703099, $changed2, -1, "com.omegabot.ui.OmegaMcpScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:686)");
                                    }
                                    Iterable $this$forEachIndexed$iv = OmegaLibraryPagesKt.mcpPresets;
                                    OmegaSkin omegaSkin2 = omegaSkin;
                                    State<List<MCPRepository.MCPServerConfig>> state2 = state;
                                    MutableState<String> mutableState4 = mutableState3;
                                    int index$iv = 0;
                                    for (Object item$iv : $this$forEachIndexed$iv) {
                                        int index$iv2 = index$iv + 1;
                                        if (index$iv < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        McpPreset p = (McpPreset) item$iv;
                                        int i3 = index$iv;
                                        composer.startReplaceGroup(2084856999);
                                        ComposerKt.sourceInformation(composer, "687@36736L27");
                                        boolean z = false;
                                        if (i3 > 0) {
                                            OmegaFormKt.m9192OmegaDividerkHDZbjc(Dp.m7946constructorimpl(74), composer, 6, 0);
                                        }
                                        $composer2.endReplaceGroup();
                                        Iterable $this$any$iv = OmegaLibraryPagesKt.OmegaMcpScreen$lambda$102(state2);
                                        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                                            Iterator it2 = $this$any$iv.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    Object element$iv2 = it2.next();
                                                    MCPRepository.MCPServerConfig it3 = (MCPRepository.MCPServerConfig) element$iv2;
                                                    if (StringsKt.equals(it3.getId(), p.getName(), true)) {
                                                        z = true;
                                                        break;
                                                    }
                                                } else {
                                                    z = false;
                                                    break;
                                                }
                                            }
                                        }
                                        boolean added = z;
                                        OmegaFormKt.m9194OmegaListRowSW7xjeo(p.getName(), null, p.getDesc(), p.getGlyph(), Color.m5193boximpl(omegaSkin2.m9385getInk20d7_KjU()), null, null, false, false, ComposableLambdaKt.rememberComposableLambda(956992186, true, new OmegaLibraryPagesKt$OmegaMcpScreen$3$1$5$1$1(added, p, mutableState4), composer, 54), null, $composer2, 817889280, 0, 1378);
                                        composer = $composer2;
                                        index$iv = index$iv2;
                                        state2 = state2;
                                        mutableState4 = mutableState4;
                                        omegaSkin2 = omegaSkin2;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer2.skipToGroupEnd();
                            }
                        }, $composer, i2), $composer, i2, 0);
                        TextStyle caption = OmegaType.INSTANCE.getCaption();
                        TextKt.m3225Text4IGK_g("通过 omega-mcp-cli 调用。配置保存在 /var/minis/mcp-servers/servers.json，与 Claude Desktop 格式兼容。命令型服务器在沙箱里运行，需要沙箱里有 npx / uvx。", PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(12)), this.$s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : TextUnitKt.getSp(13), (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : TextUnitKt.getSp(19), (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer, 54, 0, 65528);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $importText$delegate) {
                        OmegaLibraryPagesKt.OmegaMcpScreen$lambda$106($importText$delegate, "");
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.omegabot.ui.OmegaLibraryPagesKt$OmegaMcpScreen$3$1$4, reason: invalid class name */
                    /* JADX INFO: compiled from: OmegaLibraryPages.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Function0<Unit> $onEditor;
                        final /* synthetic */ MCPRepository $repo;
                        final /* synthetic */ OmegaSkin $s;
                        final /* synthetic */ State<List<MCPRepository.MCPServerConfig>> $servers$delegate;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass4(State<? extends List<MCPRepository.MCPServerConfig>> state, Function0<Unit> function0, MCPRepository mCPRepository, OmegaSkin omegaSkin) {
                            this.$servers$delegate = state;
                            this.$onEditor = function0;
                            this.$repo = mCPRepository;
                            this.$s = omegaSkin;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:86:0x0510  */
                        public final void invoke(ColumnScope OmegaCard, Composer $composer, int $changed) {
                            Function0<ComposeUiNode> function0;
                            Function0<ComposeUiNode> function1;
                            Function0<ComposeUiNode> function2;
                            String transportSummary;
                            Composer composer = $composer;
                            Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                            ComposerKt.sourceInformation(composer, "C*668@35223L1250:OmegaLibraryPages.kt#ekthvz");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-964242783, $changed, -1, "com.omegabot.ui.OmegaMcpScreen.<anonymous>.<anonymous>.<anonymous> (OmegaLibraryPages.kt:666)");
                                }
                                Iterable $this$forEachIndexed$iv = OmegaLibraryPagesKt.OmegaMcpScreen$lambda$102(this.$servers$delegate);
                                Function0<Unit> function3 = this.$onEditor;
                                final MCPRepository mCPRepository = this.$repo;
                                OmegaSkin omegaSkin = this.$s;
                                int $i$f$forEachIndexed = 0;
                                int index$iv = 0;
                                Iterator it = $this$forEachIndexed$iv.iterator();
                                while (it.hasNext()) {
                                    Object item$iv = it.next();
                                    int index$iv2 = index$iv + 1;
                                    if (index$iv < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    final MCPRepository.MCPServerConfig sv = (MCPRepository.MCPServerConfig) item$iv;
                                    int i = index$iv;
                                    composer.startReplaceGroup(2084806919);
                                    ComposerKt.sourceInformation(composer, "667@35171L27");
                                    if (i > 0) {
                                        OmegaFormKt.m9192OmegaDividerkHDZbjc(Dp.m7946constructorimpl(74), composer, 6, 0);
                                    }
                                    $composer.endReplaceGroup();
                                    Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, function3, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(13));
                                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                    ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                    int $changed$iv$iv = (384 << 3) & 112;
                                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                    ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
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
                                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    int i3 = ((384 >> 6) & 112) | 6;
                                    RowScope $this$invoke_u24lambda_u246_u24lambda_u245 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer, 356046803, "C669@35406L130,670@35565L29,671@35623L682,678@36334L29,679@36416L30,679@36392L55:OmegaLibraryPages.kt#ekthvz");
                                    OmegaFormKt.m9193OmegaIconTilezpKGrMw(sv.isStdio() ? OmegaIcons.INSTANCE.getTerminal() : OmegaIcons.INSTANCE.getGlobe(), ColorKt.Color(sv.isStdio() ? 4281652121L : 4280472558L), null, 0.0f, 0.0f, $composer, 0, 28);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                                    Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv2 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                    CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                                    Function0<Unit> function4 = function3;
                                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                    int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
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
                                    Iterator it2 = it;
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
                                    ComposerKt.sourceInformationMarkerStart($composer, -1338401097, "C672@35685L382,676@36100L175:OmegaLibraryPages.kt#ekthvz");
                                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Modifier modifier$iv$iv = Modifier.INSTANCE;
                                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                    int $changed$iv$iv3 = (384 << 3) & 112;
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
                                    int i7 = ((384 >> 6) & 112) | 6;
                                    RowScope $this$invoke_u24lambda_u246_u24lambda_u245_u24lambda_u242_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer, 1641483812, "C673@35775L143,674@35955L28,674@35985L48:OmegaLibraryPages.kt#ekthvz");
                                    TextKt.m3225Text4IGK_g(sv.getId(), $this$invoke_u24lambda_u246_u24lambda_u245_u24lambda_u242_u24lambda_u240.weight(Modifier.INSTANCE, 1.0f, false), omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer, 0, 3120, 55288);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                                    OmegaLibraryPagesKt.m9221TagRPmYEkk(sv.isStdio() ? "STDIO" : "HTTP", omegaSkin.m9385getInk20d7_KjU(), $composer, 0);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    String it3 = sv.getNote();
                                    if (it3 == null) {
                                        transportSummary = sv.getTransportSummary();
                                    } else {
                                        if (StringsKt.isBlank(it3)) {
                                            it3 = null;
                                        }
                                        if (it3 == null) {
                                            transportSummary = sv.getTransportSummary();
                                        } else {
                                            transportSummary = it3;
                                        }
                                    }
                                    TextStyle mono = OmegaType.INSTANCE.getMono();
                                    TextKt.m3225Text4IGK_g(transportSummary, (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, mono.m7406copyp1EtxEg((16777183 & 1) != 0 ? mono.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? mono.spanStyle.getFontSize() : TextUnitKt.getSp(12), (16777183 & 4) != 0 ? mono.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? mono.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? mono.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? mono.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? mono.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? mono.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? mono.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? mono.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? mono.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? mono.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? mono.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? mono.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? mono.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? mono.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? mono.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? mono.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? mono.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? mono.platformStyle : null, (16777183 & 1048576) != 0 ? mono.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? mono.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? mono.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? mono.paragraphStyle.getTextMotion() : null), $composer, 0, 3120, 55290);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                                    boolean enabled = sv.getEnabled();
                                    $composer.startReplaceGroup(-681219971);
                                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                                    boolean invalid$iv = $composer.changedInstance(mCPRepository) | $composer.changedInstance(sv);
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$OmegaMcpScreen$3$1$4$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return OmegaLibraryPagesKt.AnonymousClass3.AnonymousClass1.AnonymousClass4.invoke$lambda$6$lambda$5$lambda$4$lambda$3(mCPRepository, sv, ((Boolean) obj).booleanValue());
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    $composer.endReplaceGroup();
                                    OmegaFormKt.OmegaSwitch(enabled, (Function1) it$iv, null, false, $composer, 0, 12);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    composer = $composer;
                                    index$iv = index$iv2;
                                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                    function3 = function4;
                                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                    it = it2;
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
                        public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3(MCPRepository $repo, MCPRepository.MCPServerConfig $sv, boolean it) throws JSONException {
                            $repo.setEnabled($sv.getId(), it);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3(MutableState $importText$delegate) {
                        OmegaLibraryPagesKt.OmegaMcpScreen$lambda$106($importText$delegate, "");
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope OmegaPageScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                    ComposerKt.sourceInformation($composer4, "C654@34348L3201,654@34337L3212:OmegaLibraryPages.kt#ekthvz");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1950514620, $changed2, -1, "com.omegabot.ui.OmegaMcpScreen.<anonymous> (OmegaLibraryPages.kt:654)");
                        }
                        OmegaLibraryPagesKt.PageColumn(ComposableLambdaKt.rememberComposableLambda(346391706, true, new AnonymousClass1(onEditor, s, servers$delegate, importText$delegate, repo), $composer4, 54), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, ($dirty2 & 112) | 3462, 0);
            String t = OmegaMcpScreen$lambda$105(importText$delegate);
            if (t != null) {
                $composer2.startReplaceGroup(-2141352476);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changed(t);
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(t, null, i3, null);
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv3 = value$iv2;
                }
                MutableState text$delegate = (MutableState) it$iv3;
                $composer2.endReplaceGroup();
                String strOmegaMcpScreen$lambda$113$lambda$108 = OmegaMcpScreen$lambda$113$lambda$108(text$delegate);
                $composer2.startReplaceGroup(-2141350866);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                boolean invalid$iv3 = $composer2.changed(strOmegaMcpScreen$lambda$113$lambda$108);
                Object it$iv4 = $composer2.rememberedValue();
                if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = Integer.valueOf(repo.previewImport(OmegaMcpScreen$lambda$113$lambda$108(text$delegate)));
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv4 = value$iv3;
                }
                int n = ((Number) it$iv4).intValue();
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-2141347816);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaLibraryPages.kt#9igjgp");
                Object it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaLibraryPagesKt.OmegaMcpScreen$lambda$113$lambda$112$lambda$111(importText$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv5 = value$iv4;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv5, ComposableLambdaKt.rememberComposableLambda(-1245362434, true, new OmegaLibraryPagesKt$OmegaMcpScreen$4$2(n, repo, text$delegate, importText$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1225821312, true, new OmegaLibraryPagesKt$OmegaMcpScreen$4$3(importText$delegate), $composer2, 54), null, ComposableSingletons$OmegaLibraryPagesKt.INSTANCE.m9060getLambda14$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-1196509629, true, new OmegaLibraryPagesKt$OmegaMcpScreen$4$4(s, text$delegate, n), $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            i2 = $changed;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaLibraryPagesKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaLibraryPagesKt.OmegaMcpScreen$lambda$114(repo, onBack, onEditor, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MCPRepository.MCPServerConfig> OmegaMcpScreen$lambda$102(State<? extends List<MCPRepository.MCPServerConfig>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final String OmegaMcpScreen$lambda$105(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaMcpScreen$lambda$106(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaMcpScreen$lambda$113$lambda$108(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMcpScreen$lambda$113$lambda$112$lambda$111(MutableState $importText$delegate) {
        $importText$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
