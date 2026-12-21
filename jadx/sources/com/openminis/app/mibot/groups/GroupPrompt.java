package com.openminis.app.mibot.groups;

import com.openminis.app.config.readable.ReadableCore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: GroupOrchestrator.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\f\u001a\u00020\u0007JH\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\b\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\u0011\u001a\u00020\u00072\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0005J*\u0010\u0017\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\u0011\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupPrompt;", "", "<init>", "()V", "MAX_HISTORY_CHARS", "", "systemPrompt", "", GroupMessage.ROLE_BOT, "Lcom/openminis/app/mibot/groups/GroupBot;", "members", "", "instructions", "turns", "Lcom/openminis/app/mibot/groups/GroupPrompt$Turn;", "transcript", "Lcom/openminis/app/mibot/groups/GroupMessage;", "userLabel", "nameOf", "Lkotlin/Function1;", "maxChars", "rankSystem", "limit", "rankUser", "Turn", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GroupPrompt {
    public static final int $stable = 0;
    public static final GroupPrompt INSTANCE = new GroupPrompt();
    public static final int MAX_HISTORY_CHARS = 24000;

    /* JADX INFO: compiled from: GroupOrchestrator.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupPrompt$Turn;", "", "assistant", "", "text", "", "<init>", "(ZLjava/lang/String;)V", "getAssistant", "()Z", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Turn {
        public static final int $stable = 0;
        private final boolean assistant;
        private final String text;

        public static /* synthetic */ Turn copy$default(Turn turn, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = turn.assistant;
            }
            if ((i & 2) != 0) {
                str = turn.text;
            }
            return turn.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getAssistant() {
            return this.assistant;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Turn copy(boolean assistant, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Turn(assistant, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Turn)) {
                return false;
            }
            Turn turn = (Turn) other;
            return this.assistant == turn.assistant && Intrinsics.areEqual(this.text, turn.text);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.assistant) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Turn(assistant=" + this.assistant + ", text=" + this.text + ")";
        }

        public Turn(boolean assistant, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.assistant = assistant;
            this.text = text;
        }

        public final boolean getAssistant() {
            return this.assistant;
        }

        public final String getText() {
            return this.text;
        }
    }

    private GroupPrompt() {
    }

    public final String systemPrompt(GroupBot bot, List<GroupBot> members, String instructions) {
        Intrinsics.checkNotNullParameter(bot, "bot");
        Intrinsics.checkNotNullParameter(members, "members");
        Intrinsics.checkNotNullParameter(instructions, "instructions");
        StringBuilder $this$systemPrompt_u24lambda_u242 = new StringBuilder();
        if (!StringsKt.isBlank(instructions)) {
            $this$systemPrompt_u24lambda_u242.append(StringsKt.trim((CharSequence) instructions).toString()).append("\n\n");
        }
        $this$systemPrompt_u24lambda_u242.append("## Group chat\n");
        $this$systemPrompt_u24lambda_u242.append("You are \"").append(bot.getName()).append("\" in a group chat with the user and these bots: ");
        List<GroupBot> $this$filter$iv = members;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            GroupBot it = (GroupBot) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), bot.getId())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        $this$systemPrompt_u24lambda_u242.append(CollectionsKt.joinToString$default((List) destination$iv$iv, ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.mibot.groups.GroupPrompt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GroupPrompt.systemPrompt$lambda$2$lambda$1((GroupBot) obj);
            }
        }, 30, null)).append(".\n");
        $this$systemPrompt_u24lambda_u242.append("Messages from others are prefixed with [Name]. Reply only as yourself, without a name prefix. ");
        $this$systemPrompt_u24lambda_u242.append("Keep it short and add something new; do not repeat what others said. ");
        $this$systemPrompt_u24lambda_u242.append("To hand the floor to another bot, mention it as @Name. Reply in the user's language.");
        return $this$systemPrompt_u24lambda_u242.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence systemPrompt$lambda$2$lambda$1(GroupBot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\"" + it.getName() + "\"";
    }

    public static /* synthetic */ List turns$default(GroupPrompt groupPrompt, GroupBot groupBot, List list, String str, Function1 function1, int i, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            i = 24000;
        }
        return groupPrompt.turns(groupBot, list, str, function1, i);
    }

    public final List<Turn> turns(GroupBot bot, List<GroupMessage> transcript, String userLabel, Function1<? super GroupMessage, String> nameOf, int maxChars) {
        String text;
        Function1<? super GroupMessage, String> nameOf2 = nameOf;
        String str = GroupMessage.ROLE_BOT;
        Intrinsics.checkNotNullParameter(bot, "bot");
        Intrinsics.checkNotNullParameter(transcript, "transcript");
        Intrinsics.checkNotNullParameter(userLabel, "userLabel");
        Intrinsics.checkNotNullParameter(nameOf2, "nameOf");
        List<GroupMessage> $this$filter$iv = transcript;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            GroupMessage it = (GroupMessage) element$iv$iv;
            if (!it.getError()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List visible = (List) destination$iv$iv;
        ArrayDeque<GroupMessage> kept = new ArrayDeque();
        int chars = 0;
        for (GroupMessage m : CollectionsKt.asReversed(visible)) {
            if (m.getText().length() + chars > maxChars && !kept.isEmpty()) {
                break;
            }
            kept.addFirst(m);
            chars += m.getText().length();
        }
        List out = new ArrayList();
        for (GroupMessage m2 : kept) {
            boolean own = Intrinsics.areEqual(m2.getRole(), str) && Intrinsics.areEqual(m2.getBotId(), bot.getId());
            if (own) {
                text = m2.getText();
            } else {
                text = "[" + (Intrinsics.areEqual(m2.getRole(), "user") ? userLabel : nameOf2.invoke(m2)) + "]: " + m2.getText();
            }
            String text2 = text;
            Turn last = (Turn) CollectionsKt.lastOrNull(out);
            if (last == null || last.getAssistant() != own) {
                out.add(new Turn(own, text2));
            } else {
                out.set(out.size() - 1, new Turn(own, last.getText() + "\n\n" + text2));
            }
            nameOf2 = nameOf;
            str = str;
        }
        Turn turn = (Turn) CollectionsKt.firstOrNull(out);
        if (turn != null && turn.getAssistant()) {
            out.add(0, new Turn(false, "[" + userLabel + "]: (group chat started)"));
        }
        if (out.isEmpty() || ((Turn) CollectionsKt.last(out)).getAssistant()) {
            out.add(new Turn(false, "(Continue as " + bot.getName() + ".)"));
        }
        return out;
    }

    public final String rankSystem(int limit) {
        return "You route messages in a group chat of AI bots. Pick the bots best suited to answer the latest user message, most relevant first, at most " + limit + ". Answer with only a JSON array of bot names, e.g. [\"A\",\"B\"].";
    }

    public final String rankUser(List<GroupBot> members, List<GroupMessage> transcript, String userLabel) {
        String who;
        Intrinsics.checkNotNullParameter(members, "members");
        Intrinsics.checkNotNullParameter(transcript, "transcript");
        Intrinsics.checkNotNullParameter(userLabel, "userLabel");
        StringBuilder $this$rankUser_u24lambda_u247 = new StringBuilder();
        $this$rankUser_u24lambda_u247.append("Bots:\n");
        List<GroupBot> $this$forEach$iv = members;
        for (Object element$iv : $this$forEach$iv) {
            GroupBot it = (GroupBot) element$iv;
            $this$rankUser_u24lambda_u247.append("- ").append(it.getName()).append(": ").append(StringsKt.take(it.getDescription(), 200)).append('\n');
        }
        $this$rankUser_u24lambda_u247.append("\nRecent messages:\n");
        List<GroupMessage> $this$filter$iv = transcript;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!((GroupMessage) element$iv$iv).getError()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv2 = CollectionsKt.takeLast((List) destination$iv$iv, 8);
        for (Object element$iv2 : $this$forEach$iv2) {
            GroupMessage m = (GroupMessage) element$iv2;
            if (Intrinsics.areEqual(m.getRole(), "user")) {
                who = userLabel;
            } else {
                who = m.getBotName();
                if (who == null) {
                    who = GroupMessage.ROLE_BOT;
                }
            }
            $this$rankUser_u24lambda_u247.append(AbstractJsonLexerKt.BEGIN_LIST).append(who).append("]: ").append(StringsKt.take(m.getText(), 600)).append('\n');
        }
        return $this$rankUser_u24lambda_u247.toString();
    }
}
