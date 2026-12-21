package com.openminis.app.provider.openai;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ThinkPrefixStreamParser.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0003\u0014\u0015\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bJ\u001c\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\u0013\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00060\u0007j\u0002`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00060\u0007j\u0002`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/provider/openai/ThinkPrefixStreamParser;", "", "<init>", "()V", "state", "Lcom/openminis/app/provider/openai/ThinkPrefixStreamParser$State;", "pending", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "heldWhitespace", "feed", "Lcom/openminis/app/provider/openai/ThinkPrefixStreamParser$Output;", "text", "", "finishTurn", "resolveAtToolBoundary", "safeEmitLength", "", "buf", "tag", "State", "Output", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThinkPrefixStreamParser {

    @Deprecated
    public static final String CLOSE = "</think>";

    @Deprecated
    public static final String OPEN = "<think>";
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private State state = State.UNDECIDED;
    private final StringBuilder pending = new StringBuilder();
    private final StringBuilder heldWhitespace = new StringBuilder();

    /* JADX INFO: compiled from: ThinkPrefixStreamParser.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.UNDECIDED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[State.THINKING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[State.BODY.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: ThinkPrefixStreamParser.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/provider/openai/ThinkPrefixStreamParser$State;", "", "<init>", "(Ljava/lang/String;I)V", "UNDECIDED", "THINKING", "BODY", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum State {
        UNDECIDED,
        THINKING,
        BODY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ThinkPrefixStreamParser.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/provider/openai/ThinkPrefixStreamParser$Output;", "", "visible", "", "thinking", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getVisible", "()Ljava/lang/String;", "getThinking", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Output {
        public static final int $stable = 0;
        private final String thinking;
        private final String visible;

        public static /* synthetic */ Output copy$default(Output output, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = output.visible;
            }
            if ((i & 2) != 0) {
                str2 = output.thinking;
            }
            return output.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVisible() {
            return this.visible;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getThinking() {
            return this.thinking;
        }

        public final Output copy(String visible, String thinking) {
            Intrinsics.checkNotNullParameter(visible, "visible");
            Intrinsics.checkNotNullParameter(thinking, "thinking");
            return new Output(visible, thinking);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Output)) {
                return false;
            }
            Output output = (Output) other;
            return Intrinsics.areEqual(this.visible, output.visible) && Intrinsics.areEqual(this.thinking, output.thinking);
        }

        public int hashCode() {
            return (this.visible.hashCode() * 31) + this.thinking.hashCode();
        }

        public String toString() {
            return "Output(visible=" + this.visible + ", thinking=" + this.thinking + ")";
        }

        public Output(String visible, String thinking) {
            Intrinsics.checkNotNullParameter(visible, "visible");
            Intrinsics.checkNotNullParameter(thinking, "thinking");
            this.visible = visible;
            this.thinking = thinking;
        }

        public final String getThinking() {
            return this.thinking;
        }

        public final String getVisible() {
            return this.visible;
        }
    }

    /* JADX INFO: compiled from: ThinkPrefixStreamParser.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/provider/openai/ThinkPrefixStreamParser$Companion;", "", "<init>", "()V", "OPEN", "", "CLOSE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final Output feed(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return new Output("", "");
        }
        StringBuilder visible = new StringBuilder();
        StringBuilder thinking = new StringBuilder();
        this.pending.append(text);
        while (true) {
            if (this.pending.length() > 0) {
                switch (WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()]) {
                    case 1:
                        CharSequence $this$indexOfFirst$iv = this.pending;
                        int i$iv = 0;
                        int length = $this$indexOfFirst$iv.length();
                        while (true) {
                            if (i$iv < length) {
                                char it = $this$indexOfFirst$iv.charAt(i$iv);
                                if (CharsKt.isWhitespace(it)) {
                                    i$iv++;
                                }
                            } else {
                                i$iv = -1;
                            }
                        }
                        int firstNonSpace = i$iv;
                        if (firstNonSpace >= 0) {
                            String rest = this.pending.substring(firstNonSpace);
                            Intrinsics.checkNotNull(rest);
                            if (!StringsKt.startsWith$default(OPEN, StringsKt.take(rest, 7), false, 2, (Object) null) || rest.length() >= 7) {
                                if (StringsKt.startsWith$default(rest, OPEN, false, 2, (Object) null)) {
                                    this.state = State.THINKING;
                                    this.pending.delete(0, firstNonSpace + 7);
                                } else {
                                    this.state = State.BODY;
                                }
                            }
                        }
                        break;
                    case 2:
                        int closeIdx = this.pending.indexOf(CLOSE);
                        if (closeIdx < 0) {
                            int safe = safeEmitLength(this.pending, CLOSE);
                            if (safe > 0) {
                                thinking.append((CharSequence) this.pending, 0, safe);
                                this.pending.delete(0, safe);
                            }
                        } else {
                            thinking.append((CharSequence) this.pending, 0, closeIdx);
                            this.pending.delete(0, closeIdx + 8);
                            this.state = State.BODY;
                            while (true) {
                                if (!(this.pending.length() > 0) || !CharsKt.isWhitespace(this.pending.charAt(0))) {
                                }
                                this.pending.deleteCharAt(0);
                            }
                        }
                        break;
                    case 3:
                        int cut = this.pending.length();
                        while (cut > 0 && CharsKt.isWhitespace(this.pending.charAt(cut - 1))) {
                            cut--;
                        }
                        if (cut > 0) {
                            visible.append((CharSequence) this.heldWhitespace);
                            this.heldWhitespace.setLength(0);
                            visible.append((CharSequence) this.pending, 0, cut);
                        }
                        this.heldWhitespace.append((CharSequence) this.pending, cut, this.pending.length());
                        this.pending.setLength(0);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
        String string = visible.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = thinking.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new Output(string, string2);
    }

    public final Output finishTurn() {
        StringBuilder visible = new StringBuilder();
        StringBuilder thinking = new StringBuilder();
        if (this.pending.length() > 0) {
            switch (WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()]) {
                case 1:
                case 3:
                    visible.append((CharSequence) this.pending);
                    break;
                case 2:
                    thinking.append((CharSequence) this.pending);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            this.pending.setLength(0);
        }
        this.heldWhitespace.setLength(0);
        String string = visible.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = thinking.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new Output(string, string2);
    }

    public final Output resolveAtToolBoundary() {
        if (this.state == State.UNDECIDED) {
            if (!(this.pending.length() == 0)) {
                CharSequence rest = StringsKt.trimStart(this.pending);
                if ((rest.length() > 0) && StringsKt.startsWith$default((CharSequence) OPEN, StringsKt.take(rest, 7), false, 2, (Object) null) && rest.length() < 7) {
                    return new Output("", "");
                }
                this.state = State.BODY;
                String out = this.pending.toString();
                Intrinsics.checkNotNullExpressionValue(out, "toString(...)");
                this.pending.setLength(0);
                return new Output(out, "");
            }
        }
        return new Output("", "");
    }

    private final int safeEmitLength(StringBuilder buf, String tag) {
        int maxKeep = Math.min(tag.length() - 1, buf.length());
        for (int keep = maxKeep; keep > 0; keep--) {
            int suffixStart = buf.length() - keep;
            boolean matches = true;
            for (int k = 0; k < keep; k++) {
                if (buf.charAt(suffixStart + k) != tag.charAt(k)) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                return suffixStart;
            }
        }
        int keep2 = buf.length();
        return keep2;
    }
}
