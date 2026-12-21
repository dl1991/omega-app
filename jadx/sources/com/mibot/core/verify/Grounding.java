package com.mibot.core.verify;

import androidx.core.view.MotionEventCompat;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolGroups;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.Normalizer;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.LongIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Grounding.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0006vwxyz{B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000bH\u0002J\u001c\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$J\u000e\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bJ\u0010\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u0010\u0010(\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020+0$2\u0006\u0010&\u001a\u00020\u000bH\u0002J$\u0010/\u001a\b\u0012\u0004\u0012\u00020+0$2\u0006\u0010&\u001a\u00020\u000b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b01H\u0002J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\u0006\u0010&\u001a\u00020\u000bH\u0002J\f\u00103\u001a\u00020\u001f*\u000204H\u0002J\f\u00105\u001a\u00020\u001f*\u000204H\u0002J \u00106\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u0018H\u0002J0\u00109\u001a\b\u0012\u0004\u0012\u00020\u0018012\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000b2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020+0$2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b012\u0006\u0010&\u001a\u00020\u000bH\u0002J\"\u0010B\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0$\u0012\u0004\u0012\u00020\u000b0C2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020E0$2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$H\u0002J\u001c\u0010F\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$J+\u0010H\u001a\u0004\u0018\u00010\u001f2\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$¢\u0006\u0002\u0010IJ\u001e\u0010N\u001a\b\u0012\u0004\u0012\u00020=0$2\u0006\u0010O\u001a\u00020-2\u0006\u0010<\u001a\u00020=H\u0002J&\u0010P\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0018\u00010Q2\u0006\u0010R\u001a\u00020\u000bH\u0002J6\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000b012\u0006\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u000b2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\b\u0010<\u001a\u0004\u0018\u00010=H\u0002J\u001a\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010]\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020\u000bH\u0002J\u001a\u0010_\u001a\u0004\u0018\u00010[2\u0006\u0010]\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020\u000bH\u0002J \u0010a\u001a\u00020\u001f2\u0006\u0010b\u001a\u00020c2\u0006\u0010R\u001a\u00020c2\u0006\u0010d\u001a\u00020\u001fH\u0002J\u0012\u0010h\u001a\u0004\u0018\u00010c2\u0006\u0010&\u001a\u00020\u000bH\u0002J*\u0010i\u001a\b\u0012\u0004\u0012\u00020\u000b012\u0006\u0010T\u001a\u00020\u000b2\u0012\u0010j\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001f0kH\u0002J\u0018\u0010m\u001a\u00020\u001f2\u0006\u0010n\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020\u000bH\u0002J0\u0010t\u001a\u00020u2\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020MX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010Z\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020[0C0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000¨\u0006|"}, d2 = {"Lcom/mibot/core/verify/Grounding;", "", "<init>", "()V", "QUOTED", "Lkotlin/text/Regex;", "EVIDENCE", "NUMBER", "THOUSANDS", "DIGITS", "UNIT_WORDS", "", "ORDINAL", "DATE", "UNIT_AFTER", "CURRENCY_BEFORE", "ZERO_WIDTH", "MARKUP", "FRAGMENT_BREAK", "PIECE_BREAK", "REF_CITATION", "FOOTNOTE", "MAGNITUDE", "", "", "APP_HEADER", "MIN_FRAGMENT", "MIN_LINE_IN_BASIS", "CUT", "BEFORE_CUT", "isCut", "", "line", "builtOnTruncated", "answer", ToolGroups.SCREENS, "", "stripRefs", "s", "canon", "norm", "quotes", "num", "Lcom/mibot/core/verify/Grounding$Num;", "m", "Lkotlin/text/MatchResult;", "numbers", "valueNumbers", "known", "", "components", "isAsciiLetter", "", "isAsciiAlnum", "wholeToken", RootControl.KEY_START, "end", "hitLines", "goal", "text", "today", "Ljava/time/LocalDate;", "screenNumbers", "screenComponents", "ALNUM_RUN", "alnumRuns", "idTokens", "Lkotlin/Pair;", "lines", "Lcom/mibot/core/verify/Grounding$Line;", "quoteInReads", "quote", "found", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Boolean;", "RELATIVE_DAY", "WEEKDAY_CHARS", "WEEK_AHEAD", "", "resolve", "word", "dateParts", "Lkotlin/Triple;", "d", "clockDates", ChatSearchUnits.BODY, "basis", "said", "NUM_TOKEN", "OPERAND", "EXPRESSION", "UNITS", "Lcom/mibot/core/verify/Grounding$Unit;", "unitOf", "before", "after", "operandUnit", "APPROX_BEFORE", "roundsTo", "x", "Ljava/math/BigDecimal;", "approx", "MAX_ROUND_POWER", "MAX_ROUND_ERROR", "HUNDRED", "plainValue", "computed", "grounded", "Lkotlin/Function1;", "PLACEHOLDER", "template", "q", "plain", "EMPHASIS", "LIST_MARK", "LABEL_VALUE", "MIN_ITEM", "check", "Lcom/mibot/core/verify/Grounding$Result;", "Num", "Kind", "Claim", "Result", "Line", "Unit", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Grounding {
    private static final Regex APPROX_BEFORE;
    public static final String APP_HEADER = "当前 App:";
    private static final String CUT = "...";
    private static final Regex EMPHASIS;
    private static final BigDecimal HUNDRED;
    private static final Regex LABEL_VALUE;
    private static final Regex LIST_MARK;
    private static final BigDecimal MAX_ROUND_ERROR;
    private static final int MAX_ROUND_POWER = 6;
    private static final int MIN_FRAGMENT = 4;
    private static final int MIN_ITEM = 2;
    private static final int MIN_LINE_IN_BASIS = 2;
    private static final String NUM_TOKEN = "(\\d+(?:,\\d{3})*(?:\\.\\d+)?)";
    private static final String OPERAND = "([¥$€£]?)\\s*(\\d+(?:,\\d{3})*(?:\\.\\d+)?)\\s*([\\p{L}℃°%]{0,4})\\s*(?:[(（][^()（）\\n]{1,20}[)）])?\\s*";
    private static final Regex PLACEHOLDER;
    private static final List<Pair<String, Unit>> UNITS;
    private static final String UNIT_WORDS = "公里|千米|米|厘米|毫米|公斤|千克|斤|克|吨|元|块|角|小时|分钟|秒|岁|度|分|人|次|个|条|件|万|亿|千[米克瓦卡帕焦]|[A-Za-z%℃°]";
    private static final long WEEK_AHEAD = 7;
    public static final Grounding INSTANCE = new Grounding();
    private static final Regex QUOTED = new Regex("「([^」]*)」|『([^』]*)』|“([^”]*)”|\"([^\"]*)\"|‘([^’]*)’");
    private static final Regex EVIDENCE = new Regex("依据\\**\\s*[:：]");
    private static final Regex NUMBER = new Regex("(?<!\\d)(?<!\\d[.,])\\d+(?:[.,]\\d+)*(?!\\d)([ \\t]*(?:[亿万]|千(?![米克瓦卡帕焦])))?");
    private static final Regex THOUSANDS = new Regex("^\\d{1,3}(?:,\\d{3})+(?:\\.\\d+)?$");
    private static final Regex DIGITS = new Regex("\\d+");
    private static final Regex ORDINAL = new Regex("第[ \\t]*\\d+[ \\t]*(?=[条个集页项张篇步名位行章节轮次题])|前[ \\t]*\\d+[ \\t]*(?=[个条名位项篇张])|(?i:top)[ \\t]*\\d+|(?i:no)\\.[ \\t]*\\d+|#\\d+|(?m)^[ \\t]*\\d+[ \\t]*[.、)）](?!\\d)|(?m)(?:^|(?<=[「『“\"‘]))[ \\t]*\\d{1,3}[ \\t]*[.、](?!\\d)|(?m)(?:^|(?<=[「『“\"‘]))[ \\t]*\\d{1,3}[ \\t]+(?=\\p{L})(?!公里|千米|米|厘米|毫米|公斤|千克|斤|克|吨|元|块|角|小时|分钟|秒|岁|度|分|人|次|个|条|件|万|亿|千[米克瓦卡帕焦]|[A-Za-z%℃°])");
    private static final Regex DATE = new Regex("(?<!\\d)(?:\\d{4}\\s*[-/年]\\s*\\d{1,2}(?:\\s*[-/月]\\s*\\d{1,2}\\s*[日号]?)?|\\d{4}\\.\\d{1,2}\\.\\d{1,2}|\\d{1,2}\\s*月\\s*\\d{1,2}\\s*[日号]?|\\d{1,2}\\s*:\\s*\\d{2}(?:\\s*:\\s*\\d{2})?)(?!\\d)");
    private static final Regex UNIT_AFTER = new Regex("^\\s*(?:%|‰|元|块|角|美元|欧元|日元|港元|英镑|℃|°|度|公里|千米|米|厘米|毫米|公斤|千克|斤|克|吨|小时|分钟|秒|毫秒|岁|英寸|寸|折|星|(?:km|cm|mm|kg|mAh|GB|MB|KB|TB|Hz|ms|[kKwWmgGM])(?![A-Za-z]))");
    private static final Regex CURRENCY_BEFORE = new Regex("[¥$€£]\\s*$");
    private static final Regex ZERO_WIDTH = new Regex("[\\u200B\\u200C\\u200D\\uFEFF\\u2060]");
    private static final Regex MARKUP = new Regex("\\*\\*|__|~~|`");
    private static final Regex FRAGMENT_BREAK = new Regex("[^\\p{L}]+");
    private static final Regex PIECE_BREAK = new Regex("[^\\p{L}\\p{N}]+");
    private static final Regex REF_CITATION = new Regex("[(\\[【]\\s*@[ev]\\d+(?:\\s*[,、]\\s*@[ev]\\d+)*\\s*[)\\]】]|(?<![A-Za-z0-9_])@[ev]\\d+(?!\\d)");
    private static final Regex FOOTNOTE = new Regex("\\[\\^?\\d{1,3}]|【\\d{1,3}】");
    private static final Map<String, Integer> MAGNITUDE = MapsKt.mapOf(TuplesKt.to("亿", 8), TuplesKt.to("万", 4), TuplesKt.to("千", 3));
    private static final Regex BEFORE_CUT = new Regex("([^\\n.「」『』“”\"]{2,20})\\.\\.\\.");
    private static final Regex ALNUM_RUN = new Regex("[A-Za-z0-9]+");
    private static final Regex RELATIVE_DAY = new Regex("今天|今日|明天|明日|后天|昨天|昨日|(?:周|星期|礼拜)([一二三四五六日天])");
    private static final String WEEKDAY_CHARS = "一二三四五六日";
    private static final Regex EXPRESSION = new Regex("([¥$€£]?)\\s*(\\d+(?:,\\d{3})*(?:\\.\\d+)?)\\s*([\\p{L}℃°%]{0,4})\\s*(?:[(（][^()（）\\n]{1,20}[)）])?\\s*([+\\-−×*÷/])\\s*([¥$€£]?)\\s*(\\d+(?:,\\d{3})*(?:\\.\\d+)?)\\s*([\\p{L}℃°%]{0,4})\\s*(?:[(（][^()（）\\n]{1,20}[)）])?\\s*(=|≈)\\s*(约|≈)?\\s*([¥$€£]?)\\s*(\\d+(?:,\\d{3})*(?:\\.\\d+)?)(\\s*%)?\\s*([\\p{L}℃°]{0,4})");

    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Kind.values().length];
            try {
                iArr[Kind.Quote.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Kind.Number.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Kind.Date.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Kind.Token.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private Grounding() {
    }

    static {
        BigDecimal ONE = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
        BigDecimal ONE2 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE2, "ONE");
        BigDecimal ONE3 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE3, "ONE");
        BigDecimal ONE4 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE4, "ONE");
        BigDecimal ONE5 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE5, "ONE");
        BigDecimal ONE6 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE6, "ONE");
        BigDecimal ONE7 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE7, "ONE");
        BigDecimal ONE8 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE8, "ONE");
        BigDecimal ONE9 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE9, "ONE");
        BigDecimal ONE10 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE10, "ONE");
        BigDecimal ONE11 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE11, "ONE");
        Iterable $this$sortedByDescending$iv = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("公里", new Unit("length", new BigDecimal(1000))), TuplesKt.to("千米", new Unit("length", new BigDecimal(1000))), TuplesKt.to("km", new Unit("length", new BigDecimal(1000))), TuplesKt.to("米", new Unit("length", ONE)), TuplesKt.to("m", new Unit("length", ONE2)), TuplesKt.to("人民币", new Unit("cny", ONE3)), TuplesKt.to("RMB", new Unit("cny", ONE4)), TuplesKt.to("元", new Unit("cny", ONE5)), TuplesKt.to("块", new Unit("cny", ONE6)), TuplesKt.to("¥", new Unit("cny", ONE7)), TuplesKt.to("千克", new Unit("mass", new BigDecimal(1000))), TuplesKt.to("公斤", new Unit("mass", new BigDecimal(1000))), TuplesKt.to("kg", new Unit("mass", new BigDecimal(1000))), TuplesKt.to("克", new Unit("mass", ONE8)), TuplesKt.to("g", new Unit("mass", ONE9)), TuplesKt.to("小时", new Unit("time", new BigDecimal(3600))), TuplesKt.to("h", new Unit("time", new BigDecimal(3600))), TuplesKt.to("分钟", new Unit("time", new BigDecimal(60))), TuplesKt.to("min", new Unit("time", new BigDecimal(60))), TuplesKt.to("百分之", new Unit("percent", ONE10)), TuplesKt.to("%", new Unit("percent", ONE11))});
        UNITS = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.core.verify.Grounding$special$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it = (Pair) t2;
                Pair it2 = (Pair) t;
                return ComparisonsKt.compareValues(Integer.valueOf(((String) it.getFirst()).length()), Integer.valueOf(((String) it2.getFirst()).length()));
            }
        });
        APPROX_BEFORE = new Regex("(?:约|≈)\\s*[¥$€£]?\\s*$");
        MAX_ROUND_ERROR = new BigDecimal("0.05");
        HUNDRED = new BigDecimal(100);
        PLACEHOLDER = new Regex("(?<![A-Za-z])[A-Za-z](?![A-Za-z])");
        EMPHASIS = new Regex("\\*\\*|__|`");
        LIST_MARK = new Regex("^[ \\t]*(?:\\(?\\d{1,3}[.、)）:：]|（\\d{1,3}）|[①-⑳]|[-*•·])[ \\t]*");
        LABEL_VALUE = new Regex("^[^:：]{1,12}[:：]\\s*(.+)$");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0000J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/verify/Grounding$Num;", "", "value", "", "magnitude", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getMagnitude", "scaled", "getScaled", "matches", "", "screen", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class Num {
        private final String magnitude;
        private final String scaled;
        private final String value;

        public static /* synthetic */ Num copy$default(Num num, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = num.value;
            }
            if ((i & 2) != 0) {
                str2 = num.magnitude;
            }
            return num.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMagnitude() {
            return this.magnitude;
        }

        public final Num copy(String value, String magnitude) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(magnitude, "magnitude");
            return new Num(value, magnitude);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Num)) {
                return false;
            }
            Num num = (Num) other;
            return Intrinsics.areEqual(this.value, num.value) && Intrinsics.areEqual(this.magnitude, num.magnitude);
        }

        public int hashCode() {
            return (this.value.hashCode() * 31) + this.magnitude.hashCode();
        }

        public String toString() {
            return "Num(value=" + this.value + ", magnitude=" + this.magnitude + ")";
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0035  */
        public Num(String value, String magnitude) {
            String plainString;
            BigDecimal bigDecimalMovePointRight;
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(magnitude, "magnitude");
            this.value = value;
            this.magnitude = magnitude;
            BigDecimal v = StringsKt.toBigDecimalOrNull(this.value);
            if (v != null) {
                Integer num = (Integer) Grounding.MAGNITUDE.get(this.magnitude);
                if (num != null) {
                    int it = num.intValue();
                    bigDecimalMovePointRight = v.movePointRight(it);
                    bigDecimalMovePointRight = bigDecimalMovePointRight == null ? v : bigDecimalMovePointRight;
                }
                plainString = Grounding$$ExternalSyntheticBackportWithForwarding0.m(bigDecimalMovePointRight).toPlainString();
            } else {
                plainString = null;
            }
            this.scaled = plainString;
        }

        public final String getMagnitude() {
            return this.magnitude;
        }

        public final String getValue() {
            return this.value;
        }

        public final String getScaled() {
            return this.scaled;
        }

        public final boolean matches(Num screen) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            if (Intrinsics.areEqual(this.value, screen.value)) {
                if ((this.magnitude.length() == 0) || Intrinsics.areEqual(this.magnitude, screen.magnitude)) {
                    return true;
                }
            }
            return this.scaled != null && Intrinsics.areEqual(this.scaled, screen.scaled);
        }
    }

    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/verify/Grounding$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "Quote", "Number", HttpHeaders.DATE, "Token", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        Quote,
        Number,
        Date,
        Token;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/verify/Grounding$Claim;", "", "kind", "Lcom/mibot/core/verify/Grounding$Kind;", "text", "", "<init>", "(Lcom/mibot/core/verify/Grounding$Kind;Ljava/lang/String;)V", "getKind", "()Lcom/mibot/core/verify/Grounding$Kind;", "getText", "()Ljava/lang/String;", "visualOnly", "", "getVisualOnly", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Claim {
        private final Kind kind;
        private final String text;

        public static /* synthetic */ Claim copy$default(Claim claim, Kind kind, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                kind = claim.kind;
            }
            if ((i & 2) != 0) {
                str = claim.text;
            }
            return claim.copy(kind, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Claim copy(Kind kind, String text) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Claim(kind, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Claim)) {
                return false;
            }
            Claim claim = (Claim) other;
            return this.kind == claim.kind && Intrinsics.areEqual(this.text, claim.text);
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Claim(kind=" + this.kind + ", text=" + this.text + ")";
        }

        public Claim(Kind kind, String text) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            this.kind = kind;
            this.text = text;
        }

        public final Kind getKind() {
            return this.kind;
        }

        public final String getText() {
            return this.text;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0028  */
        /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
        public final boolean getVisualOnly() {
            boolean z;
            if (this.kind != Kind.Quote) {
                return false;
            }
            CharSequence $this$none$iv = this.text;
            for (int i = 0; i < $this$none$iv.length(); i++) {
                char element$iv = $this$none$iv.charAt(i);
                if (Character.isDigit(element$iv)) {
                    z = false;
                    if (z) {
                        return true;
                    }
                    return false;
                }
            }
            z = true;
            if (z) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/verify/Grounding$Result;", "", "found", "", "claims", "", "Lcom/mibot/core/verify/Grounding$Claim;", "unmatched", "anchored", "located", "items", "", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;ZZI)V", "getFound", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getClaims", "()Ljava/util/List;", "getUnmatched", "getAnchored", "()Z", "getLocated", "getItems", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        private final boolean anchored;
        private final List<Claim> claims;
        private final Boolean found;
        private final int items;
        private final boolean located;
        private final List<Claim> unmatched;

        public Result(Boolean found, List<Claim> claims, List<Claim> unmatched, boolean anchored, boolean located, int items) {
            Intrinsics.checkNotNullParameter(claims, "claims");
            Intrinsics.checkNotNullParameter(unmatched, "unmatched");
            this.found = found;
            this.claims = claims;
            this.unmatched = unmatched;
            this.anchored = anchored;
            this.located = located;
            this.items = items;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Result(Boolean bool, List list, List list2, boolean z, boolean z2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z3;
            int i3;
            if ((i2 & 16) == 0) {
                z3 = z2;
            } else {
                z3 = false;
            }
            if ((i2 & 32) == 0) {
                i3 = i;
            } else {
                i3 = 0;
            }
            this(bool, list, list2, z, z3, i3);
        }

        public final boolean getAnchored() {
            return this.anchored;
        }

        public final List<Claim> getClaims() {
            return this.claims;
        }

        public final Boolean getFound() {
            return this.found;
        }

        public final int getItems() {
            return this.items;
        }

        public final boolean getLocated() {
            return this.located;
        }

        public final List<Claim> getUnmatched() {
            return this.unmatched;
        }
    }

    private final boolean isCut(String line) {
        return StringsKt.endsWith$default(StringsKt.trimEnd((CharSequence) line).toString(), CUT, false, 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02af A[LOOP:5: B:86:0x0214->B:109:0x02af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x02c5 A[EDGE_INSN: B:132:0x02c5->B:111:0x02c5 BREAK  A[LOOP:5: B:86:0x0214->B:109:0x02af], SYNTHETIC] */
    public final boolean builtOnTruncated(String answer, List<String> screens) {
        Object obj;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        List quoted;
        boolean z5;
        Object element$iv;
        Iterator it;
        boolean z6;
        boolean z7;
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(screens, "screens");
        String a = canon(answer);
        List<String> $this$flatMap$iv = screens;
        Collection destination$iv$iv = new ArrayList();
        Iterator it2 = $this$flatMap$iv.iterator();
        while (it2.hasNext()) {
            Iterable list$iv$iv = StringsKt.lines(INSTANCE.canon((String) it2.next()));
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it3 = $this$filter$iv.iterator();
        while (true) {
            obj = null;
            i = 2;
            z = false;
            if (!it3.hasNext()) {
                break;
            }
            Object element$iv$iv = it3.next();
            String it4 = (String) element$iv$iv;
            if ((StringsKt.isBlank(it4) || StringsKt.startsWith$default(it4, APP_HEADER, false, 2, (Object) null)) ? false : true) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List raw = (List) destination$iv$iv2;
        Iterable $this$map$iv = quotes(a);
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv3.add(StringsKt.trim((CharSequence) p0).toString());
        }
        List quoted2 = (List) destination$iv$iv3;
        List $this$any$iv = quoted2;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            z2 = false;
        } else {
            Iterator it5 = $this$any$iv.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z2 = false;
                    break;
                }
                Object element$iv2 = it5.next();
                String q = (String) element$iv2;
                if (StringsKt.endsWith$default(q, CUT, false, 2, obj) && builtOnTruncated$onlyOnCutLines(raw, StringsKt.removeSuffix(q, (CharSequence) CUT))) {
                    z2 = true;
                    break;
                }
                obj = null;
            }
        }
        if (z2) {
            return true;
        }
        List $this$any$iv2 = quoted2;
        if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
            z3 = false;
        } else {
            Iterator it6 = $this$any$iv2.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    z3 = false;
                    break;
                }
                Object element$iv3 = it6.next();
                String q2 = (String) element$iv3;
                if (StringsKt.startsWith$default(q2, CUT, false, i, (Object) null) && builtOnTruncated$onlyOnHeadCutLines(raw, StringsKt.removeSuffix(StringsKt.removePrefix(q2, (CharSequence) CUT), (CharSequence) CUT))) {
                    z3 = true;
                    break;
                }
                i = 2;
            }
        }
        if (z3) {
            return true;
        }
        List $this$any$iv3 = quoted2;
        if (!($this$any$iv3 instanceof Collection) || !$this$any$iv3.isEmpty()) {
            Iterator it7 = $this$any$iv3.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    z4 = false;
                    break;
                }
                Object element$iv4 = it7.next();
                String p1 = (String) element$iv4;
                if (builtOnTruncated$onlyOnCutLines(raw, p1)) {
                    z4 = true;
                    break;
                }
            }
        } else {
            z4 = false;
        }
        if (z4) {
            return true;
        }
        for (Object element$iv5 : Regex.findAll$default(BEFORE_CUT, a, 0, 2, null)) {
            MatchResult m = (MatchResult) element$iv5;
            String cap = m.getGroupValues().get(1);
            Iterable $this$map$iv2 = StringsKt.getIndices(cap);
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            Iterator<Integer> it8 = $this$map$iv2.iterator();
            while (it8.hasNext()) {
                int item$iv$iv2 = ((IntIterator) it8).nextInt();
                String a2 = a;
                String a3 = cap.substring(item$iv$iv2);
                Intrinsics.checkNotNullExpressionValue(a3, "substring(...)");
                destination$iv$iv4.add(a3);
                a = a2;
            }
            String a4 = a;
            Iterable $this$firstOrNull$iv = (List) destination$iv$iv4;
            int $i$f$firstOrNull = 0;
            Iterator it9 = $this$firstOrNull$iv.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    quoted = quoted2;
                    z5 = false;
                    element$iv = null;
                    break;
                }
                element$iv = it9.next();
                String t = (String) element$iv;
                Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                int $i$f$firstOrNull2 = $i$f$firstOrNull;
                if (INSTANCE.norm(t).length() >= 2) {
                    List $this$any$iv4 = raw;
                    if (($this$any$iv4 instanceof Collection) && $this$any$iv4.isEmpty()) {
                        it = it9;
                        quoted = quoted2;
                        z5 = false;
                        z7 = false;
                    } else {
                        Iterator it10 = $this$any$iv4.iterator();
                        while (true) {
                            if (!it10.hasNext()) {
                                it = it9;
                                quoted = quoted2;
                                z5 = false;
                                z7 = false;
                                break;
                            }
                            Object element$iv6 = it10.next();
                            Iterable $this$any$iv5 = $this$any$iv4;
                            Iterator it11 = it10;
                            it = it9;
                            quoted = quoted2;
                            z5 = false;
                            if (StringsKt.contains$default((CharSequence) INSTANCE.norm((String) element$iv6), (CharSequence) INSTANCE.norm(t), false, 2, (Object) null)) {
                                z7 = true;
                                break;
                            }
                            quoted2 = quoted;
                            $this$any$iv4 = $this$any$iv5;
                            it10 = it11;
                            it9 = it;
                        }
                    }
                    if (z7) {
                        z6 = true;
                    }
                    if (z6) {
                        break;
                    }
                    $this$firstOrNull$iv = $this$firstOrNull$iv2;
                    quoted2 = quoted;
                    $i$f$firstOrNull = $i$f$firstOrNull2;
                    it9 = it;
                } else {
                    it = it9;
                    quoted = quoted2;
                    z5 = false;
                }
                z6 = z5;
                if (z6) {
                    break;
                    break;
                }
                $this$firstOrNull$iv = $this$firstOrNull$iv2;
                quoted2 = quoted;
                $i$f$firstOrNull = $i$f$firstOrNull2;
                it9 = it;
            }
            String tail = (String) element$iv;
            if ((tail == null || !builtOnTruncated$onlyOnCutLines(raw, tail)) ? z5 : true) {
                return true;
            }
            z = z5;
            quoted2 = quoted;
            a = a4;
        }
        return z;
    }

    private static final boolean builtOnTruncated$onlyOnCutLines(List<String> list, String piece) throws IOException {
        boolean z;
        String p = INSTANCE.norm(piece);
        if (p.length() < 2) {
            return false;
        }
        List<String> $this$filter$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (StringsKt.contains$default((CharSequence) INSTANCE.norm(it), (CharSequence) p, false, 2, (Object) null)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable hits = (List) destination$iv$iv;
        if (((Collection) hits).isEmpty()) {
            return false;
        }
        Iterable $this$all$iv = hits;
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            z = true;
        } else {
            for (Object element$iv : $this$all$iv) {
                String l = (String) element$iv;
                if (!(INSTANCE.isCut(l) && StringsKt.endsWith$default(INSTANCE.norm(StringsKt.removeSuffix(StringsKt.trimEnd((CharSequence) l).toString(), (CharSequence) CUT)), p, false, 2, (Object) null))) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    private static final boolean builtOnTruncated$onlyOnHeadCutLines(List<String> list, String piece) throws IOException {
        boolean z;
        String p = INSTANCE.norm(piece);
        if (p.length() < 2) {
            return false;
        }
        List<String> $this$filter$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (StringsKt.contains$default((CharSequence) INSTANCE.norm(it), (CharSequence) p, false, 2, (Object) null)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable hits = (List) destination$iv$iv;
        if (((Collection) hits).isEmpty()) {
            return false;
        }
        Iterable $this$all$iv = hits;
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            z = true;
        } else {
            for (Object element$iv : $this$all$iv) {
                String l = (String) element$iv;
                if (!(StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) l).toString(), CUT, false, 2, (Object) null) && StringsKt.startsWith$default(INSTANCE.norm(StringsKt.removePrefix(StringsKt.trimStart((CharSequence) l).toString(), (CharSequence) CUT)), p, false, 2, (Object) null))) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    public final String stripRefs(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return FOOTNOTE.replace(REF_CITATION.replace(s, StringUtils.SPACE), StringUtils.SPACE);
    }

    private final String canon(String s) {
        String strNormalize = Normalizer.normalize(s, Normalizer.Form.NFKC);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        return stripRefs(MARKUP.replace(ZERO_WIDTH.replace(strNormalize, ""), ""));
    }

    private final String norm(String s) throws IOException {
        String $this$filterTo$iv$iv = s;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isLetterOrDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
        return $this$filter$iv;
    }

    private final List<String> quotes(String s) {
        return SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(QUOTED, s, 0, 2, null), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.quotes$lambda$15((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String quotes$lambda$15(MatchResult m) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(m, "m");
        Iterable $this$firstOrNull$iv = CollectionsKt.drop(m.getGroupValues(), 1);
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            String it2 = (String) element$iv;
            if (it2.length() > 0) {
                return (String) element$iv;
            }
        }
        element$iv = null;
        return (String) element$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Num num(MatchResult m) {
        String raw = m.getValue().substring(0, m.getValue().length() - m.getGroupValues().get(1).length());
        Intrinsics.checkNotNullExpressionValue(raw, "substring(...)");
        return new Num(THOUSANDS.matches(raw) ? StringsKt.replace$default(raw, ",", "", false, 4, (Object) null) : raw, StringsKt.trim((CharSequence) m.getGroupValues().get(1)).toString());
    }

    /* JADX INFO: renamed from: com.mibot.core.verify.Grounding$numbers$1, reason: invalid class name */
    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<MatchResult, Num> {
        AnonymousClass1(Object obj) {
            super(1, obj, Grounding.class, "num", "num(Lkotlin/text/MatchResult;)Lcom/mibot/core/verify/Grounding$Num;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Num invoke(MatchResult p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((Grounding) this.receiver).num(p0);
        }
    }

    private final List<Num> numbers(String s) {
        return SequencesKt.toList(SequencesKt.map(Regex.findAll$default(NUMBER, s, 0, 2, null), new AnonymousClass1(this)));
    }

    private final List<Num> valueNumbers(final String s, final Set<String> known) {
        return SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(NUMBER, s, 0, 2, null), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.valueNumbers$lambda$17(known, s, (MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x007b  */
    public static final Num valueNumbers$lambda$17(Set $known, String $s, MatchResult m) {
        boolean unit;
        Intrinsics.checkNotNullParameter(m, "m");
        Num n = INSTANCE.num(m);
        if (n.getScaled() != null && $known.contains(n.getScaled())) {
            return null;
        }
        boolean z = true;
        String after = $s.substring(m.getRange().getLast() + 1, Math.min($s.length(), m.getRange().getLast() + 9));
        Intrinsics.checkNotNullExpressionValue(after, "substring(...)");
        if ((n.getMagnitude().length() > 0) || UNIT_AFTER.containsMatchIn(after)) {
            unit = true;
        } else {
            Regex regex = CURRENCY_BEFORE;
            String strSubstring = $s.substring(0, m.getRange().getFirst());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (regex.containsMatchIn(strSubstring)) {
                unit = true;
            } else {
                unit = false;
            }
        }
        boolean decimal = StringsKt.contains$default((CharSequence) n.getValue(), '.', false, 2, (Object) null);
        boolean z2 = StringsKt.substringBefore$default(StringsKt.substringBefore$default(n.getValue(), '.', (String) null, 2, (Object) null), AbstractJsonLexerKt.COMMA, (String) null, 2, (Object) null).length() >= 3;
        if (!unit && !decimal && !z2) {
            z = false;
        }
        if (z) {
            return n;
        }
        return null;
    }

    private final List<String> components(String s) {
        return SequencesKt.toList(SequencesKt.map(Regex.findAll$default(DIGITS, s, 0, 2, null), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.components$lambda$19((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String components$lambda$19(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strTrimStart = StringsKt.trimStart(it.getValue(), '0');
        if (strTrimStart.length() == 0) {
            strTrimStart = "0";
        }
        return strTrimStart;
    }

    private final boolean isAsciiLetter(char $this$isAsciiLetter) {
        if ('a' <= $this$isAsciiLetter && $this$isAsciiLetter < '{') {
            return true;
        }
        return 'A' <= $this$isAsciiLetter && $this$isAsciiLetter < '[';
    }

    private final boolean isAsciiAlnum(char $this$isAsciiAlnum) {
        if (isAsciiLetter($this$isAsciiAlnum)) {
            return true;
        }
        return '0' <= $this$isAsciiAlnum && $this$isAsciiAlnum < ':';
    }

    private final boolean wholeToken(String s, int start, int end) {
        Character orNull = StringsKt.getOrNull(s, start - 1);
        if (orNull != null && isAsciiAlnum(orNull.charValue())) {
            return false;
        }
        int i = end;
        while (i < s.length() && isAsciiLetter(s.charAt(i))) {
            i++;
        }
        if (i != end && i != s.length()) {
            char cCharAt = s.charAt(i);
            if ('0' <= cCharAt && cCharAt < ':') {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ Set hitLines$default(Grounding grounding, String str, String str2, String str3, LocalDate localDate, int i, Object obj) {
        if ((i & 8) != 0) {
            localDate = null;
        }
        return grounding.hitLines(str, str2, str3, localDate);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x037e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0388  */
    /* JADX WARN: Code duplicated, block: B:110:0x039c A[LOOP:8: B:105:0x0382->B:110:0x039c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:114:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:117:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:118:0x03af  */
    /* JADX WARN: Code duplicated, block: B:154:0x0447  */
    /* JADX WARN: Code duplicated, block: B:179:0x044a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x039f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x039a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x033a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0355  */
    public final Set<Integer> hitLines(String goal, String answer, String text, LocalDate today) throws IOException {
        List<String> list;
        Iterable $this$filter$iv;
        boolean z;
        boolean z2;
        int $i$f$any;
        boolean z3;
        Line line;
        Iterable $this$any$iv;
        int $i$f$any2;
        boolean zContains;
        boolean z4;
        boolean z5;
        List v;
        boolean z6;
        Iterable $this$any$iv2;
        Iterator it;
        boolean z7;
        Iterator it2;
        List it3;
        boolean z8;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(text, "text");
        Result r = check(goal, answer, CollectionsKt.listOf(text), today);
        Iterable $this$filter$iv2 = r.getClaims();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv2) {
            Claim it4 = (Claim) element$iv$iv;
            if (!r.getUnmatched().contains(it4)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List ok = (List) destination$iv$iv;
        if (ok.isEmpty()) {
            return SetsKt.emptySet();
        }
        List $this$filter$iv3 = ok;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv3) {
            Claim it5 = (Claim) element$iv$iv2;
            if (it5.getKind() == Kind.Quote) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable<Claim> $this$flatMap$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Claim q : $this$flatMap$iv) {
            Iterable<String> list$iv$iv = StringsKt.split$default((CharSequence) q.getText(), new String[]{CUT}, false, 0, 6, (Object) null);
            int $i$f$flatMap = 0;
            Collection destination$iv$iv4 = new ArrayList();
            for (String it6 : list$iv$iv) {
                Iterable $this$flatMap$iv2 = list$iv$iv;
                CollectionsKt.addAll(destination$iv$iv4, PIECE_BREAK.split(it6, 0));
                list$iv$iv = $this$flatMap$iv2;
                $i$f$flatMap = $i$f$flatMap;
                r = r;
            }
            CollectionsKt.addAll(destination$iv$iv3, (List) destination$iv$iv4);
        }
        Iterable $this$map$iv = (List) destination$iv$iv3;
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv5.add(norm(p0));
        }
        Iterable $this$filter$iv4 = (List) destination$iv$iv5;
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv4) {
            String it7 = (String) element$iv$iv3;
            if (it7.length() >= 2) {
                destination$iv$iv6.add(element$iv$iv3);
            }
        }
        List pieces = (List) destination$iv$iv6;
        List<String> listLines = StringsKt.lines(canon(text));
        Iterable $this$filter$iv5 = CollectionsKt.getIndices(listLines);
        Collection destination$iv$iv7 = new ArrayList();
        for (Integer num : $this$filter$iv5) {
            int i = num.intValue();
            String l = listLines.get(i);
            if (StringsKt.isBlank(l)) {
                list = listLines;
                $this$filter$iv = $this$filter$iv5;
            } else {
                list = listLines;
                $this$filter$iv = $this$filter$iv5;
                if (!StringsKt.startsWith$default(l, APP_HEADER, false, 2, (Object) null)) {
                    Line line2 = (Line) CollectionsKt.single((List) INSTANCE.lines(CollectionsKt.listOf(l)));
                    List $this$any$iv3 = pieces;
                    int $i$f$any3 = 0;
                    if (($this$any$iv3 instanceof Collection) && $this$any$iv3.isEmpty()) {
                        pieces = pieces;
                        z2 = false;
                        $i$f$any = 0;
                    } else {
                        Iterator it8 = $this$any$iv3.iterator();
                        while (true) {
                            if (it8.hasNext()) {
                                Object element$iv = it8.next();
                                String it9 = (String) element$iv;
                                pieces = pieces;
                                Iterator it10 = it8;
                                Iterable $this$any$iv4 = $this$any$iv3;
                                int $i$f$any4 = $i$f$any3;
                                z2 = false;
                                if (StringsKt.contains$default((CharSequence) line2.getText(), (CharSequence) it9, false, 2, (Object) null)) {
                                    $i$f$any = 1;
                                } else {
                                    $i$f$any3 = $i$f$any4;
                                    it8 = it10;
                                    pieces = pieces;
                                    $this$any$iv3 = $this$any$iv4;
                                }
                            } else {
                                pieces = pieces;
                                z2 = false;
                                $i$f$any = 0;
                            }
                        }
                    }
                    if ($i$f$any == 0) {
                        List $this$any$iv5 = ok;
                        int $i$f$any5 = 0;
                        if (($this$any$iv5 instanceof Collection) && $this$any$iv5.isEmpty()) {
                            z3 = true;
                        } else {
                            Iterator it11 = $this$any$iv5.iterator();
                            while (true) {
                                if (it11.hasNext()) {
                                    Object element$iv2 = it11.next();
                                    Claim c = (Claim) element$iv2;
                                    switch (WhenMappings.$EnumSwitchMapping$0[c.getKind().ordinal()]) {
                                        case 1:
                                            line = line2;
                                            $this$any$iv = $this$any$iv5;
                                            $i$f$any2 = $i$f$any5;
                                            z3 = true;
                                            zContains = false;
                                            break;
                                        case 2:
                                            $this$any$iv = $this$any$iv5;
                                            $i$f$any2 = $i$f$any5;
                                            Num n = (Num) CollectionsKt.firstOrNull((List) INSTANCE.numbers(c.getText()));
                                            if (n != null) {
                                                Iterable $this$any$iv6 = line2.getNums();
                                                line = line2;
                                                if (($this$any$iv6 instanceof Collection) && ((Collection) $this$any$iv6).isEmpty()) {
                                                    z4 = false;
                                                } else {
                                                    Iterator it12 = $this$any$iv6.iterator();
                                                    while (true) {
                                                        if (it12.hasNext()) {
                                                            Object element$iv3 = it12.next();
                                                            Iterator it13 = it12;
                                                            Num p1 = (Num) element$iv3;
                                                            if (n.matches(p1)) {
                                                                z4 = true;
                                                            } else {
                                                                it12 = it13;
                                                            }
                                                        } else {
                                                            z4 = false;
                                                        }
                                                    }
                                                }
                                                z3 = true;
                                                if (z4) {
                                                    zContains = true;
                                                }
                                            } else {
                                                line = line2;
                                                z3 = true;
                                            }
                                            zContains = false;
                                            break;
                                        case 3:
                                            $this$any$iv = $this$any$iv5;
                                            $i$f$any2 = $i$f$any5;
                                            List<String> listComponents = INSTANCE.components(c.getText());
                                            if (!listComponents.isEmpty()) {
                                                Iterable $this$any$iv7 = CollectionsKt.windowed$default(line2.getDigits(), listComponents.size(), 0, false, 6, null);
                                                if (($this$any$iv7 instanceof Collection) && ((Collection) $this$any$iv7).isEmpty()) {
                                                    z8 = false;
                                                } else {
                                                    Iterator it14 = $this$any$iv7.iterator();
                                                    while (true) {
                                                        if (it14.hasNext()) {
                                                            Object element$iv4 = it14.next();
                                                            Iterator it15 = it14;
                                                            List it16 = (List) element$iv4;
                                                            if (Intrinsics.areEqual(it16, listComponents)) {
                                                                z8 = true;
                                                            } else {
                                                                it14 = it15;
                                                            }
                                                        } else {
                                                            z8 = false;
                                                        }
                                                    }
                                                }
                                                z5 = z8;
                                                if (z5) {
                                                    line = line2;
                                                    z3 = true;
                                                    zContains = true;
                                                } else {
                                                    v = CollectionsKt.drop(INSTANCE.components(c.getText()), 1);
                                                    if (v.size() == 2) {
                                                        $this$any$iv2 = CollectionsKt.windowed$default(line2.getDigits(), 2, 0, false, 6, null);
                                                        if (($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                                                            it = $this$any$iv2.iterator();
                                                            while (true) {
                                                                if (it.hasNext()) {
                                                                    Object element$iv5 = it.next();
                                                                    it2 = it;
                                                                    it3 = (List) element$iv5;
                                                                    if (Intrinsics.areEqual(it3, v)) {
                                                                        z7 = true;
                                                                    } else {
                                                                        it = it2;
                                                                    }
                                                                } else {
                                                                    z7 = false;
                                                                }
                                                            }
                                                        } else {
                                                            z7 = false;
                                                        }
                                                        if (z7) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    if (z6) {
                                                        line = line2;
                                                        z3 = true;
                                                        zContains = true;
                                                    } else {
                                                        line = line2;
                                                        z3 = true;
                                                        zContains = false;
                                                    }
                                                }
                                                break;
                                            }
                                            if (z5) {
                                                v = CollectionsKt.drop(INSTANCE.components(c.getText()), 1);
                                                if (v.size() == 2) {
                                                    $this$any$iv2 = CollectionsKt.windowed$default(line2.getDigits(), 2, 0, false, 6, null);
                                                    if ($this$any$iv2 instanceof Collection) {
                                                        it = $this$any$iv2.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                Object element$iv6 = it.next();
                                                                it2 = it;
                                                                it3 = (List) element$iv6;
                                                                if (Intrinsics.areEqual(it3, v)) {
                                                                    z7 = true;
                                                                } else {
                                                                    it = it2;
                                                                }
                                                            } else {
                                                                z7 = false;
                                                            }
                                                        }
                                                    } else {
                                                        it = $this$any$iv2.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                Object element$iv7 = it.next();
                                                                it2 = it;
                                                                it3 = (List) element$iv7;
                                                                if (Intrinsics.areEqual(it3, v)) {
                                                                    z7 = true;
                                                                } else {
                                                                    it = it2;
                                                                }
                                                            } else {
                                                                z7 = false;
                                                            }
                                                        }
                                                    }
                                                    if (z7) {
                                                        z6 = true;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                } else {
                                                    z6 = false;
                                                }
                                                if (z6) {
                                                    line = line2;
                                                    z3 = true;
                                                    zContains = true;
                                                } else {
                                                    line = line2;
                                                    z3 = true;
                                                    zContains = false;
                                                }
                                            } else {
                                                line = line2;
                                                z3 = true;
                                                zContains = true;
                                            }
                                            break;
                                        case 4:
                                            Set<String> tokens = line2.getTokens();
                                            $this$any$iv = $this$any$iv5;
                                            $i$f$any2 = $i$f$any5;
                                            String lowerCase = c.getText().toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                            line = line2;
                                            zContains = tokens.contains(lowerCase);
                                            z3 = true;
                                            break;
                                        default:
                                            throw new NoWhenBranchMatchedException();
                                    }
                                    if (zContains) {
                                        z2 = z3;
                                    } else {
                                        $this$any$iv5 = $this$any$iv;
                                        $i$f$any5 = $i$f$any2;
                                        line2 = line;
                                    }
                                } else {
                                    z3 = true;
                                    z2 = false;
                                }
                            }
                        }
                        if (!z2) {
                            z = false;
                        }
                    } else {
                        z3 = true;
                    }
                    z = z3;
                }
                if (z) {
                    destination$iv$iv7.add(num);
                }
                listLines = list;
                $this$filter$iv5 = $this$filter$iv;
                pieces = pieces;
            }
            z = false;
            if (z) {
                destination$iv$iv7.add(num);
            }
            listLines = list;
            $this$filter$iv5 = $this$filter$iv;
            pieces = pieces;
        }
        return CollectionsKt.toSet((List) destination$iv$iv7);
    }

    private final List<Num> screenNumbers(final String s) {
        return SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(NUMBER, s, 0, 2, null), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.screenNumbers$lambda$36(s, (MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Num screenNumbers$lambda$36(String $s, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        Num n = INSTANCE.num(m);
        if (INSTANCE.wholeToken($s, m.getRange().getFirst(), (m.getRange().getFirst() + m.getValue().length()) - m.getGroupValues().get(1).length())) {
            return n;
        }
        return null;
    }

    private final List<String> screenComponents(final String s) {
        return SequencesKt.toList(SequencesKt.map(SequencesKt.filter(Regex.findAll$default(DIGITS, s, 0, 2, null), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Grounding.screenComponents$lambda$37(s, (MatchResult) obj));
            }
        }), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.screenComponents$lambda$39((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean screenComponents$lambda$37(String $s, MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.wholeToken($s, it.getRange().getFirst(), it.getRange().getLast() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String screenComponents$lambda$39(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strTrimStart = StringsKt.trimStart(it.getValue(), '0');
        if (strTrimStart.length() == 0) {
            strTrimStart = "0";
        }
        return strTrimStart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/verify/Grounding$Line;", "", "text", "", "nums", "", "Lcom/mibot/core/verify/Grounding$Num;", "digits", "tokens", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Set;)V", "getText", "()Ljava/lang/String;", "getNums", "()Ljava/util/List;", "getDigits", "getTokens", "()Ljava/util/Set;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Line {
        private final List<String> digits;
        private final List<Num> nums;
        private final String text;
        private final Set<String> tokens;

        public Line(String text, List<Num> nums, List<String> digits, Set<String> tokens) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(nums, "nums");
            Intrinsics.checkNotNullParameter(digits, "digits");
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            this.text = text;
            this.nums = nums;
            this.digits = digits;
            this.tokens = tokens;
        }

        public final List<String> getDigits() {
            return this.digits;
        }

        public final List<Num> getNums() {
            return this.nums;
        }

        public final String getText() {
            return this.text;
        }

        public final Set<String> getTokens() {
            return this.tokens;
        }
    }

    private final Set<String> alnumRuns(String s) {
        return SequencesKt.toSet(SequencesKt.map(Regex.findAll$default(ALNUM_RUN, s, 0, 2, null), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.alnumRuns$lambda$40((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String alnumRuns$lambda$40(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String lowerCase = it.getValue().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final Pair<List<String>, String> idTokens(final String s) {
        Iterable ids = SequencesKt.toList(SequencesKt.distinct(SequencesKt.mapNotNull(SequencesKt.filterNot(Regex.findAll$default(NUMBER, s, 0, 2, null), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Grounding.idTokens$lambda$41(s, (MatchResult) obj));
            }
        }), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.idTokens$lambda$42(s, (MatchResult) obj);
            }
        })));
        Object t = s;
        Iterable $this$forEach$iv = ids;
        for (Object element$iv : $this$forEach$iv) {
            IntRange r = (IntRange) element$iv;
            t = StringsKt.replaceRange((CharSequence) t, r, StringsKt.repeat(StringUtils.SPACE, (r.getLast() - r.getFirst()) + 1)).toString();
        }
        Iterable $this$map$iv = ids;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            IntRange it = (IntRange) item$iv$iv;
            destination$iv$iv.add(StringsKt.substring(s, it));
        }
        return TuplesKt.to((List) destination$iv$iv, t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean idTokens$lambda$41(String $s, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return INSTANCE.wholeToken($s, m.getRange().getFirst(), (m.getRange().getFirst() + m.getValue().length()) - m.getGroupValues().get(1).length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntRange idTokens$lambda$42(String $s, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        int a = m.getRange().getFirst();
        int b = m.getRange().getLast() + 1;
        while (a > 0 && INSTANCE.isAsciiAlnum($s.charAt(a - 1))) {
            a--;
        }
        while (b < $s.length() && INSTANCE.isAsciiAlnum($s.charAt(b))) {
            b++;
        }
        return RangesKt.until(a, b);
    }

    private final List<Line> lines(List<String> screens) {
        List<String> $this$flatMap$iv = screens;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$flatMap$iv.iterator();
        while (it.hasNext()) {
            Iterable list$iv$iv = StringsKt.lines(INSTANCE.canon((String) it.next()));
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            boolean z = false;
            if (!StringsKt.isBlank(it2) && !StringsKt.startsWith$default(it2, APP_HEADER, false, 2, (Object) null)) {
                z = true;
            }
            if (z) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it3 = (String) item$iv$iv;
            destination$iv$iv3.add(new Line(INSTANCE.norm(it3), INSTANCE.screenNumbers(it3), INSTANCE.screenComponents(it3), INSTANCE.alnumRuns(it3)));
        }
        return (List) destination$iv$iv3;
    }

    public final boolean quoteInReads(String quote, List<String> screens) {
        char c;
        List ls;
        char c2;
        boolean z;
        Intrinsics.checkNotNullParameter(quote, "quote");
        Intrinsics.checkNotNullParameter(screens, "screens");
        List ls2 = lines(screens);
        Iterable $this$map$iv = StringsKt.lines(canon(quote));
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(norm(p0));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            c = 2;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            String it2 = (String) element$iv$iv;
            if (it2.length() >= 2) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$any$iv = (List) destination$iv$iv2;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String q = (String) element$iv;
            List $this$any$iv2 = ls2;
            if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                ls = ls2;
                c2 = c;
                z = false;
            } else {
                Iterator it3 = $this$any$iv2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        ls = ls2;
                        c2 = c;
                        z = false;
                        break;
                    }
                    Object element$iv2 = it3.next();
                    Line it4 = (Line) element$iv2;
                    ls = ls2;
                    c2 = 2;
                    if (StringsKt.contains$default((CharSequence) it4.getText(), (CharSequence) q, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                    c = 2;
                    ls2 = ls;
                }
            }
            if (z) {
                return true;
            }
            c = c2;
            ls2 = ls;
        }
        return false;
    }

    public final Boolean found(String goal, String answer, List<String> screens) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(screens, "screens");
        return check$default(this, goal, answer, screens, null, 8, null).getFound();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5 A[LOOP:0: B:31:0x00bf->B:33:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:47:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r1.equals("昨天") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r1.equals("明天") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r1.equals("今日") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r1.equals("今天") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(r17.minusDays(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(r17.plusDays(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        if (r1.equals("昨日") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        if (r1.equals("明日") == false) goto L30;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List<LocalDate> resolve(MatchResult word, LocalDate today) {
        DayOfWeek dow;
        Collection destination$iv$iv;
        Iterator<Long> it;
        Collection destination$iv$iv2;
        LocalDate it2;
        boolean z;
        String value = word.getValue();
        switch (value.hashCode()) {
            case 648095:
                break;
            case 651355:
                break;
            case 689883:
                if (value.equals("后天")) {
                    return CollectionsKt.listOf(today.plusDays(2L));
                }
                String c = StringsKt.replace$default(word.getGroupValues().get(1), "天", "日", false, 4, (Object) null);
                dow = DayOfWeek.of(StringsKt.indexOf$default((CharSequence) WEEKDAY_CHARS, c, 0, false, 6, (Object) null) + 1);
                Iterable $this$map$iv = new LongRange(-1L, 7L);
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                it = $this$map$iv.iterator();
                while (it.hasNext()) {
                    long item$iv$iv = ((LongIterator) it).nextLong();
                    destination$iv$iv.add(today.plusDays(item$iv$iv));
                }
                Iterable $this$filter$iv = (List) destination$iv$iv;
                destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    it2 = (LocalDate) element$iv$iv;
                    if (it2.getDayOfWeek() == dow) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                return (List) destination$iv$iv2;
            case 832731:
                break;
            case 833537:
                break;
            case 835991:
                break;
            case 836797:
                break;
            default:
                String c2 = StringsKt.replace$default(word.getGroupValues().get(1), "天", "日", false, 4, (Object) null);
                dow = DayOfWeek.of(StringsKt.indexOf$default((CharSequence) WEEKDAY_CHARS, c2, 0, false, 6, (Object) null) + 1);
                Iterable $this$map$iv2 = new LongRange(-1L, 7L);
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                it = $this$map$iv2.iterator();
                while (it.hasNext()) {
                    long item$iv$iv2 = ((LongIterator) it).nextLong();
                    destination$iv$iv.add(today.plusDays(item$iv$iv2));
                }
                Iterable $this$filter$iv2 = (List) destination$iv$iv;
                destination$iv$iv2 = new ArrayList();
                while (r9.hasNext()) {
                    it2 = (LocalDate) element$iv$iv;
                    if (it2.getDayOfWeek() == dow) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                return (List) destination$iv$iv2;
        }
    }

    private final Triple<Integer, Integer, Integer> dateParts(String d) {
        if (StringsKt.contains$default((CharSequence) d, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
            return null;
        }
        List c = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(DIGITS, d, 0, 2, null), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(Grounding.dateParts$lambda$54((MatchResult) obj));
            }
        }));
        if (c.size() == 3 && ((Number) c.get(0)).intValue() >= 1000) {
            return new Triple<>(c.get(0), c.get(1), c.get(2));
        }
        if (c.size() != 2 || new Regex("^\\d{4}").containsMatchIn(StringsKt.trim((CharSequence) d).toString())) {
            return null;
        }
        return new Triple<>(null, c.get(0), c.get(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int dateParts$lambda$54(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.parseInt(it.getValue());
    }

    /* JADX WARN: Code duplicated, block: B:56:0x01e3 A[LOOP:4: B:40:0x01ad->B:56:0x01e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ec A[EDGE_INSN: B:75:0x01ec->B:59:0x01ec BREAK  A[LOOP:4: B:40:0x01ad->B:56:0x01e3], SYNTHETIC] */
    private final Set<String> clockDates(String body, String basis, List<String> said, final LocalDate today) {
        Iterable $this$mapNotNull$iv;
        int $i$f$mapNotNull;
        String quotedOrRead;
        Iterable $this$mapNotNullTo$iv$iv;
        boolean z;
        boolean z2;
        String it;
        boolean z3;
        String str;
        if (today == null) {
            return SetsKt.emptySet();
        }
        List<String> $this$flatMap$iv = said;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            String t = (String) element$iv$iv;
            Iterable list$iv$iv = SequencesKt.toList(SequencesKt.flatMapIterable(Regex.findAll$default(RELATIVE_DAY, t, 0, 2, null), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Grounding.clockDates$lambda$56$lambda$55(today, (MatchResult) obj);
                }
            }));
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Set meant = CollectionsKt.toSet((List) destination$iv$iv);
        if (meant.isEmpty()) {
            return SetsKt.emptySet();
        }
        String plain = QUOTED.replace(body, new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.clockDates$lambda$57((MatchResult) obj);
            }
        });
        String quotedOrRead2 = CollectionsKt.joinToString$default(quotes(body), StringUtils.LF, null, null, 0, null, null, 62, null) + StringUtils.LF + basis;
        Iterable $this$flatMap$iv2 = StringsKt.lines(plain);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$flatMap$iv2) {
            String it2 = (String) element$iv$iv2;
            Iterable list$iv$iv2 = SequencesKt.toList(Regex.findAll$default(DATE, it2, 0, 2, null));
            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv2);
            plain = plain;
        }
        Iterable $this$mapNotNull$iv2 = (List) destination$iv$iv2;
        int $i$f$mapNotNull2 = 0;
        Collection destination$iv$iv3 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNull$iv2;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv2) {
            MatchResult m = (MatchResult) element$iv$iv$iv;
            String text = StringsKt.trim((CharSequence) m.getValue()).toString();
            Triple<Integer, Integer, Integer> tripleDateParts = INSTANCE.dateParts(text);
            if (tripleDateParts == null) {
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                $i$f$mapNotNull = $i$f$mapNotNull2;
                quotedOrRead = quotedOrRead2;
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                str = null;
            } else {
                Integer y = tripleDateParts.component1();
                int mo = tripleDateParts.component2().intValue();
                int d = tripleDateParts.component3().intValue();
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                $i$f$mapNotNull = $i$f$mapNotNull2;
                quotedOrRead = quotedOrRead2;
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                Iterator it3 = Regex.findAll$default(DATE, quotedOrRead2, 0, 2, null).iterator();
                while (true) {
                    z = true;
                    if (!it3.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Object element$iv = it3.next();
                    MatchResult it4 = (MatchResult) element$iv;
                    if (Intrinsics.areEqual(StringsKt.trim((CharSequence) it4.getValue()).toString(), text)) {
                        z2 = true;
                        break;
                    }
                }
                if (z2) {
                    str = null;
                } else {
                    String it5 = text;
                    Set $this$any$iv = meant;
                    if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                        z = false;
                    } else {
                        Iterator it6 = $this$any$iv.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                z = false;
                                break;
                            }
                            Object element$iv2 = it6.next();
                            LocalDate it7 = (LocalDate) element$iv2;
                            if (it7.getMonthValue() == mo && it7.getDayOfMonth() == d) {
                                if (y != null) {
                                    it = it5;
                                    if (it7.getYear() == y.intValue()) {
                                    }
                                    if (z3) {
                                        break;
                                    }
                                    it5 = it;
                                } else {
                                    it = it5;
                                }
                                z3 = true;
                                if (z3) {
                                    break;
                                    break;
                                }
                                it5 = it;
                            } else {
                                it = it5;
                            }
                            z3 = false;
                            if (z3) {
                                break;
                                break;
                            }
                            it5 = it;
                        }
                    }
                    str = z ? text : null;
                }
            }
            if (str != null) {
                destination$iv$iv3.add(str);
            }
            $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            $i$f$mapNotNull2 = $i$f$mapNotNull;
            quotedOrRead2 = quotedOrRead;
        }
        return CollectionsKt.toSet((List) destination$iv$iv3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable clockDates$lambda$56$lambda$55(LocalDate $today, MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.resolve(it, $today);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence clockDates$lambda$57(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.repeat(StringUtils.SPACE, it.getValue().length());
    }

    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/verify/Grounding$Unit;", "", "dimension", "", "factor", "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;)V", "getDimension", "()Ljava/lang/String;", "getFactor", "()Ljava/math/BigDecimal;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Unit {
        private final String dimension;
        private final BigDecimal factor;

        public Unit(String dimension, BigDecimal factor) {
            Intrinsics.checkNotNullParameter(dimension, "dimension");
            Intrinsics.checkNotNullParameter(factor, "factor");
            this.dimension = dimension;
            this.factor = factor;
        }

        public final String getDimension() {
            return this.dimension;
        }

        public final BigDecimal getFactor() {
            return this.factor;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    private final Unit unitOf(String before, String after) {
        Object element$iv;
        Object element$iv2;
        boolean z;
        boolean z2;
        boolean z3;
        Unit unit;
        Iterable $this$firstOrNull$iv = UNITS;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!Intrinsics.areEqual(before, (String) ((Pair) element$iv).component1()));
        Pair pair = (Pair) element$iv;
        if (pair != null && (unit = (Unit) pair.getSecond()) != null) {
            return unit;
        }
        Iterable $this$firstOrNull$iv2 = UNITS;
        Iterator it2 = $this$firstOrNull$iv2.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv2 = null;
                break;
            }
            element$iv2 = it2.next();
            String k = (String) ((Pair) element$iv2).component1();
            String $this$all$iv = k;
            int i = 0;
            while (true) {
                if (i >= $this$all$iv.length()) {
                    z = true;
                    break;
                }
                char element$iv3 = $this$all$iv.charAt(i);
                if (!INSTANCE.isAsciiLetter(element$iv3)) {
                    z = false;
                    break;
                }
                i++;
            }
            if (StringsKt.startsWith(after, k, z)) {
                CharSequence $this$any$iv = StringsKt.take(StringsKt.drop(after, k.length()), 1);
                int i2 = 0;
                while (true) {
                    if (i2 >= $this$any$iv.length()) {
                        z3 = false;
                        break;
                    }
                    char element$iv4 = $this$any$iv.charAt(i2);
                    if (INSTANCE.isAsciiLetter(element$iv4)) {
                        z3 = true;
                        break;
                    }
                    i2++;
                }
                if (z3) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
        } while (!z2);
        Pair pair2 = (Pair) element$iv2;
        if (pair2 != null) {
            return (Unit) pair2.getSecond();
        }
        return null;
    }

    private final Unit operandUnit(String before, String after) {
        Unit unitUnitOf = unitOf(before, after);
        if (unitUnitOf != null) {
            return unitUnitOf;
        }
        String it = before + StringsKt.trim((CharSequence) after).toString();
        if (StringsKt.isBlank(it)) {
            it = null;
        }
        if (it == null) {
            return null;
        }
        String lowerCase = it.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = "other:" + lowerCase;
        BigDecimal ONE = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
        return new Unit(str, ONE);
    }

    private final boolean roundsTo(BigDecimal x, BigDecimal d, boolean approx) {
        int power;
        BigDecimal bigDecimalSubtract = x.subtract(d);
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        BigDecimal diff = bigDecimalSubtract.abs();
        if (diff.signum() == 0) {
            return true;
        }
        if (x.scale() > 0) {
            power = -x.scale();
        } else {
            power = approx ? RangesKt.coerceAtLeast(Math.min(-Grounding$$ExternalSyntheticBackportWithForwarding0.m(x).scale(), 6), 0) : 0;
        }
        BigDecimal half = BigDecimal.ONE.scaleByPowerOfTen(power).divide(new BigDecimal(2));
        if (diff.compareTo(half) > 0) {
            return false;
        }
        if (approx) {
            return d.signum() != 0 && diff.divide(d.abs(), MathContext.DECIMAL64).compareTo(MAX_ROUND_ERROR) <= 0;
        }
        return true;
    }

    private final BigDecimal plainValue(String s) {
        return StringsKt.toBigDecimalOrNull(StringsKt.replace$default(s, ",", "", false, 4, (Object) null));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:103:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x0308  */
    /* JADX WARN: Code duplicated, block: B:77:0x032c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0334  */
    /* JADX WARN: Code duplicated, block: B:80:0x033a  */
    /* JADX WARN: Code duplicated, block: B:81:0x033d  */
    /* JADX WARN: Code duplicated, block: B:84:0x034b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0368  */
    /* JADX WARN: Code duplicated, block: B:92:0x0373  */
    /* JADX WARN: Code duplicated, block: B:94:0x037d  */
    /* JADX WARN: Code duplicated, block: B:95:0x037f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0384  */
    /* JADX WARN: Code duplicated, block: B:99:0x0387  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Set<String> computed(String body, Function1<? super String, Boolean> grounded) {
        char c;
        boolean z;
        String aCur;
        Collection destination$iv$iv;
        BigDecimal b;
        BigDecimal bigDecimalPlainValue;
        boolean z2;
        BigDecimal r;
        BigDecimal result;
        boolean z3;
        boolean approx;
        Grounding grounding;
        boolean z4;
        Iterable $this$flatMap$iv = StringsKt.lines(body);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            String it = (String) element$iv$iv;
            Iterable list$iv$iv = SequencesKt.toList(Regex.findAll$default(EXPRESSION, it, 0, 2, null));
            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv2;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv3 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        int $i$f$mapNotNullTo = 0;
        Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        int $i$f$forEach = 0;
        Iterator it2 = $this$forEach$iv$iv$iv.iterator();
        while (it2.hasNext()) {
            Object element$iv$iv$iv = it2.next();
            MatchResult m = (MatchResult) element$iv$iv$iv;
            List<String> groupValues = m.getGroupValues();
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{groupValues.get(1), groupValues.get(2), groupValues.get(3), groupValues.get(4)});
            String aCur2 = (String) listListOf.get(0);
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            String aRaw = (String) listListOf.get(1);
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            String aUnit = (String) listListOf.get(2);
            Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            String op = (String) listListOf.get(3);
            int $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
            Iterable $this$forEach$iv$iv$iv2 = $this$forEach$iv$iv$iv;
            List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{groupValues.get(5), groupValues.get(6), groupValues.get(7), groupValues.get(8)});
            String bCur = (String) listListOf2.get(0);
            String bRaw = (String) listListOf2.get(1);
            int $i$f$forEach2 = $i$f$forEach;
            String bUnit = (String) listListOf2.get(2);
            Iterator it3 = it2;
            String eq = (String) listListOf2.get(3);
            List listListOf3 = CollectionsKt.listOf((Object[]) new String[]{groupValues.get(9), groupValues.get(10), groupValues.get(11), groupValues.get(12)});
            String approxWord = (String) listListOf3.get(0);
            String cCur = (String) listListOf3.get(1);
            String cRaw = (String) listListOf3.get(2);
            String pct = (String) listListOf3.get(3);
            String cUnitText = groupValues.get(13);
            if (grounded.invoke(aRaw).booleanValue() && grounded.invoke(bRaw).booleanValue()) {
                BigDecimal a = INSTANCE.plainValue(aRaw);
                if (a != null && (b = INSTANCE.plainValue(bRaw)) != null && (bigDecimalPlainValue = INSTANCE.plainValue(cRaw)) != null) {
                    MathContext mc = MathContext.DECIMAL64;
                    destination$iv$iv3 = destination$iv$iv3;
                    if (SetsKt.setOf((Object[]) new String[]{"+", "-", "−"}).contains(op)) {
                        Unit ua = INSTANCE.operandUnit(aCur2, aUnit);
                        Unit ub = INSTANCE.operandUnit(bCur, bUnit);
                        Grounding grounding2 = INSTANCE;
                        String aCur3 = !StringsKt.isBlank(pct) ? "%" : cUnitText;
                        Unit uc = grounding2.unitOf(cCur, aCur3);
                        z = false;
                        c = 2;
                        Iterable units = CollectionsKt.listOfNotNull((Object[]) new Unit[]{ua, ub, uc});
                        Iterable $this$map$iv = units;
                        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            Unit it4 = (Unit) item$iv$iv;
                            destination$iv$iv4.add(it4.getDimension());
                            $this$map$iv = $this$map$iv;
                        }
                        z2 = true;
                        if (CollectionsKt.distinct((List) destination$iv$iv4).size() > 1) {
                            aCur = null;
                        } else {
                            Unit base = ua == null ? ub == null ? uc : ub : ua;
                            if (base != null) {
                                BigDecimal bigDecimalMultiply = a.multiply((ua == null ? base : ua).getFactor());
                                Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
                                a = bigDecimalMultiply;
                                BigDecimal bigDecimalMultiply2 = b.multiply((ub == null ? base : ub).getFactor());
                                Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply2, "multiply(...)");
                                b = bigDecimalMultiply2;
                                BigDecimal bigDecimalMultiply3 = bigDecimalPlainValue.multiply((uc == null ? ua == null ? base : ua : uc).getFactor());
                                Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply3, "multiply(...)");
                                bigDecimalPlainValue = bigDecimalMultiply3;
                            }
                        }
                    } else {
                        z2 = true;
                        c = 2;
                        z = false;
                    }
                    switch (op.hashCode()) {
                        case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                            if (op.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                                r = a.multiply(b);
                                Intrinsics.checkNotNullExpressionValue(r, "multiply(...)");
                            } else if (b.signum() == 0) {
                                aCur = null;
                            } else {
                                r = a.divide(b, mc);
                            }
                            if (StringsKt.isBlank(pct) && (Intrinsics.areEqual(op, "÷") || Intrinsics.areEqual(op, "/"))) {
                                Intrinsics.checkNotNull(r);
                                result = r.multiply(HUNDRED);
                                Intrinsics.checkNotNullExpressionValue(result, "multiply(...)");
                            } else {
                                result = r;
                            }
                            if (Intrinsics.areEqual(eq, "≈")) {
                                z3 = z2;
                            } else {
                                if (approxWord.length() > 0) {
                                    z4 = z2;
                                } else {
                                    z4 = z;
                                }
                                if (z4) {
                                    z3 = z2;
                                } else {
                                    z3 = z;
                                }
                            }
                            approx = z3;
                            aCur = StringsKt.replace$default(cRaw, ",", "", false, 4, (Object) null);
                            grounding = INSTANCE;
                            Intrinsics.checkNotNull(result);
                            if (!grounding.roundsTo(bigDecimalPlainValue, result, approx)) {
                                aCur = null;
                            }
                            break;
                        case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                            if (op.equals("+")) {
                                r = a.add(b);
                                Intrinsics.checkNotNullExpressionValue(r, "add(...)");
                            } else if (b.signum() == 0) {
                                aCur = null;
                            } else {
                                r = a.divide(b, mc);
                            }
                            if (StringsKt.isBlank(pct)) {
                                result = r;
                            } else {
                                result = r;
                            }
                            if (Intrinsics.areEqual(eq, "≈")) {
                                z3 = z2;
                            } else {
                                if (approxWord.length() > 0) {
                                    z4 = z2;
                                } else {
                                    z4 = z;
                                }
                                if (z4) {
                                    z3 = z2;
                                } else {
                                    z3 = z;
                                }
                            }
                            approx = z3;
                            aCur = StringsKt.replace$default(cRaw, ",", "", false, 4, (Object) null);
                            grounding = INSTANCE;
                            Intrinsics.checkNotNull(result);
                            if (!grounding.roundsTo(bigDecimalPlainValue, result, approx)) {
                                aCur = null;
                            }
                            break;
                        case 45:
                            if (op.equals("-")) {
                                r = a.subtract(b);
                                Intrinsics.checkNotNullExpressionValue(r, "subtract(...)");
                            } else if (b.signum() == 0) {
                                aCur = null;
                            } else {
                                r = a.divide(b, mc);
                            }
                            if (StringsKt.isBlank(pct)) {
                                result = r;
                            } else {
                                result = r;
                            }
                            if (Intrinsics.areEqual(eq, "≈")) {
                                z3 = z2;
                            } else {
                                if (approxWord.length() > 0) {
                                    z4 = z2;
                                } else {
                                    z4 = z;
                                }
                                if (z4) {
                                    z3 = z2;
                                } else {
                                    z3 = z;
                                }
                            }
                            approx = z3;
                            aCur = StringsKt.replace$default(cRaw, ",", "", false, 4, (Object) null);
                            grounding = INSTANCE;
                            Intrinsics.checkNotNull(result);
                            if (!grounding.roundsTo(bigDecimalPlainValue, result, approx)) {
                                aCur = null;
                            }
                            break;
                        case 215:
                            if (op.equals("×")) {
                                r = a.multiply(b);
                                Intrinsics.checkNotNullExpressionValue(r, "multiply(...)");
                            } else if (b.signum() == 0) {
                                aCur = null;
                            } else {
                                r = a.divide(b, mc);
                            }
                            if (StringsKt.isBlank(pct)) {
                                result = r;
                            } else {
                                result = r;
                            }
                            if (Intrinsics.areEqual(eq, "≈")) {
                                z3 = z2;
                            } else {
                                if (approxWord.length() > 0) {
                                    z4 = z2;
                                } else {
                                    z4 = z;
                                }
                                if (z4) {
                                    z3 = z2;
                                } else {
                                    z3 = z;
                                }
                            }
                            approx = z3;
                            aCur = StringsKt.replace$default(cRaw, ",", "", false, 4, (Object) null);
                            grounding = INSTANCE;
                            Intrinsics.checkNotNull(result);
                            if (!grounding.roundsTo(bigDecimalPlainValue, result, approx)) {
                                aCur = null;
                            }
                            break;
                        case 8722:
                            if (op.equals("−")) {
                                r = a.subtract(b);
                                Intrinsics.checkNotNullExpressionValue(r, "subtract(...)");
                            } else if (b.signum() == 0) {
                                aCur = null;
                            } else {
                                r = a.divide(b, mc);
                            }
                            if (StringsKt.isBlank(pct)) {
                                result = r;
                            } else {
                                result = r;
                            }
                            if (Intrinsics.areEqual(eq, "≈")) {
                                z3 = z2;
                            } else {
                                if (approxWord.length() > 0) {
                                    z4 = z2;
                                } else {
                                    z4 = z;
                                }
                                if (z4) {
                                    z3 = z2;
                                } else {
                                    z3 = z;
                                }
                            }
                            approx = z3;
                            aCur = StringsKt.replace$default(cRaw, ",", "", false, 4, (Object) null);
                            grounding = INSTANCE;
                            Intrinsics.checkNotNull(result);
                            if (!grounding.roundsTo(bigDecimalPlainValue, result, approx)) {
                                aCur = null;
                            }
                            break;
                        default:
                            if (b.signum() == 0) {
                                aCur = null;
                            } else {
                                r = a.divide(b, mc);
                                if (StringsKt.isBlank(pct)) {
                                    result = r;
                                } else {
                                    result = r;
                                }
                                if (Intrinsics.areEqual(eq, "≈")) {
                                    z3 = z2;
                                } else {
                                    if (approxWord.length() > 0) {
                                        z4 = z2;
                                    } else {
                                        z4 = z;
                                    }
                                    if (z4) {
                                        z3 = z2;
                                    } else {
                                        z3 = z;
                                    }
                                }
                                approx = z3;
                                aCur = StringsKt.replace$default(cRaw, ",", "", false, 4, (Object) null);
                                grounding = INSTANCE;
                                Intrinsics.checkNotNull(result);
                                if (!grounding.roundsTo(bigDecimalPlainValue, result, approx)) {
                                    aCur = null;
                                }
                            }
                            break;
                    }
                } else {
                    destination$iv$iv3 = destination$iv$iv3;
                    aCur = null;
                    c = 2;
                    z = false;
                }
            } else {
                c = 2;
                z = false;
                aCur = null;
            }
            if (aCur != null) {
                destination$iv$iv = destination$iv$iv3;
                destination$iv$iv.add(aCur);
            } else {
                destination$iv$iv = destination$iv$iv3;
            }
            destination$iv$iv3 = destination$iv$iv;
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
            $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
            $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv2;
            $i$f$forEach = $i$f$forEach2;
            it2 = it3;
        }
        return CollectionsKt.toSet((List) destination$iv$iv3);
    }

    private final boolean template(String q, String plain) {
        if (!PLACEHOLDER.containsMatchIn(q)) {
            return false;
        }
        String pattern = CollectionsKt.joinToString$default(new Regex("\\s+").split(StringsKt.trim((CharSequence) q).toString(), 0), "\\s*", null, null, 0, null, new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.template$lambda$75((String) obj);
            }
        }, 30, null);
        return new Regex(pattern).containsMatchIn(plain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence template$lambda$75(String w) {
        Intrinsics.checkNotNullParameter(w, "w");
        return CollectionsKt.joinToString$default(Regex.split$default(PLACEHOLDER, w, 0, 2, null), "\\d+(?:[.,]\\d+)*", null, null, 0, null, new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.template$lambda$75$lambda$74((String) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence template$lambda$75$lambda$74(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Regex.INSTANCE.escape(it);
    }

    public static /* synthetic */ Result check$default(Grounding grounding, String str, String str2, List list, LocalDate localDate, int i, Object obj) {
        if ((i & 8) != 0) {
            localDate = null;
        }
        return grounding.check(str, str2, list, localDate);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0582  */
    /* JADX WARN: Code duplicated, block: B:147:0x0671  */
    /* JADX WARN: Code duplicated, block: B:152:0x068b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0695  */
    /* JADX WARN: Code duplicated, block: B:157:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:160:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:163:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:166:0x06ef A[LOOP:27: B:161:0x06bf->B:166:0x06ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:171:0x0708 A[LOOP:26: B:153:0x068f->B:171:0x0708, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:174:0x0721  */
    /* JADX WARN: Code duplicated, block: B:179:0x0734  */
    /* JADX WARN: Code duplicated, block: B:182:0x073e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0751  */
    /* JADX WARN: Code duplicated, block: B:186:0x0764  */
    /* JADX WARN: Code duplicated, block: B:187:0x0766  */
    /* JADX WARN: Code duplicated, block: B:191:0x076d A[LOOP:25: B:180:0x0738->B:191:0x076d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:195:0x0776  */
    /* JADX WARN: Code duplicated, block: B:196:0x0778  */
    /* JADX WARN: Code duplicated, block: B:27:0x012b  */
    /* JADX WARN: Code duplicated, block: B:330:0x0585 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x0770 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x076b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x0706 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x0714 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x06fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x06ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:42:0x01a6  */
    public final Result check(String goal, String answer, List<String> screens, LocalDate today) throws IOException {
        String basis;
        String strSubstring;
        List $this$any$iv;
        int $i$f$any;
        Iterator it;
        boolean z;
        String f;
        List $this$any$iv2;
        List fragments;
        Iterator it2;
        Iterable $this$any$iv3;
        Iterable basisQuotes;
        int $i$f$any2;
        List entries;
        boolean z2;
        Object element$iv;
        Iterator it3;
        List $this$any$iv4;
        Iterator it4;
        boolean z3;
        Line it5;
        Iterable $this$any$iv5;
        boolean z4;
        boolean located;
        boolean quoteMatched;
        String basisNorm;
        Iterable $this$forEachIndexed$iv;
        int $i$f$forEachIndexed;
        Iterator it6;
        String str;
        List lineClaims;
        String basis2;
        boolean z5;
        String str2;
        String item;
        List<String> groupValues;
        boolean z6;
        Set<String> set;
        Iterable $this$filterNotTo$iv$iv;
        boolean z7;
        String str3;
        String a;
        List ls;
        boolean z8;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(screens, "screens");
        String a2 = canon(answer);
        List<String> $this$map$iv = screens;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(INSTANCE.lines(CollectionsKt.listOf((String) item$iv$iv)));
        }
        List entries2 = (List) destination$iv$iv;
        List ls2 = CollectionsKt.flatten(entries2);
        String g = canon(goal);
        Iterable $this$map$iv2 = numbers(g);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            destination$iv$iv2.add(((Num) item$iv$iv2).getValue());
        }
        Set goalNums = CollectionsKt.toSet((List) destination$iv$iv2);
        Iterable $this$mapNotNull$iv = numbers(g);
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String scaled = ((Num) element$iv$iv$iv).getScaled();
            if (scaled != null) {
                destination$iv$iv3.add(scaled);
            }
        }
        Set goalValues = CollectionsKt.toSet((List) destination$iv$iv3);
        String goalText = norm(g);
        MatchResult at = Regex.find$default(EVIDENCE, a2, 0, 2, null);
        if (at != null) {
            basis = a2.substring(at.getRange().getLast() + 1);
            Intrinsics.checkNotNullExpressionValue(basis, "substring(...)");
        } else {
            basis = null;
        }
        String str4 = "";
        if (basis == null) {
            basis = "";
        }
        if (at != null) {
            strSubstring = a2.substring(0, at.getRange().getFirst());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring == null) {
                strSubstring = a2;
            }
        } else {
            strSubstring = a2;
        }
        String body = strSubstring;
        String str5 = StringUtils.SPACE;
        String plainBody = QUOTED.replace(body, StringUtils.SPACE);
        Iterable $this$filter$iv = quotes(body);
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            MatchResult at2 = at;
            String it7 = (String) element$iv$iv;
            Iterable $this$filter$iv2 = $this$filter$iv;
            List entries3 = entries2;
            if (INSTANCE.norm(it7).length() >= 2) {
                str3 = str5;
                a = a2;
                ls = ls2;
                if (!StringsKt.contains$default((CharSequence) goalText, (CharSequence) INSTANCE.norm(it7), false, 2, (Object) null) && !INSTANCE.template(it7, plainBody)) {
                    z8 = true;
                }
                if (z8) {
                    destination$iv$iv4.add(element$iv$iv);
                }
                at = at2;
                $this$filter$iv = $this$filter$iv2;
                entries2 = entries3;
                str5 = str3;
                a2 = a;
                ls2 = ls;
            } else {
                str3 = str5;
                a = a2;
                ls = ls2;
            }
            z8 = false;
            if (z8) {
                destination$iv$iv4.add(element$iv$iv);
            }
            at = at2;
            $this$filter$iv = $this$filter$iv2;
            entries2 = entries3;
            str5 = str3;
            a2 = a;
            ls2 = ls;
        }
        String goalText2 = str5;
        String a3 = a2;
        List entries4 = entries2;
        List ls3 = ls2;
        Iterable list$iv$iv = (List) destination$iv$iv4;
        Iterable $this$filter$iv3 = quotes(basis);
        int $i$f$filter = 0;
        Collection destination$iv$iv5 = new ArrayList();
        Iterable $this$filterTo$iv$iv = $this$filter$iv3;
        for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
            Iterable $this$filter$iv4 = $this$filter$iv3;
            int $i$f$filter2 = $i$f$filter;
            Iterable $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
            if (INSTANCE.norm((String) element$iv$iv2).length() >= 2) {
                destination$iv$iv5.add(element$iv$iv2);
            }
            $this$filter$iv3 = $this$filter$iv4;
            $i$f$filter = $i$f$filter2;
            $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
        }
        Iterable basisQuotes2 = (List) destination$iv$iv5;
        Iterable $this$map$iv3 = StringsKt.lines(body);
        int $i$f$map = 0;
        Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv3 : $this$map$iv3) {
            destination$iv$iv6.add(EMPHASIS.replace((String) item$iv$iv3, ""));
            $this$map$iv3 = $this$map$iv3;
            $i$f$map = $i$f$map;
        }
        List bodyLines = (List) destination$iv$iv6;
        List $this$map$iv4 = bodyLines;
        int $i$f$map2 = CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10);
        Collection destination$iv$iv7 = new ArrayList($i$f$map2);
        for (Object item$iv$iv4 : $this$map$iv4) {
            Iterable $this$map$iv5 = $this$map$iv4;
            String p0 = (String) item$iv$iv4;
            destination$iv$iv7.add(check$values(goalValues, goalNums, goalText, p0));
            $this$map$iv4 = $this$map$iv5;
        }
        List lineClaims2 = (List) destination$iv$iv7;
        Iterable $this$map$iv6 = list$iv$iv;
        int $i$f$map3 = CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10);
        Collection destination$iv$iv8 = new ArrayList($i$f$map3);
        Iterable $this$mapTo$iv$iv = $this$map$iv6;
        for (Object item$iv$iv5 : $this$mapTo$iv$iv) {
            destination$iv$iv8.add(new Claim(Kind.Quote, (String) item$iv$iv5));
            $this$map$iv6 = $this$map$iv6;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            plainBody = plainBody;
        }
        List listPlus = CollectionsKt.plus(destination$iv$iv8, (Iterable) CollectionsKt.flatten(lineClaims2));
        Iterable $this$map$iv7 = basisQuotes2;
        int $i$f$map4 = CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10);
        Collection destination$iv$iv9 = new ArrayList($i$f$map4);
        Iterable $this$mapTo$iv$iv2 = $this$map$iv7;
        int $i$f$mapTo = 0;
        for (Object item$iv$iv6 : $this$mapTo$iv$iv2) {
            destination$iv$iv9.add(new Claim(Kind.Quote, (String) item$iv$iv6));
            $this$map$iv7 = $this$map$iv7;
            $this$mapTo$iv$iv2 = $this$mapTo$iv$iv2;
            $i$f$mapTo = $i$f$mapTo;
        }
        List claims = CollectionsKt.distinct(CollectionsKt.plus((Collection) listPlus, destination$iv$iv9));
        List listListOf = CollectionsKt.listOf(g);
        List $this$map$iv8 = ls3;
        int $i$f$map5 = CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10);
        Collection destination$iv$iv10 = new ArrayList($i$f$map5);
        for (Object item$iv$iv7 : $this$map$iv8) {
            destination$iv$iv10.add(((Line) item$iv$iv7).getText());
            $this$map$iv8 = $this$map$iv8;
        }
        Set<String> setClockDates = clockDates(body, basis, CollectionsKt.plus((Collection) listListOf, destination$iv$iv10), today);
        Iterable $this$flatMap$iv = StringsKt.lines(a3);
        int $i$f$flatMap = 0;
        Collection destination$iv$iv11 = new ArrayList();
        Iterator it8 = $this$flatMap$iv.iterator();
        while (it8.hasNext()) {
            Iterable bodyQuotes = list$iv$iv;
            CollectionsKt.addAll(destination$iv$iv11, INSTANCE.numbers(ORDINAL.replace(DATE.replace((String) it8.next(), goalText2), goalText2)));
            $this$flatMap$iv = $this$flatMap$iv;
            $i$f$flatMap = $i$f$flatMap;
            list$iv$iv = bodyQuotes;
            goalText = goalText;
        }
        Iterable bodyQuotes2 = list$iv$iv;
        String goalText3 = goalText;
        Iterable $this$filter$iv5 = (List) destination$iv$iv11;
        int $i$f$filter3 = 0;
        Collection destination$iv$iv12 = new ArrayList();
        Iterable $this$filterTo$iv$iv3 = $this$filter$iv5;
        for (Object element$iv$iv3 : $this$filterTo$iv$iv3) {
            Iterable $this$filter$iv6 = $this$filter$iv5;
            int $i$f$filter4 = $i$f$filter3;
            Num p1 = (Num) element$iv$iv3;
            Iterable $this$filterTo$iv$iv4 = $this$filterTo$iv$iv3;
            List ls4 = ls3;
            if (check$grounded(goalValues, ls4, p1)) {
                destination$iv$iv12.add(element$iv$iv3);
            }
            ls3 = ls4;
            $this$filter$iv5 = $this$filter$iv6;
            $i$f$filter3 = $i$f$filter4;
            $this$filterTo$iv$iv3 = $this$filterTo$iv$iv4;
        }
        List ls5 = ls3;
        Iterable $this$mapNotNull$iv2 = (List) destination$iv$iv12;
        Collection destination$iv$iv13 = new ArrayList();
        for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
            String scaled2 = ((Num) element$iv$iv$iv2).getScaled();
            BigDecimal bigDecimalOrNull = scaled2 != null ? StringsKt.toBigDecimalOrNull(scaled2) : null;
            if (bigDecimalOrNull != null) {
                destination$iv$iv13.add(bigDecimalOrNull);
            }
            $this$mapNotNull$iv2 = $this$mapNotNull$iv2;
        }
        final List known = (List) destination$iv$iv13;
        Set<String> setComputed = computed(body, new Grounding$check$derivedNums$1(goalValues, ls5));
        Iterable<String> $this$flatMap$iv2 = StringsKt.lines(body);
        int $i$f$flatMap2 = 0;
        Collection destination$iv$iv14 = new ArrayList();
        for (final String line : $this$flatMap$iv2) {
            CollectionsKt.addAll(destination$iv$iv14, SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(NUMBER, line, 0, 2, null), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Grounding.check$lambda$122$lambda$121(line, known, (MatchResult) obj);
                }
            })));
            goalValues = goalValues;
            $this$flatMap$iv2 = $this$flatMap$iv2;
            $i$f$flatMap2 = $i$f$flatMap2;
            str4 = str4;
            body = body;
            lineClaims2 = lineClaims2;
        }
        List lineClaims3 = lineClaims2;
        String str6 = str4;
        Set derivedNums = SetsKt.plus((Set) setComputed, destination$iv$iv14);
        List $this$filterNot$iv = claims;
        int $i$f$filterNot = 0;
        Collection destination$iv$iv15 = new ArrayList();
        Iterable $this$filterNotTo$iv$iv2 = $this$filterNot$iv;
        for (Object element$iv$iv4 : $this$filterNotTo$iv$iv2) {
            List known2 = known;
            Iterable $this$filterNot$iv2 = $this$filterNot$iv;
            Claim it9 = (Claim) element$iv$iv4;
            int $i$f$filterNot2 = $i$f$filterNot;
            List entries5 = entries4;
            if (check$matched(setClockDates, ls5, entries5, it9)) {
                set = setClockDates;
                $this$filterNotTo$iv$iv = $this$filterNotTo$iv$iv2;
            } else {
                set = setClockDates;
                $this$filterNotTo$iv$iv = $this$filterNotTo$iv$iv2;
                z7 = it9.getKind() == Kind.Number && derivedNums.contains(it9.getText());
                if (!z7) {
                    destination$iv$iv15.add(element$iv$iv4);
                }
                known = known2;
                $this$filterNot$iv = $this$filterNot$iv2;
                setClockDates = set;
                $this$filterNotTo$iv$iv2 = $this$filterNotTo$iv$iv;
                entries4 = entries5;
                $i$f$filterNot = $i$f$filterNot2;
            }
            if (!z7) {
                destination$iv$iv15.add(element$iv$iv4);
            }
            known = known2;
            $this$filterNot$iv = $this$filterNot$iv2;
            setClockDates = set;
            $this$filterNotTo$iv$iv2 = $this$filterNotTo$iv$iv;
            entries4 = entries5;
            $i$f$filterNot = $i$f$filterNot2;
        }
        List entries6 = entries4;
        List unmatched = (List) destination$iv$iv15;
        String basisNorm2 = norm(basis);
        Iterable $this$map$iv9 = FRAGMENT_BREAK.split(QUOTED.replace(basis, goalText2), 0);
        Collection destination$iv$iv16 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv9, 10));
        for (Object item$iv$iv8 : $this$map$iv9) {
            Set derivedNums2 = derivedNums;
            String p2 = (String) item$iv$iv8;
            destination$iv$iv16.add(norm(p2));
            derivedNums = derivedNums2;
        }
        Iterable $this$filter$iv7 = (List) destination$iv$iv16;
        Collection destination$iv$iv17 = new ArrayList();
        for (Object element$iv$iv5 : $this$filter$iv7) {
            Iterable $this$filter$iv8 = $this$filter$iv7;
            if (((String) element$iv$iv5).length() >= 4) {
                destination$iv$iv17.add(element$iv$iv5);
            }
            $this$filter$iv7 = $this$filter$iv8;
        }
        List fragments2 = (List) destination$iv$iv17;
        if (((Collection) basisQuotes2).isEmpty()) {
            $this$any$iv = fragments2;
            $i$f$any = 0;
            if ($this$any$iv instanceof Collection) {
                it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it.next();
                    f = (String) element$iv2;
                    $this$any$iv2 = ls5;
                    fragments = fragments2;
                    if ($this$any$iv2 instanceof Collection) {
                        it2 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                $this$any$iv3 = $this$any$iv;
                                basisQuotes = basisQuotes2;
                                $i$f$any2 = $i$f$any;
                                entries = entries6;
                                z2 = false;
                                break;
                            }
                            element$iv = it2.next();
                            it3 = it2;
                            $this$any$iv3 = $this$any$iv;
                            basisQuotes = basisQuotes2;
                            $i$f$any2 = $i$f$any;
                            entries = entries6;
                            if (StringsKt.contains$default((CharSequence) ((Line) element$iv).getText(), (CharSequence) f, false, 2, (Object) null)) {
                                z2 = true;
                                break;
                            }
                            $this$any$iv = $this$any$iv3;
                            it2 = it3;
                            $i$f$any = $i$f$any2;
                            basisQuotes2 = basisQuotes;
                            entries6 = entries;
                        }
                    } else {
                        it2 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                $this$any$iv3 = $this$any$iv;
                                basisQuotes = basisQuotes2;
                                $i$f$any2 = $i$f$any;
                                entries = entries6;
                                z2 = false;
                                break;
                            }
                            element$iv = it2.next();
                            it3 = it2;
                            $this$any$iv3 = $this$any$iv;
                            basisQuotes = basisQuotes2;
                            $i$f$any2 = $i$f$any;
                            entries = entries6;
                            if (StringsKt.contains$default((CharSequence) ((Line) element$iv).getText(), (CharSequence) f, false, 2, (Object) null)) {
                                z2 = true;
                                break;
                            }
                            $this$any$iv = $this$any$iv3;
                            it2 = it3;
                            $i$f$any = $i$f$any2;
                            basisQuotes2 = basisQuotes;
                            entries6 = entries;
                        }
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                    fragments2 = fragments;
                    $this$any$iv = $this$any$iv3;
                    $i$f$any = $i$f$any2;
                    basisQuotes2 = basisQuotes;
                    entries6 = entries;
                }
            } else {
                it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv3 = it.next();
                    f = (String) element$iv3;
                    $this$any$iv2 = ls5;
                    fragments = fragments2;
                    if ($this$any$iv2 instanceof Collection) {
                        it2 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                $this$any$iv3 = $this$any$iv;
                                basisQuotes = basisQuotes2;
                                $i$f$any2 = $i$f$any;
                                entries = entries6;
                                z2 = false;
                                break;
                            }
                            element$iv = it2.next();
                            it3 = it2;
                            $this$any$iv3 = $this$any$iv;
                            basisQuotes = basisQuotes2;
                            $i$f$any2 = $i$f$any;
                            entries = entries6;
                            if (StringsKt.contains$default((CharSequence) ((Line) element$iv).getText(), (CharSequence) f, false, 2, (Object) null)) {
                                z2 = true;
                                break;
                            }
                            $this$any$iv = $this$any$iv3;
                            it2 = it3;
                            $i$f$any = $i$f$any2;
                            basisQuotes2 = basisQuotes;
                            entries6 = entries;
                        }
                    } else {
                        it2 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                $this$any$iv3 = $this$any$iv;
                                basisQuotes = basisQuotes2;
                                $i$f$any2 = $i$f$any;
                                entries = entries6;
                                z2 = false;
                                break;
                            }
                            element$iv = it2.next();
                            it3 = it2;
                            $this$any$iv3 = $this$any$iv;
                            basisQuotes = basisQuotes2;
                            $i$f$any2 = $i$f$any;
                            entries = entries6;
                            if (StringsKt.contains$default((CharSequence) ((Line) element$iv).getText(), (CharSequence) f, false, 2, (Object) null)) {
                                z2 = true;
                                break;
                            }
                            $this$any$iv = $this$any$iv3;
                            it2 = it3;
                            $i$f$any = $i$f$any2;
                            basisQuotes2 = basisQuotes;
                            entries6 = entries;
                        }
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                    fragments2 = fragments;
                    $this$any$iv = $this$any$iv3;
                    $i$f$any = $i$f$any2;
                    basisQuotes2 = basisQuotes;
                    entries6 = entries;
                }
            }
            if (z) {
                located = true;
            } else {
                $this$any$iv4 = ls5;
                if ($this$any$iv4 instanceof Collection) {
                    it4 = $this$any$iv4.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z3 = false;
                            break;
                        }
                        Object element$iv4 = it4.next();
                        it5 = (Line) element$iv4;
                        if (it5.getText().length() >= 2) {
                            $this$any$iv5 = $this$any$iv4;
                            if (StringsKt.contains$default((CharSequence) basisNorm2, (CharSequence) it5.getText(), false, 2, (Object) null)) {
                            }
                            if (z4) {
                                z3 = true;
                                break;
                            }
                            $this$any$iv4 = $this$any$iv5;
                        } else {
                            $this$any$iv5 = $this$any$iv4;
                        }
                        if (z4) {
                            z3 = true;
                            break;
                        }
                        $this$any$iv4 = $this$any$iv5;
                    }
                } else {
                    it4 = $this$any$iv4.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z3 = false;
                            break;
                        }
                        Object element$iv5 = it4.next();
                        it5 = (Line) element$iv5;
                        if (it5.getText().length() >= 2) {
                            $this$any$iv5 = $this$any$iv4;
                            if (StringsKt.contains$default((CharSequence) basisNorm2, (CharSequence) it5.getText(), false, 2, (Object) null)) {
                            }
                            if (z4) {
                                z3 = true;
                                break;
                            }
                            $this$any$iv4 = $this$any$iv5;
                        } else {
                            $this$any$iv5 = $this$any$iv4;
                        }
                        if (z4) {
                            z3 = true;
                            break;
                        }
                        $this$any$iv4 = $this$any$iv5;
                    }
                }
                if (!z3) {
                    located = true;
                } else {
                    located = false;
                }
            }
        } else {
            Iterable $this$all$iv = basisQuotes2;
            if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                Iterator it10 = $this$all$iv.iterator();
                while (true) {
                    if (!it10.hasNext()) {
                        z6 = true;
                        break;
                    }
                    Object element$iv6 = it10.next();
                    String p3 = (String) element$iv6;
                    if (!check$quoteFound(entries6, p3)) {
                        z6 = false;
                        break;
                    }
                }
            } else {
                z6 = true;
            }
            if (!z6) {
                $this$any$iv = fragments2;
                $i$f$any = 0;
                if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                    z = false;
                } else {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv7 = it.next();
                        f = (String) element$iv7;
                        $this$any$iv2 = ls5;
                        fragments = fragments2;
                        if (($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    $this$any$iv3 = $this$any$iv;
                                    basisQuotes = basisQuotes2;
                                    $i$f$any2 = $i$f$any;
                                    entries = entries6;
                                    z2 = false;
                                    break;
                                }
                                element$iv = it2.next();
                                it3 = it2;
                                $this$any$iv3 = $this$any$iv;
                                basisQuotes = basisQuotes2;
                                $i$f$any2 = $i$f$any;
                                entries = entries6;
                                if (StringsKt.contains$default((CharSequence) ((Line) element$iv).getText(), (CharSequence) f, false, 2, (Object) null)) {
                                    z2 = true;
                                    break;
                                }
                                $this$any$iv = $this$any$iv3;
                                it2 = it3;
                                $i$f$any = $i$f$any2;
                                basisQuotes2 = basisQuotes;
                                entries6 = entries;
                            }
                        } else {
                            $this$any$iv3 = $this$any$iv;
                            basisQuotes = basisQuotes2;
                            $i$f$any2 = $i$f$any;
                            entries = entries6;
                            z2 = false;
                        }
                        if (z2) {
                            z = true;
                            break;
                        }
                        fragments2 = fragments;
                        $this$any$iv = $this$any$iv3;
                        $i$f$any = $i$f$any2;
                        basisQuotes2 = basisQuotes;
                        entries6 = entries;
                    }
                }
                if (z) {
                    $this$any$iv4 = ls5;
                    if (($this$any$iv4 instanceof Collection) && $this$any$iv4.isEmpty()) {
                        z3 = false;
                    } else {
                        it4 = $this$any$iv4.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z3 = false;
                                break;
                            }
                            Object element$iv8 = it4.next();
                            it5 = (Line) element$iv8;
                            if (it5.getText().length() >= 2) {
                                $this$any$iv5 = $this$any$iv4;
                                z4 = StringsKt.contains$default((CharSequence) basisNorm2, (CharSequence) it5.getText(), false, 2, (Object) null);
                                if (z4) {
                                    z3 = true;
                                    break;
                                }
                                $this$any$iv4 = $this$any$iv5;
                            } else {
                                $this$any$iv5 = $this$any$iv4;
                            }
                            if (z4) {
                                z3 = true;
                                break;
                            }
                            $this$any$iv4 = $this$any$iv5;
                        }
                    }
                    if (!z3) {
                        located = false;
                    }
                }
            }
            located = true;
        }
        List $this$any$iv6 = claims;
        if (!($this$any$iv6 instanceof Collection) || !$this$any$iv6.isEmpty()) {
            Iterator it11 = $this$any$iv6.iterator();
            while (true) {
                if (!it11.hasNext()) {
                    quoteMatched = false;
                    break;
                }
                Object element$iv9 = it11.next();
                Claim it12 = (Claim) element$iv9;
                if (it12.getKind() == Kind.Quote && !unmatched.contains(it12)) {
                    quoteMatched = true;
                    break;
                }
            }
        } else {
            quoteMatched = false;
        }
        Boolean found = unmatched.isEmpty() ? (quoteMatched || located) ? true : null : false;
        Collection destination$iv$iv18 = new ArrayList();
        for (Object element$iv$iv6 : claims) {
            if (!unmatched.contains((Claim) element$iv$iv6)) {
                destination$iv$iv18.add(element$iv$iv6);
            }
        }
        Set okClaims = CollectionsKt.toSet((List) destination$iv$iv18);
        Set rows = new LinkedHashSet();
        Set bare = new LinkedHashSet();
        List $this$forEachIndexed$iv2 = bodyLines;
        int $i$f$forEachIndexed2 = 0;
        int index$iv = 0;
        Iterator it13 = $this$forEachIndexed$iv2.iterator();
        while (it13.hasNext()) {
            Object item$iv = it13.next();
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            boolean quoteMatched2 = quoteMatched;
            String raw = (String) item$iv;
            List bodyLines2 = bodyLines;
            String key = INSTANCE.norm(raw);
            if (key.length() == 0) {
                basisNorm = basisNorm2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                it6 = it13;
                str = str6;
                lineClaims = lineClaims3;
                basis2 = basis;
            } else {
                basisNorm = basisNorm2;
                lineClaims = lineClaims3;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                Collection collection = (Collection) lineClaims.get(index$iv);
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                Iterable $this$map$iv10 = INSTANCE.quotes(raw);
                it6 = it13;
                basis2 = basis;
                Collection destination$iv$iv19 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv10, 10));
                Iterable $this$mapTo$iv$iv3 = $this$map$iv10;
                int $i$f$mapTo2 = 0;
                for (Object item$iv$iv9 : $this$mapTo$iv$iv3) {
                    destination$iv$iv19.add(new Claim(Kind.Quote, (String) item$iv$iv9));
                    $this$map$iv10 = $this$map$iv10;
                    $this$mapTo$iv$iv3 = $this$mapTo$iv$iv3;
                    $i$f$mapTo2 = $i$f$mapTo2;
                }
                Iterable inLine = CollectionsKt.plus(collection, destination$iv$iv19);
                Iterable $this$any$iv7 = inLine;
                if (($this$any$iv7 instanceof Collection) && ((Collection) $this$any$iv7).isEmpty()) {
                    z5 = false;
                } else {
                    Iterator it14 = $this$any$iv7.iterator();
                    while (true) {
                        if (!it14.hasNext()) {
                            z5 = false;
                            break;
                        }
                        Object element$iv10 = it14.next();
                        Iterable $this$any$iv8 = $this$any$iv7;
                        if (okClaims.contains((Claim) element$iv10)) {
                            z5 = true;
                            break;
                        }
                        $this$any$iv7 = $this$any$iv8;
                    }
                }
                if (z5) {
                    rows.add(key);
                    str = str6;
                } else if (!((Collection) inLine).isEmpty()) {
                    str = str6;
                } else if (LIST_MARK.containsMatchIn(raw)) {
                    str = str6;
                    String t = StringsKt.trim((CharSequence) LIST_MARK.replace(raw, str)).toString();
                    MatchResult matchResultFind$default = Regex.find$default(LABEL_VALUE, t, 0, 2, null);
                    if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
                        String str7 = groupValues.get(1);
                        if (str7 != null) {
                            str2 = str7;
                        }
                        item = str2;
                        if (INSTANCE.norm(item).length() >= 2 && !StringsKt.contains$default((CharSequence) goalText3, (CharSequence) INSTANCE.norm(item), false, 2, (Object) null) && check$textIn(item, ls5)) {
                            bare.add(INSTANCE.norm(item));
                        }
                    }
                    str2 = t;
                    item = str2;
                    if (INSTANCE.norm(item).length() >= 2) {
                        bare.add(INSTANCE.norm(item));
                    }
                } else {
                    str = str6;
                }
            }
            str6 = str;
            index$iv = index$iv2;
            quoteMatched = quoteMatched2;
            $i$f$forEachIndexed2 = $i$f$forEachIndexed;
            $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            it13 = it6;
            basis = basis2;
            bodyLines = bodyLines2;
            lineClaims3 = lineClaims;
            basisNorm2 = basisNorm;
        }
        List lineClaims4 = lineClaims3;
        Iterable $this$map$iv11 = bodyQuotes2;
        int $i$f$map6 = 0;
        Collection destination$iv$iv20 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv11, 10));
        for (Object item$iv$iv10 : $this$map$iv11) {
            destination$iv$iv20.add(new Claim(Kind.Quote, (String) item$iv$iv10));
            $this$map$iv11 = $this$map$iv11;
            $i$f$map6 = $i$f$map6;
        }
        Iterable $this$filter$iv9 = CollectionsKt.plus(destination$iv$iv20, (Iterable) CollectionsKt.flatten(lineClaims4));
        Collection destination$iv$iv21 = new ArrayList();
        for (Object element$iv$iv7 : $this$filter$iv9) {
            if (okClaims.contains((Claim) element$iv$iv7)) {
                destination$iv$iv21.add(element$iv$iv7);
            }
        }
        Set okInBody = CollectionsKt.toSet((List) destination$iv$iv21);
        int items = Math.max(rows.size(), okInBody.size()) + bare.size();
        return new Result(found, claims, unmatched, located || claims.size() > unmatched.size(), located, items);
    }

    private static final boolean check$numOnScreen(List<Line> list, Num n) {
        boolean z;
        List<Line> $this$any$iv = list;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            Line l = (Line) element$iv;
            Iterable $this$any$iv2 = l.getNums();
            if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                Iterator it = $this$any$iv2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it.next();
                    Num p0 = (Num) element$iv2;
                    if (n.matches(p0)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    private static final boolean check$textIn(String q, List<Line> list) throws IOException {
        boolean z;
        String t;
        boolean z2;
        boolean z3;
        boolean z4;
        String t2 = INSTANCE.norm(q);
        boolean z5 = true;
        boolean z6 = false;
        if (t2.length() == 0) {
            return true;
        }
        List<Line> $this$any$iv = list;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                Line it2 = (Line) element$iv;
                if (StringsKt.contains$default((CharSequence) it2.getText(), (CharSequence) t2, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        Iterable $this$map$iv = PIECE_BREAK.split(q, 0);
        Grounding grounding = INSTANCE;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(grounding.norm(p0));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String p1 = (String) element$iv$iv;
            if (p1.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List pieces = (List) destination$iv$iv2;
        if (pieces.size() > 1) {
            List $this$all$iv = pieces;
            if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                Iterator it3 = $this$all$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z5 = true;
                        break;
                    }
                    Object element$iv2 = it3.next();
                    String p = (String) element$iv2;
                    List<Line> $this$any$iv2 = list;
                    if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                        t = t2;
                        z2 = false;
                    } else {
                        Iterator it4 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                t = t2;
                                z2 = false;
                                break;
                            }
                            Object element$iv3 = it4.next();
                            Line it5 = (Line) element$iv3;
                            t = t2;
                            if (StringsKt.contains$default((CharSequence) it5.getText(), (CharSequence) p, false, 2, (Object) null)) {
                                z2 = true;
                                break;
                            }
                            t2 = t;
                        }
                    }
                    if (!z2) {
                        z5 = false;
                        break;
                    }
                    t2 = t;
                }
            }
            if (z5) {
                Iterable $this$all$iv2 = INSTANCE.screenNumbers(ORDINAL.replace(StringsKt.trim((CharSequence) q).toString(), StringUtils.SPACE));
                if (($this$all$iv2 instanceof Collection) && ((Collection) $this$all$iv2).isEmpty()) {
                    z3 = true;
                } else {
                    for (Object element$iv4 : $this$all$iv2) {
                        Num n = (Num) element$iv4;
                        List<Line> $this$any$iv3 = list;
                        if (!($this$any$iv3 instanceof Collection) || !$this$any$iv3.isEmpty()) {
                            Iterator it6 = $this$any$iv3.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    z6 = false;
                                    break;
                                }
                                Object element$iv5 = it6.next();
                                Line l = (Line) element$iv5;
                                Iterable $this$any$iv4 = l.getNums();
                                if (!($this$any$iv4 instanceof Collection) || !((Collection) $this$any$iv4).isEmpty()) {
                                    Iterator it7 = $this$any$iv4.iterator();
                                    while (true) {
                                        if (!it7.hasNext()) {
                                            z4 = false;
                                            break;
                                        }
                                        Object element$iv6 = it7.next();
                                        Num p2 = (Num) element$iv6;
                                        if (n.matches(p2)) {
                                            z4 = true;
                                            break;
                                        }
                                    }
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z6 = true;
                                    break;
                                }
                            }
                        }
                        if (z6) {
                            z6 = false;
                        } else {
                            z3 = false;
                        }
                    }
                    z3 = true;
                }
                if (z3) {
                    return true;
                }
            }
        }
        return false;
    }

    private static final boolean check$quoteFound(List<? extends List<Line>> list, String q) {
        boolean z;
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) q, new String[]{CUT}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (INSTANCE.norm(it).length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Collection collectionListOf = (List) destination$iv$iv;
        if (collectionListOf.isEmpty()) {
            collectionListOf = CollectionsKt.listOf(q);
        }
        Iterable parts = collectionListOf;
        List<? extends List<Line>> $this$any$iv = list;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            List e = (List) element$iv;
            Iterable $this$all$iv = parts;
            if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                Iterator it2 = $this$all$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv2 = it2.next();
                    String it3 = (String) element$iv2;
                    if (!check$textIn(it3, e)) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    private static final boolean check$dateOnScreen(List<Line> list, String d) {
        List<String> list2;
        boolean z;
        List<String> listComponents = INSTANCE.components(d);
        List[] listArr = new List[2];
        boolean z2 = false;
        listArr[0] = listComponents;
        List<String> list3 = listComponents.size() == 3 && listComponents.get(0).length() == 4 ? listComponents : null;
        listArr[1] = list3 != null ? CollectionsKt.drop(list3, 1) : null;
        Iterable variants = CollectionsKt.listOfNotNull((Object[]) listArr);
        Iterable $this$any$iv = variants;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            List v = (List) element$iv;
            List<Line> $this$any$iv2 = list;
            if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                list2 = listComponents;
            } else {
                Iterator it = $this$any$iv2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        list2 = listComponents;
                        z2 = false;
                        break;
                    }
                    Object element$iv2 = it.next();
                    Line l = (Line) element$iv2;
                    Iterable $this$any$iv3 = CollectionsKt.windowed$default(l.getDigits(), v.size(), 0, false, 6, null);
                    if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                        list2 = listComponents;
                        z = false;
                    } else {
                        Iterator it2 = $this$any$iv3.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                list2 = listComponents;
                                z = false;
                                break;
                            }
                            Object element$iv3 = it2.next();
                            list2 = listComponents;
                            List it3 = (List) element$iv3;
                            if (Intrinsics.areEqual(it3, v)) {
                                z = true;
                                break;
                            }
                            listComponents = list2;
                        }
                    }
                    if (z) {
                        z2 = true;
                        break;
                    }
                    listComponents = list2;
                }
            }
            if (z2) {
                return true;
            }
            listComponents = list2;
            z2 = false;
        }
        return false;
    }

    private static final List<Claim> check$values(Set<String> set, final Set<String> set2, String goalText, String line) {
        List dates = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(Regex.findAll$default(DATE, line, 0, 2, null), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.check$values$lambda$99((MatchResult) obj);
            }
        }), new Function1() { // from class: com.mibot.core.verify.Grounding$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Grounding.check$values$lambda$101(set2, (String) obj));
            }
        }));
        Pair<List<String>, String> pairIdTokens = INSTANCE.idTokens(ORDINAL.replace(DATE.replace(line, StringUtils.SPACE), StringUtils.SPACE));
        Iterable iterable = (List) pairIdTokens.component1();
        String plain = pairIdTokens.component2();
        List $this$map$iv = dates;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(new Claim(Kind.Date, StringsKt.trim((CharSequence) item$iv$iv).toString()));
        }
        ArrayList arrayList = (List) destination$iv$iv;
        Iterable $this$filter$iv = iterable;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            List dates2 = dates;
            Iterable $this$filter$iv2 = $this$filter$iv;
            if (!StringsKt.contains$default((CharSequence) goalText, (CharSequence) INSTANCE.norm((String) element$iv$iv), false, 2, (Object) null)) {
                destination$iv$iv2.add(element$iv$iv);
            }
            $this$filter$iv = $this$filter$iv2;
            dates = dates2;
        }
        Iterable $this$map$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            destination$iv$iv3.add(new Claim(Kind.Token, (String) item$iv$iv2));
        }
        List listPlus = CollectionsKt.plus((Collection) arrayList, destination$iv$iv3);
        Iterable $this$map$iv3 = INSTANCE.valueNumbers(plain, set);
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv3 : $this$map$iv3) {
            Num it = (Num) item$iv$iv3;
            destination$iv$iv4.add(new Claim(Kind.Number, it.getValue() + it.getMagnitude()));
            plain = plain;
            $this$map$iv3 = $this$map$iv3;
        }
        return CollectionsKt.plus((Collection) listPlus, destination$iv$iv4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean check$values$lambda$101(Set $goalNums, String d) {
        Intrinsics.checkNotNullParameter(d, "d");
        Iterable $this$any$iv = INSTANCE.components(d);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (!$goalNums.contains(it)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String check$values$lambda$99(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    private static final boolean check$matched(Set<String> set, List<Line> list, List<? extends List<Line>> list2, Claim c) {
        switch (WhenMappings.$EnumSwitchMapping$0[c.getKind().ordinal()]) {
            case 1:
                return check$quoteFound(list2, c.getText());
            case 2:
                Num p0 = (Num) CollectionsKt.firstOrNull((List) INSTANCE.numbers(c.getText()));
                if (p0 != null) {
                    return check$numOnScreen(list, p0);
                }
                return false;
            case 3:
                return check$dateOnScreen(list, c.getText()) || set.contains(c.getText());
            case 4:
                List<Line> $this$any$iv = list;
                if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                    return false;
                }
                for (Object element$iv : $this$any$iv) {
                    Line it = (Line) element$iv;
                    Set<String> tokens = it.getTokens();
                    String lowerCase = c.getText().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (tokens.contains(lowerCase)) {
                        return true;
                    }
                }
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final boolean check$grounded(Set<String> set, List<Line> list, Num n) {
        return (n.getScaled() == null || !set.contains(n.getScaled())) && check$numOnScreen(list, n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean check$groundedRaw(Set<String> set, List<Line> list, String raw) {
        Num p0 = (Num) CollectionsKt.firstOrNull((List) INSTANCE.numbers(raw));
        return p0 != null && check$grounded(set, list, p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String check$lambda$122$lambda$121(String $line, List $known, MatchResult m) {
        BigDecimal x;
        Intrinsics.checkNotNullParameter(m, "m");
        Num n = INSTANCE.num(m);
        String scaled = n.getScaled();
        if (scaled == null || (x = StringsKt.toBigDecimalOrNull(scaled)) == null) {
            return null;
        }
        Regex regex = APPROX_BEFORE;
        boolean z = false;
        String strSubstring = $line.substring(0, m.getRange().getFirst());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (!regex.containsMatchIn(strSubstring)) {
            return null;
        }
        String str = n.getValue() + n.getMagnitude();
        List $this$any$iv = $known;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                BigDecimal it = (BigDecimal) element$iv;
                z = true;
                if (INSTANCE.roundsTo(x, it, true)) {
                }
            }
            z = false;
        }
        if (z) {
            return str;
        }
        return null;
    }
}
