package com.mibot.core.userscreen;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Feedback;
import com.openminis.app.ui.chat.ToolTextTail;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: UserScreenPrompt.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ(\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ&\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000fJ \u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u0013J,\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001e2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/userscreen/UserScreenPrompt;", "", "<init>", "()V", "GIST_CHARS", "", "TIME", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "Ljava/time/format/DateTimeFormatter;", "time", "", MainScreenWatch.KEY_AT, "", "zone", "Ljava/time/ZoneId;", "said", "id", "screen", "Lcom/mibot/core/userscreen/UserScreen;", "words", "detail", "noWords", "", "askVision", "earlier", "gist", "collapse", "text", "lookup", "Lkotlin/Function1;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserScreenPrompt {
    public static final int GIST_CHARS = 40;
    public static final UserScreenPrompt INSTANCE = new UserScreenPrompt();
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("MMM d HH:mm", Locale.ENGLISH);

    private UserScreenPrompt() {
    }

    public final String time(long at, ZoneId zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        String str = TIME.format(Instant.ofEpochMilli(at).atZone(zone));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String said(String id, UserScreen screen, String words, ZoneId zone) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(zone, "zone");
        if (screen == null) {
            Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{Feedback.INSTANCE.format("user_screen.missing", TuplesKt.to("id", id)), words});
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String p0 = (String) element$iv$iv;
                if (!StringsKt.isBlank(p0)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
        }
        Pair[] vars = {TuplesKt.to(KnowledgeIndex.APP, screen.getApp()), TuplesKt.to("time", time(screen.getTakenAt(), zone)), TuplesKt.to("words", words)};
        if (screen.getBlocked()) {
            if (words.length() == 0) {
                return Feedback.INSTANCE.format("user_screen.blocked", (Pair[]) Arrays.copyOf(vars, vars.length));
            }
        }
        if (screen.getBlocked()) {
            return Feedback.INSTANCE.format("user_screen.blocked_with_words", (Pair[]) Arrays.copyOf(vars, vars.length));
        }
        return words.length() == 0 ? Feedback.INSTANCE.format("user_screen.sent", (Pair[]) Arrays.copyOf(vars, vars.length)) : Feedback.INSTANCE.format("user_screen.sent_with_words", (Pair[]) Arrays.copyOf(vars, vars.length));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a5  */
    public final String detail(UserScreen screen, boolean noWords, boolean askVision, ZoneId zone) {
        String it;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(zone, "zone");
        if (screen.getBlocked()) {
            return Feedback.INSTANCE.get("user_screen.blocked_reply");
        }
        String lines = screen.getLines().isEmpty() ? Feedback.INSTANCE.get("user_screen.no_text") : Untrusted.INSTANCE.wrap(CollectionsKt.joinToString$default(screen.getLines(), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.userscreen.UserScreenPrompt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserScreenPrompt.detail$lambda$0((ScreenLine) obj);
            }
        }, 30, null));
        Feedback feedback = Feedback.INSTANCE;
        Pair<String, ? extends Object>[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("id", screen.getId());
        pairArr[1] = TuplesKt.to(KnowledgeIndex.APP, screen.getApp());
        String it2 = screen.getPackageName();
        if (it2 == null) {
            it = null;
        } else {
            if (Intrinsics.areEqual(it2, screen.getApp())) {
                it2 = null;
            }
            if (it2 != null) {
                it = "(" + it2 + ")";
            } else {
                it = null;
            }
        }
        if (it == null) {
            it = "";
        }
        pairArr[2] = TuplesKt.to(MainScreenWatch.KEY_PACKAGE, it);
        pairArr[3] = TuplesKt.to("time", time(screen.getTakenAt(), zone));
        pairArr[4] = TuplesKt.to("lines", lines);
        String head = feedback.format("user_screen.detail", pairArr);
        String[] strArr = new String[3];
        strArr[0] = head;
        String str = Feedback.INSTANCE.get("user_screen.ask_vision");
        if (!askVision) {
            str = null;
        }
        strArr[1] = str;
        strArr[2] = noWords ? Feedback.INSTANCE.get("user_screen.no_words") : null;
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "\n\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence detail$lambda$0(ScreenLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "(" + it.getX() + "," + it.getY() + ") " + it.getText();
    }

    public final String earlier(String id, UserScreen screen, ZoneId zone) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(zone, "zone");
        if (screen == null) {
            return Feedback.INSTANCE.format("user_screen.missing", TuplesKt.to("id", id));
        }
        Pair[] vars = {TuplesKt.to("id", id), TuplesKt.to(KnowledgeIndex.APP, screen.getApp()), TuplesKt.to("time", time(screen.getTakenAt(), zone))};
        if (screen.getBlocked()) {
            return Feedback.INSTANCE.format("user_screen.earlier_blocked", (Pair[]) Arrays.copyOf(vars, vars.length));
        }
        String gist = gist(screen);
        if (gist == null) {
            return Feedback.INSTANCE.format("user_screen.earlier_blank", (Pair[]) Arrays.copyOf(vars, vars.length));
        }
        Feedback feedback = Feedback.INSTANCE;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.addSpread(vars);
        spreadBuilder.add(TuplesKt.to("gist", gist));
        return feedback.format("user_screen.earlier", (Pair[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]));
    }

    public final String gist(UserScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Iterable $this$map$iv = screen.getLines();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ScreenLine it = (ScreenLine) item$iv$iv;
            destination$iv$iv.add(it.getText());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it2 = $this$filter$iv.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv$iv = it2.next();
            String it3 = (String) element$iv$iv;
            if (it3.length() >= 2) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv2, StringUtils.SPACE, null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            return null;
        }
        String text = strJoinToString$default;
        if (text.length() <= 40) {
            return text;
        }
        return StringsKt.take(text, 40) + ToolTextTail.ELLIPSIS;
    }

    public final String collapse(String text, Function1<? super String, UserScreen> lookup, ZoneId zone) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(lookup, "lookup");
        Intrinsics.checkNotNullParameter(zone, "zone");
        UserScreenMessage.Parsed p = UserScreenMessage.INSTANCE.parse(text);
        if (!p.getHasScreen()) {
            return text;
        }
        Iterable $this$map$iv = p.getScreens();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(INSTANCE.earlier(it, lookup.invoke(it), zone));
        }
        Iterable $this$filter$iv = CollectionsKt.plus((Collection<? extends String>) destination$iv$iv, StringsKt.replace$default(p.getWords(), '\n', ' ', false, 4, (Object) null));
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String p0 = (String) element$iv$iv;
            if (!StringsKt.isBlank(p0)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv2, StringUtils.SPACE, null, null, 0, null, null, 62, null);
    }
}
