package com.openminis.app.ui.chat.search;

import com.openminis.app.ui.chat.AssistantBlock;
import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.ChatMiscViewsKt;
import com.openminis.app.ui.chat.ChatSearchPiece;
import com.openminis.app.ui.chat.FlatChatItem;
import com.openminis.app.ui.chat.StreamingMarkdownTextKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatSearchUnits.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005Jb\u0010\u000e\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u00122\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchUnits;", "", "<init>", "()V", "BODY", "", "ERROR", "TITLE", "attachment", "index", "", "markdown", "path", "MARKDOWN_PREFIX", "build", "Lkotlin/Pair;", "", "Lcom/openminis/app/ui/chat/search/ChatSearchUnit;", "", "Lcom/openminis/app/ui/chat/search/ChatSearchUnits$PieceCacheEntry;", "rows", "Lcom/openminis/app/ui/chat/FlatChatItem;", "source", "Lcom/openminis/app/ui/chat/search/ChatSearchUnits$TextSource;", "cache", "isCancelled", "Lkotlin/Function0;", "", "TextSource", "PieceCacheEntry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSearchUnits {
    public static final int $stable = 0;
    public static final String BODY = "body";
    public static final String ERROR = "error";
    public static final ChatSearchUnits INSTANCE = new ChatSearchUnits();
    public static final String MARKDOWN_PREFIX = "md:";
    public static final String TITLE = "title";

    private ChatSearchUnits() {
    }

    public final String attachment(int index) {
        return "att:" + index;
    }

    public final String markdown(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return MARKDOWN_PREFIX + path;
    }

    /* JADX INFO: compiled from: ChatSearchUnits.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchUnits$TextSource;", "", "markdownPieces", "", "Lcom/openminis/app/ui/chat/ChatSearchPiece;", "raw", "", "toolCapsule", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface TextSource {
        List<ChatSearchPiece> markdownPieces(String raw);

        String toolCapsule(AssistantBlock block);

        /* JADX INFO: compiled from: ChatSearchUnits.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static List<ChatSearchPiece> markdownPieces(TextSource $this, String raw) {
                Intrinsics.checkNotNullParameter(raw, "raw");
                return StreamingMarkdownTextKt.chatSearchMarkdownPieces(raw);
            }
        }
    }

    /* JADX INFO: compiled from: ChatSearchUnits.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchUnits$PieceCacheEntry;", "", "raw", "", "pieces", "", "Lcom/openminis/app/ui/chat/ChatSearchPiece;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getRaw", "()Ljava/lang/String;", "getPieces", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PieceCacheEntry {
        public static final int $stable = 8;
        private final List<ChatSearchPiece> pieces;
        private final String raw;

        public PieceCacheEntry(String raw, List<ChatSearchPiece> pieces) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(pieces, "pieces");
            this.raw = raw;
            this.pieces = pieces;
        }

        public final List<ChatSearchPiece> getPieces() {
            return this.pieces;
        }

        public final String getRaw() {
            return this.raw;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Pair build$default(ChatSearchUnits chatSearchUnits, List list, TextSource textSource, Map map, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.openminis.app.ui.chat.search.ChatSearchUnits$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(ChatSearchUnits.build$lambda$0());
                }
            };
        }
        return chatSearchUnits.build(list, textSource, map, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean build$lambda$0() {
        return false;
    }

    public final Pair<List<ChatSearchUnit>, Map<String, PieceCacheEntry>> build(List<? extends FlatChatItem> rows, TextSource source, Map<String, PieceCacheEntry> cache, Function0<Boolean> isCancelled) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        ArrayList units = new ArrayList(rows.size() * 2);
        HashMap newCache = new HashMap();
        int i = 0;
        for (FlatChatItem row : rows) {
            int i2 = i;
            int i3 = i + 1;
            if (i2 % 32 == 0 && isCancelled.invoke().booleanValue()) {
                return null;
            }
            if (row instanceof FlatChatItem.UserBubble) {
                ChatMessage m = ((FlatChatItem.UserBubble) row).getMessage();
                Iterable $this$forEachIndexed$iv = CollectionsKt.drop(m.getAttachmentNames(), m.getImageUris().size());
                int $i$f$forEachIndexed = 0;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String name = (String) item$iv;
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    build$add(units, ((FlatChatItem.UserBubble) row).getKey(), INSTANCE.attachment(index$iv), name);
                    index$iv = index$iv2;
                    $i$f$forEachIndexed = $i$f$forEachIndexed;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                }
                if (!StringsKt.isBlank(m.getContent())) {
                    build$add(units, ((FlatChatItem.UserBubble) row).getKey(), BODY, m.getContent());
                }
            } else if (row instanceof FlatChatItem.AgentCallbackCard) {
                build$add(units, ((FlatChatItem.AgentCallbackCard) row).getKey(), TITLE, ((FlatChatItem.AgentCallbackCard) row).getCallback().getTitle());
            } else if (row instanceof FlatChatItem.AssistantMarkdownBlock) {
                build$markdown(cache, source, newCache, units, ((FlatChatItem.AssistantMarkdownBlock) row).getKey(), ((FlatChatItem.AssistantMarkdownBlock) row).getRawText());
            } else if (row instanceof FlatChatItem.AssistantText) {
                build$markdown(cache, source, newCache, units, ((FlatChatItem.AssistantText) row).getKey(), ((FlatChatItem.AssistantText) row).getBlock().getContent());
            } else if (row instanceof FlatChatItem.AssistantLegacyContent) {
                build$markdown(cache, source, newCache, units, ((FlatChatItem.AssistantLegacyContent) row).getKey(), ((FlatChatItem.AssistantLegacyContent) row).getContent());
            } else if (row instanceof FlatChatItem.AssistantToolUse) {
                String it = source.toolCapsule(((FlatChatItem.AssistantToolUse) row).getBlock());
                if (it != null) {
                    build$add(units, ((FlatChatItem.AssistantToolUse) row).getKey(), BODY, it);
                }
            } else if (row instanceof FlatChatItem.AssistantInfo) {
                if (!ChatMiscViewsKt.isModelSwitchNotice(((FlatChatItem.AssistantInfo) row).getBlock())) {
                    build$add(units, ((FlatChatItem.AssistantInfo) row).getKey(), BODY, ((FlatChatItem.AssistantInfo) row).getBlock().getContent());
                }
            } else if (row instanceof FlatChatItem.AssistantError) {
                build$add(units, ((FlatChatItem.AssistantError) row).getKey(), "error", ((FlatChatItem.AssistantError) row).getError());
            } else if (!(row instanceof FlatChatItem.AssistantHeader) && !(row instanceof FlatChatItem.AssistantThinking) && !(row instanceof FlatChatItem.AssistantToolGroup) && !(row instanceof FlatChatItem.AssistantTyping) && !(row instanceof FlatChatItem.AssistantUsage) && !(row instanceof FlatChatItem.ScheduledTaskCardItem)) {
                throw new NoWhenBranchMatchedException();
            }
            i = i3;
        }
        return TuplesKt.to(units, newCache);
    }

    private static final void build$add(ArrayList<ChatSearchUnit> arrayList, String row, String field, String text) {
        if (text.length() > 0) {
            arrayList.add(new ChatSearchUnit(new ChatSearchUnitKey(row, field), text));
        }
    }

    private static final void build$markdown(Map<String, PieceCacheEntry> map, TextSource $source, HashMap<String, PieceCacheEntry> map2, ArrayList<ChatSearchUnit> arrayList, String row, String raw) {
        List<ChatSearchPiece> listMarkdownPieces;
        if (raw.length() == 0) {
            return;
        }
        PieceCacheEntry hit = map.get(row);
        if (hit == null || !Intrinsics.areEqual(hit.getRaw(), raw)) {
            hit = null;
        }
        if (hit == null || (listMarkdownPieces = hit.getPieces()) == null) {
            listMarkdownPieces = $source.markdownPieces(raw);
        }
        map2.put(row, hit == null ? new PieceCacheEntry(raw, listMarkdownPieces) : hit);
        for (ChatSearchPiece p : listMarkdownPieces) {
            build$add(arrayList, row, INSTANCE.markdown(p.getPath()), p.getText());
        }
    }
}
