package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ModelCatalog.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/mibot/core/model/ModelProtocol;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "ChatCompletions", "Messages", "GenerateContent", "Responses", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ModelProtocol {
    ChatCompletions("chat-completions"),
    Messages("messages"),
    GenerateContent("generate-content"),
    Responses("responses");

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    ModelProtocol(String wire) {
        this.wire = wire;
    }

    public final String getWire() {
        return this.wire;
    }

    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lcom/mibot/core/model/ModelProtocol$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/core/model/ModelProtocol;", "wire", "", "ofPath", "path", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ModelProtocol of(String wire) {
            Object element$iv;
            Iterable $this$firstOrNull$iv = ModelProtocol.getEntries();
            Iterator<ModelProtocol> it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                ModelProtocol it2 = (ModelProtocol) element$iv;
                if (Intrinsics.areEqual(it2.getWire(), wire)) {
                    return (ModelProtocol) element$iv;
                }
            }
            element$iv = null;
            return (ModelProtocol) element$iv;
        }

        public final ModelProtocol ofPath(String path) {
            String string;
            String strTrimEnd;
            if (path != null && (string = StringsKt.trim((CharSequence) path).toString()) != null && (strTrimEnd = StringsKt.trimEnd(string, IOUtils.DIR_SEPARATOR_UNIX)) != null) {
                String p = strTrimEnd.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(p, "toLowerCase(...)");
                if (p != null) {
                    if (StringsKt.endsWith$default(p, "/chat/completions", false, 2, (Object) null)) {
                        return ModelProtocol.ChatCompletions;
                    }
                    if (StringsKt.endsWith$default(p, "/messages", false, 2, (Object) null)) {
                        return ModelProtocol.Messages;
                    }
                    if (StringsKt.endsWith$default(p, "/responses", false, 2, (Object) null)) {
                        return ModelProtocol.Responses;
                    }
                    if (StringsKt.endsWith$default(p, ":generatecontent", false, 2, (Object) null)) {
                        return ModelProtocol.GenerateContent;
                    }
                    return null;
                }
            }
            return null;
        }
    }

    public static EnumEntries<ModelProtocol> getEntries() {
        return $ENTRIES;
    }
}
