package com.mibot.core.capability;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolGroups;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: Capability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019BC\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/capability/PromptEnv;", "", "offered", "", "", "inlineScreen", "", ToolGroups.SCREENS, "", AbstractCircuitBreaker.PROPERTY_NAME, "openScreens", "<init>", "(Ljava/util/Set;ZILjava/util/Set;I)V", "getOffered", "()Ljava/util/Set;", "getInlineScreen", "()Z", "getScreens", "()I", "getOpen", "getOpenScreens", "isOpen", "id", "gate", "text", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromptEnv {
    private static final Companion Companion = new Companion(null);
    private static final Regex NEEDS = new Regex("^(\\s*)<!-- needs: ([a-z0-9_, ]+) -->\\s?(.*)$");
    private final boolean inlineScreen;
    private final Set<String> offered;
    private final Set<String> open;
    private final int openScreens;
    private final int screens;

    public PromptEnv(Set<String> offered, boolean inlineScreen, int screens, Set<String> set, int openScreens) {
        Intrinsics.checkNotNullParameter(offered, "offered");
        this.offered = offered;
        this.inlineScreen = inlineScreen;
        this.screens = screens;
        this.open = set;
        this.openScreens = openScreens;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PromptEnv(Set set, boolean z, int i, Set set2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        int i4 = (i3 & 4) != 0 ? 1 : i;
        this(set, z, i4, (i3 & 8) != 0 ? null : set2, (i3 & 16) != 0 ? i4 : i2);
    }

    public final boolean getInlineScreen() {
        return this.inlineScreen;
    }

    public final Set<String> getOffered() {
        return this.offered;
    }

    public final int getScreens() {
        return this.screens;
    }

    public final Set<String> getOpen() {
        return this.open;
    }

    public final int getOpenScreens() {
        return this.openScreens;
    }

    public final boolean isOpen(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.open == null || this.open.contains(id);
    }

    public final String gate(String text) {
        boolean z;
        Intrinsics.checkNotNullParameter(text, "text");
        Iterable $this$mapNotNull$iv = StringsKt.lines(text);
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String line = (String) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            MatchResult m = Regex.find$default(NEEDS, line, 0, 2, null);
            if (m != null) {
                Iterable $this$map$iv = StringsKt.split$default((CharSequence) m.getGroupValues().get(2), new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    String it = (String) item$iv$iv;
                    destination$iv$iv2.add(StringsKt.trim((CharSequence) it).toString());
                }
                Iterable $this$filter$iv = (List) destination$iv$iv2;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    Iterable $this$filter$iv2 = $this$filter$iv;
                    String it2 = (String) element$iv$iv;
                    if (it2.length() > 0) {
                        destination$iv$iv3.add(element$iv$iv);
                    }
                    $this$filter$iv = $this$filter$iv2;
                }
                List tools = (List) destination$iv$iv3;
                List $this$all$iv = tools;
                int $i$f$all = 0;
                if (($this$all$iv instanceof Collection) && $this$all$iv.isEmpty()) {
                    z = true;
                } else {
                    Iterator it3 = $this$all$iv.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z = true;
                            break;
                        }
                        Object element$iv = it3.next();
                        List tools2 = tools;
                        String it4 = (String) element$iv;
                        Iterable $this$all$iv2 = $this$all$iv;
                        int $i$f$all2 = $i$f$all;
                        if (!this.offered.contains(it4)) {
                            z = false;
                            break;
                        }
                        tools = tools2;
                        $this$all$iv = $this$all$iv2;
                        $i$f$all = $i$f$all2;
                    }
                }
                line = z ? new StringBuilder().append((Object) m.getGroupValues().get(1)).append((Object) m.getGroupValues().get(3)).toString() : null;
            }
            if (line != null) {
                destination$iv$iv.add(line);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: compiled from: Capability.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/capability/PromptEnv$Companion;", "", "<init>", "()V", "NEEDS", "Lkotlin/text/Regex;", "getNEEDS", "()Lkotlin/text/Regex;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getNEEDS() {
            return PromptEnv.NEEDS;
        }
    }
}
