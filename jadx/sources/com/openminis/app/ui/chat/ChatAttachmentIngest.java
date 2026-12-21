package com.openminis.app.ui.chat;

import android.net.Uri;
import android.util.Log;
import com.openminis.app.agent.userask.UserAskNotificationPlan;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.MediaRef;
import com.openminis.app.data.storage.MediaStore;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.provider.ImageBudget;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002DEB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J8\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bJH\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u001d\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001eJd\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050#2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050#2\b\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020\u00052\u0016\u0010\u001d\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001eJx\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0#2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0006\u0012\u0004\u0018\u00010.0\u001e2\f\u0010/\u001a\b\u0012\u0004\u0012\u000201002\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00150\u001e2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002050\u001eJH\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\u00052\u0012\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0#002\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002050\u001eJ4\u0010;\u001a\u00020<2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050#2\u0006\u0010>\u001a\u00020)2\u0016\u0010\u001d\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001eJH\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u00020\u00052\b\u0010A\u001a\u0004\u0018\u00010\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0#2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00180#2\b\u0010C\u001a\u0004\u0018\u00010\u00052\b\u0010'\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/openminis/app/ui/chat/ChatAttachmentIngest;", "", "<init>", "()V", "TAG", "", "uniqueUploadFileName", "dir", "Ljava/io/File;", "original", "ingestImage", "Lcom/openminis/app/ui/chat/ChatAttachmentIngest$IngestedImage;", "rawBytes", "", "mimeType", "fileName", "sessionId", "mediaStore", "Lcom/openminis/app/data/storage/MediaStore;", "uploadsHostDir", "addModelImage", "", "parts", "", "Lcom/openminis/app/data/model/AgentContentPart;", "part", "Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "path", "note", "visionPlaceholderFor", "Lkotlin/Function1;", "liveUserTurn", "Lcom/openminis/app/data/model/LLMMessage;", "modelBody", "imageParts", "", "imageUploadPaths", "imageModelNotes", "attachedFilesXml", "dbMessageId", "prepare", "Lcom/openminis/app/ui/chat/PreparedAttachments;", "attachments", "Lcom/openminis/app/ui/chat/InputAttachment;", "filesDir", "openStream", "Ljava/io/InputStream;", "clockMs", "Lkotlin/Function0;", "", "onBudgetMutated", "Lcom/openminis/app/provider/ImageBudget$BudgetResult;", "fileUri", "Landroid/net/Uri;", "pastedParts", "Lcom/openminis/app/ui/chat/PastedParts;", "text", "buffer", "Lcom/openminis/app/ui/chat/PastedText;", "queuedTurn", "Lcom/openminis/app/ui/chat/ChatAttachmentIngest$QueuedTurn;", "texts", "prepared", "queuedHistoryMessage", "userText", "pastedModelText", "combinedParts", "interruptReminder", "IngestedImage", "QueuedTurn", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ChatAttachmentIngest {
    public static final int $stable = 0;
    public static final ChatAttachmentIngest INSTANCE = new ChatAttachmentIngest();
    private static final String TAG = "ChatViewModel";

    private ChatAttachmentIngest() {
    }

    public final String uniqueUploadFileName(File dir, String original) {
        String base;
        String strSubstring;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(original, "original");
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(original, '/', (String) null, 2, (Object) null), '\\', (String) null, 2, (Object) null);
        if (StringsKt.isBlank(strSubstringAfterLast$default)) {
            strSubstringAfterLast$default = "image.jpg";
        }
        String raw = strSubstringAfterLast$default;
        String sanitized = new Regex("[^A-Za-z0-9._-]").replace(raw, "_");
        if (!new File(dir, sanitized).exists()) {
            return sanitized;
        }
        int dot = StringsKt.lastIndexOf$default(sanitized, '.', 0, false, 6, (Object) null);
        if (dot > 0) {
            base = sanitized.substring(0, dot);
            Intrinsics.checkNotNullExpressionValue(base, "substring(...)");
        } else {
            base = sanitized;
        }
        if (dot > 0) {
            strSubstring = sanitized.substring(dot);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        String ext = strSubstring;
        int n = 1;
        while (true) {
            String candidate = base + "_" + n + ext;
            if (!new File(dir, candidate).exists()) {
                return candidate;
            }
            n++;
        }
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/ChatAttachmentIngest$IngestedImage;", "", "ref", "Lcom/openminis/app/data/model/MediaRef;", "imagePart", "Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "modelNote", "", "linuxPath", "mediaRefPartJson", "<init>", "(Lcom/openminis/app/data/model/MediaRef;Lcom/openminis/app/data/model/LLMMessage$ImagePart;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRef", "()Lcom/openminis/app/data/model/MediaRef;", "getImagePart", "()Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "getModelNote", "()Ljava/lang/String;", "getLinuxPath", "getMediaRefPartJson", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final class IngestedImage {
        public static final int $stable = 8;
        private final LLMMessage.ImagePart imagePart;
        private final String linuxPath;
        private final String mediaRefPartJson;
        private final String modelNote;
        private final MediaRef ref;

        public IngestedImage(MediaRef ref, LLMMessage.ImagePart imagePart, String modelNote, String linuxPath, String mediaRefPartJson) {
            Intrinsics.checkNotNullParameter(ref, "ref");
            Intrinsics.checkNotNullParameter(imagePart, "imagePart");
            Intrinsics.checkNotNullParameter(mediaRefPartJson, "mediaRefPartJson");
            this.ref = ref;
            this.imagePart = imagePart;
            this.modelNote = modelNote;
            this.linuxPath = linuxPath;
            this.mediaRefPartJson = mediaRefPartJson;
        }

        public final MediaRef getRef() {
            return this.ref;
        }

        public final LLMMessage.ImagePart getImagePart() {
            return this.imagePart;
        }

        public final String getModelNote() {
            return this.modelNote;
        }

        public final String getLinuxPath() {
            return this.linuxPath;
        }

        public final String getMediaRefPartJson() {
            return this.mediaRefPartJson;
        }
    }

    public final IngestedImage ingestImage(byte[] rawBytes, String mimeType, String fileName, String sessionId, MediaStore mediaStore, File uploadsHostDir) {
        byte[] bytes;
        boolean z;
        Intrinsics.checkNotNullParameter(rawBytes, "rawBytes");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(mediaStore, "mediaStore");
        Intrinsics.checkNotNullParameter(uploadsHostDir, "uploadsHostDir");
        try {
            MediaRef ref = mediaStore.saveMedia(rawBytes, mimeType, sessionId, fileName);
            ImageBudget.Downscaled downscaled = ImageBudget.downscaleForModel$default(ImageBudget.INSTANCE, rawBytes, 0, 2, (Object) null);
            if (downscaled == null || (bytes = downscaled.getBytes()) == null) {
                bytes = rawBytes;
            }
            byte[] inferenceBytes = bytes;
            String safeName = uniqueUploadFileName(uploadsHostDir, fileName);
            File dest = new File(uploadsHostDir, safeName);
            try {
                FilesKt.writeBytes(dest, rawBytes);
                z = true;
            } catch (Exception e) {
                Log.w("ChatViewModel", "uploads write failed for " + fileName + ": " + e.getMessage());
                z = false;
            }
            boolean uploadOk = z;
            String linuxPath = uploadOk ? "/var/minis/attachments/uploads/" + safeName : null;
            String mimeType2 = ImageBudget.INSTANCE.sniffFormat(inferenceBytes).getMimeType();
            String inferenceMime = mimeType2 == null ? mimeType : mimeType2;
            return new IngestedImage(ref, new LLMMessage.ImagePart(inferenceBytes, inferenceMime, linuxPath, (String) null, 8, (DefaultConstructorMarker) null), downscaled != null ? ImageBudget.INSTANCE.downscaleNote(downscaled, linuxPath) : null, linuxPath, ChatPartsJson.INSTANCE.buildMediaRefPartJson(ref, linuxPath));
        } catch (Exception e2) {
            Log.e("ChatViewModel", "Failed to persist image attachment " + fileName, e2);
            return null;
        }
    }

    public final void addModelImage(List<AgentContentPart> parts, LLMMessage.ImagePart part, String path, String note, Function1<? super String, String> visionPlaceholderFor) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(part, "part");
        Intrinsics.checkNotNullParameter(visionPlaceholderFor, "visionPlaceholderFor");
        if (path != null) {
            parts.add(new AgentContentPart.Text("[attached image: " + path + "]"));
        }
        parts.add(new AgentContentPart.ImageData(part.getData(), part.getMimeType(), path, (String) visionPlaceholderFor.invoke(path)));
        if (note != null) {
            parts.add(new AgentContentPart.Text(note));
        }
    }

    public final LLMMessage liveUserTurn(String modelBody, List<LLMMessage.ImagePart> imageParts, List<String> imageUploadPaths, List<String> imageModelNotes, String attachedFilesXml, String dbMessageId, Function1<? super String, String> visionPlaceholderFor) {
        Intrinsics.checkNotNullParameter(modelBody, "modelBody");
        Intrinsics.checkNotNullParameter(imageParts, "imageParts");
        Intrinsics.checkNotNullParameter(imageUploadPaths, "imageUploadPaths");
        Intrinsics.checkNotNullParameter(imageModelNotes, "imageModelNotes");
        Intrinsics.checkNotNullParameter(dbMessageId, "dbMessageId");
        Intrinsics.checkNotNullParameter(visionPlaceholderFor, "visionPlaceholderFor");
        List userContentParts = new ArrayList();
        if (modelBody.length() > 0) {
            userContentParts.add(new AgentContentPart.Text(modelBody));
        }
        List<LLMMessage.ImagePart> $this$forEachIndexed$iv = imageParts;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LLMMessage.ImagePart part = (LLMMessage.ImagePart) item$iv;
            int idx = index$iv;
            INSTANCE.addModelImage(userContentParts, part, (String) CollectionsKt.getOrNull(imageUploadPaths, idx), (String) CollectionsKt.getOrNull(imageModelNotes, idx), visionPlaceholderFor);
            index$iv = index$iv2;
        }
        if (attachedFilesXml != null) {
            userContentParts.add(new AgentContentPart.Text(attachedFilesXml));
        }
        return new LLMMessage(LLMMessage.Role.USER, modelBody, imageParts, (List) null, userContentParts, dbMessageId, (String) null, 72, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:123:0x0415  */
    public final PreparedAttachments prepare(List<InputAttachment> attachments, String sessionId, File filesDir, MediaStore mediaStore, Function1<? super InputAttachment, ? extends InputStream> openStream, Function0<Long> clockMs, Function1<? super ImageBudget.BudgetResult, Unit> onBudgetMutated, Function1<? super File, ? extends Uri> fileUri) {
        List imageNames;
        List newImageParts;
        List imageUploadPaths;
        List imageMediaRefPartsJson;
        List imageUris;
        String xml;
        List nonImageNames;
        List imageMediaRefPartsJson2;
        File uploadsHostDir;
        List imageNames2;
        List imageUris2;
        List imageUploadPaths2;
        List imageModelNotes;
        File dest;
        boolean z;
        MediaStore mediaStore2;
        MediaRef mediaRef;
        MediaRef ref;
        List nonImageUris;
        List nonImageMediaRefPartsJson;
        Long lValueOf;
        Throwable th;
        Throwable th2;
        List nonImageNames2;
        byte[] bArr;
        String nowStr;
        MediaStore mediaStore3 = mediaStore;
        Function1<? super InputAttachment, ? extends InputStream> function1 = openStream;
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(mediaStore3, "mediaStore");
        Intrinsics.checkNotNullParameter(function1, "openStream");
        Intrinsics.checkNotNullParameter(clockMs, "clockMs");
        Intrinsics.checkNotNullParameter(onBudgetMutated, "onBudgetMutated");
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        List imageParts = new ArrayList();
        List imageUris3 = new ArrayList();
        List imageMediaRefPartsJson3 = new ArrayList();
        List nonImageNames3 = new ArrayList();
        List nonImageUris2 = new ArrayList();
        List imageMediaRefPartsJson4 = new ArrayList();
        List nonImageMediaRefPartsJson2 = new ArrayList();
        List imageUploadPaths3 = new ArrayList();
        List imageModelNotes2 = new ArrayList();
        List nonImageMediaRefPartsJson3 = nonImageMediaRefPartsJson2;
        List imageMediaRefPartsJson5 = imageMediaRefPartsJson4;
        File $this$prepare_u24lambda_u245 = new File(filesDir, "minis-sessions/" + sessionId + "/attachments/uploads");
        $this$prepare_u24lambda_u245.mkdirs();
        List metas = new ArrayList();
        long nowMs = ((Number) clockMs.invoke()).longValue();
        List metas2 = metas;
        File uploadsHostDir2 = $this$prepare_u24lambda_u245;
        SimpleDateFormat $this$prepare_u24lambda_u246 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        $this$prepare_u24lambda_u246.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat isoFormatter = $this$prepare_u24lambda_u246;
        String nowStr2 = isoFormatter.format(new Date(nowMs));
        Iterator<InputAttachment> it = attachments.iterator();
        while (true) {
            String nowStr3 = nowStr2;
            if (!it.hasNext()) {
                List nonImageNames4 = nonImageNames3;
                List imageNames3 = imageMediaRefPartsJson3;
                List imageUris4 = imageUris3;
                List imageUploadPaths4 = imageUploadPaths3;
                List imageModelNotes3 = imageModelNotes2;
                List imageMediaRefPartsJson6 = imageMediaRefPartsJson5;
                List metas3 = metas2;
                String nowStr4 = nowStr3;
                List nonImageUris3 = nonImageUris2;
                List imageParts2 = imageParts;
                List nonImageUris4 = nonImageMediaRefPartsJson3;
                if (imageParts2.isEmpty()) {
                    imageNames = imageNames3;
                    newImageParts = imageModelNotes3;
                    imageUploadPaths = imageUploadPaths4;
                    imageMediaRefPartsJson = imageMediaRefPartsJson6;
                    imageUris = imageUris4;
                } else {
                    ImageBudget imageBudget = ImageBudget.INSTANCE;
                    List $this$map$iv = imageParts2;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        LLMMessage.ImagePart it2 = (LLMMessage.ImagePart) item$iv$iv;
                        destination$iv$iv.add(it2.getData());
                    }
                    ImageBudget.BudgetResult budgetResult = imageBudget.applyMessageBudget((List) destination$iv$iv);
                    Iterable $this$mapIndexed$iv = budgetResult.getKeptBytes();
                    int $i$f$mapIndexed = 0;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                    int index$iv$iv = 0;
                    for (Object item$iv$iv2 : $this$mapIndexed$iv) {
                        int index$iv$iv2 = index$iv$iv + 1;
                        if (index$iv$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Iterable $this$mapIndexed$iv2 = $this$mapIndexed$iv;
                        byte[] kept = (byte[]) item$iv$iv2;
                        LLMMessage.ImagePart orig = (LLMMessage.ImagePart) imageParts2.get(index$iv$iv);
                        int $i$f$mapIndexed2 = $i$f$mapIndexed;
                        destination$iv$iv2.add(kept == orig.getData() ? orig : new LLMMessage.ImagePart(kept, "image/jpeg", orig.getLinuxPath(), (String) null, 8, (DefaultConstructorMarker) null));
                        index$iv$iv = index$iv$iv2;
                        $this$mapIndexed$iv = $this$mapIndexed$iv2;
                        $i$f$mapIndexed = $i$f$mapIndexed2;
                    }
                    List imageModelNotes4 = (List) destination$iv$iv2;
                    int newSize = imageModelNotes4.size();
                    imageParts2.clear();
                    imageParts2.addAll(imageModelNotes4);
                    while (imageUris4.size() > newSize) {
                        imageUris4.remove(imageUris4.size() - 1);
                    }
                    imageUris = imageUris4;
                    while (imageNames3.size() > newSize) {
                        imageNames3.remove(imageNames3.size() - 1);
                    }
                    imageNames = imageNames3;
                    while (imageMediaRefPartsJson6.size() > newSize) {
                        imageMediaRefPartsJson6.remove(imageMediaRefPartsJson6.size() - 1);
                    }
                    imageMediaRefPartsJson = imageMediaRefPartsJson6;
                    while (imageUploadPaths4.size() > newSize) {
                        imageUploadPaths4.remove(imageUploadPaths4.size() - 1);
                    }
                    imageUploadPaths = imageUploadPaths4;
                    while (imageModelNotes3.size() > newSize) {
                        List newImageParts2 = imageModelNotes4;
                        imageModelNotes3.remove(imageModelNotes3.size() - 1);
                        imageModelNotes4 = newImageParts2;
                    }
                    newImageParts = imageModelNotes3;
                    if (budgetResult.getMutated()) {
                        onBudgetMutated.invoke(budgetResult);
                    }
                }
                if (metas3.isEmpty()) {
                    xml = null;
                } else {
                    StringBuilder $this$prepare_u24lambda_u2414 = new StringBuilder();
                    $this$prepare_u24lambda_u2414.append("<user-attached-files>\n");
                    Iterator it3 = metas3.iterator();
                    while (it3.hasNext()) {
                        UploadMeta m = (UploadMeta) it3.next();
                        Iterator it4 = it3;
                        String urlPath = StringsKt.removePrefix(m.getLinuxPath(), "/var/minis/");
                        $this$prepare_u24lambda_u2414.append("  <file path=\"");
                        $this$prepare_u24lambda_u2414.append(m.getLinuxPath());
                        $this$prepare_u24lambda_u2414.append("\" url=\"minis://");
                        $this$prepare_u24lambda_u2414.append(urlPath);
                        $this$prepare_u24lambda_u2414.append("\" size=\"");
                        $this$prepare_u24lambda_u2414.append(m.getSize());
                        $this$prepare_u24lambda_u2414.append("\" modified=\"");
                        $this$prepare_u24lambda_u2414.append(m.getModifiedIso());
                        $this$prepare_u24lambda_u2414.append("\" />\n");
                        it3 = it4;
                        nowStr4 = nowStr4;
                    }
                    $this$prepare_u24lambda_u2414.append("</user-attached-files>");
                    xml = $this$prepare_u24lambda_u2414.toString();
                }
                return new PreparedAttachments(imageParts2, imageUris, CollectionsKt.plus(imageNames, nonImageNames4), CollectionsKt.plus(imageMediaRefPartsJson, nonImageUris4), imageUploadPaths, xml, nonImageUris3, newImageParts);
            }
            InputAttachment attachment = it.next();
            SimpleDateFormat isoFormatter2 = isoFormatter;
            List nonImageUris5 = nonImageUris2;
            if (attachment.isImage()) {
                try {
                    InputStream inputStream = (InputStream) function1.invoke(attachment);
                    if (inputStream != null) {
                        nonImageNames2 = nonImageNames3;
                        try {
                            InputStream inputStream2 = inputStream;
                            try {
                                InputStream it5 = inputStream2;
                                byte[] bytes = ByteStreamsKt.readBytes(it5);
                                imageNames2 = imageMediaRefPartsJson3;
                                try {
                                    CloseableKt.closeFinally(inputStream2, (Throwable) null);
                                    bArr = bytes;
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("ChatViewModel", "image read failed for " + attachment.getFileName() + ": " + e.getMessage());
                                    bArr = null;
                                }
                            } catch (Throwable th3) {
                                imageNames2 = imageMediaRefPartsJson3;
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(inputStream2, th3);
                                    throw th4;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            imageNames2 = imageMediaRefPartsJson3;
                        }
                    } else {
                        nonImageNames2 = nonImageNames3;
                        imageNames2 = imageMediaRefPartsJson3;
                        bArr = null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    nonImageNames2 = nonImageNames3;
                    imageNames2 = imageMediaRefPartsJson3;
                }
                if (bArr == null) {
                    nowStr2 = nowStr3;
                    isoFormatter = isoFormatter2;
                    nonImageUris2 = nonImageUris5;
                    nonImageNames3 = nonImageNames2;
                    imageUris3 = imageUris3;
                    imageMediaRefPartsJson3 = imageNames2;
                } else {
                    byte[] rawBytes = bArr;
                    List nonImageMediaRefPartsJson4 = nonImageMediaRefPartsJson3;
                    List metas4 = metas2;
                    long nowMs2 = nowMs;
                    List imageMediaRefPartsJson7 = imageMediaRefPartsJson5;
                    File uploadsHostDir3 = uploadsHostDir2;
                    List imageNames4 = imageNames2;
                    List nonImageNames5 = imageUris3;
                    List imageMediaRefPartsJson8 = imageParts;
                    IngestedImage ingested = INSTANCE.ingestImage(rawBytes, attachment.getMimeType(), attachment.getFileName(), sessionId, mediaStore, uploadsHostDir3);
                    if (ingested == null) {
                        imageParts = imageMediaRefPartsJson8;
                        uploadsHostDir2 = uploadsHostDir3;
                        imageMediaRefPartsJson3 = imageNames4;
                        metas2 = metas4;
                        imageUris3 = nonImageNames5;
                        nonImageUris2 = nonImageUris5;
                        nonImageNames3 = nonImageNames2;
                        imageMediaRefPartsJson5 = imageMediaRefPartsJson7;
                        nowStr2 = nowStr3;
                        nowMs = nowMs2;
                        isoFormatter = isoFormatter2;
                        nonImageMediaRefPartsJson3 = nonImageMediaRefPartsJson4;
                        mediaStore3 = mediaStore;
                        function1 = openStream;
                    } else {
                        String linuxPath = ingested.getLinuxPath();
                        if (linuxPath != null) {
                            imageUploadPaths3.add(linuxPath);
                            long length = rawBytes.length;
                            Intrinsics.checkNotNull(nowStr3);
                            nowStr = nowStr3;
                            metas4.add(new UploadMeta(linuxPath, length, nowStr));
                        } else {
                            nowStr = nowStr3;
                        }
                        imageMediaRefPartsJson8.add(ingested.getImagePart());
                        imageModelNotes2.add(ingested.getModelNote());
                        File savedFile = new File(mediaStore.getMediaBaseDir(), ingested.getRef().getRelativePath());
                        nonImageNames5.add(fileUri.invoke(savedFile));
                        imageNames4.add(attachment.getFileName());
                        imageMediaRefPartsJson7.add(ingested.getMediaRefPartJson());
                        imageMediaRefPartsJson5 = imageMediaRefPartsJson7;
                        nowStr2 = nowStr;
                        imageParts = imageMediaRefPartsJson8;
                        uploadsHostDir2 = uploadsHostDir3;
                        imageMediaRefPartsJson3 = imageNames4;
                        metas2 = metas4;
                        imageUris3 = nonImageNames5;
                        nonImageUris2 = nonImageUris5;
                        nonImageNames3 = nonImageNames2;
                        nowMs = nowMs2;
                        isoFormatter = isoFormatter2;
                        nonImageMediaRefPartsJson3 = nonImageMediaRefPartsJson4;
                        mediaStore3 = mediaStore;
                        function1 = openStream;
                    }
                }
            } else {
                List nonImageNames6 = nonImageNames3;
                List imageNames5 = imageMediaRefPartsJson3;
                List imageUris5 = imageUris3;
                long nowMs3 = nowMs;
                List nonImageMediaRefPartsJson5 = nonImageMediaRefPartsJson3;
                List imageNames6 = imageMediaRefPartsJson5;
                List metas5 = metas2;
                File uploadsHostDir4 = uploadsHostDir2;
                List imageParts3 = imageParts;
                nonImageNames6.add(attachment.getFileName());
                String safeName = uniqueUploadFileName(uploadsHostDir4, attachment.getFileName());
                File dest2 = new File(uploadsHostDir4, safeName);
                try {
                    InputStream inputStream3 = (InputStream) openStream.invoke(attachment);
                    if (inputStream3 != null) {
                        uploadsHostDir = uploadsHostDir4;
                        try {
                            InputStream inputStream4 = inputStream3;
                            try {
                                InputStream input = inputStream4;
                                imageNames2 = imageNames5;
                                dest = dest2;
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(dest);
                                    try {
                                        FileOutputStream output = fileOutputStream;
                                        nonImageNames = nonImageNames6;
                                        try {
                                            imageMediaRefPartsJson2 = imageNames6;
                                            imageUris2 = imageUris5;
                                            imageUploadPaths2 = imageUploadPaths3;
                                            imageModelNotes = imageModelNotes2;
                                            z = false;
                                            try {
                                                long jCopyTo$default = ByteStreamsKt.copyTo$default(input, output, 0, 2, (Object) null);
                                                try {
                                                    CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                                                    lValueOf = Long.valueOf(jCopyTo$default);
                                                    try {
                                                        CloseableKt.closeFinally(inputStream4, (Throwable) null);
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        Log.w("ChatViewModel", "non-image upload write failed for " + attachment.getFileName() + ": " + e.getMessage());
                                                        try {
                                                            Result.Companion companion = Result.Companion;
                                                            Result.constructor-impl(Boolean.valueOf(dest.delete()));
                                                        } catch (Throwable th5) {
                                                            Result.Companion companion2 = Result.Companion;
                                                            Result.constructor-impl(ResultKt.createFailure(th5));
                                                        }
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    try {
                                                        throw th;
                                                    } catch (Throwable th7) {
                                                        CloseableKt.closeFinally(inputStream4, th);
                                                        throw th7;
                                                    }
                                                }
                                            } catch (Throwable th8) {
                                                th2 = th8;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th9) {
                                                    CloseableKt.closeFinally(fileOutputStream, th2);
                                                    throw th9;
                                                }
                                            }
                                        } catch (Throwable th10) {
                                            imageMediaRefPartsJson2 = imageNames6;
                                            imageUris2 = imageUris5;
                                            imageUploadPaths2 = imageUploadPaths3;
                                            imageModelNotes = imageModelNotes2;
                                            z = false;
                                            th2 = th10;
                                        }
                                    } catch (Throwable th11) {
                                        nonImageNames = nonImageNames6;
                                        imageMediaRefPartsJson2 = imageNames6;
                                        imageUris2 = imageUris5;
                                        imageUploadPaths2 = imageUploadPaths3;
                                        imageModelNotes = imageModelNotes2;
                                        z = false;
                                        th2 = th11;
                                    }
                                } catch (Throwable th12) {
                                    nonImageNames = nonImageNames6;
                                    imageMediaRefPartsJson2 = imageNames6;
                                    imageUris2 = imageUris5;
                                    imageUploadPaths2 = imageUploadPaths3;
                                    imageModelNotes = imageModelNotes2;
                                    z = false;
                                    th = th12;
                                }
                            } catch (Throwable th13) {
                                nonImageNames = nonImageNames6;
                                imageMediaRefPartsJson2 = imageNames6;
                                imageNames2 = imageNames5;
                                imageUris2 = imageUris5;
                                imageUploadPaths2 = imageUploadPaths3;
                                imageModelNotes = imageModelNotes2;
                                dest = dest2;
                                z = false;
                                th = th13;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            nonImageNames = nonImageNames6;
                            imageMediaRefPartsJson2 = imageNames6;
                            imageNames2 = imageNames5;
                            imageUris2 = imageUris5;
                            imageUploadPaths2 = imageUploadPaths3;
                            imageModelNotes = imageModelNotes2;
                            dest = dest2;
                            z = false;
                        }
                    } else {
                        nonImageNames = nonImageNames6;
                        imageMediaRefPartsJson2 = imageNames6;
                        uploadsHostDir = uploadsHostDir4;
                        imageNames2 = imageNames5;
                        imageUris2 = imageUris5;
                        imageUploadPaths2 = imageUploadPaths3;
                        imageModelNotes = imageModelNotes2;
                        dest = dest2;
                        z = false;
                        lValueOf = null;
                    }
                    z = lValueOf == null ? z : true;
                } catch (Exception e6) {
                    e = e6;
                    nonImageNames = nonImageNames6;
                    imageMediaRefPartsJson2 = imageNames6;
                    uploadsHostDir = uploadsHostDir4;
                    imageNames2 = imageNames5;
                    imageUris2 = imageUris5;
                    imageUploadPaths2 = imageUploadPaths3;
                    imageModelNotes = imageModelNotes2;
                    dest = dest2;
                    z = false;
                }
                boolean uploadOk = z;
                if (uploadOk) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(dest);
                        try {
                            FileInputStream input2 = fileInputStream;
                            mediaStore2 = mediaStore;
                            try {
                                MediaRef mediaRefSaveMediaStreamed = mediaStore2.saveMediaStreamed(input2, attachment.getMimeType(), sessionId, attachment.getFileName());
                                try {
                                    CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                                    mediaRef = mediaRefSaveMediaStreamed;
                                } catch (Exception e7) {
                                    e = e7;
                                    Log.e("ChatViewModel", "Failed to persist non-image attachment " + attachment.getFileName(), e);
                                    mediaRef = null;
                                    ref = mediaRef;
                                    if (ref != null) {
                                        nonImageMediaRefPartsJson = nonImageMediaRefPartsJson5;
                                        nonImageMediaRefPartsJson.add(ChatPartsJson.buildMediaRefPartJson$default(ChatPartsJson.INSTANCE, ref, null, 2, null));
                                        nonImageUris = nonImageUris5;
                                        nonImageUris.add(fileUri.invoke(new File(mediaStore.getMediaBaseDir(), ref.getRelativePath())));
                                    } else {
                                        nonImageUris = nonImageUris5;
                                        nonImageMediaRefPartsJson = nonImageMediaRefPartsJson5;
                                    }
                                    long length2 = dest.length();
                                    Intrinsics.checkNotNull(nowStr3);
                                    metas5.add(new UploadMeta("/var/minis/attachments/uploads/" + safeName, length2, nowStr3));
                                    nonImageMediaRefPartsJson3 = nonImageMediaRefPartsJson;
                                    nowStr2 = nowStr3;
                                    imageParts = imageParts3;
                                    nonImageUris2 = nonImageUris;
                                    metas2 = metas5;
                                    mediaStore3 = mediaStore2;
                                    uploadsHostDir2 = uploadsHostDir;
                                    nonImageNames3 = nonImageNames;
                                    imageMediaRefPartsJson3 = imageNames2;
                                    imageModelNotes2 = imageModelNotes;
                                    nowMs = nowMs3;
                                    isoFormatter = isoFormatter2;
                                    imageUploadPaths3 = imageUploadPaths2;
                                    imageMediaRefPartsJson5 = imageMediaRefPartsJson2;
                                    imageUris3 = imageUris2;
                                    function1 = openStream;
                                }
                                ref = mediaRef;
                                if (ref != null) {
                                    nonImageMediaRefPartsJson = nonImageMediaRefPartsJson5;
                                    nonImageMediaRefPartsJson.add(ChatPartsJson.buildMediaRefPartJson$default(ChatPartsJson.INSTANCE, ref, null, 2, null));
                                    nonImageUris = nonImageUris5;
                                    nonImageUris.add(fileUri.invoke(new File(mediaStore.getMediaBaseDir(), ref.getRelativePath())));
                                } else {
                                    nonImageUris = nonImageUris5;
                                    nonImageMediaRefPartsJson = nonImageMediaRefPartsJson5;
                                }
                                long length3 = dest.length();
                                Intrinsics.checkNotNull(nowStr3);
                                metas5.add(new UploadMeta("/var/minis/attachments/uploads/" + safeName, length3, nowStr3));
                                nonImageMediaRefPartsJson3 = nonImageMediaRefPartsJson;
                                nowStr2 = nowStr3;
                                imageParts = imageParts3;
                                nonImageUris2 = nonImageUris;
                                metas2 = metas5;
                                mediaStore3 = mediaStore2;
                                uploadsHostDir2 = uploadsHostDir;
                                nonImageNames3 = nonImageNames;
                                imageMediaRefPartsJson3 = imageNames2;
                                imageModelNotes2 = imageModelNotes;
                                nowMs = nowMs3;
                                isoFormatter = isoFormatter2;
                                imageUploadPaths3 = imageUploadPaths2;
                                imageMediaRefPartsJson5 = imageMediaRefPartsJson2;
                                imageUris3 = imageUris2;
                                function1 = openStream;
                            } catch (Throwable th14) {
                                th = th14;
                                Throwable th15 = th;
                                try {
                                    throw th15;
                                } catch (Throwable th16) {
                                    CloseableKt.closeFinally(fileInputStream, th15);
                                    throw th16;
                                }
                            }
                        } catch (Throwable th17) {
                            th = th17;
                            mediaStore2 = mediaStore;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        mediaStore2 = mediaStore;
                    }
                } else {
                    nonImageMediaRefPartsJson3 = nonImageMediaRefPartsJson5;
                    nowStr2 = nowStr3;
                    imageParts = imageParts3;
                    nonImageUris2 = nonImageUris5;
                    metas2 = metas5;
                    mediaStore3 = mediaStore;
                    uploadsHostDir2 = uploadsHostDir;
                    nonImageNames3 = nonImageNames;
                    imageMediaRefPartsJson3 = imageNames2;
                    imageModelNotes2 = imageModelNotes;
                    nowMs = nowMs3;
                    isoFormatter = isoFormatter2;
                    imageUploadPaths3 = imageUploadPaths2;
                    imageMediaRefPartsJson5 = imageMediaRefPartsJson2;
                    imageUris3 = imageUris2;
                    function1 = openStream;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J,\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"com/openminis/app/ui/chat/ChatAttachmentIngest$prepare$UploadMeta", "", "linuxPath", "", "size", "", "modifiedIso", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "getLinuxPath", "()Ljava/lang/String;", "getSize", "()J", "getModifiedIso", "component1", "component2", "component3", "copy", "(Ljava/lang/String;JLjava/lang/String;)Lcom/openminis/app/ui/chat/ChatAttachmentIngest$prepare$UploadMeta;", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class UploadMeta {
        private final String linuxPath;
        private final String modifiedIso;
        private final long size;

        public static /* synthetic */ UploadMeta copy$default(UploadMeta uploadMeta, String str, long j, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = uploadMeta.linuxPath;
            }
            if ((i & 2) != 0) {
                j = uploadMeta.size;
            }
            if ((i & 4) != 0) {
                str2 = uploadMeta.modifiedIso;
            }
            return uploadMeta.copy(str, j, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLinuxPath() {
            return this.linuxPath;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getModifiedIso() {
            return this.modifiedIso;
        }

        public final UploadMeta copy(String linuxPath, long size, String modifiedIso) {
            Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
            Intrinsics.checkNotNullParameter(modifiedIso, "modifiedIso");
            return new UploadMeta(linuxPath, size, modifiedIso);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UploadMeta)) {
                return false;
            }
            UploadMeta uploadMeta = (UploadMeta) other;
            return Intrinsics.areEqual(this.linuxPath, uploadMeta.linuxPath) && this.size == uploadMeta.size && Intrinsics.areEqual(this.modifiedIso, uploadMeta.modifiedIso);
        }

        public int hashCode() {
            return (((this.linuxPath.hashCode() * 31) + Long.hashCode(this.size)) * 31) + this.modifiedIso.hashCode();
        }

        public String toString() {
            return "UploadMeta(linuxPath=" + this.linuxPath + ", size=" + this.size + ", modifiedIso=" + this.modifiedIso + ")";
        }

        public UploadMeta(String linuxPath, long size, String modifiedIso) {
            Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
            Intrinsics.checkNotNullParameter(modifiedIso, "modifiedIso");
            this.linuxPath = linuxPath;
            this.size = size;
            this.modifiedIso = modifiedIso;
        }

        public final String getLinuxPath() {
            return this.linuxPath;
        }

        public final String getModifiedIso() {
            return this.modifiedIso;
        }

        public final long getSize() {
            return this.size;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final PastedParts pastedParts(String text, Function0<? extends List<PastedText>> buffer, String sessionId, MediaStore mediaStore, Function1<? super File, ? extends Uri> fileUri) throws NoWhenBranchMatchedException {
        List chunks;
        Iterator it;
        Map byId;
        String str = sessionId;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(str, "sessionId");
        Intrinsics.checkNotNullParameter(mediaStore, "mediaStore");
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        Pair<List<PasteChunk>, Set<Integer>> pairSplitPastePlaceholders = PastedTextBufferKt.splitPastePlaceholders(text, (List) buffer.invoke());
        List chunks2 = (List) pairSplitPastePlaceholders.component1();
        Set consumed = (Set) pairSplitPastePlaceholders.component2();
        if (consumed.isEmpty()) {
            return null;
        }
        Iterable $this$associateBy$iv = (Iterable) buffer.invoke();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            PastedText it2 = (PastedText) element$iv$iv;
            destination$iv$iv.put(Integer.valueOf(it2.getId()), element$iv$iv);
        }
        Map byId2 = destination$iv$iv;
        List parts = new ArrayList();
        StringBuilder model = new StringBuilder();
        List names = new ArrayList();
        List uris = new ArrayList();
        Iterator it3 = chunks2.iterator();
        while (it3.hasNext()) {
            PasteChunk chunk = (PasteChunk) it3.next();
            if (chunk instanceof PasteChunk.Text) {
                parts.add("{\"type\":\"text\",\"value\":" + ChatPartsJson.INSTANCE.escapeJson(((PasteChunk.Text) chunk).getValue()) + "}");
                model.append(((PasteChunk.Text) chunk).getValue());
                chunks = chunks2;
                it = it3;
                byId = byId2;
            } else {
                if (!(chunk instanceof PasteChunk.Pasted)) {
                    throw new NoWhenBranchMatchedException();
                }
                PastedText entry = (PastedText) byId2.get(Integer.valueOf(((PasteChunk.Pasted) chunk).getId()));
                if (entry != null) {
                    try {
                        chunks = chunks2;
                        try {
                            byte[] bytes = entry.getText().getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            it = it3;
                            try {
                                byId = byId2;
                                try {
                                    MediaRef ref = mediaStore.saveMedia(bytes, PastedMedia.MIME, str, PastedMedia.INSTANCE.fileNameFor(((PasteChunk.Pasted) chunk).getId()));
                                    parts.add(ChatPartsJson.buildMediaRefPartJson$default(ChatPartsJson.INSTANCE, ref, null, 2, null));
                                    model.append(entry.getText());
                                    String originalFileName = ref.getOriginalFileName();
                                    if (originalFileName == null) {
                                        originalFileName = PastedMedia.INSTANCE.fileNameFor(((PasteChunk.Pasted) chunk).getId());
                                    }
                                    names.add(originalFileName);
                                    Boolean.valueOf(uris.add(fileUri.invoke(new File(mediaStore.getMediaBaseDir(), ref.getRelativePath()))));
                                } catch (Exception e) {
                                    e = e;
                                    AppLogger.INSTANCE.warning("ChatViewModel", "[Paste] saveMedia failed for #" + ((PasteChunk.Pasted) chunk).getId() + ", inlining: " + e.getMessage());
                                    parts.add("{\"type\":\"text\",\"value\":" + ChatPartsJson.INSTANCE.escapeJson(entry.getText()) + "}");
                                    model.append(entry.getText());
                                    str = sessionId;
                                    chunks2 = chunks;
                                    it3 = it;
                                    byId2 = byId;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                byId = byId2;
                                AppLogger.INSTANCE.warning("ChatViewModel", "[Paste] saveMedia failed for #" + ((PasteChunk.Pasted) chunk).getId() + ", inlining: " + e.getMessage());
                                parts.add("{\"type\":\"text\",\"value\":" + ChatPartsJson.INSTANCE.escapeJson(entry.getText()) + "}");
                                model.append(entry.getText());
                                str = sessionId;
                                chunks2 = chunks;
                                it3 = it;
                                byId2 = byId;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            it = it3;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        chunks = chunks2;
                        it = it3;
                        byId = byId2;
                    }
                }
            }
            chunks2 = chunks;
            it3 = it;
            byId2 = byId;
        }
        AppLogger.INSTANCE.info("ChatViewModel", "[Paste] " + consumed.size() + " placeholder(s) -> mediaRef: " + text.length() + " chars in bubble, " + model.length() + " chars to model");
        String string = model.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new PastedParts(parts, string, names, uris, consumed);
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/ChatAttachmentIngest$QueuedTurn;", "", "parts", "", "Lcom/openminis/app/data/model/AgentContentPart;", "text", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getParts", "()Ljava/util/List;", "getText", "()Ljava/lang/String;", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final class QueuedTurn {
        public static final int $stable = 8;
        private final List<AgentContentPart> parts;
        private final String text;

        public QueuedTurn(List<AgentContentPart> list, String text) {
            Intrinsics.checkNotNullParameter(list, "parts");
            Intrinsics.checkNotNullParameter(text, "text");
            this.parts = list;
            this.text = text;
        }

        public final List<AgentContentPart> getParts() {
            return this.parts;
        }

        public final String getText() {
            return this.text;
        }
    }

    public final QueuedTurn queuedTurn(List<String> texts, PreparedAttachments prepared, Function1<? super String, String> visionPlaceholderFor) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        Intrinsics.checkNotNullParameter(prepared, "prepared");
        Intrinsics.checkNotNullParameter(visionPlaceholderFor, "visionPlaceholderFor");
        List combinedParts = new ArrayList();
        StringBuilder combinedText = new StringBuilder();
        for (String text : texts) {
            if (text.length() > 0) {
                if (combinedText.length() > 0) {
                    combinedText.append("\n\n");
                }
                combinedText.append(text);
                combinedParts.add(new AgentContentPart.Text(text));
            }
        }
        Iterable $this$forEachIndexed$iv = prepared.getImageParts();
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LLMMessage.ImagePart part = (LLMMessage.ImagePart) item$iv;
            int idx = index$iv;
            INSTANCE.addModelImage(combinedParts, part, (String) CollectionsKt.getOrNull(prepared.getImageUploadPaths(), idx), (String) CollectionsKt.getOrNull(prepared.getImageModelNotes(), idx), visionPlaceholderFor);
            index$iv = index$iv2;
        }
        String it = prepared.getAttachedFilesXml();
        if (it != null) {
            combinedParts.add(new AgentContentPart.Text(it));
        }
        String string = combinedText.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new QueuedTurn(combinedParts, string);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0061  */
    public final LLMMessage queuedHistoryMessage(String userText, String pastedModelText, List<LLMMessage.ImagePart> imageParts, List<? extends AgentContentPart> combinedParts, String interruptReminder, String dbMessageId) {
        List<? extends AgentContentPart> listPlus;
        Intrinsics.checkNotNullParameter(userText, "userText");
        Intrinsics.checkNotNullParameter(imageParts, "imageParts");
        Intrinsics.checkNotNullParameter(combinedParts, "combinedParts");
        if (pastedModelText != null) {
            List<? extends AgentContentPart> $this$takeWhile$iv = combinedParts;
            ArrayList list$iv = new ArrayList();
            for (Object item$iv : $this$takeWhile$iv) {
                AgentContentPart it = (AgentContentPart) item$iv;
                if (!(it instanceof AgentContentPart.Text)) {
                    break;
                }
                list$iv.add(item$iv);
            }
            int bodyCount = list$iv.size();
            listPlus = CollectionsKt.plus(CollectionsKt.listOf(new AgentContentPart.Text(pastedModelText)), CollectionsKt.drop(combinedParts, bodyCount));
            if (listPlus == null) {
                listPlus = combinedParts;
            }
        } else {
            listPlus = combinedParts;
        }
        return new LLMMessage(LLMMessage.Role.USER, pastedModelText == null ? userText : pastedModelText, imageParts, (List) null, interruptReminder == null ? listPlus : CollectionsKt.plus(listPlus, new AgentContentPart.Text(interruptReminder)), dbMessageId, (String) null, 72, (DefaultConstructorMarker) null);
    }
}
