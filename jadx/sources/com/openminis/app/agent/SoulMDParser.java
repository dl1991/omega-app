package com.openminis.app.agent;

import androidx.autofill.HintConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SoulStore.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/openminis/app/agent/SoulMDParser;", "", "<init>", "()V", "parse", "Lcom/openminis/app/agent/SoulFile;", "source", "", "serialize", "file", "escape", "s", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SoulMDParser {
    public static final int $stable = 0;
    public static final SoulMDParser INSTANCE = new SoulMDParser();

    private SoulMDParser() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v38 */
    public final SoulFile parse(String source) {
        String strSubstring;
        String strSubstring2;
        int closeIdx;
        int absCloseIdx;
        List lines;
        List frontmatter;
        boolean z;
        List lines2;
        Intrinsics.checkNotNullParameter(source, "source");
        int index$iv = 0;
        int length = source.length();
        while (true) {
            strSubstring = "";
            if (index$iv >= length) {
                strSubstring2 = "";
                break;
            }
            char it = source.charAt(index$iv);
            if (((it == '\n' || it == '\r') ? (char) 1 : (char) 0) == 0) {
                strSubstring2 = source.substring(index$iv);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                break;
            }
            index$iv++;
        }
        String trimmedLeading = strSubstring2;
        if (!StringsKt.startsWith$default(trimmedLeading, "---", false, 2, (Object) null)) {
            return new SoulFile(SoulMetadata.INSTANCE.getDEFAULT(), source);
        }
        List lines3 = StringsKt.split$default((CharSequence) trimmedLeading, new String[]{StringUtils.LF}, false, 0, 6, (Object) null);
        String str = (String) CollectionsKt.firstOrNull(lines3);
        if (!Intrinsics.areEqual(str != null ? StringsKt.trim((CharSequence) str).toString() : null, "---")) {
            return new SoulFile(SoulMetadata.INSTANCE.getDEFAULT(), source);
        }
        List $this$indexOfFirst$iv = CollectionsKt.drop(lines3, 1);
        int index$iv2 = 0;
        Iterator it2 = $this$indexOfFirst$iv.iterator();
        while (true) {
            if (!it2.hasNext()) {
                index$iv2 = -1;
                break;
            }
            Object item$iv = it2.next();
            if (Intrinsics.areEqual(StringsKt.trim((CharSequence) item$iv).toString(), "---")) {
                break;
            }
            index$iv2++;
        }
        int closeIdx2 = index$iv2;
        if (closeIdx2 < 0) {
            return new SoulFile(SoulMetadata.INSTANCE.getDEFAULT(), source);
        }
        int absCloseIdx2 = closeIdx2 + 1;
        List<String> frontmatter2 = lines3.subList(1, absCloseIdx2);
        List bodyLines = absCloseIdx2 + 1 <= lines3.size() ? lines3.subList(absCloseIdx2 + 1, lines3.size()) : CollectionsKt.emptyList();
        String $this$dropWhile$iv = CollectionsKt.joinToString$default(bodyLines, StringUtils.LF, null, null, 0, null, null, 62, null);
        int length2 = $this$dropWhile$iv.length();
        for (int index$iv3 = 0; index$iv3 < length2; index$iv3++) {
            char it3 = $this$dropWhile$iv.charAt(index$iv3);
            if (((it3 == '\n' || it3 == '\r') ? (char) 1 : (char) 0) == 0) {
                strSubstring = $this$dropWhile$iv.substring(index$iv3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                break;
            }
        }
        String body = strSubstring;
        String name = SoulMetadata.INSTANCE.getDEFAULT().getName();
        String emoji = SoulMetadata.INSTANCE.getDEFAULT().getEmoji();
        String icon = SoulMetadata.INSTANCE.getDEFAULT().getIcon();
        String style = SoulMetadata.INSTANCE.getDEFAULT().getStyle();
        String lang = SoulMetadata.INSTANCE.getDEFAULT().getLang();
        for (String raw : frontmatter2) {
            String line = StringsKt.trim((CharSequence) raw).toString();
            trimmedLeading = trimmedLeading;
            int colon = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
            if (colon > 0) {
                closeIdx = closeIdx2;
                absCloseIdx = absCloseIdx2;
                String strSubstring3 = line.substring(0, colon);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                String key = StringsKt.trim((CharSequence) strSubstring3).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(key, "toLowerCase(...)");
                String strSubstring4 = line.substring(colon + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                String value = StringsKt.trim((CharSequence) strSubstring4).toString();
                if (value.length() >= 2) {
                    lines = lines3;
                    frontmatter = frontmatter2;
                    lines2 = null;
                    if (StringsKt.startsWith$default(value, "\"", false, 2, (Object) null) && StringsKt.endsWith$default(value, "\"", false, 2, (Object) null)) {
                        z = true;
                        String strSubstring5 = value.substring(1, value.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                        value = strSubstring5;
                    } else {
                        z = true;
                    }
                } else {
                    lines = lines3;
                    frontmatter = frontmatter2;
                    z = true;
                    lines2 = null;
                }
                switch (key.hashCode()) {
                    case 3226745:
                        if (key.equals("icon")) {
                            icon = value;
                            frontmatter2 = frontmatter;
                            lines3 = lines;
                            closeIdx2 = closeIdx;
                            absCloseIdx2 = absCloseIdx;
                        }
                        break;
                    case 3314158:
                        if (key.equals("lang")) {
                            if ((value.length() > 0 ? z : lines2) != 0) {
                                lang = value;
                                frontmatter2 = frontmatter;
                                lines3 = lines;
                                closeIdx2 = closeIdx;
                                absCloseIdx2 = absCloseIdx;
                            }
                        }
                        break;
                    case 3373707:
                        if (key.equals(HintConstants.AUTOFILL_HINT_NAME)) {
                            if ((value.length() > 0 ? z : lines2) != 0) {
                                name = value;
                                frontmatter2 = frontmatter;
                                lines3 = lines;
                                closeIdx2 = closeIdx;
                                absCloseIdx2 = absCloseIdx;
                            }
                        }
                        break;
                    case 96632902:
                        if (key.equals("emoji")) {
                            if ((value.length() > 0 ? z : lines2) != 0) {
                                emoji = value;
                                frontmatter2 = frontmatter;
                                lines3 = lines;
                                closeIdx2 = closeIdx;
                                absCloseIdx2 = absCloseIdx;
                            }
                        }
                        break;
                    case 109780401:
                        if (key.equals("style")) {
                            style = value;
                            frontmatter2 = frontmatter;
                            lines3 = lines;
                            closeIdx2 = closeIdx;
                            absCloseIdx2 = absCloseIdx;
                        }
                        break;
                    default:
                        break;
                }
            } else {
                closeIdx = closeIdx2;
                absCloseIdx = absCloseIdx2;
                lines = lines3;
                frontmatter = frontmatter2;
            }
            frontmatter2 = frontmatter;
            lines3 = lines;
            closeIdx2 = closeIdx;
            absCloseIdx2 = absCloseIdx;
        }
        return new SoulFile(new SoulMetadata(name, emoji, icon, style, lang), body);
    }

    public final String serialize(SoulFile file) {
        Intrinsics.checkNotNullParameter(file, "file");
        StringBuilder sb = new StringBuilder();
        sb.append("---\n");
        sb.append("name: \"").append(escape(file.getMetadata().getName())).append("\"\n");
        if (file.getMetadata().getIcon().length() > 0) {
            sb.append("icon: \"").append(escape(file.getMetadata().getIcon())).append("\"\n");
        }
        sb.append("style: \"").append(escape(file.getMetadata().getStyle())).append("\"\n");
        sb.append("lang: \"").append(escape(file.getMetadata().getLang())).append("\"\n");
        sb.append("---\n\n");
        sb.append(file.getBody());
        if (!StringsKt.endsWith$default((CharSequence) sb, (CharSequence) StringUtils.LF, false, 2, (Object) null)) {
            sb.append(StringUtils.LF);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String escape(String s) {
        return StringsKt.replace$default(StringsKt.replace$default(s, "\\", "\\\\", false, 4, (Object) null), "\"", "\\\"", false, 4, (Object) null);
    }
}
