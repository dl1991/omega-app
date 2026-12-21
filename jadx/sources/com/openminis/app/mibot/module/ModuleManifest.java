package com.openminis.app.mibot.module;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.mibot.cap.phone.shell.ShellService;
import com.openminis.app.ui.navigation.Routes;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Module.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0084\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f\u0012\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0002\b\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\u0010\u00100\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b1\u0010\u001fJ\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fHÆ\u0003J\u001b\u00106\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0002\b\u0013HÆ\u0003¢\u0006\u0002\u0010(J\t\u00107\u001a\u00020\u0015HÆ\u0003J\u0097\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001¢\u0006\u0004\b9\u0010:J\u0013\u0010;\u001a\u00020\u00152\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R \u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0002\b\u0013¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006@"}, d2 = {"Lcom/openminis/app/mibot/module/ModuleManifest;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, ShellService.KEY_COPY_SUMMARY, "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "color", "Landroidx/compose/ui/graphics/Color;", "capabilities", "", "provider", "version", Routes.PERMISSIONS, "", "entry", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "showInGrid", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/util/Set;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getSummary", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getColor-0d7_KjU", "()J", "J", "getCapabilities", "()Ljava/util/Set;", "getProvider", "getVersion", "getPermissions", "()Ljava/util/List;", "getEntry", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getShowInGrid", "()Z", "component1", "component2", "component3", "component4", "component5", "component5-0d7_KjU", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "copy-NpZTi58", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/util/Set;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function2;Z)Lcom/openminis/app/mibot/module/ModuleManifest;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModuleManifest {
    public static final int $stable = 8;
    private final Set<String> capabilities;
    private final long color;
    private final Function2<Composer, Integer, Unit> entry;
    private final ImageVector icon;
    private final String id;
    private final String name;
    private final List<String> permissions;
    private final String provider;
    private final boolean showInGrid;
    private final String summary;
    private final String version;

    public /* synthetic */ ModuleManifest(String str, String str2, String str3, ImageVector imageVector, long j, Set set, String str4, String str5, List list, Function2 function2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, imageVector, j, set, str4, str5, list, function2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final Function2<Composer, Integer, Unit> component10() {
        return this.entry;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getShowInGrid() {
        return this.showInGrid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    public final Set<String> component6() {
        return this.capabilities;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final List<String> component9() {
        return this.permissions;
    }

    /* JADX INFO: renamed from: copy-NpZTi58, reason: not valid java name */
    public final ModuleManifest m9951copyNpZTi58(String id, String name, String summary, ImageVector icon, long color, Set<String> capabilities, String provider, String version, List<String> permissions, Function2<? super Composer, ? super Integer, Unit> entry, boolean showInGrid) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return new ModuleManifest(id, name, summary, icon, color, capabilities, provider, version, permissions, entry, showInGrid, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleManifest)) {
            return false;
        }
        ModuleManifest moduleManifest = (ModuleManifest) other;
        return Intrinsics.areEqual(this.id, moduleManifest.id) && Intrinsics.areEqual(this.name, moduleManifest.name) && Intrinsics.areEqual(this.summary, moduleManifest.summary) && Intrinsics.areEqual(this.icon, moduleManifest.icon) && Color.m5204equalsimpl0(this.color, moduleManifest.color) && Intrinsics.areEqual(this.capabilities, moduleManifest.capabilities) && Intrinsics.areEqual(this.provider, moduleManifest.provider) && Intrinsics.areEqual(this.version, moduleManifest.version) && Intrinsics.areEqual(this.permissions, moduleManifest.permissions) && Intrinsics.areEqual(this.entry, moduleManifest.entry) && this.showInGrid == moduleManifest.showInGrid;
    }

    public int hashCode() {
        return (((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.icon.hashCode()) * 31) + Color.m5210hashCodeimpl(this.color)) * 31) + this.capabilities.hashCode()) * 31) + this.provider.hashCode()) * 31) + this.version.hashCode()) * 31) + this.permissions.hashCode()) * 31) + (this.entry == null ? 0 : this.entry.hashCode())) * 31) + Boolean.hashCode(this.showInGrid);
    }

    public String toString() {
        return "ModuleManifest(id=" + this.id + ", name=" + this.name + ", summary=" + this.summary + ", icon=" + this.icon + ", color=" + Color.m5211toStringimpl(this.color) + ", capabilities=" + this.capabilities + ", provider=" + this.provider + ", version=" + this.version + ", permissions=" + this.permissions + ", entry=" + this.entry + ", showInGrid=" + this.showInGrid + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ModuleManifest(String id, String name, String summary, ImageVector icon, long color, Set<String> capabilities, String provider, String version, List<String> permissions, Function2<? super Composer, ? super Integer, Unit> function2, boolean showInGrid) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.id = id;
        this.name = name;
        this.summary = summary;
        this.icon = icon;
        this.color = color;
        this.capabilities = capabilities;
        this.provider = provider;
        this.version = version;
        this.permissions = permissions;
        this.entry = function2;
        this.showInGrid = showInGrid;
    }

    public /* synthetic */ ModuleManifest(String str, String str2, String str3, ImageVector imageVector, long j, Set set, String str4, String str5, List list, Function2 function2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, imageVector, j, (i & 32) != 0 ? SetsKt.emptySet() : set, (i & 64) != 0 ? "external" : str4, (i & 128) != 0 ? "1.0" : str5, (i & 256) != 0 ? CollectionsKt.emptyList() : list, (i & 512) != 0 ? null : function2, (i & 1024) != 0 ? false : z, null);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m9952getColor0d7_KjU() {
        return this.color;
    }

    public final Set<String> getCapabilities() {
        return this.capabilities;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getVersion() {
        return this.version;
    }

    public final List<String> getPermissions() {
        return this.permissions;
    }

    public final Function2<Composer, Integer, Unit> getEntry() {
        return this.entry;
    }

    public final boolean getShowInGrid() {
        return this.showInGrid;
    }
}
