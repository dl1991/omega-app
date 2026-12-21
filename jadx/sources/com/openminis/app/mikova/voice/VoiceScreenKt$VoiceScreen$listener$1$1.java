package com.openminis.app.mikova.voice;

import android.os.Handler;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceScreen.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"com/openminis/app/mikova/voice/VoiceScreenKt$VoiceScreen$listener$1$1", "Lcom/openminis/app/mikova/voice/VoiceEngine$Listener;", "onPartial", "", "text", "", "onFinal", "onError", "code", "Lcom/openminis/app/mikova/voice/VoiceEngine$VoiceError;", "message", "onLevel", "db", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceScreenKt$VoiceScreen$listener$1$1 implements VoiceEngine.Listener {
    final /* synthetic */ MutableState<Float> $level$delegate;
    final /* synthetic */ MutableState<Boolean> $listening$delegate;
    final /* synthetic */ MutableState<String> $live$delegate;
    final /* synthetic */ Handler $main;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ MutableState<String> $transcript$delegate;

    /* JADX INFO: compiled from: VoiceScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VoiceEngine.VoiceError.values().length];
            try {
                iArr[VoiceEngine.VoiceError.NO_MATCH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[VoiceEngine.VoiceError.SPEECH_TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[VoiceEngine.VoiceError.PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[VoiceEngine.VoiceError.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[VoiceEngine.VoiceError.UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    VoiceScreenKt$VoiceScreen$listener$1$1(MutableState<String> mutableState, MutableState<String> mutableState2, Handler $main, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<Float> mutableState5) {
        this.$live$delegate = mutableState;
        this.$status$delegate = mutableState2;
        this.$main = $main;
        this.$transcript$delegate = mutableState3;
        this.$listening$delegate = mutableState4;
        this.$level$delegate = mutableState5;
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine.Listener
    public void onPartial(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Handler handler = this.$main;
        final MutableState<String> mutableState = this.$live$delegate;
        final MutableState<String> mutableState2 = this.$status$delegate;
        VoiceScreenKt.VoiceScreen$onMain(handler, new Function0() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$listener$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceScreenKt$VoiceScreen$listener$1$1.onPartial$lambda$0(text, mutableState, mutableState2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPartial$lambda$0(String $text, MutableState $live$delegate, MutableState $status$delegate) {
        $live$delegate.setValue($text);
        $status$delegate.setValue(StringsKt.take($text, 40));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFinal$lambda$1(String $text, MutableState $live$delegate, MutableState $status$delegate, MutableState $transcript$delegate) {
        VoiceScreenKt.VoiceScreen$finalize($live$delegate, $status$delegate, $transcript$delegate, $text);
        return Unit.INSTANCE;
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine.Listener
    public void onFinal(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Handler handler = this.$main;
        final MutableState<String> mutableState = this.$live$delegate;
        final MutableState<String> mutableState2 = this.$status$delegate;
        final MutableState<String> mutableState3 = this.$transcript$delegate;
        VoiceScreenKt.VoiceScreen$onMain(handler, new Function0() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$listener$1$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceScreenKt$VoiceScreen$listener$1$1.onFinal$lambda$1(text, mutableState, mutableState2, mutableState3);
            }
        });
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine.Listener
    public void onError(final VoiceEngine.VoiceError code, final String message) {
        Intrinsics.checkNotNullParameter(code, "code");
        Handler handler = this.$main;
        final MutableState<Boolean> mutableState = this.$listening$delegate;
        final MutableState<String> mutableState2 = this.$live$delegate;
        final MutableState<String> mutableState3 = this.$status$delegate;
        VoiceScreenKt.VoiceScreen$onMain(handler, new Function0() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$listener$1$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceScreenKt$VoiceScreen$listener$1$1.onError$lambda$2(code, message, mutableState, mutableState2, mutableState3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    public static final Unit onError$lambda$2(VoiceEngine.VoiceError $code, String $message, MutableState $listening$delegate, MutableState $live$delegate, MutableState $status$delegate) {
        String str;
        VoiceScreenKt.VoiceScreen$lambda$11($listening$delegate, false);
        $live$delegate.setValue("");
        switch (WhenMappings.$EnumSwitchMapping$0[$code.ordinal()]) {
            case 1:
                str = "没听清,再按一次";
                break;
            case 2:
                str = "没听到声音";
                break;
            case 3:
                str = "需要麦克风权限";
                break;
            case 4:
                str = "识别服务没连上";
                break;
            case 5:
                if ($message != null) {
                    str = $message;
                } else {
                    str = "引擎不可用";
                }
                break;
            default:
                if ($message != null) {
                    str = $message;
                } else {
                    str = "识别没成功";
                }
                break;
        }
        $status$delegate.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onLevel$lambda$3(float $db, MutableState $level$delegate) {
        VoiceScreenKt.VoiceScreen$lambda$17($level$delegate, RangesKt.coerceIn($db, -60.0f, 0.0f));
        return Unit.INSTANCE;
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine.Listener
    public void onLevel(final float db) {
        Handler handler = this.$main;
        final MutableState<Float> mutableState = this.$level$delegate;
        VoiceScreenKt.VoiceScreen$onMain(handler, new Function0() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$listener$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceScreenKt$VoiceScreen$listener$1$1.onLevel$lambda$3(db, mutableState);
            }
        });
    }
}
