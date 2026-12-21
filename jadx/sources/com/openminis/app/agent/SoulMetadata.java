package com.openminis.app.agent;

import androidx.autofill.HintConstants;
import com.mibot.core.oauth.OpenRouterAuth;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: SoulStore.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/agent/SoulMetadata;", "", HintConstants.AUTOFILL_HINT_NAME, "", "emoji", "icon", "style", "lang", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getEmoji", "getIcon", "getStyle", "getLang", "displayEmoji", "getDisplayEmoji", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SoulMetadata {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SoulMetadata DEFAULT = new SoulMetadata(OpenRouterAuth.KEY_LABEL, "", "", "", DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
    public static final String DISPLAY_EMOJI = "✨";
    private final String emoji;
    private final String icon;
    private final String lang;
    private final String name;
    private final String style;

    public static /* synthetic */ SoulMetadata copy$default(SoulMetadata soulMetadata, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = soulMetadata.name;
        }
        if ((i & 2) != 0) {
            str2 = soulMetadata.emoji;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = soulMetadata.icon;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = soulMetadata.style;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = soulMetadata.lang;
        }
        return soulMetadata.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmoji() {
        return this.emoji;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    public final SoulMetadata copy(String name, String emoji, String icon, String style, String lang) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(lang, "lang");
        return new SoulMetadata(name, emoji, icon, style, lang);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoulMetadata)) {
            return false;
        }
        SoulMetadata soulMetadata = (SoulMetadata) other;
        return Intrinsics.areEqual(this.name, soulMetadata.name) && Intrinsics.areEqual(this.emoji, soulMetadata.emoji) && Intrinsics.areEqual(this.icon, soulMetadata.icon) && Intrinsics.areEqual(this.style, soulMetadata.style) && Intrinsics.areEqual(this.lang, soulMetadata.lang);
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + this.emoji.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.style.hashCode()) * 31) + this.lang.hashCode();
    }

    public String toString() {
        return "SoulMetadata(name=" + this.name + ", emoji=" + this.emoji + ", icon=" + this.icon + ", style=" + this.style + ", lang=" + this.lang + ")";
    }

    public SoulMetadata(String name, String emoji, String icon, String style, String lang) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(lang, "lang");
        this.name = name;
        this.emoji = emoji;
        this.icon = icon;
        this.style = style;
        this.lang = lang;
    }

    public final String getName() {
        return this.name;
    }

    public final String getEmoji() {
        return this.emoji;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getDisplayEmoji() {
        return DISPLAY_EMOJI;
    }

    /* JADX INFO: compiled from: SoulStore.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/agent/SoulMetadata$Companion;", "", "<init>", "()V", "DISPLAY_EMOJI", "", "DEFAULT", "Lcom/openminis/app/agent/SoulMetadata;", "getDEFAULT", "()Lcom/openminis/app/agent/SoulMetadata;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SoulMetadata getDEFAULT() {
            return SoulMetadata.DEFAULT;
        }
    }
}
