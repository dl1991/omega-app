package com.openminis.app.ui.chat;

import com.openminis.app.ui.chat.share.ChatShareContent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SelectionDocumentOrder.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002\u001a0\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\r0\fH\u0000¨\u0006\u000e"}, d2 = {"chatRowKeyForShard", "", "id", "Lcom/openminis/app/ui/chat/TextShardId;", "shardSubIndex", "", "shardId", "shardBaseId", "chatDocumentOrder", "Lkotlin/Function1;", "Lcom/openminis/app/ui/chat/DocOrder;", "rowIndexByKey", "Lkotlin/Function0;", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SelectionDocumentOrderKt {
    public static final String chatRowKeyForShard(TextShardId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String base = shardBaseId(id.getShardId());
        if (StringsKt.startsWith$default(base, "text:", false, 2, (Object) null)) {
            return "text:" + id.getMessageId() + ":" + StringsKt.removePrefix(base, (CharSequence) "text:");
        }
        if (StringsKt.startsWith$default(base, "mdblock:", false, 2, (Object) null)) {
            return "mdblock:" + id.getMessageId() + ":" + StringsKt.removePrefix(base, (CharSequence) "mdblock:");
        }
        if (!Intrinsics.areEqual(base, ChatShareContent.LEGACY_BLOCK_ID)) {
            return null;
        }
        return "legacy:" + id.getMessageId();
    }

    public static final int shardSubIndex(String shardId) {
        Intrinsics.checkNotNullParameter(shardId, "shardId");
        int hash = StringsKt.lastIndexOf$default((CharSequence) shardId, '#', 0, false, 6, (Object) null);
        if (hash < 0) {
            return 0;
        }
        String strSubstring = shardId.substring(hash + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Integer intOrNull = StringsKt.toIntOrNull(strSubstring);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    private static final String shardBaseId(String shardId) {
        int hash = StringsKt.lastIndexOf$default((CharSequence) shardId, '#', 0, false, 6, (Object) null);
        if (hash >= 0) {
            String strSubstring = shardId.substring(hash + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (StringsKt.toIntOrNull(strSubstring) != null) {
                String strSubstring2 = shardId.substring(0, hash);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                return strSubstring2;
            }
        }
        return shardId;
    }

    public static final Function1<TextShardId, DocOrder> chatDocumentOrder(final Function0<? extends Map<String, Integer>> rowIndexByKey) {
        Intrinsics.checkNotNullParameter(rowIndexByKey, "rowIndexByKey");
        return new Function1() { // from class: com.openminis.app.ui.chat.SelectionDocumentOrderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelectionDocumentOrderKt.chatDocumentOrder$lambda$2(rowIndexByKey, (TextShardId) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DocOrder chatDocumentOrder$lambda$2(Function0 $rowIndexByKey, TextShardId id) {
        Integer num;
        Intrinsics.checkNotNullParameter(id, "id");
        String it = chatRowKeyForShard(id);
        if (it == null || (num = (Integer) ((Map) $rowIndexByKey.invoke()).get(it)) == null) {
            return null;
        }
        return new DocOrder(num.intValue(), shardSubIndex(id.getShardId()));
    }
}
