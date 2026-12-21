package com.openminis.app.data.model;

import androidx.autofill.HintConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: AgentContentPart.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/data/model/AgentContentPart;", "", "<init>", "()V", "Text", "ToolUse", "ToolResult", "ImageData", "Lcom/openminis/app/data/model/AgentContentPart$ImageData;", "Lcom/openminis/app/data/model/AgentContentPart$Text;", "Lcom/openminis/app/data/model/AgentContentPart$ToolResult;", "Lcom/openminis/app/data/model/AgentContentPart$ToolUse;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AgentContentPart {
    public static final int $stable = 0;

    public /* synthetic */ AgentContentPart(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: AgentContentPart.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/model/AgentContentPart$Text;", "Lcom/openminis/app/data/model/AgentContentPart;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Text extends AgentContentPart {
        public static final int $stable = 0;
        private final String text;

        public static /* synthetic */ Text copy$default(Text text, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = text.text;
            }
            return text.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Text copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Text(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Text) && Intrinsics.areEqual(this.text, ((Text) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "Text(text=" + this.text + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(String text) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }
    }

    private AgentContentPart() {
    }

    /* JADX INFO: compiled from: AgentContentPart.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/data/model/AgentContentPart$ToolUse;", "Lcom/openminis/app/data/model/AgentContentPart;", "id", "", HintConstants.AUTOFILL_HINT_NAME, "input", "Lorg/json/JSONObject;", "thoughtSignature", "isOffloadedArgument", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getName", "getInput", "()Lorg/json/JSONObject;", "getThoughtSignature", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ToolUse extends AgentContentPart {
        public static final int $stable = 8;
        private final String id;
        private final JSONObject input;
        private final boolean isOffloadedArgument;
        private final String name;
        private final String thoughtSignature;

        public static /* synthetic */ ToolUse copy$default(ToolUse toolUse, String str, String str2, JSONObject jSONObject, String str3, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toolUse.id;
            }
            if ((i & 2) != 0) {
                str2 = toolUse.name;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                jSONObject = toolUse.input;
            }
            JSONObject jSONObject2 = jSONObject;
            if ((i & 8) != 0) {
                str3 = toolUse.thoughtSignature;
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                z = toolUse.isOffloadedArgument;
            }
            return toolUse.copy(str, str4, jSONObject2, str5, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JSONObject getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getThoughtSignature() {
            return this.thoughtSignature;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsOffloadedArgument() {
            return this.isOffloadedArgument;
        }

        public final ToolUse copy(String id, String name, JSONObject input, String thoughtSignature, boolean isOffloadedArgument) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(input, "input");
            return new ToolUse(id, name, input, thoughtSignature, isOffloadedArgument);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolUse)) {
                return false;
            }
            ToolUse toolUse = (ToolUse) other;
            return Intrinsics.areEqual(this.id, toolUse.id) && Intrinsics.areEqual(this.name, toolUse.name) && Intrinsics.areEqual(this.input, toolUse.input) && Intrinsics.areEqual(this.thoughtSignature, toolUse.thoughtSignature) && this.isOffloadedArgument == toolUse.isOffloadedArgument;
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.input.hashCode()) * 31) + (this.thoughtSignature == null ? 0 : this.thoughtSignature.hashCode())) * 31) + Boolean.hashCode(this.isOffloadedArgument);
        }

        public String toString() {
            return "ToolUse(id=" + this.id + ", name=" + this.name + ", input=" + this.input + ", thoughtSignature=" + this.thoughtSignature + ", isOffloadedArgument=" + this.isOffloadedArgument + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ToolUse(String str, String str2, JSONObject jSONObject, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str4;
            boolean z2;
            if ((i & 8) == 0) {
                str4 = str3;
            } else {
                str4 = null;
            }
            if ((i & 16) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            this(str, str2, jSONObject, str4, z2);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final JSONObject getInput() {
            return this.input;
        }

        public final String getThoughtSignature() {
            return this.thoughtSignature;
        }

        public final boolean isOffloadedArgument() {
            return this.isOffloadedArgument;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToolUse(String id, String name, JSONObject input, String thoughtSignature, boolean isOffloadedArgument) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(input, "input");
            this.id = id;
            this.name = name;
            this.input = input;
            this.thoughtSignature = thoughtSignature;
            this.isOffloadedArgument = isOffloadedArgument;
        }
    }

    /* JADX INFO: compiled from: AgentContentPart.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006%"}, d2 = {"Lcom/openminis/app/data/model/AgentContentPart$ToolResult;", "Lcom/openminis/app/data/model/AgentContentPart;", "id", "", HintConstants.AUTOFILL_HINT_NAME, "content", "isError", "", "imageData", "", "imageMimeType", "imageLinuxPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[BLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getContent", "()Z", "getImageData", "()[B", "getImageMimeType", "getImageLinuxPath", "equals", "other", "", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ToolResult extends AgentContentPart {
        public static final int $stable = 8;
        private final String content;
        private final String id;
        private final byte[] imageData;
        private final String imageLinuxPath;
        private final String imageMimeType;
        private final boolean isError;
        private final String name;

        public static /* synthetic */ ToolResult copy$default(ToolResult toolResult, String str, String str2, String str3, boolean z, byte[] bArr, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toolResult.id;
            }
            if ((i & 2) != 0) {
                str2 = toolResult.name;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = toolResult.content;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                z = toolResult.isError;
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                bArr = toolResult.imageData;
            }
            byte[] bArr2 = bArr;
            if ((i & 32) != 0) {
                str4 = toolResult.imageMimeType;
            }
            String str8 = str4;
            if ((i & 64) != 0) {
                str5 = toolResult.imageLinuxPath;
            }
            return toolResult.copy(str, str6, str7, z2, bArr2, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsError() {
            return this.isError;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final byte[] getImageData() {
            return this.imageData;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getImageMimeType() {
            return this.imageMimeType;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getImageLinuxPath() {
            return this.imageLinuxPath;
        }

        public final ToolResult copy(String id, String name, String content, boolean isError, byte[] imageData, String imageMimeType, String imageLinuxPath) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(content, "content");
            return new ToolResult(id, name, content, isError, imageData, imageMimeType, imageLinuxPath);
        }

        public String toString() {
            return "ToolResult(id=" + this.id + ", name=" + this.name + ", content=" + this.content + ", isError=" + this.isError + ", imageData=" + Arrays.toString(this.imageData) + ", imageMimeType=" + this.imageMimeType + ", imageLinuxPath=" + this.imageLinuxPath + ")";
        }

        public /* synthetic */ ToolResult(String str, String str2, String str3, boolean z, byte[] bArr, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : bArr, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getContent() {
            return this.content;
        }

        public final boolean isError() {
            return this.isError;
        }

        public final byte[] getImageData() {
            return this.imageData;
        }

        public final String getImageMimeType() {
            return this.imageMimeType;
        }

        public final String getImageLinuxPath() {
            return this.imageLinuxPath;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToolResult(String id, String name, String content, boolean isError, byte[] imageData, String imageMimeType, String imageLinuxPath) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(content, "content");
            this.id = id;
            this.name = name;
            this.content = content;
            this.isError = isError;
            this.imageData = imageData;
            this.imageMimeType = imageMimeType;
            this.imageLinuxPath = imageLinuxPath;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof ToolResult) {
                return Intrinsics.areEqual(this.id, ((ToolResult) other).id) && Intrinsics.areEqual(this.name, ((ToolResult) other).name) && Intrinsics.areEqual(this.content, ((ToolResult) other).content) && this.isError == ((ToolResult) other).isError && Arrays.equals(this.imageData, ((ToolResult) other).imageData) && Intrinsics.areEqual(this.imageMimeType, ((ToolResult) other).imageMimeType) && Intrinsics.areEqual(this.imageLinuxPath, ((ToolResult) other).imageLinuxPath);
            }
            return false;
        }

        public int hashCode() {
            int result = this.id.hashCode();
            int result2 = ((((((result * 31) + this.name.hashCode()) * 31) + this.content.hashCode()) * 31) + Boolean.hashCode(this.isError)) * 31;
            byte[] bArr = this.imageData;
            int result3 = (result2 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
            String str = this.imageMimeType;
            int result4 = (result3 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.imageLinuxPath;
            return result4 + (str2 != null ? str2.hashCode() : 0);
        }
    }

    /* JADX INFO: compiled from: AgentContentPart.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/data/model/AgentContentPart$ImageData;", "Lcom/openminis/app/data/model/AgentContentPart;", "data", "", "mimeType", "", "linuxPath", "noVisionPlaceholder", "<init>", "([BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getData", "()[B", "getMimeType", "()Ljava/lang/String;", "getLinuxPath", "getNoVisionPlaceholder", "equals", "", "other", "", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ImageData extends AgentContentPart {
        public static final int $stable = 8;
        private final byte[] data;
        private final String linuxPath;
        private final String mimeType;
        private final String noVisionPlaceholder;

        public static /* synthetic */ ImageData copy$default(ImageData imageData, byte[] bArr, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                bArr = imageData.data;
            }
            if ((i & 2) != 0) {
                str = imageData.mimeType;
            }
            if ((i & 4) != 0) {
                str2 = imageData.linuxPath;
            }
            if ((i & 8) != 0) {
                str3 = imageData.noVisionPlaceholder;
            }
            return imageData.copy(bArr, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLinuxPath() {
            return this.linuxPath;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getNoVisionPlaceholder() {
            return this.noVisionPlaceholder;
        }

        public final ImageData copy(byte[] data, String mimeType, String linuxPath, String noVisionPlaceholder) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            return new ImageData(data, mimeType, linuxPath, noVisionPlaceholder);
        }

        public String toString() {
            return "ImageData(data=" + Arrays.toString(this.data) + ", mimeType=" + this.mimeType + ", linuxPath=" + this.linuxPath + ", noVisionPlaceholder=" + this.noVisionPlaceholder + ")";
        }

        public /* synthetic */ ImageData(byte[] bArr, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bArr, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
        }

        public final byte[] getData() {
            return this.data;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final String getLinuxPath() {
            return this.linuxPath;
        }

        public final String getNoVisionPlaceholder() {
            return this.noVisionPlaceholder;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageData(byte[] data, String mimeType, String linuxPath, String noVisionPlaceholder) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.data = data;
            this.mimeType = mimeType;
            this.linuxPath = linuxPath;
            this.noVisionPlaceholder = noVisionPlaceholder;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof ImageData) {
                return Arrays.equals(this.data, ((ImageData) other).data) && Intrinsics.areEqual(this.mimeType, ((ImageData) other).mimeType) && Intrinsics.areEqual(this.linuxPath, ((ImageData) other).linuxPath) && Intrinsics.areEqual(this.noVisionPlaceholder, ((ImageData) other).noVisionPlaceholder);
            }
            return false;
        }

        public int hashCode() {
            int result = (Arrays.hashCode(this.data) * 31) + this.mimeType.hashCode();
            int i = result * 31;
            String str = this.linuxPath;
            int result2 = i + (str != null ? str.hashCode() : 0);
            int result3 = result2 * 31;
            String str2 = this.noVisionPlaceholder;
            return result3 + (str2 != null ? str2.hashCode() : 0);
        }
    }
}
