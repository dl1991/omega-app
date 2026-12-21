package com.mibot.core.cap.mcp;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.action.ActionRisk;
import com.mibot.core.action.Risk;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Trust;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.ToolExecution;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u001a6\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0000\u001a\u0014\u0010\u0012\u001a\u00020\t2\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H\u0000\u001a$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u001c\u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001bH\u0000\u001a\"\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020!H\u0000\u001a\u0018\u0010\"\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0002\u001a(\u0010#\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0017H\u0002\u001a\u0010\u0010(\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0000\u001af\u0010)\u001a\u00020*2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020\u00172\u001c\u00103\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020605\u0012\u0006\u0012\u0004\u0018\u00010704H\u0082@¢\u0006\u0002\u00108\"\u000e\u0010\u0016\u001a\u00020\u0017X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"mcpApprovalRisk", "Lcom/mibot/core/action/Risk;", "a", "Lcom/mibot/core/cap/mcp/McpAnnotations;", "trust", "Lcom/mibot/core/cap/mcp/McpTrust;", "assembleMcpTool", "Lcom/mibot/core/cap/mcp/McpToolAssembly;", "capability", "", "endpoint", "Lcom/mibot/core/cap/mcp/McpEndpoint;", "descriptor", "Lcom/mibot/core/cap/mcp/McpToolDescriptor;", HintConstants.AUTOFILL_HINT_NAME, "assemble", "Lkotlin/Function0;", "Lcom/mibot/core/tool/AgentTool;", "mcpAssemblyReason", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "MCP_TOOL_NAME_MAX", "", "MCP_INITIAL_HASH_CHARS", "MCP_MAX_HASH_CHARS", "mcpToolNames", "", "serverId", "toolNames", "mcpToolName", "toolName", "short", "", "mcpPlainToolName", "mcpShortToolName", "hashChars", "round", "UNSAFE_NAME_CHARS", "Lkotlin/text/Regex;", "mcpSafe", "mcpExecution", "Lcom/mibot/core/tool/ToolExecution;", "storeName", "budget", "Lcom/mibot/core/cap/mcp/McpBudget;", "costUnits", "", "resultStore", "Lcom/mibot/core/cap/mcp/McpResultStore;", "previewChars", NotificationCompat.CATEGORY_CALL, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/mibot/core/cap/mcp/McpResult;", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/cap/mcp/McpBudget;JLcom/mibot/core/cap/mcp/McpResultStore;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpClientKt {
    private static final int MCP_INITIAL_HASH_CHARS = 8;
    private static final int MCP_MAX_HASH_CHARS = 56;
    public static final int MCP_TOOL_NAME_MAX = 64;
    private static final Regex UNSAFE_NAME_CHARS = new Regex("[^A-Za-z0-9_]");

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpClientKt$mcpExecution$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpClientKt", f = "McpClient.kt", i = {0, 0, 0, 0, 0}, l = {404}, m = "mcpExecution", n = {"capability", "serverId", "storeName", "resultStore", "previewChars"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpClientKt.mcpExecution(null, null, null, null, 0L, null, 0, null, this);
        }
    }

    public static final Risk mcpApprovalRisk(McpAnnotations a, McpTrust trust) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(trust, "trust");
        if (Intrinsics.areEqual((Object) a.getDestructiveHint(), (Object) true)) {
            return new Risk(ActionRisk.Irreversible, false, null, 6, null);
        }
        if (Intrinsics.areEqual((Object) a.getOpenWorldHint(), (Object) true)) {
            return new Risk(ActionRisk.External, false, null, 6, null);
        }
        return (Intrinsics.areEqual((Object) a.getReadOnlyHint(), (Object) true) && trust == McpTrust.TrustAnnotations) ? new Risk(ActionRisk.Read, false, null, 6, null) : new Risk(ActionRisk.Change, false, null, 6, null);
    }

    public static /* synthetic */ Risk mcpApprovalRisk$default(McpAnnotations mcpAnnotations, McpTrust mcpTrust, int i, Object obj) {
        if ((i & 2) != 0) {
            mcpTrust = McpTrust.TrustAnnotations;
        }
        return mcpApprovalRisk(mcpAnnotations, mcpTrust);
    }

    public static final McpToolAssembly assembleMcpTool(String capability, McpEndpoint endpoint, McpToolDescriptor descriptor, String name, Function0<? extends AgentTool> assemble) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(assemble, "assemble");
        try {
            return new McpToolAssembly(assemble.invoke(), null);
        } catch (Exception e) {
            String reason = mcpAssemblyReason(e);
            return new McpToolAssembly(new McpFailedTool(capability, endpoint.getServerId(), descriptor, name, reason), "tool '" + descriptor.getName() + "': " + reason);
        }
    }

    public static final String mcpAssemblyReason(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        String type = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
        if (type == null) {
            type = "Exception";
        }
        String it = e.getMessage();
        String str = null;
        if (it != null) {
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it != null) {
                str = ": " + it;
            }
        }
        if (str == null) {
            str = "";
        }
        String detail = str;
        return StringsKt.take(new Regex("\\s+").replace(type + detail, StringUtils.SPACE), 500);
    }

    public static final List<String> mcpToolNames(String serverId, List<String> toolNames) throws NoSuchAlgorithmException {
        String candidate;
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        Intrinsics.checkNotNullParameter(toolNames, "toolNames");
        if (!(toolNames.size() == CollectionsKt.toSet(toolNames).size())) {
            throw new IllegalArgumentException(("duplicate MCP tool names: " + toolNames).toString());
        }
        List<String> $this$map$iv = toolNames;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(mcpPlainToolName(serverId, it));
        }
        List plain = (List) destination$iv$iv;
        final List $this$groupingBy$iv = plain;
        Map counts = GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.mibot.core.cap.mcp.McpClientKt$mcpToolNames$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<String> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(String element) {
                String it2 = element;
                return it2;
            }
        });
        Iterable $this$filter$iv = CollectionsKt.getIndices(toolNames);
        Collection destination$iv$iv2 = new ArrayList();
        for (Integer num : $this$filter$iv) {
            int it2 = num.intValue();
            if (((String) plain.get(it2)).length() > 64 || ((Number) MapsKt.getValue(counts, plain.get(it2))).intValue() > 1) {
                destination$iv$iv2.add(num);
            }
        }
        List shortened = (List) destination$iv$iv2;
        Iterable $this$filterNot$iv = CollectionsKt.getIndices(toolNames);
        Collection destination$iv$iv3 = new ArrayList();
        for (Integer num2 : $this$filterNot$iv) {
            int it3 = num2.intValue();
            if (!shortened.contains(Integer.valueOf(it3))) {
                destination$iv$iv3.add(num2);
            }
        }
        Iterable $this$associate$iv = (List) destination$iv$iv3;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv4 = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            int it4 = ((Number) element$iv$iv).intValue();
            Map counts2 = counts;
            Pair pair = TuplesKt.to(toolNames.get(it4), plain.get(it4));
            destination$iv$iv4.put(pair.getFirst(), pair.getSecond());
            counts = counts2;
        }
        Map assigned = MapsKt.toMutableMap(destination$iv$iv4);
        Set used = CollectionsKt.toMutableSet(assigned.values());
        List $this$map$iv2 = shortened;
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            int it5 = ((Number) item$iv$iv2).intValue();
            destination$iv$iv5.add(toolNames.get(it5));
        }
        Iterable $this$forEach$iv = CollectionsKt.sorted((List) destination$iv$iv5);
        for (Object element$iv : $this$forEach$iv) {
            String name = (String) element$iv;
            int hashChars = 8;
            int round = 0;
            while (true) {
                candidate = mcpShortToolName(serverId, name, hashChars, round);
                if (used.add(candidate)) {
                    break;
                }
                if (hashChars < MCP_MAX_HASH_CHARS) {
                    hashChars += 8;
                } else {
                    round++;
                }
            }
            assigned.put(name, candidate);
        }
        List<String> $this$map$iv3 = toolNames;
        Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv3 : $this$map$iv3) {
            String it6 = (String) item$iv$iv3;
            destination$iv$iv6.add((String) MapsKt.getValue(assigned, it6));
        }
        return (List) destination$iv$iv6;
    }

    public static /* synthetic */ String mcpToolName$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return mcpToolName(str, str2, z);
    }

    public static final String mcpToolName(String serverId, String toolName, boolean z) {
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        String plain = mcpPlainToolName(serverId, toolName);
        return (z || plain.length() > 64) ? mcpShortToolName(serverId, toolName, 8, 0) : plain;
    }

    private static final String mcpPlainToolName(String serverId, String toolName) {
        return "mcp_" + mcpSafe(serverId) + DshToolRegistry.SEP + mcpSafe(toolName);
    }

    private static final String mcpShortToolName(String serverId, String toolName, int hashChars, int round) throws NoSuchAlgorithmException {
        StringBuilder sbAppend;
        if (round == 0) {
            sbAppend = new StringBuilder();
        } else {
            sbAppend = new StringBuilder();
            sbAppend = sbAppend.append(round).append("\u0000");
        }
        String material = sbAppend.append(serverId).append("\u0000").append(toolName).toString();
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = material.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(digest);
        String hash = CollectionsKt.joinToString$default(ArraysKt.take(digest, hashChars / 2), "", null, null, 0, null, new Function1() { // from class: com.mibot.core.cap.mcp.McpClientKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpClientKt.mcpShortToolName$lambda$11(((Byte) obj).byteValue());
            }
        }, 30, null);
        String head = "mcp_" + StringsKt.take(mcpSafe(serverId), 8) + DshToolRegistry.SEP + mcpSafe(toolName);
        return StringsKt.take(head, (64 - hashChars) - 1) + "_" + hash;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence mcpShortToolName$lambda$11(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String mcpSafe(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return UNSAFE_NAME_CHARS.replace(name, "_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object mcpExecution(String str, String str2, String str3, McpBudget budget, long costUnits, McpResultStore mcpResultStore, int previewChars, Function1<? super Continuation<? super McpResult>, ? extends Object> function1, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        String capability;
        String storeName;
        McpResultStore resultStore;
        String serverId;
        Object objInvoke;
        int previewChars2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                capability = str;
                storeName = str3;
                resultStore = mcpResultStore;
                serverId = str2;
                if (budget.charge(costUnits)) {
                    anonymousClass1.L$0 = capability;
                    anonymousClass1.L$1 = serverId;
                    anonymousClass1.L$2 = storeName;
                    anonymousClass1.L$3 = resultStore;
                    anonymousClass1.I$0 = previewChars;
                    anonymousClass1.label = 1;
                    objInvoke = function1.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    previewChars2 = previewChars;
                } else {
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(builder$iv, "error", "mcp_cost_limit");
                    return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
                }
                break;
            case 1:
                previewChars2 = anonymousClass1.I$0;
                resultStore = (McpResultStore) anonymousClass1.L$3;
                storeName = (String) anonymousClass1.L$2;
                String serverId2 = (String) anonymousClass1.L$1;
                capability = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                serverId = serverId2;
                objInvoke = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        McpResult result = (McpResult) objInvoke;
        boolean z = result.getText().length() > previewChars2;
        String strSave = null;
        if (z && resultStore != null) {
            strSave = resultStore.save(serverId, storeName, result.getText());
        }
        String ref = strSave;
        if (!z || ref != null) {
            String preview = z ? StringsKt.take(result.getText(), previewChars2) : result.getText();
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, "ok", Boxing.boxBoolean(result.isError() ? false : true));
            JsonElementBuildersKt.put(builder$iv2, "text", Untrusted.INSTANCE.wrap(preview));
            if (ref != null) {
                JsonElementBuildersKt.put(builder$iv2, "fullResult", ref);
            }
            if (z) {
                JsonElementBuildersKt.put(builder$iv2, "truncated", Boxing.boxBoolean(true));
            }
            return new ToolExecution(builder$iv2.build(), null, null, null, null, null, null, null, null, CollectionsKt.listOf(new Observation(ObsKind.Output, preview, capability, null, null, null, Trust.Untrusted, null, null, 0, 0L, 0, 4024, null)), null, 0L, 3582, null);
        }
        JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv3, "ok", Boxing.boxBoolean(false));
        JsonElementBuildersKt.put(builder$iv3, "error", "mcp_result_too_large");
        return new ToolExecution(builder$iv3.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }
}
