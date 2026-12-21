package com.openminis.app.ui.chat;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.DescriptionKt;
import androidx.compose.material.icons.outlined.ImageKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionSkillsSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SessionSkillsSheetKt$SessionSkillDetail$1$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Function1<String, Unit> $onFileClick;
    final /* synthetic */ List<Pair<String, Boolean>> $otherFiles;

    /* JADX WARN: Multi-variable type inference failed */
    SessionSkillsSheetKt$SessionSkillDetail$1$2(List<Pair<String, Boolean>> list, Function1<? super String, Unit> function1) {
        this.$otherFiles = list;
        this.$onFileClick = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
        ImageVector description;
        Composer composer = $composer;
        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
        ComposerKt.sourceInformation(composer, "C*411@18454L11,412@18535L11,413@18592L21,404@18143L560:SessionSkillsSheet.kt#6dln9g");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-321744513, $changed, -1, "com.openminis.app.ui.chat.SessionSkillDetail.<anonymous>.<anonymous> (SessionSkillsSheet.kt:403)");
            }
            Iterable $this$forEachIndexed$iv = this.$otherFiles;
            List<Pair<String, Boolean>> list = this.$otherFiles;
            final Function1<String, Unit> function1 = this.$onFileClick;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) item$iv;
                int index = index$iv;
                final String path = (String) pair.component1();
                boolean isImage = ((Boolean) pair.component2()).booleanValue();
                if (isImage) {
                    description = ImageKt.getImage(Icons.Outlined.INSTANCE);
                } else {
                    description = DescriptionKt.getDescription(Icons.Outlined.INSTANCE);
                }
                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant();
                long onSurface = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface();
                boolean z = index < list.size() - 1;
                composer.startReplaceGroup(-1783207184);
                ComposerKt.sourceInformation(composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
                boolean invalid$iv = composer.changed(function1) | composer.changed(path);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillDetail$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionSkillsSheetKt$SessionSkillDetail$1$2.invoke$lambda$2$lambda$1$lambda$0(function1, path);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                composer = $composer;
                SettingsComponentsKt.m12361SettingsRowGQfvpZY(path, null, description, onSurfaceVariant, (Function0) it$iv, false, z, onSurface, null, 0.0f, null, composer, 0, 0, 1826);
                index$iv = index$iv2;
                function1 = function1;
                list = list;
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
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onFileClick, String $path) {
        $onFileClick.invoke($path);
        return Unit.INSTANCE;
    }
}
