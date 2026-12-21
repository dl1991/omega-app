package com.openminis.app.ui.chat.share;

import com.mibot.core.uistate.UiStates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J8\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0014\u001a\u00020\u0015J.\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareCells;", "", "<init>", "()V", "cells", "", "Lcom/openminis/app/ui/chat/share/ChatShareCell;", "units", "Lcom/openminis/app/ui/chat/share/ChatShareUnit;", "blocks", "", "", "Lcom/openminis/app/ui/chat/share/ChatShareBlockSource;", "errors", "", "roundSelection", "unit", "setBelow", "id", UiStates.SELECTED, "on", "", "renderGroups", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareCells {
    public static final int $stable = 0;
    public static final ChatShareCells INSTANCE = new ChatShareCells();

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ChatShareBlockSource.Kind.values().length];
            try {
                iArr[ChatShareBlockSource.Kind.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ChatShareBlockSource.Kind.TOOL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ChatShareBlockSource.Kind.THINKING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ChatShareBlockSource.Kind.HIDDEN.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ChatShareUnit.Kind.values().length];
            try {
                iArr2[ChatShareUnit.Kind.USER.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[ChatShareUnit.Kind.CALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[ChatShareUnit.Kind.REPLY.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private ChatShareCells() {
    }

    public final List<ChatShareCell> cells(List<ChatShareUnit> units, Map<String, ? extends List<ChatShareBlockSource>> blocks, Set<String> errors) {
        ChatShareCell.Kind kind;
        Intrinsics.checkNotNullParameter(units, "units");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        Intrinsics.checkNotNullParameter(errors, "errors");
        List out = new ArrayList();
        for (ChatShareUnit unit : units) {
            switch (WhenMappings.$EnumSwitchMapping$1[unit.getKind().ordinal()]) {
                case 1:
                    out.add(new ChatShareCell(ChatShareCell.Kind.USER, unit.getId(), null, unit.getId()));
                    break;
                case 2:
                    out.add(new ChatShareCell(ChatShareCell.Kind.CALLBACK, unit.getId(), null, unit.getId()));
                    break;
                case 3:
                    for (String mid : unit.getMessageIds()) {
                        List<ChatShareBlockSource> listEmptyList = blocks.get(mid);
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        for (ChatShareBlockSource b : listEmptyList) {
                            if (!b.isEmpty()) {
                                switch (WhenMappings.$EnumSwitchMapping$0[b.getKind().ordinal()]) {
                                    case 1:
                                        kind = ChatShareCell.Kind.TEXT;
                                        out.add(new ChatShareCell(kind, mid, b.getId(), unit.getId()));
                                        break;
                                    case 2:
                                        kind = ChatShareCell.Kind.TOOL;
                                        out.add(new ChatShareCell(kind, mid, b.getId(), unit.getId()));
                                        break;
                                    case 3:
                                        kind = ChatShareCell.Kind.THINKING;
                                        out.add(new ChatShareCell(kind, mid, b.getId(), unit.getId()));
                                        break;
                                    case 4:
                                        break;
                                    default:
                                        throw new NoWhenBranchMatchedException();
                                }
                            }
                        }
                        if (errors.contains(mid)) {
                            out.add(new ChatShareCell(ChatShareCell.Kind.NOTE, mid, null, unit.getId()));
                        }
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return out;
    }

    public final Set<String> roundSelection(String unit, List<ChatShareCell> cells) {
        Intrinsics.checkNotNullParameter(cells, "cells");
        if (unit == null) {
            return SetsKt.emptySet();
        }
        int index$iv = 0;
        Iterator<ChatShareCell> it = cells.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                ChatShareCell it2 = (ChatShareCell) item$iv;
                if (Intrinsics.areEqual(it2.getUnitId(), unit)) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int idx = index$iv;
        if (idx < 0) {
            return SetsKt.emptySet();
        }
        int start = idx;
        while (start > 0 && cells.get(start).getKind() != ChatShareCell.Kind.USER) {
            start--;
        }
        if (cells.get(start).getKind() != ChatShareCell.Kind.USER) {
            start = idx;
        }
        int end = start + 1;
        while (end < cells.size() && cells.get(end).getKind() != ChatShareCell.Kind.USER) {
            end++;
        }
        Iterable $this$mapTo$iv = cells.subList(start, end);
        Collection destination$iv = new LinkedHashSet();
        for (Object item$iv2 : $this$mapTo$iv) {
            ChatShareCell it3 = (ChatShareCell) item$iv2;
            destination$iv.add(it3.getId());
        }
        return (Set) destination$iv;
    }

    public final Set<String> setBelow(String id, List<ChatShareCell> cells, Set<String> selected, boolean on) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(cells, "cells");
        Intrinsics.checkNotNullParameter(selected, "selected");
        int index$iv = 0;
        Iterator<ChatShareCell> it = cells.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                ChatShareCell it2 = (ChatShareCell) item$iv;
                if (Intrinsics.areEqual(it2.getId(), id)) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int start = index$iv;
        if (start < 0) {
            return selected;
        }
        Iterable $this$map$iv = cells.subList(start, cells.size());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ChatShareCell it3 = (ChatShareCell) item$iv$iv;
            destination$iv$iv.add(it3.getId());
        }
        List ids = (List) destination$iv$iv;
        List list = ids;
        return on ? SetsKt.plus((Set) selected, (Iterable) list) : SetsKt.minus((Set) selected, (Iterable) CollectionsKt.toSet(list));
    }

    public final List<List<ChatShareCell>> renderGroups(List<ChatShareCell> cells, Set<String> selected) {
        Intrinsics.checkNotNullParameter(cells, "cells");
        Intrinsics.checkNotNullParameter(selected, "selected");
        List groups = new ArrayList();
        for (ChatShareCell cell : cells) {
            if (selected.contains(cell.getId())) {
                List list = (List) CollectionsKt.lastOrNull(groups);
                ChatShareCell last = list != null ? (ChatShareCell) CollectionsKt.lastOrNull(list) : null;
                if (last == null || !Intrinsics.areEqual(last.getUnitId(), cell.getUnitId())) {
                    groups.add(CollectionsKt.mutableListOf(cell));
                } else {
                    ((Collection) CollectionsKt.last(groups)).add(cell);
                }
            }
        }
        return groups;
    }
}
