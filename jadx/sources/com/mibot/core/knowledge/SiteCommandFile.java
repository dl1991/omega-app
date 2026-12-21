package com.mibot.core.knowledge;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.script.JsSource;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SiteCommands.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mibot/core/knowledge/SiteCommandFile;", "", "<init>", "()V", "MARK", "", "DESCRIPTION_LIMIT", "", "BODY_LIMIT", "NAME", "Lkotlin/text/Regex;", "getNAME", "()Lkotlin/text/Regex;", "TYPES", "", "getTYPES", "()Ljava/util/List;", "ARG", "isCommand", "", "text", "clean", "parse", "Lcom/mibot/core/knowledge/SiteCommandFile$Parsed;", "file", "checkArgs", "decl", "Lcom/mibot/core/knowledge/SiteCommandDecl;", "args", "Lkotlinx/serialization/json/JsonObject;", "line", "d", "Parsed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteCommandFile {
    public static final int BODY_LIMIT = 8000;
    public static final int DESCRIPTION_LIMIT = 120;
    public static final String MARK = "/* mika-command";
    public static final SiteCommandFile INSTANCE = new SiteCommandFile();
    private static final Regex NAME = new Regex("[a-z][a-z0-9_]{0,39}");
    private static final List<String> TYPES = CollectionsKt.listOf((Object[]) new String[]{"string", "integer", "number", "boolean"});
    private static final Regex ARG = new Regex("^([a-z][A-Za-z0-9_]{0,39})\\s+(string|integer|number|boolean)(\\s+required)?(?:\\s+-\\s+(.+))?$");

    private SiteCommandFile() {
    }

    public final Regex getNAME() {
        return NAME;
    }

    public final List<String> getTYPES() {
        return TYPES;
    }

    public final boolean isCommand(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return StringsKt.startsWith$default(clean(text), MARK, false, 2, (Object) null);
    }

    /* JADX INFO: compiled from: SiteCommands.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/knowledge/SiteCommandFile$Parsed;", "", "decl", "Lcom/mibot/core/knowledge/SiteCommandDecl;", ChatSearchUnits.BODY, "", "errors", "", "<init>", "(Lcom/mibot/core/knowledge/SiteCommandDecl;Ljava/lang/String;Ljava/util/List;)V", "getDecl", "()Lcom/mibot/core/knowledge/SiteCommandDecl;", "getBody", "()Ljava/lang/String;", "getErrors", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Parsed {
        private final String body;
        private final SiteCommandDecl decl;
        private final List<String> errors;

        public Parsed(SiteCommandDecl decl, String body, List<String> errors) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.decl = decl;
            this.body = body;
            this.errors = errors;
        }

        public final String getBody() {
            return this.body;
        }

        public final SiteCommandDecl getDecl() {
            return this.decl;
        }

        public final List<String> getErrors() {
            return this.errors;
        }
    }

    private final String clean(String text) {
        return StringsKt.trimStart((CharSequence) StringsKt.replace$default(StringsKt.removePrefix(text, (CharSequence) "\ufeff"), "\r\n", StringUtils.LF, false, 4, (Object) null)).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    public final Parsed parse(String file, String text) {
        boolean z;
        SiteCommandDecl siteCommandDecl;
        Object answer$iv$iv$iv;
        String str;
        String t;
        int end;
        Iterator<String> it;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(text, "text");
        String t2 = clean(text);
        String key = null;
        if (!StringsKt.startsWith$default(t2, MARK, false, 2, (Object) null)) {
            return new Parsed(null, "", CollectionsKt.listOf("头部要以 `/* mika-command` 开头"));
        }
        int end2 = StringsKt.indexOf$default((CharSequence) t2, "*/", 0, false, 6, (Object) null);
        if (end2 < 0) {
            return new Parsed(null, "", CollectionsKt.listOf("头部没有用 */ 结束"));
        }
        String strSubstring = t2.substring(end2 + 2);
        String str2 = "substring(...)";
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String body = StringsKt.trim((CharSequence) strSubstring).toString();
        List errors = new ArrayList();
        String description = null;
        List args = new ArrayList();
        String strSubstring2 = t2.substring(15, end2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        Iterator<String> it2 = StringsKt.lines(strSubstring2).iterator();
        String returns = null;
        String name = null;
        while (it2.hasNext()) {
            String raw = it2.next();
            String line = StringsKt.trim((CharSequence) raw).toString();
            if ((line.length() == 0 ? 1 : key) == 0) {
                int i = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
                if (i > 0) {
                    String strSubstring3 = line.substring(i + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, str2);
                    String value = StringsKt.trim((CharSequence) strSubstring3).toString();
                    String strSubstring4 = line.substring(0, i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, str2);
                    String key2 = StringsKt.trim((CharSequence) strSubstring4).toString();
                    switch (key2.hashCode()) {
                        case -1724546052:
                            str = str2;
                            t = t2;
                            end = end2;
                            it = it2;
                            if (key2.equals("description")) {
                                description = value;
                                str2 = str;
                                t2 = t;
                                end2 = end;
                                it2 = it;
                                key = null;
                            } else {
                                errors.add("头部有不认得的键 " + key2);
                            }
                            break;
                        case 96854:
                            if (key2.equals("arg")) {
                                MatchResult m = ARG.matchEntire(value);
                                if (m != null) {
                                    str = str2;
                                    t = t2;
                                    end = end2;
                                    it = it2;
                                    args.add(new CommandArg(m.getGroupValues().get(1), m.getGroupValues().get(2), m.getGroupValues().get(3).length() > 0, StringsKt.trim((CharSequence) m.getGroupValues().get(4)).toString()));
                                } else {
                                    str = str2;
                                    t = t2;
                                    end = end2;
                                    it = it2;
                                    errors.add("arg 写作「名字 类型 [required] [- 说明]」,类型是 " + CollectionsKt.joinToString$default(TYPES, "/", null, null, 0, null, null, 62, null) + ":" + value);
                                }
                            } else {
                                str = str2;
                                t = t2;
                                end = end2;
                                it = it2;
                                errors.add("头部有不认得的键 " + key2);
                            }
                            break;
                        case 3373707:
                            if (key2.equals(HintConstants.AUTOFILL_HINT_NAME)) {
                                name = value;
                                key = null;
                            } else {
                                str = str2;
                                t = t2;
                                end = end2;
                                it = it2;
                                errors.add("头部有不认得的键 " + key2);
                            }
                            break;
                        case 1098475843:
                            if (key2.equals("returns")) {
                                returns = value;
                                key = null;
                            } else {
                                str = str2;
                                t = t2;
                                end = end2;
                                it = it2;
                                errors.add("头部有不认得的键 " + key2);
                            }
                            break;
                        default:
                            str = str2;
                            t = t2;
                            end = end2;
                            it = it2;
                            errors.add("头部有不认得的键 " + key2);
                            break;
                    }
                } else {
                    errors.add("头部这一行看不懂:" + line);
                    str = str2;
                    t = t2;
                    end = end2;
                    it = it2;
                }
            } else {
                str = str2;
                t = t2;
                end = end2;
                it = it2;
            }
            str2 = str;
            t2 = t;
            end2 = end;
            it2 = it;
            key = null;
        }
        String base = StringsKt.removeSuffix(StringsKt.substringAfterLast$default(file, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), (CharSequence) ".js");
        if (name == null) {
            errors.add("缺少 name");
        } else if (!NAME.matches(name)) {
            errors.add("name 只能用小写字母、数字和下划线,以字母开头,至多 40 个字符");
        } else if (!Intrinsics.areEqual(name, base)) {
            errors.add("name(" + name + ")必须与文件名(" + base + ".js)一致");
        }
        String str3 = description;
        if (str3 == null || str3.length() == 0) {
            errors.add("缺少 description");
            z = false;
        } else {
            z = false;
            if (description.codePointCount(0, description.length()) > 120) {
                errors.add("description 超过 120 字");
            }
        }
        String str4 = returns;
        if ((str4 == null || str4.length() == 0) ? true : z) {
            errors.add("缺少 returns");
        }
        List $this$groupBy$iv = args;
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            CommandArg it3 = (CommandArg) element$iv$iv;
            String name2 = it3.getName();
            Object value$iv$iv$iv = destination$iv$iv.get(name2);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(name2, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
            $this$groupBy$iv = $this$groupBy$iv;
        }
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : destination$iv$iv.entrySet()) {
            List it4 = (List) entry$iv.getValue();
            if (it4.size() > 1) {
                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
            }
        }
        LinkedHashMap $this$filterValues$iv = result$iv;
        Iterable $this$forEach$iv = $this$filterValues$iv.keySet();
        for (Object element$iv : $this$forEach$iv) {
            String it5 = (String) element$iv;
            errors.add("arg " + it5 + " 重复");
        }
        if (body.length() == 0) {
            errors.add("脚本正文为空");
        }
        if (body.length() > 8000) {
            errors.add("脚本正文 " + body.length() + " 字,超过 8000");
        }
        if (JsSource.INSTANCE.usesImport(body)) {
            errors.add("脚本正文不能用 import(字符串、注释之外不能出现这个词)");
        }
        if (errors.isEmpty()) {
            Intrinsics.checkNotNull(name);
            Intrinsics.checkNotNull(description);
            Intrinsics.checkNotNull(returns);
            siteCommandDecl = new SiteCommandDecl(name, description, args, returns, file);
        } else {
            siteCommandDecl = null;
        }
        SiteCommandDecl decl = siteCommandDecl;
        return new Parsed(decl, body, errors);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:64:0x016a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0170  */
    /* JADX WARN: Code duplicated, block: B:69:0x0178  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String checkArgs(SiteCommandDecl decl, JsonObject args) {
        Object element$iv;
        boolean fits;
        Intrinsics.checkNotNullParameter(decl, "decl");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterable $this$associateBy$iv = decl.getArgs();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            destination$iv$iv.put(((CommandArg) element$iv$iv).getName(), element$iv$iv);
        }
        Iterable $this$firstOrNull$iv = args.keySet();
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (destination$iv$iv.containsKey((String) element$iv));
        String it2 = (String) element$iv;
        if (it2 != null) {
            String name = decl.getName();
            String strJoinToString$default = CollectionsKt.joinToString$default(decl.getArgs(), null, null, null, 0, null, new Function1() { // from class: com.mibot.core.knowledge.SiteCommandFile$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SiteCommandFile.checkArgs$lambda$9$lambda$7((CommandArg) obj);
                }
            }, 31, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = "no arguments";
            }
            return "'" + it2 + "' is not an argument of " + name + "; it takes " + ((Object) strJoinToString$default);
        }
        for (CommandArg a : decl.getArgs()) {
            JsonElement v = (JsonElement) args.get((Object) a.getName());
            if (v == null || (v instanceof JsonNull)) {
                if (a.getRequired()) {
                    return decl.getName() + " needs '" + a.getName() + "' (" + a.getType() + ")";
                }
            } else {
                JsonPrimitive p = v instanceof JsonPrimitive ? (JsonPrimitive) v : null;
                if (p == null) {
                    return "'" + a.getName() + "' must be a " + a.getType();
                }
                String type = a.getType();
                switch (type.hashCode()) {
                    case -891985903:
                        if (type.equals("string")) {
                            fits = p.getIsString();
                        } else if (p.getIsString() && JsonElementKt.getDoubleOrNull(p) != null) {
                            fits = true;
                        } else {
                            fits = false;
                        }
                        break;
                    case 64711720:
                        if (type.equals("boolean")) {
                            if (p.getIsString() || JsonElementKt.getBooleanOrNull(p) == null) {
                                fits = false;
                            } else {
                                fits = true;
                            }
                        } else if (p.getIsString()) {
                            fits = false;
                        } else {
                            fits = false;
                        }
                        break;
                    case 1958052158:
                        if (type.equals("integer")) {
                            if (p.getIsString() || JsonElementKt.getLongOrNull(p) == null) {
                                fits = false;
                            } else {
                                fits = true;
                            }
                        } else if (p.getIsString()) {
                            fits = false;
                        } else {
                            fits = false;
                        }
                        break;
                    default:
                        if (p.getIsString()) {
                            fits = false;
                        } else {
                            fits = false;
                        }
                        break;
                }
                if (!fits) {
                    return "'" + a.getName() + "' must be a " + a.getType();
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence checkArgs$lambda$9$lambda$7(CommandArg a) {
        Intrinsics.checkNotNullParameter(a, "a");
        return a.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence line$lambda$10(CommandArg it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName() + (it.getRequired() ? "" : "?") + ": " + it.getType();
    }

    public final String line(SiteCommandDecl d) {
        Intrinsics.checkNotNullParameter(d, "d");
        String sig = CollectionsKt.joinToString$default(d.getArgs(), ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.mibot.core.knowledge.SiteCommandFile$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SiteCommandFile.line$lambda$10((CommandArg) obj);
            }
        }, 30, null);
        Iterable $this$filter$iv = d.getArgs();
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            CommandArg it2 = (CommandArg) element$iv$iv;
            if (it2.getDescription().length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String notes = CollectionsKt.joinToString$default((List) destination$iv$iv, ReadableCore.clauseSeparatorKey, null, null, 0, null, new Function1() { // from class: com.mibot.core.knowledge.SiteCommandFile$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SiteCommandFile.line$lambda$12((CommandArg) obj);
            }
        }, 30, null);
        return "- " + d.getName() + "(" + sig + "): " + d.getDescription() + ". Returns " + d.getReturns() + (notes.length() == 0 ? "" : ". Arguments: " + notes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence line$lambda$12(CommandArg it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName() + StringUtils.SPACE + it.getDescription();
    }
}
