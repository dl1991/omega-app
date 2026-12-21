package com.openminis.app.ui.components;

import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.SystemVoiceEntries;
import com.openminis.app.data.model.VoiceModalityKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelEntryPicker.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/components/PickerModalityFilter;", "", "<init>", "(Ljava/lang/String;I)V", "AUDIO_INPUT", "AUDIO_OUTPUT", "IMAGE_INPUT", "matches", "", "model", "Lcom/openminis/app/data/model/LLMModel;", "systemEntries", "", "Lcom/openminis/app/data/model/ModelEntry;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PickerModalityFilter {
    AUDIO_INPUT,
    AUDIO_OUTPUT,
    IMAGE_INPUT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: compiled from: ModelEntryPicker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PickerModalityFilter.values().length];
            try {
                iArr[PickerModalityFilter.AUDIO_INPUT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PickerModalityFilter.AUDIO_OUTPUT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[PickerModalityFilter.IMAGE_INPUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean matches(LLMModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return VoiceModalityKt.isVoiceInputCandidate(model);
            case 2:
                return VoiceModalityKt.isVoiceOutputCandidate(model);
            case 3:
                return VoiceModalityKt.getHasImageInput(model);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final List<ModelEntry> systemEntries() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return CollectionsKt.listOf((Object[]) new ModelEntry[]{SystemVoiceEntries.INSTANCE.getAsrOnline(), SystemVoiceEntries.INSTANCE.getAsrOffline()});
            case 2:
                return CollectionsKt.listOf(SystemVoiceEntries.INSTANCE.getTts());
            case 3:
                return CollectionsKt.emptyList();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static EnumEntries<PickerModalityFilter> getEntries() {
        return $ENTRIES;
    }
}
