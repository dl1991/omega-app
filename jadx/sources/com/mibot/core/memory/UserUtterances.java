package com.mibot.core.memory;

import com.mibot.core.observation.ObservationKt;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserUtterances.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J\u001e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\tJ\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006J,\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0002J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0006J\u001b\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0016\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u001eJ\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0006J\u001e\u0010 \u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0002J$\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\"2\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0002J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006%"}, d2 = {"Lcom/mibot/core/memory/UserUtterances;", "", "<init>", "()V", "texts", "", "", "previousConfirmation", "add", "", "text", "all", "", "getAll", "()Ljava/util/List;", "addPreviousConfirmation", "confirmation", "proposal", "proposalStatus", "clear", "unsupportedSpecifics", "content", "quote", "unsupportedMemorySpecifics", "sources", "comparable", "s", "contains", "", "matchingCurrentMessages", "matchingCurrentMessages$core", "containsMemoryQuote", "matches", "matchingMessages", "Lkotlin/sequences/Sequence;", "norm", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserUtterances {

    @Deprecated
    public static final int MIN_QUOTE = 2;
    private String previousConfirmation;
    private final List<String> texts = new ArrayList();
    private static final Companion Companion = new Companion(null);
    private static final Regex CONFIRMATION = new Regex("^(?:(?:嗯+|恩+|呃|哦|噢|啊)[\\s,，。.!！~～]*)?(?:好的?|好呀|好嘞|行|可以|对的?|是的?|没错|同意|就这样|就这么|ok(?:ay)?|yes|yeah|yep|sure|correct|exactly|agreed|sounds\\s+good|go\\s+ahead)(?=$|[\\s,，。.!！:：;；~～])", RegexOption.IGNORE_CASE);
    private static final Regex NEGATION = new Regex("不|别|算了|取消|但是|不过|\\b(?:no|not|don't|do\\s+not|stop|cancel|wrong|but)\\b", RegexOption.IGNORE_CASE);
    private static final Regex PROPOSAL = new Regex("建议|推荐|可以叫|叫我|命名为|起名|名字|要不要|不如|我可以|你觉得|怎么样|suggest|recommend|how\\s+about|would\\s+you\\s+like|shall\\s+(?:i|we)|you\\s+can\\s+call|i\\s+(?:can|could)|let['’]s", RegexOption.IGNORE_CASE);
    private static final Regex QUOTED = new Regex("[「『“\"]([^「」『』“”\"\n]+)[」』”\"]");
    private static final Regex DIGITS = new Regex("\\d+");
    private static final Regex LATIN = new Regex("[A-Za-z][A-Za-z0-9._-]{2,}");
    private static final Regex PLACE = new Regex("\\p{IsHan}{2}(?:小区|大厦|广场|公寓|花园|单元|路|街|巷|弄|镇|村|号|楼|栋|室|区|县|市|省|园|苑|城|道|里|湾)");
    private static final Regex PERSON = new Regex("用户的|用户|我的|我");

    public final synchronized void add(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!StringsKt.isBlank(text)) {
            this.texts.add(text);
        }
    }

    public final synchronized List<String> getAll() {
        return CollectionsKt.toList(this.texts);
    }

    public final synchronized void addPreviousConfirmation(String confirmation, String proposal, String proposalStatus) {
        Intrinsics.checkNotNullParameter(confirmation, "confirmation");
        Intrinsics.checkNotNullParameter(proposal, "proposal");
        Intrinsics.checkNotNullParameter(proposalStatus, "proposalStatus");
        this.previousConfirmation = null;
        if (Intrinsics.areEqual(proposalStatus, "succeeded") || Intrinsics.areEqual(proposalStatus, "unverified")) {
            if (StringsKt.contains$default((CharSequence) proposal, '?', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) proposal, (char) 65311, false, 2, (Object) null) || PROPOSAL.containsMatchIn(proposal)) {
                String text = StringsKt.trim((CharSequence) confirmation).toString();
                if (!(text.length() == 0) && !NEGATION.containsMatchIn(text) && CONFIRMATION.containsMatchIn(text)) {
                    this.previousConfirmation = text;
                }
            }
        }
    }

    public final synchronized void clear() {
        this.texts.clear();
        this.previousConfirmation = null;
    }

    public final synchronized List<String> unsupportedSpecifics(String content, String quote) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(quote, "quote");
        return unsupportedSpecifics(content, quote, this.texts);
    }

    public final synchronized List<String> unsupportedMemorySpecifics(String content, String quote) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(quote, "quote");
        return unsupportedSpecifics(content, quote, matches(quote, this.texts) ? this.texts : CollectionsKt.plus((Collection) this.texts, (Iterable) CollectionsKt.listOfNotNull(this.previousConfirmation)));
    }

    private final List<String> unsupportedSpecifics(String content, String quote, List<String> sources) {
        String c = comparable(content);
        Iterable $this$map$iv = CollectionsKt.plus((Collection<? extends String>) sources, quote);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(comparable(p0));
        }
        final List said = (List) destination$iv$iv;
        Sequence specifics = SequencesKt.plus(SequencesKt.plus(SequencesKt.plus(SequencesKt.map(Regex.findAll$default(QUOTED, c, 0, 2, null), new Function1() { // from class: com.mibot.core.memory.UserUtterances$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserUtterances.unsupportedSpecifics$lambda$0((MatchResult) obj);
            }
        }), SequencesKt.map(Regex.findAll$default(DIGITS, c, 0, 2, null), new Function1() { // from class: com.mibot.core.memory.UserUtterances$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserUtterances.unsupportedSpecifics$lambda$1((MatchResult) obj);
            }
        })), SequencesKt.map(Regex.findAll$default(LATIN, c, 0, 2, null), new Function1() { // from class: com.mibot.core.memory.UserUtterances$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserUtterances.unsupportedSpecifics$lambda$2((MatchResult) obj);
            }
        })), SequencesKt.map(Regex.findAll$default(PLACE, c, 0, 2, null), new Function1() { // from class: com.mibot.core.memory.UserUtterances$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserUtterances.unsupportedSpecifics$lambda$3((MatchResult) obj);
            }
        }));
        return SequencesKt.toList(SequencesKt.filter(SequencesKt.distinct(SequencesKt.filter(SequencesKt.map(specifics, new Function1() { // from class: com.mibot.core.memory.UserUtterances$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserUtterances.unsupportedSpecifics$lambda$4((String) obj);
            }
        }), new Function1() { // from class: com.mibot.core.memory.UserUtterances$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UserUtterances.unsupportedSpecifics$lambda$5((String) obj));
            }
        })), new Function1() { // from class: com.mibot.core.memory.UserUtterances$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UserUtterances.unsupportedSpecifics$lambda$7(said, (String) obj));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsupportedSpecifics$lambda$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsupportedSpecifics$lambda$1(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsupportedSpecifics$lambda$2(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsupportedSpecifics$lambda$3(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsupportedSpecifics$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unsupportedSpecifics$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unsupportedSpecifics$lambda$7(List $said, String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        List $this$none$iv = $said;
        if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$none$iv) {
            String it = (String) element$iv;
            if (StringsKt.contains((CharSequence) it, (CharSequence) v, true)) {
                return false;
            }
        }
        return true;
    }

    private final String comparable(String s) {
        return PERSON.replace(NumberText.INSTANCE.collapse(s), "");
    }

    public final synchronized boolean contains(String quote) {
        Intrinsics.checkNotNullParameter(quote, "quote");
        return matches(quote, this.texts);
    }

    public final synchronized List<String> matchingCurrentMessages$core(String quote) {
        Intrinsics.checkNotNullParameter(quote, "quote");
        return SequencesKt.toList(matchingMessages(quote, this.texts));
    }

    public final synchronized boolean containsMemoryQuote(String quote) {
        Intrinsics.checkNotNullParameter(quote, "quote");
        return matches(quote, CollectionsKt.plus((Collection) this.texts, (Iterable) CollectionsKt.listOfNotNull(this.previousConfirmation)));
    }

    private final boolean matches(String quote, List<String> sources) {
        return SequencesKt.any(matchingMessages(quote, sources));
    }

    private final Sequence<String> matchingMessages(String quote, List<String> sources) {
        final String q = norm(quote);
        return q.length() < 2 ? SequencesKt.emptySequence() : SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(sources), new AnonymousClass1(this)), new Function1() { // from class: com.mibot.core.memory.UserUtterances$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UserUtterances.matchingMessages$lambda$8(q, (String) obj));
            }
        });
    }

    /* JADX INFO: renamed from: com.mibot.core.memory.UserUtterances$matchingMessages$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserUtterances.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        AnonymousClass1(Object obj) {
            super(1, obj, UserUtterances.class, "norm", "norm(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((UserUtterances) this.receiver).norm(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean matchingMessages$lambda$8(String $q, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains$default((CharSequence) it, (CharSequence) $q, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String norm(String s) {
        String strNormalize = Normalizer.normalize(s, Normalizer.Form.NFKC);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        return StringsKt.trim((CharSequence) strNormalize).toString();
    }

    /* JADX INFO: compiled from: UserUtterances.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/memory/UserUtterances$Companion;", "", "<init>", "()V", "MIN_QUOTE", "", "CONFIRMATION", "Lkotlin/text/Regex;", "getCONFIRMATION", "()Lkotlin/text/Regex;", "NEGATION", "getNEGATION", "PROPOSAL", "getPROPOSAL", "QUOTED", "getQUOTED", "DIGITS", "getDIGITS", "LATIN", "getLATIN", "PLACE", "getPLACE", "PERSON", "getPERSON", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getCONFIRMATION() {
            return UserUtterances.CONFIRMATION;
        }

        public final Regex getNEGATION() {
            return UserUtterances.NEGATION;
        }

        public final Regex getPROPOSAL() {
            return UserUtterances.PROPOSAL;
        }

        public final Regex getQUOTED() {
            return UserUtterances.QUOTED;
        }

        public final Regex getDIGITS() {
            return UserUtterances.DIGITS;
        }

        public final Regex getLATIN() {
            return UserUtterances.LATIN;
        }

        public final Regex getPLACE() {
            return UserUtterances.PLACE;
        }

        public final Regex getPERSON() {
            return UserUtterances.PERSON;
        }
    }
}
