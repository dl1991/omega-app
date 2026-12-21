package com.openminis.app.ui.chat.share;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatExportRenderer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u001bB/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportOptions;", "", "format", "Lcom/openminis/app/ui/chat/share/ChatExportOptions$Format;", "wideLayout", "", "dark", "adaptiveTables", "<init>", "(Lcom/openminis/app/ui/chat/share/ChatExportOptions$Format;ZZZ)V", "getFormat", "()Lcom/openminis/app/ui/chat/share/ChatExportOptions$Format;", "getWideLayout", "()Z", "getDark", "getAdaptiveTables", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "Format", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatExportOptions {
    public static final int $stable = 0;
    private final boolean adaptiveTables;
    private final boolean dark;
    private final Format format;
    private final boolean wideLayout;

    public ChatExportOptions() {
        this(null, false, false, false, 15, null);
    }

    public static /* synthetic */ ChatExportOptions copy$default(ChatExportOptions chatExportOptions, Format format, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            format = chatExportOptions.format;
        }
        if ((i & 2) != 0) {
            z = chatExportOptions.wideLayout;
        }
        if ((i & 4) != 0) {
            z2 = chatExportOptions.dark;
        }
        if ((i & 8) != 0) {
            z3 = chatExportOptions.adaptiveTables;
        }
        return chatExportOptions.copy(format, z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Format getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getWideLayout() {
        return this.wideLayout;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDark() {
        return this.dark;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAdaptiveTables() {
        return this.adaptiveTables;
    }

    public final ChatExportOptions copy(Format format, boolean wideLayout, boolean dark, boolean adaptiveTables) {
        Intrinsics.checkNotNullParameter(format, "format");
        return new ChatExportOptions(format, wideLayout, dark, adaptiveTables);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatExportOptions)) {
            return false;
        }
        ChatExportOptions chatExportOptions = (ChatExportOptions) other;
        return this.format == chatExportOptions.format && this.wideLayout == chatExportOptions.wideLayout && this.dark == chatExportOptions.dark && this.adaptiveTables == chatExportOptions.adaptiveTables;
    }

    public int hashCode() {
        return (((((this.format.hashCode() * 31) + Boolean.hashCode(this.wideLayout)) * 31) + Boolean.hashCode(this.dark)) * 31) + Boolean.hashCode(this.adaptiveTables);
    }

    public String toString() {
        return "ChatExportOptions(format=" + this.format + ", wideLayout=" + this.wideLayout + ", dark=" + this.dark + ", adaptiveTables=" + this.adaptiveTables + ")";
    }

    public ChatExportOptions(Format format, boolean wideLayout, boolean dark, boolean adaptiveTables) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.format = format;
        this.wideLayout = wideLayout;
        this.dark = dark;
        this.adaptiveTables = adaptiveTables;
    }

    public /* synthetic */ ChatExportOptions(Format format, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Format.IMAGE : format, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
    }

    public final Format getFormat() {
        return this.format;
    }

    public final boolean getWideLayout() {
        return this.wideLayout;
    }

    public final boolean getDark() {
        return this.dark;
    }

    public final boolean getAdaptiveTables() {
        return this.adaptiveTables;
    }

    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportOptions$Format;", "", "<init>", "(Ljava/lang/String;I)V", "IMAGE", "PDF", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Format {
        IMAGE,
        PDF;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Format> getEntries() {
            return $ENTRIES;
        }
    }
}
