package com.openminis.app.mibot.vault;

import android.content.Context;
import android.text.format.DateUtils;
import android.widget.Toast;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.CloudKt;
import androidx.compose.material.icons.outlined.EmailKt;
import androidx.compose.material.icons.outlined.KeyKt;
import androidx.compose.material.icons.outlined.PeopleKt;
import androidx.compose.material.icons.outlined.SmartToyKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.mibot.cap.phone.shell.MainScreenLog;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.settings.AesGcmKeyCipher;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: VaultScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0002\u0010\u0006\u001a!\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\u0010\f\u001a\u0019\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eH\u0001¢\u0006\u0002\u0010\u000f\u001a\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a#\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017H\u0007¢\u0006\u0002\u0010\u0018\u001a\u001b\u0010\u0019\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017H\u0007¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020!X\u008a\u008e\u0002²\u0006\u0010\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u008a\u0084\u0002²\u0006\u0010\u0010+\u001a\b\u0012\u0004\u0012\u00020,0)X\u008a\u0084\u0002"}, d2 = {"categoryIcon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "cat", "", "categoryColor", "Landroidx/compose/ui/graphics/Color;", "(Ljava/lang/String;)J", "permLabel", "Lkotlin/Pair;", "Lcom/openminis/app/mibot/design/ChipKind;", "p", "Lcom/openminis/app/mibot/vault/VaultPermission;", "(Lcom/openminis/app/mibot/vault/VaultPermission;Landroidx/compose/runtime/Composer;I)Lkotlin/Pair;", "statusLabels", "", "(Landroidx/compose/runtime/Composer;I)Ljava/util/Map;", "ago", "ts", "", "VaultEditScreen", "", "id", "onBack", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "VaultAuditScreen", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "site", "username", "category", "secret", "showSecret", "", "notes", "permission", "member", "identity", "manifestId", "confirmDelete", "live", "", "Lcom/openminis/app/mibot/vault/VaultEntry;", "events", "Lcom/openminis/app/mibot/vault/VaultAuditEvent;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VaultScreensKt {

    /* JADX INFO: compiled from: VaultScreens.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VaultPermission.values().length];
            try {
                iArr[VaultPermission.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[VaultPermission.ASK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[VaultPermission.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VaultAuditScreen$lambda$44(Function0 function0, int i, Composer composer, int i2) {
        VaultAuditScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VaultEditScreen$lambda$41(String str, Function0 function0, int i, Composer composer, int i2) {
        VaultEditScreen(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final ImageVector categoryIcon(String cat) {
        Intrinsics.checkNotNullParameter(cat, "cat");
        switch (cat.hashCode()) {
            case 982310:
                if (cat.equals("社交")) {
                    return PeopleKt.getPeople(Icons.Outlined.INSTANCE);
                }
                break;
            case 1179843:
                if (cat.equals("邮箱")) {
                    return EmailKt.getEmail(Icons.Outlined.INSTANCE);
                }
                break;
            case 63073324:
                if (cat.equals("AI 服务")) {
                    return SmartToyKt.getSmartToy(Icons.Outlined.INSTANCE);
                }
                break;
            case 625216387:
                if (cat.equals("云服务器")) {
                    return CloudKt.getCloud(Icons.Outlined.INSTANCE);
                }
                break;
        }
        return KeyKt.getKey(Icons.Outlined.INSTANCE);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final long categoryColor(String cat) {
        Intrinsics.checkNotNullParameter(cat, "cat");
        switch (cat.hashCode()) {
            case 982310:
                if (cat.equals("社交")) {
                    return MibotTokens.INSTANCE.m145getPurple0d7_KjU();
                }
                break;
            case 1179843:
                if (cat.equals("邮箱")) {
                    return MibotTokens.INSTANCE.m146getRed0d7_KjU();
                }
                break;
            case 63073324:
                if (cat.equals("AI 服务")) {
                    return MibotTokens.INSTANCE.m139getBrick0d7_KjU();
                }
                break;
            case 625216387:
                if (cat.equals("云服务器")) {
                    return MibotTokens.INSTANCE.m142getGreen0d7_KjU();
                }
                break;
        }
        return MibotTokens.INSTANCE.m152getSteel0d7_KjU();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Pair<String, ChipKind> permLabel(VaultPermission p, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Pair<String, ChipKind> pair;
        Intrinsics.checkNotNullParameter(p, "p");
        $composer.startReplaceGroup(1386828451);
        ComposerKt.sourceInformation($composer, "C(permLabel):VaultScreens.kt#dw0oft");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1386828451, $changed, -1, "com.openminis.app.mibot.vault.permLabel (VaultScreens.kt:89)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[p.ordinal()]) {
            case 1:
                $composer.startReplaceGroup(-996983441);
                ComposerKt.sourceInformation($composer, "90@3801L17");
                pair = TuplesKt.to(LangKt.t("自动使用", "Auto", $composer, 54), ChipKind.OK);
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(-996981520);
                ComposerKt.sourceInformation($composer, "91@3861L16");
                pair = TuplesKt.to(LangKt.t("每次询问", "Ask", $composer, 54), ChipKind.WARN);
                $composer.endReplaceGroup();
                break;
            case 3:
                $composer.startReplaceGroup(-996979407);
                ComposerKt.sourceInformation($composer, "92@3927L14");
                pair = TuplesKt.to(LangKt.t("禁用", "Off", $composer, 54), ChipKind.NEUTRAL);
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(-996984520);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return pair;
    }

    public static final Map<String, String> statusLabels(Composer $composer, int $changed) {
        $composer.startReplaceGroup(1317472859);
        ComposerKt.sourceInformation($composer, "C(statusLabels)97@4052L18,98@4088L17,99@4124L18,100@4159L16,101@4193L18:VaultScreens.kt#dw0oft");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1317472859, $changed, -1, "com.openminis.app.mibot.vault.statusLabels (VaultScreens.kt:96)");
        }
        Map<String, String> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("balance", LangKt.t("余额", "Balance", $composer, 54)), TuplesKt.to("points", LangKt.t("积分", "Points", $composer, 54)), TuplesKt.to("credits", LangKt.t("额度", "Credits", $composer, 54)), TuplesKt.to("quota", LangKt.t("剩余", "Quota", $composer, 54)), TuplesKt.to("expiry", LangKt.t("到期", "Expires", $composer, 54))});
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return mapMapOf;
    }

    public static final String ago(long ts) {
        return ts <= 0 ? "" : DateUtils.getRelativeTimeSpanString(ts, System.currentTimeMillis(), MainScreenLog.KEEP_MS).toString();
    }

    public static final void VaultEditScreen(final String id, final Function0<Unit> function0, Composer $composer, final int $changed) {
        String str;
        String str2;
        Composer $composer2;
        VaultPermission permission;
        String notes;
        String category;
        String username;
        String site;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(99886005);
        ComposerKt.sourceInformation($composer3, "C(VaultEditScreen)109@4479L7,110@4503L24,111@4547L67,112@4631L49,113@4701L53,114@4775L58,115@4852L31,116@4906L34,117@4958L50,118@5031L72,119@5122L45,120@5188L47,121@5258L49,122@5333L34,123@5388L32,124@5437L36,124@5474L16,141@6398L6866,141@6280L6984:VaultScreens.kt#dw0oft");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(id) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(99886005, $dirty2, -1, "com.openminis.app.mibot.vault.VaultEditScreen (VaultScreens.kt:108)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1771915658);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer3.rememberedValue();
            Object obj = null;
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = Intrinsics.areEqual(id, "new") ? null : VaultStore.INSTANCE.get(ctx, id);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            VaultEntry existing = (VaultEntry) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771912988);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            String str3 = "";
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default((existing == null || (site = existing.getSite()) == null) ? "" : site, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState site$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771910744);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default((existing == null || (username = existing.getUsername()) == null) ? "" : username, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState username$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771908371);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                if (existing == null || (category = existing.getCategory()) == null) {
                    category = "AI 服务";
                }
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(category, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState category$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771905934);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv5 = mutableStateMutableStateOf$default;
            }
            MutableState secret$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771904203);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771902523);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                if (existing != null && (notes = existing.getNotes()) != null) {
                    str3 = notes;
                }
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(str3, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv7 = mutableStateMutableStateOf$default2;
            }
            MutableState notes$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771900165);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                if (existing == null || (permission = existing.getPermission()) == null) {
                    permission = VaultPermission.ASK;
                }
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(permission, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default3);
                it$iv8 = mutableStateMutableStateOf$default3;
            }
            MutableState permission$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771897280);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default(existing != null ? existing.getMember() : null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default4);
                it$iv9 = mutableStateMutableStateOf$default4;
            }
            MutableState member$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771895166);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt.mutableStateOf$default(existing != null ? existing.getIdentity() : null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default5);
                it$iv10 = mutableStateMutableStateOf$default5;
            }
            MutableState identity$delegate = (MutableState) it$iv10;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771892924);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv11 = $composer3.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt.mutableStateOf$default(existing != null ? existing.getManifestId() : null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default6);
                it$iv11 = mutableStateMutableStateOf$default6;
            }
            MutableState manifestId$delegate = (MutableState) it$iv11;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771890539);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv12 = $composer3.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv12 = value$iv6;
            }
            MutableState confirmDelete$delegate = (MutableState) it$iv12;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771888781);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv13 = $composer3.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv7 = VaultSites.INSTANCE.all(ctx);
                $composer3.updateRememberedValue(value$iv7);
                it$iv13 = value$iv7;
            }
            List manifests = (List) it$iv13;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1771887209);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv14 = $composer3.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv8 = VaultStore.INSTANCE.entries(ctx);
                $composer3.updateRememberedValue(value$iv8);
                it$iv14 = value$iv8;
            }
            $composer3.endReplaceGroup();
            State live$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv14, (CoroutineContext) null, $composer3, 0, 1);
            for (Object obj2 : VaultEditScreen$lambda$36(live$delegate)) {
                VaultEntry it = (VaultEntry) obj2;
                if (Intrinsics.areEqual(it.getId(), existing != null ? existing.getId() : null)) {
                    obj = obj2;
                    break;
                }
            }
            VaultEntry current = (VaultEntry) obj;
            if (existing == null) {
                $composer3.startReplaceGroup(-1771858837);
                ComposerKt.sourceInformation($composer3, "141@6324L24");
                str = "添加账号";
                str2 = "Add account";
            } else {
                $composer3.startReplaceGroup(-1771857876);
                ComposerKt.sourceInformation($composer3, "141@6354L25");
                str = "编辑账号";
                str2 = "Edit account";
            }
            String strT = LangKt.t(str, str2, $composer3, 54);
            $composer3.endReplaceGroup();
            C00521 c00521 = new C00521(manifests, current, existing, site$delegate, username$delegate, secret$delegate, notes$delegate, category$delegate, permission$delegate, member$delegate, identity$delegate, manifestId$delegate, ctx, scope, function0, confirmDelete$delegate);
            $composer2 = $composer3;
            MibotUiKt.m181MibotScaffoldWHejsw(strT, function0, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(306409460, true, c00521, $composer2, 54), $composer2, ($dirty2 & 112) | 196608, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj3, Object obj4) {
                    return VaultScreensKt.VaultEditScreen$lambda$41(id, function0, $changed, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VaultEditScreen$lambda$2(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VaultEditScreen$lambda$3(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VaultEditScreen$lambda$5(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VaultEditScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VaultEditScreen$lambda$8(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VaultEditScreen$lambda$9(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VaultEditScreen$lambda$11(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VaultEditScreen$lambda$12(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final boolean VaultEditScreen$lambda$14(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void VaultEditScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VaultEditScreen$lambda$17(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VaultEditScreen$lambda$18(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VaultPermission VaultEditScreen$lambda$20(MutableState<VaultPermission> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (VaultPermission) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VaultEditScreen$lambda$21(MutableState<VaultPermission> mutableState, VaultPermission vaultPermission) {
        mutableState.setValue(vaultPermission);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VaultEditScreen$lambda$23(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VaultEditScreen$lambda$24(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VaultEditScreen$lambda$26(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VaultEditScreen$lambda$27(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VaultEditScreen$lambda$29(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VaultEditScreen$lambda$30(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean VaultEditScreen$lambda$32(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VaultEditScreen$lambda$33(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final List<VaultEntry> VaultEditScreen$lambda$36(State<? extends List<VaultEntry>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VaultEntry VaultEditScreen$save(Context ctx, VaultEntry existing, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<VaultPermission> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9) {
        String str = null;
        if (StringsKt.isBlank(VaultEditScreen$lambda$2(mutableState))) {
            Toast.makeText(ctx, LangKt.tc(ctx, "请填写网站或服务", "Site is required"), 0).show();
            return null;
        }
        VaultEntry base = existing == null ? new VaultEntry(VaultStore.INSTANCE.newId(), "", "", null, null, null, null, null, null, null, null, null, null, 0L, 0L, 32760, null) : existing;
        VaultStore vaultStore = VaultStore.INSTANCE;
        String string = StringsKt.trim(VaultEditScreen$lambda$2(mutableState)).toString();
        String string2 = StringsKt.trim(VaultEditScreen$lambda$5(mutableState2)).toString();
        String string3 = StringsKt.trim(VaultEditScreen$lambda$8(mutableState3)).toString();
        if (string3.length() == 0) {
            string3 = "其他";
        }
        VaultEntry vaultEntryCopy = base.copy((32511 & 1) != 0 ? base.id : null, (32511 & 2) != 0 ? base.site : string, (32511 & 4) != 0 ? base.username : string2, (32511 & 8) != 0 ? base.category : string3, (32511 & 16) != 0 ? base.secretEnc : null, (32511 & 32) != 0 ? base.notes : VaultEditScreen$lambda$17(mutableState4), (32511 & 64) != 0 ? base.permission : VaultEditScreen$lambda$20(mutableState5), (32511 & AesGcmKeyCipher.TAG_BITS) != 0 ? base.manifestId : VaultEditScreen$lambda$29(mutableState8), (32511 & 256) != 0 ? base.status : null, (32511 & 512) != 0 ? base.serviceId : null, (32511 & 1024) != 0 ? base.kind : null, (32511 & 2048) != 0 ? base.member : VaultEditScreen$lambda$23(mutableState6), (32511 & 4096) != 0 ? base.identity : VaultEditScreen$lambda$26(mutableState7), (32511 & 8192) != 0 ? base.createdAt : 0L, (32511 & 16384) != 0 ? base.updatedAt : 0L);
        String strVaultEditScreen$lambda$11 = VaultEditScreen$lambda$11(mutableState9);
        if (!(strVaultEditScreen$lambda$11.length() == 0)) {
            str = strVaultEditScreen$lambda$11;
        }
        VaultEntry it = vaultStore.upsert(ctx, vaultEntryCopy, str);
        VaultStore.INSTANCE.log(ctx, it, MainScreenWatch.KEY_USER, existing == null ? "create" : "edit", "ok");
        return it;
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VaultScreens.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C00521 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $category$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ VaultEntry $current;
        final /* synthetic */ VaultEntry $existing;
        final /* synthetic */ MutableState<String> $identity$delegate;
        final /* synthetic */ MutableState<String> $manifestId$delegate;
        final /* synthetic */ List<VaultSites.Manifest> $manifests;
        final /* synthetic */ MutableState<String> $member$delegate;
        final /* synthetic */ MutableState<String> $notes$delegate;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ MutableState<VaultPermission> $permission$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<String> $secret$delegate;
        final /* synthetic */ MutableState<String> $site$delegate;
        final /* synthetic */ MutableState<String> $username$delegate;

        C00521(List<VaultSites.Manifest> list, VaultEntry vaultEntry, VaultEntry vaultEntry2, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<VaultPermission> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9, Context context, CoroutineScope coroutineScope, Function0<Unit> function0, MutableState<Boolean> mutableState10) {
            this.$manifests = list;
            this.$current = vaultEntry;
            this.$existing = vaultEntry2;
            this.$site$delegate = mutableState;
            this.$username$delegate = mutableState2;
            this.$secret$delegate = mutableState3;
            this.$notes$delegate = mutableState4;
            this.$category$delegate = mutableState5;
            this.$permission$delegate = mutableState6;
            this.$member$delegate = mutableState7;
            this.$identity$delegate = mutableState8;
            this.$manifestId$delegate = mutableState9;
            this.$ctx = context;
            this.$scope = coroutineScope;
            this.$onBack = function0;
            this.$confirmDelete$delegate = mutableState10;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VaultScreens.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C00061 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ VaultEntry $existing;
            final /* synthetic */ MutableState<String> $notes$delegate;
            final /* synthetic */ MutableState<String> $secret$delegate;
            final /* synthetic */ MutableState<String> $site$delegate;
            final /* synthetic */ MutableState<String> $username$delegate;

            C00061(VaultEntry vaultEntry, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4) {
                this.$existing = vaultEntry;
                this.$site$delegate = mutableState;
                this.$username$delegate = mutableState2;
                this.$secret$delegate = mutableState3;
                this.$notes$delegate = mutableState4;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState $site$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VaultScreensKt.VaultEditScreen$lambda$3($site$delegate, it);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C144@6559L13,144@6574L30,144@6542L127,145@6682L28,146@6794L47,146@6775L17,146@6754L146,147@6913L28,149@7021L15,149@7038L53,148@6985L296,153@7294L28,154@7384L14,154@7400L16,154@7366L85:VaultScreens.kt#dw0oft");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-44610895, $changed, -1, "com.openminis.app.mibot.vault.VaultEditScreen.<anonymous>.<anonymous> (VaultScreens.kt:144)");
                }
                String strVaultEditScreen$lambda$2 = VaultScreensKt.VaultEditScreen$lambda$2(this.$site$delegate);
                $composer.startReplaceGroup(256419390);
                ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
                final MutableState<String> mutableState = this.$site$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$1$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return VaultScreensKt.C00521.C00061.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MibotControlsKt.m105GlassFieldllUQ5bY(strVaultEditScreen$lambda$2, (Function1) it$iv, LangKt.t("网站 / 服务", "Site / service", $composer, 54), null, "openrouter.ai", false, false, 0, KeyboardType.Companion.getUri-PjHm6EE(), null, $composer, 100687920, 744);
                SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
                String strVaultEditScreen$lambda$5 = VaultScreensKt.VaultEditScreen$lambda$5(this.$username$delegate);
                String strT = LangKt.t("用户名 / 邮箱 / 手机号", "Username / email / phone", $composer, 54);
                int i = KeyboardType.Companion.getEmail-PjHm6EE();
                $composer.startReplaceGroup(256426306);
                ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
                final MutableState<String> mutableState2 = this.$username$delegate;
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$1$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return VaultScreensKt.C00521.C00061.invoke$lambda$3$lambda$2(mutableState2, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                MibotControlsKt.m105GlassFieldllUQ5bY(strVaultEditScreen$lambda$5, (Function1) it$iv2, strT, null, null, false, false, 0, i, "username", $composer, 905969712, 248);
                SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
                String strVaultEditScreen$lambda$11 = VaultScreensKt.VaultEditScreen$lambda$11(this.$secret$delegate);
                $composer.startReplaceGroup(256434176);
                ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
                final MutableState<String> mutableState3 = this.$secret$delegate;
                Object it$iv3 = $composer.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$1$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return VaultScreensKt.C00521.C00061.invoke$lambda$5$lambda$4(mutableState3, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                Function1 function1 = (Function1) it$iv3;
                $composer.endReplaceGroup();
                String strT2 = LangKt.t("密码 / Token / Cookie", "Password / token / cookie", $composer, 54);
                $composer.startReplaceGroup(256437514);
                ComposerKt.sourceInformation($composer, "150@7156L46");
                VaultEntry vaultEntry = this.$existing;
                boolean z = false;
                if (vaultEntry != null && vaultEntry.getHasSecret()) {
                    z = true;
                }
                String strT3 = z ? LangKt.t("已保存，留空则不修改", "Saved — leave blank to keep", $composer, 54) : null;
                $composer.endReplaceGroup();
                MibotControlsKt.m105GlassFieldllUQ5bY(strVaultEditScreen$lambda$11, function1, strT2, null, strT3, true, false, 0, 0, "password", $composer, 805503024, 456);
                SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
                String strVaultEditScreen$lambda$17 = VaultScreensKt.VaultEditScreen$lambda$17(this.$notes$delegate);
                $composer.startReplaceGroup(256445791);
                ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
                final MutableState<String> mutableState4 = this.$notes$delegate;
                Object it$iv4 = $composer.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function1() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$1$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return VaultScreensKt.C00521.C00061.invoke$lambda$7$lambda$6(mutableState4, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer.endReplaceGroup();
                MibotControlsKt.m105GlassFieldllUQ5bY(strVaultEditScreen$lambda$17, (Function1) it$iv4, LangKt.t("备注", "Notes", $composer, 54), null, null, false, false, 2, 0, null, $composer, 14155824, 824);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState $username$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VaultScreensKt.VaultEditScreen$lambda$6($username$delegate, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(MutableState $secret$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VaultScreensKt.VaultEditScreen$lambda$12($secret$delegate, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6(MutableState $notes$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VaultScreensKt.VaultEditScreen$lambda$18($notes$delegate, it);
                return Unit.INSTANCE;
            }
        }

        public final void invoke(ColumnScope $this$MibotScaffold, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 function0;
            Function0 function1;
            Function0 factory$iv$iv$iv2;
            Object value$iv;
            Function0 factory$iv$iv$iv3;
            int i;
            String str;
            String str2;
            Intrinsics.checkNotNullParameter($this$MibotScaffold, "$this$MibotScaffold");
            ComposerKt.sourceInformation($composer, "C142@6427L18,142@6408L38,143@6497L964,143@6455L1006,156@7484L102,156@7470L117,158@7616L19,158@7597L39,159@7698L17,159@7645L70,160@7724L27,161@7760L170,165@7959L29,165@7940L49,166@8008L700,166@7998L710,178@8792L19,178@8773L165,179@8957L523,179@8947L533,188@9509L23,188@9490L175,189@9684L174,189@9674L184,193@9887L31,193@9868L51,195@9965L23,197@10078L68,194@9928L218,198@10168L14,208@11089L1072,227@12184L328,227@12170L343,232@12523L18,233@12550L708:VaultScreens.kt#dw0oft");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(306409460, $changed, -1, "com.openminis.app.mibot.vault.VaultEditScreen.<anonymous> (VaultScreens.kt:142)");
            }
            MibotUiKt.MibotSectionHeader(LangKt.t("账号", "Account", $composer, 54), null, null, $composer, 0, 6);
            MibotUiKt.MibotCard(null, null, PaddingKt.PaddingValues-0680j_4(Dp.constructor-impl(14)), ComposableLambdaKt.rememberComposableLambda(-44610895, true, new C00061(this.$existing, this.$site$delegate, this.$username$delegate, this.$secret$delegate, this.$notes$delegate), $composer, 54), $composer, 3456, 3);
            MibotUiKt.MibotFootnote(LangKt.t("可用系统自动填充（密码管理器）直接填入账号和密码。", "Your Autofill / password manager can fill the username and password.", $composer, 54), $composer, 0);
            MibotUiKt.MibotSectionHeader(LangKt.t("分类", "Category", $composer, 54), null, null, $composer, 0, 6);
            List<String> defaults = VaultCategories.INSTANCE.getDefaults();
            String strVaultEditScreen$lambda$8 = VaultScreensKt.VaultEditScreen$lambda$8(this.$category$delegate);
            $composer.startReplaceGroup(-59220573);
            ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
            final MutableState<String> mutableState = this.$category$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return VaultScreensKt.C00521.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotFilterChips(defaults, strVaultEditScreen$lambda$8, (Function1) it$iv, $composer, 384);
            SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(14), 0.0f, 2, (Object) null);
            final MutableState<String> mutableState2 = this.$category$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -639680851, "C162@7871L17,162@7890L29,162@7850L70:VaultScreens.kt#dw0oft");
            String strVaultEditScreen$lambda$9 = VaultScreensKt.VaultEditScreen$lambda$8(mutableState2);
            $composer.startReplaceGroup(256461378);
            ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
            Object value$iv3 = $composer.rememberedValue();
            if (value$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = new Function1() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return VaultScreensKt.C00521.invoke$lambda$4$lambda$3$lambda$2(mutableState2, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
            }
            $composer.endReplaceGroup();
            MibotControlsKt.m105GlassFieldllUQ5bY(strVaultEditScreen$lambda$9, (Function1) value$iv3, LangKt.t("自定义分类", "Custom category", $composer, 54), null, null, false, false, 0, 0, null, $composer, 48, 1016);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            MibotUiKt.MibotSectionHeader(LangKt.t("AI 使用权限", "AI permission", $composer, 54), null, null, $composer, 0, 6);
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(230397544, true, new AnonymousClass4(this.$permission$delegate), $composer, 54), $composer, 3072, 7);
            String strT = LangKt.t("成员身份", "Member", $composer, 54);
            $composer.startReplaceGroup(-59184416);
            ComposerKt.sourceInformation($composer, "178@8847L16");
            String strT2 = VaultScreensKt.VaultEditScreen$lambda$23(this.$member$delegate) != null ? LangKt.t("清除", "Clear", $composer, 54) : null;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-59182523);
            ComposerKt.sourceInformation($composer, "178@8908L17");
            if (VaultScreensKt.VaultEditScreen$lambda$23(this.$member$delegate) != null) {
                $composer.startReplaceGroup(-59181853);
                ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
                final MutableState<String> mutableState3 = this.$member$delegate;
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return VaultScreensKt.C00521.invoke$lambda$6$lambda$5(mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv2 = value$iv4;
                }
                $composer.endReplaceGroup();
                function0 = (Function0) it$iv2;
            } else {
                function0 = null;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotSectionHeader(strT, strT2, function0, $composer, 0, 0);
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(402811625, true, new AnonymousClass6(this.$member$delegate), $composer, 54), $composer, 3072, 7);
            String strT3 = LangKt.t("账号归属身份", "Identity", $composer, 54);
            $composer.startReplaceGroup(-59161342);
            ComposerKt.sourceInformation($composer, "188@9570L16");
            String strT4 = VaultScreensKt.VaultEditScreen$lambda$26(this.$identity$delegate) != null ? LangKt.t("清除", "Clear", $composer, 54) : null;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-59159383);
            ComposerKt.sourceInformation($composer, "188@9633L19");
            if (VaultScreensKt.VaultEditScreen$lambda$26(this.$identity$delegate) != null) {
                $composer.startReplaceGroup(-59158651);
                ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
                final MutableState<String> mutableState4 = this.$identity$delegate;
                Object it$iv3 = $composer.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return VaultScreensKt.C00521.invoke$lambda$8$lambda$7(mutableState4);
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                    it$iv3 = value$iv5;
                }
                $composer.endReplaceGroup();
                function1 = (Function0) it$iv3;
            } else {
                function1 = null;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotSectionHeader(strT3, strT4, function1, $composer, 0, 0);
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(575225706, true, new AnonymousClass8(this.$identity$delegate), $composer, 54), $composer, 3072, 7);
            MibotUiKt.MibotSectionHeader(LangKt.t("状态与签到", "Status & check-in", $composer, 54), null, null, $composer, 0, 6);
            List listListOf = CollectionsKt.listOf(LangKt.t("自动匹配", "Auto-match", $composer, 54));
            Iterable $this$map$iv = this.$manifests;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                VaultSites.Manifest it = (VaultSites.Manifest) item$iv$iv;
                destination$iv$iv.add(it.getId());
                $this$map$iv = $this$map$iv;
            }
            List listPlus = CollectionsKt.plus(listListOf, (List) destination$iv$iv);
            String strVaultEditScreen$lambda$29 = VaultScreensKt.VaultEditScreen$lambda$29(this.$manifestId$delegate);
            $composer.startReplaceGroup(-59145961);
            ComposerKt.sourceInformation($composer, "196@10043L23");
            if (strVaultEditScreen$lambda$29 == null) {
                strVaultEditScreen$lambda$29 = LangKt.t("自动匹配", "Auto-match", $composer, 54);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-59144362);
            ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$manifests);
            final List<VaultSites.Manifest> list = this.$manifests;
            final MutableState<String> mutableState5 = this.$manifestId$delegate;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return VaultScreensKt.C00521.invoke$lambda$12$lambda$11(list, mutableState5, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
                it$iv4 = value$iv6;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotFilterChips(listPlus, strVaultEditScreen$lambda$29, (Function1) it$iv4, $composer, 0);
            final Map<String, String> mapStatusLabels = VaultScreensKt.statusLabels($composer, 0);
            VaultEntry vaultEntry = this.$current;
            VaultStatus status = vaultEntry != null ? vaultEntry.getStatus() : null;
            $composer.startReplaceGroup(-59139398);
            ComposerKt.sourceInformation($composer, "*200@10274L766,200@10232L808,206@11053L17");
            if (status != null) {
                final VaultStatus st = status;
                MibotUiKt.MibotCard(null, null, PaddingKt.PaddingValues-0680j_4(Dp.constructor-impl(16)), ComposableLambdaKt.rememberComposableLambda(752126288, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$11$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$MibotCard, Composer $composer2, int $changed2) {
                        Composer composer = $composer2;
                        Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation(composer, "C*204@10849L22,204@10995L11,204@10844L180:VaultScreens.kt#dw0oft");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(752126288, $changed2, -1, "com.openminis.app.mibot.vault.VaultEditScreen.<anonymous>.<anonymous>.<anonymous> (VaultScreens.kt:201)");
                            }
                            composer.startReplaceGroup(-2045916101);
                            ComposerKt.sourceInformation(composer, "*201@10426L11,201@10331L117");
                            Iterable $this$forEach$iv = st.summary(mapStatusLabels);
                            for (Object element$iv : $this$forEach$iv) {
                                Pair pair = (Pair) element$iv;
                                String k = (String) pair.component1();
                                String v = (String) pair.component2();
                                TextKt.Text--4IGK_g(k + "  " + v, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.m163getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                                composer = $composer2;
                            }
                            $composer2.endReplaceGroup();
                            $composer2.startReplaceGroup(-2045911064);
                            ComposerKt.sourceInformation($composer2, "202@10494L21,202@10622L11,202@10489L162");
                            if (st.getUpdatedAt() > 0) {
                                TextKt.Text--4IGK_g(LangKt.t("更新于 ", "Updated ", $composer2, 54) + VaultScreensKt.ago(st.getUpdatedAt()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.m170getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                            }
                            $composer2.endReplaceGroup();
                            String it2 = st.getError();
                            $composer2.startReplaceGroup(-2045904376);
                            ComposerKt.sourceInformation($composer2, "*203@10778L11,203@10684L112");
                            if (it2 != null) {
                                TextKt.Text--4IGK_g(it2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU(), MibotType.INSTANCE.m170getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                                Unit unit = Unit.INSTANCE;
                            }
                            $composer2.endReplaceGroup();
                            String it3 = st.getLastCheckinMessage();
                            if (it3 != null) {
                                VaultStatus vaultStatus = st;
                                TextKt.Text--4IGK_g(LangKt.t("签到：", "Check-in: ", $composer2, 54) + it3 + " · " + VaultScreensKt.ago(vaultStatus.getLastCheckinAt()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.m170getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 3456, 3);
                MibotUiKt.m182MibotSpacerkHDZbjc(Dp.constructor-impl(8), $composer, 6, 0);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            final Context context = this.$ctx;
            final VaultEntry vaultEntry2 = this.$existing;
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<String> mutableState6 = this.$site$delegate;
            final MutableState<String> mutableState7 = this.$username$delegate;
            final MutableState<String> mutableState8 = this.$category$delegate;
            final MutableState<String> mutableState9 = this.$notes$delegate;
            final MutableState<VaultPermission> mutableState10 = this.$permission$delegate;
            final MutableState<String> mutableState11 = this.$member$delegate;
            final MutableState<String> mutableState12 = this.$identity$delegate;
            final MutableState<String> mutableState13 = this.$manifestId$delegate;
            final MutableState<String> mutableState14 = this.$secret$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv2 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i5 = ((54 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2418 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -636288056, "C209@11225L20,209@11303L256,209@11213L347,216@11585L19,216@11662L488,216@11573L578:VaultScreens.kt#dw0oft");
            String strT5 = LangKt.t("刷新状态", "Refresh", $composer, 54);
            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u2418, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer.startReplaceGroup(256571441);
            ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(context) | $composer.changed(vaultEntry2) | $composer.changedInstance(coroutineScope);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return VaultScreensKt.C00521.invoke$lambda$18$lambda$15$lambda$14(coroutineScope, context, vaultEntry2, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv5;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(strT5, (Function0) value$iv, modifierWeight$default, false, true, false, $composer, 24576, 40);
            String strT6 = LangKt.t("签到", "Check in", $composer, 54);
            Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u2418, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer.startReplaceGroup(256583161);
            ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(context) | $composer.changed(vaultEntry2) | $composer.changedInstance(coroutineScope);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return VaultScreensKt.C00521.invoke$lambda$18$lambda$17$lambda$16(coroutineScope, context, vaultEntry2, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14);
                    }
                };
                $composer.updateRememberedValue(value$iv7);
                it$iv6 = value$iv7;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(strT6, (Function0) it$iv6, modifierWeight$default2, false, true, false, $composer, 24576, 40);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            MibotUiKt.MibotFootnote(LangKt.t("状态/签到由站点清单定义（HTTP 接口 + JSON 路径，或网页手动签到）。AI 可用 vault site add 添加新站点。遇到验证码会标记为需要手动，绝不自动破解。", "Status/check-in come from site manifests (HTTP endpoint + JSON path, or manual web check-in). The AI can add sites with `vault site add`. Captchas are marked manual and never solved automatically.", $composer, 54), $composer, 0);
            MibotUiKt.m182MibotSpacerkHDZbjc(Dp.constructor-impl(20), $composer, 6, 0);
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            final VaultEntry vaultEntry3 = this.$existing;
            final Context context2 = this.$ctx;
            final Function0<Unit> function2 = this.$onBack;
            final MutableState<Boolean> mutableState15 = this.$confirmDelete$delegate;
            final MutableState<String> mutableState16 = this.$site$delegate;
            final MutableState<String> mutableState17 = this.$username$delegate;
            final MutableState<String> mutableState18 = this.$category$delegate;
            final MutableState<String> mutableState19 = this.$notes$delegate;
            final MutableState<VaultPermission> mutableState20 = this.$permission$delegate;
            final MutableState<String> mutableState21 = this.$member$delegate;
            final MutableState<String> mutableState22 = this.$identity$delegate;
            final MutableState<String> mutableState23 = this.$manifestId$delegate;
            final MutableState<String> mutableState24 = this.$secret$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv3 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i7 = ((54 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2423 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -634850028, "C242@13156L15,242@13215L32,242@13144L104:VaultScreens.kt#dw0oft");
            $composer.startReplaceGroup(256615514);
            ComposerKt.sourceInformation($composer, "235@12853L263,235@12714L403");
            if (vaultEntry3 != null) {
                if (VaultScreensKt.VaultEditScreen$lambda$32(mutableState15)) {
                    $composer.startReplaceGroup(256617356);
                    ComposerKt.sourceInformation($composer, "235@12745L27");
                    str = "确认删除";
                    str2 = "Confirm delete";
                    i = 54;
                } else {
                    i = 54;
                    $composer.startReplaceGroup(256618402);
                    ComposerKt.sourceInformation($composer, "235@12778L17");
                    str = "删除";
                    str2 = "Delete";
                }
                String strT7 = LangKt.t(str, str2, $composer, i);
                $composer.endReplaceGroup();
                Modifier modifierWeight$default3 = RowScope.weight$default($this$invoke_u24lambda_u2423, Modifier.Companion, 1.0f, false, 2, (Object) null);
                $composer.startReplaceGroup(256621048);
                ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
                boolean invalid$iv4 = $composer.changedInstance(context2) | $composer.changed(vaultEntry3) | $composer.changed(function2);
                Object it$iv7 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return VaultScreensKt.C00521.invoke$lambda$23$lambda$20$lambda$19(context2, vaultEntry3, function2, mutableState15);
                        }
                    };
                    $composer.updateRememberedValue(value$iv8);
                    it$iv7 = value$iv8;
                }
                $composer.endReplaceGroup();
                MibotUiKt.MibotButton(strT7, (Function0) it$iv7, modifierWeight$default3, false, true, false, $composer, 24576, 40);
            }
            $composer.endReplaceGroup();
            String strT8 = LangKt.t("保存", "Save", $composer, 54);
            Modifier modifierWeight$default4 = RowScope.weight$default($this$invoke_u24lambda_u2423, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer.startReplaceGroup(256632401);
            ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
            boolean invalid$iv5 = $composer.changedInstance(context2) | $composer.changed(vaultEntry3) | $composer.changed(function2);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv9 = new Function0() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$$ExternalSyntheticLambda8
                    public final Object invoke() {
                        return VaultScreensKt.C00521.invoke$lambda$23$lambda$22$lambda$21(function2, context2, vaultEntry3, mutableState16, mutableState17, mutableState18, mutableState19, mutableState20, mutableState21, mutableState22, mutableState23, mutableState24);
                    }
                };
                $composer.updateRememberedValue(value$iv9);
                it$iv8 = value$iv9;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(strT8, (Function0) it$iv8, modifierWeight$default4, false, false, false, $composer, 0, 56);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $category$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            VaultScreensKt.VaultEditScreen$lambda$9($category$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $category$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            VaultScreensKt.VaultEditScreen$lambda$9($category$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: VaultScreens.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<VaultPermission> $permission$delegate;

            /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$4$WhenMappings */
            /* JADX INFO: compiled from: VaultScreens.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[VaultPermission.values().length];
                    try {
                        iArr[VaultPermission.AUTO.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                    }
                    try {
                        iArr[VaultPermission.ASK.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                    }
                    try {
                        iArr[VaultPermission.DISABLED.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            AnonymousClass4(MutableState<VaultPermission> mutableState) {
                this.$permission$delegate = mutableState;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                Pair pair;
                Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C*173@8644L18,173@8579L105:VaultScreens.kt#dw0oft");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(230397544, $changed, -1, "com.openminis.app.mibot.vault.VaultEditScreen.<anonymous>.<anonymous> (VaultScreens.kt:167)");
                    }
                    Iterable $this$forEachIndexed$iv = VaultPermission.getEntries();
                    final MutableState<VaultPermission> mutableState = this.$permission$delegate;
                    int index$iv = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        int index$iv2 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        final VaultPermission p = (VaultPermission) item$iv;
                        int i = index$iv;
                        switch (WhenMappings.$EnumSwitchMapping$0[p.ordinal()]) {
                            case 1:
                                $composer.startReplaceGroup(-2045984894);
                                ComposerKt.sourceInformation($composer, "169@8162L30,169@8196L80");
                                pair = TuplesKt.to(LangKt.t("自动使用", "Use automatically", $composer, 54), LangKt.t("AI 可直接使用（高风险操作仍需确认）", "AI may use it directly (high-risk actions still ask)", $composer, 54));
                                $composer.endReplaceGroup();
                                break;
                            case 2:
                                $composer.startReplaceGroup(-2045979880);
                                ComposerKt.sourceInformation($composer, "170@8320L27,170@8351L41");
                                pair = TuplesKt.to(LangKt.t("每次询问", "Ask every time", $composer, 54), LangKt.t("每次使用前弹窗确认", "Confirm before each use", $composer, 54));
                                $composer.endReplaceGroup();
                                break;
                            case 3:
                                $composer.startReplaceGroup(-2045976008);
                                ComposerKt.sourceInformation($composer, "171@8441L19,171@8464L49");
                                pair = TuplesKt.to(LangKt.t("禁用", "Disabled", $composer, 54), LangKt.t("AI 不能使用此账号", "The AI cannot use this account", $composer, 54));
                                $composer.endReplaceGroup();
                                break;
                            default:
                                $composer.startReplaceGroup(-2045986344);
                                $composer.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                        }
                        String title = (String) pair.component1();
                        String desc = (String) pair.component2();
                        boolean z = VaultScreensKt.VaultEditScreen$lambda$20(mutableState) == p;
                        $composer.startReplaceGroup(-2045969566);
                        ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(p);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$4$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return VaultScreensKt.C00521.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(p, mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        Function0 function0 = (Function0) it$iv;
                        $composer.endReplaceGroup();
                        MibotControlsKt.MibotRadioRow(title, desc, z, function0, i < 2, $composer, 0, 0);
                        index$iv = index$iv2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(VaultPermission $p, MutableState $permission$delegate) {
                VaultScreensKt.VaultEditScreen$lambda$21($permission$delegate, $p);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: VaultScreens.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $member$delegate;

            AnonymousClass6(MutableState<String> mutableState) {
                this.$member$delegate = mutableState;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C180@9003L15,180@9022L30,181@9081L14,181@9099L36,182@9165L17,182@9186L42,*184@9404L14,184@9331L125:VaultScreens.kt#dw0oft");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(402811625, $changed, -1, "com.openminis.app.mibot.vault.VaultEditScreen.<anonymous>.<anonymous> (VaultScreens.kt:180)");
                }
                List members = CollectionsKt.listOf(new Pair[]{TuplesKt.to("mine", TuplesKt.to(LangKt.t("我的", "Mine", $composer, 54), LangKt.t("本人所有账号", "My own accounts", $composer, 54))), TuplesKt.to("cue", TuplesKt.to(LangKt.t("待定", "Cue", $composer, 54), LangKt.t("尚未归属，待确认", "Unassigned, pending", $composer, 54))), TuplesKt.to("hark", TuplesKt.to(LangKt.t("Hark", "Hark", $composer, 54), LangKt.t("harkbox 来源账号", "Accounts from harkbox", $composer, 54)))});
                List $this$forEachIndexed$iv = members;
                final MutableState<String> mutableState = this.$member$delegate;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Pair pair = (Pair) item$iv;
                    int i = index$iv;
                    final String v = (String) pair.component1();
                    Pair pair2 = (Pair) pair.component2();
                    String str = (String) pair2.getFirst();
                    String str2 = (String) pair2.getSecond();
                    boolean zAreEqual = Intrinsics.areEqual(VaultScreensKt.VaultEditScreen$lambda$23(mutableState), v);
                    $composer.startReplaceGroup(-2045945250);
                    ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(v);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$6$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return VaultScreensKt.C00521.AnonymousClass6.invoke$lambda$2$lambda$1$lambda$0(v, mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function0 function0 = (Function0) it$iv;
                    $composer.endReplaceGroup();
                    MibotControlsKt.MibotRadioRow(str, str2, zAreEqual, function0, i < CollectionsKt.getLastIndex(members), $composer, 0, 0);
                    mutableState = mutableState;
                    index$iv = index$iv2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(String $v, MutableState $member$delegate) {
                VaultScreensKt.VaultEditScreen$lambda$24($member$delegate, $v);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(MutableState $member$delegate) {
            VaultScreensKt.VaultEditScreen$lambda$24($member$delegate, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$8, reason: invalid class name */
        /* JADX INFO: compiled from: VaultScreens.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass8 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $identity$delegate;

            AnonymousClass8(MutableState<String> mutableState) {
                this.$identity$delegate = mutableState;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState $identity$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VaultScreensKt.VaultEditScreen$lambda$27($identity$delegate, it);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C190@9756L17,190@9775L72,190@9729L119:VaultScreens.kt#dw0oft");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(575225706, $changed, -1, "com.openminis.app.mibot.vault.VaultEditScreen.<anonymous>.<anonymous> (VaultScreens.kt:190)");
                    }
                    String strVaultEditScreen$lambda$26 = VaultScreensKt.VaultEditScreen$lambda$26(this.$identity$delegate);
                    if (strVaultEditScreen$lambda$26 == null) {
                        strVaultEditScreen$lambda$26 = "";
                    }
                    $composer.startReplaceGroup(256521698);
                    ComposerKt.sourceInformation($composer, "CC(remember):VaultScreens.kt#9igjgp");
                    final MutableState<String> mutableState = this.$identity$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$8$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return VaultScreensKt.C00521.AnonymousClass8.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    MibotControlsKt.m105GlassFieldllUQ5bY(strVaultEditScreen$lambda$26, (Function1) it$iv, LangKt.t("如 dl1991 / ddfc1991（多号标注）", "e.g. dl1991 / ddfc1991 (multi-account)", $composer, 54), null, null, false, false, 0, 0, null, $composer, 48, 1016);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(MutableState $identity$delegate) {
            VaultScreensKt.VaultEditScreen$lambda$27($identity$delegate, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$11(List $manifests, MutableState $manifestId$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            List $this$any$iv = $manifests;
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    VaultSites.Manifest m = (VaultSites.Manifest) element$iv;
                    if (Intrinsics.areEqual(m.getId(), it)) {
                        z = true;
                        break;
                    }
                }
            }
            VaultScreensKt.VaultEditScreen$lambda$30($manifestId$delegate, z ? it : null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$15$lambda$14(CoroutineScope $scope, Context $ctx, VaultEntry $existing, MutableState $site$delegate, MutableState $username$delegate, MutableState $category$delegate, MutableState $notes$delegate, MutableState $permission$delegate, MutableState $member$delegate, MutableState $identity$delegate, MutableState $manifestId$delegate, MutableState $secret$delegate) {
            VaultEntry e = VaultScreensKt.VaultEditScreen$save($ctx, $existing, $site$delegate, $username$delegate, $category$delegate, $notes$delegate, $permission$delegate, $member$delegate, $identity$delegate, $manifestId$delegate, $secret$delegate);
            if (e == null) {
                return Unit.INSTANCE;
            }
            BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new VaultScreensKt$VaultEditScreen$1$12$1$1$1($ctx, e, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$16(CoroutineScope $scope, Context $ctx, VaultEntry $existing, MutableState $site$delegate, MutableState $username$delegate, MutableState $category$delegate, MutableState $notes$delegate, MutableState $permission$delegate, MutableState $member$delegate, MutableState $identity$delegate, MutableState $manifestId$delegate, MutableState $secret$delegate) {
            VaultEntry e = VaultScreensKt.VaultEditScreen$save($ctx, $existing, $site$delegate, $username$delegate, $category$delegate, $notes$delegate, $permission$delegate, $member$delegate, $identity$delegate, $manifestId$delegate, $secret$delegate);
            if (e == null) {
                return Unit.INSTANCE;
            }
            BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new VaultScreensKt$VaultEditScreen$1$12$2$1$1($ctx, e, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$20$lambda$19(Context $ctx, VaultEntry $existing, Function0 $onBack, MutableState $confirmDelete$delegate) {
            if (!VaultScreensKt.VaultEditScreen$lambda$32($confirmDelete$delegate)) {
                VaultScreensKt.VaultEditScreen$lambda$33($confirmDelete$delegate, true);
                return Unit.INSTANCE;
            }
            VaultStore.INSTANCE.log($ctx, $existing, MainScreenWatch.KEY_USER, "delete", "ok");
            VaultStore.INSTANCE.delete($ctx, $existing.getId());
            $onBack.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$22$lambda$21(Function0 $onBack, Context $ctx, VaultEntry $existing, MutableState $site$delegate, MutableState $username$delegate, MutableState $category$delegate, MutableState $notes$delegate, MutableState $permission$delegate, MutableState $member$delegate, MutableState $identity$delegate, MutableState $manifestId$delegate, MutableState $secret$delegate) {
            if (VaultScreensKt.VaultEditScreen$save($ctx, $existing, $site$delegate, $username$delegate, $category$delegate, $notes$delegate, $permission$delegate, $member$delegate, $identity$delegate, $manifestId$delegate, $secret$delegate) != null) {
                $onBack.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    public static final void VaultAuditScreen(final Function0<Unit> function0, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-70396707);
        ComposerKt.sourceInformation($composer2, "C(VaultAuditScreen)249@13350L7,250@13376L34,250@13411L16,251@13454L22,251@13495L934,251@13432L997:VaultScreens.kt#dw0oft");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-70396707, $dirty2, -1, "com.openminis.app.mibot.vault.VaultAuditScreen (VaultScreens.kt:248)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            $composer2.startReplaceGroup(843373036);
            ComposerKt.sourceInformation($composer2, "CC(remember):VaultScreens.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = VaultStore.INSTANCE.audit(ctx);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            final State events$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv, (CoroutineContext) null, $composer2, 0, 1);
            MibotUiKt.m181MibotScaffoldWHejsw(LangKt.t("使用记录", "Audit log", $composer2, 54), function0, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1751188388, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.vault.VaultScreensKt.VaultAuditScreen.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$MibotScaffold, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$MibotScaffold, "$this$MibotScaffold");
                    ComposerKt.sourceInformation($composer3, "C:VaultScreens.kt#dw0oft");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1751188388, $changed2, -1, "com.openminis.app.mibot.vault.VaultAuditScreen.<anonymous> (VaultScreens.kt:252)");
                        }
                        if (VaultScreensKt.VaultAuditScreen$lambda$43(events$delegate).isEmpty()) {
                            $composer3.startReplaceGroup(-1604701617);
                            ComposerKt.sourceInformation($composer3, "253@13541L18,254@13586L36,254@13572L51");
                            MibotUiKt.m182MibotSpacerkHDZbjc(Dp.constructor-impl(20), $composer3, 6, 0);
                            MibotUiKt.MibotFootnote(LangKt.t("还没有使用记录。", "Nothing logged yet.", $composer3, 54), $composer3, 0);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-1604569495);
                            ComposerKt.sourceInformation($composer3, "256@13653L17,257@13693L720,257@13683L730");
                            MibotUiKt.m182MibotSpacerkHDZbjc(Dp.constructor-impl(8), $composer3, 6, 0);
                            final State<List<VaultAuditEvent>> state = events$delegate;
                            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1478000515, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.vault.VaultScreensKt.VaultAuditScreen.1.1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                /* JADX WARN: Code duplicated, block: B:33:0x0099  */
                                /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
                                /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
                                public final void invoke(ColumnScope $this$MibotCard, Composer $composer4, int $changed3) {
                                    ChipKind chipKind;
                                    Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                                    ComposerKt.sourceInformation($composer4, "C*270@14327L31,265@14060L321:VaultScreens.kt#dw0oft");
                                    if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                        $composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1478000515, $changed3, -1, "com.openminis.app.mibot.vault.VaultAuditScreen.<anonymous>.<anonymous> (VaultScreens.kt:258)");
                                    }
                                    Iterable $this$forEachIndexed$iv = CollectionsKt.take(VaultScreensKt.VaultAuditScreen$lambda$43(state), 200);
                                    State<List<VaultAuditEvent>> state2 = state;
                                    int index$iv = 0;
                                    for (Object item$iv : $this$forEachIndexed$iv) {
                                        int index$iv2 = index$iv + 1;
                                        if (index$iv < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        final VaultAuditEvent ev = (VaultAuditEvent) item$iv;
                                        int i = index$iv;
                                        switch (ev.getResult()) {
                                            case "denied":
                                                chipKind = ChipKind.WARN;
                                                break;
                                            case "allowed":
                                            case "ok":
                                                chipKind = ChipKind.OK;
                                                break;
                                            case "error":
                                                chipKind = ChipKind.ERR;
                                                break;
                                            case "disabled":
                                                chipKind = ChipKind.WARN;
                                                break;
                                            default:
                                                chipKind = ChipKind.NEUTRAL;
                                                break;
                                        }
                                        final ChipKind kind = chipKind;
                                        MibotUiKt.m180MibotRow8r3B23s(ev.getLabel(), ev.getActor() + " · " + ev.getAction() + "\n" + VaultScreensKt.ago(ev.getAt()), null, 0L, null, i < VaultScreensKt.VaultAuditScreen$lambda$43(state2).size() - 1, ComposableLambdaKt.rememberComposableLambda(1012298985, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$VaultAuditScreen$1$1$1$1
                                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                                invoke((Composer) p1, ((Number) p2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                            public final void invoke(Composer $composer5, int $changed4) throws NoWhenBranchMatchedException {
                                                ComposerKt.sourceInformation($composer5, "C270@14329L27:VaultScreens.kt#dw0oft");
                                                if (($changed4 & 3) == 2 && $composer5.getSkipping()) {
                                                    $composer5.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1012298985, $changed4, -1, "com.openminis.app.mibot.vault.VaultAuditScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VaultScreens.kt:270)");
                                                }
                                                MibotUiKt.StatusChip(ev.getResult(), kind, $composer5, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, $composer4, 54), false, $composer4, 14155776, 28);
                                        index$iv = index$iv2;
                                        state2 = state2;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer3, 54), $composer3, 3072, 7);
                            $composer3.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 196608, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.vault.VaultScreensKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return VaultScreensKt.VaultAuditScreen$lambda$44(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<VaultAuditEvent> VaultAuditScreen$lambda$43(State<? extends List<VaultAuditEvent>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }
}
