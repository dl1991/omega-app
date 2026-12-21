package com.openminis.app.ui.chat;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.openminis.app.ui.markdown.InlineHtmlTags;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: MarkdownClipboard.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ \u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/MarkdownClipboard;", "", "<init>", "()V", "copyPlain", "", "context", "Landroid/content/Context;", "markdown", "", "label", "copyMarkdown", "copyRichText", "clipboard", "Landroid/content/ClipboardManager;", "markdownToPlainText", "markdownToHtml", "stripInline", "s", "inlineToHtml", "HTML_TAG_MARK", "", "escapeHtml", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MarkdownClipboard {
    public static final int $stable = 0;
    private static final char HTML_TAG_MARK = 57344;
    public static final MarkdownClipboard INSTANCE = new MarkdownClipboard();

    private MarkdownClipboard() {
    }

    public static /* synthetic */ void copyPlain$default(MarkdownClipboard markdownClipboard, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "Message";
        }
        markdownClipboard.copyPlain(context, str, str2);
    }

    public final void copyPlain(Context context, String markdown, String label) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(label, "label");
        String plain = markdownToPlainText(markdown);
        clipboard(context).setPrimaryClip(ClipData.newPlainText(label, plain));
    }

    public static /* synthetic */ void copyMarkdown$default(MarkdownClipboard markdownClipboard, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "Markdown";
        }
        markdownClipboard.copyMarkdown(context, str, str2);
    }

    public final void copyMarkdown(Context context, String markdown, String label) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(label, "label");
        clipboard(context).setPrimaryClip(ClipData.newPlainText(label, markdown));
    }

    public static /* synthetic */ void copyRichText$default(MarkdownClipboard markdownClipboard, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "Rich Text";
        }
        markdownClipboard.copyRichText(context, str, str2);
    }

    public final void copyRichText(Context context, String markdown, String label) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(label, "label");
        String plain = markdownToPlainText(markdown);
        String html = markdownToHtml(markdown);
        clipboard(context).setPrimaryClip(ClipData.newHtmlText(label, plain, html));
    }

    private final ClipboardManager clipboard(Context context) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        return (ClipboardManager) systemService;
    }

    public final String markdownToPlainText(String markdown) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        StringBuilder out = new StringBuilder();
        List<String> listLines = StringsKt.lines(markdown);
        int i = 0;
        boolean inFence = false;
        while (true) {
            if (i < listLines.size()) {
                String line = listLines.get(i);
                String trimmed = StringsKt.trimStart((CharSequence) line).toString();
                if (StringsKt.startsWith$default(trimmed, "```", false, 2, (Object) null) || StringsKt.startsWith$default(trimmed, "~~~", false, 2, (Object) null)) {
                    inFence = inFence ? false : true;
                    i++;
                } else if (inFence) {
                    out.append(line).append('\n');
                    i++;
                } else {
                    MatchResult heading = Regex.find$default(new Regex("^(#{1,6})\\s+(.*)$"), trimmed, 0, 2, null);
                    if (heading != null) {
                        out.append(stripInline(heading.getGroupValues().get(2))).append('\n');
                        i++;
                    } else if (StringsKt.startsWith$default(trimmed, ">", false, 2, (Object) null)) {
                        out.append(stripInline(StringsKt.trimStart((CharSequence) StringsKt.removePrefix(trimmed, (CharSequence) ">")).toString())).append('\n');
                        i++;
                    } else {
                        MatchResult ul = Regex.find$default(new Regex("^([-*+])\\s+(.*)$"), trimmed, 0, 2, null);
                        if (ul != null) {
                            out.append("• ").append(stripInline(ul.getGroupValues().get(2))).append('\n');
                            i++;
                        } else {
                            MatchResult ol = Regex.find$default(new Regex("^(\\d+)\\.\\s+(.*)$"), trimmed, 0, 2, null);
                            if (ol != null) {
                                out.append(ol.getGroupValues().get(1)).append(". ").append(stripInline(ol.getGroupValues().get(2))).append('\n');
                                i++;
                            } else if (new Regex("^(-{3,}|\\*{3,}|_{3,})$").matches(trimmed)) {
                                out.append('\n');
                                i++;
                            } else if (new Regex("^\\|?\\s*:?-{3,}.*$").matches(trimmed) && StringsKt.contains$default((CharSequence) trimmed, Soundex.SILENT_MARKER, false, 2, (Object) null)) {
                                i++;
                            } else {
                                out.append(stripInline(line)).append('\n');
                                i++;
                            }
                        }
                    }
                }
            } else {
                String line2 = out.toString();
                Intrinsics.checkNotNullExpressionValue(line2, "toString(...)");
                return StringsKt.trimEnd(line2, '\n');
            }
        }
    }

    public final String markdownToHtml(String markdown) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        StringBuilder sb = new StringBuilder();
        sb.append("<html><body>");
        List<String> listLines = StringsKt.lines(markdown);
        int i = 0;
        boolean inFence = false;
        String fenceLang = null;
        StringBuilder fenceBuf = new StringBuilder();
        Ref.ObjectRef listType = new Ref.ObjectRef();
        while (true) {
            if (i >= listLines.size()) {
                break;
            }
            String line = listLines.get(i);
            String trimmed = StringsKt.trimStart((CharSequence) line).toString();
            listLines = listLines;
            String str = null;
            MatchResult fenceMatch = Regex.find$default(new Regex("^(```|~~~)(.*)$"), trimmed, 0, 2, null);
            if (fenceMatch != null) {
                if (!inFence) {
                    markdownToHtml$closeList(listType, sb);
                    inFence = true;
                    String string = StringsKt.trim((CharSequence) fenceMatch.getGroupValues().get(2)).toString();
                    if (!(string.length() == 0)) {
                        str = string;
                    }
                    String fenceLang2 = str;
                    StringsKt.clear(fenceBuf);
                    fenceLang = fenceLang2;
                } else {
                    sb.append("<pre><code");
                    if (fenceLang != null) {
                        String it = fenceLang;
                        sb.append(" class=\"language-").append(INSTANCE.escapeHtml(it)).append("\"");
                    }
                    StringBuilder sbAppend = sb.append(">");
                    String string2 = fenceBuf.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    sbAppend.append(escapeHtml(StringsKt.trimEnd(string2, '\n'))).append("</code></pre>");
                    StringsKt.clear(fenceBuf);
                    inFence = false;
                }
                i++;
            } else if (inFence) {
                fenceBuf.append(line).append('\n');
                i++;
            } else {
                if (trimmed.length() == 0) {
                    markdownToHtml$closeList(listType, sb);
                    i++;
                } else {
                    MatchResult heading = Regex.find$default(new Regex("^(#{1,6})\\s+(.*)$"), trimmed, 0, 2, null);
                    if (heading == null) {
                        if (StringsKt.startsWith$default(trimmed, ">", false, 2, (Object) null)) {
                            markdownToHtml$closeList(listType, sb);
                            sb.append("<blockquote>").append(inlineToHtml(StringsKt.trimStart((CharSequence) StringsKt.removePrefix(trimmed, (CharSequence) ">")).toString())).append("</blockquote>");
                            i++;
                        } else if (new Regex("^(-{3,}|\\*{3,}|_{3,})$").matches(trimmed)) {
                            markdownToHtml$closeList(listType, sb);
                            sb.append("<hr/>");
                            i++;
                        } else {
                            MatchResult ul = Regex.find$default(new Regex("^([-*+])\\s+(.*)$"), trimmed, 0, 2, null);
                            if (ul != null) {
                                if (!Intrinsics.areEqual(listType.element, "ul")) {
                                    markdownToHtml$closeList(listType, sb);
                                    sb.append("<ul>");
                                    listType.element = "ul";
                                }
                                sb.append("<li>").append(inlineToHtml(ul.getGroupValues().get(2))).append("</li>");
                                i++;
                            } else {
                                String fenceLang3 = fenceLang;
                                MatchResult ol = Regex.find$default(new Regex("^(\\d+)\\.\\s+(.*)$"), trimmed, 0, 2, null);
                                if (ol != null) {
                                    if (!Intrinsics.areEqual(listType.element, "ol")) {
                                        markdownToHtml$closeList(listType, sb);
                                        sb.append("<ol>");
                                        listType.element = "ol";
                                    }
                                    sb.append("<li>").append(inlineToHtml(ol.getGroupValues().get(2))).append("</li>");
                                    i++;
                                    fenceLang = fenceLang3;
                                } else {
                                    markdownToHtml$closeList(listType, sb);
                                    sb.append("<p>").append(inlineToHtml(line)).append("</p>");
                                    i++;
                                    fenceLang = fenceLang3;
                                }
                            }
                        }
                    } else {
                        markdownToHtml$closeList(listType, sb);
                        int level = heading.getGroupValues().get(1).length();
                        sb.append("<h").append(level).append(">").append(inlineToHtml(heading.getGroupValues().get(2))).append("</h").append(level).append(">");
                        i++;
                    }
                }
            }
        }
        markdownToHtml$closeList(listType, sb);
        if (inFence) {
            if (fenceBuf.length() > 0) {
                StringBuilder sbAppend2 = sb.append("<pre><code>");
                String string3 = fenceBuf.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                sbAppend2.append(escapeHtml(StringsKt.trimEnd(string3, '\n'))).append("</code></pre>");
            }
        }
        sb.append("</body></html>");
        String string4 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        return string4;
    }

    private static final void markdownToHtml$closeList(Ref.ObjectRef<String> objectRef, StringBuilder sb) {
        if (objectRef.element != null) {
            sb.append("</" + ((Object) objectRef.element) + ">");
            objectRef.element = null;
        }
    }

    private final String stripInline(String s) {
        String t = InlineHtmlTags.INSTANCE.toPlain(s);
        return new Regex("~~(.+?)~~").replace(new Regex("(?<!_)_(?!_)([^_\\n]+)_").replace(new Regex("(?<!\\*)\\*(?!\\*)([^*\\n]+)\\*").replace(new Regex("__(.+?)__").replace(new Regex("\\*\\*(.+?)\\*\\*").replace(new Regex("___(.+?)___").replace(new Regex("\\*\\*\\*(.+?)\\*\\*\\*").replace(new Regex("`([^`]+)`").replace(new Regex("\\[([^\\]]+)\\]\\(([^)]+)\\)").replace(new Regex("!\\[([^\\]]*)\\]\\([^)]*\\)").replace(t, "$1"), "$1"), "$1"), "$1"), "$1"), "$1"), "$1"), "$1"), "$1"), "$1");
    }

    private final String inlineToHtml(String s) {
        final String codePlaceholder = "\u0000CODE\u0000";
        final List codes = new ArrayList();
        String work = new Regex("`([^`]+)`").replace(s, new Function1() { // from class: com.openminis.app.ui.chat.MarkdownClipboard$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MarkdownClipboard.inlineToHtml$lambda$2(codes, codePlaceholder, (MatchResult) obj);
            }
        });
        final List htmlTags = new ArrayList();
        String work2 = new Regex("\u0000CODE\u0000(\\d+)\u0000CODE\u0000").replace(new Regex("~~(.+?)~~").replace(new Regex("(?<!_)_(?!_)([^_\\n]+)_").replace(new Regex("(?<!\\*)\\*(?!\\*)([^*\\n]+)\\*").replace(new Regex("__(.+?)__").replace(new Regex("\\*\\*(.+?)\\*\\*").replace(new Regex("___(.+?)___").replace(new Regex("\\*\\*\\*(.+?)\\*\\*\\*").replace(new Regex("\\[([^\\]]+)\\]\\(([^)]+)\\)").replace(new Regex("!\\[([^\\]]*)\\]\\(([^)]+)\\)").replace(escapeHtml(InlineHtmlTags.INSTANCE.protectForHtml(work, htmlTags, HTML_TAG_MARK)), new Function1() { // from class: com.openminis.app.ui.chat.MarkdownClipboard$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MarkdownClipboard.inlineToHtml$lambda$3((MatchResult) obj);
            }
        }), new Function1() { // from class: com.openminis.app.ui.chat.MarkdownClipboard$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MarkdownClipboard.inlineToHtml$lambda$4((MatchResult) obj);
            }
        }), "<strong><em>$1</em></strong>"), "<strong><em>$1</em></strong>"), "<strong>$1</strong>"), "<strong>$1</strong>"), "<em>$1</em>"), "<em>$1</em>"), "<del>$1</del>"), new Function1() { // from class: com.openminis.app.ui.chat.MarkdownClipboard$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MarkdownClipboard.inlineToHtml$lambda$5(codes, (MatchResult) obj);
            }
        });
        if (!htmlTags.isEmpty()) {
            return new Regex("\ue000(\\d+)\ue000").replace(work2, new Function1() { // from class: com.openminis.app.ui.chat.MarkdownClipboard$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MarkdownClipboard.inlineToHtml$lambda$6(htmlTags, (MatchResult) obj);
                }
            });
        }
        return work2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence inlineToHtml$lambda$2(List $codes, String $codePlaceholder, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        $codes.add(m.getGroupValues().get(1));
        return $codePlaceholder + ($codes.size() - 1) + $codePlaceholder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence inlineToHtml$lambda$3(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return "<img alt=\"" + ((Object) m.getGroupValues().get(1)) + "\" src=\"" + ((Object) m.getGroupValues().get(2)) + "\"/>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence inlineToHtml$lambda$4(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return "<a href=\"" + ((Object) m.getGroupValues().get(2)) + "\">" + ((Object) m.getGroupValues().get(1)) + "</a>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence inlineToHtml$lambda$5(List $codes, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return "<code>" + INSTANCE.escapeHtml((String) $codes.get(Integer.parseInt(m.getGroupValues().get(1)))) + "</code>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence inlineToHtml$lambda$6(List $htmlTags, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return (CharSequence) $htmlTags.get(Integer.parseInt(m.getGroupValues().get(1)));
    }

    private final String escapeHtml(String s) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(s, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null);
    }
}
