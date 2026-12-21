package com.openminis.app.ui.chat;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.MediaRef;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J:\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tJ\u001a\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J(\u0010\u0010\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u0014¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/chat/ChatPartsJson;", "", "<init>", "()V", "escapeJson", "", "text", "buildUserPartsJson", "mediaRefPartsJson", "", "attachedFilesXml", "bodyPartsJson", "buildMediaRefPartJson", "ref", "Lcom/openminis/app/data/model/MediaRef;", "linuxPath", "toolResultPartsJson", "results", "Lcom/openminis/app/data/model/AgentContentPart$ToolResult;", "durationsMs", "", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatPartsJson {
    public static final int $stable = 0;
    public static final ChatPartsJson INSTANCE = new ChatPartsJson();

    private ChatPartsJson() {
    }

    public final String escapeJson(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder sb = new StringBuilder("\"");
        int length = text.length();
        for (int i = 0; i < length; i++) {
            char c = text.charAt(i);
            switch (c) {
                case '\t':
                    sb.append("\\t");
                    break;
                case '\n':
                    sb.append("\\n");
                    break;
                case '\r':
                    sb.append("\\r");
                    break;
                case '\"':
                    sb.append("\\\"");
                    break;
                case '\\':
                    sb.append("\\\\");
                    break;
                default:
                    if (c < ' ') {
                        String str = String.format("\\u%04x", Arrays.copyOf(new Object[]{Integer.valueOf(c)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        sb.append(str);
                    } else {
                        sb.append(c);
                    }
                    break;
            }
        }
        sb.append("\"");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String buildUserPartsJson$default(ChatPartsJson chatPartsJson, String str, List list, String str2, List list2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            list2 = null;
        }
        return chatPartsJson.buildUserPartsJson(str, list, str2, list2);
    }

    public final String buildUserPartsJson(String text, List<String> mediaRefPartsJson, String attachedFilesXml, List<String> bodyPartsJson) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mediaRefPartsJson, "mediaRefPartsJson");
        List parts = new ArrayList();
        if (bodyPartsJson != null) {
            parts.addAll(bodyPartsJson);
        } else {
            if ((text.length() > 0) || mediaRefPartsJson.isEmpty()) {
                parts.add("{\"type\":\"text\",\"value\":" + escapeJson(text) + "}");
            }
        }
        parts.addAll(mediaRefPartsJson);
        if (attachedFilesXml != null) {
            parts.add("{\"type\":\"text\",\"value\":" + INSTANCE.escapeJson(attachedFilesXml) + "}");
        }
        return CollectionsKt.joinToString$default(parts, ",", "[", "]", 0, null, null, 56, null);
    }

    public static /* synthetic */ String buildMediaRefPartJson$default(ChatPartsJson chatPartsJson, MediaRef mediaRef, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return chatPartsJson.buildMediaRefPartJson(mediaRef, str);
    }

    public final String buildMediaRefPartJson(MediaRef ref, String linuxPath) throws JSONException {
        Intrinsics.checkNotNullParameter(ref, "ref");
        JSONObject value = new JSONObject().put("id", ref.getId()).put("relativePath", ref.getRelativePath()).put("mimeType", ref.getMimeType());
        if (ref.getOriginalFileName() != null) {
            value.put("originalFileName", ref.getOriginalFileName());
        }
        if (linuxPath != null) {
            value.put("linuxPath", linuxPath);
        }
        String string = new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "mediaRef").put("value", value).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String toolResultPartsJson(List<AgentContentPart.ToolResult> results, Map<String, Long> durationsMs) {
        Map<String, Long> durationsMs2 = durationsMs;
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(durationsMs2, "durationsMs");
        StringBuilder $this$toolResultPartsJson_u24lambda_u242 = new StringBuilder();
        int i = 0;
        $this$toolResultPartsJson_u24lambda_u242.append("[");
        List<AgentContentPart.ToolResult> $this$forEachIndexed$iv = results;
        int $i$f$forEachIndexed = 0;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AgentContentPart.ToolResult result = (AgentContentPart.ToolResult) item$iv;
            if (index$iv > 0) {
                $this$toolResultPartsJson_u24lambda_u242.append(",");
            }
            String snapshotText = INSTANCE.escapeJson(CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(result.getContent()), 30), StringUtils.LF, null, null, 0, null, null, 62, null));
            int i2 = i;
            $this$toolResultPartsJson_u24lambda_u242.append("{\"type\":\"toolResult\",\"value\":{\"toolUseId\":" + INSTANCE.escapeJson(result.getId()) + ",\"name\":" + INSTANCE.escapeJson(result.getName()) + ",\"output\":" + INSTANCE.escapeJson(result.getContent()) + ",\"success\":" + (!result.isError()) + ",\"snapshot\":{\"type\":\"text\",\"text\":" + snapshotText + ToolDurationWire.INSTANCE.snapshotField(durationsMs2.get(result.getId())) + "}}}");
            durationsMs2 = durationsMs;
            index$iv = index$iv2;
            i = i2;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
            $i$f$forEachIndexed = $i$f$forEachIndexed;
        }
        $this$toolResultPartsJson_u24lambda_u242.append("]");
        String partsJson = $this$toolResultPartsJson_u24lambda_u242.toString();
        return partsJson;
    }
}
