package com.openminis.app.config.readable;

import com.mibot.cap.web.WebScreen;
import com.openminis.app.config.ConfigAccess;
import com.openminis.app.config.ConfigCollection;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRegistry;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.logging.AppLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfigReadableRenderer.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 J0\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020'2\u0006\u0010!\u001a\u00020'H\u0002J\u001e\u0010(\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020&2\u0006\u0010!\u001a\u00020&J\u001e\u0010)\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020'2\u0006\u0010!\u001a\u00020'J\u000e\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020'J\u0018\u0010,\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020$2\u0006\u0010+\u001a\u00020'J\u0010\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020\u0005H\u0002J\u0010\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u000201H\u0002JT\u00102\u001a\u0004\u0018\u00010\u001a2\u0006\u0010%\u001a\u00020&2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00192\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00192\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00052\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020&0\nJ(\u00107\u001a\u00020&2\f\u00108\u001a\b\u0012\u0004\u0012\u0002090\u00192\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020&0\nJ\u0018\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00192\u0006\u0010+\u001a\u00020'H\u0002J\u0012\u0010;\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020'H\u0002J\u0016\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020 J\u0016\u0010@\u001a\u00020\u00172\u0006\u0010=\u001a\u00020>2\u0006\u0010A\u001a\u00020\u0005J\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00192\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0019J\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00192\u0006\u0010.\u001a\u00020EH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R.\u0010\b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000e¨\u0006F"}, d2 = {"Lcom/openminis/app/config/readable/ConfigReadableRenderer;", "", "<init>", "()V", "TAG", "", "primaryFirstKey", "plainFirstKey", "localizerFactory", "Lkotlin/Function0;", "Lkotlin/Function1;", "getLocalizerFactory", "()Lkotlin/jvm/functions/Function0;", "setLocalizerFactory", "(Lkotlin/jvm/functions/Function0;)V", "currentLanguage", "getCurrentLanguage", "setCurrentLanguage", "currentLocale", "Ljava/util/Locale;", "getCurrentLocale", "setCurrentLocale", "summary", "Lcom/openminis/app/config/readable/ReadableSummary;", "lines", "", "Lcom/openminis/app/config/readable/ReadableLine;", "subject", "forFieldWrite", "field", "Lcom/openminis/app/config/ConfigField;", "old", "Lcom/openminis/app/config/readable/RedactedConfigValue;", "new", "sentences", "f", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "phrase", "Lcom/openminis/app/config/readable/ReadableArg;", "Lcom/openminis/app/config/ConfigValue;", "changeLine", "genericLine", "genericPhrase", "v", "phraseFor", "imagePhrase", "s", "byteCount", "n", "", "listLine", "ordered", "", "firstKey", "name", "nameList", "items", "Lcom/openminis/app/config/readable/ReadableCore$ListItem;", "strings", "stringOrEmpty", "forCollectionAdd", "c", "Lcom/openminis/app/config/ConfigCollection;", "payload", "forCollectionRemove", "childId", "validateRegistry", "fields", "enumCases", "Lcom/openminis/app/config/ConfigSchema;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigReadableRenderer {
    private static final String TAG = "ConfigReadable";
    public static final String plainFirstKey = "first is now %@";
    public static final String primaryFirstKey = "primary is now %@";
    public static final ConfigReadableRenderer INSTANCE = new ConfigReadableRenderer();
    private static volatile Function0<? extends Function1<? super String, String>> localizerFactory = new Function0() { // from class: com.openminis.app.config.readable.ConfigReadableRenderer$$ExternalSyntheticLambda3
        public final Object invoke() {
            return ConfigReadableRenderer.localizerFactory$lambda$0();
        }
    };
    private static volatile Function0<String> currentLanguage = new Function0() { // from class: com.openminis.app.config.readable.ConfigReadableRenderer$$ExternalSyntheticLambda4
        public final Object invoke() {
            return ConfigReadableRenderer.currentLanguage$lambda$1();
        }
    };
    private static volatile Function0<Locale> currentLocale = new Function0() { // from class: com.openminis.app.config.readable.ConfigReadableRenderer$$ExternalSyntheticLambda5
        public final Object invoke() {
            return Locale.getDefault();
        }
    };
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ConfigReadableRenderer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NumberUnit.values().length];
            try {
                iArr[NumberUnit.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[NumberUnit.TOKENS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[NumberUnit.SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[NumberUnit.POINTS.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[NumberUnit.BYTES.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ConfigReadableRenderer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 localizerFactory$lambda$0() {
        return new Function1() { // from class: com.openminis.app.config.readable.ConfigReadableRenderer$localizerFactory$1$1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        };
    }

    public final Function0<Function1<String, String>> getLocalizerFactory() {
        return localizerFactory;
    }

    public final void setLocalizerFactory(Function0<? extends Function1<? super String, String>> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        localizerFactory = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String currentLanguage$lambda$1() {
        return Locale.getDefault().toLanguageTag();
    }

    public final Function0<String> getCurrentLanguage() {
        return currentLanguage;
    }

    public final void setCurrentLanguage(Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        currentLanguage = function0;
    }

    public final Function0<Locale> getCurrentLocale() {
        return currentLocale;
    }

    public final void setCurrentLocale(Function0<Locale> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        currentLocale = function0;
    }

    public final ReadableSummary summary(List<ReadableLine> lines, String subject) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        final Function1 localize = (Function1) localizerFactory.invoke();
        String text = CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.config.readable.ConfigReadableRenderer$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ConfigReadableRenderer.summary$lambda$3(localize, (ReadableLine) obj);
            }
        }, 30, (Object) null);
        return new ReadableSummary(0, (String) currentLanguage.invoke(), text, lines, subject, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence summary$lambda$3(Function1 $localize, ReadableLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ReadableCore.INSTANCE.render(it, (Function1<? super String, String>) $localize);
    }

    public final ReadableSummary forFieldWrite(ConfigField field, RedactedConfigValue old, RedactedConfigValue redactedConfigValue) {
        List<ReadableLine> listListOf;
        Object obj;
        String entity;
        Object obj2;
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(redactedConfigValue, "new");
        ConfigReadable spec = field.getReadable();
        String fieldLabel = spec.getFieldLabel();
        if (fieldLabel == null) {
            fieldLabel = field.getDisplayName();
        }
        String label = fieldLabel;
        ReadableArg phrase = new ReadableArg.Key(label);
        String subject = null;
        Triple split = ConfigRegistry.Companion.splitCollectionPath(field.getPath());
        if (split != null) {
            String base = (String) split.component1();
            String id = (String) split.component2();
            try {
                Result.Companion companion = Result.Companion;
                ConfigReadableRenderer configReadableRenderer = this;
                obj = Result.constructor-impl(ConfigRegistry.Companion.get().collection(base));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            ConfigCollection coll = (ConfigCollection) obj;
            if (coll != null) {
                ConfigReadableRenderer configReadableRenderer2 = INSTANCE;
                try {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(coll.entityLabel(id));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                entity = (String) obj2;
            } else {
                entity = null;
            }
            if (coll != null && entity != null) {
                phrase = new ReadableArg.Line(new ReadableLine(coll.getReadableSubjectFormat(), CollectionsKt.listOf(new ReadableArg[]{new ReadableArg.Text(entity), new ReadableArg.Key(label)})));
                subject = base + ":" + id;
            }
        }
        try {
            listListOf = sentences(spec.getFormatter(), phrase, old.getValue(), redactedConfigValue.getValue());
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "[ConfigReadable] fallback path=" + field.getPath() + " reason=" + t.getMessage());
            listListOf = null;
        }
        if (listListOf == null) {
            listListOf = CollectionsKt.listOf(genericLine(phrase, old.getValue(), redactedConfigValue.getValue()));
        }
        List<ReadableLine> list = listListOf;
        if (spec.isGeneric()) {
            AppLogger.INSTANCE.info(TAG, "[ConfigReadable] generic sentence for " + field.getPath() + " (" + spec.getGenericReason() + ")");
        }
        return summary(list, subject);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<ReadableLine> sentences(final ConfigValueFormatter f, ReadableArg phrase, ConfigValue old, ConfigValue configValue) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(f, ConfigValueFormatter.Generic.INSTANCE)) {
            return null;
        }
        if (Intrinsics.areEqual(f, ConfigValueFormatter.Secret.INSTANCE)) {
            ConfigValue.Str str = configValue instanceof ConfigValue.Str ? (ConfigValue.Str) configValue : null;
            String s = str != null ? str.getValue() : null;
            return (s == null || !StringsKt.startsWith$default(s, "$$", false, 2, (Object) null) || s.length() <= 2) ? CollectionsKt.listOf(new ReadableLine("%@: updated (value hidden)", CollectionsKt.listOf(phrase))) : CollectionsKt.listOf(new ReadableLine("%1$@: now uses the environment variable $%2$@", CollectionsKt.listOf(new ReadableArg[]{phrase, new ReadableArg.Text(StringsKt.drop(s, 2))})));
        }
        if (Intrinsics.areEqual(f, ConfigValueFormatter.LongText.INSTANCE)) {
            String o = stringOrEmpty(old);
            String n = stringOrEmpty(configValue);
            if (o == null || n == null) {
                return null;
            }
            if (Intrinsics.areEqual(o, n)) {
                return CollectionsKt.listOf(new ReadableLine("%@: unchanged", CollectionsKt.listOf(phrase)));
            }
            if (n.length() == 0) {
                return CollectionsKt.listOf(new ReadableLine("%@: cleared", CollectionsKt.listOf(phrase)));
            }
            Pair<Integer, Integer> pairLineDelta = ReadableCore.INSTANCE.lineDelta(o, n);
            int added = ((Number) pairLineDelta.component1()).intValue();
            int removed = ((Number) pairLineDelta.component2()).intValue();
            return CollectionsKt.listOf(new ReadableLine("%1$@: edited (+%2$@ / −%3$@ lines, %4$@ characters now)", CollectionsKt.listOf(new ReadableArg[]{phrase, new ReadableArg.Text(String.valueOf(added)), new ReadableArg.Text(String.valueOf(removed)), new ReadableArg.Text(String.valueOf(n.codePointCount(0, n.length())))})));
        }
        if (f instanceof ConfigValueFormatter.RefList) {
            String firstKey = Intrinsics.areEqual(((ConfigValueFormatter.RefList) f).getKind(), ConfigRefKind.ModelEntry.INSTANCE) ? primaryFirstKey : plainFirstKey;
            ReadableLine it = listLine(phrase, strings(old), strings(configValue), ((ConfigValueFormatter.RefList) f).getOrdered(), firstKey, new Function1() { // from class: com.openminis.app.config.readable.ConfigReadableRenderer$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return ConfigReadableRenderer.sentences$lambda$7(f, (String) obj);
                }
            });
            if (it != null) {
                return CollectionsKt.listOf(it);
            }
            return null;
        }
        if (f instanceof ConfigValueFormatter.StringList) {
            Function1<String, List<String>> splitText = ((ConfigValueFormatter.StringList) f).getSplitText();
            ReadableLine it2 = listLine(phrase, sentences$items(splitText, old), sentences$items(splitText, configValue), ((ConfigValueFormatter.StringList) f).getOrdered(), plainFirstKey, new Function1() { // from class: com.openminis.app.config.readable.ConfigReadableRenderer$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return ConfigReadableRenderer.sentences$lambda$10(f, (String) obj);
                }
            });
            if (it2 != null) {
                return CollectionsKt.listOf(it2);
            }
            return null;
        }
        if (f instanceof ConfigValueFormatter.Sentence) {
            return (List) ((ConfigValueFormatter.Sentence) f).getMake().invoke(old, configValue);
        }
        ReadableArg o2 = phraseFor(f, old);
        ReadableArg n2 = phraseFor(f, configValue);
        if (o2 == null || n2 == null) {
            return null;
        }
        return CollectionsKt.listOf(changeLine(phrase, o2, n2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReadableArg sentences$lambda$7(ConfigValueFormatter $f, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConfigRefResolver.INSTANCE.name(((ConfigValueFormatter.RefList) $f).getKind(), it);
    }

    private static final List<String> sentences$items(Function1<? super String, ? extends List<String>> function1, ConfigValue v) {
        return (function1 == null || !(v instanceof ConfigValue.Str)) ? INSTANCE.strings(v) : (List) function1.invoke(((ConfigValue.Str) v).getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReadableArg sentences$lambda$10(ConfigValueFormatter $f, String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String it = ((ConfigValueFormatter.StringList) $f).getLabels().get(raw);
        return it != null ? new ReadableArg.Key(it) : new ReadableArg.Text(raw);
    }

    public final ReadableLine changeLine(ReadableArg phrase, ReadableArg old, ReadableArg readableArg) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(readableArg, "new");
        if (Intrinsics.areEqual(old, readableArg)) {
            return new ReadableLine("%1$@: %2$@ (unchanged)", CollectionsKt.listOf(new ReadableArg[]{phrase, readableArg}));
        }
        return new ReadableLine("%1$@: %2$@ → %3$@", CollectionsKt.listOf(new ReadableArg[]{phrase, old, readableArg}));
    }

    public final ReadableLine genericLine(ReadableArg phrase, ConfigValue old, ConfigValue configValue) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(configValue, "new");
        return changeLine(phrase, genericPhrase(old), genericPhrase(configValue));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ReadableArg genericPhrase(ConfigValue v) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual(v, ConfigValue.Null.INSTANCE)) {
            return new ReadableArg.Key("(none)");
        }
        if (v instanceof ConfigValue.Bool) {
            return new ReadableArg.Key(((ConfigValue.Bool) v).getValue() ? "On" : "Off");
        }
        if (v instanceof ConfigValue.Int) {
            return new ReadableArg.Text(String.valueOf(((ConfigValue.Int) v).getValue()));
        }
        if (v instanceof ConfigValue.Double) {
            return new ReadableArg.Text(ReadableCore.INSTANCE.plainNumber(((ConfigValue.Double) v).getValue()));
        }
        if (v instanceof ConfigValue.Str) {
            return ((ConfigValue.Str) v).getValue().length() == 0 ? new ReadableArg.Key("(empty)") : new ReadableArg.Text(ReadableCore.INSTANCE.quoted(((ConfigValue.Str) v).getValue(), 40));
        }
        if (v instanceof ConfigValue.Arr) {
            return new ReadableArg.Line(new ReadableLine("%@ items", CollectionsKt.listOf(new ReadableArg.Text(String.valueOf(((ConfigValue.Arr) v).getValue().size())))));
        }
        if (v instanceof ConfigValue.Obj) {
            return new ReadableArg.Key("(settings object)");
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ReadableArg phraseFor(ConfigValueFormatter f, ConfigValue v) throws NoWhenBranchMatchedException {
        String s;
        String s2;
        String s3;
        String s4;
        Double d;
        String s5;
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(v, "v");
        ReadableArg.Key key = null;
        if (f instanceof ConfigValueFormatter.Bool) {
            ConfigValue.Bool it = v instanceof ConfigValue.Bool ? (ConfigValue.Bool) v : null;
            if (it != null) {
                key = new ReadableArg.Key(it.getValue() ? ((ConfigValueFormatter.Bool) f).getOn() : ((ConfigValueFormatter.Bool) f).getOff());
            }
            return key;
        }
        if (f instanceof ConfigValueFormatter.EnumLabels) {
            ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
            if (str == null || (s5 = str.getValue()) == null) {
                return null;
            }
            String it2 = ((ConfigValueFormatter.EnumLabels) f).getLabels().get(s5);
            if (it2 != null) {
                return new ReadableArg.Key(it2);
            }
            return s5.length() == 0 ? new ReadableArg.Key("(empty)") : new ReadableArg.Text(s5);
        }
        if (f instanceof ConfigValueFormatter.Number) {
            if (v instanceof ConfigValue.Int) {
                d = Double.valueOf(((ConfigValue.Int) v).getValue());
            } else {
                d = v instanceof ConfigValue.Double ? Double.valueOf(((ConfigValue.Double) v).getValue()) : null;
            }
            if (d == null) {
                return null;
            }
            if (Intrinsics.areEqual(d, 0.0d) && ((ConfigValueFormatter.Number) f).getZero() != null) {
                return new ReadableArg.Key(((ConfigValueFormatter.Number) f).getZero());
            }
            switch (WhenMappings.$EnumSwitchMapping$0[((ConfigValueFormatter.Number) f).getUnit().ordinal()]) {
                case 1:
                    return new ReadableArg.Text(ReadableCore.INSTANCE.plainNumber(d.doubleValue()));
                case 2:
                    return new ReadableArg.Line(new ReadableLine("%@ tokens", CollectionsKt.listOf(new ReadableArg.Text(ReadableCore.INSTANCE.compactCount((int) d.doubleValue())))));
                case 3:
                    return new ReadableArg.Line(new ReadableLine("%@ s", CollectionsKt.listOf(new ReadableArg.Text(ReadableCore.INSTANCE.plainNumber(d.doubleValue())))));
                case WebScreen.KEEP_SNAPSHOTS /* 4 */:
                    return new ReadableArg.Line(new ReadableLine("%@ pt", CollectionsKt.listOf(new ReadableArg.Text(ReadableCore.INSTANCE.plainNumber(d.doubleValue())))));
                case ReadableCore.MAX_LISTED_NAMES /* 5 */:
                    return new ReadableArg.Text(byteCount((long) d.doubleValue()));
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (f instanceof ConfigValueFormatter.Text) {
            ConfigValue.Str str2 = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
            if (str2 == null || (s4 = str2.getValue()) == null) {
                return null;
            }
            return s4.length() == 0 ? new ReadableArg.Key(((ConfigValueFormatter.Text) f).getEmpty()) : new ReadableArg.Text(ReadableCore.INSTANCE.quoted(s4, ((ConfigValueFormatter.Text) f).getPreview()));
        }
        if (f instanceof ConfigValueFormatter.Url) {
            ConfigValue.Str str3 = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
            if (str3 == null || (s3 = str3.getValue()) == null) {
                return null;
            }
            return s3.length() == 0 ? new ReadableArg.Key(((ConfigValueFormatter.Url) f).getEmpty()) : new ReadableArg.Text(ReadableCore.INSTANCE.safeURL(s3));
        }
        if (Intrinsics.areEqual(f, ConfigValueFormatter.Image.INSTANCE)) {
            ConfigValue.Str str4 = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
            if (str4 == null || (s2 = str4.getValue()) == null) {
                return null;
            }
            return INSTANCE.imagePhrase(s2);
        }
        if (f instanceof ConfigValueFormatter.Ref) {
            ConfigValue.Str str5 = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
            if (str5 == null || (s = str5.getValue()) == null) {
                return null;
            }
            return s.length() == 0 ? new ReadableArg.Key(((ConfigValueFormatter.Ref) f).getEmpty()) : ConfigRefResolver.INSTANCE.name(((ConfigValueFormatter.Ref) f).getKind(), s);
        }
        if (f instanceof ConfigValueFormatter.Custom) {
            return (ReadableArg) ((ConfigValueFormatter.Custom) f).getMake().invoke(v);
        }
        if (Intrinsics.areEqual(f, ConfigValueFormatter.Generic.INSTANCE) || Intrinsics.areEqual(f, ConfigValueFormatter.Secret.INSTANCE) || Intrinsics.areEqual(f, ConfigValueFormatter.LongText.INSTANCE) || (f instanceof ConfigValueFormatter.RefList) || (f instanceof ConfigValueFormatter.StringList) || (f instanceof ConfigValueFormatter.Sentence)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final ReadableArg imagePhrase(String s) {
        boolean z = true;
        if (s.length() == 0) {
            return new ReadableArg.Key("Default icon");
        }
        if (Intrinsics.areEqual(s, "<image>") || RedactedConfigValue.INSTANCE.isInlineImage(s)) {
            return new ReadableArg.Key("Custom image");
        }
        if (s.codePointCount(0, s.length()) <= 8) {
            String $this$none$iv = s;
            for (int i = 0; i < $this$none$iv.length(); i++) {
                char element$iv = $this$none$iv.charAt(i);
                char it = (element$iv == '/' || element$iv == ':') ? (char) 1 : (char) 0;
                if (it != 0) {
                    z = false;
                    break;
                }
            }
            if (z) {
                return new ReadableArg.Text(s);
            }
        }
        return new ReadableArg.Key("Custom image");
    }

    private final String byteCount(long n) {
        double dRint;
        if (n < 1000) {
            return n + " bytes";
        }
        List units = CollectionsKt.listOf(new String[]{"KB", "MB", "GB", "TB"});
        double d = 1000;
        double v = n / d;
        int i = 0;
        while (v >= 1000.0d && i < CollectionsKt.getLastIndex(units)) {
            v /= d;
            i++;
        }
        ReadableCore readableCore = ReadableCore.INSTANCE;
        if (v >= 100.0d) {
            dRint = Math.rint(v);
        } else {
            double d2 = 10;
            dRint = Math.rint(v * d2) / d2;
        }
        return readableCore.plainNumber(dRint) + " " + units.get(i);
    }

    public final ReadableLine listLine(ReadableArg phrase, List<String> old, List<String> list, boolean ordered, String firstKey, Function1<? super String, ? extends ReadableArg> name) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        Intrinsics.checkNotNullParameter(firstKey, "firstKey");
        Intrinsics.checkNotNullParameter(name, "name");
        if (old == null || list == null) {
            return null;
        }
        ReadableCore.ListDiff d = ReadableCore.INSTANCE.listDiff(old, list, ordered);
        if (d.isEmpty()) {
            return new ReadableLine("%@: unchanged", CollectionsKt.listOf(phrase));
        }
        ArrayList clauses = new ArrayList();
        String it = d.getNewFirst();
        if (it != null) {
            clauses.add(new ReadableArg.Line(new ReadableLine(firstKey, CollectionsKt.listOf(name.invoke(it)))));
        }
        if (!d.getAdded().isEmpty()) {
            clauses.add(new ReadableArg.Line(new ReadableLine("added %@", CollectionsKt.listOf(nameList(d.getAdded(), name)))));
        }
        if (!d.getRemoved().isEmpty()) {
            clauses.add(new ReadableArg.Line(new ReadableLine("removed %@", CollectionsKt.listOf(nameList(d.getRemoved(), name)))));
        }
        if (d.getReordered()) {
            clauses.add(new ReadableArg.Key("order changed"));
        } else if (ordered && d.getKeptCount() > 0 && !clauses.isEmpty()) {
            clauses.add(new ReadableArg.Key("rest of the order unchanged"));
        }
        if (list.isEmpty()) {
            clauses.add(new ReadableArg.Key("now empty"));
        }
        return new ReadableLine("%1$@: %2$@", CollectionsKt.listOf(new ReadableArg[]{phrase, new ReadableArg.Clauses(clauses)}));
    }

    public final ReadableArg nameList(List<ReadableCore.ListItem> items, Function1<? super String, ? extends ReadableArg> name) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashMap counts = new LinkedHashMap();
        Iterator<ReadableCore.ListItem> it = items.iterator();
        while (true) {
            iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            ReadableCore.ListItem item = it.next();
            ReadableArg n = (ReadableArg) name.invoke(item.getId());
            LinkedHashMap linkedHashMap = counts;
            Integer num = (Integer) counts.get(n);
            if (num != null) {
                iIntValue = num.intValue();
            }
            linkedHashMap.put(n, Integer.valueOf(iIntValue + item.getCount()));
        }
        LinkedHashMap $this$map$iv = counts;
        Collection destination$iv$iv = new ArrayList($this$map$iv.size());
        for (Map.Entry item$iv$iv : $this$map$iv.entrySet()) {
            ReadableArg n2 = (ReadableArg) item$iv$iv.getKey();
            int c = ((Number) item$iv$iv.getValue()).intValue();
            if (c > 1) {
                ReadableArg[] readableArgArr = new ReadableArg[2];
                readableArgArr[iIntValue] = n2;
                readableArgArr[1] = new ReadableArg.Text(String.valueOf(c));
                n2 = new ReadableArg.Line(new ReadableLine("%1$@ ×%2$@", CollectionsKt.listOf(readableArgArr)));
            }
            destination$iv$iv.add(n2);
            counts = counts;
            iIntValue = 0;
        }
        List rendered = (List) destination$iv$iv;
        return rendered.size() <= 5 ? new ReadableArg.Items(rendered) : new ReadableArg.Line(new ReadableLine("%1$@ and %2$@ more", CollectionsKt.listOf(new ReadableArg[]{new ReadableArg.Items(CollectionsKt.take(rendered, 5)), new ReadableArg.Text(String.valueOf(rendered.size() - 5))})));
    }

    private final List<String> strings(ConfigValue v) {
        String displayString;
        if (Intrinsics.areEqual(v, ConfigValue.Null.INSTANCE)) {
            return CollectionsKt.emptyList();
        }
        if (!(v instanceof ConfigValue.Arr)) {
            return null;
        }
        Iterable $this$map$iv = ((ConfigValue.Arr) v).getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ConfigValue.Str str = (ConfigValue) item$iv$iv;
            ConfigValue.Str str2 = str instanceof ConfigValue.Str ? str : null;
            if (str2 == null || (displayString = str2.getValue()) == null) {
                displayString = str.getDisplayString();
            }
            destination$iv$iv.add(displayString);
        }
        return (List) destination$iv$iv;
    }

    private final String stringOrEmpty(ConfigValue v) {
        if (Intrinsics.areEqual(v, ConfigValue.Null.INSTANCE)) {
            return "";
        }
        if (v instanceof ConfigValue.Str) {
            return ((ConfigValue.Str) v).getValue();
        }
        return null;
    }

    public final ReadableSummary forCollectionAdd(ConfigCollection c, RedactedConfigValue payload) {
        Object objEmptyList;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            Result.Companion companion = Result.Companion;
            ConfigReadableRenderer configReadableRenderer = this;
            objEmptyList = Result.constructor-impl(c.readableForAdd(payload));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objEmptyList = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable it = Result.exceptionOrNull-impl(objEmptyList);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "[ConfigReadable] fallback path=" + c.getBasePath() + ".append reason=" + it.getMessage());
            objEmptyList = CollectionsKt.emptyList();
        }
        Collection collectionListOf = (Collection) objEmptyList;
        if (collectionListOf.isEmpty()) {
            collectionListOf = CollectionsKt.listOf(new ReadableLine("%@: new entry added", CollectionsKt.listOf(new ReadableArg.Key(c.getDisplayName()))));
        }
        return summary((List) collectionListOf, c.getBasePath() + ":new");
    }

    public final ReadableSummary forCollectionRemove(ConfigCollection c, String childId) {
        Object objEmptyList;
        Object obj;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(childId, "childId");
        try {
            Result.Companion companion = Result.Companion;
            ConfigReadableRenderer configReadableRenderer = this;
            objEmptyList = Result.constructor-impl(c.readableForRemove(childId));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objEmptyList = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable it = Result.exceptionOrNull-impl(objEmptyList);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "[ConfigReadable] fallback path=" + c.getBasePath() + ".remove reason=" + it.getMessage());
            objEmptyList = CollectionsKt.emptyList();
        }
        Collection collectionListOf = (Collection) objEmptyList;
        if (collectionListOf.isEmpty()) {
            ConfigReadableRenderer configReadableRenderer2 = INSTANCE;
            try {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(c.entityLabel(childId));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String label = (String) obj;
            if (label == null) {
                label = childId;
            }
            collectionListOf = CollectionsKt.listOf(new ReadableLine("%1$@: removed %2$@", CollectionsKt.listOf(new ReadableArg[]{new ReadableArg.Key(c.getDisplayName()), new ReadableArg.Text(label)})));
        }
        return summary((List) collectionListOf, c.getBasePath() + ":" + childId);
    }

    public final List<String> validateRegistry(List<? extends ConfigField> fields) {
        Map<String, String> labels;
        Intrinsics.checkNotNullParameter(fields, "fields");
        int writable = 0;
        ArrayList generic = new ArrayList();
        ArrayList gaps = new ArrayList();
        for (ConfigField f : fields) {
            if (f.getAccess() == ConfigAccess.READWRITE) {
                writable++;
                ConfigReadable spec = f.getReadable();
                if (spec.isGeneric()) {
                    generic.add(f.getPath() + " (" + spec.getGenericReason() + ")");
                }
                ConfigValueFormatter formatter = spec.getFormatter();
                ConfigValueFormatter.EnumLabels enumLabels = formatter instanceof ConfigValueFormatter.EnumLabels ? (ConfigValueFormatter.EnumLabels) formatter : null;
                if (enumLabels != null && (labels = enumLabels.getLabels()) != null) {
                    for (String c : enumCases(f.getValueSchema())) {
                        if (!labels.containsKey(c)) {
                            gaps.add(f.getPath() + ": '" + c + "'");
                        }
                    }
                }
            }
        }
        AppLogger.INSTANCE.info(TAG, "[ConfigReadable] validated " + writable + " writable fields; generic=" + generic.size() + (generic.isEmpty() ? "" : " " + CollectionsKt.joinToString$default(generic, ReadableCore.listSeparatorKey, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
        if (!gaps.isEmpty()) {
            AppLogger.INSTANCE.error(TAG, "[ConfigReadable] enum label gaps: " + CollectionsKt.joinToString$default(gaps, ReadableCore.clauseSeparatorKey, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        return gaps;
    }

    private final List<String> enumCases(ConfigSchema s) {
        if (s instanceof ConfigSchema.StrEnum) {
            return ((ConfigSchema.StrEnum) s).getCases();
        }
        return s instanceof ConfigSchema.Optional ? enumCases(((ConfigSchema.Optional) s).getInner()) : CollectionsKt.emptyList();
    }
}
