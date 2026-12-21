package com.openminis.app.ui.chat;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.BoltKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.MemoryKt;
import androidx.compose.material.icons.filled.RadioButtonUncheckedKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.ui.components.FitOrWrapLineKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.ModelEntryPickerKt;
import com.openminis.app.ui.components.ModelSearch;
import com.openminis.app.ui.components.ModelSearchKt;
import com.openminis.app.ui.components.QuickTestSheetKt;
import com.openminis.app.ui.components.SheetScrollGuardKt;
import com.openminis.app.ui.quota.ProviderQuotaSectionKt;
import com.openminis.app.ui.quota.QuotaPickerHintsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ChatModelPickerSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001aÒ\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00132%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000eH\u0001¢\u0006\u0002\u0010\u0019\u001a4\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\u0015\b\u0002\u0010\u001d\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013¢\u0006\u0002\b\u001eH\u0003¢\u0006\u0002\u0010\u001f\u001a'\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010%\u001a\u001b\u0010&\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0003¢\u0006\u0002\u0010(\u001a\u0017\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0002\u0010-¨\u0006.²\u0006\n\u0010/\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\u0010\u00100\u001a\b\u0012\u0004\u0012\u00020\u000601X\u008a\u008e\u0002²\u0006\u0010\u00102\u001a\b\u0012\u0004\u0012\u00020\u000601X\u008a\u008e\u0002²\u0006\f\u00103\u001a\u0004\u0018\u00010\"X\u008a\u008e\u0002²\u0006\f\u00104\u001a\u0004\u0018\u00010\u0006X\u008a\u008e\u0002²\u0006\u0012\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\u001cX\u008a\u0084\u0002"}, d2 = {"ModelPickerSheet", "", "groups", "", "Lcom/openminis/app/data/model/ModelGroup;", "selectedGroupId", "", "activeEntryId", "defaultPrimaryGroupId", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onSelectGroup", "Lkotlin/Function1;", "onSelectGroupEntry", "Lkotlin/Function2;", "onSelectEntry", "onDismiss", "Lkotlin/Function0;", "onEditGroups", "onEditProvider", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "instanceId", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/ProviderConfig;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "ModelNameWithActiveBadge", "showActiveBadge", "", "quotaPill", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ProviderEntryRowText", "entry", "Lcom/openminis/app/data/model/ModelEntry;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/openminis/app/data/model/ModelEntry;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "QuickTestButton", "onClick", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "providerDotColor", "Landroidx/compose/ui/graphics/Color;", "providerType", "Lcom/openminis/app/data/model/ProviderType;", "(Lcom/openminis/app/data/model/ProviderType;)J", "app_githubDebug", "searchText", "expandedGroupIds", "", "collapsedInstanceIds", "quickTestEntry", "quotaSheetInstanceId", "searchResult", "Lcom/openminis/app/ui/components/ModelSearch$Result;", "Lcom/openminis/app/data/model/ProviderInstance;", "selectedGroupRowTop", "", "selectedGroupRowOnScreen", "showJumpButton"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatModelPickerSheetKt {

    /* JADX INFO: compiled from: ChatModelPickerSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.anthropic.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.gemini.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.openAI.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ProviderType.openRouter.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ProviderType.xAI.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ProviderType.kimiCode.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ProviderType.githubCopilot.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[ProviderType.openAIResponses.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[ProviderType.antigravity.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[ProviderType.unsupported.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelNameWithActiveBadge$lambda$42(String str, boolean z, Function2 function2, int i, int i2, Composer composer, int i3) {
        ModelNameWithActiveBadge(str, z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPickerSheet$lambda$41(List list, String str, String str2, String str3, ProviderConfig providerConfig, ProviderRepository providerRepository, Function1 function1, Function2 function2, Function1 function3, Function0 function0, Function0 function4, Function1 function5, int i, int i2, int i3, Composer composer, int i4) {
        ModelPickerSheet(list, str, str2, str3, providerConfig, providerRepository, function1, function2, function3, function0, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderEntryRowText$lambda$44(ModelEntry modelEntry, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ProviderEntryRowText(modelEntry, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickTestButton$lambda$46(Function0 function0, int i, Composer composer, int i2) {
        QuickTestButton(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0145  */
    /* JADX WARN: Code duplicated, block: B:103:0x014b  */
    /* JADX WARN: Code duplicated, block: B:104:0x014e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0156  */
    /* JADX WARN: Code duplicated, block: B:108:0x015b  */
    /* JADX WARN: Code duplicated, block: B:110:0x015f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0167  */
    /* JADX WARN: Code duplicated, block: B:113:0x016a  */
    /* JADX WARN: Code duplicated, block: B:115:0x016f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0175  */
    /* JADX WARN: Code duplicated, block: B:119:0x017a  */
    /* JADX WARN: Code duplicated, block: B:121:0x017e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0187  */
    /* JADX WARN: Code duplicated, block: B:126:0x018c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0198  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:139:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:150:0x022c  */
    /* JADX WARN: Code duplicated, block: B:151:0x023e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0268  */
    /* JADX WARN: Code duplicated, block: B:155:0x027b  */
    /* JADX WARN: Code duplicated, block: B:158:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:162:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:166:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:169:0x030b  */
    /* JADX WARN: Code duplicated, block: B:171:0x031d  */
    /* JADX WARN: Code duplicated, block: B:176:0x034a A[LOOP:7: B:174:0x0344->B:176:0x034a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:180:0x038b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0399 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:189:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:192:0x040c  */
    /* JADX WARN: Code duplicated, block: B:193:0x041e  */
    /* JADX WARN: Code duplicated, block: B:196:0x046c  */
    /* JADX WARN: Code duplicated, block: B:200:0x0479  */
    /* JADX WARN: Code duplicated, block: B:202:0x0484  */
    /* JADX WARN: Code duplicated, block: B:203:0x0487  */
    /* JADX WARN: Code duplicated, block: B:205:0x048b  */
    /* JADX WARN: Code duplicated, block: B:206:0x0493  */
    /* JADX WARN: Code duplicated, block: B:209:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:211:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:212:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:214:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:215:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:221:0x0512  */
    /* JADX WARN: Code duplicated, block: B:225:0x0523 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:0x0554  */
    /* JADX WARN: Code duplicated, block: B:231:0x057a  */
    /* JADX WARN: Code duplicated, block: B:232:0x058e  */
    /* JADX WARN: Code duplicated, block: B:237:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:239:0x05de  */
    /* JADX WARN: Code duplicated, block: B:244:0x060a  */
    /* JADX WARN: Code duplicated, block: B:246:0x0622  */
    /* JADX WARN: Code duplicated, block: B:251:0x0650  */
    /* JADX WARN: Code duplicated, block: B:253:0x0668  */
    /* JADX WARN: Code duplicated, block: B:258:0x069d  */
    /* JADX WARN: Code duplicated, block: B:259:0x06af  */
    /* JADX WARN: Code duplicated, block: B:262:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:266:0x06e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:270:0x0709  */
    /* JADX WARN: Code duplicated, block: B:271:0x070b  */
    /* JADX WARN: Code duplicated, block: B:274:0x070f  */
    /* JADX WARN: Code duplicated, block: B:281:0x0738 A[LOOP:0: B:279:0x0732->B:281:0x0738, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:283:0x0765  */
    /* JADX WARN: Code duplicated, block: B:286:0x076f  */
    /* JADX WARN: Code duplicated, block: B:288:0x077a  */
    /* JADX WARN: Code duplicated, block: B:289:0x077c  */
    /* JADX WARN: Code duplicated, block: B:291:0x077f  */
    /* JADX WARN: Code duplicated, block: B:294:0x0787  */
    /* JADX WARN: Code duplicated, block: B:296:0x078a  */
    /* JADX WARN: Code duplicated, block: B:297:0x078d  */
    /* JADX WARN: Code duplicated, block: B:300:0x081e  */
    /* JADX WARN: Code duplicated, block: B:301:0x0828  */
    /* JADX WARN: Code duplicated, block: B:303:0x0854  */
    /* JADX WARN: Code duplicated, block: B:304:0x0866  */
    /* JADX WARN: Code duplicated, block: B:308:0x089a  */
    /* JADX WARN: Code duplicated, block: B:309:0x089d  */
    /* JADX WARN: Code duplicated, block: B:311:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:312:0x08df  */
    /* JADX WARN: Code duplicated, block: B:316:0x0900  */
    /* JADX WARN: Code duplicated, block: B:319:0x0909  */
    /* JADX WARN: Code duplicated, block: B:320:0x093d  */
    /* JADX WARN: Code duplicated, block: B:328:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x0626 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x066b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x013c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0140  */
    public static final void ModelPickerSheet(final List<ModelGroup> groups, final String selectedGroupId, final String activeEntryId, final String defaultPrimaryGroupId, final ProviderConfig config, final ProviderRepository providerRepository, final Function1<? super String, Unit> onSelectGroup, final Function2<? super String, ? super String, Unit> onSelectGroupEntry, final Function1<? super String, Unit> onSelectEntry, final Function0<Unit> onDismiss, Function0<Unit> function0, Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int $changed1, final int i) {
        int i2;
        int $dirty;
        int $dirty2;
        int i3;
        int i4;
        Function0<Unit> function2;
        Function1<? super String, Unit> function3;
        Object it$iv;
        long openTime;
        ChatModelPickerSheetKt$ModelPickerSheet$1$1 value$iv;
        Object it$iv2;
        Object it$iv3;
        boolean invalid$iv;
        Object it$iv4;
        int i5;
        Collection destination$iv$iv;
        Collection destination$iv$iv2;
        ProviderInstance it;
        Set allInstanceIds;
        boolean invalid$iv2;
        Object it$iv5;
        Object it$iv6;
        final MutableState quickTestEntry$delegate;
        Object value$iv2;
        int i6;
        MutableState quotaSheetInstanceId$delegate;
        Composer $composer2;
        String query;
        boolean invalid$iv3;
        Object it$iv7;
        int i7;
        boolean z;
        Collection destination$iv$iv3;
        Object value$iv3;
        ModelGroup it2;
        boolean z2;
        boolean invalid$iv4;
        Object it$iv8;
        Sequence $this$groupBy$iv;
        int $i$f$groupBy;
        Map destination$iv$iv4;
        Map byInstance;
        Iterable $this$filter$iv;
        Collection destination$iv$iv5;
        Iterable $this$map$iv;
        Collection destination$iv$iv6;
        Collection destination$iv$iv7;
        Pair it3;
        List listEmptyList;
        ProviderInstance it4;
        String providerInstanceId;
        Object value$iv$iv$iv;
        Object answer$iv$iv$iv;
        List baseSections;
        Object it$iv9;
        MutableState searchResult$delegate;
        boolean invalid$iv5;
        Object it$iv10;
        boolean z3;
        List allInstancesWithEntries;
        ModelSearch.Result<ProviderInstance> resultModelPickerSheet$lambda$30;
        ModelSearch.Result<ProviderInstance> result;
        String id;
        Object value$iv4;
        final MutableState quotaSheetInstanceId$delegate2;
        boolean z4;
        ModelEntry entry;
        Object it$iv11;
        boolean z5;
        boolean z6;
        ModelSearch.Result<ProviderInstance> resultModelPickerSheet$lambda$31;
        Iterable sections;
        Iterable $this$map$iv2;
        int $i$f$map;
        Collection destination$iv$iv8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i8;
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(onSelectGroup, "onSelectGroup");
        Intrinsics.checkNotNullParameter(onSelectGroupEntry, "onSelectGroupEntry");
        Intrinsics.checkNotNullParameter(onSelectEntry, "onSelectEntry");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(2027477054);
        ComposerKt.sourceInformation($composer3, "C(ModelPickerSheet)P(3,11!1,2!1,10,8,9,7)305@15359L30,307@15416L309,307@15395L330,315@15749L31,316@15809L44,320@16095L95,323@16223L71,335@16731L46,338@16922L42,343@17238L34,346@17375L168,355@17835L337,371@18600L145,374@18786L575,374@18750L611,397@19765L59,423@21019L64726,395@19688L66057:ChatModelPickerSheet.kt#6dln9g");
        int $dirty3 = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty3 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty3 |= $composer3.changedInstance(groups) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty3 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty3 |= $composer3.changed(selectedGroupId) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty3 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty3 |= $composer3.changed(activeEntryId) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty3 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty3 |= $composer3.changed(defaultPrimaryGroupId) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty3 |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty3 |= $composer3.changedInstance(config) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty3 |= $composer3.changedInstance(providerRepository) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty3 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty3 |= $composer3.changedInstance(onSelectGroup) ? 1048576 : 524288;
        }
        if ((i & 128) != 0) {
            $dirty3 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty3 |= $composer3.changedInstance(onSelectGroupEntry) ? 8388608 : 4194304;
        }
        if ((i & 256) == 0) {
            i8 = (100663296 & $changed) == 0 ? $composer3.changedInstance(onSelectEntry) ? 67108864 : 33554432 : 100663296;
            if ((i & 512) != 0) {
                if ((805306368 & $changed) == 0) {
                    if ($composer3.changedInstance(onDismiss)) {
                        i2 = 536870912;
                    } else {
                        i2 = 268435456;
                    }
                }
                $dirty = $dirty3;
                $dirty2 = i & 1024;
                if ($dirty2 != 0) {
                    $dirty1 |= 6;
                } else if (($changed1 & 6) != 0) {
                    if ($composer3.changedInstance(function0)) {
                        i3 = 4;
                    } else {
                        i3 = 2;
                    }
                    $dirty1 |= i3;
                }
                i4 = i & 2048;
                if (i4 != 0) {
                    $dirty1 |= 48;
                } else if (($changed1 & 48) != 0) {
                    $dirty1 |= $composer3.changedInstance(function1) ? 32 : 16;
                }
                if (($dirty & 306783379) != 306783378 && ($dirty1 & 19) == 18 && $composer3.getSkipping()) {
                    $composer3.skipToGroupEnd();
                    function2 = function0;
                    function3 = function1;
                    $composer2 = $composer3;
                } else {
                    if ($dirty2 != 0) {
                        function2 = null;
                    } else {
                        function2 = function0;
                    }
                    if (i4 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2027477054, $dirty, $dirty1, "com.openminis.app.ui.chat.ModelPickerSheet (ChatModelPickerSheet.kt:304)");
                    }
                    $composer3.startReplaceGroup(-1892289064);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv5 = Long.valueOf(System.nanoTime());
                        $composer3.updateRememberedValue(value$iv5);
                        it$iv = value$iv5;
                    }
                    openTime = ((Number) it$iv).longValue();
                    $composer3.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                    $composer3.startReplaceGroup(-1892286961);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    value$iv = $composer3.rememberedValue();
                    if (value$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new ChatModelPickerSheetKt$ModelPickerSheet$1$1(openTime, null);
                        $composer3.updateRememberedValue(value$iv);
                    }
                    $composer3.endReplaceGroup();
                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 6);
                    $composer3.startReplaceGroup(-1892276583);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        $composer3.updateRememberedValue(value$iv6);
                        it$iv2 = value$iv6;
                    }
                    MutableState searchText$delegate = (MutableState) it$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1892274650);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    it$iv3 = $composer3.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                        $composer3.updateRememberedValue(value$iv7);
                        it$iv3 = value$iv7;
                    }
                    MutableState expandedGroupIds$delegate = (MutableState) it$iv3;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1892265447);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    invalid$iv = $composer3.changed(config);
                    it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                        i5 = 0;
                        Iterable $this$filter$iv2 = config.getInstances();
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv2) {
                            int i9 = i5;
                            it = (ProviderInstance) element$iv$iv;
                            if (it.isEnabled()) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                            i5 = i9;
                        }
                        Iterable $this$map$iv3 = (List) destination$iv$iv;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                        for (Object item$iv$iv : $this$map$iv3) {
                            ProviderInstance it5 = (ProviderInstance) item$iv$iv;
                            destination$iv$iv2.add(it5.getId());
                        }
                        Object value$iv8 = CollectionsKt.toSet((List) destination$iv$iv2);
                        $composer3.updateRememberedValue(value$iv8);
                        it$iv4 = value$iv8;
                    }
                    allInstanceIds = (Set) it$iv4;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1892261375);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    invalid$iv2 = $composer3.changed(allInstanceIds);
                    it$iv5 = $composer3.rememberedValue();
                    if (!invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                        MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(allInstanceIds, null, 2, null);
                        $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                        it$iv5 = mutableStateMutableStateOf$default;
                    }
                    MutableState collapsedInstanceIds$delegate = (MutableState) it$iv5;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1892245144);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    it$iv6 = $composer3.rememberedValue();
                    if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                        MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                        it$iv6 = mutableStateMutableStateOf$default2;
                    }
                    quickTestEntry$delegate = (MutableState) it$iv6;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1892239036);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    value$iv2 = $composer3.rememberedValue();
                    if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                        i6 = 2;
                        value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        $composer3.updateRememberedValue(value$iv2);
                    } else {
                        i6 = 2;
                    }
                    quotaSheetInstanceId$delegate = (MutableState) value$iv2;
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                    query = ModelSearchKt.rememberDebouncedQuery(ModelPickerSheet$lambda$3(searchText$delegate), 0L, $composer3, 0, 2);
                    $composer2.startReplaceGroup(-1892224414);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    invalid$iv3 = $composer2.changed(groups) | $composer2.changed(query);
                    it$iv7 = $composer2.rememberedValue();
                    if (invalid$iv3 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                        i7 = 0;
                        if (query.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            value$iv3 = groups;
                        } else {
                            List<ModelGroup> $this$filter$iv3 = groups;
                            destination$iv$iv3 = new ArrayList();
                            for (Object element$iv$iv2 : $this$filter$iv3) {
                                boolean invalid$iv6 = invalid$iv3;
                                it2 = (ModelGroup) element$iv$iv2;
                                int i10 = i7;
                                Object it$iv12 = it$iv7;
                                if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    destination$iv$iv3.add(element$iv$iv2);
                                }
                                invalid$iv3 = invalid$iv6;
                                i7 = i10;
                                it$iv7 = it$iv12;
                            }
                            value$iv3 = (List) destination$iv$iv3;
                        }
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv7 = value$iv3;
                    }
                    List filteredGroups = (List) it$iv7;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-1892209525);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    invalid$iv4 = $composer2.changed(config);
                    it$iv8 = $composer2.rememberedValue();
                    if (!invalid$iv4 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                        $this$groupBy$iv = SequencesKt.filter(CollectionsKt.asSequence(config.getModelEntries()), new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(ChatModelPickerSheetKt.ModelPickerSheet$lambda$27$lambda$22((ModelEntry) obj));
                            }
                        });
                        $i$f$groupBy = 0;
                        destination$iv$iv4 = new LinkedHashMap();
                        for (Object element$iv$iv3 : $this$groupBy$iv) {
                            Sequence $this$groupBy$iv2 = $this$groupBy$iv;
                            ModelEntry it6 = (ModelEntry) element$iv$iv3;
                            providerInstanceId = it6.getProviderInstanceId();
                            int $i$f$groupBy2 = $i$f$groupBy;
                            Object it$iv13 = it$iv8;
                            value$iv$iv$iv = destination$iv$iv4.get(providerInstanceId);
                            if (value$iv$iv$iv == null) {
                                answer$iv$iv$iv = new ArrayList();
                                destination$iv$iv4.put(providerInstanceId, answer$iv$iv$iv);
                            } else {
                                answer$iv$iv$iv = value$iv$iv$iv;
                            }
                            List list$iv$iv = (List) answer$iv$iv$iv;
                            list$iv$iv.add(element$iv$iv3);
                            $this$groupBy$iv = $this$groupBy$iv2;
                            it$iv8 = it$iv13;
                            $i$f$groupBy = $i$f$groupBy2;
                            allInstanceIds = allInstanceIds;
                        }
                        byInstance = destination$iv$iv4;
                        $this$filter$iv = config.getInstances();
                        destination$iv$iv5 = new ArrayList();
                        for (Object element$iv$iv4 : $this$filter$iv) {
                            Iterable $this$filter$iv4 = $this$filter$iv;
                            it4 = (ProviderInstance) element$iv$iv4;
                            if (it4.isEnabled()) {
                                destination$iv$iv5.add(element$iv$iv4);
                            }
                            $this$filter$iv = $this$filter$iv4;
                        }
                        $this$map$iv = (List) destination$iv$iv5;
                        destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv2 : $this$map$iv) {
                            ProviderInstance it7 = (ProviderInstance) item$iv$iv2;
                            Iterable $this$map$iv4 = $this$map$iv;
                            listEmptyList = (List) byInstance.get(it7.getId());
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            destination$iv$iv6.add(TuplesKt.to(it7, listEmptyList));
                            $this$map$iv = $this$map$iv4;
                        }
                        Iterable $this$filter$iv5 = (List) destination$iv$iv6;
                        destination$iv$iv7 = new ArrayList();
                        for (Object element$iv$iv5 : $this$filter$iv5) {
                            Map byInstance2 = byInstance;
                            it3 = (Pair) element$iv$iv5;
                            if (!((Collection) it3.getSecond()).isEmpty()) {
                                destination$iv$iv7.add(element$iv$iv5);
                            }
                            byInstance = byInstance2;
                        }
                        Object value$iv9 = (List) destination$iv$iv7;
                        $composer2.updateRememberedValue(value$iv9);
                        it$iv8 = value$iv9;
                    }
                    baseSections = (List) it$iv8;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-1892185237);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    it$iv9 = $composer2.rememberedValue();
                    if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                        MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        $composer2.updateRememberedValue(mutableStateMutableStateOf$default3);
                        it$iv9 = mutableStateMutableStateOf$default3;
                    }
                    searchResult$delegate = (MutableState) it$iv9;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-1892178855);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    invalid$iv5 = $composer2.changed(query) | $composer2.changedInstance(baseSections);
                    it$iv10 = $composer2.rememberedValue();
                    if (!invalid$iv5 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv10 = (Function2) new ChatModelPickerSheetKt$ModelPickerSheet$2$1(query, searchResult$delegate, baseSections, null);
                        $composer2.updateRememberedValue(value$iv10);
                        it$iv10 = value$iv10;
                    }
                    $composer2.endReplaceGroup();
                    EffectsKt.LaunchedEffect(baseSections, query, (Function2) it$iv10, $composer2, 0);
                    if (query.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 || (resultModelPickerSheet$lambda$31 = ModelPickerSheet$lambda$30(searchResult$delegate)) == null || (sections = resultModelPickerSheet$lambda$31.getSections()) == null) {
                        allInstancesWithEntries = baseSections;
                    } else {
                        $this$map$iv2 = sections;
                        $i$f$map = 0;
                        destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        for (Object item$iv$iv3 : $this$map$iv2) {
                            ModelSearch.Section it8 = (ModelSearch.Section) item$iv$iv3;
                            destination$iv$iv8.add(TuplesKt.to(it8.getKey(), it8.getEntries()));
                            $this$map$iv2 = $this$map$iv2;
                            $i$f$map = $i$f$map;
                        }
                        allInstancesWithEntries = (List) destination$iv$iv8;
                    }
                    resultModelPickerSheet$lambda$30 = ModelPickerSheet$lambda$30(searchResult$delegate);
                    if (resultModelPickerSheet$lambda$30 == null) {
                        result = null;
                    } else {
                        if (query.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5 || !resultModelPickerSheet$lambda$30.getTruncated()) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (z6) {
                            result = resultModelPickerSheet$lambda$30;
                        } else {
                            result = null;
                        }
                    }
                    SheetState sheetStateRememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2);
                    long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                    ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetStateRememberModalBottomSheetState, 0.0f, null, 0L, 0L, 0.0f, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10513getLambda1$app_githubDebug(), null, null, ComposableLambdaKt.rememberComposableLambda(1859669185, true, new AnonymousClass3(onDismiss, searchText$delegate, filteredGroups, selectedGroupId, allInstancesWithEntries, collapsedInstanceIds$delegate, activeEntryId, function2, defaultPrimaryGroupId, config, onSelectGroup, onSelectGroupEntry, function3, onSelectEntry, result, expandedGroupIds$delegate, quotaSheetInstanceId$delegate, quickTestEntry$delegate), $composer2, 54), $composer2, (($dirty >> 27) & 14) | 905969664, 384, 3322);
                    id = ModelPickerSheet$lambda$18(quotaSheetInstanceId$delegate);
                    $composer2.startReplaceGroup(-1890033347);
                    ComposerKt.sourceInformation($composer2, "");
                    if (id == null) {
                        z4 = false;
                    } else {
                        $composer2.startMovableGroup(-1647464798, id);
                        ComposerKt.sourceInformation($composer2, "1380@85961L31,1380@85915L78");
                        $composer2.startReplaceGroup(-1647461864);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                        value$iv4 = $composer2.rememberedValue();
                        if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                            quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                            value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatModelPickerSheetKt.ModelPickerSheet$lambda$37$lambda$36$lambda$35(quotaSheetInstanceId$delegate2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv4);
                        } else {
                            quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                        }
                        $composer2.endReplaceGroup();
                        z4 = false;
                        ProviderQuotaSectionKt.QuotaDetailSheet(id, (Function0) value$iv4, false, $composer2, 48, 4);
                        $composer2.endMovableGroup();
                        Unit unit2 = Unit.INSTANCE;
                        Unit unit3 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    entry = ModelPickerSheet$lambda$15(quickTestEntry$delegate);
                    if (entry != null) {
                        $composer2.startMovableGroup(-1647449813, entry.getId());
                        ComposerKt.sourceInformation($composer2, "1393@86523L25,1390@86391L172");
                        $composer2.startReplaceGroup(-1647443886);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                        it$iv11 = $composer2.rememberedValue();
                        if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatModelPickerSheetKt.ModelPickerSheet$lambda$40$lambda$39$lambda$38(quickTestEntry$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv11);
                            it$iv11 = value$iv11;
                        }
                        $composer2.endReplaceGroup();
                        QuickTestSheetKt.QuickTestSheet(entry, providerRepository, (Function0) it$iv11, $composer2, (($dirty >> 12) & 112) | 384);
                        $composer2.endMovableGroup();
                        Unit unit4 = Unit.INSTANCE;
                        Unit unit5 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function0<Unit> function4 = function2;
                    final Function1<? super String, Unit> function5 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatModelPickerSheetKt.ModelPickerSheet$lambda$41(groups, selectedGroupId, activeEntryId, defaultPrimaryGroupId, config, providerRepository, onSelectGroup, onSelectGroupEntry, onSelectEntry, onDismiss, function4, function5, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i2 = LZMA2Options.DICT_SIZE_MAX;
            $dirty3 |= i2;
            $dirty = $dirty3;
            $dirty2 = i & 1024;
            if ($dirty2 != 0) {
                $dirty1 |= 6;
            } else if (($changed1 & 6) != 0) {
                if ($composer3.changedInstance(function0)) {
                    i3 = 4;
                } else {
                    i3 = 2;
                }
                $dirty1 |= i3;
            }
            i4 = i & 2048;
            if (i4 != 0) {
                $dirty1 |= 48;
            } else if (($changed1 & 48) != 0) {
                $dirty1 |= $composer3.changedInstance(function1) ? 32 : 16;
            }
            if (($dirty & 306783379) != 306783378) {
                if ($dirty2 != 0) {
                    function2 = null;
                } else {
                    function2 = function0;
                }
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2027477054, $dirty, $dirty1, "com.openminis.app.ui.chat.ModelPickerSheet (ChatModelPickerSheet.kt:304)");
                }
                $composer3.startReplaceGroup(-1892289064);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv12 = Long.valueOf(System.nanoTime());
                    $composer3.updateRememberedValue(value$iv12);
                    it$iv = value$iv12;
                }
                openTime = ((Number) it$iv).longValue();
                $composer3.endReplaceGroup();
                Unit unit6 = Unit.INSTANCE;
                $composer3.startReplaceGroup(-1892286961);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                value$iv = $composer3.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new ChatModelPickerSheetKt$ModelPickerSheet$1$1(openTime, null);
                    $composer3.updateRememberedValue(value$iv);
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 6);
                $composer3.startReplaceGroup(-1892276583);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    $composer3.updateRememberedValue(value$iv13);
                    it$iv2 = value$iv13;
                }
                MutableState searchText$delegate2 = (MutableState) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892274650);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                    $composer3.updateRememberedValue(value$iv14);
                    it$iv3 = value$iv14;
                }
                MutableState expandedGroupIds$delegate2 = (MutableState) it$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892265447);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv = $composer3.changed(config);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv) {
                    i5 = 0;
                    Iterable $this$filter$iv6 = config.getInstances();
                    destination$iv$iv = new ArrayList();
                    while (r28.hasNext()) {
                        int i11 = i5;
                        it = (ProviderInstance) element$iv$iv;
                        if (it.isEnabled()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        i5 = i11;
                    }
                    Iterable $this$map$iv5 = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                    while (r25.hasNext()) {
                        ProviderInstance it9 = (ProviderInstance) item$iv$iv;
                        destination$iv$iv2.add(it9.getId());
                    }
                    Object value$iv15 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer3.updateRememberedValue(value$iv15);
                    it$iv4 = value$iv15;
                } else {
                    i5 = 0;
                    Iterable $this$filter$iv7 = config.getInstances();
                    destination$iv$iv = new ArrayList();
                    while (r28.hasNext()) {
                        int i12 = i5;
                        it = (ProviderInstance) element$iv$iv;
                        if (it.isEnabled()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        i5 = i12;
                    }
                    Iterable $this$map$iv6 = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
                    while (r25.hasNext()) {
                        ProviderInstance it10 = (ProviderInstance) item$iv$iv;
                        destination$iv$iv2.add(it10.getId());
                    }
                    Object value$iv16 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer3.updateRememberedValue(value$iv16);
                    it$iv4 = value$iv16;
                }
                allInstanceIds = (Set) it$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892261375);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv2 = $composer3.changed(allInstanceIds);
                it$iv5 = $composer3.rememberedValue();
                if (!invalid$iv2) {
                }
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(allInstanceIds, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default4);
                it$iv5 = mutableStateMutableStateOf$default4;
                MutableState collapsedInstanceIds$delegate2 = (MutableState) it$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892245144);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv6 = $composer3.rememberedValue();
                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(mutableStateMutableStateOf$default5);
                    it$iv6 = mutableStateMutableStateOf$default5;
                }
                quickTestEntry$delegate = (MutableState) it$iv6;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892239036);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                value$iv2 = $composer3.rememberedValue();
                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    i6 = 2;
                    value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    i6 = 2;
                }
                quotaSheetInstanceId$delegate = (MutableState) value$iv2;
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                query = ModelSearchKt.rememberDebouncedQuery(ModelPickerSheet$lambda$3(searchText$delegate2), 0L, $composer3, 0, 2);
                $composer2.startReplaceGroup(-1892224414);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv3 = $composer2.changed(groups) | $composer2.changed(query);
                it$iv7 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    i7 = 0;
                    if (query.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        value$iv3 = groups;
                    } else {
                        List<ModelGroup> $this$filter$iv8 = groups;
                        destination$iv$iv3 = new ArrayList();
                        while (r24.hasNext()) {
                            boolean invalid$iv7 = invalid$iv3;
                            it2 = (ModelGroup) element$iv$iv2;
                            int i13 = i7;
                            Object it$iv14 = it$iv7;
                            if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                            invalid$iv3 = invalid$iv7;
                            i7 = i13;
                            it$iv7 = it$iv14;
                        }
                        value$iv3 = (List) destination$iv$iv3;
                    }
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv7 = value$iv3;
                } else {
                    i7 = 0;
                    if (query.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        value$iv3 = groups;
                    } else {
                        List<ModelGroup> $this$filter$iv9 = groups;
                        destination$iv$iv3 = new ArrayList();
                        while (r24.hasNext()) {
                            boolean invalid$iv8 = invalid$iv3;
                            it2 = (ModelGroup) element$iv$iv2;
                            int i14 = i7;
                            Object it$iv15 = it$iv7;
                            if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                            invalid$iv3 = invalid$iv8;
                            i7 = i14;
                            it$iv7 = it$iv15;
                        }
                        value$iv3 = (List) destination$iv$iv3;
                    }
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv7 = value$iv3;
                }
                List filteredGroups2 = (List) it$iv7;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892209525);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv4 = $composer2.changed(config);
                it$iv8 = $composer2.rememberedValue();
                if (!invalid$iv4) {
                }
                $this$groupBy$iv = SequencesKt.filter(CollectionsKt.asSequence(config.getModelEntries()), new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ChatModelPickerSheetKt.ModelPickerSheet$lambda$27$lambda$22((ModelEntry) obj));
                    }
                });
                $i$f$groupBy = 0;
                destination$iv$iv4 = new LinkedHashMap();
                while (r24.hasNext()) {
                    Sequence $this$groupBy$iv3 = $this$groupBy$iv;
                    ModelEntry it11 = (ModelEntry) element$iv$iv3;
                    providerInstanceId = it11.getProviderInstanceId();
                    int $i$f$groupBy3 = $i$f$groupBy;
                    Object it$iv16 = it$iv8;
                    value$iv$iv$iv = destination$iv$iv4.get(providerInstanceId);
                    if (value$iv$iv$iv == null) {
                        answer$iv$iv$iv = new ArrayList();
                        destination$iv$iv4.put(providerInstanceId, answer$iv$iv$iv);
                    } else {
                        answer$iv$iv$iv = value$iv$iv$iv;
                    }
                    List list$iv$iv2 = (List) answer$iv$iv$iv;
                    list$iv$iv2.add(element$iv$iv3);
                    $this$groupBy$iv = $this$groupBy$iv3;
                    it$iv8 = it$iv16;
                    $i$f$groupBy = $i$f$groupBy3;
                    allInstanceIds = allInstanceIds;
                }
                byInstance = destination$iv$iv4;
                $this$filter$iv = config.getInstances();
                destination$iv$iv5 = new ArrayList();
                while (r23.hasNext()) {
                    Iterable $this$filter$iv10 = $this$filter$iv;
                    it4 = (ProviderInstance) element$iv$iv4;
                    if (it4.isEnabled()) {
                        destination$iv$iv5.add(element$iv$iv4);
                    }
                    $this$filter$iv = $this$filter$iv10;
                }
                $this$map$iv = (List) destination$iv$iv5;
                destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                while (r23.hasNext()) {
                    ProviderInstance it12 = (ProviderInstance) item$iv$iv2;
                    Iterable $this$map$iv7 = $this$map$iv;
                    listEmptyList = (List) byInstance.get(it12.getId());
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    destination$iv$iv6.add(TuplesKt.to(it12, listEmptyList));
                    $this$map$iv = $this$map$iv7;
                }
                Iterable $this$filter$iv11 = (List) destination$iv$iv6;
                destination$iv$iv7 = new ArrayList();
                while (r22.hasNext()) {
                    Map byInstance3 = byInstance;
                    it3 = (Pair) element$iv$iv5;
                    if (!((Collection) it3.getSecond()).isEmpty()) {
                        destination$iv$iv7.add(element$iv$iv5);
                    }
                    byInstance = byInstance3;
                }
                Object value$iv17 = (List) destination$iv$iv7;
                $composer2.updateRememberedValue(value$iv17);
                it$iv8 = value$iv17;
                baseSections = (List) it$iv8;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892185237);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer2.updateRememberedValue(mutableStateMutableStateOf$default6);
                    it$iv9 = mutableStateMutableStateOf$default6;
                }
                searchResult$delegate = (MutableState) it$iv9;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892178855);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv5 = $composer2.changed(query) | $composer2.changedInstance(baseSections);
                it$iv10 = $composer2.rememberedValue();
                if (!invalid$iv5) {
                }
                Object value$iv18 = (Function2) new ChatModelPickerSheetKt$ModelPickerSheet$2$1(query, searchResult$delegate, baseSections, null);
                $composer2.updateRememberedValue(value$iv18);
                it$iv10 = value$iv18;
                $composer2.endReplaceGroup();
                EffectsKt.LaunchedEffect(baseSections, query, (Function2) it$iv10, $composer2, 0);
                if (query.length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    allInstancesWithEntries = baseSections;
                } else {
                    $this$map$iv2 = sections;
                    $i$f$map = 0;
                    destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    while (r17.hasNext()) {
                        ModelSearch.Section it13 = (ModelSearch.Section) item$iv$iv3;
                        destination$iv$iv8.add(TuplesKt.to(it13.getKey(), it13.getEntries()));
                        $this$map$iv2 = $this$map$iv2;
                        $i$f$map = $i$f$map;
                    }
                    allInstancesWithEntries = (List) destination$iv$iv8;
                }
                resultModelPickerSheet$lambda$30 = ModelPickerSheet$lambda$30(searchResult$delegate);
                if (resultModelPickerSheet$lambda$30 == null) {
                    result = null;
                } else {
                    if (query.length() > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        result = resultModelPickerSheet$lambda$30;
                    } else {
                        result = null;
                    }
                }
                SheetState sheetStateRememberModalBottomSheetState2 = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2);
                long jM5229getBlack0d7_KjU2 = Color.INSTANCE.m5229getBlack0d7_KjU();
                ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetStateRememberModalBottomSheetState2, 0.0f, null, 0L, 0L, 0.0f, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU2) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU2) : 0.0f), ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10513getLambda1$app_githubDebug(), null, null, ComposableLambdaKt.rememberComposableLambda(1859669185, true, new AnonymousClass3(onDismiss, searchText$delegate2, filteredGroups2, selectedGroupId, allInstancesWithEntries, collapsedInstanceIds$delegate2, activeEntryId, function2, defaultPrimaryGroupId, config, onSelectGroup, onSelectGroupEntry, function3, onSelectEntry, result, expandedGroupIds$delegate2, quotaSheetInstanceId$delegate, quickTestEntry$delegate), $composer2, 54), $composer2, (($dirty >> 27) & 14) | 905969664, 384, 3322);
                id = ModelPickerSheet$lambda$18(quotaSheetInstanceId$delegate);
                $composer2.startReplaceGroup(-1890033347);
                ComposerKt.sourceInformation($composer2, "");
                if (id == null) {
                    z4 = false;
                } else {
                    $composer2.startMovableGroup(-1647464798, id);
                    ComposerKt.sourceInformation($composer2, "1380@85961L31,1380@85915L78");
                    $composer2.startReplaceGroup(-1647461864);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    value$iv4 = $composer2.rememberedValue();
                    if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                        quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                        value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatModelPickerSheetKt.ModelPickerSheet$lambda$37$lambda$36$lambda$35(quotaSheetInstanceId$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv4);
                    } else {
                        quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                    }
                    $composer2.endReplaceGroup();
                    z4 = false;
                    ProviderQuotaSectionKt.QuotaDetailSheet(id, (Function0) value$iv4, false, $composer2, 48, 4);
                    $composer2.endMovableGroup();
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                entry = ModelPickerSheet$lambda$15(quickTestEntry$delegate);
                if (entry != null) {
                    $composer2.startMovableGroup(-1647449813, entry.getId());
                    ComposerKt.sourceInformation($composer2, "1393@86523L25,1390@86391L172");
                    $composer2.startReplaceGroup(-1647443886);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    it$iv11 = $composer2.rememberedValue();
                    if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatModelPickerSheetKt.ModelPickerSheet$lambda$40$lambda$39$lambda$38(quickTestEntry$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv19);
                        it$iv11 = value$iv19;
                    }
                    $composer2.endReplaceGroup();
                    QuickTestSheetKt.QuickTestSheet(entry, providerRepository, (Function0) it$iv11, $composer2, (($dirty >> 12) & 112) | 384);
                    $composer2.endMovableGroup();
                    Unit unit9 = Unit.INSTANCE;
                    Unit unit10 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                if ($dirty2 != 0) {
                    function2 = null;
                } else {
                    function2 = function0;
                }
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2027477054, $dirty, $dirty1, "com.openminis.app.ui.chat.ModelPickerSheet (ChatModelPickerSheet.kt:304)");
                }
                $composer3.startReplaceGroup(-1892289064);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv110 = Long.valueOf(System.nanoTime());
                    $composer3.updateRememberedValue(value$iv110);
                    it$iv = value$iv110;
                }
                openTime = ((Number) it$iv).longValue();
                $composer3.endReplaceGroup();
                Unit unit11 = Unit.INSTANCE;
                $composer3.startReplaceGroup(-1892286961);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                value$iv = $composer3.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new ChatModelPickerSheetKt$ModelPickerSheet$1$1(openTime, null);
                    $composer3.updateRememberedValue(value$iv);
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit11, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 6);
                $composer3.startReplaceGroup(-1892276583);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv111 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    $composer3.updateRememberedValue(value$iv111);
                    it$iv2 = value$iv111;
                }
                MutableState searchText$delegate3 = (MutableState) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892274650);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv112 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                    $composer3.updateRememberedValue(value$iv112);
                    it$iv3 = value$iv112;
                }
                MutableState expandedGroupIds$delegate3 = (MutableState) it$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892265447);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv = $composer3.changed(config);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv) {
                    i5 = 0;
                    Iterable $this$filter$iv12 = config.getInstances();
                    destination$iv$iv = new ArrayList();
                    while (r28.hasNext()) {
                        int i15 = i5;
                        it = (ProviderInstance) element$iv$iv;
                        if (it.isEnabled()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        i5 = i15;
                    }
                    Iterable $this$map$iv8 = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10));
                    while (r25.hasNext()) {
                        ProviderInstance it14 = (ProviderInstance) item$iv$iv;
                        destination$iv$iv2.add(it14.getId());
                    }
                    Object value$iv113 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer3.updateRememberedValue(value$iv113);
                    it$iv4 = value$iv113;
                } else {
                    i5 = 0;
                    Iterable $this$filter$iv13 = config.getInstances();
                    destination$iv$iv = new ArrayList();
                    while (r28.hasNext()) {
                        int i16 = i5;
                        it = (ProviderInstance) element$iv$iv;
                        if (it.isEnabled()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        i5 = i16;
                    }
                    Iterable $this$map$iv9 = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv9, 10));
                    while (r25.hasNext()) {
                        ProviderInstance it15 = (ProviderInstance) item$iv$iv;
                        destination$iv$iv2.add(it15.getId());
                    }
                    Object value$iv114 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer3.updateRememberedValue(value$iv114);
                    it$iv4 = value$iv114;
                }
                allInstanceIds = (Set) it$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892261375);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv2 = $composer3.changed(allInstanceIds);
                it$iv5 = $composer3.rememberedValue();
                if (!invalid$iv2) {
                }
                MutableState mutableStateMutableStateOf$default7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(allInstanceIds, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default7);
                it$iv5 = mutableStateMutableStateOf$default7;
                MutableState collapsedInstanceIds$delegate3 = (MutableState) it$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892245144);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv6 = $composer3.rememberedValue();
                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(mutableStateMutableStateOf$default8);
                    it$iv6 = mutableStateMutableStateOf$default8;
                }
                quickTestEntry$delegate = (MutableState) it$iv6;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892239036);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                value$iv2 = $composer3.rememberedValue();
                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    i6 = 2;
                    value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    i6 = 2;
                }
                quotaSheetInstanceId$delegate = (MutableState) value$iv2;
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                query = ModelSearchKt.rememberDebouncedQuery(ModelPickerSheet$lambda$3(searchText$delegate3), 0L, $composer3, 0, 2);
                $composer2.startReplaceGroup(-1892224414);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv3 = $composer2.changed(groups) | $composer2.changed(query);
                it$iv7 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    i7 = 0;
                    if (query.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        value$iv3 = groups;
                    } else {
                        List<ModelGroup> $this$filter$iv14 = groups;
                        destination$iv$iv3 = new ArrayList();
                        while (r24.hasNext()) {
                            boolean invalid$iv9 = invalid$iv3;
                            it2 = (ModelGroup) element$iv$iv2;
                            int i17 = i7;
                            Object it$iv17 = it$iv7;
                            if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                            invalid$iv3 = invalid$iv9;
                            i7 = i17;
                            it$iv7 = it$iv17;
                        }
                        value$iv3 = (List) destination$iv$iv3;
                    }
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv7 = value$iv3;
                } else {
                    i7 = 0;
                    if (query.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        value$iv3 = groups;
                    } else {
                        List<ModelGroup> $this$filter$iv15 = groups;
                        destination$iv$iv3 = new ArrayList();
                        while (r24.hasNext()) {
                            boolean invalid$iv10 = invalid$iv3;
                            it2 = (ModelGroup) element$iv$iv2;
                            int i18 = i7;
                            Object it$iv18 = it$iv7;
                            if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                            invalid$iv3 = invalid$iv10;
                            i7 = i18;
                            it$iv7 = it$iv18;
                        }
                        value$iv3 = (List) destination$iv$iv3;
                    }
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv7 = value$iv3;
                }
                List filteredGroups3 = (List) it$iv7;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892209525);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv4 = $composer2.changed(config);
                it$iv8 = $composer2.rememberedValue();
                if (!invalid$iv4) {
                }
                $this$groupBy$iv = SequencesKt.filter(CollectionsKt.asSequence(config.getModelEntries()), new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ChatModelPickerSheetKt.ModelPickerSheet$lambda$27$lambda$22((ModelEntry) obj));
                    }
                });
                $i$f$groupBy = 0;
                destination$iv$iv4 = new LinkedHashMap();
                while (r24.hasNext()) {
                    Sequence $this$groupBy$iv4 = $this$groupBy$iv;
                    ModelEntry it16 = (ModelEntry) element$iv$iv3;
                    providerInstanceId = it16.getProviderInstanceId();
                    int $i$f$groupBy4 = $i$f$groupBy;
                    Object it$iv19 = it$iv8;
                    value$iv$iv$iv = destination$iv$iv4.get(providerInstanceId);
                    if (value$iv$iv$iv == null) {
                        answer$iv$iv$iv = new ArrayList();
                        destination$iv$iv4.put(providerInstanceId, answer$iv$iv$iv);
                    } else {
                        answer$iv$iv$iv = value$iv$iv$iv;
                    }
                    List list$iv$iv3 = (List) answer$iv$iv$iv;
                    list$iv$iv3.add(element$iv$iv3);
                    $this$groupBy$iv = $this$groupBy$iv4;
                    it$iv8 = it$iv19;
                    $i$f$groupBy = $i$f$groupBy4;
                    allInstanceIds = allInstanceIds;
                }
                byInstance = destination$iv$iv4;
                $this$filter$iv = config.getInstances();
                destination$iv$iv5 = new ArrayList();
                while (r23.hasNext()) {
                    Iterable $this$filter$iv16 = $this$filter$iv;
                    it4 = (ProviderInstance) element$iv$iv4;
                    if (it4.isEnabled()) {
                        destination$iv$iv5.add(element$iv$iv4);
                    }
                    $this$filter$iv = $this$filter$iv16;
                }
                $this$map$iv = (List) destination$iv$iv5;
                destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                while (r23.hasNext()) {
                    ProviderInstance it17 = (ProviderInstance) item$iv$iv2;
                    Iterable $this$map$iv10 = $this$map$iv;
                    listEmptyList = (List) byInstance.get(it17.getId());
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    destination$iv$iv6.add(TuplesKt.to(it17, listEmptyList));
                    $this$map$iv = $this$map$iv10;
                }
                Iterable $this$filter$iv17 = (List) destination$iv$iv6;
                destination$iv$iv7 = new ArrayList();
                while (r22.hasNext()) {
                    Map byInstance4 = byInstance;
                    it3 = (Pair) element$iv$iv5;
                    if (!((Collection) it3.getSecond()).isEmpty()) {
                        destination$iv$iv7.add(element$iv$iv5);
                    }
                    byInstance = byInstance4;
                }
                Object value$iv115 = (List) destination$iv$iv7;
                $composer2.updateRememberedValue(value$iv115);
                it$iv8 = value$iv115;
                baseSections = (List) it$iv8;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892185237);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer2.updateRememberedValue(mutableStateMutableStateOf$default9);
                    it$iv9 = mutableStateMutableStateOf$default9;
                }
                searchResult$delegate = (MutableState) it$iv9;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892178855);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv5 = $composer2.changed(query) | $composer2.changedInstance(baseSections);
                it$iv10 = $composer2.rememberedValue();
                if (!invalid$iv5) {
                }
                Object value$iv116 = (Function2) new ChatModelPickerSheetKt$ModelPickerSheet$2$1(query, searchResult$delegate, baseSections, null);
                $composer2.updateRememberedValue(value$iv116);
                it$iv10 = value$iv116;
                $composer2.endReplaceGroup();
                EffectsKt.LaunchedEffect(baseSections, query, (Function2) it$iv10, $composer2, 0);
                if (query.length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    allInstancesWithEntries = baseSections;
                } else {
                    $this$map$iv2 = sections;
                    $i$f$map = 0;
                    destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    while (r17.hasNext()) {
                        ModelSearch.Section it18 = (ModelSearch.Section) item$iv$iv3;
                        destination$iv$iv8.add(TuplesKt.to(it18.getKey(), it18.getEntries()));
                        $this$map$iv2 = $this$map$iv2;
                        $i$f$map = $i$f$map;
                    }
                    allInstancesWithEntries = (List) destination$iv$iv8;
                }
                resultModelPickerSheet$lambda$30 = ModelPickerSheet$lambda$30(searchResult$delegate);
                if (resultModelPickerSheet$lambda$30 == null) {
                    result = null;
                } else {
                    if (query.length() > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        result = resultModelPickerSheet$lambda$30;
                    } else {
                        result = null;
                    }
                }
                SheetState sheetStateRememberModalBottomSheetState3 = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2);
                long jM5229getBlack0d7_KjU3 = Color.INSTANCE.m5229getBlack0d7_KjU();
                ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetStateRememberModalBottomSheetState3, 0.0f, null, 0L, 0L, 0.0f, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU3) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU3) : 0.0f), ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10513getLambda1$app_githubDebug(), null, null, ComposableLambdaKt.rememberComposableLambda(1859669185, true, new AnonymousClass3(onDismiss, searchText$delegate3, filteredGroups3, selectedGroupId, allInstancesWithEntries, collapsedInstanceIds$delegate3, activeEntryId, function2, defaultPrimaryGroupId, config, onSelectGroup, onSelectGroupEntry, function3, onSelectEntry, result, expandedGroupIds$delegate3, quotaSheetInstanceId$delegate, quickTestEntry$delegate), $composer2, 54), $composer2, (($dirty >> 27) & 14) | 905969664, 384, 3322);
                id = ModelPickerSheet$lambda$18(quotaSheetInstanceId$delegate);
                $composer2.startReplaceGroup(-1890033347);
                ComposerKt.sourceInformation($composer2, "");
                if (id == null) {
                    z4 = false;
                } else {
                    $composer2.startMovableGroup(-1647464798, id);
                    ComposerKt.sourceInformation($composer2, "1380@85961L31,1380@85915L78");
                    $composer2.startReplaceGroup(-1647461864);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    value$iv4 = $composer2.rememberedValue();
                    if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                        quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                        value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatModelPickerSheetKt.ModelPickerSheet$lambda$37$lambda$36$lambda$35(quotaSheetInstanceId$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv4);
                    } else {
                        quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                    }
                    $composer2.endReplaceGroup();
                    z4 = false;
                    ProviderQuotaSectionKt.QuotaDetailSheet(id, (Function0) value$iv4, false, $composer2, 48, 4);
                    $composer2.endMovableGroup();
                    Unit unit12 = Unit.INSTANCE;
                    Unit unit13 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                entry = ModelPickerSheet$lambda$15(quickTestEntry$delegate);
                if (entry != null) {
                    $composer2.startMovableGroup(-1647449813, entry.getId());
                    ComposerKt.sourceInformation($composer2, "1393@86523L25,1390@86391L172");
                    $composer2.startReplaceGroup(-1647443886);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    it$iv11 = $composer2.rememberedValue();
                    if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv117 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatModelPickerSheetKt.ModelPickerSheet$lambda$40$lambda$39$lambda$38(quickTestEntry$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv117);
                        it$iv11 = value$iv117;
                    }
                    $composer2.endReplaceGroup();
                    QuickTestSheetKt.QuickTestSheet(entry, providerRepository, (Function0) it$iv11, $composer2, (($dirty >> 12) & 112) | 384);
                    $composer2.endMovableGroup();
                    Unit unit14 = Unit.INSTANCE;
                    Unit unit15 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0 function6 = function2;
                final Function1 function7 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatModelPickerSheetKt.ModelPickerSheet$lambda$41(groups, selectedGroupId, activeEntryId, defaultPrimaryGroupId, config, providerRepository, onSelectGroup, onSelectGroupEntry, onSelectEntry, onDismiss, function6, function7, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        $dirty3 |= i8;
        if ((i & 512) != 0) {
            if ((805306368 & $changed) == 0) {
                if ($composer3.changedInstance(onDismiss)) {
                    i2 = 536870912;
                } else {
                    i2 = 268435456;
                }
            }
            $dirty = $dirty3;
            $dirty2 = i & 1024;
            if ($dirty2 != 0) {
                $dirty1 |= 6;
            } else if (($changed1 & 6) != 0) {
                if ($composer3.changedInstance(function0)) {
                    i3 = 4;
                } else {
                    i3 = 2;
                }
                $dirty1 |= i3;
            }
            i4 = i & 2048;
            if (i4 != 0) {
                $dirty1 |= 48;
            } else if (($changed1 & 48) != 0) {
                $dirty1 |= $composer3.changedInstance(function1) ? 32 : 16;
            }
            if (($dirty & 306783379) != 306783378) {
                if ($dirty2 != 0) {
                    function2 = null;
                } else {
                    function2 = function0;
                }
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2027477054, $dirty, $dirty1, "com.openminis.app.ui.chat.ModelPickerSheet (ChatModelPickerSheet.kt:304)");
                }
                $composer3.startReplaceGroup(-1892289064);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv118 = Long.valueOf(System.nanoTime());
                    $composer3.updateRememberedValue(value$iv118);
                    it$iv = value$iv118;
                }
                openTime = ((Number) it$iv).longValue();
                $composer3.endReplaceGroup();
                Unit unit16 = Unit.INSTANCE;
                $composer3.startReplaceGroup(-1892286961);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                value$iv = $composer3.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new ChatModelPickerSheetKt$ModelPickerSheet$1$1(openTime, null);
                    $composer3.updateRememberedValue(value$iv);
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit16, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 6);
                $composer3.startReplaceGroup(-1892276583);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv119 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    $composer3.updateRememberedValue(value$iv119);
                    it$iv2 = value$iv119;
                }
                MutableState searchText$delegate4 = (MutableState) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892274650);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv1110 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                    $composer3.updateRememberedValue(value$iv1110);
                    it$iv3 = value$iv1110;
                }
                MutableState expandedGroupIds$delegate4 = (MutableState) it$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892265447);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv = $composer3.changed(config);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv) {
                    i5 = 0;
                    Iterable $this$filter$iv18 = config.getInstances();
                    destination$iv$iv = new ArrayList();
                    while (r28.hasNext()) {
                        int i19 = i5;
                        it = (ProviderInstance) element$iv$iv;
                        if (it.isEnabled()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        i5 = i19;
                    }
                    Iterable $this$map$iv11 = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv11, 10));
                    while (r25.hasNext()) {
                        ProviderInstance it19 = (ProviderInstance) item$iv$iv;
                        destination$iv$iv2.add(it19.getId());
                    }
                    Object value$iv1111 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer3.updateRememberedValue(value$iv1111);
                    it$iv4 = value$iv1111;
                } else {
                    i5 = 0;
                    Iterable $this$filter$iv19 = config.getInstances();
                    destination$iv$iv = new ArrayList();
                    while (r28.hasNext()) {
                        int i110 = i5;
                        it = (ProviderInstance) element$iv$iv;
                        if (it.isEnabled()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        i5 = i110;
                    }
                    Iterable $this$map$iv12 = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv12, 10));
                    while (r25.hasNext()) {
                        ProviderInstance it110 = (ProviderInstance) item$iv$iv;
                        destination$iv$iv2.add(it110.getId());
                    }
                    Object value$iv1112 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer3.updateRememberedValue(value$iv1112);
                    it$iv4 = value$iv1112;
                }
                allInstanceIds = (Set) it$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892261375);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv2 = $composer3.changed(allInstanceIds);
                it$iv5 = $composer3.rememberedValue();
                if (!invalid$iv2) {
                }
                MutableState mutableStateMutableStateOf$default10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(allInstanceIds, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default10);
                it$iv5 = mutableStateMutableStateOf$default10;
                MutableState collapsedInstanceIds$delegate4 = (MutableState) it$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892245144);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv6 = $composer3.rememberedValue();
                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(mutableStateMutableStateOf$default11);
                    it$iv6 = mutableStateMutableStateOf$default11;
                }
                quickTestEntry$delegate = (MutableState) it$iv6;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892239036);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                value$iv2 = $composer3.rememberedValue();
                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    i6 = 2;
                    value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    i6 = 2;
                }
                quotaSheetInstanceId$delegate = (MutableState) value$iv2;
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                query = ModelSearchKt.rememberDebouncedQuery(ModelPickerSheet$lambda$3(searchText$delegate4), 0L, $composer3, 0, 2);
                $composer2.startReplaceGroup(-1892224414);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv3 = $composer2.changed(groups) | $composer2.changed(query);
                it$iv7 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    i7 = 0;
                    if (query.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        value$iv3 = groups;
                    } else {
                        List<ModelGroup> $this$filter$iv110 = groups;
                        destination$iv$iv3 = new ArrayList();
                        while (r24.hasNext()) {
                            boolean invalid$iv11 = invalid$iv3;
                            it2 = (ModelGroup) element$iv$iv2;
                            int i111 = i7;
                            Object it$iv110 = it$iv7;
                            if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                            invalid$iv3 = invalid$iv11;
                            i7 = i111;
                            it$iv7 = it$iv110;
                        }
                        value$iv3 = (List) destination$iv$iv3;
                    }
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv7 = value$iv3;
                } else {
                    i7 = 0;
                    if (query.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        value$iv3 = groups;
                    } else {
                        List<ModelGroup> $this$filter$iv111 = groups;
                        destination$iv$iv3 = new ArrayList();
                        while (r24.hasNext()) {
                            boolean invalid$iv12 = invalid$iv3;
                            it2 = (ModelGroup) element$iv$iv2;
                            int i112 = i7;
                            Object it$iv111 = it$iv7;
                            if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                            invalid$iv3 = invalid$iv12;
                            i7 = i112;
                            it$iv7 = it$iv111;
                        }
                        value$iv3 = (List) destination$iv$iv3;
                    }
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv7 = value$iv3;
                }
                List filteredGroups4 = (List) it$iv7;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892209525);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv4 = $composer2.changed(config);
                it$iv8 = $composer2.rememberedValue();
                if (!invalid$iv4) {
                }
                $this$groupBy$iv = SequencesKt.filter(CollectionsKt.asSequence(config.getModelEntries()), new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ChatModelPickerSheetKt.ModelPickerSheet$lambda$27$lambda$22((ModelEntry) obj));
                    }
                });
                $i$f$groupBy = 0;
                destination$iv$iv4 = new LinkedHashMap();
                while (r24.hasNext()) {
                    Sequence $this$groupBy$iv5 = $this$groupBy$iv;
                    ModelEntry it111 = (ModelEntry) element$iv$iv3;
                    providerInstanceId = it111.getProviderInstanceId();
                    int $i$f$groupBy5 = $i$f$groupBy;
                    Object it$iv112 = it$iv8;
                    value$iv$iv$iv = destination$iv$iv4.get(providerInstanceId);
                    if (value$iv$iv$iv == null) {
                        answer$iv$iv$iv = new ArrayList();
                        destination$iv$iv4.put(providerInstanceId, answer$iv$iv$iv);
                    } else {
                        answer$iv$iv$iv = value$iv$iv$iv;
                    }
                    List list$iv$iv4 = (List) answer$iv$iv$iv;
                    list$iv$iv4.add(element$iv$iv3);
                    $this$groupBy$iv = $this$groupBy$iv5;
                    it$iv8 = it$iv112;
                    $i$f$groupBy = $i$f$groupBy5;
                    allInstanceIds = allInstanceIds;
                }
                byInstance = destination$iv$iv4;
                $this$filter$iv = config.getInstances();
                destination$iv$iv5 = new ArrayList();
                while (r23.hasNext()) {
                    Iterable $this$filter$iv112 = $this$filter$iv;
                    it4 = (ProviderInstance) element$iv$iv4;
                    if (it4.isEnabled()) {
                        destination$iv$iv5.add(element$iv$iv4);
                    }
                    $this$filter$iv = $this$filter$iv112;
                }
                $this$map$iv = (List) destination$iv$iv5;
                destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                while (r23.hasNext()) {
                    ProviderInstance it112 = (ProviderInstance) item$iv$iv2;
                    Iterable $this$map$iv13 = $this$map$iv;
                    listEmptyList = (List) byInstance.get(it112.getId());
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    destination$iv$iv6.add(TuplesKt.to(it112, listEmptyList));
                    $this$map$iv = $this$map$iv13;
                }
                Iterable $this$filter$iv113 = (List) destination$iv$iv6;
                destination$iv$iv7 = new ArrayList();
                while (r22.hasNext()) {
                    Map byInstance5 = byInstance;
                    it3 = (Pair) element$iv$iv5;
                    if (!((Collection) it3.getSecond()).isEmpty()) {
                        destination$iv$iv7.add(element$iv$iv5);
                    }
                    byInstance = byInstance5;
                }
                Object value$iv1113 = (List) destination$iv$iv7;
                $composer2.updateRememberedValue(value$iv1113);
                it$iv8 = value$iv1113;
                baseSections = (List) it$iv8;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892185237);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer2.updateRememberedValue(mutableStateMutableStateOf$default12);
                    it$iv9 = mutableStateMutableStateOf$default12;
                }
                searchResult$delegate = (MutableState) it$iv9;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892178855);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv5 = $composer2.changed(query) | $composer2.changedInstance(baseSections);
                it$iv10 = $composer2.rememberedValue();
                if (!invalid$iv5) {
                }
                Object value$iv1114 = (Function2) new ChatModelPickerSheetKt$ModelPickerSheet$2$1(query, searchResult$delegate, baseSections, null);
                $composer2.updateRememberedValue(value$iv1114);
                it$iv10 = value$iv1114;
                $composer2.endReplaceGroup();
                EffectsKt.LaunchedEffect(baseSections, query, (Function2) it$iv10, $composer2, 0);
                if (query.length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    allInstancesWithEntries = baseSections;
                } else {
                    $this$map$iv2 = sections;
                    $i$f$map = 0;
                    destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    while (r17.hasNext()) {
                        ModelSearch.Section it113 = (ModelSearch.Section) item$iv$iv3;
                        destination$iv$iv8.add(TuplesKt.to(it113.getKey(), it113.getEntries()));
                        $this$map$iv2 = $this$map$iv2;
                        $i$f$map = $i$f$map;
                    }
                    allInstancesWithEntries = (List) destination$iv$iv8;
                }
                resultModelPickerSheet$lambda$30 = ModelPickerSheet$lambda$30(searchResult$delegate);
                if (resultModelPickerSheet$lambda$30 == null) {
                    result = null;
                } else {
                    if (query.length() > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        result = resultModelPickerSheet$lambda$30;
                    } else {
                        result = null;
                    }
                }
                SheetState sheetStateRememberModalBottomSheetState4 = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2);
                long jM5229getBlack0d7_KjU4 = Color.INSTANCE.m5229getBlack0d7_KjU();
                ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetStateRememberModalBottomSheetState4, 0.0f, null, 0L, 0L, 0.0f, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU4) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU4) : 0.0f), ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10513getLambda1$app_githubDebug(), null, null, ComposableLambdaKt.rememberComposableLambda(1859669185, true, new AnonymousClass3(onDismiss, searchText$delegate4, filteredGroups4, selectedGroupId, allInstancesWithEntries, collapsedInstanceIds$delegate4, activeEntryId, function2, defaultPrimaryGroupId, config, onSelectGroup, onSelectGroupEntry, function3, onSelectEntry, result, expandedGroupIds$delegate4, quotaSheetInstanceId$delegate, quickTestEntry$delegate), $composer2, 54), $composer2, (($dirty >> 27) & 14) | 905969664, 384, 3322);
                id = ModelPickerSheet$lambda$18(quotaSheetInstanceId$delegate);
                $composer2.startReplaceGroup(-1890033347);
                ComposerKt.sourceInformation($composer2, "");
                if (id == null) {
                    z4 = false;
                } else {
                    $composer2.startMovableGroup(-1647464798, id);
                    ComposerKt.sourceInformation($composer2, "1380@85961L31,1380@85915L78");
                    $composer2.startReplaceGroup(-1647461864);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    value$iv4 = $composer2.rememberedValue();
                    if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                        quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                        value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatModelPickerSheetKt.ModelPickerSheet$lambda$37$lambda$36$lambda$35(quotaSheetInstanceId$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv4);
                    } else {
                        quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                    }
                    $composer2.endReplaceGroup();
                    z4 = false;
                    ProviderQuotaSectionKt.QuotaDetailSheet(id, (Function0) value$iv4, false, $composer2, 48, 4);
                    $composer2.endMovableGroup();
                    Unit unit17 = Unit.INSTANCE;
                    Unit unit18 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                entry = ModelPickerSheet$lambda$15(quickTestEntry$delegate);
                if (entry != null) {
                    $composer2.startMovableGroup(-1647449813, entry.getId());
                    ComposerKt.sourceInformation($composer2, "1393@86523L25,1390@86391L172");
                    $composer2.startReplaceGroup(-1647443886);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    it$iv11 = $composer2.rememberedValue();
                    if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv1115 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatModelPickerSheetKt.ModelPickerSheet$lambda$40$lambda$39$lambda$38(quickTestEntry$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv1115);
                        it$iv11 = value$iv1115;
                    }
                    $composer2.endReplaceGroup();
                    QuickTestSheetKt.QuickTestSheet(entry, providerRepository, (Function0) it$iv11, $composer2, (($dirty >> 12) & 112) | 384);
                    $composer2.endMovableGroup();
                    Unit unit19 = Unit.INSTANCE;
                    Unit unit110 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                if ($dirty2 != 0) {
                    function2 = null;
                } else {
                    function2 = function0;
                }
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2027477054, $dirty, $dirty1, "com.openminis.app.ui.chat.ModelPickerSheet (ChatModelPickerSheet.kt:304)");
                }
                $composer3.startReplaceGroup(-1892289064);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv1116 = Long.valueOf(System.nanoTime());
                    $composer3.updateRememberedValue(value$iv1116);
                    it$iv = value$iv1116;
                }
                openTime = ((Number) it$iv).longValue();
                $composer3.endReplaceGroup();
                Unit unit111 = Unit.INSTANCE;
                $composer3.startReplaceGroup(-1892286961);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                value$iv = $composer3.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new ChatModelPickerSheetKt$ModelPickerSheet$1$1(openTime, null);
                    $composer3.updateRememberedValue(value$iv);
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit111, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 6);
                $composer3.startReplaceGroup(-1892276583);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv1117 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    $composer3.updateRememberedValue(value$iv1117);
                    it$iv2 = value$iv1117;
                }
                MutableState searchText$delegate5 = (MutableState) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892274650);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv1118 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                    $composer3.updateRememberedValue(value$iv1118);
                    it$iv3 = value$iv1118;
                }
                MutableState expandedGroupIds$delegate5 = (MutableState) it$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892265447);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv = $composer3.changed(config);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv) {
                    i5 = 0;
                    Iterable $this$filter$iv114 = config.getInstances();
                    destination$iv$iv = new ArrayList();
                    while (r28.hasNext()) {
                        int i113 = i5;
                        it = (ProviderInstance) element$iv$iv;
                        if (it.isEnabled()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        i5 = i113;
                    }
                    Iterable $this$map$iv14 = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv14, 10));
                    while (r25.hasNext()) {
                        ProviderInstance it114 = (ProviderInstance) item$iv$iv;
                        destination$iv$iv2.add(it114.getId());
                    }
                    Object value$iv1119 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer3.updateRememberedValue(value$iv1119);
                    it$iv4 = value$iv1119;
                } else {
                    i5 = 0;
                    Iterable $this$filter$iv115 = config.getInstances();
                    destination$iv$iv = new ArrayList();
                    while (r28.hasNext()) {
                        int i114 = i5;
                        it = (ProviderInstance) element$iv$iv;
                        if (it.isEnabled()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        i5 = i114;
                    }
                    Iterable $this$map$iv15 = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv15, 10));
                    while (r25.hasNext()) {
                        ProviderInstance it115 = (ProviderInstance) item$iv$iv;
                        destination$iv$iv2.add(it115.getId());
                    }
                    Object value$iv11110 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer3.updateRememberedValue(value$iv11110);
                    it$iv4 = value$iv11110;
                }
                allInstanceIds = (Set) it$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892261375);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv2 = $composer3.changed(allInstanceIds);
                it$iv5 = $composer3.rememberedValue();
                if (!invalid$iv2) {
                }
                MutableState mutableStateMutableStateOf$default13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(allInstanceIds, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default13);
                it$iv5 = mutableStateMutableStateOf$default13;
                MutableState collapsedInstanceIds$delegate5 = (MutableState) it$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892245144);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv6 = $composer3.rememberedValue();
                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(mutableStateMutableStateOf$default14);
                    it$iv6 = mutableStateMutableStateOf$default14;
                }
                quickTestEntry$delegate = (MutableState) it$iv6;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1892239036);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                value$iv2 = $composer3.rememberedValue();
                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    i6 = 2;
                    value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    i6 = 2;
                }
                quotaSheetInstanceId$delegate = (MutableState) value$iv2;
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                query = ModelSearchKt.rememberDebouncedQuery(ModelPickerSheet$lambda$3(searchText$delegate5), 0L, $composer3, 0, 2);
                $composer2.startReplaceGroup(-1892224414);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv3 = $composer2.changed(groups) | $composer2.changed(query);
                it$iv7 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    i7 = 0;
                    if (query.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        value$iv3 = groups;
                    } else {
                        List<ModelGroup> $this$filter$iv116 = groups;
                        destination$iv$iv3 = new ArrayList();
                        while (r24.hasNext()) {
                            boolean invalid$iv13 = invalid$iv3;
                            it2 = (ModelGroup) element$iv$iv2;
                            int i115 = i7;
                            Object it$iv113 = it$iv7;
                            if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                            invalid$iv3 = invalid$iv13;
                            i7 = i115;
                            it$iv7 = it$iv113;
                        }
                        value$iv3 = (List) destination$iv$iv3;
                    }
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv7 = value$iv3;
                } else {
                    i7 = 0;
                    if (query.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        value$iv3 = groups;
                    } else {
                        List<ModelGroup> $this$filter$iv117 = groups;
                        destination$iv$iv3 = new ArrayList();
                        while (r24.hasNext()) {
                            boolean invalid$iv14 = invalid$iv3;
                            it2 = (ModelGroup) element$iv$iv2;
                            int i116 = i7;
                            Object it$iv114 = it$iv7;
                            if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                            invalid$iv3 = invalid$iv14;
                            i7 = i116;
                            it$iv7 = it$iv114;
                        }
                        value$iv3 = (List) destination$iv$iv3;
                    }
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv7 = value$iv3;
                }
                List filteredGroups5 = (List) it$iv7;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892209525);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv4 = $composer2.changed(config);
                it$iv8 = $composer2.rememberedValue();
                if (!invalid$iv4) {
                }
                $this$groupBy$iv = SequencesKt.filter(CollectionsKt.asSequence(config.getModelEntries()), new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ChatModelPickerSheetKt.ModelPickerSheet$lambda$27$lambda$22((ModelEntry) obj));
                    }
                });
                $i$f$groupBy = 0;
                destination$iv$iv4 = new LinkedHashMap();
                while (r24.hasNext()) {
                    Sequence $this$groupBy$iv6 = $this$groupBy$iv;
                    ModelEntry it116 = (ModelEntry) element$iv$iv3;
                    providerInstanceId = it116.getProviderInstanceId();
                    int $i$f$groupBy6 = $i$f$groupBy;
                    Object it$iv115 = it$iv8;
                    value$iv$iv$iv = destination$iv$iv4.get(providerInstanceId);
                    if (value$iv$iv$iv == null) {
                        answer$iv$iv$iv = new ArrayList();
                        destination$iv$iv4.put(providerInstanceId, answer$iv$iv$iv);
                    } else {
                        answer$iv$iv$iv = value$iv$iv$iv;
                    }
                    List list$iv$iv5 = (List) answer$iv$iv$iv;
                    list$iv$iv5.add(element$iv$iv3);
                    $this$groupBy$iv = $this$groupBy$iv6;
                    it$iv8 = it$iv115;
                    $i$f$groupBy = $i$f$groupBy6;
                    allInstanceIds = allInstanceIds;
                }
                byInstance = destination$iv$iv4;
                $this$filter$iv = config.getInstances();
                destination$iv$iv5 = new ArrayList();
                while (r23.hasNext()) {
                    Iterable $this$filter$iv118 = $this$filter$iv;
                    it4 = (ProviderInstance) element$iv$iv4;
                    if (it4.isEnabled()) {
                        destination$iv$iv5.add(element$iv$iv4);
                    }
                    $this$filter$iv = $this$filter$iv118;
                }
                $this$map$iv = (List) destination$iv$iv5;
                destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                while (r23.hasNext()) {
                    ProviderInstance it117 = (ProviderInstance) item$iv$iv2;
                    Iterable $this$map$iv16 = $this$map$iv;
                    listEmptyList = (List) byInstance.get(it117.getId());
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    destination$iv$iv6.add(TuplesKt.to(it117, listEmptyList));
                    $this$map$iv = $this$map$iv16;
                }
                Iterable $this$filter$iv119 = (List) destination$iv$iv6;
                destination$iv$iv7 = new ArrayList();
                while (r22.hasNext()) {
                    Map byInstance6 = byInstance;
                    it3 = (Pair) element$iv$iv5;
                    if (!((Collection) it3.getSecond()).isEmpty()) {
                        destination$iv$iv7.add(element$iv$iv5);
                    }
                    byInstance = byInstance6;
                }
                Object value$iv11111 = (List) destination$iv$iv7;
                $composer2.updateRememberedValue(value$iv11111);
                it$iv8 = value$iv11111;
                baseSections = (List) it$iv8;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892185237);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer2.updateRememberedValue(mutableStateMutableStateOf$default15);
                    it$iv9 = mutableStateMutableStateOf$default15;
                }
                searchResult$delegate = (MutableState) it$iv9;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1892178855);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                invalid$iv5 = $composer2.changed(query) | $composer2.changedInstance(baseSections);
                it$iv10 = $composer2.rememberedValue();
                if (!invalid$iv5) {
                }
                Object value$iv11112 = (Function2) new ChatModelPickerSheetKt$ModelPickerSheet$2$1(query, searchResult$delegate, baseSections, null);
                $composer2.updateRememberedValue(value$iv11112);
                it$iv10 = value$iv11112;
                $composer2.endReplaceGroup();
                EffectsKt.LaunchedEffect(baseSections, query, (Function2) it$iv10, $composer2, 0);
                if (query.length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    allInstancesWithEntries = baseSections;
                } else {
                    $this$map$iv2 = sections;
                    $i$f$map = 0;
                    destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    while (r17.hasNext()) {
                        ModelSearch.Section it118 = (ModelSearch.Section) item$iv$iv3;
                        destination$iv$iv8.add(TuplesKt.to(it118.getKey(), it118.getEntries()));
                        $this$map$iv2 = $this$map$iv2;
                        $i$f$map = $i$f$map;
                    }
                    allInstancesWithEntries = (List) destination$iv$iv8;
                }
                resultModelPickerSheet$lambda$30 = ModelPickerSheet$lambda$30(searchResult$delegate);
                if (resultModelPickerSheet$lambda$30 == null) {
                    result = null;
                } else {
                    if (query.length() > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        result = resultModelPickerSheet$lambda$30;
                    } else {
                        result = null;
                    }
                }
                SheetState sheetStateRememberModalBottomSheetState5 = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2);
                long jM5229getBlack0d7_KjU5 = Color.INSTANCE.m5229getBlack0d7_KjU();
                ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetStateRememberModalBottomSheetState5, 0.0f, null, 0L, 0L, 0.0f, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU5, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU5) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU5) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU5) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU5) : 0.0f), ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10513getLambda1$app_githubDebug(), null, null, ComposableLambdaKt.rememberComposableLambda(1859669185, true, new AnonymousClass3(onDismiss, searchText$delegate5, filteredGroups5, selectedGroupId, allInstancesWithEntries, collapsedInstanceIds$delegate5, activeEntryId, function2, defaultPrimaryGroupId, config, onSelectGroup, onSelectGroupEntry, function3, onSelectEntry, result, expandedGroupIds$delegate5, quotaSheetInstanceId$delegate, quickTestEntry$delegate), $composer2, 54), $composer2, (($dirty >> 27) & 14) | 905969664, 384, 3322);
                id = ModelPickerSheet$lambda$18(quotaSheetInstanceId$delegate);
                $composer2.startReplaceGroup(-1890033347);
                ComposerKt.sourceInformation($composer2, "");
                if (id == null) {
                    z4 = false;
                } else {
                    $composer2.startMovableGroup(-1647464798, id);
                    ComposerKt.sourceInformation($composer2, "1380@85961L31,1380@85915L78");
                    $composer2.startReplaceGroup(-1647461864);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    value$iv4 = $composer2.rememberedValue();
                    if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                        quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                        value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatModelPickerSheetKt.ModelPickerSheet$lambda$37$lambda$36$lambda$35(quotaSheetInstanceId$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv4);
                    } else {
                        quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                    }
                    $composer2.endReplaceGroup();
                    z4 = false;
                    ProviderQuotaSectionKt.QuotaDetailSheet(id, (Function0) value$iv4, false, $composer2, 48, 4);
                    $composer2.endMovableGroup();
                    Unit unit112 = Unit.INSTANCE;
                    Unit unit113 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                entry = ModelPickerSheet$lambda$15(quickTestEntry$delegate);
                if (entry != null) {
                    $composer2.startMovableGroup(-1647449813, entry.getId());
                    ComposerKt.sourceInformation($composer2, "1393@86523L25,1390@86391L172");
                    $composer2.startReplaceGroup(-1647443886);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    it$iv11 = $composer2.rememberedValue();
                    if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv11113 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatModelPickerSheetKt.ModelPickerSheet$lambda$40$lambda$39$lambda$38(quickTestEntry$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11113);
                        it$iv11 = value$iv11113;
                    }
                    $composer2.endReplaceGroup();
                    QuickTestSheetKt.QuickTestSheet(entry, providerRepository, (Function0) it$iv11, $composer2, (($dirty >> 12) & 112) | 384);
                    $composer2.endMovableGroup();
                    Unit unit114 = Unit.INSTANCE;
                    Unit unit115 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0 function8 = function2;
                final Function1 function9 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatModelPickerSheetKt.ModelPickerSheet$lambda$41(groups, selectedGroupId, activeEntryId, defaultPrimaryGroupId, config, providerRepository, onSelectGroup, onSelectGroupEntry, onSelectEntry, onDismiss, function8, function9, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i2 = LZMA2Options.DICT_SIZE_MAX;
        $dirty3 |= i2;
        $dirty = $dirty3;
        $dirty2 = i & 1024;
        if ($dirty2 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) != 0) {
            if ($composer3.changedInstance(function0)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            $dirty1 |= i3;
        }
        i4 = i & 2048;
        if (i4 != 0) {
            $dirty1 |= 48;
        } else if (($changed1 & 48) != 0) {
            $dirty1 |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($dirty & 306783379) != 306783378) {
            if ($dirty2 != 0) {
                function2 = null;
            } else {
                function2 = function0;
            }
            if (i4 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2027477054, $dirty, $dirty1, "com.openminis.app.ui.chat.ModelPickerSheet (ChatModelPickerSheet.kt:304)");
            }
            $composer3.startReplaceGroup(-1892289064);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv11114 = Long.valueOf(System.nanoTime());
                $composer3.updateRememberedValue(value$iv11114);
                it$iv = value$iv11114;
            }
            openTime = ((Number) it$iv).longValue();
            $composer3.endReplaceGroup();
            Unit unit116 = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1892286961);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            value$iv = $composer3.rememberedValue();
            if (value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new ChatModelPickerSheetKt$ModelPickerSheet$1$1(openTime, null);
                $composer3.updateRememberedValue(value$iv);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit116, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 6);
            $composer3.startReplaceGroup(-1892276583);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv11115 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv11115);
                it$iv2 = value$iv11115;
            }
            MutableState searchText$delegate6 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1892274650);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv11116 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                $composer3.updateRememberedValue(value$iv11116);
                it$iv3 = value$iv11116;
            }
            MutableState expandedGroupIds$delegate6 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1892265447);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            invalid$iv = $composer3.changed(config);
            it$iv4 = $composer3.rememberedValue();
            if (invalid$iv) {
                i5 = 0;
                Iterable $this$filter$iv1110 = config.getInstances();
                destination$iv$iv = new ArrayList();
                while (r28.hasNext()) {
                    int i117 = i5;
                    it = (ProviderInstance) element$iv$iv;
                    if (it.isEnabled()) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    i5 = i117;
                }
                Iterable $this$map$iv17 = (List) destination$iv$iv;
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv17, 10));
                while (r25.hasNext()) {
                    ProviderInstance it119 = (ProviderInstance) item$iv$iv;
                    destination$iv$iv2.add(it119.getId());
                }
                Object value$iv11117 = CollectionsKt.toSet((List) destination$iv$iv2);
                $composer3.updateRememberedValue(value$iv11117);
                it$iv4 = value$iv11117;
            } else {
                i5 = 0;
                Iterable $this$filter$iv1111 = config.getInstances();
                destination$iv$iv = new ArrayList();
                while (r28.hasNext()) {
                    int i118 = i5;
                    it = (ProviderInstance) element$iv$iv;
                    if (it.isEnabled()) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    i5 = i118;
                }
                Iterable $this$map$iv18 = (List) destination$iv$iv;
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv18, 10));
                while (r25.hasNext()) {
                    ProviderInstance it1110 = (ProviderInstance) item$iv$iv;
                    destination$iv$iv2.add(it1110.getId());
                }
                Object value$iv11118 = CollectionsKt.toSet((List) destination$iv$iv2);
                $composer3.updateRememberedValue(value$iv11118);
                it$iv4 = value$iv11118;
            }
            allInstanceIds = (Set) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1892261375);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            invalid$iv2 = $composer3.changed(allInstanceIds);
            it$iv5 = $composer3.rememberedValue();
            if (!invalid$iv2) {
            }
            MutableState mutableStateMutableStateOf$default16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(allInstanceIds, null, 2, null);
            $composer3.updateRememberedValue(mutableStateMutableStateOf$default16);
            it$iv5 = mutableStateMutableStateOf$default16;
            MutableState collapsedInstanceIds$delegate6 = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1892245144);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default17);
                it$iv6 = mutableStateMutableStateOf$default17;
            }
            quickTestEntry$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1892239036);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            value$iv2 = $composer3.rememberedValue();
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                i6 = 2;
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                i6 = 2;
            }
            quotaSheetInstanceId$delegate = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            query = ModelSearchKt.rememberDebouncedQuery(ModelPickerSheet$lambda$3(searchText$delegate6), 0L, $composer3, 0, 2);
            $composer2.startReplaceGroup(-1892224414);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            invalid$iv3 = $composer2.changed(groups) | $composer2.changed(query);
            it$iv7 = $composer2.rememberedValue();
            if (invalid$iv3) {
                i7 = 0;
                if (query.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    value$iv3 = groups;
                } else {
                    List<ModelGroup> $this$filter$iv1112 = groups;
                    destination$iv$iv3 = new ArrayList();
                    while (r24.hasNext()) {
                        boolean invalid$iv15 = invalid$iv3;
                        it2 = (ModelGroup) element$iv$iv2;
                        int i119 = i7;
                        Object it$iv116 = it$iv7;
                        if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            destination$iv$iv3.add(element$iv$iv2);
                        }
                        invalid$iv3 = invalid$iv15;
                        i7 = i119;
                        it$iv7 = it$iv116;
                    }
                    value$iv3 = (List) destination$iv$iv3;
                }
                $composer2.updateRememberedValue(value$iv3);
                it$iv7 = value$iv3;
            } else {
                i7 = 0;
                if (query.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    value$iv3 = groups;
                } else {
                    List<ModelGroup> $this$filter$iv1113 = groups;
                    destination$iv$iv3 = new ArrayList();
                    while (r24.hasNext()) {
                        boolean invalid$iv16 = invalid$iv3;
                        it2 = (ModelGroup) element$iv$iv2;
                        int i1110 = i7;
                        Object it$iv117 = it$iv7;
                        if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            destination$iv$iv3.add(element$iv$iv2);
                        }
                        invalid$iv3 = invalid$iv16;
                        i7 = i1110;
                        it$iv7 = it$iv117;
                    }
                    value$iv3 = (List) destination$iv$iv3;
                }
                $composer2.updateRememberedValue(value$iv3);
                it$iv7 = value$iv3;
            }
            List filteredGroups6 = (List) it$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1892209525);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            invalid$iv4 = $composer2.changed(config);
            it$iv8 = $composer2.rememberedValue();
            if (!invalid$iv4) {
            }
            $this$groupBy$iv = SequencesKt.filter(CollectionsKt.asSequence(config.getModelEntries()), new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ChatModelPickerSheetKt.ModelPickerSheet$lambda$27$lambda$22((ModelEntry) obj));
                }
            });
            $i$f$groupBy = 0;
            destination$iv$iv4 = new LinkedHashMap();
            while (r24.hasNext()) {
                Sequence $this$groupBy$iv7 = $this$groupBy$iv;
                ModelEntry it1111 = (ModelEntry) element$iv$iv3;
                providerInstanceId = it1111.getProviderInstanceId();
                int $i$f$groupBy7 = $i$f$groupBy;
                Object it$iv118 = it$iv8;
                value$iv$iv$iv = destination$iv$iv4.get(providerInstanceId);
                if (value$iv$iv$iv == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv4.put(providerInstanceId, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv;
                }
                List list$iv$iv6 = (List) answer$iv$iv$iv;
                list$iv$iv6.add(element$iv$iv3);
                $this$groupBy$iv = $this$groupBy$iv7;
                it$iv8 = it$iv118;
                $i$f$groupBy = $i$f$groupBy7;
                allInstanceIds = allInstanceIds;
            }
            byInstance = destination$iv$iv4;
            $this$filter$iv = config.getInstances();
            destination$iv$iv5 = new ArrayList();
            while (r23.hasNext()) {
                Iterable $this$filter$iv1114 = $this$filter$iv;
                it4 = (ProviderInstance) element$iv$iv4;
                if (it4.isEnabled()) {
                    destination$iv$iv5.add(element$iv$iv4);
                }
                $this$filter$iv = $this$filter$iv1114;
            }
            $this$map$iv = (List) destination$iv$iv5;
            destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            while (r23.hasNext()) {
                ProviderInstance it1112 = (ProviderInstance) item$iv$iv2;
                Iterable $this$map$iv19 = $this$map$iv;
                listEmptyList = (List) byInstance.get(it1112.getId());
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                destination$iv$iv6.add(TuplesKt.to(it1112, listEmptyList));
                $this$map$iv = $this$map$iv19;
            }
            Iterable $this$filter$iv1115 = (List) destination$iv$iv6;
            destination$iv$iv7 = new ArrayList();
            while (r22.hasNext()) {
                Map byInstance7 = byInstance;
                it3 = (Pair) element$iv$iv5;
                if (!((Collection) it3.getSecond()).isEmpty()) {
                    destination$iv$iv7.add(element$iv$iv5);
                }
                byInstance = byInstance7;
            }
            Object value$iv11119 = (List) destination$iv$iv7;
            $composer2.updateRememberedValue(value$iv11119);
            it$iv8 = value$iv11119;
            baseSections = (List) it$iv8;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1892185237);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default18);
                it$iv9 = mutableStateMutableStateOf$default18;
            }
            searchResult$delegate = (MutableState) it$iv9;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1892178855);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            invalid$iv5 = $composer2.changed(query) | $composer2.changedInstance(baseSections);
            it$iv10 = $composer2.rememberedValue();
            if (!invalid$iv5) {
            }
            Object value$iv111110 = (Function2) new ChatModelPickerSheetKt$ModelPickerSheet$2$1(query, searchResult$delegate, baseSections, null);
            $composer2.updateRememberedValue(value$iv111110);
            it$iv10 = value$iv111110;
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(baseSections, query, (Function2) it$iv10, $composer2, 0);
            if (query.length() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                allInstancesWithEntries = baseSections;
            } else {
                $this$map$iv2 = sections;
                $i$f$map = 0;
                destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                while (r17.hasNext()) {
                    ModelSearch.Section it1113 = (ModelSearch.Section) item$iv$iv3;
                    destination$iv$iv8.add(TuplesKt.to(it1113.getKey(), it1113.getEntries()));
                    $this$map$iv2 = $this$map$iv2;
                    $i$f$map = $i$f$map;
                }
                allInstancesWithEntries = (List) destination$iv$iv8;
            }
            resultModelPickerSheet$lambda$30 = ModelPickerSheet$lambda$30(searchResult$delegate);
            if (resultModelPickerSheet$lambda$30 == null) {
                result = null;
            } else {
                if (query.length() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (z6) {
                    result = resultModelPickerSheet$lambda$30;
                } else {
                    result = null;
                }
            }
            SheetState sheetStateRememberModalBottomSheetState6 = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2);
            long jM5229getBlack0d7_KjU6 = Color.INSTANCE.m5229getBlack0d7_KjU();
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetStateRememberModalBottomSheetState6, 0.0f, null, 0L, 0L, 0.0f, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU6, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU6) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU6) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU6) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU6) : 0.0f), ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10513getLambda1$app_githubDebug(), null, null, ComposableLambdaKt.rememberComposableLambda(1859669185, true, new AnonymousClass3(onDismiss, searchText$delegate6, filteredGroups6, selectedGroupId, allInstancesWithEntries, collapsedInstanceIds$delegate6, activeEntryId, function2, defaultPrimaryGroupId, config, onSelectGroup, onSelectGroupEntry, function3, onSelectEntry, result, expandedGroupIds$delegate6, quotaSheetInstanceId$delegate, quickTestEntry$delegate), $composer2, 54), $composer2, (($dirty >> 27) & 14) | 905969664, 384, 3322);
            id = ModelPickerSheet$lambda$18(quotaSheetInstanceId$delegate);
            $composer2.startReplaceGroup(-1890033347);
            ComposerKt.sourceInformation($composer2, "");
            if (id == null) {
                z4 = false;
            } else {
                $composer2.startMovableGroup(-1647464798, id);
                ComposerKt.sourceInformation($composer2, "1380@85961L31,1380@85915L78");
                $composer2.startReplaceGroup(-1647461864);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                value$iv4 = $composer2.rememberedValue();
                if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                    quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                    value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatModelPickerSheetKt.ModelPickerSheet$lambda$37$lambda$36$lambda$35(quotaSheetInstanceId$delegate2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                } else {
                    quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                }
                $composer2.endReplaceGroup();
                z4 = false;
                ProviderQuotaSectionKt.QuotaDetailSheet(id, (Function0) value$iv4, false, $composer2, 48, 4);
                $composer2.endMovableGroup();
                Unit unit117 = Unit.INSTANCE;
                Unit unit118 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            entry = ModelPickerSheet$lambda$15(quickTestEntry$delegate);
            if (entry != null) {
                $composer2.startMovableGroup(-1647449813, entry.getId());
                ComposerKt.sourceInformation($composer2, "1393@86523L25,1390@86391L172");
                $composer2.startReplaceGroup(-1647443886);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv11 = $composer2.rememberedValue();
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv111111 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatModelPickerSheetKt.ModelPickerSheet$lambda$40$lambda$39$lambda$38(quickTestEntry$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv111111);
                    it$iv11 = value$iv111111;
                }
                $composer2.endReplaceGroup();
                QuickTestSheetKt.QuickTestSheet(entry, providerRepository, (Function0) it$iv11, $composer2, (($dirty >> 12) & 112) | 384);
                $composer2.endMovableGroup();
                Unit unit119 = Unit.INSTANCE;
                Unit unit1110 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if ($dirty2 != 0) {
                function2 = null;
            } else {
                function2 = function0;
            }
            if (i4 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2027477054, $dirty, $dirty1, "com.openminis.app.ui.chat.ModelPickerSheet (ChatModelPickerSheet.kt:304)");
            }
            $composer3.startReplaceGroup(-1892289064);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv111112 = Long.valueOf(System.nanoTime());
                $composer3.updateRememberedValue(value$iv111112);
                it$iv = value$iv111112;
            }
            openTime = ((Number) it$iv).longValue();
            $composer3.endReplaceGroup();
            Unit unit1111 = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1892286961);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            value$iv = $composer3.rememberedValue();
            if (value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new ChatModelPickerSheetKt$ModelPickerSheet$1$1(openTime, null);
                $composer3.updateRememberedValue(value$iv);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit1111, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 6);
            $composer3.startReplaceGroup(-1892276583);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv111113 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv111113);
                it$iv2 = value$iv111113;
            }
            MutableState searchText$delegate7 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1892274650);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv111114 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                $composer3.updateRememberedValue(value$iv111114);
                it$iv3 = value$iv111114;
            }
            MutableState expandedGroupIds$delegate7 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1892265447);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            invalid$iv = $composer3.changed(config);
            it$iv4 = $composer3.rememberedValue();
            if (invalid$iv) {
                i5 = 0;
                Iterable $this$filter$iv1116 = config.getInstances();
                destination$iv$iv = new ArrayList();
                while (r28.hasNext()) {
                    int i1111 = i5;
                    it = (ProviderInstance) element$iv$iv;
                    if (it.isEnabled()) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    i5 = i1111;
                }
                Iterable $this$map$iv110 = (List) destination$iv$iv;
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv110, 10));
                while (r25.hasNext()) {
                    ProviderInstance it1114 = (ProviderInstance) item$iv$iv;
                    destination$iv$iv2.add(it1114.getId());
                }
                Object value$iv111115 = CollectionsKt.toSet((List) destination$iv$iv2);
                $composer3.updateRememberedValue(value$iv111115);
                it$iv4 = value$iv111115;
            } else {
                i5 = 0;
                Iterable $this$filter$iv1117 = config.getInstances();
                destination$iv$iv = new ArrayList();
                while (r28.hasNext()) {
                    int i1112 = i5;
                    it = (ProviderInstance) element$iv$iv;
                    if (it.isEnabled()) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    i5 = i1112;
                }
                Iterable $this$map$iv111 = (List) destination$iv$iv;
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv111, 10));
                while (r25.hasNext()) {
                    ProviderInstance it1115 = (ProviderInstance) item$iv$iv;
                    destination$iv$iv2.add(it1115.getId());
                }
                Object value$iv111116 = CollectionsKt.toSet((List) destination$iv$iv2);
                $composer3.updateRememberedValue(value$iv111116);
                it$iv4 = value$iv111116;
            }
            allInstanceIds = (Set) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1892261375);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            invalid$iv2 = $composer3.changed(allInstanceIds);
            it$iv5 = $composer3.rememberedValue();
            if (!invalid$iv2) {
            }
            MutableState mutableStateMutableStateOf$default19 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(allInstanceIds, null, 2, null);
            $composer3.updateRememberedValue(mutableStateMutableStateOf$default19);
            it$iv5 = mutableStateMutableStateOf$default19;
            MutableState collapsedInstanceIds$delegate7 = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1892245144);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default110 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default110);
                it$iv6 = mutableStateMutableStateOf$default110;
            }
            quickTestEntry$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1892239036);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            value$iv2 = $composer3.rememberedValue();
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                i6 = 2;
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                i6 = 2;
            }
            quotaSheetInstanceId$delegate = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            query = ModelSearchKt.rememberDebouncedQuery(ModelPickerSheet$lambda$3(searchText$delegate7), 0L, $composer3, 0, 2);
            $composer2.startReplaceGroup(-1892224414);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            invalid$iv3 = $composer2.changed(groups) | $composer2.changed(query);
            it$iv7 = $composer2.rememberedValue();
            if (invalid$iv3) {
                i7 = 0;
                if (query.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    value$iv3 = groups;
                } else {
                    List<ModelGroup> $this$filter$iv1118 = groups;
                    destination$iv$iv3 = new ArrayList();
                    while (r24.hasNext()) {
                        boolean invalid$iv17 = invalid$iv3;
                        it2 = (ModelGroup) element$iv$iv2;
                        int i1113 = i7;
                        Object it$iv119 = it$iv7;
                        if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            destination$iv$iv3.add(element$iv$iv2);
                        }
                        invalid$iv3 = invalid$iv17;
                        i7 = i1113;
                        it$iv7 = it$iv119;
                    }
                    value$iv3 = (List) destination$iv$iv3;
                }
                $composer2.updateRememberedValue(value$iv3);
                it$iv7 = value$iv3;
            } else {
                i7 = 0;
                if (query.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    value$iv3 = groups;
                } else {
                    List<ModelGroup> $this$filter$iv1119 = groups;
                    destination$iv$iv3 = new ArrayList();
                    while (r24.hasNext()) {
                        boolean invalid$iv18 = invalid$iv3;
                        it2 = (ModelGroup) element$iv$iv2;
                        int i1114 = i7;
                        Object it$iv1110 = it$iv7;
                        if (ModelSearch.INSTANCE.score(it2.getName(), query) > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            destination$iv$iv3.add(element$iv$iv2);
                        }
                        invalid$iv3 = invalid$iv18;
                        i7 = i1114;
                        it$iv7 = it$iv1110;
                    }
                    value$iv3 = (List) destination$iv$iv3;
                }
                $composer2.updateRememberedValue(value$iv3);
                it$iv7 = value$iv3;
            }
            List filteredGroups7 = (List) it$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1892209525);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            invalid$iv4 = $composer2.changed(config);
            it$iv8 = $composer2.rememberedValue();
            if (!invalid$iv4) {
            }
            $this$groupBy$iv = SequencesKt.filter(CollectionsKt.asSequence(config.getModelEntries()), new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ChatModelPickerSheetKt.ModelPickerSheet$lambda$27$lambda$22((ModelEntry) obj));
                }
            });
            $i$f$groupBy = 0;
            destination$iv$iv4 = new LinkedHashMap();
            while (r24.hasNext()) {
                Sequence $this$groupBy$iv8 = $this$groupBy$iv;
                ModelEntry it1116 = (ModelEntry) element$iv$iv3;
                providerInstanceId = it1116.getProviderInstanceId();
                int $i$f$groupBy8 = $i$f$groupBy;
                Object it$iv1111 = it$iv8;
                value$iv$iv$iv = destination$iv$iv4.get(providerInstanceId);
                if (value$iv$iv$iv == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv4.put(providerInstanceId, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv;
                }
                List list$iv$iv7 = (List) answer$iv$iv$iv;
                list$iv$iv7.add(element$iv$iv3);
                $this$groupBy$iv = $this$groupBy$iv8;
                it$iv8 = it$iv1111;
                $i$f$groupBy = $i$f$groupBy8;
                allInstanceIds = allInstanceIds;
            }
            byInstance = destination$iv$iv4;
            $this$filter$iv = config.getInstances();
            destination$iv$iv5 = new ArrayList();
            while (r23.hasNext()) {
                Iterable $this$filter$iv11110 = $this$filter$iv;
                it4 = (ProviderInstance) element$iv$iv4;
                if (it4.isEnabled()) {
                    destination$iv$iv5.add(element$iv$iv4);
                }
                $this$filter$iv = $this$filter$iv11110;
            }
            $this$map$iv = (List) destination$iv$iv5;
            destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            while (r23.hasNext()) {
                ProviderInstance it1117 = (ProviderInstance) item$iv$iv2;
                Iterable $this$map$iv112 = $this$map$iv;
                listEmptyList = (List) byInstance.get(it1117.getId());
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                destination$iv$iv6.add(TuplesKt.to(it1117, listEmptyList));
                $this$map$iv = $this$map$iv112;
            }
            Iterable $this$filter$iv11111 = (List) destination$iv$iv6;
            destination$iv$iv7 = new ArrayList();
            while (r22.hasNext()) {
                Map byInstance8 = byInstance;
                it3 = (Pair) element$iv$iv5;
                if (!((Collection) it3.getSecond()).isEmpty()) {
                    destination$iv$iv7.add(element$iv$iv5);
                }
                byInstance = byInstance8;
            }
            Object value$iv111117 = (List) destination$iv$iv7;
            $composer2.updateRememberedValue(value$iv111117);
            it$iv8 = value$iv111117;
            baseSections = (List) it$iv8;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1892185237);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default111 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default111);
                it$iv9 = mutableStateMutableStateOf$default111;
            }
            searchResult$delegate = (MutableState) it$iv9;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1892178855);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
            invalid$iv5 = $composer2.changed(query) | $composer2.changedInstance(baseSections);
            it$iv10 = $composer2.rememberedValue();
            if (!invalid$iv5) {
            }
            Object value$iv111118 = (Function2) new ChatModelPickerSheetKt$ModelPickerSheet$2$1(query, searchResult$delegate, baseSections, null);
            $composer2.updateRememberedValue(value$iv111118);
            it$iv10 = value$iv111118;
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(baseSections, query, (Function2) it$iv10, $composer2, 0);
            if (query.length() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                allInstancesWithEntries = baseSections;
            } else {
                $this$map$iv2 = sections;
                $i$f$map = 0;
                destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                while (r17.hasNext()) {
                    ModelSearch.Section it1118 = (ModelSearch.Section) item$iv$iv3;
                    destination$iv$iv8.add(TuplesKt.to(it1118.getKey(), it1118.getEntries()));
                    $this$map$iv2 = $this$map$iv2;
                    $i$f$map = $i$f$map;
                }
                allInstancesWithEntries = (List) destination$iv$iv8;
            }
            resultModelPickerSheet$lambda$30 = ModelPickerSheet$lambda$30(searchResult$delegate);
            if (resultModelPickerSheet$lambda$30 == null) {
                result = null;
            } else {
                if (query.length() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (z6) {
                    result = resultModelPickerSheet$lambda$30;
                } else {
                    result = null;
                }
            }
            SheetState sheetStateRememberModalBottomSheetState7 = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2);
            long jM5229getBlack0d7_KjU7 = Color.INSTANCE.m5229getBlack0d7_KjU();
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetStateRememberModalBottomSheetState7, 0.0f, null, 0L, 0L, 0.0f, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU7, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU7) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU7) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU7) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU7) : 0.0f), ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10513getLambda1$app_githubDebug(), null, null, ComposableLambdaKt.rememberComposableLambda(1859669185, true, new AnonymousClass3(onDismiss, searchText$delegate7, filteredGroups7, selectedGroupId, allInstancesWithEntries, collapsedInstanceIds$delegate7, activeEntryId, function2, defaultPrimaryGroupId, config, onSelectGroup, onSelectGroupEntry, function3, onSelectEntry, result, expandedGroupIds$delegate7, quotaSheetInstanceId$delegate, quickTestEntry$delegate), $composer2, 54), $composer2, (($dirty >> 27) & 14) | 905969664, 384, 3322);
            id = ModelPickerSheet$lambda$18(quotaSheetInstanceId$delegate);
            $composer2.startReplaceGroup(-1890033347);
            ComposerKt.sourceInformation($composer2, "");
            if (id == null) {
                z4 = false;
            } else {
                $composer2.startMovableGroup(-1647464798, id);
                ComposerKt.sourceInformation($composer2, "1380@85961L31,1380@85915L78");
                $composer2.startReplaceGroup(-1647461864);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                value$iv4 = $composer2.rememberedValue();
                if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                    quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                    value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatModelPickerSheetKt.ModelPickerSheet$lambda$37$lambda$36$lambda$35(quotaSheetInstanceId$delegate2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                } else {
                    quotaSheetInstanceId$delegate2 = quotaSheetInstanceId$delegate;
                }
                $composer2.endReplaceGroup();
                z4 = false;
                ProviderQuotaSectionKt.QuotaDetailSheet(id, (Function0) value$iv4, false, $composer2, 48, 4);
                $composer2.endMovableGroup();
                Unit unit1112 = Unit.INSTANCE;
                Unit unit1113 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            entry = ModelPickerSheet$lambda$15(quickTestEntry$delegate);
            if (entry != null) {
                $composer2.startMovableGroup(-1647449813, entry.getId());
                ComposerKt.sourceInformation($composer2, "1393@86523L25,1390@86391L172");
                $composer2.startReplaceGroup(-1647443886);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                it$iv11 = $composer2.rememberedValue();
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv111119 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatModelPickerSheetKt.ModelPickerSheet$lambda$40$lambda$39$lambda$38(quickTestEntry$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv111119);
                    it$iv11 = value$iv111119;
                }
                $composer2.endReplaceGroup();
                QuickTestSheetKt.QuickTestSheet(entry, providerRepository, (Function0) it$iv11, $composer2, (($dirty >> 12) & 112) | 384);
                $composer2.endMovableGroup();
                Unit unit1114 = Unit.INSTANCE;
                Unit unit1115 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0 function10 = function2;
            final Function1 function11 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatModelPickerSheetKt.ModelPickerSheet$lambda$41(groups, selectedGroupId, activeEntryId, defaultPrimaryGroupId, config, providerRepository, onSelectGroup, onSelectGroupEntry, onSelectEntry, onDismiss, function10, function11, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelPickerSheet$lambda$3(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelPickerSheet$lambda$4(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> ModelPickerSheet$lambda$6(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> ModelPickerSheet$lambda$12(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final ModelEntry ModelPickerSheet$lambda$15(MutableState<ModelEntry> mutableState) {
        MutableState<ModelEntry> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String ModelPickerSheet$lambda$18(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelPickerSheet$lambda$27$lambda$22(ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isHidden();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelPickerSheet$sectionLabel(ProviderInstance instance) {
        String label = instance.getLabel();
        if (label.length() == 0) {
            label = instance.getProviderType().getDisplayName();
        }
        return label;
    }

    private static final ModelSearch.Result<ProviderInstance> ModelPickerSheet$lambda$30(MutableState<ModelSearch.Result<ProviderInstance>> mutableState) {
        MutableState<ModelSearch.Result<ProviderInstance>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3, reason: invalid class name */
    /* JADX INFO: compiled from: ChatModelPickerSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $activeEntryId;
        final /* synthetic */ List<Pair<ProviderInstance, List<ModelEntry>>> $allInstancesWithEntries;
        final /* synthetic */ MutableState<Set<String>> $collapsedInstanceIds$delegate;
        final /* synthetic */ ProviderConfig $config;
        final /* synthetic */ String $defaultPrimaryGroupId;
        final /* synthetic */ MutableState<Set<String>> $expandedGroupIds$delegate;
        final /* synthetic */ List<ModelGroup> $filteredGroups;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Function0<Unit> $onEditGroups;
        final /* synthetic */ Function1<String, Unit> $onEditProvider;
        final /* synthetic */ Function1<String, Unit> $onSelectEntry;
        final /* synthetic */ Function1<String, Unit> $onSelectGroup;
        final /* synthetic */ Function2<String, String, Unit> $onSelectGroupEntry;
        final /* synthetic */ MutableState<ModelEntry> $quickTestEntry$delegate;
        final /* synthetic */ MutableState<String> $quotaSheetInstanceId$delegate;
        final /* synthetic */ MutableState<String> $searchText$delegate;
        final /* synthetic */ String $selectedGroupId;
        final /* synthetic */ ModelSearch.Result<ProviderInstance> $truncatedSearch;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function0<Unit> function0, MutableState<String> mutableState, List<ModelGroup> list, String str, List<? extends Pair<ProviderInstance, ? extends List<ModelEntry>>> list2, MutableState<Set<String>> mutableState2, String str2, Function0<Unit> function1, String str3, ProviderConfig providerConfig, Function1<? super String, Unit> function2, Function2<? super String, ? super String, Unit> function3, Function1<? super String, Unit> function4, Function1<? super String, Unit> function5, ModelSearch.Result<ProviderInstance> result, MutableState<Set<String>> mutableState3, MutableState<String> mutableState4, MutableState<ModelEntry> mutableState5) {
            this.$onDismiss = function0;
            this.$searchText$delegate = mutableState;
            this.$filteredGroups = list;
            this.$selectedGroupId = str;
            this.$allInstancesWithEntries = list2;
            this.$collapsedInstanceIds$delegate = mutableState2;
            this.$activeEntryId = str2;
            this.$onEditGroups = function1;
            this.$defaultPrimaryGroupId = str3;
            this.$config = providerConfig;
            this.$onSelectGroup = function2;
            this.$onSelectGroupEntry = function3;
            this.$onEditProvider = function4;
            this.$onSelectEntry = function5;
            this.$truncatedSearch = result;
            this.$expandedGroupIds$delegate = mutableState3;
            this.$quotaSheetInstanceId$delegate = mutableState4;
            this.$quickTestEntry$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x078a  */
        /* JADX WARN: Code duplicated, block: B:101:0x078c  */
        /* JADX WARN: Code duplicated, block: B:103:0x078f  */
        /* JADX WARN: Code duplicated, block: B:105:0x0797  */
        /* JADX WARN: Code duplicated, block: B:106:0x07a2  */
        /* JADX WARN: Code duplicated, block: B:109:0x07ac  */
        /* JADX WARN: Code duplicated, block: B:112:0x07dd  */
        /* JADX WARN: Code duplicated, block: B:115:0x07f8 A[LOOP:2: B:110:0x07d7->B:115:0x07f8, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:120:0x0810  */
        /* JADX WARN: Code duplicated, block: B:121:0x0813  */
        /* JADX WARN: Code duplicated, block: B:123:0x082a  */
        /* JADX WARN: Code duplicated, block: B:125:0x0830  */
        /* JADX WARN: Code duplicated, block: B:126:0x0832  */
        /* JADX WARN: Code duplicated, block: B:131:0x086f  */
        /* JADX WARN: Code duplicated, block: B:135:0x087b A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:139:0x0910  */
        /* JADX WARN: Code duplicated, block: B:142:0x091c  */
        /* JADX WARN: Code duplicated, block: B:143:0x0922  */
        /* JADX WARN: Code duplicated, block: B:146:0x0953  */
        /* JADX WARN: Code duplicated, block: B:149:0x0966  */
        /* JADX WARN: Code duplicated, block: B:150:0x0969  */
        /* JADX WARN: Code duplicated, block: B:154:0x0a46  */
        /* JADX WARN: Code duplicated, block: B:158:0x0a66 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:162:0x0ae7  */
        /* JADX WARN: Code duplicated, block: B:172:0x0b86  */
        /* JADX WARN: Code duplicated, block: B:175:0x0bc1  */
        /* JADX WARN: Code duplicated, block: B:177:0x0749 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:178:0x0744 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:179:0x0845 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:180:0x080e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:183:0x080a A[EDGE_INSN: B:183:0x080a->B:117:0x080a BREAK  A[LOOP:2: B:110:0x07d7->B:115:0x07f8], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:184:0x0802 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:186:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:0x03a6  */
        /* JADX WARN: Code duplicated, block: B:45:0x03b2  */
        /* JADX WARN: Code duplicated, block: B:46:0x03b8  */
        /* JADX WARN: Code duplicated, block: B:49:0x03eb  */
        /* JADX WARN: Code duplicated, block: B:52:0x03fe  */
        /* JADX WARN: Code duplicated, block: B:53:0x0401  */
        /* JADX WARN: Code duplicated, block: B:57:0x051b  */
        /* JADX WARN: Code duplicated, block: B:61:0x05d7  */
        /* JADX WARN: Code duplicated, block: B:62:0x05e5  */
        /* JADX WARN: Code duplicated, block: B:65:0x065d  */
        /* JADX WARN: Code duplicated, block: B:69:0x0699  */
        /* JADX WARN: Code duplicated, block: B:70:0x06af  */
        /* JADX WARN: Code duplicated, block: B:73:0x06d4  */
        /* JADX WARN: Code duplicated, block: B:74:0x06ed  */
        /* JADX WARN: Code duplicated, block: B:77:0x0708  */
        /* JADX WARN: Code duplicated, block: B:79:0x070c  */
        /* JADX WARN: Code duplicated, block: B:81:0x0719  */
        /* JADX WARN: Code duplicated, block: B:84:0x0724  */
        /* JADX WARN: Code duplicated, block: B:87:0x072e  */
        /* JADX WARN: Code duplicated, block: B:90:0x0746 A[LOOP:0: B:85:0x0728->B:90:0x0746, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:93:0x074e  */
        /* JADX WARN: Code duplicated, block: B:94:0x076a  */
        /* JADX WARN: Code duplicated, block: B:95:0x0775  */
        /* JADX WARN: Code duplicated, block: B:97:0x0785  */
        /* JADX WARN: Code duplicated, block: B:98:0x0787  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Modifier modifier$iv$iv;
            int compositeKeyHash$iv$iv;
            Function0<ComposeUiNode> constructor;
            Function0<ComposeUiNode> function1;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            Function0<ComposeUiNode> function2;
            String str;
            Object it$iv;
            Object it$iv2;
            final MutableState<String> mutableState;
            Object it$iv$iv;
            CoroutineScope pickerScope;
            Object it$iv3;
            final MutableState selectedGroupRowTop$delegate;
            Object it$iv4;
            int index;
            final String str2;
            Iterator<Pair<ProviderInstance, List<ModelEntry>>> it;
            Composer $composer$iv;
            CoroutineScope pickerScope2;
            MutableState<String> mutableState2;
            String str3;
            final Pair pickerJumpTarget;
            List<ModelEntry> listComponent2;
            Iterator<Pair<ProviderInstance, List<ModelEntry>>> it2;
            boolean collapsed;
            List<ModelEntry> list;
            int index$iv;
            Iterator<ModelEntry> it3;
            int at;
            int i;
            int size;
            ModelEntry it4;
            List<ModelEntry> list2;
            boolean invalid$iv;
            Object it$iv5;
            MeasurePolicy measurePolicy$iv;
            int compositeKeyHash$iv$iv2;
            CompositionLocalMap localMap$iv$iv;
            final Pair pickerJumpTarget2;
            Function0<ComposeUiNode> constructor2;
            Function0<ComposeUiNode> function3;
            Composer $this$Layout_u24lambda_u240$iv$iv2;
            MeasurePolicy measurePolicy$iv2;
            CompositionLocalMap localMap$iv$iv2;
            boolean invalid$iv2;
            Object it$iv6;
            Composer $composer2;
            boolean z;
            int i2;
            List<ModelGroup> $this$any$iv;
            Iterator it5;
            boolean z2;
            ModelGroup it6;
            Iterable $this$any$iv2;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C424@21029L64710:ChatModelPickerSheet.kt#6dln9g");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1859669185, $changed, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous> (ChatModelPickerSheet.kt:424)");
            }
            Modifier modifier$iv = WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.8f));
            Function0<Unit> function4 = this.$onDismiss;
            MutableState<String> mutableState3 = this.$searchText$delegate;
            final List<ModelGroup> list3 = this.$filteredGroups;
            String str4 = this.$selectedGroupId;
            final List<Pair<ProviderInstance, List<ModelEntry>>> list4 = this.$allInstancesWithEntries;
            final MutableState<Set<String>> mutableState4 = this.$collapsedInstanceIds$delegate;
            String str5 = this.$activeEntryId;
            final Function0<Unit> function5 = this.$onEditGroups;
            final String str6 = this.$defaultPrimaryGroupId;
            final ProviderConfig providerConfig = this.$config;
            final Function1<String, Unit> function6 = this.$onSelectGroup;
            final Function2<String, String, Unit> function7 = this.$onSelectGroupEntry;
            final Function1<String, Unit> function8 = this.$onEditProvider;
            final Function1<String, Unit> function9 = this.$onSelectEntry;
            final ModelSearch.Result<ProviderInstance> result = this.$truncatedSearch;
            final MutableState<Set<String>> mutableState5 = this.$expandedGroupIds$delegate;
            final MutableState<String> mutableState6 = this.$quotaSheetInstanceId$delegate;
            final MutableState<ModelEntry> mutableState7 = this.$quickTestEntry$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor3);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            Composer $composer$iv2 = $composer;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i4 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$invoke_u24lambda_u2431 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, 136089123, "C440@21881L772,471@23452L39,480@23860L10,481@23930L11,483@24056L11,474@23588L19,485@24165L2428,472@23504L3104,535@26858L26,543@27360L23,544@27414L24,545@27478L30,546@27553L34,564@28540L715,577@29390L56339:ChatModelPickerSheet.kt#6dln9g");
            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer$iv2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer$iv2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv2.startReusableNode();
            if ($composer$iv2.getInserting()) {
                function0 = constructor4;
                $composer$iv2.createNode(function0);
            } else {
                function0 = constructor4;
                $composer$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer$iv2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                modifier$iv$iv = modifier$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2431_u24lambda_u241 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1622015270, "C446@22121L27,448@22191L43,449@22278L10,447@22165L208,452@22390L249:ChatModelPickerSheet.kt#6dln9g");
                SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), $composer$iv2, 0);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.model_picker_title, $composer$iv2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getTitleMedium(), $composer$iv2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenterEnd();
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer$iv2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv2.startReusableNode();
                if ($composer$iv2.getInserting()) {
                    function1 = constructor;
                    $composer$iv2.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer$iv2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer$iv2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    function2 = function1;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i8 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 2045662472, "C453@22488L133:ChatModelPickerSheet.kt#6dln9g");
                    str = str5;
                    MinisButtonKt.MinisTextButton(function4, null, false, null, null, null, null, null, null, ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10514getLambda2$app_githubDebug(), $composer$iv2, LZMA2Options.DICT_SIZE_MAX, 510);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.startReplaceGroup(420018431);
                    ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    it$iv = $composer$iv2.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = InteractionSourceKt.MutableInteractionSource();
                        $composer$iv2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    final MutableInteractionSource searchInteraction = (MutableInteractionSource) it$iv;
                    $composer$iv2.endReplaceGroup();
                    String strModelPickerSheet$lambda$3 = ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState3);
                    Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(4)), Dp.m7946constructorimpl(42));
                    TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium();
                    TextStyle textStyleM7406copyp1EtxEg = bodyMedium.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium.spanStyle.m7321getColor0d7_KjU() : MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getOnSurface(), (16777183 & 2) != 0 ? bodyMedium.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? bodyMedium.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium.paragraphStyle.getTextMotion() : null);
                    SolidColor solidColor = new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getPrimary(), null);
                    $composer$iv2.startReplaceGroup(420022763);
                    ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                    it$iv2 = $composer$iv2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        mutableState = mutableState3;
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$4$lambda$3(mutableState, (String) obj);
                            }
                        };
                        $composer$iv2.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    } else {
                        mutableState = mutableState3;
                    }
                    $composer$iv2.endReplaceGroup();
                    BasicTextFieldKt.BasicTextField(strModelPickerSheet$lambda$3, (Function1<? super String, Unit>) it$iv2, modifierM873height3ABfNKs, false, false, textStyleM7406copyp1EtxEg, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, searchInteraction, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1492770700, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function10, Composer composer, Integer num) {
                            invoke((Function2<? super Composer, ? super Integer, Unit>) function10, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Function2<? super Composer, ? super Integer, Unit> innerTextField, Composer $composer3, int $changed2) {
                            Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
                            ComposerKt.sourceInformation($composer3, "C515@25828L8,500@25027L553,519@26121L431,486@24231L2344:ChatModelPickerSheet.kt#6dln9g");
                            int $dirty = $changed2;
                            if (($changed2 & 6) == 0) {
                                $dirty |= $composer3.changedInstance(innerTextField) ? 4 : 2;
                            }
                            int $dirty2 = $dirty;
                            if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1492770700, $dirty2, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:486)");
                            }
                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                            String strModelPickerSheet$lambda$4 = ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState);
                            VisualTransformation none = VisualTransformation.INSTANCE.getNone();
                            TextFieldColors textFieldColorsColors = OutlinedTextFieldDefaults.INSTANCE.colors($composer3, 6);
                            PaddingValues paddingValuesM829PaddingValuesYgX7TsA = PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(0));
                            MutableInteractionSource mutableInteractionSource = searchInteraction;
                            Function2<Composer, Integer, Unit> function2M10515getLambda3$app_githubDebug = ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10515getLambda3$app_githubDebug();
                            Function2<Composer, Integer, Unit> function2M10516getLambda4$app_githubDebug = ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10516getLambda4$app_githubDebug();
                            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1503656179, true, new AnonymousClass1(mutableState), $composer3, 54);
                            final MutableInteractionSource mutableInteractionSource2 = searchInteraction;
                            outlinedTextFieldDefaults.DecorationBox(strModelPickerSheet$lambda$4, innerTextField, true, true, none, mutableInteractionSource, false, null, function2M10515getLambda3$app_githubDebug, function2M10516getLambda4$app_githubDebug, composableLambdaRememberComposableLambda, null, null, null, textFieldColorsColors, paddingValuesM829PaddingValuesYgX7TsA, ComposableLambdaKt.rememberComposableLambda(1015054407, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed3) {
                                    ComposerKt.sourceInformation($composer4, "C524@26423L8,520@26177L349:ChatModelPickerSheet.kt#6dln9g");
                                    if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1015054407, $changed3, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:520)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2873Container4EFweAY(true, false, mutableInteractionSource2, null, OutlinedTextFieldDefaults.INSTANCE.colors($composer4, 6), RoundedCornerShapeKt.RoundedCornerShape(50), 0.0f, 0.0f, $composer4, 100663734, 200);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, (($dirty2 << 3) & 112) | 920350080, 14352390, 14336);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1, reason: invalid class name */
                        /* JADX INFO: compiled from: ChatModelPickerSheet.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<String> $searchText$delegate;

                            AnonymousClass1(MutableState<String> mutableState) {
                                this.$searchText$delegate = mutableState;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer, int $changed) {
                                ComposerKt.sourceInformation($composer, "C502@25141L19,502@25120L404:ChatModelPickerSheet.kt#6dln9g");
                                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1503656179, $changed, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:501)");
                                    }
                                    if (ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(this.$searchText$delegate).length() > 0) {
                                        $composer.startReplaceGroup(-903757431);
                                        ComposerKt.sourceInformation($composer, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                        final MutableState<String> mutableState = this.$searchText$delegate;
                                        Object it$iv = $composer.rememberedValue();
                                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv = 
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0058: CONSTRUCTOR (r7v1 'value$iv' java.lang.Object) = (r0v12 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[DECLARE_VAR, MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:503) call: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes22.dex
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	... 35 more
                                                */
                                            /*
                                                this = this;
                                                java.lang.String r0 = "C502@25141L19,502@25120L404:ChatModelPickerSheet.kt#6dln9g"
                                                androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
                                                r0 = r11 & 3
                                                r1 = 2
                                                if (r0 != r1) goto L16
                                                boolean r0 = r10.getSkipping()
                                                if (r0 != 0) goto L11
                                                goto L16
                                            L11:
                                                r10.skipToGroupEnd()
                                                goto L85
                                            L16:
                                                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                                if (r0 == 0) goto L25
                                                r0 = -1
                                                java.lang.String r1 = "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:501)"
                                                r2 = -1503656179(0xffffffffa660070d, float:-7.7725167E-16)
                                                androidx.compose.runtime.ComposerKt.traceEventStart(r2, r11, r0, r1)
                                            L25:
                                                androidx.compose.runtime.MutableState<java.lang.String> r0 = r9.$searchText$delegate
                                                java.lang.String r0 = com.openminis.app.ui.chat.ChatModelPickerSheetKt.access$ModelPickerSheet$lambda$3(r0)
                                                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                                                int r0 = r0.length()
                                                r1 = 0
                                                if (r0 <= 0) goto L36
                                                r0 = 1
                                                goto L37
                                            L36:
                                                r0 = r1
                                            L37:
                                                if (r0 == 0) goto L7c
                                                r0 = -903757431(0xffffffffca21c189, float:-2650210.2)
                                                r10.startReplaceGroup(r0)
                                                java.lang.String r0 = "CC(remember):ChatModelPickerSheet.kt#9igjgp"
                                                androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
                                                androidx.compose.runtime.MutableState<java.lang.String> r0 = r9.$searchText$delegate
                                                r2 = r10
                                                r3 = 0
                                                java.lang.Object r4 = r2.rememberedValue()
                                                r5 = 0
                                                androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.INSTANCE
                                                java.lang.Object r6 = r6.getEmpty()
                                                if (r4 != r6) goto L61
                                                r6 = 0
                                                com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0 r7 = new com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0
                                                r7.<init>(r0)
                                                r0 = r7
                                                r2.updateRememberedValue(r0)
                                                r4 = r0
                                                goto L62
                                            L61:
                                            L62:
                                                r0 = r4
                                                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                                                r10.endReplaceGroup()
                                                com.openminis.app.ui.chat.ComposableSingletons$ChatModelPickerSheetKt r1 = com.openminis.app.ui.chat.ComposableSingletons$ChatModelPickerSheetKt.INSTANCE
                                                kotlin.jvm.functions.Function2 r5 = r1.m10517getLambda5$app_githubDebug()
                                                r7 = 196614(0x30006, float:2.75515E-40)
                                                r8 = 30
                                                r1 = 0
                                                r2 = 0
                                                r3 = 0
                                                r4 = 0
                                                r6 = r10
                                                androidx.compose.material3.IconButtonKt.IconButton(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                                            L7c:
                                                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                                if (r0 == 0) goto L85
                                                androidx.compose.runtime.ComposerKt.traceEventEnd()
                                            L85:
                                                return
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$1$lambda$0(MutableState $searchText$delegate) {
                                            ChatModelPickerSheetKt.ModelPickerSheet$lambda$4($searchText$delegate, "");
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }, $composer$iv2, 54), $composer$iv2, 100663728, 199680, 7896);
                                NestedScrollConnection pickerScrollGuard = SheetScrollGuardKt.rememberSheetScrollGuard($composer$iv2, 0);
                                final LazyListState pickerListState = LazyListStateKt.rememberLazyListState(0, 0, $composer$iv2, 0, 3);
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 683737348, "CC(remember):Effects.kt#9igjgp");
                                it$iv$iv = $composer$iv2.rememberedValue();
                                if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer$iv2);
                                    $composer$iv2.updateRememberedValue(value$iv$iv);
                                    it$iv$iv = value$iv$iv;
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                pickerScope = (CoroutineScope) it$iv$iv;
                                $composer$iv2.startReplaceGroup(420147254);
                                ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                it$iv3 = $composer$iv2.rememberedValue();
                                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                                    $composer$iv2.updateRememberedValue(value$iv3);
                                    it$iv3 = value$iv3;
                                }
                                selectedGroupRowTop$delegate = (MutableState) it$iv3;
                                $composer$iv2.endReplaceGroup();
                                $composer$iv2.startReplaceGroup(420149658);
                                ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                it$iv4 = $composer$iv2.rememberedValue();
                                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                    $composer$iv2.updateRememberedValue(value$iv4);
                                    it$iv4 = value$iv4;
                                }
                                final MutableState selectedGroupRowOnScreen$delegate = (MutableState) it$iv4;
                                $composer$iv2.endReplaceGroup();
                                index = 0;
                                if (!list3.isEmpty()) {
                                    str2 = str4;
                                    if (str2 != null) {
                                        $this$any$iv = list3;
                                        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                                            it5 = $this$any$iv.iterator();
                                            while (true) {
                                                if (!it5.hasNext()) {
                                                    z2 = false;
                                                    break;
                                                }
                                                Object element$iv = it5.next();
                                                it6 = (ModelGroup) element$iv;
                                                $this$any$iv2 = $this$any$iv;
                                                if (Intrinsics.areEqual(it6.getId(), str2)) {
                                                    z2 = true;
                                                    break;
                                                }
                                                $this$any$iv = $this$any$iv2;
                                            }
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            $composer$iv = $composer$iv2;
                                            pickerScope2 = pickerScope;
                                            pickerJumpTarget = TuplesKt.to(0, Integer.valueOf(invoke$lambda$31$lambda$6(selectedGroupRowTop$delegate)));
                                            mutableState2 = mutableState;
                                            str3 = str;
                                        } else {
                                            $composer$iv = $composer$iv2;
                                            pickerScope2 = pickerScope;
                                            mutableState2 = mutableState;
                                            str3 = str;
                                            pickerJumpTarget = null;
                                        }
                                    } else {
                                        if (ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState).length() == 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            i2 = 2;
                                        } else {
                                            i2 = 1;
                                        }
                                        index = 0 + i2;
                                    }
                                    boolean zInvoke$lambda$31$lambda$9 = invoke$lambda$31$lambda$9(selectedGroupRowOnScreen$delegate);
                                    $composer$iv2.startReplaceGroup(420181923);
                                    ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                    invalid$iv = $composer$iv2.changed(zInvoke$lambda$31$lambda$9) | $composer$iv2.changed(pickerJumpTarget);
                                    it$iv5 = $composer$iv2.rememberedValue();
                                    if (!invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv5 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda2
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return Boolean.valueOf(ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$16$lambda$15(pickerJumpTarget, pickerListState, str2, selectedGroupRowOnScreen$delegate));
                                            }
                                        });
                                        $composer$iv2.updateRememberedValue(value$iv5);
                                        it$iv5 = value$iv5;
                                    }
                                    State showJumpButton$delegate = (State) it$iv5;
                                    $composer$iv2.endReplaceGroup();
                                    Modifier modifier$iv4 = $this$invoke_u24lambda_u2431.weight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false);
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                                    measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                                    int $changed$iv$iv4 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                                    localMap$iv$iv = $composer$iv2.getCurrentCompositionLocalMap();
                                    pickerJumpTarget2 = pickerJumpTarget;
                                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv4);
                                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer$iv2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer$iv2.startReusableNode();
                                    if ($composer$iv2.getInserting()) {
                                        function3 = constructor2;
                                        $composer$iv2.createNode(function3);
                                    } else {
                                        function3 = constructor2;
                                        $composer$iv2.useNode();
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer$iv2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                        measurePolicy$iv2 = measurePolicy$iv;
                                        localMap$iv$iv2 = localMap$iv$iv;
                                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        int i10 = ((0 >> 6) & 112) | 6;
                                        BoxScope $this$invoke_u24lambda_u2431_u24lambda_u2430 = BoxScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                                        Modifier modifierNestedScroll$default = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard, null, 2, null);
                                        $composer$iv2.startReplaceGroup(-85928663);
                                        ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                        final String str7 = str2;
                                        invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                                        it$iv6 = $composer$iv2.rememberedValue();
                                        if (!invalid$iv2 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                                            $composer2 = $composer$iv2;
                                            final MutableState<String> mutableState8 = mutableState2;
                                            final String str8 = str3;
                                            Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str7, str6, str8, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate, function7, mutableState6, mutableState7, mutableState8, mutableState4, function9, function8, (LazyListScope) obj);
                                                }
                                            };
                                            $composer$iv2.updateRememberedValue(value$iv6);
                                            it$iv6 = value$iv6;
                                        } else {
                                            $composer2 = $composer$iv2;
                                        }
                                        $composer2.endReplaceGroup();
                                        LazyDslKt.LazyColumn(modifierNestedScroll$default, pickerListState, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                                        Composer $composer3 = $composer2;
                                        $composer3.startReplaceGroup(-84218320);
                                        ComposerKt.sourceInformation($composer3, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                                        if (pickerJumpTarget2 == null && invoke$lambda$31$lambda$17(showJumpButton$delegate)) {
                                            $composer3.startReplaceGroup(-84214278);
                                            ComposerKt.sourceInformation($composer3, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                            final CoroutineScope pickerScope3 = pickerScope2;
                                            boolean invalid$iv3 = $composer3.changedInstance(pickerScope3) | $composer3.changed(pickerListState) | $composer3.changed(pickerJumpTarget2);
                                            Object it$iv7 = $composer3.rememberedValue();
                                            if (invalid$iv3 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda4
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$29$lambda$28(pickerScope3, pickerListState, pickerJumpTarget2);
                                                    }
                                                };
                                                $composer3.updateRememberedValue(value$iv7);
                                                it$iv7 = value$iv7;
                                            }
                                            $composer3.endReplaceGroup();
                                            FloatingActionButtonKt.m2659SmallFloatingActionButtonXz6DiA((Function0) it$iv7, PaddingKt.m839paddingqDBjuR0$default($this$invoke_u24lambda_u2431_u24lambda_u2430.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), 0.0f, 0.0f, Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(12), 3, null), null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHighest(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary(), null, null, ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10520getLambda8$app_githubDebug(), $composer3, 12582912, 100);
                                        }
                                        $composer3.endReplaceGroup();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                        $composer$iv2.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                        $composer.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                    measurePolicy$iv2 = measurePolicy$iv;
                                    localMap$iv$iv2 = localMap$iv$iv;
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i11 = ($changed$iv$iv$iv4 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    int i12 = ((0 >> 6) & 112) | 6;
                                    BoxScope $this$invoke_u24lambda_u2431_u24lambda_u2431 = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                                    Modifier modifierNestedScroll$default2 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard, null, 2, null);
                                    $composer$iv2.startReplaceGroup(-85928663);
                                    ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                    final String str9 = str2;
                                    invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                                    it$iv6 = $composer$iv2.rememberedValue();
                                    if (invalid$iv2) {
                                    }
                                    $composer2 = $composer$iv2;
                                    final MutableState mutableState9 = mutableState2;
                                    final String str10 = str3;
                                    Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str9, str6, str10, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate, function7, mutableState6, mutableState7, mutableState9, mutableState4, function9, function8, (LazyListScope) obj);
                                        }
                                    };
                                    $composer$iv2.updateRememberedValue(value$iv8);
                                    it$iv6 = value$iv8;
                                    $composer2.endReplaceGroup();
                                    LazyDslKt.LazyColumn(modifierNestedScroll$default2, pickerListState, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                                    Composer $composer4 = $composer2;
                                    $composer4.startReplaceGroup(-84218320);
                                    ComposerKt.sourceInformation($composer4, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                                    if (pickerJumpTarget2 == null) {
                                    }
                                    $composer4.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    $composer$iv2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                str2 = str4;
                                if (str2 != null) {
                                    it = list4.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            $composer$iv = $composer$iv2;
                                            pickerScope2 = pickerScope;
                                            mutableState2 = mutableState;
                                            str3 = str;
                                            pickerJumpTarget = null;
                                            break;
                                        }
                                        Pair<ProviderInstance, List<ModelEntry>> next = it.next();
                                        ProviderInstance instance = next.component1();
                                        listComponent2 = next.component2();
                                        it2 = it;
                                        mutableState2 = mutableState;
                                        collapsed = ChatModelPickerSheetKt.ModelPickerSheet$lambda$12(mutableState4).contains(instance.getId());
                                        list = listComponent2;
                                        index$iv = 0;
                                        it3 = list.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                $composer$iv = $composer$iv2;
                                                str3 = str;
                                                index$iv = -1;
                                                break;
                                            }
                                            Object item$iv = it3.next();
                                            it4 = (ModelEntry) item$iv;
                                            list2 = list;
                                            $composer$iv = $composer$iv2;
                                            str3 = str;
                                            if (Intrinsics.areEqual(it4.getId(), str3)) {
                                                break;
                                            }
                                            index$iv++;
                                            str = str3;
                                            list = list2;
                                            $composer$iv2 = $composer$iv;
                                        }
                                        at = index$iv;
                                        if (at >= 0) {
                                            if (collapsed) {
                                                i = index;
                                            } else {
                                                i = index + 1 + at;
                                            }
                                            pickerScope2 = pickerScope;
                                            pickerJumpTarget = TuplesKt.to(Integer.valueOf(i), 0);
                                            break;
                                        }
                                        CoroutineScope pickerScope4 = pickerScope;
                                        if (collapsed) {
                                            size = 0;
                                        } else {
                                            size = listComponent2.size();
                                        }
                                        index += size + 1;
                                        str = str3;
                                        it = it2;
                                        pickerScope = pickerScope4;
                                        $composer$iv2 = $composer$iv;
                                        mutableState = mutableState2;
                                    }
                                } else {
                                    $composer$iv = $composer$iv2;
                                    pickerScope2 = pickerScope;
                                    mutableState2 = mutableState;
                                    str3 = str;
                                    pickerJumpTarget = null;
                                }
                                boolean zInvoke$lambda$31$lambda$10 = invoke$lambda$31$lambda$9(selectedGroupRowOnScreen$delegate);
                                $composer$iv2.startReplaceGroup(420181923);
                                ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                invalid$iv = $composer$iv2.changed(zInvoke$lambda$31$lambda$10) | $composer$iv2.changed(pickerJumpTarget);
                                it$iv5 = $composer$iv2.rememberedValue();
                                if (!invalid$iv) {
                                }
                                Object value$iv9 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Boolean.valueOf(ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$16$lambda$15(pickerJumpTarget, pickerListState, str2, selectedGroupRowOnScreen$delegate));
                                    }
                                });
                                $composer$iv2.updateRememberedValue(value$iv9);
                                it$iv5 = value$iv9;
                                State showJumpButton$delegate2 = (State) it$iv5;
                                $composer$iv2.endReplaceGroup();
                                Modifier modifier$iv5 = $this$invoke_u24lambda_u2431.weight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false);
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
                                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                                int $changed$iv$iv5 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                                localMap$iv$iv = $composer$iv2.getCurrentCompositionLocalMap();
                                pickerJumpTarget2 = pickerJumpTarget;
                                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv5);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer$iv2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer$iv2.startReusableNode();
                                if ($composer$iv2.getInserting()) {
                                    function3 = constructor2;
                                    $composer$iv2.createNode(function3);
                                } else {
                                    function3 = constructor2;
                                    $composer$iv2.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer$iv2);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                    measurePolicy$iv2 = measurePolicy$iv;
                                    localMap$iv$iv2 = localMap$iv$iv;
                                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    int i14 = ((0 >> 6) & 112) | 6;
                                    BoxScope $this$invoke_u24lambda_u2431_u24lambda_u2432 = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                                    Modifier modifierNestedScroll$default3 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard, null, 2, null);
                                    $composer$iv2.startReplaceGroup(-85928663);
                                    ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                    final String str11 = str2;
                                    invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                                    it$iv6 = $composer$iv2.rememberedValue();
                                    if (invalid$iv2) {
                                    }
                                    $composer2 = $composer$iv2;
                                    final MutableState mutableState10 = mutableState2;
                                    final String str12 = str3;
                                    Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str11, str6, str12, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate, function7, mutableState6, mutableState7, mutableState10, mutableState4, function9, function8, (LazyListScope) obj);
                                        }
                                    };
                                    $composer$iv2.updateRememberedValue(value$iv10);
                                    it$iv6 = value$iv10;
                                    $composer2.endReplaceGroup();
                                    LazyDslKt.LazyColumn(modifierNestedScroll$default3, pickerListState, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                                    Composer $composer5 = $composer2;
                                    $composer5.startReplaceGroup(-84218320);
                                    ComposerKt.sourceInformation($composer5, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                                    if (pickerJumpTarget2 == null) {
                                    }
                                    $composer5.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    $composer$iv2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                measurePolicy$iv2 = measurePolicy$iv;
                                localMap$iv$iv2 = localMap$iv$iv;
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                int i15 = ($changed$iv$iv$iv5 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                int i16 = ((0 >> 6) & 112) | 6;
                                BoxScope $this$invoke_u24lambda_u2431_u24lambda_u2433 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                                Modifier modifierNestedScroll$default4 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard, null, 2, null);
                                $composer$iv2.startReplaceGroup(-85928663);
                                ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                final String str13 = str2;
                                invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                                it$iv6 = $composer$iv2.rememberedValue();
                                if (invalid$iv2) {
                                }
                                $composer2 = $composer$iv2;
                                final MutableState mutableState11 = mutableState2;
                                final String str14 = str3;
                                Object value$iv11 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str13, str6, str14, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate, function7, mutableState6, mutableState7, mutableState11, mutableState4, function9, function8, (LazyListScope) obj);
                                    }
                                };
                                $composer$iv2.updateRememberedValue(value$iv11);
                                it$iv6 = value$iv11;
                                $composer2.endReplaceGroup();
                                LazyDslKt.LazyColumn(modifierNestedScroll$default4, pickerListState, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                                Composer $composer6 = $composer2;
                                $composer6.startReplaceGroup(-84218320);
                                ComposerKt.sourceInformation($composer6, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                                if (pickerJumpTarget2 == null) {
                                }
                                $composer6.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            function2 = function1;
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i17 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            int i18 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2045662472, "C453@22488L133:ChatModelPickerSheet.kt#6dln9g");
                            str = str5;
                            MinisButtonKt.MinisTextButton(function4, null, false, null, null, null, null, null, null, ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10514getLambda2$app_githubDebug(), $composer$iv2, LZMA2Options.DICT_SIZE_MAX, 510);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.startReplaceGroup(420018431);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            it$iv = $composer$iv2.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv12 = InteractionSourceKt.MutableInteractionSource();
                                $composer$iv2.updateRememberedValue(value$iv12);
                                it$iv = value$iv12;
                            }
                            final MutableInteractionSource searchInteraction2 = (MutableInteractionSource) it$iv;
                            $composer$iv2.endReplaceGroup();
                            String strModelPickerSheet$lambda$4 = ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState3);
                            Modifier modifierM873height3ABfNKs2 = SizeKt.m873height3ABfNKs(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(4)), Dp.m7946constructorimpl(42));
                            TextStyle bodyMedium2 = MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium();
                            TextStyle textStyleM7406copyp1EtxEg2 = bodyMedium2.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium2.spanStyle.m7321getColor0d7_KjU() : MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getOnSurface(), (16777183 & 2) != 0 ? bodyMedium2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? bodyMedium2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium2.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium2.paragraphStyle.getTextMotion() : null);
                            SolidColor solidColor2 = new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getPrimary(), null);
                            $composer$iv2.startReplaceGroup(420022763);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            it$iv2 = $composer$iv2.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                mutableState = mutableState3;
                                Object value$iv13 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$4$lambda$3(mutableState, (String) obj);
                                    }
                                };
                                $composer$iv2.updateRememberedValue(value$iv13);
                                it$iv2 = value$iv13;
                            } else {
                                mutableState = mutableState3;
                            }
                            $composer$iv2.endReplaceGroup();
                            BasicTextFieldKt.BasicTextField(strModelPickerSheet$lambda$4, (Function1<? super String, Unit>) it$iv2, modifierM873height3ABfNKs2, false, false, textStyleM7406copyp1EtxEg2, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, searchInteraction2, (Brush) solidColor2, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1492770700, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function10, Composer composer, Integer num) {
                                    invoke((Function2<? super Composer, ? super Integer, Unit>) function10, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Function2<? super Composer, ? super Integer, Unit> innerTextField, Composer $composer7, int $changed2) {
                                    Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
                                    ComposerKt.sourceInformation($composer7, "C515@25828L8,500@25027L553,519@26121L431,486@24231L2344:ChatModelPickerSheet.kt#6dln9g");
                                    int $dirty = $changed2;
                                    if (($changed2 & 6) == 0) {
                                        $dirty |= $composer7.changedInstance(innerTextField) ? 4 : 2;
                                    }
                                    int $dirty2 = $dirty;
                                    if (($dirty2 & 19) == 18 && $composer7.getSkipping()) {
                                        $composer7.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1492770700, $dirty2, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:486)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                                    String strModelPickerSheet$lambda$5 = ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState);
                                    VisualTransformation none = VisualTransformation.INSTANCE.getNone();
                                    TextFieldColors textFieldColorsColors = OutlinedTextFieldDefaults.INSTANCE.colors($composer7, 6);
                                    PaddingValues paddingValuesM829PaddingValuesYgX7TsA = PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(0));
                                    MutableInteractionSource mutableInteractionSource = searchInteraction2;
                                    Function2<Composer, Integer, Unit> function2M10515getLambda3$app_githubDebug = ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10515getLambda3$app_githubDebug();
                                    Function2<Composer, Integer, Unit> function2M10516getLambda4$app_githubDebug = ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10516getLambda4$app_githubDebug();
                                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1503656179, true, new AnonymousClass1(mutableState), $composer7, 54);
                                    final MutableInteractionSource mutableInteractionSource2 = searchInteraction2;
                                    outlinedTextFieldDefaults.DecorationBox(strModelPickerSheet$lambda$5, innerTextField, true, true, none, mutableInteractionSource, false, null, function2M10515getLambda3$app_githubDebug, function2M10516getLambda4$app_githubDebug, composableLambdaRememberComposableLambda, null, null, null, textFieldColorsColors, paddingValuesM829PaddingValuesYgX7TsA, ComposableLambdaKt.rememberComposableLambda(1015054407, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.2
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer8, int $changed3) {
                                            ComposerKt.sourceInformation($composer8, "C524@26423L8,520@26177L349:ChatModelPickerSheet.kt#6dln9g");
                                            if (($changed3 & 3) != 2 || !$composer8.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1015054407, $changed3, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:520)");
                                                }
                                                OutlinedTextFieldDefaults.INSTANCE.m2873Container4EFweAY(true, false, mutableInteractionSource2, null, OutlinedTextFieldDefaults.INSTANCE.colors($composer8, 6), RoundedCornerShapeKt.RoundedCornerShape(50), 0.0f, 0.0f, $composer8, 100663734, 200);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer8.skipToGroupEnd();
                                        }
                                    }, $composer7, 54), $composer7, (($dirty2 << 3) & 112) | 920350080, 14352390, 14336);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1, reason: invalid class name */
                                /* JADX INFO: compiled from: ChatModelPickerSheet.kt */
                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                    final /* synthetic */ MutableState<String> $searchText$delegate;

                                    AnonymousClass1(MutableState<String> mutableState) {
                                        this.$searchText$delegate = mutableState;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0058: CONSTRUCTOR (r7v1 'value$iv' java.lang.Object) = (r0v12 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[DECLARE_VAR, MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:503) call: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes22.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 30 more
                                        */
                                    public final void invoke(androidx.compose.runtime.Composer r10, int r11) {
                                        /*
                                            r9 = this;
                                            java.lang.String r0 = "C502@25141L19,502@25120L404:ChatModelPickerSheet.kt#6dln9g"
                                            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
                                            r0 = r11 & 3
                                            r1 = 2
                                            if (r0 != r1) goto L16
                                            boolean r0 = r10.getSkipping()
                                            if (r0 != 0) goto L11
                                            goto L16
                                        L11:
                                            r10.skipToGroupEnd()
                                            goto L85
                                        L16:
                                            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                            if (r0 == 0) goto L25
                                            r0 = -1
                                            java.lang.String r1 = "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:501)"
                                            r2 = -1503656179(0xffffffffa660070d, float:-7.7725167E-16)
                                            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r11, r0, r1)
                                        L25:
                                            androidx.compose.runtime.MutableState<java.lang.String> r0 = r9.$searchText$delegate
                                            java.lang.String r0 = com.openminis.app.ui.chat.ChatModelPickerSheetKt.access$ModelPickerSheet$lambda$3(r0)
                                            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                                            int r0 = r0.length()
                                            r1 = 0
                                            if (r0 <= 0) goto L36
                                            r0 = 1
                                            goto L37
                                        L36:
                                            r0 = r1
                                        L37:
                                            if (r0 == 0) goto L7c
                                            r0 = -903757431(0xffffffffca21c189, float:-2650210.2)
                                            r10.startReplaceGroup(r0)
                                            java.lang.String r0 = "CC(remember):ChatModelPickerSheet.kt#9igjgp"
                                            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
                                            androidx.compose.runtime.MutableState<java.lang.String> r0 = r9.$searchText$delegate
                                            r2 = r10
                                            r3 = 0
                                            java.lang.Object r4 = r2.rememberedValue()
                                            r5 = 0
                                            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.INSTANCE
                                            java.lang.Object r6 = r6.getEmpty()
                                            if (r4 != r6) goto L61
                                            r6 = 0
                                            com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0 r7 = new com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0
                                            r7.<init>(r0)
                                            r0 = r7
                                            r2.updateRememberedValue(r0)
                                            r4 = r0
                                            goto L62
                                        L61:
                                        L62:
                                            r0 = r4
                                            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                                            r10.endReplaceGroup()
                                            com.openminis.app.ui.chat.ComposableSingletons$ChatModelPickerSheetKt r1 = com.openminis.app.ui.chat.ComposableSingletons$ChatModelPickerSheetKt.INSTANCE
                                            kotlin.jvm.functions.Function2 r5 = r1.m10517getLambda5$app_githubDebug()
                                            r7 = 196614(0x30006, float:2.75515E-40)
                                            r8 = 30
                                            r1 = 0
                                            r2 = 0
                                            r3 = 0
                                            r4 = 0
                                            r6 = r10
                                            androidx.compose.material3.IconButtonKt.IconButton(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                                        L7c:
                                            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                            if (r0 == 0) goto L85
                                            androidx.compose.runtime.ComposerKt.traceEventEnd()
                                        L85:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(MutableState $searchText$delegate) {
                                        ChatModelPickerSheetKt.ModelPickerSheet$lambda$4($searchText$delegate, "");
                                        return Unit.INSTANCE;
                                    }
                                }
                            }, $composer$iv2, 54), $composer$iv2, 100663728, 199680, 7896);
                            NestedScrollConnection pickerScrollGuard2 = SheetScrollGuardKt.rememberSheetScrollGuard($composer$iv2, 0);
                            final LazyListState pickerListState2 = LazyListStateKt.rememberLazyListState(0, 0, $composer$iv2, 0, 3);
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 683737348, "CC(remember):Effects.kt#9igjgp");
                            it$iv$iv = $composer$iv2.rememberedValue();
                            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv$iv2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer$iv2);
                                $composer$iv2.updateRememberedValue(value$iv$iv2);
                                it$iv$iv = value$iv$iv2;
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            pickerScope = (CoroutineScope) it$iv$iv;
                            $composer$iv2.startReplaceGroup(420147254);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            it$iv3 = $composer$iv2.rememberedValue();
                            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                                $composer$iv2.updateRememberedValue(value$iv14);
                                it$iv3 = value$iv14;
                            }
                            selectedGroupRowTop$delegate = (MutableState) it$iv3;
                            $composer$iv2.endReplaceGroup();
                            $composer$iv2.startReplaceGroup(420149658);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            it$iv4 = $composer$iv2.rememberedValue();
                            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                $composer$iv2.updateRememberedValue(value$iv15);
                                it$iv4 = value$iv15;
                            }
                            final MutableState selectedGroupRowOnScreen$delegate2 = (MutableState) it$iv4;
                            $composer$iv2.endReplaceGroup();
                            index = 0;
                            if (!list3.isEmpty()) {
                                str2 = str4;
                                if (str2 != null) {
                                    $this$any$iv = list3;
                                    if (!($this$any$iv instanceof Collection)) {
                                        it5 = $this$any$iv.iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                z2 = false;
                                                break;
                                            }
                                            Object element$iv2 = it5.next();
                                            it6 = (ModelGroup) element$iv2;
                                            $this$any$iv2 = $this$any$iv;
                                            if (Intrinsics.areEqual(it6.getId(), str2)) {
                                                z2 = true;
                                                break;
                                            }
                                            $this$any$iv = $this$any$iv2;
                                        }
                                    } else {
                                        it5 = $this$any$iv.iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                z2 = false;
                                                break;
                                            }
                                            Object element$iv3 = it5.next();
                                            it6 = (ModelGroup) element$iv3;
                                            $this$any$iv2 = $this$any$iv;
                                            if (Intrinsics.areEqual(it6.getId(), str2)) {
                                                z2 = true;
                                                break;
                                            }
                                            $this$any$iv = $this$any$iv2;
                                        }
                                    }
                                    if (z2) {
                                        $composer$iv = $composer$iv2;
                                        pickerScope2 = pickerScope;
                                        pickerJumpTarget = TuplesKt.to(0, Integer.valueOf(invoke$lambda$31$lambda$6(selectedGroupRowTop$delegate)));
                                        mutableState2 = mutableState;
                                        str3 = str;
                                    } else {
                                        $composer$iv = $composer$iv2;
                                        pickerScope2 = pickerScope;
                                        mutableState2 = mutableState;
                                        str3 = str;
                                        pickerJumpTarget = null;
                                    }
                                } else {
                                    if (ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState).length() == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        i2 = 2;
                                    } else {
                                        i2 = 1;
                                    }
                                    index = 0 + i2;
                                }
                                boolean zInvoke$lambda$31$lambda$11 = invoke$lambda$31$lambda$9(selectedGroupRowOnScreen$delegate2);
                                $composer$iv2.startReplaceGroup(420181923);
                                ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                invalid$iv = $composer$iv2.changed(zInvoke$lambda$31$lambda$11) | $composer$iv2.changed(pickerJumpTarget);
                                it$iv5 = $composer$iv2.rememberedValue();
                                if (!invalid$iv) {
                                }
                                Object value$iv16 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Boolean.valueOf(ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$16$lambda$15(pickerJumpTarget, pickerListState2, str2, selectedGroupRowOnScreen$delegate2));
                                    }
                                });
                                $composer$iv2.updateRememberedValue(value$iv16);
                                it$iv5 = value$iv16;
                                State showJumpButton$delegate3 = (State) it$iv5;
                                $composer$iv2.endReplaceGroup();
                                Modifier modifier$iv6 = $this$invoke_u24lambda_u2431.weight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false);
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
                                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                                int $changed$iv$iv6 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                                localMap$iv$iv = $composer$iv2.getCurrentCompositionLocalMap();
                                pickerJumpTarget2 = pickerJumpTarget;
                                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv6);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer$iv2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer$iv2.startReusableNode();
                                if ($composer$iv2.getInserting()) {
                                    function3 = constructor2;
                                    $composer$iv2.createNode(function3);
                                } else {
                                    function3 = constructor2;
                                    $composer$iv2.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer$iv2);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                    measurePolicy$iv2 = measurePolicy$iv;
                                    localMap$iv$iv2 = localMap$iv$iv;
                                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i19 = ($changed$iv$iv$iv6 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    int i110 = ((0 >> 6) & 112) | 6;
                                    BoxScope $this$invoke_u24lambda_u2431_u24lambda_u2434 = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                                    Modifier modifierNestedScroll$default5 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard2, null, 2, null);
                                    $composer$iv2.startReplaceGroup(-85928663);
                                    ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                    final String str15 = str2;
                                    invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                                    it$iv6 = $composer$iv2.rememberedValue();
                                    if (invalid$iv2) {
                                    }
                                    $composer2 = $composer$iv2;
                                    final MutableState mutableState12 = mutableState2;
                                    final String str16 = str3;
                                    Object value$iv17 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str15, str6, str16, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate2, function7, mutableState6, mutableState7, mutableState12, mutableState4, function9, function8, (LazyListScope) obj);
                                        }
                                    };
                                    $composer$iv2.updateRememberedValue(value$iv17);
                                    it$iv6 = value$iv17;
                                    $composer2.endReplaceGroup();
                                    LazyDslKt.LazyColumn(modifierNestedScroll$default5, pickerListState2, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                                    Composer $composer7 = $composer2;
                                    $composer7.startReplaceGroup(-84218320);
                                    ComposerKt.sourceInformation($composer7, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                                    if (pickerJumpTarget2 == null) {
                                    }
                                    $composer7.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    $composer$iv2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                measurePolicy$iv2 = measurePolicy$iv;
                                localMap$iv$iv2 = localMap$iv$iv;
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                                int i111 = ($changed$iv$iv$iv6 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                int i112 = ((0 >> 6) & 112) | 6;
                                BoxScope $this$invoke_u24lambda_u2431_u24lambda_u2435 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                                Modifier modifierNestedScroll$default6 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard2, null, 2, null);
                                $composer$iv2.startReplaceGroup(-85928663);
                                ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                final String str17 = str2;
                                invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                                it$iv6 = $composer$iv2.rememberedValue();
                                if (invalid$iv2) {
                                }
                                $composer2 = $composer$iv2;
                                final MutableState mutableState13 = mutableState2;
                                final String str18 = str3;
                                Object value$iv18 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str17, str6, str18, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate2, function7, mutableState6, mutableState7, mutableState13, mutableState4, function9, function8, (LazyListScope) obj);
                                    }
                                };
                                $composer$iv2.updateRememberedValue(value$iv18);
                                it$iv6 = value$iv18;
                                $composer2.endReplaceGroup();
                                LazyDslKt.LazyColumn(modifierNestedScroll$default6, pickerListState2, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                                Composer $composer8 = $composer2;
                                $composer8.startReplaceGroup(-84218320);
                                ComposerKt.sourceInformation($composer8, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                                if (pickerJumpTarget2 == null) {
                                }
                                $composer8.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer8);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            str2 = str4;
                            if (str2 != null) {
                                it = list4.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        $composer$iv = $composer$iv2;
                                        pickerScope2 = pickerScope;
                                        mutableState2 = mutableState;
                                        str3 = str;
                                        pickerJumpTarget = null;
                                        break;
                                    }
                                    Pair<ProviderInstance, List<ModelEntry>> next2 = it.next();
                                    ProviderInstance instance2 = next2.component1();
                                    listComponent2 = next2.component2();
                                    it2 = it;
                                    mutableState2 = mutableState;
                                    collapsed = ChatModelPickerSheetKt.ModelPickerSheet$lambda$12(mutableState4).contains(instance2.getId());
                                    list = listComponent2;
                                    index$iv = 0;
                                    it3 = list.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            $composer$iv = $composer$iv2;
                                            str3 = str;
                                            index$iv = -1;
                                            break;
                                        }
                                        Object item$iv2 = it3.next();
                                        it4 = (ModelEntry) item$iv2;
                                        list2 = list;
                                        $composer$iv = $composer$iv2;
                                        str3 = str;
                                        if (Intrinsics.areEqual(it4.getId(), str3)) {
                                            break;
                                            break;
                                        }
                                        index$iv++;
                                        str = str3;
                                        list = list2;
                                        $composer$iv2 = $composer$iv;
                                    }
                                    at = index$iv;
                                    if (at >= 0) {
                                        if (collapsed) {
                                            i = index;
                                        } else {
                                            i = index + 1 + at;
                                        }
                                        pickerScope2 = pickerScope;
                                        pickerJumpTarget = TuplesKt.to(Integer.valueOf(i), 0);
                                        break;
                                    }
                                    CoroutineScope pickerScope5 = pickerScope;
                                    if (collapsed) {
                                        size = 0;
                                    } else {
                                        size = listComponent2.size();
                                    }
                                    index += size + 1;
                                    str = str3;
                                    it = it2;
                                    pickerScope = pickerScope5;
                                    $composer$iv2 = $composer$iv;
                                    mutableState = mutableState2;
                                }
                            } else {
                                $composer$iv = $composer$iv2;
                                pickerScope2 = pickerScope;
                                mutableState2 = mutableState;
                                str3 = str;
                                pickerJumpTarget = null;
                            }
                            boolean zInvoke$lambda$31$lambda$12 = invoke$lambda$31$lambda$9(selectedGroupRowOnScreen$delegate2);
                            $composer$iv2.startReplaceGroup(420181923);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            invalid$iv = $composer$iv2.changed(zInvoke$lambda$31$lambda$12) | $composer$iv2.changed(pickerJumpTarget);
                            it$iv5 = $composer$iv2.rememberedValue();
                            if (!invalid$iv) {
                            }
                            Object value$iv19 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$16$lambda$15(pickerJumpTarget, pickerListState2, str2, selectedGroupRowOnScreen$delegate2));
                                }
                            });
                            $composer$iv2.updateRememberedValue(value$iv19);
                            it$iv5 = value$iv19;
                            State showJumpButton$delegate4 = (State) it$iv5;
                            $composer$iv2.endReplaceGroup();
                            Modifier modifier$iv7 = $this$invoke_u24lambda_u2431.weight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false);
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv5 = Alignment.INSTANCE.getTopStart();
                            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                            int $changed$iv$iv7 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                            localMap$iv$iv = $composer$iv2.getCurrentCompositionLocalMap();
                            pickerJumpTarget2 = pickerJumpTarget;
                            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv7);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                function3 = constructor2;
                                $composer$iv2.createNode(function3);
                            } else {
                                function3 = constructor2;
                                $composer$iv2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer$iv2);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                measurePolicy$iv2 = measurePolicy$iv;
                                localMap$iv$iv2 = localMap$iv$iv;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                                int i113 = ($changed$iv$iv$iv7 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                int i114 = ((0 >> 6) & 112) | 6;
                                BoxScope $this$invoke_u24lambda_u2431_u24lambda_u2436 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                                Modifier modifierNestedScroll$default7 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard2, null, 2, null);
                                $composer$iv2.startReplaceGroup(-85928663);
                                ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                final String str19 = str2;
                                invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                                it$iv6 = $composer$iv2.rememberedValue();
                                if (invalid$iv2) {
                                }
                                $composer2 = $composer$iv2;
                                final MutableState mutableState14 = mutableState2;
                                final String str110 = str3;
                                Object value$iv110 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str19, str6, str110, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate2, function7, mutableState6, mutableState7, mutableState14, mutableState4, function9, function8, (LazyListScope) obj);
                                    }
                                };
                                $composer$iv2.updateRememberedValue(value$iv110);
                                it$iv6 = value$iv110;
                                $composer2.endReplaceGroup();
                                LazyDslKt.LazyColumn(modifierNestedScroll$default7, pickerListState2, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                                Composer $composer9 = $composer2;
                                $composer9.startReplaceGroup(-84218320);
                                ComposerKt.sourceInformation($composer9, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                                if (pickerJumpTarget2 == null) {
                                }
                                $composer9.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer9);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            measurePolicy$iv2 = measurePolicy$iv;
                            localMap$iv$iv2 = localMap$iv$iv;
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                            int i115 = ($changed$iv$iv$iv7 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            int i116 = ((0 >> 6) & 112) | 6;
                            BoxScope $this$invoke_u24lambda_u2431_u24lambda_u2437 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                            Modifier modifierNestedScroll$default8 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard2, null, 2, null);
                            $composer$iv2.startReplaceGroup(-85928663);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            final String str111 = str2;
                            invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                            it$iv6 = $composer$iv2.rememberedValue();
                            if (invalid$iv2) {
                            }
                            $composer2 = $composer$iv2;
                            final MutableState mutableState15 = mutableState2;
                            final String str112 = str3;
                            Object value$iv111 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str111, str6, str112, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate2, function7, mutableState6, mutableState7, mutableState15, mutableState4, function9, function8, (LazyListScope) obj);
                                }
                            };
                            $composer$iv2.updateRememberedValue(value$iv111);
                            it$iv6 = value$iv111;
                            $composer2.endReplaceGroup();
                            LazyDslKt.LazyColumn(modifierNestedScroll$default8, pickerListState2, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                            Composer $composer10 = $composer2;
                            $composer10.startReplaceGroup(-84218320);
                            ComposerKt.sourceInformation($composer10, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                            if (pickerJumpTarget2 == null) {
                            }
                            $composer10.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer10);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        modifier$iv$iv = modifier$iv2;
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i20 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i21 = ((390 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2431_u24lambda_u242 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1622015270, "C446@22121L27,448@22191L43,449@22278L10,447@22165L208,452@22390L249:ChatModelPickerSheet.kt#6dln9g");
                        SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), $composer$iv2, 0);
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.model_picker_title, $composer$iv2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getTitleMedium(), $composer$iv2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                        Modifier modifier$iv8 = RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Alignment contentAlignment$iv6 = Alignment.INSTANCE.getCenterEnd();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                        int $changed$iv$iv8 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer$iv2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv8);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            function1 = constructor;
                            $composer$iv2.createNode(function1);
                        } else {
                            function1 = constructor;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer$iv2);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                            function2 = function1;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                            int i117 = ($changed$iv$iv$iv8 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                            int i118 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2045662472, "C453@22488L133:ChatModelPickerSheet.kt#6dln9g");
                            str = str5;
                            MinisButtonKt.MinisTextButton(function4, null, false, null, null, null, null, null, null, ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10514getLambda2$app_githubDebug(), $composer$iv2, LZMA2Options.DICT_SIZE_MAX, 510);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.startReplaceGroup(420018431);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            it$iv = $composer$iv2.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv112 = InteractionSourceKt.MutableInteractionSource();
                                $composer$iv2.updateRememberedValue(value$iv112);
                                it$iv = value$iv112;
                            }
                            final MutableInteractionSource searchInteraction3 = (MutableInteractionSource) it$iv;
                            $composer$iv2.endReplaceGroup();
                            String strModelPickerSheet$lambda$5 = ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState3);
                            Modifier modifierM873height3ABfNKs3 = SizeKt.m873height3ABfNKs(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(4)), Dp.m7946constructorimpl(42));
                            TextStyle bodyMedium3 = MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium();
                            TextStyle textStyleM7406copyp1EtxEg3 = bodyMedium3.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium3.spanStyle.m7321getColor0d7_KjU() : MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getOnSurface(), (16777183 & 2) != 0 ? bodyMedium3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? bodyMedium3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium3.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium3.paragraphStyle.getTextMotion() : null);
                            SolidColor solidColor3 = new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getPrimary(), null);
                            $composer$iv2.startReplaceGroup(420022763);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            it$iv2 = $composer$iv2.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                mutableState = mutableState3;
                                Object value$iv113 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$4$lambda$3(mutableState, (String) obj);
                                    }
                                };
                                $composer$iv2.updateRememberedValue(value$iv113);
                                it$iv2 = value$iv113;
                            } else {
                                mutableState = mutableState3;
                            }
                            $composer$iv2.endReplaceGroup();
                            BasicTextFieldKt.BasicTextField(strModelPickerSheet$lambda$5, (Function1<? super String, Unit>) it$iv2, modifierM873height3ABfNKs3, false, false, textStyleM7406copyp1EtxEg3, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, searchInteraction3, (Brush) solidColor3, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1492770700, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function10, Composer composer, Integer num) {
                                    invoke((Function2<? super Composer, ? super Integer, Unit>) function10, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Function2<? super Composer, ? super Integer, Unit> innerTextField, Composer $composer11, int $changed2) {
                                    Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
                                    ComposerKt.sourceInformation($composer11, "C515@25828L8,500@25027L553,519@26121L431,486@24231L2344:ChatModelPickerSheet.kt#6dln9g");
                                    int $dirty = $changed2;
                                    if (($changed2 & 6) == 0) {
                                        $dirty |= $composer11.changedInstance(innerTextField) ? 4 : 2;
                                    }
                                    int $dirty2 = $dirty;
                                    if (($dirty2 & 19) == 18 && $composer11.getSkipping()) {
                                        $composer11.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1492770700, $dirty2, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:486)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                                    String strModelPickerSheet$lambda$6 = ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState);
                                    VisualTransformation none = VisualTransformation.INSTANCE.getNone();
                                    TextFieldColors textFieldColorsColors = OutlinedTextFieldDefaults.INSTANCE.colors($composer11, 6);
                                    PaddingValues paddingValuesM829PaddingValuesYgX7TsA = PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(0));
                                    MutableInteractionSource mutableInteractionSource = searchInteraction3;
                                    Function2<Composer, Integer, Unit> function2M10515getLambda3$app_githubDebug = ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10515getLambda3$app_githubDebug();
                                    Function2<Composer, Integer, Unit> function2M10516getLambda4$app_githubDebug = ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10516getLambda4$app_githubDebug();
                                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1503656179, true, new AnonymousClass1(mutableState), $composer11, 54);
                                    final MutableInteractionSource mutableInteractionSource2 = searchInteraction3;
                                    outlinedTextFieldDefaults.DecorationBox(strModelPickerSheet$lambda$6, innerTextField, true, true, none, mutableInteractionSource, false, null, function2M10515getLambda3$app_githubDebug, function2M10516getLambda4$app_githubDebug, composableLambdaRememberComposableLambda, null, null, null, textFieldColorsColors, paddingValuesM829PaddingValuesYgX7TsA, ComposableLambdaKt.rememberComposableLambda(1015054407, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.2
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer12, int $changed3) {
                                            ComposerKt.sourceInformation($composer12, "C524@26423L8,520@26177L349:ChatModelPickerSheet.kt#6dln9g");
                                            if (($changed3 & 3) != 2 || !$composer12.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1015054407, $changed3, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:520)");
                                                }
                                                OutlinedTextFieldDefaults.INSTANCE.m2873Container4EFweAY(true, false, mutableInteractionSource2, null, OutlinedTextFieldDefaults.INSTANCE.colors($composer12, 6), RoundedCornerShapeKt.RoundedCornerShape(50), 0.0f, 0.0f, $composer12, 100663734, 200);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer12.skipToGroupEnd();
                                        }
                                    }, $composer11, 54), $composer11, (($dirty2 << 3) & 112) | 920350080, 14352390, 14336);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1, reason: invalid class name */
                                /* JADX INFO: compiled from: ChatModelPickerSheet.kt */
                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                    final /* synthetic */ MutableState<String> $searchText$delegate;

                                    AnonymousClass1(MutableState<String> mutableState) {
                                        this.$searchText$delegate = mutableState;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0058: CONSTRUCTOR (r7v1 'value$iv' java.lang.Object) = (r0v12 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[DECLARE_VAR, MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:503) call: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes22.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 29 more
                                        */
                                    public final void invoke(androidx.compose.runtime.Composer r10, int r11) {
                                        /*
                                            r9 = this;
                                            java.lang.String r0 = "C502@25141L19,502@25120L404:ChatModelPickerSheet.kt#6dln9g"
                                            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
                                            r0 = r11 & 3
                                            r1 = 2
                                            if (r0 != r1) goto L16
                                            boolean r0 = r10.getSkipping()
                                            if (r0 != 0) goto L11
                                            goto L16
                                        L11:
                                            r10.skipToGroupEnd()
                                            goto L85
                                        L16:
                                            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                            if (r0 == 0) goto L25
                                            r0 = -1
                                            java.lang.String r1 = "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:501)"
                                            r2 = -1503656179(0xffffffffa660070d, float:-7.7725167E-16)
                                            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r11, r0, r1)
                                        L25:
                                            androidx.compose.runtime.MutableState<java.lang.String> r0 = r9.$searchText$delegate
                                            java.lang.String r0 = com.openminis.app.ui.chat.ChatModelPickerSheetKt.access$ModelPickerSheet$lambda$3(r0)
                                            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                                            int r0 = r0.length()
                                            r1 = 0
                                            if (r0 <= 0) goto L36
                                            r0 = 1
                                            goto L37
                                        L36:
                                            r0 = r1
                                        L37:
                                            if (r0 == 0) goto L7c
                                            r0 = -903757431(0xffffffffca21c189, float:-2650210.2)
                                            r10.startReplaceGroup(r0)
                                            java.lang.String r0 = "CC(remember):ChatModelPickerSheet.kt#9igjgp"
                                            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
                                            androidx.compose.runtime.MutableState<java.lang.String> r0 = r9.$searchText$delegate
                                            r2 = r10
                                            r3 = 0
                                            java.lang.Object r4 = r2.rememberedValue()
                                            r5 = 0
                                            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.INSTANCE
                                            java.lang.Object r6 = r6.getEmpty()
                                            if (r4 != r6) goto L61
                                            r6 = 0
                                            com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0 r7 = new com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0
                                            r7.<init>(r0)
                                            r0 = r7
                                            r2.updateRememberedValue(r0)
                                            r4 = r0
                                            goto L62
                                        L61:
                                        L62:
                                            r0 = r4
                                            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                                            r10.endReplaceGroup()
                                            com.openminis.app.ui.chat.ComposableSingletons$ChatModelPickerSheetKt r1 = com.openminis.app.ui.chat.ComposableSingletons$ChatModelPickerSheetKt.INSTANCE
                                            kotlin.jvm.functions.Function2 r5 = r1.m10517getLambda5$app_githubDebug()
                                            r7 = 196614(0x30006, float:2.75515E-40)
                                            r8 = 30
                                            r1 = 0
                                            r2 = 0
                                            r3 = 0
                                            r4 = 0
                                            r6 = r10
                                            androidx.compose.material3.IconButtonKt.IconButton(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                                        L7c:
                                            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                            if (r0 == 0) goto L85
                                            androidx.compose.runtime.ComposerKt.traceEventEnd()
                                        L85:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(MutableState $searchText$delegate) {
                                        ChatModelPickerSheetKt.ModelPickerSheet$lambda$4($searchText$delegate, "");
                                        return Unit.INSTANCE;
                                    }
                                }
                            }, $composer$iv2, 54), $composer$iv2, 100663728, 199680, 7896);
                            NestedScrollConnection pickerScrollGuard3 = SheetScrollGuardKt.rememberSheetScrollGuard($composer$iv2, 0);
                            final LazyListState pickerListState3 = LazyListStateKt.rememberLazyListState(0, 0, $composer$iv2, 0, 3);
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 683737348, "CC(remember):Effects.kt#9igjgp");
                            it$iv$iv = $composer$iv2.rememberedValue();
                            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv$iv3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer$iv2);
                                $composer$iv2.updateRememberedValue(value$iv$iv3);
                                it$iv$iv = value$iv$iv3;
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            pickerScope = (CoroutineScope) it$iv$iv;
                            $composer$iv2.startReplaceGroup(420147254);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            it$iv3 = $composer$iv2.rememberedValue();
                            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv114 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                                $composer$iv2.updateRememberedValue(value$iv114);
                                it$iv3 = value$iv114;
                            }
                            selectedGroupRowTop$delegate = (MutableState) it$iv3;
                            $composer$iv2.endReplaceGroup();
                            $composer$iv2.startReplaceGroup(420149658);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            it$iv4 = $composer$iv2.rememberedValue();
                            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv115 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                $composer$iv2.updateRememberedValue(value$iv115);
                                it$iv4 = value$iv115;
                            }
                            final MutableState selectedGroupRowOnScreen$delegate3 = (MutableState) it$iv4;
                            $composer$iv2.endReplaceGroup();
                            index = 0;
                            if (!list3.isEmpty()) {
                                str2 = str4;
                                if (str2 != null) {
                                    $this$any$iv = list3;
                                    if (!($this$any$iv instanceof Collection)) {
                                        it5 = $this$any$iv.iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                z2 = false;
                                                break;
                                            }
                                            Object element$iv4 = it5.next();
                                            it6 = (ModelGroup) element$iv4;
                                            $this$any$iv2 = $this$any$iv;
                                            if (Intrinsics.areEqual(it6.getId(), str2)) {
                                                z2 = true;
                                                break;
                                            }
                                            $this$any$iv = $this$any$iv2;
                                        }
                                    } else {
                                        it5 = $this$any$iv.iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                z2 = false;
                                                break;
                                            }
                                            Object element$iv5 = it5.next();
                                            it6 = (ModelGroup) element$iv5;
                                            $this$any$iv2 = $this$any$iv;
                                            if (Intrinsics.areEqual(it6.getId(), str2)) {
                                                z2 = true;
                                                break;
                                            }
                                            $this$any$iv = $this$any$iv2;
                                        }
                                    }
                                    if (z2) {
                                        $composer$iv = $composer$iv2;
                                        pickerScope2 = pickerScope;
                                        pickerJumpTarget = TuplesKt.to(0, Integer.valueOf(invoke$lambda$31$lambda$6(selectedGroupRowTop$delegate)));
                                        mutableState2 = mutableState;
                                        str3 = str;
                                    } else {
                                        $composer$iv = $composer$iv2;
                                        pickerScope2 = pickerScope;
                                        mutableState2 = mutableState;
                                        str3 = str;
                                        pickerJumpTarget = null;
                                    }
                                } else {
                                    if (ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState).length() == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        i2 = 2;
                                    } else {
                                        i2 = 1;
                                    }
                                    index = 0 + i2;
                                }
                                boolean zInvoke$lambda$31$lambda$13 = invoke$lambda$31$lambda$9(selectedGroupRowOnScreen$delegate3);
                                $composer$iv2.startReplaceGroup(420181923);
                                ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                invalid$iv = $composer$iv2.changed(zInvoke$lambda$31$lambda$13) | $composer$iv2.changed(pickerJumpTarget);
                                it$iv5 = $composer$iv2.rememberedValue();
                                if (!invalid$iv) {
                                }
                                Object value$iv116 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Boolean.valueOf(ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$16$lambda$15(pickerJumpTarget, pickerListState3, str2, selectedGroupRowOnScreen$delegate3));
                                    }
                                });
                                $composer$iv2.updateRememberedValue(value$iv116);
                                it$iv5 = value$iv116;
                                State showJumpButton$delegate5 = (State) it$iv5;
                                $composer$iv2.endReplaceGroup();
                                Modifier modifier$iv9 = $this$invoke_u24lambda_u2431.weight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false);
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Alignment contentAlignment$iv7 = Alignment.INSTANCE.getTopStart();
                                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                                int $changed$iv$iv9 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                                localMap$iv$iv = $composer$iv2.getCurrentCompositionLocalMap();
                                pickerJumpTarget2 = pickerJumpTarget;
                                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv9);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer$iv2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer$iv2.startReusableNode();
                                if ($composer$iv2.getInserting()) {
                                    function3 = constructor2;
                                    $composer$iv2.createNode(function3);
                                } else {
                                    function3 = constructor2;
                                    $composer$iv2.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer$iv2);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                    measurePolicy$iv2 = measurePolicy$iv;
                                    localMap$iv$iv2 = localMap$iv$iv;
                                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i119 = ($changed$iv$iv$iv9 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    int i1110 = ((0 >> 6) & 112) | 6;
                                    BoxScope $this$invoke_u24lambda_u2431_u24lambda_u2438 = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                                    Modifier modifierNestedScroll$default9 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard3, null, 2, null);
                                    $composer$iv2.startReplaceGroup(-85928663);
                                    ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                    final String str113 = str2;
                                    invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                                    it$iv6 = $composer$iv2.rememberedValue();
                                    if (invalid$iv2) {
                                    }
                                    $composer2 = $composer$iv2;
                                    final MutableState mutableState16 = mutableState2;
                                    final String str114 = str3;
                                    Object value$iv117 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str113, str6, str114, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate3, function7, mutableState6, mutableState7, mutableState16, mutableState4, function9, function8, (LazyListScope) obj);
                                        }
                                    };
                                    $composer$iv2.updateRememberedValue(value$iv117);
                                    it$iv6 = value$iv117;
                                    $composer2.endReplaceGroup();
                                    LazyDslKt.LazyColumn(modifierNestedScroll$default9, pickerListState3, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                                    Composer $composer11 = $composer2;
                                    $composer11.startReplaceGroup(-84218320);
                                    ComposerKt.sourceInformation($composer11, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                                    if (pickerJumpTarget2 == null) {
                                    }
                                    $composer11.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd($composer11);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    $composer$iv2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                measurePolicy$iv2 = measurePolicy$iv;
                                localMap$iv$iv2 = localMap$iv$iv;
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash9);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                                int i1111 = ($changed$iv$iv$iv9 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                int i1112 = ((0 >> 6) & 112) | 6;
                                BoxScope $this$invoke_u24lambda_u2431_u24lambda_u2439 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                                Modifier modifierNestedScroll$default10 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard3, null, 2, null);
                                $composer$iv2.startReplaceGroup(-85928663);
                                ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                final String str115 = str2;
                                invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                                it$iv6 = $composer$iv2.rememberedValue();
                                if (invalid$iv2) {
                                }
                                $composer2 = $composer$iv2;
                                final MutableState mutableState17 = mutableState2;
                                final String str116 = str3;
                                Object value$iv118 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str115, str6, str116, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate3, function7, mutableState6, mutableState7, mutableState17, mutableState4, function9, function8, (LazyListScope) obj);
                                    }
                                };
                                $composer$iv2.updateRememberedValue(value$iv118);
                                it$iv6 = value$iv118;
                                $composer2.endReplaceGroup();
                                LazyDslKt.LazyColumn(modifierNestedScroll$default10, pickerListState3, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                                Composer $composer12 = $composer2;
                                $composer12.startReplaceGroup(-84218320);
                                ComposerKt.sourceInformation($composer12, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                                if (pickerJumpTarget2 == null) {
                                }
                                $composer12.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            str2 = str4;
                            if (str2 != null) {
                                it = list4.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        $composer$iv = $composer$iv2;
                                        pickerScope2 = pickerScope;
                                        mutableState2 = mutableState;
                                        str3 = str;
                                        pickerJumpTarget = null;
                                        break;
                                    }
                                    Pair<ProviderInstance, List<ModelEntry>> next3 = it.next();
                                    ProviderInstance instance3 = next3.component1();
                                    listComponent2 = next3.component2();
                                    it2 = it;
                                    mutableState2 = mutableState;
                                    collapsed = ChatModelPickerSheetKt.ModelPickerSheet$lambda$12(mutableState4).contains(instance3.getId());
                                    list = listComponent2;
                                    index$iv = 0;
                                    it3 = list.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            $composer$iv = $composer$iv2;
                                            str3 = str;
                                            index$iv = -1;
                                            break;
                                        }
                                        Object item$iv3 = it3.next();
                                        it4 = (ModelEntry) item$iv3;
                                        list2 = list;
                                        $composer$iv = $composer$iv2;
                                        str3 = str;
                                        if (Intrinsics.areEqual(it4.getId(), str3)) {
                                            break;
                                            break;
                                        }
                                        index$iv++;
                                        str = str3;
                                        list = list2;
                                        $composer$iv2 = $composer$iv;
                                    }
                                    at = index$iv;
                                    if (at >= 0) {
                                        if (collapsed) {
                                            i = index;
                                        } else {
                                            i = index + 1 + at;
                                        }
                                        pickerScope2 = pickerScope;
                                        pickerJumpTarget = TuplesKt.to(Integer.valueOf(i), 0);
                                        break;
                                    }
                                    CoroutineScope pickerScope6 = pickerScope;
                                    if (collapsed) {
                                        size = 0;
                                    } else {
                                        size = listComponent2.size();
                                    }
                                    index += size + 1;
                                    str = str3;
                                    it = it2;
                                    pickerScope = pickerScope6;
                                    $composer$iv2 = $composer$iv;
                                    mutableState = mutableState2;
                                }
                            } else {
                                $composer$iv = $composer$iv2;
                                pickerScope2 = pickerScope;
                                mutableState2 = mutableState;
                                str3 = str;
                                pickerJumpTarget = null;
                            }
                            boolean zInvoke$lambda$31$lambda$14 = invoke$lambda$31$lambda$9(selectedGroupRowOnScreen$delegate3);
                            $composer$iv2.startReplaceGroup(420181923);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            invalid$iv = $composer$iv2.changed(zInvoke$lambda$31$lambda$14) | $composer$iv2.changed(pickerJumpTarget);
                            it$iv5 = $composer$iv2.rememberedValue();
                            if (!invalid$iv) {
                            }
                            Object value$iv119 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$16$lambda$15(pickerJumpTarget, pickerListState3, str2, selectedGroupRowOnScreen$delegate3));
                                }
                            });
                            $composer$iv2.updateRememberedValue(value$iv119);
                            it$iv5 = value$iv119;
                            State showJumpButton$delegate6 = (State) it$iv5;
                            $composer$iv2.endReplaceGroup();
                            Modifier modifier$iv10 = $this$invoke_u24lambda_u2431.weight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false);
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv8 = Alignment.INSTANCE.getTopStart();
                            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                            int $changed$iv$iv10 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                            localMap$iv$iv = $composer$iv2.getCurrentCompositionLocalMap();
                            pickerJumpTarget2 = pickerJumpTarget;
                            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv10);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                function3 = constructor2;
                                $composer$iv2.createNode(function3);
                            } else {
                                function3 = constructor2;
                                $composer$iv2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer$iv2);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                measurePolicy$iv2 = measurePolicy$iv;
                                localMap$iv$iv2 = localMap$iv$iv;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                                int i1113 = ($changed$iv$iv$iv10 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                int i1114 = ((0 >> 6) & 112) | 6;
                                BoxScope $this$invoke_u24lambda_u2431_u24lambda_u24310 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                                Modifier modifierNestedScroll$default11 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard3, null, 2, null);
                                $composer$iv2.startReplaceGroup(-85928663);
                                ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                final String str117 = str2;
                                invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                                it$iv6 = $composer$iv2.rememberedValue();
                                if (invalid$iv2) {
                                }
                                $composer2 = $composer$iv2;
                                final MutableState mutableState18 = mutableState2;
                                final String str118 = str3;
                                Object value$iv1110 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str117, str6, str118, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate3, function7, mutableState6, mutableState7, mutableState18, mutableState4, function9, function8, (LazyListScope) obj);
                                    }
                                };
                                $composer$iv2.updateRememberedValue(value$iv1110);
                                it$iv6 = value$iv1110;
                                $composer2.endReplaceGroup();
                                LazyDslKt.LazyColumn(modifierNestedScroll$default11, pickerListState3, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                                Composer $composer13 = $composer2;
                                $composer13.startReplaceGroup(-84218320);
                                ComposerKt.sourceInformation($composer13, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                                if (pickerJumpTarget2 == null) {
                                }
                                $composer13.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer13);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            measurePolicy$iv2 = measurePolicy$iv;
                            localMap$iv$iv2 = localMap$iv$iv;
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                            int i1115 = ($changed$iv$iv$iv10 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            int i1116 = ((0 >> 6) & 112) | 6;
                            BoxScope $this$invoke_u24lambda_u2431_u24lambda_u24311 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                            Modifier modifierNestedScroll$default12 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard3, null, 2, null);
                            $composer$iv2.startReplaceGroup(-85928663);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            final String str119 = str2;
                            invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                            it$iv6 = $composer$iv2.rememberedValue();
                            if (invalid$iv2) {
                            }
                            $composer2 = $composer$iv2;
                            final MutableState mutableState19 = mutableState2;
                            final String str1110 = str3;
                            Object value$iv1111 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str119, str6, str1110, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate3, function7, mutableState6, mutableState7, mutableState19, mutableState4, function9, function8, (LazyListScope) obj);
                                }
                            };
                            $composer$iv2.updateRememberedValue(value$iv1111);
                            it$iv6 = value$iv1111;
                            $composer2.endReplaceGroup();
                            LazyDslKt.LazyColumn(modifierNestedScroll$default12, pickerListState3, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                            Composer $composer14 = $composer2;
                            $composer14.startReplaceGroup(-84218320);
                            ComposerKt.sourceInformation($composer14, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                            if (pickerJumpTarget2 == null) {
                            }
                            $composer14.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer14);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        function2 = function1;
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash8);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1117 = ($changed$iv$iv$iv8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        int i1118 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2045662472, "C453@22488L133:ChatModelPickerSheet.kt#6dln9g");
                        str = str5;
                        MinisButtonKt.MinisTextButton(function4, null, false, null, null, null, null, null, null, ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10514getLambda2$app_githubDebug(), $composer$iv2, LZMA2Options.DICT_SIZE_MAX, 510);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.startReplaceGroup(420018431);
                        ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                        it$iv = $composer$iv2.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv1112 = InteractionSourceKt.MutableInteractionSource();
                            $composer$iv2.updateRememberedValue(value$iv1112);
                            it$iv = value$iv1112;
                        }
                        final MutableInteractionSource searchInteraction4 = (MutableInteractionSource) it$iv;
                        $composer$iv2.endReplaceGroup();
                        String strModelPickerSheet$lambda$6 = ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState3);
                        Modifier modifierM873height3ABfNKs4 = SizeKt.m873height3ABfNKs(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(4)), Dp.m7946constructorimpl(42));
                        TextStyle bodyMedium4 = MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium();
                        TextStyle textStyleM7406copyp1EtxEg4 = bodyMedium4.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium4.spanStyle.m7321getColor0d7_KjU() : MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getOnSurface(), (16777183 & 2) != 0 ? bodyMedium4.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium4.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? bodyMedium4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium4.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium4.paragraphStyle.getTextMotion() : null);
                        SolidColor solidColor4 = new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getPrimary(), null);
                        $composer$iv2.startReplaceGroup(420022763);
                        ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                        it$iv2 = $composer$iv2.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            mutableState = mutableState3;
                            Object value$iv1113 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$4$lambda$3(mutableState, (String) obj);
                                }
                            };
                            $composer$iv2.updateRememberedValue(value$iv1113);
                            it$iv2 = value$iv1113;
                        } else {
                            mutableState = mutableState3;
                        }
                        $composer$iv2.endReplaceGroup();
                        BasicTextFieldKt.BasicTextField(strModelPickerSheet$lambda$6, (Function1<? super String, Unit>) it$iv2, modifierM873height3ABfNKs4, false, false, textStyleM7406copyp1EtxEg4, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, searchInteraction4, (Brush) solidColor4, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1492770700, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function10, Composer composer, Integer num) {
                                invoke((Function2<? super Composer, ? super Integer, Unit>) function10, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Function2<? super Composer, ? super Integer, Unit> innerTextField, Composer $composer15, int $changed2) {
                                Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
                                ComposerKt.sourceInformation($composer15, "C515@25828L8,500@25027L553,519@26121L431,486@24231L2344:ChatModelPickerSheet.kt#6dln9g");
                                int $dirty = $changed2;
                                if (($changed2 & 6) == 0) {
                                    $dirty |= $composer15.changedInstance(innerTextField) ? 4 : 2;
                                }
                                int $dirty2 = $dirty;
                                if (($dirty2 & 19) == 18 && $composer15.getSkipping()) {
                                    $composer15.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1492770700, $dirty2, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:486)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                                String strModelPickerSheet$lambda$7 = ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState);
                                VisualTransformation none = VisualTransformation.INSTANCE.getNone();
                                TextFieldColors textFieldColorsColors = OutlinedTextFieldDefaults.INSTANCE.colors($composer15, 6);
                                PaddingValues paddingValuesM829PaddingValuesYgX7TsA = PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(0));
                                MutableInteractionSource mutableInteractionSource = searchInteraction4;
                                Function2<Composer, Integer, Unit> function2M10515getLambda3$app_githubDebug = ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10515getLambda3$app_githubDebug();
                                Function2<Composer, Integer, Unit> function2M10516getLambda4$app_githubDebug = ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10516getLambda4$app_githubDebug();
                                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1503656179, true, new AnonymousClass1(mutableState), $composer15, 54);
                                final MutableInteractionSource mutableInteractionSource2 = searchInteraction4;
                                outlinedTextFieldDefaults.DecorationBox(strModelPickerSheet$lambda$7, innerTextField, true, true, none, mutableInteractionSource, false, null, function2M10515getLambda3$app_githubDebug, function2M10516getLambda4$app_githubDebug, composableLambdaRememberComposableLambda, null, null, null, textFieldColorsColors, paddingValuesM829PaddingValuesYgX7TsA, ComposableLambdaKt.rememberComposableLambda(1015054407, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer16, int $changed3) {
                                        ComposerKt.sourceInformation($composer16, "C524@26423L8,520@26177L349:ChatModelPickerSheet.kt#6dln9g");
                                        if (($changed3 & 3) != 2 || !$composer16.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1015054407, $changed3, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:520)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2873Container4EFweAY(true, false, mutableInteractionSource2, null, OutlinedTextFieldDefaults.INSTANCE.colors($composer16, 6), RoundedCornerShapeKt.RoundedCornerShape(50), 0.0f, 0.0f, $composer16, 100663734, 200);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer16.skipToGroupEnd();
                                    }
                                }, $composer15, 54), $composer15, (($dirty2 << 3) & 112) | 920350080, 14352390, 14336);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1, reason: invalid class name */
                            /* JADX INFO: compiled from: ChatModelPickerSheet.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                final /* synthetic */ MutableState<String> $searchText$delegate;

                                AnonymousClass1(MutableState<String> mutableState) {
                                    this.$searchText$delegate = mutableState;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0058: CONSTRUCTOR (r7v1 'value$iv' java.lang.Object) = (r0v12 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[DECLARE_VAR, MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:503) call: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes22.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 28 more
                                    */
                                public final void invoke(androidx.compose.runtime.Composer r10, int r11) {
                                    /*
                                        r9 = this;
                                        java.lang.String r0 = "C502@25141L19,502@25120L404:ChatModelPickerSheet.kt#6dln9g"
                                        androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
                                        r0 = r11 & 3
                                        r1 = 2
                                        if (r0 != r1) goto L16
                                        boolean r0 = r10.getSkipping()
                                        if (r0 != 0) goto L11
                                        goto L16
                                    L11:
                                        r10.skipToGroupEnd()
                                        goto L85
                                    L16:
                                        boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                        if (r0 == 0) goto L25
                                        r0 = -1
                                        java.lang.String r1 = "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:501)"
                                        r2 = -1503656179(0xffffffffa660070d, float:-7.7725167E-16)
                                        androidx.compose.runtime.ComposerKt.traceEventStart(r2, r11, r0, r1)
                                    L25:
                                        androidx.compose.runtime.MutableState<java.lang.String> r0 = r9.$searchText$delegate
                                        java.lang.String r0 = com.openminis.app.ui.chat.ChatModelPickerSheetKt.access$ModelPickerSheet$lambda$3(r0)
                                        java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                                        int r0 = r0.length()
                                        r1 = 0
                                        if (r0 <= 0) goto L36
                                        r0 = 1
                                        goto L37
                                    L36:
                                        r0 = r1
                                    L37:
                                        if (r0 == 0) goto L7c
                                        r0 = -903757431(0xffffffffca21c189, float:-2650210.2)
                                        r10.startReplaceGroup(r0)
                                        java.lang.String r0 = "CC(remember):ChatModelPickerSheet.kt#9igjgp"
                                        androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
                                        androidx.compose.runtime.MutableState<java.lang.String> r0 = r9.$searchText$delegate
                                        r2 = r10
                                        r3 = 0
                                        java.lang.Object r4 = r2.rememberedValue()
                                        r5 = 0
                                        androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.INSTANCE
                                        java.lang.Object r6 = r6.getEmpty()
                                        if (r4 != r6) goto L61
                                        r6 = 0
                                        com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0 r7 = new com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3$1$$ExternalSyntheticLambda0
                                        r7.<init>(r0)
                                        r0 = r7
                                        r2.updateRememberedValue(r0)
                                        r4 = r0
                                        goto L62
                                    L61:
                                    L62:
                                        r0 = r4
                                        kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                                        r10.endReplaceGroup()
                                        com.openminis.app.ui.chat.ComposableSingletons$ChatModelPickerSheetKt r1 = com.openminis.app.ui.chat.ComposableSingletons$ChatModelPickerSheetKt.INSTANCE
                                        kotlin.jvm.functions.Function2 r5 = r1.m10517getLambda5$app_githubDebug()
                                        r7 = 196614(0x30006, float:2.75515E-40)
                                        r8 = 30
                                        r1 = 0
                                        r2 = 0
                                        r3 = 0
                                        r4 = 0
                                        r6 = r10
                                        androidx.compose.material3.IconButtonKt.IconButton(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                                    L7c:
                                        boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                        if (r0 == 0) goto L85
                                        androidx.compose.runtime.ComposerKt.traceEventEnd()
                                    L85:
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$3.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(MutableState $searchText$delegate) {
                                    ChatModelPickerSheetKt.ModelPickerSheet$lambda$4($searchText$delegate, "");
                                    return Unit.INSTANCE;
                                }
                            }
                        }, $composer$iv2, 54), $composer$iv2, 100663728, 199680, 7896);
                        NestedScrollConnection pickerScrollGuard4 = SheetScrollGuardKt.rememberSheetScrollGuard($composer$iv2, 0);
                        final LazyListState pickerListState4 = LazyListStateKt.rememberLazyListState(0, 0, $composer$iv2, 0, 3);
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 683737348, "CC(remember):Effects.kt#9igjgp");
                        it$iv$iv = $composer$iv2.rememberedValue();
                        if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv$iv4 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer$iv2);
                            $composer$iv2.updateRememberedValue(value$iv$iv4);
                            it$iv$iv = value$iv$iv4;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        pickerScope = (CoroutineScope) it$iv$iv;
                        $composer$iv2.startReplaceGroup(420147254);
                        ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                        it$iv3 = $composer$iv2.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv1114 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                            $composer$iv2.updateRememberedValue(value$iv1114);
                            it$iv3 = value$iv1114;
                        }
                        selectedGroupRowTop$delegate = (MutableState) it$iv3;
                        $composer$iv2.endReplaceGroup();
                        $composer$iv2.startReplaceGroup(420149658);
                        ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                        it$iv4 = $composer$iv2.rememberedValue();
                        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv1115 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            $composer$iv2.updateRememberedValue(value$iv1115);
                            it$iv4 = value$iv1115;
                        }
                        final MutableState selectedGroupRowOnScreen$delegate4 = (MutableState) it$iv4;
                        $composer$iv2.endReplaceGroup();
                        index = 0;
                        if (!list3.isEmpty()) {
                            str2 = str4;
                            if (str2 != null) {
                                $this$any$iv = list3;
                                if (!($this$any$iv instanceof Collection)) {
                                    it5 = $this$any$iv.iterator();
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            z2 = false;
                                            break;
                                        }
                                        Object element$iv6 = it5.next();
                                        it6 = (ModelGroup) element$iv6;
                                        $this$any$iv2 = $this$any$iv;
                                        if (Intrinsics.areEqual(it6.getId(), str2)) {
                                            z2 = true;
                                            break;
                                        }
                                        $this$any$iv = $this$any$iv2;
                                    }
                                } else {
                                    it5 = $this$any$iv.iterator();
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            z2 = false;
                                            break;
                                        }
                                        Object element$iv7 = it5.next();
                                        it6 = (ModelGroup) element$iv7;
                                        $this$any$iv2 = $this$any$iv;
                                        if (Intrinsics.areEqual(it6.getId(), str2)) {
                                            z2 = true;
                                            break;
                                        }
                                        $this$any$iv = $this$any$iv2;
                                    }
                                }
                                if (z2) {
                                    $composer$iv = $composer$iv2;
                                    pickerScope2 = pickerScope;
                                    pickerJumpTarget = TuplesKt.to(0, Integer.valueOf(invoke$lambda$31$lambda$6(selectedGroupRowTop$delegate)));
                                    mutableState2 = mutableState;
                                    str3 = str;
                                } else {
                                    $composer$iv = $composer$iv2;
                                    pickerScope2 = pickerScope;
                                    mutableState2 = mutableState;
                                    str3 = str;
                                    pickerJumpTarget = null;
                                }
                            } else {
                                if (ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState).length() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    i2 = 2;
                                } else {
                                    i2 = 1;
                                }
                                index = 0 + i2;
                            }
                            boolean zInvoke$lambda$31$lambda$15 = invoke$lambda$31$lambda$9(selectedGroupRowOnScreen$delegate4);
                            $composer$iv2.startReplaceGroup(420181923);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            invalid$iv = $composer$iv2.changed(zInvoke$lambda$31$lambda$15) | $composer$iv2.changed(pickerJumpTarget);
                            it$iv5 = $composer$iv2.rememberedValue();
                            if (!invalid$iv) {
                            }
                            Object value$iv1116 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$16$lambda$15(pickerJumpTarget, pickerListState4, str2, selectedGroupRowOnScreen$delegate4));
                                }
                            });
                            $composer$iv2.updateRememberedValue(value$iv1116);
                            it$iv5 = value$iv1116;
                            State showJumpButton$delegate7 = (State) it$iv5;
                            $composer$iv2.endReplaceGroup();
                            Modifier modifier$iv11 = $this$invoke_u24lambda_u2431.weight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false);
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv9 = Alignment.INSTANCE.getTopStart();
                            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                            int $changed$iv$iv11 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                            localMap$iv$iv = $composer$iv2.getCurrentCompositionLocalMap();
                            pickerJumpTarget2 = pickerJumpTarget;
                            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv11);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                function3 = constructor2;
                                $composer$iv2.createNode(function3);
                            } else {
                                function3 = constructor2;
                                $composer$iv2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer$iv2);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                measurePolicy$iv2 = measurePolicy$iv;
                                localMap$iv$iv2 = localMap$iv$iv;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                                int i1119 = ($changed$iv$iv$iv11 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                int i11110 = ((0 >> 6) & 112) | 6;
                                BoxScope $this$invoke_u24lambda_u2431_u24lambda_u24312 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                                Modifier modifierNestedScroll$default13 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard4, null, 2, null);
                                $composer$iv2.startReplaceGroup(-85928663);
                                ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                final String str1111 = str2;
                                invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                                it$iv6 = $composer$iv2.rememberedValue();
                                if (invalid$iv2) {
                                }
                                $composer2 = $composer$iv2;
                                final MutableState mutableState110 = mutableState2;
                                final String str1112 = str3;
                                Object value$iv1117 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str1111, str6, str1112, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate4, function7, mutableState6, mutableState7, mutableState110, mutableState4, function9, function8, (LazyListScope) obj);
                                    }
                                };
                                $composer$iv2.updateRememberedValue(value$iv1117);
                                it$iv6 = value$iv1117;
                                $composer2.endReplaceGroup();
                                LazyDslKt.LazyColumn(modifierNestedScroll$default13, pickerListState4, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                                Composer $composer15 = $composer2;
                                $composer15.startReplaceGroup(-84218320);
                                ComposerKt.sourceInformation($composer15, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                                if (pickerJumpTarget2 == null) {
                                }
                                $composer15.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer15);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            measurePolicy$iv2 = measurePolicy$iv;
                            localMap$iv$iv2 = localMap$iv$iv;
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                            int i11111 = ($changed$iv$iv$iv11 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            int i11112 = ((0 >> 6) & 112) | 6;
                            BoxScope $this$invoke_u24lambda_u2431_u24lambda_u24313 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                            Modifier modifierNestedScroll$default14 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard4, null, 2, null);
                            $composer$iv2.startReplaceGroup(-85928663);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            final String str1113 = str2;
                            invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                            it$iv6 = $composer$iv2.rememberedValue();
                            if (invalid$iv2) {
                            }
                            $composer2 = $composer$iv2;
                            final MutableState mutableState111 = mutableState2;
                            final String str1114 = str3;
                            Object value$iv1118 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str1113, str6, str1114, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate4, function7, mutableState6, mutableState7, mutableState111, mutableState4, function9, function8, (LazyListScope) obj);
                                }
                            };
                            $composer$iv2.updateRememberedValue(value$iv1118);
                            it$iv6 = value$iv1118;
                            $composer2.endReplaceGroup();
                            LazyDslKt.LazyColumn(modifierNestedScroll$default14, pickerListState4, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                            Composer $composer16 = $composer2;
                            $composer16.startReplaceGroup(-84218320);
                            ComposerKt.sourceInformation($composer16, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                            if (pickerJumpTarget2 == null) {
                            }
                            $composer16.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        str2 = str4;
                        if (str2 != null) {
                            it = list4.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    $composer$iv = $composer$iv2;
                                    pickerScope2 = pickerScope;
                                    mutableState2 = mutableState;
                                    str3 = str;
                                    pickerJumpTarget = null;
                                    break;
                                }
                                Pair<ProviderInstance, List<ModelEntry>> next4 = it.next();
                                ProviderInstance instance4 = next4.component1();
                                listComponent2 = next4.component2();
                                it2 = it;
                                mutableState2 = mutableState;
                                collapsed = ChatModelPickerSheetKt.ModelPickerSheet$lambda$12(mutableState4).contains(instance4.getId());
                                list = listComponent2;
                                index$iv = 0;
                                it3 = list.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        $composer$iv = $composer$iv2;
                                        str3 = str;
                                        index$iv = -1;
                                        break;
                                    }
                                    Object item$iv4 = it3.next();
                                    it4 = (ModelEntry) item$iv4;
                                    list2 = list;
                                    $composer$iv = $composer$iv2;
                                    str3 = str;
                                    if (Intrinsics.areEqual(it4.getId(), str3)) {
                                        break;
                                        break;
                                    }
                                    index$iv++;
                                    str = str3;
                                    list = list2;
                                    $composer$iv2 = $composer$iv;
                                }
                                at = index$iv;
                                if (at >= 0) {
                                    if (collapsed) {
                                        i = index;
                                    } else {
                                        i = index + 1 + at;
                                    }
                                    pickerScope2 = pickerScope;
                                    pickerJumpTarget = TuplesKt.to(Integer.valueOf(i), 0);
                                    break;
                                }
                                CoroutineScope pickerScope7 = pickerScope;
                                if (collapsed) {
                                    size = 0;
                                } else {
                                    size = listComponent2.size();
                                }
                                index += size + 1;
                                str = str3;
                                it = it2;
                                pickerScope = pickerScope7;
                                $composer$iv2 = $composer$iv;
                                mutableState = mutableState2;
                            }
                        } else {
                            $composer$iv = $composer$iv2;
                            pickerScope2 = pickerScope;
                            mutableState2 = mutableState;
                            str3 = str;
                            pickerJumpTarget = null;
                        }
                        boolean zInvoke$lambda$31$lambda$16 = invoke$lambda$31$lambda$9(selectedGroupRowOnScreen$delegate4);
                        $composer$iv2.startReplaceGroup(420181923);
                        ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                        invalid$iv = $composer$iv2.changed(zInvoke$lambda$31$lambda$16) | $composer$iv2.changed(pickerJumpTarget);
                        it$iv5 = $composer$iv2.rememberedValue();
                        if (!invalid$iv) {
                        }
                        Object value$iv1119 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$16$lambda$15(pickerJumpTarget, pickerListState4, str2, selectedGroupRowOnScreen$delegate4));
                            }
                        });
                        $composer$iv2.updateRememberedValue(value$iv1119);
                        it$iv5 = value$iv1119;
                        State showJumpButton$delegate8 = (State) it$iv5;
                        $composer$iv2.endReplaceGroup();
                        Modifier modifier$iv12 = $this$invoke_u24lambda_u2431.weight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false);
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv10 = Alignment.INSTANCE.getTopStart();
                        measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                        int $changed$iv$iv12 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                        localMap$iv$iv = $composer$iv2.getCurrentCompositionLocalMap();
                        pickerJumpTarget2 = pickerJumpTarget;
                        Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv12);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            function3 = constructor2;
                            $composer$iv2.createNode(function3);
                        } else {
                            function3 = constructor2;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer$iv2);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                            measurePolicy$iv2 = measurePolicy$iv;
                            localMap$iv$iv2 = localMap$iv$iv;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                            int i11113 = ($changed$iv$iv$iv12 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            int i11114 = ((0 >> 6) & 112) | 6;
                            BoxScope $this$invoke_u24lambda_u2431_u24lambda_u24314 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                            Modifier modifierNestedScroll$default15 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard4, null, 2, null);
                            $composer$iv2.startReplaceGroup(-85928663);
                            ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                            final String str1115 = str2;
                            invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                            it$iv6 = $composer$iv2.rememberedValue();
                            if (invalid$iv2) {
                            }
                            $composer2 = $composer$iv2;
                            final MutableState mutableState112 = mutableState2;
                            final String str1116 = str3;
                            Object value$iv11110 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str1115, str6, str1116, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate4, function7, mutableState6, mutableState7, mutableState112, mutableState4, function9, function8, (LazyListScope) obj);
                                }
                            };
                            $composer$iv2.updateRememberedValue(value$iv11110);
                            it$iv6 = value$iv11110;
                            $composer2.endReplaceGroup();
                            LazyDslKt.LazyColumn(modifierNestedScroll$default15, pickerListState4, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                            Composer $composer17 = $composer2;
                            $composer17.startReplaceGroup(-84218320);
                            ComposerKt.sourceInformation($composer17, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                            if (pickerJumpTarget2 == null) {
                            }
                            $composer17.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer17);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        measurePolicy$iv2 = measurePolicy$iv;
                        localMap$iv$iv2 = localMap$iv$iv;
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash12);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11115 = ($changed$iv$iv$iv12 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        int i11116 = ((0 >> 6) & 112) | 6;
                        BoxScope $this$invoke_u24lambda_u2431_u24lambda_u24315 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1631032054, "C583@29662L54802,578@29469L54995:ChatModelPickerSheet.kt#6dln9g");
                        Modifier modifierNestedScroll$default16 = NestedScrollModifierKt.nestedScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), pickerScrollGuard4, null, 2, null);
                        $composer$iv2.startReplaceGroup(-85928663);
                        ComposerKt.sourceInformation($composer$iv2, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                        final String str1117 = str2;
                        invalid$iv2 = $composer$iv2.changedInstance(list3) | $composer$iv2.changed(function5) | $composer$iv2.changed(str2) | $composer$iv2.changed(str6) | $composer$iv2.changedInstance(providerConfig) | $composer$iv2.changed(str3) | $composer$iv2.changed(function6) | $composer$iv2.changed(function7) | $composer$iv2.changedInstance(list4) | $composer$iv2.changed(mutableState4) | $composer$iv2.changed(function8) | $composer$iv2.changed(function9) | $composer$iv2.changedInstance(result);
                        it$iv6 = $composer$iv2.rememberedValue();
                        if (invalid$iv2) {
                        }
                        $composer2 = $composer$iv2;
                        final MutableState mutableState113 = mutableState2;
                        final String str1118 = str3;
                        Object value$iv11111 = new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26(list3, list4, result, function5, str1117, str6, str1118, providerConfig, function6, mutableState5, selectedGroupRowTop$delegate, selectedGroupRowOnScreen$delegate4, function7, mutableState6, mutableState7, mutableState113, mutableState4, function9, function8, (LazyListScope) obj);
                            }
                        };
                        $composer$iv2.updateRememberedValue(value$iv11111);
                        it$iv6 = value$iv11111;
                        $composer2.endReplaceGroup();
                        LazyDslKt.LazyColumn(modifierNestedScroll$default16, pickerListState4, null, false, null, null, null, false, null, (Function1) it$iv6, $composer2, 0, TarConstants.XSTAR_MAGIC_OFFSET);
                        Composer $composer18 = $composer2;
                        $composer18.startReplaceGroup(-84218320);
                        ComposerKt.sourceInformation($composer18, "1359@84946L99,1363@85269L11,1364@85359L11,1358@84885L812");
                        if (pickerJumpTarget2 == null) {
                        }
                        $composer18.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer18);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$31$lambda$4$lambda$3(MutableState $searchText$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        ChatModelPickerSheetKt.ModelPickerSheet$lambda$4($searchText$delegate, it);
                        return Unit.INSTANCE;
                    }

                    private static final int invoke$lambda$31$lambda$6(MutableState<Integer> mutableState) {
                        MutableState<Integer> $this$getValue$iv = mutableState;
                        return $this$getValue$iv.getValue().intValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invoke$lambda$31$lambda$7(MutableState<Integer> mutableState, int i) {
                        mutableState.setValue(Integer.valueOf(i));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invoke$lambda$31$lambda$10(MutableState<Boolean> mutableState, boolean z) {
                        mutableState.setValue(Boolean.valueOf(z));
                    }

                    private static final boolean invoke$lambda$31$lambda$9(MutableState<Boolean> mutableState) {
                        MutableState<Boolean> $this$getValue$iv = mutableState;
                        return $this$getValue$iv.getValue().booleanValue();
                    }

                    private static final boolean invoke$lambda$31$lambda$17(State<Boolean> state) {
                        Object thisObj$iv = state.getValue();
                        return ((Boolean) thisObj$iv).booleanValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final boolean invoke$lambda$31$lambda$16$lambda$15(Pair $pickerJumpTarget, LazyListState $pickerListState, String $selectedGroupId, MutableState $selectedGroupRowOnScreen$delegate) {
                        Object element$iv;
                        LazyListItemInfo it;
                        if ($pickerJumpTarget == null) {
                            return false;
                        }
                        if (!$pickerListState.getCanScrollForward() && !$pickerListState.getCanScrollBackward()) {
                            return false;
                        }
                        LazyListLayoutInfo info = $pickerListState.getLayoutInfo();
                        Iterable $this$firstOrNull$iv = info.getVisibleItemsInfo();
                        Iterator it2 = $this$firstOrNull$iv.iterator();
                        do {
                            if (!it2.hasNext()) {
                                element$iv = null;
                                break;
                            }
                            element$iv = it2.next();
                            it = (LazyListItemInfo) element$iv;
                        } while (!(it.getIndex() == ((Number) $pickerJumpTarget.getFirst()).intValue()));
                        LazyListItemInfo item = (LazyListItemInfo) element$iv;
                        if (item == null) {
                            return true;
                        }
                        if ($selectedGroupId != null) {
                            return !invoke$lambda$31$lambda$9($selectedGroupRowOnScreen$delegate);
                        }
                        return item.getOffset() < info.getViewportStartOffset() || item.getOffset() + item.getSize() > info.getViewportEndOffset();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$31$lambda$30$lambda$27$lambda$26(List $filteredGroups, List $allInstancesWithEntries, final ModelSearch.Result $truncatedSearch, Function0 $onEditGroups, final String $selectedGroupId, String $defaultPrimaryGroupId, final String $activeEntryId, ProviderConfig $config, Function1 $onSelectGroup, MutableState $expandedGroupIds$delegate, MutableState $selectedGroupRowTop$delegate, MutableState $selectedGroupRowOnScreen$delegate, Function2 $onSelectGroupEntry, MutableState $quotaSheetInstanceId$delegate, final MutableState $quickTestEntry$delegate, final MutableState $searchText$delegate, MutableState $collapsedInstanceIds$delegate, final Function1 $onSelectEntry, Function1 $onEditProvider, LazyListScope LazyColumn) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                        if ($filteredGroups.isEmpty()) {
                            z = true;
                        } else {
                            z = true;
                            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(348567149, true, new ChatModelPickerSheetKt$ModelPickerSheet$3$1$4$1$1$1($filteredGroups, $onEditGroups, $selectedGroupId, $defaultPrimaryGroupId, $activeEntryId, $config, $onSelectGroup, $expandedGroupIds$delegate, $selectedGroupRowTop$delegate, $selectedGroupRowOnScreen$delegate, $onSelectGroupEntry, $quotaSheetInstanceId$delegate, $quickTestEntry$delegate)), 3, null);
                            if (ChatModelPickerSheetKt.ModelPickerSheet$lambda$3($searchText$delegate).length() == 0) {
                                LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10519getLambda7$app_githubDebug(), 3, null);
                            }
                        }
                        if (!$allInstancesWithEntries.isEmpty()) {
                            List $this$forEach$iv = $allInstancesWithEntries;
                            for (Object element$iv : $this$forEach$iv) {
                                Pair pair = (Pair) element$iv;
                                final ProviderInstance instance = (ProviderInstance) pair.component1();
                                final List entries = (List) pair.component2();
                                boolean isCollapsed = ChatModelPickerSheetKt.ModelPickerSheet$lambda$12($collapsedInstanceIds$delegate).contains(instance.getId());
                                LazyListScope.item$default(LazyColumn, "section_" + instance.getId(), null, ComposableLambdaKt.composableLambdaInstance(1368983963, z, new ChatModelPickerSheetKt$ModelPickerSheet$3$1$4$1$1$2$1(isCollapsed, entries, instance, $onSelectEntry, $collapsedInstanceIds$delegate, $onEditProvider, $quotaSheetInstanceId$delegate, $activeEntryId, $selectedGroupId, $quickTestEntry$delegate)), 2, null);
                                if (!isCollapsed) {
                                    final Function2 key$iv = new Function2() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return ChatModelPickerSheetKt.AnonymousClass3.invoke$lambda$31$lambda$30$lambda$27$lambda$26$lambda$24$lambda$18(instance, ((Integer) obj).intValue(), (ModelEntry) obj2);
                                        }
                                    };
                                    LazyColumn.items(entries.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$invoke$lambda$31$lambda$30$lambda$27$lambda$26$lambda$24$$inlined$itemsIndexed$default$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                            return invoke(num.intValue());
                                        }

                                        public final Object invoke(int index) {
                                            return key$iv.invoke(Integer.valueOf(index), entries.get(index));
                                        }
                                    }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$invoke$lambda$31$lambda$30$lambda$27$lambda$26$lambda$24$$inlined$itemsIndexed$default$2
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                            return invoke(num.intValue());
                                        }

                                        public final Object invoke(int index) {
                                            entries.get(index);
                                            return null;
                                        }
                                    }, ComposableLambdaKt.composableLambdaInstance(2039820996, z, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$invoke$lambda$31$lambda$30$lambda$27$lambda$26$lambda$24$$inlined$itemsIndexed$default$3
                                        @Override // kotlin.jvm.functions.Function4
                                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                                            invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX WARN: Code duplicated, block: B:106:0x053a  */
                                        /* JADX WARN: Code duplicated, block: B:109:0x0585  */
                                        /* JADX WARN: Code duplicated, block: B:112:0x05f5  */
                                        /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
                                        /* JADX WARN: Code duplicated, block: B:88:0x0416  */
                                        /* JADX WARN: Code duplicated, block: B:89:0x041b  */
                                        /* JADX WARN: Code duplicated, block: B:92:0x042e  */
                                        /* JADX WARN: Code duplicated, block: B:93:0x0437  */
                                        /* JADX WARN: Code duplicated, block: B:99:0x04d5  */
                                        public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                                            RoundedCornerShape rectangleShape;
                                            Function0<ComposeUiNode> function0;
                                            RoundedCornerShape rowShape;
                                            Function0<ComposeUiNode> function1;
                                            MeasurePolicy measurePolicy$iv;
                                            Icons.Filled filled;
                                            ImageVector radioButtonUnchecked;
                                            long jM5201copywmQWz5c;
                                            boolean z2;
                                            boolean invalid$iv;
                                            Object it$iv;
                                            ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                                            int $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= $composer.changed($this$items) ? 4 : 2;
                                            }
                                            if (($changed & 48) == 0) {
                                                $dirty |= $composer.changed(it) ? 32 : 16;
                                            }
                                            if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                                                $composer.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                                            }
                                            int $changed2 = ($dirty & 14) | ($dirty & 112);
                                            final ModelEntry entry = (ModelEntry) entries.get(it);
                                            $composer.startReplaceGroup(-718858753);
                                            ComposerKt.sourceInformation($composer, "CP(1)*1234@77028L11,1230@76736L4391:ChatModelPickerSheet.kt#6dln9g");
                                            boolean isLastRow = it == entries.size() - 1;
                                            Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, Dp.m7946constructorimpl(16), isLastRow ? Dp.m7946constructorimpl(6) : Dp.m7946constructorimpl(0), 2, null);
                                            long surfaceContainerHigh = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceContainerHigh();
                                            if (isLastRow) {
                                                rectangleShape = RoundedCornerShapeKt.m1202RoundedCornerShapea9UjIt4$default(0.0f, 0.0f, Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14), 3, null);
                                            } else {
                                                rectangleShape = RectangleShapeKt.getRectangleShape();
                                            }
                                            Modifier modifier$iv = BackgroundKt.m259backgroundbw27NRU(modifierM839paddingqDBjuR0$default, surfaceContainerHigh, rectangleShape);
                                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                            int $changed$iv$iv = (0 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer.startReusableNode();
                                            if ($composer.getInserting()) {
                                                function0 = constructor;
                                                $composer.createNode(function0);
                                            } else {
                                                function0 = constructor;
                                                $composer.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i = ($changed$iv$iv$iv >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                            int i2 = ((0 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer, -222290851, "C1256@78663L27,1248@78106L2398:ChatModelPickerSheet.kt#6dln9g");
                                            boolean isSelected = Intrinsics.areEqual($activeEntryId, entry.getId()) && $selectedGroupId == null;
                                            long dotColor = ChatModelPickerSheetKt.providerDotColor(instance.getProviderType());
                                            if (it == entries.size() - 1) {
                                                rowShape = RoundedCornerShapeKt.m1202RoundedCornerShapea9UjIt4$default(0.0f, 0.0f, Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14), 3, null);
                                            } else {
                                                rowShape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(0));
                                            }
                                            Modifier modifierClip = ClipKt.clip(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(48), 0.0f, 2, null), rowShape);
                                            $composer.startReplaceGroup(-1392607027);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                            boolean invalid$iv2 = $composer.changed($onSelectEntry) | $composer.changedInstance(entry);
                                            Object it$iv2 = $composer.rememberedValue();
                                            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                                final Function1 function2 = $onSelectEntry;
                                                Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$4$1$1$2$3$1$1$1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                        invoke2();
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2() {
                                                        function2.invoke(entry.getId());
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv);
                                                it$iv2 = value$iv;
                                            }
                                            $composer.endReplaceGroup();
                                            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierClip, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8));
                                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                            int $changed$iv$iv2 = (384 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer.startReusableNode();
                                            if ($composer.getInserting()) {
                                                function1 = constructor2;
                                                $composer.createNode(function1);
                                            } else {
                                                function1 = constructor2;
                                                $composer.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                                measurePolicy$iv = measurePolicy$iv3;
                                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                }
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                int i4 = ((384 >> 6) & 112) | 6;
                                                RowScope $this$invoke_u24lambda_u2431_u24lambda_u2430_u24lambda_u2427_u24lambda_u2426_u24lambda_u2424_u24lambda_u2423_u24lambda_u2422_u24lambda_u2421 = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart($composer, -2095076934, "C1260@78966L560,1267@79571L29,1268@79645L270,1273@79960L29,1274@80034L330,1279@80435L26,1279@80409L53:ChatModelPickerSheet.kt#6dln9g");
                                                filled = Icons.INSTANCE.getDefault();
                                                if (isSelected) {
                                                    radioButtonUnchecked = CheckCircleKt.getCheckCircle(filled);
                                                } else {
                                                    radioButtonUnchecked = RadioButtonUncheckedKt.getRadioButtonUnchecked(filled);
                                                }
                                                ImageVector imageVector = radioButtonUnchecked;
                                                $composer.startReplaceGroup(-67575914);
                                                ComposerKt.sourceInformation($composer, "1264@79351L11");
                                                if (isSelected) {
                                                    jM5201copywmQWz5c = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
                                                } else {
                                                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
                                                    jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f);
                                                }
                                                $composer.endReplaceGroup();
                                                IconKt.m2682Iconww6aTOc(imageVector, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), jM5201copywmQWz5c, $composer, 432, 0);
                                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                                                BoxKt.Box(BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), dotColor, RoundedCornerShapeKt.getCircleShape()), $composer, 0);
                                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                                                if ($selectedGroupId == null && Intrinsics.areEqual($activeEntryId, entry.getId())) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                int index = ($changed2 >> 6) & 14;
                                                ChatModelPickerSheetKt.ProviderEntryRowText(entry, z2, RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2430_u24lambda_u2427_u24lambda_u2426_u24lambda_u2424_u24lambda_u2423_u24lambda_u2422_u24lambda_u2421, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, index, 0);
                                                $composer.startReplaceGroup(-67537589);
                                                ComposerKt.sourceInformation($composer, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                                invalid$iv = $composer.changedInstance(entry);
                                                it$iv = $composer.rememberedValue();
                                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                                    final MutableState mutableState = $quickTestEntry$delegate;
                                                    Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$4$1$1$2$3$1$2$1$1
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                                            invoke2();
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                        public final void invoke2() {
                                                            mutableState.setValue(entry);
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv2);
                                                    it$iv = value$iv2;
                                                }
                                                $composer.endReplaceGroup();
                                                ChatModelPickerSheetKt.QuickTestButton((Function0) it$iv, $composer, 0);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                $composer.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                $composer.startReplaceGroup(-1392543957);
                                                ComposerKt.sourceInformation($composer, "1286@80958L11,1283@80696L355");
                                                if (it < entries.size() - 1) {
                                                    Modifier modifierM839paddingqDBjuR0$default2 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(52), 0.0f, Dp.m7946constructorimpl(16), 0.0f, 10, null);
                                                    float fM7946constructorimpl = Dp.m7946constructorimpl((float) 0.5d);
                                                    long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant();
                                                    DividerKt.m2604HorizontalDivider9IZ8Weo(modifierM839paddingqDBjuR0$default2, fM7946constructorimpl, Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.35f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f), $composer, 54, 0);
                                                }
                                                $composer.endReplaceGroup();
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                $composer.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                $composer.endReplaceGroup();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                            measurePolicy$iv = measurePolicy$iv3;
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            int i6 = ((384 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u2431_u24lambda_u2430_u24lambda_u2427_u24lambda_u2426_u24lambda_u2424_u24lambda_u2423_u24lambda_u2422_u24lambda_u2422 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer, -2095076934, "C1260@78966L560,1267@79571L29,1268@79645L270,1273@79960L29,1274@80034L330,1279@80435L26,1279@80409L53:ChatModelPickerSheet.kt#6dln9g");
                                            filled = Icons.INSTANCE.getDefault();
                                            if (isSelected) {
                                                radioButtonUnchecked = CheckCircleKt.getCheckCircle(filled);
                                            } else {
                                                radioButtonUnchecked = RadioButtonUncheckedKt.getRadioButtonUnchecked(filled);
                                            }
                                            ImageVector imageVector2 = radioButtonUnchecked;
                                            $composer.startReplaceGroup(-67575914);
                                            ComposerKt.sourceInformation($composer, "1264@79351L11");
                                            if (isSelected) {
                                                jM5201copywmQWz5c = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
                                            } else {
                                                long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
                                                jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f);
                                            }
                                            $composer.endReplaceGroup();
                                            IconKt.m2682Iconww6aTOc(imageVector2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), jM5201copywmQWz5c, $composer, 432, 0);
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                                            BoxKt.Box(BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), dotColor, RoundedCornerShapeKt.getCircleShape()), $composer, 0);
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                                            if ($selectedGroupId == null) {
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                            }
                                            int index2 = ($changed2 >> 6) & 14;
                                            ChatModelPickerSheetKt.ProviderEntryRowText(entry, z2, RowScope.weight$default($this$invoke_u24lambda_u2431_u24lambda_u2430_u24lambda_u2427_u24lambda_u2426_u24lambda_u2424_u24lambda_u2423_u24lambda_u2422_u24lambda_u2422, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, index2, 0);
                                            $composer.startReplaceGroup(-67537589);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ChatModelPickerSheet.kt#9igjgp");
                                            invalid$iv = $composer.changedInstance(entry);
                                            it$iv = $composer.rememberedValue();
                                            if (invalid$iv) {
                                                final MutableState<ModelEntry> mutableState2 = $quickTestEntry$delegate;
                                                Object value$iv3 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$4$1$1$2$3$1$2$1$1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                        invoke2();
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2() {
                                                        mutableState2.setValue(entry);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv3);
                                                it$iv = value$iv3;
                                            } else {
                                                final MutableState<ModelEntry> mutableState3 = $quickTestEntry$delegate;
                                                Object value$iv4 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$4$1$1$2$3$1$2$1$1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                        invoke2();
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2() {
                                                        mutableState3.setValue(entry);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv4);
                                                it$iv = value$iv4;
                                            }
                                            $composer.endReplaceGroup();
                                            ChatModelPickerSheetKt.QuickTestButton((Function0) it$iv, $composer, 0);
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            $composer.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            $composer.startReplaceGroup(-1392543957);
                                            ComposerKt.sourceInformation($composer, "1286@80958L11,1283@80696L355");
                                            if (it < entries.size() - 1) {
                                                Modifier modifierM839paddingqDBjuR0$default3 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(52), 0.0f, Dp.m7946constructorimpl(16), 0.0f, 10, null);
                                                float fM7946constructorimpl2 = Dp.m7946constructorimpl((float) 0.5d);
                                                long outlineVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant();
                                                DividerKt.m2604HorizontalDivider9IZ8Weo(modifierM839paddingqDBjuR0$default3, fM7946constructorimpl2, Color.m5201copywmQWz5c(outlineVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant2) : 0.35f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant2) : 0.0f), $composer, 54, 0);
                                            }
                                            $composer.endReplaceGroup();
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            $composer.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            $composer.endReplaceGroup();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }));
                                }
                                $this$forEach$iv = $this$forEach$iv;
                            }
                        }
                        if ($truncatedSearch != null) {
                            LazyListScope.item$default(LazyColumn, "__search_cap_footer__", null, ComposableLambdaKt.composableLambdaInstance(1240607230, z, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$4$1$1$3$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                    invoke(lazyItemScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                    ComposerKt.sourceInformation($composer, "C1300@81535L76,1301@81663L10,1302@81736L11,1299@81501L554:ChatModelPickerSheet.kt#6dln9g");
                                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                                        $composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1240607230, $changed, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:1299)");
                                    }
                                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.model_picker_search_capped, new Object[]{Integer.valueOf($truncatedSearch.getShown()), Integer.valueOf($truncatedSearch.getTotalMatches())}, $composer, 0), PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(8)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 48, 0, 65016);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), 2, null);
                        }
                        if ($filteredGroups.isEmpty() && $allInstancesWithEntries.isEmpty()) {
                            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1297019163, z, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$3$1$4$1$1$4
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                    invoke(lazyItemScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                    Function0<ComposeUiNode> function0;
                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                    ComposerKt.sourceInformation($composer, "C1314@82277L2133:ChatModelPickerSheet.kt#6dln9g");
                                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1297019163, $changed, -1, "com.openminis.app.ui.chat.ModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:1314)");
                                        }
                                        Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(32));
                                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
                                        MutableState<String> mutableState = $searchText$delegate;
                                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                        int $changed$iv$iv = (390 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer.startReusableNode();
                                        if ($composer.getInserting()) {
                                            function0 = constructor;
                                            $composer.createNode(function0);
                                        } else {
                                            function0 = constructor;
                                            $composer.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                        int i2 = ((390 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer, -713084042, "C1324@82858L11,1320@82566L370,1326@82965L29,1328@83061L114,1329@83231L10,1330@83308L11,1327@83023L344:ChatModelPickerSheet.kt#6dln9g");
                                        ImageVector search = ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState).length() > 0 ? SearchKt.getSearch(Icons.INSTANCE.getDefault()) : MemoryKt.getMemory(Icons.INSTANCE.getDefault());
                                        Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28));
                                        long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
                                        IconKt.m2682Iconww6aTOc(search, (String) null, modifierM887size3ABfNKs, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), $composer, 432, 0);
                                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState).length() > 0 ? R.string.model_picker_no_results : R.string.model_picker_no_models, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65530);
                                        if (ChatModelPickerSheetKt.ModelPickerSheet$lambda$3(mutableState).length() == 0) {
                                            $composer.startReplaceGroup(-712275501);
                                            ComposerKt.sourceInformation($composer, "1333@83456L29,1335@83560L52,1336@83672L10,1337@83752L11,1334@83518L382");
                                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                                            String strStringResource = StringResources_androidKt.stringResource(R.string.model_picker_configure_hint, $composer, 0);
                                            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                                            long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
                                            TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, $composer, 0, 0, 65018);
                                            $composer.endReplaceGroup();
                                        } else {
                                            $composer.startReplaceGroup(-711767473);
                                            ComposerKt.sourceInformation($composer, "1341@83970L29,1343@84074L58,1344@84192L10,1345@84272L11,1342@84032L322");
                                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.model_picker_try_different_search, $composer, 0);
                                            TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                                            long onSurfaceVariant3 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
                                            TextKt.m3225Text4IGK_g(strStringResource2, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant3) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant3) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall2, $composer, 0, 0, 65530);
                                            $composer.endReplaceGroup();
                                        }
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        $composer.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer.skipToGroupEnd();
                                }
                            }), 3, null);
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Object invoke$lambda$31$lambda$30$lambda$27$lambda$26$lambda$24$lambda$18(ProviderInstance $instance, int i, ModelEntry e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        return "entry_" + $instance.getId() + "_" + e.getId();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$31$lambda$30$lambda$29$lambda$28(CoroutineScope $pickerScope, LazyListState $pickerListState, Pair $jumpTarget) {
                        BuildersKt__Builders_commonKt.launch$default($pickerScope, null, null, new ChatModelPickerSheetKt$ModelPickerSheet$3$1$4$2$1$1($pickerListState, $jumpTarget, null), 3, null);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit ModelPickerSheet$lambda$37$lambda$36$lambda$35(MutableState $quotaSheetInstanceId$delegate) {
                    $quotaSheetInstanceId$delegate.setValue(null);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit ModelPickerSheet$lambda$40$lambda$39$lambda$38(MutableState $quickTestEntry$delegate) {
                    $quickTestEntry$delegate.setValue(null);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void ModelNameWithActiveBadge(final String name, final boolean showActiveBadge, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
                    Function2<? super Composer, ? super Integer, Unit> function3;
                    Function2<? super Composer, ? super Integer, Unit> function4;
                    Composer $composer2 = $composer.startRestartGroup(540383039);
                    ComposerKt.sourceInformation($composer2, "C(ModelNameWithActiveBadge)P(!1,2)1421@87527L79,1424@87623L95,1420@87497L228:ChatModelPickerSheet.kt#6dln9g");
                    int $dirty = $changed;
                    if ((i & 1) != 0) {
                        $dirty |= 6;
                    } else if (($changed & 6) == 0) {
                        $dirty |= $composer2.changed(name) ? 4 : 2;
                    }
                    if ((i & 2) != 0) {
                        $dirty |= 48;
                    } else if (($changed & 48) == 0) {
                        $dirty |= $composer2.changed(showActiveBadge) ? 32 : 16;
                    }
                    int i2 = i & 4;
                    if (i2 != 0) {
                        $dirty |= 384;
                        function3 = function2;
                    } else if (($changed & 384) == 0) {
                        function3 = function2;
                        $dirty |= $composer2.changedInstance(function3) ? 256 : 128;
                    } else {
                        function3 = function2;
                    }
                    int $dirty2 = $dirty;
                    if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        function4 = function3;
                    } else {
                        final Function2<? super Composer, ? super Integer, Unit> function5 = i2 != 0 ? null : function3;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(540383039, $dirty2, -1, "com.openminis.app.ui.chat.ModelNameWithActiveBadge (ChatModelPickerSheet.kt:1419)");
                        }
                        FitOrWrapLineKt.m11097FitOrWrapLineZUYZQmM(null, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-675980486, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt.ModelNameWithActiveBadge.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope FitOrWrapLine, Composer $composer3, int $changed2) {
                                Intrinsics.checkNotNullParameter(FitOrWrapLine, "$this$FitOrWrapLine");
                                ComposerKt.sourceInformation($composer3, "C1422@87574L10,1422@87541L55:ChatModelPickerSheet.kt#6dln9g");
                                if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-675980486, $changed2, -1, "com.openminis.app.ui.chat.ModelNameWithActiveBadge.<anonymous> (ChatModelPickerSheet.kt:1422)");
                                }
                                TextKt.m3225Text4IGK_g(name, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 0, 65534);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1813828031, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt.ModelNameWithActiveBadge.2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C1426@87690L18:ChatModelPickerSheet.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1813828031, $changed2, -1, "com.openminis.app.ui.chat.ModelNameWithActiveBadge.<anonymous> (ChatModelPickerSheet.kt:1425)");
                                    }
                                    Function2<Composer, Integer, Unit> function6 = function5;
                                    $composer3.startReplaceGroup(1988292796);
                                    ComposerKt.sourceInformation($composer3, "1425@87648L8");
                                    if (function6 != null) {
                                        function6.invoke($composer3, 0);
                                        Unit unit = Unit.INSTANCE;
                                    }
                                    $composer3.endReplaceGroup();
                                    if (showActiveBadge) {
                                        ModelEntryPickerKt.ModelActiveBadge($composer3, 0);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer3.skipToGroupEnd();
                            }
                        }, $composer2, 54), $composer2, 221184, 15);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function4 = function5;
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Function2<? super Composer, ? super Integer, Unit> function6 = function4;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ChatModelPickerSheetKt.ModelNameWithActiveBadge$lambda$42(name, showActiveBadge, function6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Code duplicated, block: B:63:0x01d6  */
                /* JADX WARN: Code duplicated, block: B:64:0x01df  */
                /* JADX WARN: Code duplicated, block: B:67:0x0234  */
                public static final void ProviderEntryRowText(final ModelEntry entry, final boolean showActiveBadge, Modifier modifier, Composer $composer, final int $changed, final int i) {
                    Modifier modifier2;
                    Function0<ComposeUiNode> function0;
                    CompositionLocalMap localMap$iv$iv;
                    Function2<Composer, Integer, Unit> function2M10521getLambda9$app_githubDebug;
                    Modifier modifier3;
                    Composer $composer2 = $composer.startRestartGroup(1712326630);
                    ComposerKt.sourceInformation($composer2, "C(ProviderEntryRowText)P(!1,2)1445@88327L1075:ChatModelPickerSheet.kt#6dln9g");
                    int $dirty = $changed;
                    if ((i & 1) != 0) {
                        $dirty |= 6;
                    } else if (($changed & 6) == 0) {
                        $dirty |= $composer2.changedInstance(entry) ? 4 : 2;
                    }
                    if ((i & 2) != 0) {
                        $dirty |= 48;
                    } else if (($changed & 48) == 0) {
                        $dirty |= $composer2.changed(showActiveBadge) ? 32 : 16;
                    }
                    int i2 = i & 4;
                    if (i2 != 0) {
                        $dirty |= 384;
                        modifier2 = modifier;
                    } else if (($changed & 384) == 0) {
                        modifier2 = modifier;
                        $dirty |= $composer2.changed(modifier2) ? 256 : 128;
                    } else {
                        modifier2 = modifier;
                    }
                    int $dirty2 = $dirty;
                    if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                    } else {
                        Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1712326630, $dirty2, -1, "com.openminis.app.ui.chat.ProviderEntryRowText (ChatModelPickerSheet.kt:1443)");
                        }
                        final List<String> listModalityBadges = ModelEntryPickerKt.modalityBadges(entry.getModel());
                        int $changed$iv = ($dirty2 >> 6) & 14;
                        Modifier modifier$iv = modifier4;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
                        int $changed$iv$iv = ($changed$iv << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier5 = modifier4;
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function0 = constructor;
                            $composer2.createNode(function0);
                        } else {
                            function0 = constructor;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                            localMap$iv$iv = localMap$iv$iv2;
                        } else {
                            localMap$iv$iv = localMap$iv$iv2;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i3 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i4 = (($changed$iv >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1432105829, "C1446@88365L84,1453@88675L577,1466@89273L112,1447@88458L938:ChatModelPickerSheet.kt#6dln9g");
                            ModelNameWithActiveBadge(entry.getModel().getDisplayName(), showActiveBadge, null, $composer2, $dirty2 & 112, 4);
                            if (listModalityBadges.isEmpty()) {
                                function2M10521getLambda9$app_githubDebug = null;
                            } else {
                                function2M10521getLambda9$app_githubDebug = ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10521getLambda9$app_githubDebug();
                            }
                            FitOrWrapLineKt.m11097FitOrWrapLineZUYZQmM(null, 0.0f, 0.0f, function2M10521getLambda9$app_githubDebug, ComposableLambdaKt.rememberComposableLambda(-345966827, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ProviderEntryRowText$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope FitOrWrapLine, Composer $composer3, int $changed2) {
                                    Intrinsics.checkNotNullParameter(FitOrWrapLine, "$this$FitOrWrapLine");
                                    ComposerKt.sourceInformation($composer3, "C1456@88864L142,1462@89107L10,1463@89172L11,1460@89023L215:ChatModelPickerSheet.kt#6dln9g");
                                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-345966827, $changed2, -1, "com.openminis.app.ui.chat.ProviderEntryRowText.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:1456)");
                                        }
                                        QuotaPickerHintsKt.ModelQuotaHintView(entry.getProviderInstanceId(), entry.getModel().getId(), $composer3, 0);
                                        String id = entry.getModel().getId();
                                        TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall();
                                        long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                                        TextKt.m3225Text4IGK_g(id, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, $composer3, 0, 0, 65530);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer3.skipToGroupEnd();
                                }
                            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1537148946, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ProviderEntryRowText$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed2) {
                                    ComposerKt.sourceInformation($composer3, "C*1467@89349L20:ChatModelPickerSheet.kt#6dln9g");
                                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1537148946, $changed2, -1, "com.openminis.app.ui.chat.ProviderEntryRowText.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:1467)");
                                    }
                                    Iterable $this$forEach$iv = listModalityBadges;
                                    for (Object element$iv : $this$forEach$iv) {
                                        String badge = (String) element$iv;
                                        ModelEntryPickerKt.ModalityBadge(badge, $composer3, 0);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer2, 54), $composer2, 221184, 7);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier5;
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i6 = (($changed$iv >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1432105829, "C1446@88365L84,1453@88675L577,1466@89273L112,1447@88458L938:ChatModelPickerSheet.kt#6dln9g");
                        ModelNameWithActiveBadge(entry.getModel().getDisplayName(), showActiveBadge, null, $composer2, $dirty2 & 112, 4);
                        if (listModalityBadges.isEmpty()) {
                            function2M10521getLambda9$app_githubDebug = ComposableSingletons$ChatModelPickerSheetKt.INSTANCE.m10521getLambda9$app_githubDebug();
                        } else {
                            function2M10521getLambda9$app_githubDebug = null;
                        }
                        FitOrWrapLineKt.m11097FitOrWrapLineZUYZQmM(null, 0.0f, 0.0f, function2M10521getLambda9$app_githubDebug, ComposableLambdaKt.rememberComposableLambda(-345966827, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ProviderEntryRowText$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope FitOrWrapLine, Composer $composer3, int $changed2) {
                                Intrinsics.checkNotNullParameter(FitOrWrapLine, "$this$FitOrWrapLine");
                                ComposerKt.sourceInformation($composer3, "C1456@88864L142,1462@89107L10,1463@89172L11,1460@89023L215:ChatModelPickerSheet.kt#6dln9g");
                                if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-345966827, $changed2, -1, "com.openminis.app.ui.chat.ProviderEntryRowText.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:1456)");
                                    }
                                    QuotaPickerHintsKt.ModelQuotaHintView(entry.getProviderInstanceId(), entry.getModel().getId(), $composer3, 0);
                                    String id = entry.getModel().getId();
                                    TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall();
                                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                                    TextKt.m3225Text4IGK_g(id, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, $composer3, 0, 0, 65530);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer3.skipToGroupEnd();
                            }
                        }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1537148946, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ProviderEntryRowText$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C*1467@89349L20:ChatModelPickerSheet.kt#6dln9g");
                                if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1537148946, $changed2, -1, "com.openminis.app.ui.chat.ProviderEntryRowText.<anonymous>.<anonymous> (ChatModelPickerSheet.kt:1467)");
                                }
                                Iterable $this$forEach$iv = listModalityBadges;
                                for (Object element$iv : $this$forEach$iv) {
                                    String badge = (String) element$iv;
                                    ModelEntryPickerKt.ModalityBadge(badge, $composer3, 0);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer2, 54), $composer2, 221184, 7);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier5;
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Modifier modifier6 = modifier3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ChatModelPickerSheetKt.ProviderEntryRowText$lambda$44(entry, showActiveBadge, modifier6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void QuickTestButton(final Function0<Unit> function0, Composer $composer, final int $changed) {
                    Function0<ComposeUiNode> function1;
                    Composer $composer2 = $composer.startRestartGroup(-305309425);
                    ComposerKt.sourceInformation($composer2, "C(QuickTestButton)1483@89838L429:ChatModelPickerSheet.kt#6dln9g");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
                    }
                    int $dirty2 = $dirty;
                    if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-305309425, $dirty2, -1, "com.openminis.app.ui.chat.QuickTestButton (ChatModelPickerSheet.kt:1482)");
                        }
                        Modifier modifier$iv = ClickableKt.m300clickableoSLSa3U(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(32)), RoundedCornerShapeKt.getCircleShape()), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function1 = constructor;
                            $composer2.createNode(function1);
                        } else {
                            function1 = constructor;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i2 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1646308831, "C1492@90102L48,1490@90031L230:ChatModelPickerSheet.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(BoltKt.getBolt(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.model_picker_quick_test, $composer2, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(17)), OmegaTokens.INSTANCE.m9409getAccent0d7_KjU(), $composer2, 384, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ChatModelPickerSheetKt.QuickTestButton$lambda$46(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final long providerDotColor(ProviderType providerType) {
                    switch (providerType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[providerType.ordinal()]) {
                        case -1:
                            return OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
                        case 0:
                        default:
                            throw new NoWhenBranchMatchedException();
                        case 1:
                            return ColorKt.Color(4289415100L);
                        case 2:
                            return ColorKt.Color(4282557941L);
                        case 3:
                            return ColorKt.Color(4283215696L);
                        case 4:
                            return ColorKt.Color(4278238420L);
                        case 5:
                            return ColorKt.Color(4294930499L);
                        case 6:
                            return ColorKt.Color(4284246976L);
                        case 7:
                            return ColorKt.Color(4285420692L);
                        case 8:
                            return ColorKt.Color(4283215696L);
                        case 9:
                        case 10:
                            return OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
                    }
                }
            }
