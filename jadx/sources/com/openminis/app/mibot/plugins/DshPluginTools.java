package com.openminis.app.mibot.plugins;

import com.mibot.cap.phone.setup.RootControl;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DshToolRegistry.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshPluginTools;", "", "fullName", "", "label", "tools", "", "Lcom/openminis/app/mibot/plugins/DshToolSpec;", RootControl.KEY_COMMANDS, "Lcom/openminis/app/mibot/plugins/DshCommandSpec;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getFullName", "()Ljava/lang/String;", "getLabel", "getTools", "()Ljava/util/List;", "getCommands", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DshPluginTools {
    public static final int $stable = 8;
    private final List<DshCommandSpec> commands;
    private final String fullName;
    private final String label;
    private final List<DshToolSpec> tools;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DshPluginTools copy$default(DshPluginTools dshPluginTools, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dshPluginTools.fullName;
        }
        if ((i & 2) != 0) {
            str2 = dshPluginTools.label;
        }
        if ((i & 4) != 0) {
            list = dshPluginTools.tools;
        }
        if ((i & 8) != 0) {
            list2 = dshPluginTools.commands;
        }
        return dshPluginTools.copy(str, str2, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final List<DshToolSpec> component3() {
        return this.tools;
    }

    public final List<DshCommandSpec> component4() {
        return this.commands;
    }

    public final DshPluginTools copy(String fullName, String label, List<DshToolSpec> tools, List<DshCommandSpec> commands) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(commands, "commands");
        return new DshPluginTools(fullName, label, tools, commands);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DshPluginTools)) {
            return false;
        }
        DshPluginTools dshPluginTools = (DshPluginTools) other;
        return Intrinsics.areEqual(this.fullName, dshPluginTools.fullName) && Intrinsics.areEqual(this.label, dshPluginTools.label) && Intrinsics.areEqual(this.tools, dshPluginTools.tools) && Intrinsics.areEqual(this.commands, dshPluginTools.commands);
    }

    public int hashCode() {
        return (((((this.fullName.hashCode() * 31) + this.label.hashCode()) * 31) + this.tools.hashCode()) * 31) + this.commands.hashCode();
    }

    public String toString() {
        return "DshPluginTools(fullName=" + this.fullName + ", label=" + this.label + ", tools=" + this.tools + ", commands=" + this.commands + ")";
    }

    public DshPluginTools(String fullName, String label, List<DshToolSpec> tools, List<DshCommandSpec> commands) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(commands, "commands");
        this.fullName = fullName;
        this.label = label;
        this.tools = tools;
        this.commands = commands;
    }

    public /* synthetic */ DshPluginTools(String str, String str2, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? str : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final String getLabel() {
        return this.label;
    }

    public final List<DshToolSpec> getTools() {
        return this.tools;
    }

    public final List<DshCommandSpec> getCommands() {
        return this.commands;
    }
}
