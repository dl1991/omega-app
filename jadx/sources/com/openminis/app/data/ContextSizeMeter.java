package com.openminis.app.data;

import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.AgentSchemaNode;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentToolParam;
import com.openminis.app.data.model.LLMMessage;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: ContextPolicy.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003*\u0002\u0018J\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002OPB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u001e\u0010\u0004\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0002J\u001e\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0015J\u001d\u0010!\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u001fJ3\u0010(\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010\u00072\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001f0+2\b\u0010,\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010-J\u001d\u0010/\u001a\u00020\u001f2\b\u00100\u001a\u0004\u0018\u00010\u001f2\u0006\u00101\u001a\u00020\u001f¢\u0006\u0002\u00102J3\u00103\u001a\u00020\u001f2\b\u0010)\u001a\u0004\u0018\u00010\u00072\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001f0+2\b\u0010,\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u00104J\u0015\u00105\u001a\u0004\u0018\u00010\u00052\u0006\u00106\u001a\u00020\u0007¢\u0006\u0002\u00107J-\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00052\b\u0010:\u001a\u0004\u0018\u00010\u00052\u0006\u0010;\u001a\u00020\u0005¢\u0006\u0002\u0010<J\u0010\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010@\u001a\u00020\u0007J\u0014\u0010A\u001a\u00020B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020?0\u0015J2\u0010D\u001a\u00020\u00052\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00130\u00152\u0006\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u0005J\u000e\u0010L\u001a\u00020\u00052\u0006\u0010M\u001a\u00020NR\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010\u001e\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u00020JX\u0082\u0004¢\u0006\u0004\n\u0002\u0010K¨\u0006Q"}, d2 = {"Lcom/openminis/app/data/ContextSizeMeter;", "", "<init>", "()V", "estimateTokens", "", "text", "", "PER_MESSAGE_OVERHEAD", "PER_TOOL_USE_OVERHEAD", "PER_TOOL_RESULT_OVERHEAD", "REASONING_FIELD_OVERHEAD", "wireEscapeTokens", "estimateWireTokens", "part", "Lcom/openminis/app/data/model/AgentContentPart;", "message", "Lcom/openminis/app/data/model/LLMMessage;", "includeReasoning", "", "messages", "", "estimateCached", "messageEstimateCache", "com/openminis/app/data/ContextSizeMeter$messageEstimateCache$1", "Lcom/openminis/app/data/ContextSizeMeter$messageEstimateCache$1;", "estimateFixedTokens", "systemPrompt", "tools", "Lcom/openminis/app/data/model/AgentToolDefinition;", "CALIBRATION_MIN", "", "CALIBRATION_MAX", "calibrationRatio", "reported", "estimated", "(II)Ljava/lang/Double;", "calibrated", "ratio", "UNCALIBRATED_MODEL_MARGIN", "ratioSource", "modelId", "known", "", "lastLearned", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;)Ljava/lang/String;", "CALIBRATION_FALL_RATE", "smoothed", "previous", "sample", "(Ljava/lang/Double;D)D", "ratioFor", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;)D", "requestedTokens", "overflowMessage", "(Ljava/lang/String;)Ljava/lang/Integer;", "ratioAfterOverflow", "current", "requested", "window", "(DILjava/lang/Integer;I)D", "ESTIMATOR_VERSION", "calibrationSample", "Lcom/openminis/app/data/ContextSizeMeter$CalibrationSample;", "usageJson", "replayCalibration", "Lcom/openminis/app/data/ContextSizeMeter$CalibrationState;", "samples", "warmUpDrop", "sizes", "startsTurn", "restTokens", "budget", "imageTokenCache", "com/openminis/app/data/ContextSizeMeter$imageTokenCache$1", "Lcom/openminis/app/data/ContextSizeMeter$imageTokenCache$1;", "imageTokens", "data", "", "CalibrationSample", "CalibrationState", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextSizeMeter {
    public static final int $stable = 0;
    public static final double CALIBRATION_FALL_RATE = 0.3d;
    public static final double CALIBRATION_MAX = 8.0d;
    public static final double CALIBRATION_MIN = 0.8d;
    public static final int ESTIMATOR_VERSION = 3;
    public static final int PER_MESSAGE_OVERHEAD = 8;
    public static final int PER_TOOL_RESULT_OVERHEAD = 6;
    public static final int PER_TOOL_USE_OVERHEAD = 22;
    public static final int REASONING_FIELD_OVERHEAD = 6;
    public static final double UNCALIBRATED_MODEL_MARGIN = 1.2d;
    public static final ContextSizeMeter INSTANCE = new ContextSizeMeter();
    private static final ContextSizeMeter$messageEstimateCache$1 messageEstimateCache = new ContextSizeMeter$messageEstimateCache$1();
    private static final ContextSizeMeter$imageTokenCache$1 imageTokenCache = new ContextSizeMeter$imageTokenCache$1();

    private ContextSizeMeter() {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x004a  */
    public final int estimateTokens(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int letters = 0;
        int digits = 0;
        int asciiOther = 0;
        int nonAscii = 0;
        int i = 0;
        while (i < text.length()) {
            int cp = text.codePointAt(i);
            if (cp >= 128) {
                nonAscii++;
            } else {
                boolean z = false;
                if (65 <= cp && cp < 91) {
                    letters++;
                } else {
                    if (97 <= cp && cp < 123) {
                        letters++;
                    } else {
                        if (48 <= cp && cp < 58) {
                            z = true;
                        }
                        if (z) {
                            digits++;
                        } else {
                            asciiOther++;
                        }
                    }
                }
            }
            i += Character.charCount(cp);
        }
        double tokens = (((double) letters) / 4.5d) + (((double) digits) / 2.0d) + (((double) asciiOther) * 0.35d) + ((double) nonAscii);
        return (int) Math.ceil(tokens);
    }

    public final int wireEscapeTokens(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int escaped = 0;
        int length = text.length();
        for (int i = 0; i < length; i++) {
            char c = text.charAt(i);
            switch (c) {
                case '\t':
                case '\n':
                case '\r':
                case '\"':
                case '\\':
                    escaped++;
                    break;
            }
        }
        return (int) Math.ceil(((double) escaped) * 0.35d);
    }

    public final int estimateWireTokens(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return 0;
        }
        return wireEscapeTokens(text) + estimateTokens(text);
    }

    public final int estimateTokens(AgentContentPart part) {
        Intrinsics.checkNotNullParameter(part, "part");
        if (part instanceof AgentContentPart.Text) {
            return estimateWireTokens(((AgentContentPart.Text) part).getText());
        }
        if (part instanceof AgentContentPart.ToolUse) {
            int iEstimateTokens = estimateTokens(((AgentContentPart.ToolUse) part).getName()) + estimateTokens(((AgentContentPart.ToolUse) part).getId());
            String string = ((AgentContentPart.ToolUse) part).getInput().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return iEstimateTokens + estimateWireTokens(string) + 22;
        }
        if (part instanceof AgentContentPart.ToolResult) {
            int iEstimateWireTokens = estimateWireTokens(((AgentContentPart.ToolResult) part).getContent()) + estimateTokens(((AgentContentPart.ToolResult) part).getId()) + 6;
            byte[] it = ((AgentContentPart.ToolResult) part).getImageData();
            return iEstimateWireTokens + (it != null ? INSTANCE.imageTokens(it) : 0);
        }
        if (part instanceof AgentContentPart.ImageData) {
            return imageTokens(((AgentContentPart.ImageData) part).getData());
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ int estimateTokens$default(ContextSizeMeter contextSizeMeter, LLMMessage lLMMessage, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return contextSizeMeter.estimateTokens(lLMMessage, z);
    }

    public final int estimateTokens(LLMMessage message, boolean includeReasoning) {
        int iEstimateWireTokens;
        String it;
        Intrinsics.checkNotNullParameter(message, "message");
        int iImageTokens = 0;
        if (!message.getContentParts().isEmpty()) {
            iEstimateWireTokens = 0;
            for (AgentContentPart it2 : message.getContentParts()) {
                iEstimateWireTokens += INSTANCE.estimateTokens(it2);
            }
        } else {
            iEstimateWireTokens = estimateWireTokens(message.getContent());
        }
        int body = iEstimateWireTokens;
        int iEstimateWireTokens2 = (includeReasoning && message.getRole() == LLMMessage.Role.ASSISTANT && (it = message.getReasoningContent()) != null) ? INSTANCE.estimateWireTokens(it) + 6 : 0;
        int reasoning = iEstimateWireTokens2;
        int i = body + 8 + reasoning;
        for (LLMMessage.ImagePart it3 : message.getImageParts()) {
            iImageTokens += INSTANCE.imageTokens(it3.getData());
        }
        return i + iImageTokens;
    }

    public static /* synthetic */ int estimateTokens$default(ContextSizeMeter contextSizeMeter, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return contextSizeMeter.estimateTokens((List<LLMMessage>) list, z);
    }

    public final int estimateTokens(List<LLMMessage> messages, boolean includeReasoning) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        int iEstimateCached = 0;
        for (LLMMessage it : messages) {
            iEstimateCached += INSTANCE.estimateCached(it, includeReasoning);
        }
        return iEstimateCached;
    }

    static /* synthetic */ int estimateCached$default(ContextSizeMeter contextSizeMeter, LLMMessage lLMMessage, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return contextSizeMeter.estimateCached(lLMMessage, z);
    }

    private final int estimateCached(LLMMessage message, boolean includeReasoning) {
        String id = message.getDbMessageId();
        if (id == null) {
            return estimateTokens(message, includeReasoning);
        }
        StringBuilder $this$estimateCached_u24lambda_u245 = new StringBuilder();
        $this$estimateCached_u24lambda_u245.append(id).append('|').append(message.getContent().length()).append('|').append(message.getContentParts().size());
        if (includeReasoning) {
            StringBuilder sbAppend = $this$estimateCached_u24lambda_u245.append("|rc");
            String reasoningContent = message.getReasoningContent();
            sbAppend.append(reasoningContent != null ? reasoningContent.length() : -1);
        }
        for (AgentContentPart part : message.getContentParts()) {
            if (part instanceof AgentContentPart.Text) {
                $this$estimateCached_u24lambda_u245.append("|t").append(((AgentContentPart.Text) part).getText().length());
            } else if (part instanceof AgentContentPart.ToolUse) {
                $this$estimateCached_u24lambda_u245.append("|u").append(((AgentContentPart.ToolUse) part).getInput().length()).append(AbstractJsonLexerKt.COLON).append(((AgentContentPart.ToolUse) part).getInput().toString().length()).append(((AgentContentPart.ToolUse) part).isOffloadedArgument() ? "o" : "");
            } else if (part instanceof AgentContentPart.ToolResult) {
                StringBuilder sbAppend2 = $this$estimateCached_u24lambda_u245.append("|r").append(((AgentContentPart.ToolResult) part).getContent().length()).append(IOUtils.DIR_SEPARATOR_UNIX);
                byte[] imageData = ((AgentContentPart.ToolResult) part).getImageData();
                sbAppend2.append(imageData != null ? imageData.length : 0);
            } else {
                if (!(part instanceof AgentContentPart.ImageData)) {
                    throw new NoWhenBranchMatchedException();
                }
                $this$estimateCached_u24lambda_u245.append("|i").append(((AgentContentPart.ImageData) part).getData().length);
            }
        }
        for (LLMMessage.ImagePart img : message.getImageParts()) {
            $this$estimateCached_u24lambda_u245.append("|p").append(img.getData().length);
        }
        String shape = $this$estimateCached_u24lambda_u245.toString();
        synchronized (messageEstimateCache) {
            Integer num = (Integer) messageEstimateCache.get((Object) shape);
            if (num != null) {
                return num.intValue();
            }
            int tokens = estimateTokens(message, includeReasoning);
            synchronized (messageEstimateCache) {
                messageEstimateCache.put(shape, Integer.valueOf(tokens));
                Unit unit = Unit.INSTANCE;
            }
            return tokens;
        }
    }

    public final int estimateFixedTokens(String systemPrompt, List<AgentToolDefinition> tools) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        int total = systemPrompt != null ? INSTANCE.estimateTokens(systemPrompt) : 0;
        for (AgentToolDefinition tool : tools) {
            total += estimateTokens(tool.getName()) + estimateTokens(tool.getDescription()) + 10;
            for (Map.Entry<String, AgentToolParam> entry : tool.getParameters().entrySet()) {
                String name = entry.getKey();
                AgentToolParam param = entry.getValue();
                total += estimateTokens(name) + estimateTokens(param.getDescription()) + 4;
                Iterable enumValues = param.getEnumValues();
                if (enumValues != null) {
                    Iterable $this$forEach$iv = enumValues;
                    for (Object element$iv : $this$forEach$iv) {
                        total += INSTANCE.estimateTokens((String) element$iv) + 1;
                    }
                }
                AgentSchemaNode it = param.getSchema();
                if (it != null) {
                    total += INSTANCE.estimateTokens(it.getEstimationText()) + 8;
                }
            }
        }
        return total;
    }

    public final Double calibrationRatio(int reported, int estimated) {
        if (reported <= 0 || estimated <= 0) {
            return null;
        }
        return Double.valueOf(RangesKt.coerceIn(((double) reported) / ((double) estimated), 0.8d, 8.0d));
    }

    public final int calibrated(int estimated, double ratio) {
        return (int) Math.ceil(((double) estimated) * ratio);
    }

    public final String ratioSource(String modelId, Map<String, Double> known, Double lastLearned) {
        Intrinsics.checkNotNullParameter(known, "known");
        if (modelId == null || !known.containsKey(modelId)) {
            return lastLearned == null ? "default" : "borrowed";
        }
        return "own";
    }

    public final double smoothed(Double previous, double sample) {
        if (previous == null || sample >= previous.doubleValue()) {
            return sample;
        }
        return previous.doubleValue() + ((sample - previous.doubleValue()) * 0.3d);
    }

    public final double ratioFor(String modelId, Map<String, Double> known, Double lastLearned) {
        Double d;
        Intrinsics.checkNotNullParameter(known, "known");
        if (modelId != null && (d = known.get(modelId)) != null) {
            double it = d.doubleValue();
            return it;
        }
        if (lastLearned == null) {
            return 1.0d;
        }
        double last = lastLearned.doubleValue();
        return RangesKt.coerceAtMost(Math.max(last, 1.0d) * 1.2d, 8.0d);
    }

    public final Integer requestedTokens(String overflowMessage) {
        Intrinsics.checkNotNullParameter(overflowMessage, "overflowMessage");
        String cleaned = new Regex("(?<=\\d),(?=\\d{3})").replace(overflowMessage, "");
        return (Integer) SequencesKt.maxOrNull(SequencesKt.filter(SequencesKt.mapNotNull(Regex.findAll$default(new Regex("\\d{4,}"), cleaned, 0, 2, null), new Function1() { // from class: com.openminis.app.data.ContextSizeMeter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextSizeMeter.requestedTokens$lambda$13((MatchResult) obj);
            }
        }), new Function1() { // from class: com.openminis.app.data.ContextSizeMeter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ContextSizeMeter.requestedTokens$lambda$14(((Integer) obj).intValue()));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer requestedTokens$lambda$13(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.toIntOrNull(it.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean requestedTokens$lambda$14(int it) {
        return it >= 1000;
    }

    public final double ratioAfterOverflow(double current, int estimated, Integer requested, int window) {
        if (estimated <= 0) {
            return current;
        }
        Integer plausible = null;
        if (requested != null) {
            int it = requested.intValue();
            if (window <= 0 || (((double) it) >= ((double) window) * 0.9d && ((double) it) <= ((double) window) * 4.0d)) {
                plausible = requested;
            }
        }
        double target = plausible != null ? plausible.intValue() : ((double) Math.max(window, 1)) * 1.02d;
        return RangesKt.coerceAtMost(Math.max(current, target / ((double) estimated)), 8.0d);
    }

    /* JADX INFO: compiled from: ContextPolicy.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/data/ContextSizeMeter$CalibrationSample;", "", "reported", "", "estimated", "fixedTokens", "modelId", "", "<init>", "(IIILjava/lang/String;)V", "getReported", "()I", "getEstimated", "getFixedTokens", "getModelId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CalibrationSample {
        public static final int $stable = 0;
        private final int estimated;
        private final int fixedTokens;
        private final String modelId;
        private final int reported;

        public static /* synthetic */ CalibrationSample copy$default(CalibrationSample calibrationSample, int i, int i2, int i3, String str, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = calibrationSample.reported;
            }
            if ((i4 & 2) != 0) {
                i2 = calibrationSample.estimated;
            }
            if ((i4 & 4) != 0) {
                i3 = calibrationSample.fixedTokens;
            }
            if ((i4 & 8) != 0) {
                str = calibrationSample.modelId;
            }
            return calibrationSample.copy(i, i2, i3, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getReported() {
            return this.reported;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEstimated() {
            return this.estimated;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFixedTokens() {
            return this.fixedTokens;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getModelId() {
            return this.modelId;
        }

        public final CalibrationSample copy(int reported, int estimated, int fixedTokens, String modelId) {
            return new CalibrationSample(reported, estimated, fixedTokens, modelId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CalibrationSample)) {
                return false;
            }
            CalibrationSample calibrationSample = (CalibrationSample) other;
            return this.reported == calibrationSample.reported && this.estimated == calibrationSample.estimated && this.fixedTokens == calibrationSample.fixedTokens && Intrinsics.areEqual(this.modelId, calibrationSample.modelId);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.reported) * 31) + Integer.hashCode(this.estimated)) * 31) + Integer.hashCode(this.fixedTokens)) * 31) + (this.modelId == null ? 0 : this.modelId.hashCode());
        }

        public String toString() {
            return "CalibrationSample(reported=" + this.reported + ", estimated=" + this.estimated + ", fixedTokens=" + this.fixedTokens + ", modelId=" + this.modelId + ")";
        }

        public CalibrationSample(int reported, int estimated, int fixedTokens, String modelId) {
            this.reported = reported;
            this.estimated = estimated;
            this.fixedTokens = fixedTokens;
            this.modelId = modelId;
        }

        public final int getEstimated() {
            return this.estimated;
        }

        public final int getFixedTokens() {
            return this.fixedTokens;
        }

        public final String getModelId() {
            return this.modelId;
        }

        public final int getReported() {
            return this.reported;
        }
    }

    /* JADX INFO: compiled from: ContextPolicy.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0000J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JD\u0010\u001a\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006!"}, d2 = {"Lcom/openminis/app/data/ContextSizeMeter$CalibrationState;", "", "ratios", "", "", "", "lastLearned", "fixedTokens", "", "samples", "<init>", "(Ljava/util/Map;Ljava/lang/Double;II)V", "getRatios", "()Ljava/util/Map;", "getLastLearned", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getFixedTokens", "()I", "getSamples", "carryingOver", "learned", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/Map;Ljava/lang/Double;II)Lcom/openminis/app/data/ContextSizeMeter$CalibrationState;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CalibrationState {
        public static final int $stable = 8;
        private final int fixedTokens;
        private final Double lastLearned;
        private final Map<String, Double> ratios;
        private final int samples;

        public CalibrationState() {
            this(null, null, 0, 0, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CalibrationState copy$default(CalibrationState calibrationState, Map map, Double d, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                map = calibrationState.ratios;
            }
            if ((i3 & 2) != 0) {
                d = calibrationState.lastLearned;
            }
            if ((i3 & 4) != 0) {
                i = calibrationState.fixedTokens;
            }
            if ((i3 & 8) != 0) {
                i2 = calibrationState.samples;
            }
            return calibrationState.copy(map, d, i, i2);
        }

        public final Map<String, Double> component1() {
            return this.ratios;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Double getLastLearned() {
            return this.lastLearned;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFixedTokens() {
            return this.fixedTokens;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSamples() {
            return this.samples;
        }

        public final CalibrationState copy(Map<String, Double> ratios, Double lastLearned, int fixedTokens, int samples) {
            Intrinsics.checkNotNullParameter(ratios, "ratios");
            return new CalibrationState(ratios, lastLearned, fixedTokens, samples);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CalibrationState)) {
                return false;
            }
            CalibrationState calibrationState = (CalibrationState) other;
            return Intrinsics.areEqual(this.ratios, calibrationState.ratios) && Intrinsics.areEqual((Object) this.lastLearned, (Object) calibrationState.lastLearned) && this.fixedTokens == calibrationState.fixedTokens && this.samples == calibrationState.samples;
        }

        public int hashCode() {
            return (((((this.ratios.hashCode() * 31) + (this.lastLearned == null ? 0 : this.lastLearned.hashCode())) * 31) + Integer.hashCode(this.fixedTokens)) * 31) + Integer.hashCode(this.samples);
        }

        public String toString() {
            return "CalibrationState(ratios=" + this.ratios + ", lastLearned=" + this.lastLearned + ", fixedTokens=" + this.fixedTokens + ", samples=" + this.samples + ")";
        }

        public CalibrationState(Map<String, Double> ratios, Double lastLearned, int fixedTokens, int samples) {
            Intrinsics.checkNotNullParameter(ratios, "ratios");
            this.ratios = ratios;
            this.lastLearned = lastLearned;
            this.fixedTokens = fixedTokens;
            this.samples = samples;
        }

        public /* synthetic */ CalibrationState(Map map, Double d, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? MapsKt.emptyMap() : map, (i3 & 2) != 0 ? null : d, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
        }

        public final Map<String, Double> getRatios() {
            return this.ratios;
        }

        public final Double getLastLearned() {
            return this.lastLearned;
        }

        public final int getFixedTokens() {
            return this.fixedTokens;
        }

        public final int getSamples() {
            return this.samples;
        }

        public final CalibrationState carryingOver(CalibrationState learned) {
            Intrinsics.checkNotNullParameter(learned, "learned");
            Map mapPlus = MapsKt.plus(this.ratios, learned.ratios);
            Double d = learned.lastLearned;
            if (d == null) {
                d = this.lastLearned;
            }
            return copy$default(this, mapPlus, d, learned.fixedTokens > 0 ? learned.fixedTokens : this.fixedTokens, 0, 8, null);
        }
    }

    public final CalibrationSample calibrationSample(String usageJson) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(usageJson, "usageJson");
        try {
            Result.Companion companion = Result.INSTANCE;
            ContextSizeMeter contextSizeMeter = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(usageJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject o = (JSONObject) objM13175constructorimpl;
        if (o == null) {
            return null;
        }
        if (o.optInt("estimatorVersion", 1) != 3) {
            return null;
        }
        int reported = o.optInt("latestContextTokens", 0);
        int estimated = o.optInt("estimatedRequestTokens", 0);
        if (reported <= 0 || estimated <= 0) {
            return null;
        }
        String it = o.optString("calibrationModelId", "");
        Intrinsics.checkNotNull(it);
        String model = it.length() > 0 ? it : null;
        return new CalibrationSample(reported, estimated, o.optInt("estimatedFixedTokens", 0), model);
    }

    public final CalibrationState replayCalibration(List<CalibrationSample> samples) {
        Double dValueOf;
        Intrinsics.checkNotNullParameter(samples, "samples");
        Map ratios = new LinkedHashMap();
        Double last = null;
        int fixed = 0;
        int count = 0;
        for (CalibrationSample s : samples) {
            Double dCalibrationRatio = calibrationRatio(s.getReported(), s.getEstimated());
            if (dCalibrationRatio != null) {
                double sample = dCalibrationRatio.doubleValue();
                count++;
                if (s.getModelId() != null) {
                    dValueOf = Double.valueOf(smoothed((Double) ratios.get(s.getModelId()), sample));
                    double it = dValueOf.doubleValue();
                    ratios.put(s.getModelId(), Double.valueOf(it));
                } else {
                    dValueOf = Double.valueOf(sample);
                }
                last = dValueOf;
                fixed = s.getFixedTokens();
            }
        }
        return new CalibrationState(ratios, last, fixed, count);
    }

    public final int warmUpDrop(List<Integer> sizes, List<Boolean> startsTurn, int restTokens, int budget) {
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        Intrinsics.checkNotNullParameter(startsTurn, "startsTurn");
        if (!(sizes.size() == startsTurn.size())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int total = CollectionsKt.sumOfInt(sizes);
        int drop = 0;
        while (drop < sizes.size() && total + restTokens >= budget) {
            int drop2 = drop + 1;
            int drop3 = sizes.get(drop).intValue();
            while (true) {
                total -= drop3;
                drop = drop2;
                int drop4 = sizes.size();
                if (drop >= drop4 || startsTurn.get(drop).booleanValue()) {
                    break;
                }
                drop2 = drop + 1;
                drop3 = sizes.get(drop).intValue();
            }
        }
        return drop;
    }

    public final int imageTokens(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int head = Arrays.hashCode(ArraysKt.copyOfRange(data, 0, Math.min(64, data.length)));
        int tail = Arrays.hashCode(ArraysKt.copyOfRange(data, Math.max(0, data.length - 64), data.length));
        String key = data.length + "-" + head + "-" + tail;
        synchronized (imageTokenCache) {
            Integer num = (Integer) imageTokenCache.get((Object) key);
            if (num != null) {
                return num.intValue();
            }
            int tokens = BPETokenizer.INSTANCE.countImageTokens(data);
            synchronized (imageTokenCache) {
                imageTokenCache.put(key, Integer.valueOf(tokens));
                Unit unit = Unit.INSTANCE;
            }
            return tokens;
        }
    }
}
