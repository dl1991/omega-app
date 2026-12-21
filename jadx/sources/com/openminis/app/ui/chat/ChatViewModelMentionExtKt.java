package com.openminis.app.ui.chat;

import android.util.Log;
import com.openminis.app.data.FileMentionIndex;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: ChatViewModelMentionExt.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\t\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a*\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b*\u00020\u00022\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0000\u001a0\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000b*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0000¨\u0006\u0011"}, d2 = {"updateMentionMenuState", "", "Lcom/openminis/app/ui/chat/ChatViewModel;", "text", "", "caret", "", "dismissMentionMenu", "mentionMenuUp", "mentionMenuDown", "executeSelectedMention", "Lkotlin/Pair;", "currentText", "currentCaret", "selectMention", "entry", "Lcom/openminis/app/data/FileMentionIndex$Entry;", "app_githubDebug"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ChatViewModelMentionExtKt {
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    /* JADX WARN: Code duplicated, block: B:38:0x010a  */
    /* JADX WARN: Code duplicated, block: B:40:0x011a  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    public static final void updateMentionMenuState(ChatViewModel $this$updateMentionMenuState, String text, int caret) {
        String filter;
        int current;
        String realSessionId;
        boolean z;
        String sid;
        Intrinsics.checkNotNullParameter($this$updateMentionMenuState, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        if (((Boolean) $this$updateMentionMenuState.get_showSlashMenu$app_githubDebug().getValue()).booleanValue()) {
            if (((Boolean) $this$updateMentionMenuState.get_showMentionMenu$app_githubDebug().getValue()).booleanValue()) {
                dismissMentionMenu($this$updateMentionMenuState);
                return;
            }
            return;
        }
        int safeCaret = RangesKt.coerceIn(caret, 0, text.length());
        int anchor = -1;
        int i = safeCaret;
        while (i > 0) {
            int prev = i - 1;
            char ch = text.charAt(prev);
            if (!CharsKt.isWhitespace(ch)) {
                switch (ch) {
                    case '@':
                    case 65312:
                        if (prev == 0 || CharsKt.isWhitespace(text.charAt(prev - 1))) {
                            anchor = prev;
                        }
                        break;
                    default:
                        i = prev;
                        break;
                }
            }
            if (anchor < 0) {
                if (((Boolean) $this$updateMentionMenuState.get_showMentionMenu$app_githubDebug().getValue()).booleanValue()) {
                    dismissMentionMenu($this$updateMentionMenuState);
                    return;
                }
                return;
            }
            filter = text.substring(anchor + 1, safeCaret);
            Intrinsics.checkNotNullExpressionValue(filter, "substring(...)");
            $this$updateMentionMenuState.get_mentionAnchor$app_githubDebug().setValue(Integer.valueOf(anchor));
            $this$updateMentionMenuState.get_mentionFilter$app_githubDebug().setValue(filter);
            if (!((Boolean) $this$updateMentionMenuState.get_showMentionMenu$app_githubDebug().getValue()).booleanValue()) {
                $this$updateMentionMenuState.get_showMentionMenu$app_githubDebug().setValue(true);
                $this$updateMentionMenuState.get_mentionSelectedIndex$app_githubDebug().setValue(0);
                realSessionId = $this$updateMentionMenuState.getRealSessionId();
                if (realSessionId.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    realSessionId = $this$updateMentionMenuState.getSessionId();
                }
                sid = realSessionId;
                if (sid.length() > 0) {
                    $this$updateMentionMenuState.getFileMentionIndex().refreshIfNeeded(sid);
                }
                Log.i(ChatViewModel.TAG, "mention menu open anchor=" + anchor + " filter=\"" + filter + "\"");
                return;
            }
            current = ((Number) $this$updateMentionMenuState.get_mentionSelectedIndex$app_githubDebug().getValue()).intValue();
            if (current < 0) {
                $this$updateMentionMenuState.get_mentionSelectedIndex$app_githubDebug().setValue(0);
            }
        }
        if (anchor < 0) {
            if (((Boolean) $this$updateMentionMenuState.get_showMentionMenu$app_githubDebug().getValue()).booleanValue()) {
                dismissMentionMenu($this$updateMentionMenuState);
                return;
            }
            return;
        }
        filter = text.substring(anchor + 1, safeCaret);
        Intrinsics.checkNotNullExpressionValue(filter, "substring(...)");
        $this$updateMentionMenuState.get_mentionAnchor$app_githubDebug().setValue(Integer.valueOf(anchor));
        $this$updateMentionMenuState.get_mentionFilter$app_githubDebug().setValue(filter);
        if (!((Boolean) $this$updateMentionMenuState.get_showMentionMenu$app_githubDebug().getValue()).booleanValue()) {
            $this$updateMentionMenuState.get_showMentionMenu$app_githubDebug().setValue(true);
            $this$updateMentionMenuState.get_mentionSelectedIndex$app_githubDebug().setValue(0);
            realSessionId = $this$updateMentionMenuState.getRealSessionId();
            if (realSessionId.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                realSessionId = $this$updateMentionMenuState.getSessionId();
            }
            sid = realSessionId;
            if (sid.length() > 0) {
                $this$updateMentionMenuState.getFileMentionIndex().refreshIfNeeded(sid);
            }
            Log.i(ChatViewModel.TAG, "mention menu open anchor=" + anchor + " filter=\"" + filter + "\"");
            return;
        }
        current = ((Number) $this$updateMentionMenuState.get_mentionSelectedIndex$app_githubDebug().getValue()).intValue();
        if (current < 0) {
            $this$updateMentionMenuState.get_mentionSelectedIndex$app_githubDebug().setValue(0);
        }
    }

    public static final void dismissMentionMenu(ChatViewModel $this$dismissMentionMenu) {
        Intrinsics.checkNotNullParameter($this$dismissMentionMenu, "<this>");
        if (((Boolean) $this$dismissMentionMenu.get_showMentionMenu$app_githubDebug().getValue()).booleanValue()) {
            $this$dismissMentionMenu.get_showMentionMenu$app_githubDebug().setValue(false);
            $this$dismissMentionMenu.get_mentionFilter$app_githubDebug().setValue("");
            $this$dismissMentionMenu.get_mentionAnchor$app_githubDebug().setValue(-1);
            $this$dismissMentionMenu.get_mentionSelectedIndex$app_githubDebug().setValue(-1);
        }
    }

    public static final void mentionMenuUp(ChatViewModel $this$mentionMenuUp) {
        Intrinsics.checkNotNullParameter($this$mentionMenuUp, "<this>");
        int count = ((List) $this$mentionMenuUp.getMentionEntries().getValue()).size();
        if (count <= 0) {
            return;
        }
        int idx = ((Number) $this$mentionMenuUp.get_mentionSelectedIndex$app_githubDebug().getValue()).intValue();
        $this$mentionMenuUp.get_mentionSelectedIndex$app_githubDebug().setValue(Integer.valueOf(idx <= 0 ? count - 1 : idx - 1));
    }

    public static final void mentionMenuDown(ChatViewModel $this$mentionMenuDown) {
        Intrinsics.checkNotNullParameter($this$mentionMenuDown, "<this>");
        int count = ((List) $this$mentionMenuDown.getMentionEntries().getValue()).size();
        if (count <= 0) {
            return;
        }
        int idx = ((Number) $this$mentionMenuDown.get_mentionSelectedIndex$app_githubDebug().getValue()).intValue();
        $this$mentionMenuDown.get_mentionSelectedIndex$app_githubDebug().setValue(Integer.valueOf(idx >= count + (-1) ? 0 : idx + 1));
    }

    public static final Pair<String, Integer> executeSelectedMention(ChatViewModel $this$executeSelectedMention, String currentText, int currentCaret) {
        Intrinsics.checkNotNullParameter($this$executeSelectedMention, "<this>");
        Intrinsics.checkNotNullParameter(currentText, "currentText");
        List entries = (List) $this$executeSelectedMention.getMentionEntries().getValue();
        if (entries.isEmpty()) {
            return null;
        }
        int it = ((Number) $this$executeSelectedMention.get_mentionSelectedIndex$app_githubDebug().getValue()).intValue();
        if (!(it >= 0 && it < entries.size())) {
            it = 0;
        }
        return selectMention($this$executeSelectedMention, (FileMentionIndex.Entry) entries.get(it), currentText, currentCaret);
    }

    public static final Pair<String, Integer> selectMention(ChatViewModel $this$selectMention, FileMentionIndex.Entry entry, String currentText, int currentCaret) {
        Intrinsics.checkNotNullParameter($this$selectMention, "<this>");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(currentText, "currentText");
        int anchor = ((Number) $this$selectMention.get_mentionAnchor$app_githubDebug().getValue()).intValue();
        if (anchor < 0 || anchor > currentText.length()) {
            dismissMentionMenu($this$selectMention);
            return TuplesKt.to(currentText, Integer.valueOf(currentCaret));
        }
        int endOffset = anchor + 1;
        while (endOffset < currentText.length() && !CharsKt.isWhitespace(currentText.charAt(endOffset))) {
            endOffset++;
        }
        String replacement = "@" + entry.getLinuxPath() + " ";
        String strSubstring = currentText.substring(0, anchor);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = currentText.substring(endOffset);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String newText = strSubstring + replacement + strSubstring2;
        int newCaret = replacement.length() + anchor;
        dismissMentionMenu($this$selectMention);
        return TuplesKt.to(newText, Integer.valueOf(newCaret));
    }
}
