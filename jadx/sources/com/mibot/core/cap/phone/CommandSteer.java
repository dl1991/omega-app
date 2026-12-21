package com.mibot.core.cap.phone;

import com.google.common.net.HttpHeaders;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CommandSteer.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u000eR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/cap/phone/CommandSteer;", "", "<init>", "()V", "refuses", "", "purpose", "Lcom/mibot/core/cap/phone/CommandSteer$Purpose;", "steered", "INPUT", "Lkotlin/text/Regex;", "LAUNCH", "GESTURES", "", "", "SHARE", "STREAM", DshToolRegistry.COMMAND_TOOL, HttpHeaders.PURPOSE, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommandSteer {
    private static final String STREAM = "android.intent.extra.STREAM";
    public static final CommandSteer INSTANCE = new CommandSteer();
    private static final Regex INPUT = new Regex("(?:^|[;&|(\\s])input\\s+(?:(?:touchscreen|touchpad|keyboard|mouse|stylus|trackball|dpad|gamepad|joystick|rotaryencoder|touchnavigation)\\s+)?(?:-d\\s+\\S+\\s+)?([a-z]+)");
    private static final Regex LAUNCH = new Regex("(?:^|[;&|(\\s])(?:am\\s+(?:start|start-activity)\\b|cmd\\s+activity\\s+start(?:-activity)?\\b|monkey\\s+(?:.*\\s)?-p\\s)");
    private static final Set<String> GESTURES = SetsKt.setOf((Object[]) new String[]{"tap", "swipe", "draganddrop", "motionevent", "press", "roll"});
    private static final Regex SHARE = new Regex("(?:android\\.intent\\.action\\.SEND|-a\\s+[\"']?SEND)(?![A-Za-z_])");

    /* JADX INFO: compiled from: CommandSteer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/mibot/core/cap/phone/CommandSteer$Purpose;", "", "feedbackKey", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getFeedbackKey", "()Ljava/lang/String;", "Gesture", "Type", "Key", "Launch", "Share", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Purpose {
        Gesture("system_command.use_tap"),
        Type("system_command.use_type"),
        Key("system_command.use_key"),
        Launch("system_command.use_launch"),
        Share("system_command.use_share");

        private final String feedbackKey;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Purpose(String feedbackKey) {
            this.feedbackKey = feedbackKey;
        }

        public final String getFeedbackKey() {
            return this.feedbackKey;
        }

        public static EnumEntries<Purpose> getEntries() {
            return $ENTRIES;
        }
    }

    private CommandSteer() {
    }

    public final boolean refuses(Purpose purpose, boolean steered) {
        return purpose == Purpose.Share || (purpose != null && steered);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String purpose$lambda$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    public final Purpose purpose(String command) {
        boolean z;
        Intrinsics.checkNotNullParameter(command, "command");
        boolean z2 = false;
        Set subs = SequencesKt.toSet(SequencesKt.map(Regex.findAll$default(INPUT, command, 0, 2, null), new Function1() { // from class: com.mibot.core.cap.phone.CommandSteer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CommandSteer.purpose$lambda$0((MatchResult) obj);
            }
        }));
        boolean launches = LAUNCH.containsMatchIn(command);
        if (launches && SHARE.containsMatchIn(command) && !StringsKt.contains$default((CharSequence) command, (CharSequence) STREAM, false, 2, (Object) null)) {
            return Purpose.Share;
        }
        if (subs.contains("text")) {
            return Purpose.Type;
        }
        Set $this$any$iv = subs;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    if (GESTURES.contains((String) element$iv)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return Purpose.Gesture;
        }
        Set $this$any$iv2 = subs;
        if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
            for (Object element$iv2 : $this$any$iv2) {
                String it2 = (String) element$iv2;
                if (Intrinsics.areEqual(it2, "keyevent") || Intrinsics.areEqual(it2, "keycombination")) {
                    z2 = true;
                    break;
                }
            }
        }
        if (z2) {
            return Purpose.Key;
        }
        if (launches) {
            return Purpose.Launch;
        }
        return null;
    }
}
