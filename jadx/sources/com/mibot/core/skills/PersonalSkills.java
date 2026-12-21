package com.mibot.core.skills;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PersonalSkills.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cJ\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H&J(\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000eH&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0011H&J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H&J\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0007H&J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/skills/PersonalSkills;", "", "list", "", "Lcom/mibot/core/skills/PersonalSkill;", "get", HintConstants.AUTOFILL_HINT_NAME, "", "put", "", "s", "remove", "update", "transform", "Lkotlin/Function1;", "pending", "drafts", "", "putPending", "id", "approve", "editedMarkdown", "reject", "revisions", "Lcom/mibot/core/skills/SkillRevision;", "restore", "", "revision", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PersonalSkills {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    PersonalSkill approve(String id, String editedMarkdown);

    Map<String, PersonalSkill> drafts();

    PersonalSkill get(String name);

    List<PersonalSkill> list();

    List<PersonalSkill> pending();

    void put(PersonalSkill s);

    void putPending(String id, PersonalSkill s);

    void reject(String id);

    void remove(String name);

    boolean restore(String revision);

    List<SkillRevision> revisions(String name);

    PersonalSkill update(String name, Function1<? super PersonalSkill, PersonalSkill> transform);

    /* JADX INFO: compiled from: PersonalSkills.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ PersonalSkill approve$default(PersonalSkills personalSkills, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: approve");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return personalSkills.approve(str, str2);
        }

        public static List<SkillRevision> revisions(PersonalSkills $this, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return CollectionsKt.emptyList();
        }

        public static boolean restore(PersonalSkills $this, String revision) {
            Intrinsics.checkNotNullParameter(revision, "revision");
            return false;
        }
    }

    /* JADX INFO: compiled from: PersonalSkills.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u001e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/skills/PersonalSkills$Companion;", "", "<init>", "()V", "version", "", "markdown", "fingerprint", "NAME", "Lkotlin/text/Regex;", "getNAME", "()Lkotlin/text/Regex;", "withName", HintConstants.AUTOFILL_HINT_NAME, "withField", "key", "value", "withoutField", "isField", "", "line", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Regex NAME = new Regex("[a-z0-9]+(?:-[a-z0-9]+)*");

        private Companion() {
        }

        public final String version(String markdown) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            return StringsKt.take(fingerprint(markdown), 12);
        }

        public final String fingerprint(String markdown) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bytes = markdown.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.skills.PersonalSkills$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PersonalSkills.Companion.fingerprint$lambda$0(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence fingerprint$lambda$0(byte it) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final Regex getNAME() {
            return NAME;
        }

        public final String withName(String markdown, String name) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(name, "name");
            return withField(markdown, HintConstants.AUTOFILL_HINT_NAME, name);
        }

        public final String withField(String markdown, String key, String value) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            List lines = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) StringsKt.replace$default(markdown, "\r\n", StringUtils.LF, false, 4, (Object) null), new String[]{StringUtils.LF}, false, 0, 6, (Object) null));
            String str = (String) CollectionsKt.firstOrNull(lines);
            Object obj = null;
            if (!Intrinsics.areEqual(str != null ? StringsKt.trimEnd((CharSequence) str).toString() : null, "---")) {
                return markdown;
            }
            Iterable $this$firstOrNull$iv = RangesKt.until(1, lines.size());
            for (Object element$iv : $this$firstOrNull$iv) {
                int it = ((Number) element$iv).intValue();
                if (Intrinsics.areEqual(StringsKt.trimEnd((CharSequence) lines.get(it)).toString(), "---")) {
                    obj = element$iv;
                    break;
                }
            }
            Integer num = (Integer) obj;
            if (num == null) {
                return markdown;
            }
            int end = num.intValue();
            Iterable $this$filter$iv = RangesKt.until(1, end);
            Collection destination$iv$iv = new ArrayList();
            for (Integer num2 : $this$filter$iv) {
                int it2 = num2.intValue();
                Iterable $this$filter$iv2 = $this$filter$iv;
                if ($$INSTANCE.isField((String) lines.get(it2), key)) {
                    destination$iv$iv.add(num2);
                }
                $this$filter$iv = $this$filter$iv2;
            }
            List matches = (List) destination$iv$iv;
            if (matches.isEmpty()) {
                lines.add(end, key + ": " + value);
            } else {
                lines.set(((Number) CollectionsKt.first(matches)).intValue(), key + ": " + value);
                Iterable $this$forEach$iv = CollectionsKt.asReversed(CollectionsKt.drop(matches, 1));
                Iterator it3 = $this$forEach$iv.iterator();
                while (it3.hasNext()) {
                    int p0 = ((Number) it3.next()).intValue();
                    lines.remove(p0);
                }
            }
            return CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null);
        }

        public final String withoutField(String markdown, String key) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(key, "key");
            List lines = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) StringsKt.replace$default(markdown, "\r\n", StringUtils.LF, false, 4, (Object) null), new String[]{StringUtils.LF}, false, 0, 6, (Object) null));
            String str = (String) CollectionsKt.firstOrNull(lines);
            Object obj = null;
            if (!Intrinsics.areEqual(str != null ? StringsKt.trimEnd((CharSequence) str).toString() : null, "---")) {
                return markdown;
            }
            Iterable $this$firstOrNull$iv = RangesKt.until(1, lines.size());
            for (Object element$iv : $this$firstOrNull$iv) {
                int it = ((Number) element$iv).intValue();
                if (Intrinsics.areEqual(StringsKt.trimEnd((CharSequence) lines.get(it)).toString(), "---")) {
                    obj = element$iv;
                    break;
                }
            }
            Integer num = (Integer) obj;
            if (num == null) {
                return markdown;
            }
            int end = num.intValue();
            Iterable $this$filter$iv = RangesKt.until(1, end);
            Collection destination$iv$iv = new ArrayList();
            for (Integer num2 : $this$filter$iv) {
                int it2 = num2.intValue();
                if ($$INSTANCE.isField((String) lines.get(it2), key)) {
                    destination$iv$iv.add(num2);
                }
            }
            List matches = (List) destination$iv$iv;
            if (matches.isEmpty()) {
                return markdown;
            }
            Iterable $this$forEach$iv = CollectionsKt.asReversed(matches);
            Iterator it3 = $this$forEach$iv.iterator();
            while (it3.hasNext()) {
                int p0 = ((Number) it3.next()).intValue();
                lines.remove(p0);
            }
            return CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null);
        }

        private final boolean isField(String line, String key) {
            int colon = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
            if (colon > 0) {
                String strSubstring = line.substring(0, colon);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return Intrinsics.areEqual(StringsKt.trim((CharSequence) strSubstring).toString(), key);
            }
            return false;
        }
    }
}
