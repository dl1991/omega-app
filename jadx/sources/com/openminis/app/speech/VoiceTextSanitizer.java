package com.openminis.app.speech;

import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.ui.markdown.InlineHtmlTags;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: VoiceTextSanitizer.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/speech/VoiceTextSanitizer;", "", "<init>", "()V", "DEFAULT_PHRASES", "Lcom/openminis/app/speech/VoiceTextSanitizer$LinkPhrases;", "sanitize", "", "text", "phrases", "stripMarkdown", "rewriteMarkdownLinks", "rewriteBareUrls", "linkPhrase", ImagesContract.URL, "hostOf", "hostOf$app_githubDebug", "isSpeakable", "", "cp", "", "LinkPhrases", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceTextSanitizer {
    public static final int $stable = 0;
    public static final VoiceTextSanitizer INSTANCE = new VoiceTextSanitizer();
    private static final LinkPhrases DEFAULT_PHRASES = new LinkPhrases(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);

    private VoiceTextSanitizer() {
    }

    /* JADX INFO: compiled from: VoiceTextSanitizer.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/speech/VoiceTextSanitizer$LinkPhrases;", "", "linkToHost", "", "bareLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLinkToHost", "()Ljava/lang/String;", "getBareLink", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LinkPhrases {
        public static final int $stable = 0;
        private final String bareLink;
        private final String linkToHost;

        /* JADX WARN: Multi-variable type inference failed */
        public LinkPhrases() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ LinkPhrases copy$default(LinkPhrases linkPhrases, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = linkPhrases.linkToHost;
            }
            if ((i & 2) != 0) {
                str2 = linkPhrases.bareLink;
            }
            return linkPhrases.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLinkToHost() {
            return this.linkToHost;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBareLink() {
            return this.bareLink;
        }

        public final LinkPhrases copy(String linkToHost, String bareLink) {
            Intrinsics.checkNotNullParameter(linkToHost, "linkToHost");
            Intrinsics.checkNotNullParameter(bareLink, "bareLink");
            return new LinkPhrases(linkToHost, bareLink);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkPhrases)) {
                return false;
            }
            LinkPhrases linkPhrases = (LinkPhrases) other;
            return Intrinsics.areEqual(this.linkToHost, linkPhrases.linkToHost) && Intrinsics.areEqual(this.bareLink, linkPhrases.bareLink);
        }

        public int hashCode() {
            return (this.linkToHost.hashCode() * 31) + this.bareLink.hashCode();
        }

        public String toString() {
            return "LinkPhrases(linkToHost=" + this.linkToHost + ", bareLink=" + this.bareLink + ")";
        }

        public LinkPhrases(String linkToHost, String bareLink) {
            Intrinsics.checkNotNullParameter(linkToHost, "linkToHost");
            Intrinsics.checkNotNullParameter(bareLink, "bareLink");
            this.linkToHost = linkToHost;
            this.bareLink = bareLink;
        }

        public /* synthetic */ LinkPhrases(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "link to %s" : str, (i & 2) != 0 ? "link" : str2);
        }

        public final String getLinkToHost() {
            return this.linkToHost;
        }

        public final String getBareLink() {
            return this.bareLink;
        }
    }

    public static /* synthetic */ String sanitize$default(VoiceTextSanitizer voiceTextSanitizer, String str, LinkPhrases linkPhrases, int i, Object obj) {
        if ((i & 2) != 0) {
            linkPhrases = DEFAULT_PHRASES;
        }
        return voiceTextSanitizer.sanitize(str, linkPhrases);
    }

    public final String sanitize(String text, LinkPhrases phrases) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        String s = rewriteBareUrls(stripMarkdown(text, phrases), phrases);
        StringBuilder sb = new StringBuilder(s.length());
        int i = 0;
        while (true) {
            int length = s.length();
            String str = StringUtils.SPACE;
            if (i < length) {
                int cp = s.codePointAt(i);
                if (isSpeakable(cp)) {
                    char[] chars = Character.toChars(cp);
                    Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
                    str = new String(chars);
                }
                sb.append(str);
                i += Character.charCount(cp);
            } else {
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return StringsKt.trim((CharSequence) new Regex(" *\\n *").replace(new Regex("[ \\t]{2,}").replace(string, StringUtils.SPACE), StringUtils.LF)).toString();
            }
        }
    }

    private final String stripMarkdown(String text, LinkPhrases phrases) {
        String s = InlineHtmlTags.INSTANCE.stripForPreview(text);
        String s2 = new Regex("```[\\s\\S]*?```").replace(s, StringUtils.SPACE);
        String s3 = new Regex("\\*\\*([^*]+)\\*\\*").replace(rewriteMarkdownLinks(new Regex("`([^`]+)`").replace(s2, "$1"), phrases), "$1");
        String s4 = new Regex("__([^_]+)__").replace(s3, "$1");
        String s5 = new Regex("\\*([^*]+)\\*").replace(s4, "$1");
        String s6 = new Regex("(?<!\\w)_([^_]+)_(?!\\w)").replace(s5, "$1");
        String s7 = new Regex("~~([^~]+)~~").replace(s6, "$1");
        String s8 = new Regex("(?m)^\\s{0,3}#{1,6}\\s*").replace(s7, "");
        String s9 = new Regex("(?m)^\\s{0,3}>\\s?").replace(s8, "");
        String s10 = new Regex("(?m)^\\s{0,3}[-*+]\\s+").replace(s9, "");
        String s11 = new Regex("(?m)^\\s{0,3}\\d+[.)]\\s+").replace(s10, "");
        String s12 = new Regex("(?m)^\\s*\\|?[-:| ]+\\|?\\s*$").replace(s11, StringUtils.SPACE);
        String s13 = new Regex("\\|").replace(s12, StringUtils.SPACE);
        String s14 = new Regex("(?m)^\\s*([-*_])\\1{2,}\\s*$").replace(s13, StringUtils.SPACE);
        String s15 = new Regex("(?<!\\w)_+|_+(?!\\w)").replace(s14, "");
        return new Regex("[*~`]+").replace(s15, "");
    }

    private final String rewriteMarkdownLinks(String text, final LinkPhrases phrases) {
        Regex re = new Regex("!?\\[([^\\]]*)\\]\\(([^)\\s]+)[^)]*\\)");
        return re.replace(text, new Function1() { // from class: com.openminis.app.speech.VoiceTextSanitizer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceTextSanitizer.rewriteMarkdownLinks$lambda$0(phrases, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence rewriteMarkdownLinks$lambda$0(LinkPhrases $phrases, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String desc = StringsKt.trim((CharSequence) m.getGroupValues().get(1)).toString();
        return desc.length() == 0 ? INSTANCE.linkPhrase(m.getGroupValues().get(2), $phrases) : desc;
    }

    private final String rewriteBareUrls(String text, final LinkPhrases phrases) {
        return new Regex("https?://[^\\s)\\]]+").replace(text, new Function1() { // from class: com.openminis.app.speech.VoiceTextSanitizer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceTextSanitizer.rewriteBareUrls$lambda$1(phrases, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence rewriteBareUrls$lambda$1(LinkPhrases $phrases, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return INSTANCE.linkPhrase(m.getValue(), $phrases);
    }

    private final String linkPhrase(String url, LinkPhrases phrases) {
        String host = hostOf$app_githubDebug(url);
        if (host.length() == 0) {
            return phrases.getBareLink();
        }
        String str = String.format(phrases.getLinkToHost(), Arrays.copyOf(new Object[]{host}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String hostOf$app_githubDebug(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String str = url;
        int scheme = StringsKt.indexOf$default((CharSequence) str, "://", 0, false, 6, (Object) null);
        if (scheme >= 0) {
            String strSubstring = str.substring(scheme + 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            str = strSubstring;
        }
        CharSequence $this$indexOfFirst$iv = str;
        int index$iv = 0;
        int length = $this$indexOfFirst$iv.length();
        while (true) {
            if (index$iv < length) {
                char it = $this$indexOfFirst$iv.charAt(index$iv);
                if (it == '/' || it == '?' || it == '#') {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int cut = index$iv;
        if (cut >= 0) {
            String strSubstring2 = str.substring(0, cut);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            str = strSubstring2;
        }
        int it2 = StringsKt.indexOf$default((CharSequence) str, '@', 0, false, 6, (Object) null);
        if (it2 >= 0) {
            String strSubstring3 = str.substring(it2 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            str = strSubstring3;
        }
        int it3 = StringsKt.indexOf$default((CharSequence) str, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
        if (it3 >= 0) {
            String strSubstring4 = str.substring(0, it3);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            str = strSubstring4;
        }
        if (StringsKt.startsWith$default(str, "www.", false, 2, (Object) null)) {
            String strSubstring5 = str.substring(4);
            Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
            return strSubstring5;
        }
        return str;
    }

    private final boolean isSpeakable(int cp) {
        if (cp < 128) {
            return true;
        }
        if (!(8203 <= cp && cp < 8208)) {
            if (!(65024 <= cp && cp < 65040)) {
                if (!(8592 <= cp && cp < 8704)) {
                    if (!(8960 <= cp && cp < 9216)) {
                        if (!(9312 <= cp && cp < 9472)) {
                            if (!(9472 <= cp && cp < 9600)) {
                                if (!(9600 <= cp && cp < 9632)) {
                                    if (!(9632 <= cp && cp < 9728)) {
                                        if (!(9728 <= cp && cp < 9984)) {
                                            if (!(9984 <= cp && cp < 10176)) {
                                                if (!(11008 <= cp && cp < 11264)) {
                                                    if (!(126976 <= cp && cp < 129792)) {
                                                        if (!(917504 <= cp && cp < 917632)) {
                                                            return cp != 8419;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
