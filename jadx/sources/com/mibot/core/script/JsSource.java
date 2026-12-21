package com.mibot.core.script;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.mcp.oauth.MCPOAuthConfig;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: JsSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/script/JsSource;", "", "<init>", "()V", "BEFORE_EXPRESSION", "", "", "EITHER", "usesImport", "", "code", "Slash", "State", "Lexer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JsSource {
    public static final JsSource INSTANCE = new JsSource();
    private static final Set<String> BEFORE_EXPRESSION = SetsKt.setOf((Object[]) new String[]{"return", "typeof", "instanceof", "in", "new", "delete", "void", "throw", "case", "do", "else"});
    private static final Set<String> EITHER = SetsKt.setOf((Object[]) new String[]{"of", "yield", "await", "let", "async", "get", "set", MCPOAuthConfig.MODE_STATIC});

    /* JADX INFO: compiled from: JsSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/script/JsSource$Slash;", "", "<init>", "(Ljava/lang/String;I)V", "Regex", "Divide", "Both", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum Slash {
        Regex,
        Divide,
        Both;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Slash> getEntries() {
            return $ENTRIES;
        }
    }

    private JsSource() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JsSource.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\f\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/script/JsSource$State;", "", "pos", "", "slash", "Lcom/mibot/core/script/JsSource$Slash;", "stack", "", "", "<init>", "(ILcom/mibot/core/script/JsSource$Slash;Ljava/util/List;)V", "getPos", "()I", "getSlash", "()Lcom/mibot/core/script/JsSource$Slash;", "getStack", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class State {
        private final int pos;
        private final Slash slash;
        private final List<Character> stack;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, int i, Slash slash, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = state.pos;
            }
            if ((i2 & 2) != 0) {
                slash = state.slash;
            }
            if ((i2 & 4) != 0) {
                list = state.stack;
            }
            return state.copy(i, slash, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPos() {
            return this.pos;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Slash getSlash() {
            return this.slash;
        }

        public final List<Character> component3() {
            return this.stack;
        }

        public final State copy(int pos, Slash slash, List<Character> stack) {
            Intrinsics.checkNotNullParameter(slash, "slash");
            Intrinsics.checkNotNullParameter(stack, "stack");
            return new State(pos, slash, stack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.pos == state.pos && this.slash == state.slash && Intrinsics.areEqual(this.stack, state.stack);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.pos) * 31) + this.slash.hashCode()) * 31) + this.stack.hashCode();
        }

        public String toString() {
            return "State(pos=" + this.pos + ", slash=" + this.slash + ", stack=" + this.stack + ")";
        }

        public State(int pos, Slash slash, List<Character> stack) {
            Intrinsics.checkNotNullParameter(slash, "slash");
            Intrinsics.checkNotNullParameter(stack, "stack");
            this.pos = pos;
            this.slash = slash;
            this.stack = stack;
        }

        public final int getPos() {
            return this.pos;
        }

        public final Slash getSlash() {
            return this.slash;
        }

        public final List<Character> getStack() {
            return this.stack;
        }
    }

    public final boolean usesImport(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        HashSet seen = new HashSet();
        final ArrayDeque work = new ArrayDeque();
        work.add(new State(0, Slash.Regex, CollectionsKt.emptyList()));
        while (!work.isEmpty()) {
            State s = (State) work.removeLast();
            if (seen.add(s) && new Lexer(code, s, new Function1() { // from class: com.mibot.core.script.JsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return JsSource.usesImport$lambda$0(work, (JsSource.State) obj);
                }
            }).run()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit usesImport$lambda$0(ArrayDeque $work, State it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $work.add(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: JsSource.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J\b\u0010\u001c\u001a\u00020\u0003H\u0002J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0011H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002J\b\u0010 \u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mibot/core/script/JsSource$Lexer;", "", "code", "", RootControl.KEY_START, "Lcom/mibot/core/script/JsSource$State;", "fork", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Lcom/mibot/core/script/JsSource$State;Lkotlin/jvm/functions/Function1;)V", "i", "", "slash", "Lcom/mibot/core/script/JsSource$Slash;", "stack", "", "", "n", "run", "", "peek", "k", "(I)Ljava/lang/Character;", "lineEnd", "c", "identStart", "identPart", "word", "string", "q", "template", "regex", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Lexer {
        private final String code;
        private final Function1<State, Unit> fork;
        private int i;
        private final int n;
        private Slash slash;
        private final List<Character> stack;

        /* JADX INFO: compiled from: JsSource.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Slash.values().length];
                try {
                    iArr[Slash.Divide.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[Slash.Regex.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[Slash.Both.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Lexer(String code, State start, Function1<? super State, Unit> fork) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(fork, "fork");
            this.code = code;
            this.fork = fork;
            this.i = start.getPos();
            this.slash = start.getSlash();
            this.stack = CollectionsKt.toMutableList((Collection) start.getStack());
            this.n = this.code.length();
        }

        public final boolean run() {
            Character chPeek;
            Slash slash;
            Character chPeek2;
            Character chPeek3;
            while (true) {
                boolean z = false;
                if (this.i >= this.n) {
                    return false;
                }
                char c = this.code.charAt(this.i);
                if (CharsKt.isWhitespace(c)) {
                    this.i++;
                } else if (c == '/' && (chPeek3 = peek(1)) != null && chPeek3.charValue() == '/') {
                    while (this.i < this.n && !lineEnd(this.code.charAt(this.i))) {
                        this.i++;
                    }
                } else if (c == '/' && (chPeek2 = peek(1)) != null && chPeek2.charValue() == '*') {
                    int e = StringsKt.indexOf$default((CharSequence) this.code, "*/", this.i + 2, false, 4, (Object) null);
                    this.i = e < 0 ? this.n : e + 2;
                } else if (c == '/') {
                    switch (WhenMappings.$EnumSwitchMapping$0[this.slash.ordinal()]) {
                        case 1:
                            this.i++;
                            this.slash = Slash.Regex;
                            break;
                        case 2:
                            if (!regex()) {
                                return false;
                            }
                            break;
                            break;
                        case 3:
                            this.fork.invoke(new State(this.i, Slash.Regex, CollectionsKt.toList(this.stack)));
                            this.fork.invoke(new State(this.i, Slash.Divide, CollectionsKt.toList(this.stack)));
                            return false;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else if (c == '\'' || c == '\"') {
                    if (!string(c)) {
                        return false;
                    }
                    this.slash = Slash.Divide;
                } else if (c == '`') {
                    this.i++;
                    if (!template()) {
                        return false;
                    }
                } else if (c == '{') {
                    this.stack.add(Character.valueOf(AbstractJsonLexerKt.BEGIN_OBJ));
                    this.i++;
                    this.slash = Slash.Regex;
                } else if (c == '}') {
                    this.i++;
                    Character ch = (Character) CollectionsKt.lastOrNull((List) this.stack);
                    if (ch != null && ch.charValue() == '`') {
                        this.stack.remove(CollectionsKt.getLastIndex(this.stack));
                        if (!template()) {
                            return false;
                        }
                    } else {
                        if (!this.stack.isEmpty()) {
                            this.stack.remove(CollectionsKt.getLastIndex(this.stack));
                        }
                        this.slash = Slash.Both;
                    }
                } else if (c == ')') {
                    this.i++;
                    this.slash = Slash.Both;
                } else if (c == ']') {
                    this.i++;
                    this.slash = Slash.Divide;
                } else if ((c == '+' || c == '-') && (chPeek = peek(1)) != null && chPeek.charValue() == c) {
                    this.i += 2;
                    this.slash = Slash.Both;
                } else {
                    if (!Character.isDigit(c)) {
                        if (c == '.') {
                            Character chPeek4 = peek(1);
                            if (chPeek4 != null && Character.isDigit(chPeek4.charValue())) {
                                z = true;
                            }
                            if (z) {
                            }
                        }
                        if (identStart(c)) {
                            String word = word();
                            if (Intrinsics.areEqual(word, "import")) {
                                return true;
                            }
                            if (JsSource.BEFORE_EXPRESSION.contains(word)) {
                                slash = Slash.Regex;
                            } else {
                                slash = JsSource.EITHER.contains(word) ? Slash.Both : Slash.Divide;
                            }
                            this.slash = slash;
                        } else {
                            this.i++;
                            this.slash = Slash.Regex;
                        }
                    }
                    while (this.i < this.n && (Character.isLetterOrDigit(this.code.charAt(this.i)) || this.code.charAt(this.i) == '.' || this.code.charAt(this.i) == '_')) {
                        this.i++;
                    }
                    this.slash = Slash.Divide;
                }
            }
        }

        private final Character peek(int k) {
            return StringsKt.getOrNull(this.code, this.i + k);
        }

        private final boolean lineEnd(char c) {
            return c == '\n' || c == '\r' || c == 8232 || c == 8233;
        }

        private final boolean identStart(char c) {
            return c == '$' || c == '_' || c == '\\' || Character.isLetter(c);
        }

        private final boolean identPart(char c) {
            return identStart(c) || Character.isDigit(c) || c == 8204 || c == 8205;
        }

        private final String word() {
            int to;
            StringBuilder out = new StringBuilder();
            while (this.i < this.n && identPart(this.code.charAt(this.i))) {
                if (this.code.charAt(this.i) == '\\') {
                    Character chPeek = peek(1);
                    if (chPeek != null && chPeek.charValue() == 'u') {
                        Character chPeek2 = peek(2);
                        boolean braced = chPeek2 != null && chPeek2.charValue() == '{';
                        int from = this.i + (braced ? 3 : 2);
                        if (braced) {
                            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) this.code, AbstractJsonLexerKt.END_OBJ, from, false, 4, (Object) null));
                            int it = numValueOf.intValue();
                            if (!(it > 0)) {
                                numValueOf = null;
                            }
                            to = numValueOf != null ? numValueOf.intValue() : this.n;
                        } else {
                            to = Math.min(from + 4, this.n);
                        }
                        String strSubstring = this.code.substring(from, to);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        Integer intOrNull = StringsKt.toIntOrNull(strSubstring, 16);
                        if (intOrNull != null) {
                            int it2 = intOrNull.intValue();
                            out.appendCodePoint(it2);
                        }
                        this.i = braced ? Math.min(to + 1, this.n) : to;
                    }
                }
                String str = this.code;
                int i = this.i;
                this.i = i + 1;
                out.append(str.charAt(i));
            }
            String string = out.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        private final boolean string(char q) {
            this.i++;
            while (this.i < this.n) {
                char c = this.code.charAt(this.i);
                if (c == '\\') {
                    this.i += 2;
                } else {
                    if (c == q) {
                        this.i++;
                        return true;
                    }
                    if (lineEnd(c)) {
                        return false;
                    }
                    this.i++;
                }
            }
            return false;
        }

        private final boolean template() {
            Character chPeek;
            while (this.i < this.n) {
                char c = this.code.charAt(this.i);
                if (c == '\\') {
                    this.i += 2;
                } else {
                    if (c == '`') {
                        this.i++;
                        this.slash = Slash.Divide;
                        return true;
                    }
                    if (c == '$' && (chPeek = peek(1)) != null && chPeek.charValue() == '{') {
                        this.stack.add('`');
                        this.i += 2;
                        this.slash = Slash.Regex;
                        return true;
                    }
                    this.i++;
                }
            }
            return false;
        }

        private final boolean regex() {
            this.i++;
            boolean inClass = false;
            while (this.i < this.n) {
                char c = this.code.charAt(this.i);
                if (lineEnd(c)) {
                    return false;
                }
                if (c == '\\') {
                    this.i += 2;
                } else if (c == '[') {
                    inClass = true;
                    this.i++;
                } else if (c == ']') {
                    inClass = false;
                    this.i++;
                } else {
                    if (c == '/' && !inClass) {
                        this.i++;
                        while (this.i < this.n && identPart(this.code.charAt(this.i))) {
                            this.i++;
                        }
                        this.slash = Slash.Divide;
                        return true;
                    }
                    this.i++;
                }
            }
            return false;
        }
    }
}
