package com.mibot.core.shell;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: RecoveryPermissions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/shell/PermissionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.shell.RecoveryPermissions$restartAccessibility$2$1", f = "RecoveryPermissions.kt", i = {0, 1, 2, 3}, l = {217, 218, 219, 223}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "$this$withContext", "back"}, s = {"L$0", "L$0", "L$0", "L$0"})
final class RecoveryPermissions$restartAccessibility$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PermissionResult>, Object> {
    final /* synthetic */ String $current;
    final /* synthetic */ long $gapMs;
    final /* synthetic */ String $me;
    final /* synthetic */ ShellCommandRunner $shell;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecoveryPermissions this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecoveryPermissions$restartAccessibility$2$1(long j, ShellCommandRunner shellCommandRunner, RecoveryPermissions recoveryPermissions, String str, String str2, Continuation<? super RecoveryPermissions$restartAccessibility$2$1> continuation) {
        super(2, continuation);
        this.$gapMs = j;
        this.$shell = shellCommandRunner;
        this.this$0 = recoveryPermissions;
        this.$me = str;
        this.$current = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecoveryPermissions$restartAccessibility$2$1 recoveryPermissions$restartAccessibility$2$1 = new RecoveryPermissions$restartAccessibility$2$1(this.$gapMs, this.$shell, this.this$0, this.$me, this.$current, continuation);
        recoveryPermissions$restartAccessibility$2$1.L$0 = obj;
        return recoveryPermissions$restartAccessibility$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PermissionResult> continuation) {
        return ((RecoveryPermissions$restartAccessibility$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Code duplicated, block: B:23:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        CoroutineScope $this$withContext;
        Object objExec;
        CoroutineScope $this$withContext2;
        PermissionResult back;
        PermissionResult back2;
        Object objRunAll;
        PermissionResult back3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$withContext = (CoroutineScope) this.L$0;
                this.L$0 = $this$withContext;
                this.label = 1;
                if (DelayKt.delay(this.$gapMs, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.L$0 = $this$withContext;
                this.label = 2;
                objExec = this.$shell.exec(PermissionCommands.READ_ACCESSIBILITY, this);
                if (objExec == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objExec;
                $this$withContext2 = $this$withContext;
                String now = (String) $result;
                this.L$0 = $this$withContext2;
                this.label = 3;
                $result = this.this$0.runAll(this.$shell, PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(now, this.$me)), this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                back = (PermissionResult) $result;
                if (!Intrinsics.areEqual(back, PermissionResult.Done.INSTANCE)) {
                    return back;
                }
                RecoveryPermissions recoveryPermissions = this.this$0;
                ShellCommandRunner shellCommandRunner = this.$shell;
                String str = this.$current;
                String str2 = this.$me;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    List<String> listWriteAccessibility = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(str, str2));
                    this.L$0 = back;
                    this.label = 4;
                    objRunAll = recoveryPermissions.runAll(shellCommandRunner, listWriteAccessibility, this);
                    if (objRunAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    back3 = back;
                    $result = objRunAll;
                    try {
                        Result.m13175constructorimpl((PermissionResult) $result);
                        return back3;
                    } catch (Throwable th) {
                        th = th;
                        $result = $result;
                        back2 = back3;
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                        return back2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Object obj = $result;
                    back2 = back;
                    $result = obj;
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                    return back2;
                }
            case 1:
                $this$withContext = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure($result);
                this.L$0 = $this$withContext;
                this.label = 2;
                objExec = this.$shell.exec(PermissionCommands.READ_ACCESSIBILITY, this);
                if (objExec == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objExec;
                $this$withContext2 = $this$withContext;
                String now2 = (String) $result;
                this.L$0 = $this$withContext2;
                this.label = 3;
                $result = this.this$0.runAll(this.$shell, PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(now2, this.$me)), this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                back = (PermissionResult) $result;
                if (!Intrinsics.areEqual(back, PermissionResult.Done.INSTANCE)) {
                    return back;
                }
                RecoveryPermissions recoveryPermissions2 = this.this$0;
                ShellCommandRunner shellCommandRunner2 = this.$shell;
                String str3 = this.$current;
                String str4 = this.$me;
                Result.Companion companion4 = Result.INSTANCE;
                List<String> listWriteAccessibility2 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(str3, str4));
                this.L$0 = back;
                this.label = 4;
                objRunAll = recoveryPermissions2.runAll(shellCommandRunner2, listWriteAccessibility2, this);
                if (objRunAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                back3 = back;
                $result = objRunAll;
                Result.m13175constructorimpl((PermissionResult) $result);
                return back3;
            case 2:
                CoroutineScope $this$withContext3 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure($result);
                $this$withContext2 = $this$withContext3;
                String now3 = (String) $result;
                this.L$0 = $this$withContext2;
                this.label = 3;
                $result = this.this$0.runAll(this.$shell, PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(now3, this.$me)), this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                back = (PermissionResult) $result;
                if (!Intrinsics.areEqual(back, PermissionResult.Done.INSTANCE)) {
                    return back;
                }
                RecoveryPermissions recoveryPermissions3 = this.this$0;
                ShellCommandRunner shellCommandRunner3 = this.$shell;
                String str5 = this.$current;
                String str6 = this.$me;
                Result.Companion companion5 = Result.INSTANCE;
                List<String> listWriteAccessibility3 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(str5, str6));
                this.L$0 = back;
                this.label = 4;
                objRunAll = recoveryPermissions3.runAll(shellCommandRunner3, listWriteAccessibility3, this);
                if (objRunAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                back3 = back;
                $result = objRunAll;
                Result.m13175constructorimpl((PermissionResult) $result);
                return back3;
            case 3:
                ResultKt.throwOnFailure($result);
                $result = $result;
                back = (PermissionResult) $result;
                if (!Intrinsics.areEqual(back, PermissionResult.Done.INSTANCE)) {
                    return back;
                }
                RecoveryPermissions recoveryPermissions4 = this.this$0;
                ShellCommandRunner shellCommandRunner4 = this.$shell;
                String str7 = this.$current;
                String str8 = this.$me;
                Result.Companion companion6 = Result.INSTANCE;
                List<String> listWriteAccessibility4 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(str7, str8));
                this.L$0 = back;
                this.label = 4;
                objRunAll = recoveryPermissions4.runAll(shellCommandRunner4, listWriteAccessibility4, this);
                if (objRunAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                back3 = back;
                $result = objRunAll;
                Result.m13175constructorimpl((PermissionResult) $result);
                return back3;
            case 4:
                back2 = (PermissionResult) this.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    back3 = back2;
                    $result = $result;
                    Result.m13175constructorimpl((PermissionResult) $result);
                    return back3;
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion7 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                    return back2;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
