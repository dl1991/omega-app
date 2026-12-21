package com.openminis.app.ui.chat;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.core.content.ContextCompat;
import com.omegabot.ui.OmegaChatHooks;
import com.omegabot.ui.OmegaComposer107Kt;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.ui.components.SafePickerLaunchKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$1$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ ManagedActivityResultLauncher<String, Boolean> $cameraPermissionLauncher;
    final /* synthetic */ Context $context;
    final /* synthetic */ ManagedActivityResultLauncher<String[], List<Uri>> $filePickerLauncher;
    final /* synthetic */ Function0<Unit> $launchCamera;
    final /* synthetic */ ManagedActivityResultLauncher<PickVisualMediaRequest, List<Uri>> $mediaPickerLauncher;
    final /* synthetic */ OmegaChatHooks $omegaHooks;
    final /* synthetic */ MutableState<Boolean> $showAttachMenu$delegate;
    final /* synthetic */ MutableState<Boolean> $showThinkingLevelSheet$delegate;
    final /* synthetic */ ChatViewModel $viewModel;

    ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$1$3(OmegaChatHooks omegaChatHooks, ChatViewModel chatViewModel, Context context, Function0<Unit> function0, ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher, ManagedActivityResultLauncher<PickVisualMediaRequest, List<Uri>> managedActivityResultLauncher2, ManagedActivityResultLauncher<String[], List<Uri>> managedActivityResultLauncher3, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
        this.$omegaHooks = omegaChatHooks;
        this.$viewModel = chatViewModel;
        this.$context = context;
        this.$launchCamera = function0;
        this.$cameraPermissionLauncher = managedActivityResultLauncher;
        this.$mediaPickerLauncher = managedActivityResultLauncher2;
        this.$filePickerLauncher = managedActivityResultLauncher3;
        this.$showAttachMenu$delegate = mutableState;
        this.$showThinkingLevelSheet$delegate = mutableState2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C7467@474188L720,7464@473910L1033,7483@475267L576,7480@474976L902,7497@476189L377,7494@475911L690:ChatScreen.kt#6dln9g");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1413023206, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:7455)");
            }
            $composer.startReplaceGroup(285248697);
            ComposerKt.sourceInformation($composer, "7456@473272L16,7460@473653L57,7457@473341L408");
            if (this.$omegaHooks != null) {
                State thinkingMenuState$delegate = SnapshotStateKt.collectAsState(this.$viewModel.getThinkingLevel(), (CoroutineContext) null, $composer, 0, 1);
                boolean zIsEnabled = invoke$lambda$0(thinkingMenuState$delegate).isEnabled();
                boolean z = !this.$viewModel.getAvailableThinkingLevels().isEmpty() && this.$viewModel.getCurrentModelSupportsReasoning();
                $composer.startReplaceGroup(285263876);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$showAttachMenu$delegate;
                final MutableState<Boolean> mutableState2 = this.$showThinkingLevelSheet$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$1$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$1$3.invoke$lambda$2$lambda$1(mutableState, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                OmegaComposer107Kt.OmegaComposerMenuToggles(zIsEnabled, z, (Function0) it$iv, $composer, 384);
            }
            $composer.endReplaceGroup();
            Function2<Composer, Integer, Unit> function2M400getLambda41$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m400getLambda41$app_githubDebug();
            $composer.startReplaceGroup(285281659);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changed(this.$launchCamera) | $composer.changedInstance(this.$cameraPermissionLauncher);
            final Context context = this.$context;
            final Function0<Unit> function0 = this.$launchCamera;
            final ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher = this.$cameraPermissionLauncher;
            final MutableState<Boolean> mutableState3 = this.$showAttachMenu$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$1$3$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$1$3.invoke$lambda$4$lambda$3(context, function0, managedActivityResultLauncher, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M400getLambda41$app_githubDebug, (Function0) it$iv2, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m401getLambda42$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M402getLambda43$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m402getLambda43$app_githubDebug();
            $composer.startReplaceGroup(285316043);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(this.$mediaPickerLauncher) | $composer.changedInstance(this.$context);
            final ManagedActivityResultLauncher<PickVisualMediaRequest, List<Uri>> managedActivityResultLauncher2 = this.$mediaPickerLauncher;
            final Context context2 = this.$context;
            final MutableState<Boolean> mutableState4 = this.$showAttachMenu$delegate;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$1$3$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$1$3.invoke$lambda$6$lambda$5(managedActivityResultLauncher2, context2, mutableState4);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M402getLambda43$app_githubDebug, (Function0) it$iv3, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m403getLambda44$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M404getLambda45$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m404getLambda45$app_githubDebug();
            $composer.startReplaceGroup(285345348);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(this.$filePickerLauncher) | $composer.changedInstance(this.$context);
            final ManagedActivityResultLauncher<String[], List<Uri>> managedActivityResultLauncher3 = this.$filePickerLauncher;
            final Context context3 = this.$context;
            final MutableState<Boolean> mutableState5 = this.$showAttachMenu$delegate;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$1$3$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$1$3.invoke$lambda$8$lambda$7(managedActivityResultLauncher3, context3, mutableState5);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M404getLambda45$app_githubDebug, (Function0) it$iv4, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m405getLambda46$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    private static final ThinkingLevel invoke$lambda$0(State<? extends ThinkingLevel> state) {
        Object thisObj$iv = state.getValue();
        return (ThinkingLevel) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(MutableState $showAttachMenu$delegate, MutableState $showThinkingLevelSheet$delegate) {
        ChatScreenKt.ChatScreen$lambda$119($showAttachMenu$delegate, false);
        ChatScreenKt.ChatScreen$lambda$116($showThinkingLevelSheet$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(Context $context, Function0 $launchCamera, ManagedActivityResultLauncher $cameraPermissionLauncher, MutableState $showAttachMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$119($showAttachMenu$delegate, false);
        boolean granted = ContextCompat.checkSelfPermission($context, "android.permission.CAMERA") == 0;
        if (granted) {
            $launchCamera.invoke();
        } else {
            $cameraPermissionLauncher.launch("android.permission.CAMERA");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(ManagedActivityResultLauncher $mediaPickerLauncher, Context $context, MutableState $showAttachMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$119($showAttachMenu$delegate, false);
        SafePickerLaunchKt.safeLaunchPicker$default((ActivityResultLauncher) $mediaPickerLauncher, PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageAndVideo.INSTANCE, 0, false, (ActivityResultContracts.PickVisualMedia.DefaultTab) null, 14, (Object) null), $context, "ChatScreen", 0, 8, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7(ManagedActivityResultLauncher $filePickerLauncher, Context $context, MutableState $showAttachMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$119($showAttachMenu$delegate, false);
        SafePickerLaunchKt.safeLaunchPicker$default((ActivityResultLauncher) $filePickerLauncher, new String[]{"*/*"}, $context, "ChatScreen", 0, 8, (Object) null);
        return Unit.INSTANCE;
    }
}
