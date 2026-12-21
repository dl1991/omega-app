package com.openminis.app.ui.settings;

import com.openminis.app.data.repository.SkillRepository;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SkillsManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.SkillsManagementScreenKt$SkillDetailScreen$5$3$1$1$1$zip$1", f = "SkillsManagementScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SkillsManagementScreenKt$SkillDetailScreen$5$3$1$1$1$zip$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ SkillRepository.Skill $skill;
    final /* synthetic */ SkillRepository $skillRepository;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SkillsManagementScreenKt$SkillDetailScreen$5$3$1$1$1$zip$1(SkillRepository skillRepository, SkillRepository.Skill skill, Continuation<? super SkillsManagementScreenKt$SkillDetailScreen$5$3$1$1$1$zip$1> continuation) {
        super(2, continuation);
        this.$skillRepository = skillRepository;
        this.$skill = skill;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkillsManagementScreenKt$SkillDetailScreen$5$3$1$1$1$zip$1(this.$skillRepository, this.$skill, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((SkillsManagementScreenKt$SkillDetailScreen$5$3$1$1$1$zip$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return this.$skillRepository.exportSkillToZip(this.$skill.getId());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
