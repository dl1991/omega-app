package com.openminis.app.config.readable;

import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigReadable.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B%\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/config/readable/ConfigReadable;", "", "fieldLabel", "", "formatter", "Lcom/openminis/app/config/readable/ConfigValueFormatter;", "genericReason", "<init>", "(Ljava/lang/String;Lcom/openminis/app/config/readable/ConfigValueFormatter;Ljava/lang/String;)V", "label", "(Lcom/openminis/app/config/readable/ConfigValueFormatter;Ljava/lang/String;)V", "getFieldLabel", "()Ljava/lang/String;", "getFormatter", "()Lcom/openminis/app/config/readable/ConfigValueFormatter;", "getGenericReason", "isGeneric", "", "()Z", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigReadable {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConfigReadable notWritable = INSTANCE.generic("not writable through omega-config");
    private final String fieldLabel;
    private final ConfigValueFormatter formatter;
    private final String genericReason;

    public /* synthetic */ ConfigReadable(String str, ConfigValueFormatter configValueFormatter, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, configValueFormatter, str2);
    }

    private ConfigReadable(String fieldLabel, ConfigValueFormatter formatter, String genericReason) {
        this.fieldLabel = fieldLabel;
        this.formatter = formatter;
        this.genericReason = genericReason;
    }

    public final String getFieldLabel() {
        return this.fieldLabel;
    }

    public final ConfigValueFormatter getFormatter() {
        return this.formatter;
    }

    public final String getGenericReason() {
        return this.genericReason;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigReadable(ConfigValueFormatter formatter, String label) {
        this(label, formatter, null);
        Intrinsics.checkNotNullParameter(formatter, "formatter");
    }

    public /* synthetic */ ConfigReadable(ConfigValueFormatter configValueFormatter, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(configValueFormatter, (i & 2) != 0 ? null : str);
    }

    public final boolean isGeneric() {
        return this.genericReason != null;
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/config/readable/ConfigReadable$Companion;", "", "<init>", "()V", "generic", "Lcom/openminis/app/config/readable/ConfigReadable;", HelperHandoff.KEY_REASON, "", "notWritable", "getNotWritable", "()Lcom/openminis/app/config/readable/ConfigReadable;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ConfigReadable generic(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new ConfigReadable((String) null, (ConfigValueFormatter) ConfigValueFormatter.Generic.INSTANCE, reason, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        public final ConfigReadable getNotWritable() {
            return ConfigReadable.notWritable;
        }
    }
}
