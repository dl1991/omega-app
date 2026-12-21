package com.openminis.app.ui.chat;

import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.InsertDriveFileKt;
import androidx.compose.material.icons.filled.PictureAsPdfKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.profileinstaller.ProfileVerifier;
import coil.compose.SingletonAsyncImageKt;
import com.openminis.app.ui.chat.search.ChatSearchHighlightsKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.ImageGalleryItem;
import com.openminis.app.ui.components.ImageGalleryViewerKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ChatUserMessageUI.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001aÉ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000e2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0001¢\u0006\u0002\u0010\u0013\u001aU\u0010\u0014\u001a\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000eH\u0001¢\u0006\u0002\u0010\u0019\u001a7\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0010\u0010#\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002\u001a1\u0010%\u001a\u00020\u00012\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010'\u001a\u00020\u001d2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010)¨\u0006*²\u0006\n\u0010+\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002"}, d2 = {"UserMessageBubble", "", "message", "Lcom/openminis/app/ui/chat/ChatMessage;", "precededByUser", "", "onCopy", "Lkotlin/Function0;", "onRetry", "onEdit", "onDeleteFromHere", "onCompactAbove", "onWithdraw", "onPreviewFile", "Lkotlin/Function2;", "Landroid/net/Uri;", "", "onShareChat", "onSearchInChat", "(Lcom/openminis/app/ui/chat/ChatMessage;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "UserAttachmentList", "imageUris", "", "allFileNames", "nonImageUris", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "FileAttachmentTile", "fileName", "searchIndex", "", "tileSize", "Landroidx/compose/ui/unit/Dp;", "onClick", "FileAttachmentTile-942rkJo", "(Ljava/lang/String;IFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "fileIconFor", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ImageGalleryDialog", "uris", "startIndex", "onDismiss", "(Ljava/util/List;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "showMenu", "previewImageIndex"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatUserMessageUIKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileAttachmentTile_942rkJo$lambda$21(String str, int i, float f, Function0 function0, int i2, int i3, Composer composer, int i4) {
        m10464FileAttachmentTile942rkJo(str, i, f, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageGalleryDialog$lambda$22(List list, int i, Function0 function0, int i2, Composer composer, int i3) {
        ImageGalleryDialog(list, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAttachmentList$lambda$19(List list, List list2, List list3, Function2 function2, int i, int i2, Composer composer, int i3) {
        UserAttachmentList(list, list2, list3, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserMessageBubble$lambda$9(ChatMessage chatMessage, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function2 function6, Function0 function7, Function0 function8, int i, int i2, int i3, Composer composer, int i4) {
        UserMessageBubble(chatMessage, z, function0, function1, function2, function3, function4, function5, function6, function7, function8, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserMessageBubble$lambda$5$lambda$4(Uri uri, String str) {
        Intrinsics.checkNotNullParameter(uri, "<unused var>");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    public static final void UserMessageBubble(final ChatMessage message, boolean precededByUser, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Function0<Unit> function4, Function0<Unit> function5, Function2<? super Uri, ? super String, Unit> function6, Function0<Unit> function7, Function0<Unit> function8, Composer $composer, final int $changed, final int $changed1, final int i) {
        boolean precededByUser2;
        Function0<Unit> function9;
        Function0<Unit> function10;
        Function0<Unit> function11;
        Function0<Unit> function12;
        Function0<Unit> function13;
        Function0<Unit> function14;
        Function2<? super Uri, ? super String, Unit> function15;
        Function0<Unit> function16;
        Function0<Unit> function17;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(message, "message");
        Composer $composer3 = $composer.startRestartGroup(-43898225);
        ComposerKt.sourceInformation($composer3, "C(UserMessageBubble)P(!1,10,2,6,4,3!1,9!1,8)290@14701L2,291@14734L2,302@15325L11,309@15633L34,311@15742L7,324@16463L16990,313@15755L17698:ChatUserMessageUI.kt#6dln9g");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(message) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(precededByUser) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 2048 : 1024;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 16384 : 8192;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 131072 : 65536;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changedInstance(function4) ? 1048576 : 524288;
        }
        int i8 = i & 128;
        if (i8 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changedInstance(function5) ? 8388608 : 4194304;
        }
        int i9 = i & 256;
        if (i9 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changedInstance(function6) ? 67108864 : 33554432;
        }
        int i10 = i & 512;
        if (i10 != 0) {
            $dirty |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty |= $composer3.changedInstance(function7) ? 536870912 : 268435456;
        }
        int i11 = i & 1024;
        if (i11 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changedInstance(function8) ? 4 : 2;
        }
        if (($dirty & 306783379) == 306783378 && ($dirty1 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            precededByUser2 = precededByUser;
            function9 = function0;
            function10 = function1;
            function11 = function2;
            function12 = function3;
            function13 = function4;
            function14 = function5;
            function15 = function6;
            function16 = function7;
            function17 = function8;
            $composer2 = $composer3;
        } else {
            precededByUser2 = i2 != 0 ? false : precededByUser;
            if (i3 != 0) {
                $composer3.startReplaceGroup(1640546808);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatUserMessageUI.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                function9 = (Function0) it$iv;
            } else {
                function9 = function0;
            }
            if (i4 != 0) {
                $composer3.startReplaceGroup(1640547864);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatUserMessageUI.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer3.endReplaceGroup();
                function10 = (Function0) it$iv2;
            } else {
                function10 = function1;
            }
            function11 = i5 != 0 ? null : function2;
            function12 = i6 != 0 ? null : function3;
            function13 = i7 != 0 ? null : function4;
            function14 = i8 != 0 ? null : function5;
            if (i9 != 0) {
                $composer3.startReplaceGroup(1640566785);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatUserMessageUI.kt#9igjgp");
                Object it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function2() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatUserMessageUIKt.UserMessageBubble$lambda$5$lambda$4((Uri) obj, (String) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer3.endReplaceGroup();
                function15 = (Function2) it$iv3;
            } else {
                function15 = function6;
            }
            function16 = i10 != 0 ? null : function7;
            function17 = i11 != 0 ? null : function8;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-43898225, $dirty, $dirty1, "com.openminis.app.ui.chat.UserMessageBubble (ChatUserMessageUI.kt:308)");
            }
            $composer3.startReplaceGroup(1640576664);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatUserMessageUI.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState showMenu$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            boolean isQueued = message.isQueued();
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            HapticFeedback haptics = (HapticFeedback) objConsume;
            $composer2 = $composer3;
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, precededByUser2 ? Dp.m7946constructorimpl(14) : Dp.m7946constructorimpl(10), 0.0f, Dp.m7946constructorimpl(4), 5, null), null, false, ComposableLambdaKt.rememberComposableLambda(1171756665, true, new AnonymousClass4(message, haptics, showMenu$delegate, function15, isQueued, function14, function9, function10, function11, function17, function16, function12, function13), $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z = precededByUser2;
            final Function0<Unit> function18 = function9;
            final Function0<Unit> function19 = function10;
            final Function0<Unit> function20 = function11;
            final Function0<Unit> function21 = function12;
            final Function0<Unit> function22 = function13;
            final Function0<Unit> function23 = function14;
            final Function2<? super Uri, ? super String, Unit> function24 = function15;
            final Function0<Unit> function25 = function16;
            final Function0<Unit> function26 = function17;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatUserMessageUIKt.UserMessageBubble$lambda$9(message, z, function18, function19, function20, function21, function22, function23, function24, function25, function26, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean UserMessageBubble$lambda$7(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UserMessageBubble$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatUserMessageUIKt$UserMessageBubble$4, reason: invalid class name */
    /* JADX INFO: compiled from: ChatUserMessageUI.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ HapticFeedback $haptics;
        final /* synthetic */ boolean $isQueued;
        final /* synthetic */ ChatMessage $message;
        final /* synthetic */ Function0<Unit> $onCompactAbove;
        final /* synthetic */ Function0<Unit> $onCopy;
        final /* synthetic */ Function0<Unit> $onDeleteFromHere;
        final /* synthetic */ Function0<Unit> $onEdit;
        final /* synthetic */ Function2<Uri, String, Unit> $onPreviewFile;
        final /* synthetic */ Function0<Unit> $onRetry;
        final /* synthetic */ Function0<Unit> $onSearchInChat;
        final /* synthetic */ Function0<Unit> $onShareChat;
        final /* synthetic */ Function0<Unit> $onWithdraw;
        final /* synthetic */ MutableState<Boolean> $showMenu$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(ChatMessage chatMessage, HapticFeedback hapticFeedback, MutableState<Boolean> mutableState, Function2<? super Uri, ? super String, Unit> function2, boolean z, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function3, Function0<Unit> function4, Function0<Unit> function5, Function0<Unit> function6, Function0<Unit> function7, Function0<Unit> function8) {
            this.$message = chatMessage;
            this.$haptics = hapticFeedback;
            this.$showMenu$delegate = mutableState;
            this.$onPreviewFile = function2;
            this.$isQueued = z;
            this.$onWithdraw = function0;
            this.$onCopy = function1;
            this.$onRetry = function3;
            this.$onEdit = function4;
            this.$onSearchInChat = function5;
            this.$onShareChat = function6;
            this.$onDeleteFromHere = function7;
            this.$onCompactAbove = function8;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final void invoke(androidx.compose.foundation.layout.BoxWithConstraintsScope r123, androidx.compose.runtime.Composer r124, int r125) {
            /*
                Method dump skipped, instruction units count: 2286
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatUserMessageUIKt.AnonymousClass4.invoke(androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.runtime.Composer, int):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$4$lambda$3$lambda$2$lambda$1(long $secondaryTextColor, DrawScope drawBehind) {
            Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
            Stroke stroke = new Stroke(drawBehind.mo422toPx0680j_4(Dp.m7946constructorimpl((float) 1.5d)), 0.0f, 0, 0, PathEffect.INSTANCE.dashPathEffect(new float[]{drawBehind.mo422toPx0680j_4(Dp.m7946constructorimpl(6)), drawBehind.mo422toPx0680j_4(Dp.m7946constructorimpl(4))}, 0.0f), 14, null);
            float r = drawBehind.mo422toPx0680j_4(Dp.m7946constructorimpl(18));
            long jM5201copywmQWz5c = Color.m5201copywmQWz5c($secondaryTextColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl($secondaryTextColor) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl($secondaryTextColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl($secondaryTextColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl($secondaryTextColor) : 0.0f);
            long v1$iv$iv = Float.floatToRawIntBits(r);
            long v2$iv$iv = Float.floatToRawIntBits(r);
            DrawScope.m5778drawRoundRectuAw5IA$default(drawBehind, jM5201copywmQWz5c, 0L, 0L, CornerRadius.m4913constructorimpl((v1$iv$iv << 32) | (4294967295L & v2$iv$iv)), stroke, 0.0f, null, 0, 230, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6$lambda$5(MutableState $showMenu$delegate) {
            ChatUserMessageUIKt.UserMessageBubble$lambda$8($showMenu$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAttachmentList$lambda$11$lambda$10(Uri uri, String str) {
        Intrinsics.checkNotNullParameter(uri, "<unused var>");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    public static final void UserAttachmentList(final List<? extends Uri> imageUris, final List<String> allFileNames, List<? extends Uri> list, Function2<? super Uri, ? super String, Unit> function2, Composer $composer, final int $changed, final int i) {
        List<? extends Uri> list2;
        Function2<? super Uri, ? super String, Unit> function3;
        List<? extends Uri> listEmptyList;
        Function2<? super Uri, ? super String, Unit> function4;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
        Intrinsics.checkNotNullParameter(allFileNames, "allFileNames");
        Composer $composer3 = $composer.startRestartGroup(314044416);
        ComposerKt.sourceInformation($composer3, "C(UserAttachmentList)P(1)619@34036L11,621@34082L39,633@34524L1226,629@34332L1418,*679@36504L28,671@36183L360:ChatUserMessageUI.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(imageUris) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(allFileNames) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            list2 = list;
        } else if (($changed & 384) == 0) {
            list2 = list;
            $dirty |= $composer3.changedInstance(list2) ? 256 : 128;
        } else {
            list2 = list;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function3 = function2;
        } else if (($changed & 3072) == 0) {
            function3 = function2;
            $dirty |= $composer3.changedInstance(function3) ? 2048 : 1024;
        } else {
            function3 = function2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            listEmptyList = list2;
            function4 = function3;
            $composer2 = $composer3;
        } else {
            listEmptyList = i2 != 0 ? CollectionsKt.emptyList() : list2;
            if (i3 != 0) {
                $composer3.startReplaceGroup(-344486551);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatUserMessageUI.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function2() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatUserMessageUIKt.UserAttachmentList$lambda$11$lambda$10((Uri) obj, (String) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                function4 = (Function2) it$iv;
            } else {
                function4 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(314044416, $dirty2, -1, "com.openminis.app.ui.chat.UserAttachmentList (ChatUserMessageUI.kt:620)");
            }
            $composer3.startReplaceGroup(-344485051);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatUserMessageUI.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState previewImageIndex$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            int imageCount = imageUris.size();
            List fileNames = CollectionsKt.drop(allFileNames, imageCount);
            float tileSize = Dp.m7946constructorimpl(64);
            $composer2 = $composer3;
            FlowLayoutKt.FlowRow(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Arrangement.INSTANCE.m695spacedByD5KLDUw(Dp.m7946constructorimpl(6), Alignment.INSTANCE.getEnd()), Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6)), null, 0, 0, ComposableLambdaKt.rememberComposableLambda(590598651, true, new AnonymousClass2(imageUris, fileNames, tileSize, previewImageIndex$delegate, listEmptyList, function4), $composer3, 54), $composer2, 1573302, 56);
            Integer numUserAttachmentList$lambda$13 = UserAttachmentList$lambda$13(previewImageIndex$delegate);
            if (numUserAttachmentList$lambda$13 != null) {
                int startIdx = numUserAttachmentList$lambda$13.intValue();
                int i4 = 0;
                List<? extends Uri> $this$mapIndexed$iv = imageUris;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                int index$iv$iv = 0;
                for (Object item$iv$iv : $this$mapIndexed$iv) {
                    int index$iv$iv2 = index$iv$iv + 1;
                    if (index$iv$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    int i5 = i4;
                    Uri uri = (Uri) item$iv$iv;
                    destination$iv$iv.add(new ImageGalleryItem(uri, (String) CollectionsKt.getOrNull(allFileNames, index$iv$iv)));
                    i4 = i5;
                    tileSize = tileSize;
                    $this$mapIndexed$iv = $this$mapIndexed$iv;
                    index$iv$iv = index$iv$iv2;
                }
                ArrayList arrayList = (List) destination$iv$iv;
                $composer2.startReplaceGroup(235710201);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatUserMessageUI.kt#9igjgp");
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatUserMessageUIKt.UserAttachmentList$lambda$18$lambda$17$lambda$16(previewImageIndex$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer2.endReplaceGroup();
                ImageGalleryViewerKt.ImageGalleryViewer(arrayList, startIdx, (Function0) it$iv3, $composer2, 384, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final List<? extends Uri> list3 = listEmptyList;
            final Function2<? super Uri, ? super String, Unit> function5 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatUserMessageUIKt.UserAttachmentList$lambda$19(imageUris, allFileNames, list3, function5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Integer UserAttachmentList$lambda$13(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UserAttachmentList$lambda$14(MutableState<Integer> mutableState, Integer num) {
        mutableState.setValue(num);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatUserMessageUIKt$UserAttachmentList$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatUserMessageUI.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<FlowRowScope, Composer, Integer, Unit> {
        final /* synthetic */ List<String> $fileNames;
        final /* synthetic */ List<Uri> $imageUris;
        final /* synthetic */ List<Uri> $nonImageUris;
        final /* synthetic */ Function2<Uri, String, Unit> $onPreviewFile;
        final /* synthetic */ MutableState<Integer> $previewImageIndex$delegate;
        final /* synthetic */ float $tileSize;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends Uri> list, List<String> list2, float f, MutableState<Integer> mutableState, List<? extends Uri> list3, Function2<? super Uri, ? super String, Unit> function2) {
            this.$imageUris = list;
            this.$fileNames = list2;
            this.$tileSize = f;
            this.$previewImageIndex$delegate = mutableState;
            this.$nonImageUris = list3;
            this.$onPreviewFile = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
            invoke(flowRowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(FlowRowScope FlowRow, Composer $composer, int $changed) {
            Composer composer = $composer;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            ComposerKt.sourceInformation(composer, "C*654@35349L370,650@35198L536:ChatUserMessageUI.kt#6dln9g");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(590598651, $changed, -1, "com.openminis.app.ui.chat.UserAttachmentList.<anonymous> (ChatUserMessageUI.kt:634)");
            }
            composer.startReplaceGroup(235647995);
            ComposerKt.sourceInformation(composer, "*642@34889L10,643@34949L10,644@35034L27,635@34585L491");
            Iterable $this$forEachIndexed$iv = this.$imageUris;
            float f = this.$tileSize;
            final MutableState<Integer> mutableState = this.$previewImageIndex$delegate;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Uri uri = (Uri) item$iv;
                final int idx = index$iv;
                ContentScale crop = ContentScale.INSTANCE.getCrop();
                Modifier modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), ChatColorsKt.getChatColors(composer, 0).m12740getSecondaryBg0d7_KjU(), null, 2, null), Dp.m7946constructorimpl((float) 0.5d), ChatColorsKt.getChatColors(composer, 0).m12750getThumbnailBorder0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                composer.startReplaceGroup(846024119);
                ComposerKt.sourceInformation(composer, "CC(remember):ChatUserMessageUI.kt#9igjgp");
                boolean invalid$iv = composer.changed(idx);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$UserAttachmentList$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatUserMessageUIKt.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(idx, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SingletonAsyncImageKt.m8454AsyncImagegl8XCv8(uri, "Image attachment", ClickableKt.m300clickableoSLSa3U(modifierM272borderxT4_qwU, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), null, null, null, crop, 0.0f, null, 0, false, null, $composer, 1572912, 0, 4024);
                composer = $composer;
                index$iv = index$iv2;
                f = f;
                mutableState = mutableState;
            }
            $composer.endReplaceGroup();
            Iterable $this$forEachIndexed$iv2 = this.$fileNames;
            List<Uri> list = this.$nonImageUris;
            float f2 = this.$tileSize;
            final Function2<Uri, String, Unit> function2 = this.$onPreviewFile;
            int index$iv3 = 0;
            for (Object item$iv2 : $this$forEachIndexed$iv2) {
                int index$iv4 = index$iv3 + 1;
                if (index$iv3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final String name = (String) item$iv2;
                int idx2 = index$iv3;
                final Uri uri2 = (Uri) CollectionsKt.getOrNull(list, idx2);
                $composer.startReplaceGroup(846034542);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatUserMessageUI.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(uri2) | $composer.changed(function2) | $composer.changed(name);
                Object value$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$UserAttachmentList$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatUserMessageUIKt.AnonymousClass2.invoke$lambda$5$lambda$4$lambda$3(uri2, function2, name);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                }
                $composer.endReplaceGroup();
                ChatUserMessageUIKt.m10464FileAttachmentTile942rkJo(name, idx2, f2, (Function0) value$iv2, $composer, 384, 0);
                index$iv3 = index$iv4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(int $idx, MutableState $previewImageIndex$delegate) {
            ChatUserMessageUIKt.UserAttachmentList$lambda$14($previewImageIndex$delegate, Integer.valueOf($idx));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(Uri $uri, Function2 $onPreviewFile, String $name) {
            if ($uri != null) {
                $onPreviewFile.invoke($uri, $name);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAttachmentList$lambda$18$lambda$17$lambda$16(MutableState $previewImageIndex$delegate) {
        $previewImageIndex$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: FileAttachmentTile-942rkJo, reason: not valid java name */
    public static final void m10464FileAttachmentTile942rkJo(final String fileName, int searchIndex, final float tileSize, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        int i2;
        int searchIndex2;
        Composer $composer2 = $composer.startRestartGroup(-994043593);
        ComposerKt.sourceInformation($composer2, "C(FileAttachmentTile)P(!1,2,3:c#ui.unit.Dp)698@37043L10,692@36801L1130:ChatUserMessageUI.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(fileName) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            i2 = searchIndex;
        } else if (($changed & 48) == 0) {
            i2 = searchIndex;
            $dirty |= $composer2.changed(i2) ? 32 : 16;
        } else {
            i2 = searchIndex;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(tileSize) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            searchIndex2 = i2;
        } else {
            int searchIndex3 = i3 != 0 ? -1 : i2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-994043593, $dirty2, -1, "com.openminis.app.ui.chat.FileAttachmentTile (ChatUserMessageUI.kt:691)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, tileSize), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), ChatColorsKt.getChatColors($composer2, 0).m12740getSecondaryBg0d7_KjU(), null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i5 = ((432 >> 6) & 112) | 6;
            ColumnScope $this$FileAttachmentTile_942rkJo_u24lambda_u2420 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1933110881, "C705@37296L10,702@37183L252,710@37444L40,712@37551L113,715@37747L10,711@37493L432:ChatUserMessageUI.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(fileIconFor(fileName), (String) null, $this$FileAttachmentTile_942rkJo_u24lambda_u2420.weight(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), 1.0f, false), ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU(), $composer2, 48, 0);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer2, 6);
            TextKt.m3226TextIbK3jfQ(ChatSearchHighlightsKt.rememberChatSearchHighlighted(fileName, ChatSearchUnits.INSTANCE.attachment(searchIndex3), 0, $composer2, $dirty2 & 14, 4), null, ChatColorsKt.getChatColors($composer2, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(9), null, null, null, 0L, null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), TextUnitKt.getSp(11), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, null, null, null, $composer2, 3072, 3126, 250354);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            searchIndex2 = searchIndex3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final int i6 = searchIndex2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatUserMessageUIKt.FileAttachmentTile_942rkJo$lambda$21(fileName, i6, tileSize, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r0.equals("docx") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r0.equals(org.apache.commons.compress.archivers.ArchiveStreamFactory.ZIP) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
    
        if (r0.equals("wav") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r0.equals("txt") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (r0.equals(org.apache.commons.compress.archivers.ArchiveStreamFactory.TAR) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        if (r0.equals("mov") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
    
        if (r0.equals("mp4") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        if (r0.equals("mp3") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        if (r0.equals("mkv") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009a, code lost:
    
        if (r0.equals("log") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a4, code lost:
    
        if (r0.equals("m4a") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ae, code lost:
    
        if (r0.equals("doc") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c0, code lost:
    
        if (r0.equals("csv") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ca, code lost:
    
        if (r0.equals("avi") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00df, code lost:
    
        if (r0.equals("aac") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f4, code lost:
    
        if (r0.equals("md") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0105, code lost:
    
        if (r0.equals(org.apache.commons.compress.compressors.CompressorStreamFactory.GZIP) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0022, code lost:
    
        if (r0.equals("markdown") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x010f, code lost:
    
        if (r0.equals(org.apache.commons.compress.archivers.ArchiveStreamFactory.SEVEN_Z) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:?, code lost:
    
        return androidx.compose.material.icons.automirrored.filled.ArticleKt.getArticle(androidx.compose.material.icons.Icons.AutoMirrored.Filled.INSTANCE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:?, code lost:
    
        return androidx.compose.material.icons.filled.VideoFileKt.getVideoFile(androidx.compose.material.icons.Icons.INSTANCE.getDefault());
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:?, code lost:
    
        return androidx.compose.material.icons.filled.AudioFileKt.getAudioFile(androidx.compose.material.icons.Icons.INSTANCE.getDefault());
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:?, code lost:
    
        return androidx.compose.material.icons.automirrored.filled.ArticleKt.getArticle(androidx.compose.material.icons.Icons.AutoMirrored.Filled.INSTANCE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
    
        return androidx.compose.material.icons.filled.FolderZipKt.getFolderZip(androidx.compose.material.icons.Icons.INSTANCE.getDefault());
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        if (r0.equals("pages") == false) goto L74;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final ImageVector fileIconFor(String fileName) {
        String ext = StringsKt.substringAfterLast(fileName, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        switch (ext.hashCode()) {
            case 1827:
                break;
            case 3315:
                break;
            case 3479:
                break;
            case 96323:
                break;
            case 96980:
                break;
            case 98822:
                break;
            case 99640:
                break;
            case 106458:
                break;
            case 107332:
                break;
            case 108184:
                break;
            case 108272:
                break;
            case 108273:
                break;
            case 108308:
                break;
            case 110834:
                if (ext.equals("pdf")) {
                    return PictureAsPdfKt.getPictureAsPdf(Icons.INSTANCE.getDefault());
                }
                return InsertDriveFileKt.getInsertDriveFile(Icons.AutoMirrored.Filled.INSTANCE);
            case 114597:
                break;
            case 115312:
                break;
            case 117484:
                break;
            case 120609:
                break;
            case 3088960:
                break;
            case 106426308:
                break;
            case 246938863:
                break;
            default:
                return InsertDriveFileKt.getInsertDriveFile(Icons.AutoMirrored.Filled.INSTANCE);
        }
    }

    private static final void ImageGalleryDialog(final List<? extends Uri> list, final int startIndex, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-371468526);
        ComposerKt.sourceInformation($composer2, "C(ImageGalleryDialog)P(2,1)748@39065L1948,745@38914L2099:ChatUserMessageUI.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(startIndex) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-371468526, $dirty2, -1, "com.openminis.app.ui.chat.ImageGalleryDialog (ChatUserMessageUI.kt:744)");
            }
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(700063323, true, new AnonymousClass1(startIndex, list, function0), $composer2, 54), $composer2, (($dirty2 >> 6) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatUserMessageUIKt.ImageGalleryDialog$lambda$22(list, startIndex, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatUserMessageUIKt$ImageGalleryDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatUserMessageUI.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ int $startIndex;
        final /* synthetic */ List<Uri> $uris;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(int i, List<? extends Uri> list, Function0<Unit> function0) {
            this.$startIndex = i;
            this.$uris = list;
            this.$onDismiss = function0;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C751@39254L13,749@39126L152,759@39503L39,753@39287L1720:ChatUserMessageUI.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(700063323, $changed, -1, "com.openminis.app.ui.chat.ImageGalleryDialog.<anonymous> (ChatUserMessageUI.kt:749)");
            }
            int iCoerceIn = RangesKt.coerceIn(this.$startIndex, 0, RangesKt.coerceAtLeast(this.$uris.size() - 1, 0));
            $composer.startReplaceGroup(2029978109);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatUserMessageUI.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$uris);
            final List<Uri> list = this.$uris;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$ImageGalleryDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(list.size());
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            PagerState pagerState = PagerStateKt.rememberPagerState(iCoerceIn, 0.0f, (Function0) it$iv, $composer, 0, 2);
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m5229getBlack0d7_KjU(), null, 2, null);
            $composer.startReplaceGroup(2029986103);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatUserMessageUI.kt#9igjgp");
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv = ClickableKt.m296clickableO2vRcR0(modifierM260backgroundbw27NRU$default, (MutableInteractionSource) it$iv2, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, this.$onDismiss);
            Function0<Unit> function1 = this.$onDismiss;
            final List<Uri> list2 = this.$uris;
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i2 = ((0 >> 6) & 112) | 6;
            BoxScope $this$invoke_u24lambda_u243 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1804152581, "C766@39780L264,763@39662L382,774@40057L395:ChatUserMessageUI.kt#6dln9g");
            PagerKt.m1139HorizontalPager8jOkeI(pagerState, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, 0, 0.0f, null, null, false, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-680194316, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$ImageGalleryDialog$1$2$1
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(PagerScope pagerScope, Integer num, Composer composer, Integer num2) {
                    invoke(pagerScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(PagerScope HorizontalPager, int page, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
                    ComposerKt.sourceInformation($composer2, "C767@39806L224:ChatUserMessageUI.kt#6dln9g");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-680194316, $changed2, -1, "com.openminis.app.ui.chat.ImageGalleryDialog.<anonymous>.<anonymous>.<anonymous> (ChatUserMessageUI.kt:767)");
                    }
                    SingletonAsyncImageKt.m8454AsyncImagegl8XCv8(list2.get(page), null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, $composer2, 1573296, 0, 4024);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), $composer, 48, CpioConstants.C_ISBLK, 16380);
            IconButtonKt.IconButton(function1, PaddingKt.m835padding3ABfNKs($this$invoke_u24lambda_u243.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m7946constructorimpl(8)), false, null, null, ComposableSingletons$ChatUserMessageUIKt.INSTANCE.m10577getLambda16$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            $composer.startReplaceGroup(-1720740509);
            ComposerKt.sourceInformation($composer, "787@40502L481");
            if (list2.size() > 1) {
                String str = (pagerState.getCurrentPage() + 1) + " / " + list2.size();
                long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                long sp = TextUnitKt.getSp(12);
                Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default($this$invoke_u24lambda_u243.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0.0f, Dp.m7946constructorimpl(16), 0.0f, 0.0f, 13, null);
                long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                TextKt.m3225Text4IGK_g(str, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m259backgroundbw27NRU(modifierM839paddingqDBjuR0$default, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4)), jM5240getWhite0d7_KjU, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3456, 0, 131056);
            }
            $composer.endReplaceGroup();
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
    }
}
