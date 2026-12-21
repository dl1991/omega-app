package com.openminis.app.ui.chat;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import coil.util.Utils;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.provider.ImageBudget;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/ChatHistoryRebuild;", "", "<init>", "()V", "TAG", "", "toLLMMessage", "Lcom/openminis/app/data/model/LLMMessage;", "entity", "Lcom/openminis/app/data/db/MessageEntity;", "mediaBaseDir", "Ljava/io/File;", "visionPlaceholderFor", "Lkotlin/Function1;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatHistoryRebuild {
    public static final int $stable = 0;
    public static final ChatHistoryRebuild INSTANCE = new ChatHistoryRebuild();
    private static final String TAG = "ChatViewModel";

    private ChatHistoryRebuild() {
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0075. Please report as an issue. */
    public final LLMMessage toLLMMessage(MessageEntity entity, File mediaBaseDir, Function1<? super String, String> visionPlaceholderFor) {
        LLMMessage.Role r;
        String textContent;
        String body;
        int i;
        JSONArray array;
        int i2;
        JSONObject inputJson;
        byte[] bytes;
        String mimeType;
        String text;
        File mediaBaseDir2 = mediaBaseDir;
        Function1<? super String, String> visionPlaceholderFor2 = visionPlaceholderFor;
        String str = "ChatViewModel";
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(mediaBaseDir2, "mediaBaseDir");
        Intrinsics.checkNotNullParameter(visionPlaceholderFor2, "visionPlaceholderFor");
        int i3 = 0;
        LLMMessage.Role r2 = Intrinsics.areEqual(entity.getRole(), "user") ? LLMMessage.Role.USER : LLMMessage.Role.ASSISTANT;
        List contentParts = new ArrayList();
        List imageParts = new ArrayList();
        try {
            JSONArray array2 = new JSONArray(entity.getPartsJson());
            int length = array2.length();
            String textContent2 = "";
            int i4 = 0;
            while (i4 < length) {
                try {
                    JSONObject obj = array2.getJSONObject(i4);
                    String strOptString = obj.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                    if (strOptString != null) {
                        i = i3;
                        array = array2;
                        i2 = length;
                        r = r2;
                        switch (strOptString.hashCode()) {
                            case -1140106033:
                                body = str;
                                if (strOptString.equals("toolUse")) {
                                    JSONObject v = obj.getJSONObject("value");
                                    String inputStr = v.optString("input", "{}");
                                    try {
                                        inputJson = new JSONObject(inputStr);
                                    } catch (Exception e) {
                                        inputJson = new JSONObject();
                                    }
                                    String strOptString2 = v.optString("toolUseId", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                    String strOptString3 = v.optString(HintConstants.AUTOFILL_HINT_NAME, "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                    String strOptString4 = v.optString("thoughtSignature", "");
                                    contentParts.add(new AgentContentPart.ToolUse(strOptString2, strOptString3, inputJson, strOptString4.length() == 0 ? null : strOptString4, false, 16, null));
                                }
                                break;
                            case -900786673:
                                if (!strOptString.equals("mediaRef")) {
                                    body = str;
                                } else {
                                    JSONObject v2 = obj.optJSONObject("value");
                                    if (v2 != null) {
                                        String rel = v2.optString("relativePath", "");
                                        Intrinsics.checkNotNull(rel);
                                        if (!(rel.length() == 0)) {
                                            String mime = v2.optString("mimeType", Utils.MIME_TYPE_JPEG);
                                            if (!PastedMedia.INSTANCE.isPastedRef(mime, v2.optString("originalFileName", null))) {
                                                Intrinsics.checkNotNull(mime);
                                                body = str;
                                                if (StringsKt.startsWith$default(mime, "image/", false, 2, (Object) null)) {
                                                    File file = new File(mediaBaseDir2, rel);
                                                    if (file.exists()) {
                                                        try {
                                                            byte[] original = FilesKt.readBytes(file);
                                                            String strOptString5 = v2.optString("linuxPath", "");
                                                            String restoredPath = strOptString5.length() == 0 ? null : strOptString5;
                                                            ImageBudget.Downscaled downscaled = ImageBudget.INSTANCE.downscaleForModel(file, original);
                                                            if (downscaled == null || (bytes = downscaled.getBytes()) == null) {
                                                                bytes = original;
                                                            }
                                                            if (downscaled == null || (mimeType = downscaled.getMimeType()) == null) {
                                                                mimeType = mime;
                                                            }
                                                            String sendMime = mimeType;
                                                            String restoredPlaceholder = visionPlaceholderFor2.invoke(restoredPath);
                                                            Intrinsics.checkNotNull(sendMime);
                                                            imageParts.add(new LLMMessage.ImagePart(bytes, sendMime, restoredPath, restoredPlaceholder));
                                                            contentParts.add(new AgentContentPart.ImageData(bytes, sendMime, restoredPath, restoredPlaceholder));
                                                            if (downscaled != null) {
                                                                contentParts.add(new AgentContentPart.Text(ImageBudget.INSTANCE.downscaleNote(downscaled, restoredPath)));
                                                            }
                                                        } catch (Exception e2) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                File pf = new File(mediaBaseDir2, rel);
                                                try {
                                                    text = pf.exists() ? FilesKt.readText(pf, Charsets.UTF_8) : null;
                                                } catch (Exception e3) {
                                                    AppLogger.INSTANCE.warning(str, "[Paste] restore failed for " + rel + ": " + e3.getMessage());
                                                    text = null;
                                                }
                                                String body2 = text;
                                                String resolved = body2 == null ? PastedMedia.MISSING_PLACEHOLDER : body2;
                                                if (body2 == null) {
                                                    AppLogger.INSTANCE.warning(str, "[Paste] missing pasted file for " + rel + " — substituting placeholder");
                                                }
                                                String textContent3 = textContent2 + resolved;
                                                try {
                                                    contentParts.add(new AgentContentPart.Text(resolved));
                                                    body = str;
                                                    textContent2 = textContent3;
                                                } catch (Exception e4) {
                                                    String textContent4 = entity.getPartsJson();
                                                    contentParts.add(new AgentContentPart.Text(entity.getPartsJson()));
                                                    textContent = textContent4;
                                                    return new LLMMessage(r, textContent, imageParts, null, contentParts, entity.getId(), entity.getReasoningContent(), 8, null);
                                                }
                                            }
                                        } else {
                                            body = str;
                                        }
                                    } else {
                                        body = str;
                                    }
                                }
                                break;
                            case -395736107:
                                if (!strOptString.equals("toolResult")) {
                                    body = str;
                                } else {
                                    JSONObject v3 = obj.getJSONObject("value");
                                    String strOptString6 = v3.optString("toolUseId", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                                    String strOptString7 = v3.optString(HintConstants.AUTOFILL_HINT_NAME, "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                                    String strOptString8 = v3.optString("output", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                                    contentParts.add(new AgentContentPart.ToolResult(strOptString6, strOptString7, strOptString8, !v3.optBoolean("success", true), null, null, null, 112, null));
                                    body = str;
                                }
                                break;
                            case 3556653:
                                try {
                                    if (!strOptString.equals("text")) {
                                        body = str;
                                    } else {
                                        String value = obj.optString("value", "");
                                        Intrinsics.checkNotNull(value);
                                        if (StringsKt.contains$default((CharSequence) value, (CharSequence) "<user-attached-files>", false, 2, (Object) null)) {
                                            contentParts.add(new AgentContentPart.Text(value));
                                        } else {
                                            String textContent5 = textContent2 + value;
                                            try {
                                                contentParts.add(new AgentContentPart.Text(value));
                                                textContent2 = textContent5;
                                            } catch (Exception e5) {
                                                String textContent6 = entity.getPartsJson();
                                                contentParts.add(new AgentContentPart.Text(entity.getPartsJson()));
                                                textContent = textContent6;
                                                return new LLMMessage(r, textContent, imageParts, null, contentParts, entity.getId(), entity.getReasoningContent(), 8, null);
                                            }
                                        }
                                        body = str;
                                    }
                                    break;
                                } catch (Exception e6) {
                                }
                                break;
                            default:
                                body = str;
                                break;
                        }
                        return new LLMMessage(r, textContent, imageParts, null, contentParts, entity.getId(), entity.getReasoningContent(), 8, null);
                    }
                    body = str;
                    i = i3;
                    r = r2;
                    array = array2;
                    i2 = length;
                    i4++;
                    mediaBaseDir2 = mediaBaseDir;
                    visionPlaceholderFor2 = visionPlaceholderFor;
                    str = body;
                    i3 = i;
                    array2 = array;
                    length = i2;
                    r2 = r;
                } catch (Exception e7) {
                    r = r2;
                }
            }
            r = r2;
            textContent = textContent2;
        } catch (Exception e8) {
            r = r2;
        }
        return new LLMMessage(r, textContent, imageParts, null, contentParts, entity.getId(), entity.getReasoningContent(), 8, null);
    }
}
