package com.openminis.app.provider.openai;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.shell.ShellService;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReasoningDetails.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/provider/openai/ReasoningDetails;", "", "<init>", "()V", "STRING_FIELDS", "", "", "parse", "Lcom/openminis/app/provider/openai/ReasoningDetails$Parsed;", "delta", "Lorg/json/JSONObject;", "stringOrEmpty", "o", "key", "Parsed", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReasoningDetails {
    public static final ReasoningDetails INSTANCE = new ReasoningDetails();
    private static final List<String> STRING_FIELDS = CollectionsKt.listOf((Object[]) new String[]{"reasoning_content", "reasoning", "reasoning_text"});
    public static final int $stable = 8;

    private ReasoningDetails() {
    }

    /* JADX INFO: compiled from: ReasoningDetails.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/provider/openai/ReasoningDetails$Parsed;", "", "text", "", "encryptedCount", "", "sawReasoning", "", "<init>", "(Ljava/lang/String;IZ)V", "getText", "()Ljava/lang/String;", "getEncryptedCount", "()I", "getSawReasoning", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Parsed {
        public static final int $stable = 0;
        private final int encryptedCount;
        private final boolean sawReasoning;
        private final String text;

        public static /* synthetic */ Parsed copy$default(Parsed parsed, String str, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = parsed.text;
            }
            if ((i2 & 2) != 0) {
                i = parsed.encryptedCount;
            }
            if ((i2 & 4) != 0) {
                z = parsed.sawReasoning;
            }
            return parsed.copy(str, i, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEncryptedCount() {
            return this.encryptedCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getSawReasoning() {
            return this.sawReasoning;
        }

        public final Parsed copy(String text, int encryptedCount, boolean sawReasoning) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Parsed(text, encryptedCount, sawReasoning);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parsed)) {
                return false;
            }
            Parsed parsed = (Parsed) other;
            return Intrinsics.areEqual(this.text, parsed.text) && this.encryptedCount == parsed.encryptedCount && this.sawReasoning == parsed.sawReasoning;
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + Integer.hashCode(this.encryptedCount)) * 31) + Boolean.hashCode(this.sawReasoning);
        }

        public String toString() {
            return "Parsed(text=" + this.text + ", encryptedCount=" + this.encryptedCount + ", sawReasoning=" + this.sawReasoning + ")";
        }

        public Parsed(String text, int encryptedCount, boolean sawReasoning) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.encryptedCount = encryptedCount;
            this.sawReasoning = sawReasoning;
        }

        public final String getText() {
            return this.text;
        }

        public final int getEncryptedCount() {
            return this.encryptedCount;
        }

        public final boolean getSawReasoning() {
            return this.sawReasoning;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Parsed parse(JSONObject delta) {
        String strOptString;
        Intrinsics.checkNotNullParameter(delta, "delta");
        JSONArray details = delta.optJSONArray("reasoning_details");
        if (details == null) {
            return null;
        }
        Iterable $this$any$iv = STRING_FIELDS;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                Object objOpt = delta.opt(it);
                String str = objOpt instanceof String ? (String) objOpt : null;
                if (str == null) {
                    str = "";
                }
                if (str.length() > 0) {
                    z = true;
                    break;
                }
            }
        }
        boolean chunkHadStringReasoning = z;
        if (chunkHadStringReasoning) {
            return null;
        }
        StringBuilder text = new StringBuilder();
        int encrypted = 0;
        boolean saw = false;
        int length = details.length();
        for (int i = 0; i < length; i++) {
            JSONObject item = details.optJSONObject(i);
            if (item != null && (strOptString = item.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY)) != null) {
                switch (strOptString.hashCode()) {
                    case 314337494:
                        if (strOptString.equals("reasoning.summary")) {
                            saw = true;
                            text.append(stringOrEmpty(item, ShellService.KEY_COPY_SUMMARY));
                        }
                        break;
                    case 629903869:
                        if (strOptString.equals("reasoning.text")) {
                            saw = true;
                            text.append(stringOrEmpty(item, "text"));
                        }
                        break;
                    case 1530556148:
                        if (strOptString.equals("reasoning.encrypted")) {
                            saw = true;
                            encrypted++;
                        }
                        break;
                }
            }
        }
        if (!saw) {
            return null;
        }
        String string = text.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new Parsed(string, encrypted, saw);
    }

    private final String stringOrEmpty(JSONObject o, String key) {
        Object objOpt = o.opt(key);
        String str = objOpt instanceof String ? (String) objOpt : null;
        return str == null ? "" : str;
    }
}
