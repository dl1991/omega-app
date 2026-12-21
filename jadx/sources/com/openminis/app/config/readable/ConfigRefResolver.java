package com.openminis.app.config.readable;

import androidx.autofill.HintConstants;
import com.openminis.app.ui.chat.ToolTextTail;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ConfigReadableRenderer.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0002J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/config/readable/ConfigRefResolver;", "", "<init>", "()V", "names", "Lcom/openminis/app/config/readable/ReadableNameSource;", "getNames", "()Lcom/openminis/app/config/readable/ReadableNameSource;", "setNames", "(Lcom/openminis/app/config/readable/ReadableNameSource;)V", HintConstants.AUTOFILL_HINT_NAME, "Lcom/openminis/app/config/readable/ReadableArg;", "kind", "Lcom/openminis/app/config/readable/ConfigRefKind;", "id", "", "unknown", "Lcom/openminis/app/config/readable/ReadableArg$Line;", "key", "text", "short", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigRefResolver {
    public static final ConfigRefResolver INSTANCE = new ConfigRefResolver();
    private static volatile ReadableNameSource names = NoNames.INSTANCE;
    public static final int $stable = 8;

    private ConfigRefResolver() {
    }

    public final ReadableNameSource getNames() {
        return names;
    }

    public final void setNames(ReadableNameSource readableNameSource) {
        Intrinsics.checkNotNullParameter(readableNameSource, "<set-?>");
        names = readableNameSource;
    }

    public final ReadableArg name(ConfigRefKind kind, String id) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(kind, ConfigRefKind.ModelEntry.INSTANCE)) {
            String label = names.modelEntryLabel(id);
            if (label != null) {
                return new ReadableArg.Text(label);
            }
            if (!StringsKt.contains$default((CharSequence) id, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
                return unknown("unknown model %@", m9591short(id));
            }
            String inst = StringsKt.substringBefore$default(id, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            String model = StringsKt.substringAfter$default(id, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            String instLabel = names.instanceLabel(inst);
            return unknown("unknown model %@", instLabel != null ? model + " (" + instLabel + ")" : model);
        }
        if (Intrinsics.areEqual(kind, ConfigRefKind.Group.INSTANCE)) {
            String it = names.groupName(id);
            return it != null ? new ReadableArg.Text(it) : unknown("unknown group %@", m9591short(id));
        }
        if (Intrinsics.areEqual(kind, ConfigRefKind.ProviderInstance.INSTANCE)) {
            String it2 = names.instanceLabel(id);
            return it2 != null ? new ReadableArg.Text(it2) : unknown("unknown provider %@", m9591short(id));
        }
        if (kind instanceof ConfigRefKind.ThinkingRule) {
            String it3 = names.thinkingRuleLabel(((ConfigRefKind.ThinkingRule) kind).getInstanceId(), id);
            return it3 != null ? new ReadableArg.Text(it3) : unknown("unknown rule %@", m9591short(id));
        }
        if (Intrinsics.areEqual(kind, ConfigRefKind.ModelSource.INSTANCE)) {
            if (StringsKt.startsWith$default(id, "entry:", false, 2, (Object) null)) {
                return name(ConfigRefKind.ModelEntry.INSTANCE, StringsKt.removePrefix(id, (CharSequence) "entry:"));
            }
            return StringsKt.startsWith$default(id, "group:", false, 2, (Object) null) ? new ReadableArg.Line(new ReadableLine("group “%@”", CollectionsKt.listOf(name(ConfigRefKind.Group.INSTANCE, StringsKt.removePrefix(id, (CharSequence) "group:"))))) : new ReadableArg.Text(id);
        }
        if (!Intrinsics.areEqual(kind, ConfigRefKind.SubAgent.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        String it4 = names.subAgentName(id);
        return it4 != null ? new ReadableArg.Text(it4) : unknown("unknown sub agent %@", m9591short(id));
    }

    private final ReadableArg.Line unknown(String key, String text) {
        return new ReadableArg.Line(new ReadableLine(key, CollectionsKt.listOf(new ReadableArg.Text(text))));
    }

    /* JADX INFO: renamed from: short, reason: not valid java name */
    public final String m9591short(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (id.length() <= 12) {
            return id;
        }
        return StringsKt.take(id, 8) + ToolTextTail.ELLIPSIS;
    }
}
