package com.openminis.app.webapp;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AddToHomeSheet.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$1$1", f = "AddToHomeSheet.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
final class AddToHomeSheetKt$AddToHomeSheet$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<File> $copiedFile$delegate;
    final /* synthetic */ MutableState<Boolean> $copyFailed$delegate;
    final /* synthetic */ MutableState<String> $parsedTitle$delegate;
    final /* synthetic */ String $shortcutId;
    final /* synthetic */ WebAppSource $source;
    final /* synthetic */ MutableState<String> $webpageIconPath$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddToHomeSheetKt$AddToHomeSheet$1$1(WebAppSource webAppSource, Context context, String str, MutableState<File> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super AddToHomeSheetKt$AddToHomeSheet$1$1> continuation) {
        super(2, continuation);
        this.$source = webAppSource;
        this.$context = context;
        this.$shortcutId = str;
        this.$copiedFile$delegate = mutableState;
        this.$parsedTitle$delegate = mutableState2;
        this.$webpageIconPath$delegate = mutableState3;
        this.$copyFailed$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddToHomeSheetKt$AddToHomeSheet$1$1(this.$source, this.$context, this.$shortcutId, this.$copiedFile$delegate, this.$parsedTitle$delegate, this.$webpageIconPath$delegate, this.$copyFailed$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddToHomeSheetKt$AddToHomeSheet$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AddToHomeSheet.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$1$1$1", f = "AddToHomeSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<File> $copiedFile$delegate;
        final /* synthetic */ MutableState<Boolean> $copyFailed$delegate;
        final /* synthetic */ MutableState<String> $parsedTitle$delegate;
        final /* synthetic */ String $shortcutId;
        final /* synthetic */ WebAppSource $source;
        final /* synthetic */ MutableState<String> $webpageIconPath$delegate;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WebAppSource webAppSource, Context context, String str, MutableState<File> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$source = webAppSource;
            this.$context = context;
            this.$shortcutId = str;
            this.$copiedFile$delegate = mutableState;
            this.$parsedTitle$delegate = mutableState2;
            this.$webpageIconPath$delegate = mutableState3;
            this.$copyFailed$delegate = mutableState4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$source, this.$context, this.$shortcutId, this.$copiedFile$delegate, this.$parsedTitle$delegate, this.$webpageIconPath$delegate, this.$copyFailed$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    WebAppSource webAppSource = this.$source;
                    if (webAppSource instanceof WebAppSource.ChatAttachment) {
                        File attachmentsDir = new File(this.$context.getFilesDir(), "sessions/" + ((WebAppSource.ChatAttachment) this.$source).getSessionId() + "/attachments/" + this.$shortcutId);
                        attachmentsDir.mkdirs();
                        String fileName = ((WebAppSource.ChatAttachment) this.$source).getFileName();
                        if (StringsKt.isBlank(fileName)) {
                            fileName = "page.html";
                        }
                        String safeName = fileName;
                        File target = new File(attachmentsDir, safeName);
                        Context context = this.$context;
                        WebAppSource webAppSource2 = this.$source;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(((WebAppSource.ChatAttachment) webAppSource2).getUri());
                            if (inputStreamOpenInputStream != null) {
                                InputStream inputStream = inputStreamOpenInputStream;
                                try {
                                    InputStream input = inputStream;
                                    FileOutputStream fileOutputStream = new FileOutputStream(target);
                                    try {
                                        FileOutputStream out = fileOutputStream;
                                        long jCopyTo$default = ByteStreamsKt.copyTo$default(input, out, 0, 2, null);
                                        CloseableKt.closeFinally(fileOutputStream, null);
                                        CloseableKt.closeFinally(inputStream, null);
                                        objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxLong(jCopyTo$default));
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            CloseableKt.closeFinally(fileOutputStream, th);
                                            throw th2;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        CloseableKt.closeFinally(inputStream, th3);
                                        throw th4;
                                    }
                                }
                            } else {
                                throw new IllegalStateException("openInputStream returned null".toString());
                            }
                        } catch (Throwable th5) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th5));
                        }
                        MutableState<File> mutableState = this.$copiedFile$delegate;
                        MutableState<String> mutableState2 = this.$parsedTitle$delegate;
                        MutableState<String> mutableState3 = this.$webpageIconPath$delegate;
                        if (Result.m13182isSuccessimpl(objM13175constructorimpl)) {
                            ((Number) objM13175constructorimpl).longValue();
                            mutableState.setValue(target);
                            mutableState2.setValue(AddToHomeSheetKt.parseHtmlTitle(target));
                            WebAppIconExtractor webAppIconExtractor = WebAppIconExtractor.INSTANCE;
                            String absolutePath = target.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            WebAppIconExtractor.IconCandidate iconCandidateExtractFromHtml = webAppIconExtractor.extractFromHtml(absolutePath);
                            mutableState3.setValue(iconCandidateExtractFromHtml != null ? iconCandidateExtractFromHtml.getLocalPath() : null);
                        }
                        MutableState<Boolean> mutableState4 = this.$copyFailed$delegate;
                        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                            AddToHomeSheetKt.AddToHomeSheet$lambda$6(mutableState4, true);
                        }
                        Result.m13174boximpl(objM13175constructorimpl);
                    } else {
                        if (!(webAppSource instanceof WebAppSource.HostFile)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!((WebAppSource.HostFile) this.$source).getFile().exists() || !((WebAppSource.HostFile) this.$source).getFile().isFile()) {
                            AddToHomeSheetKt.AddToHomeSheet$lambda$6(this.$copyFailed$delegate, true);
                        } else {
                            this.$copiedFile$delegate.setValue(((WebAppSource.HostFile) this.$source).getFile());
                            this.$parsedTitle$delegate.setValue(AddToHomeSheetKt.parseHtmlTitle(((WebAppSource.HostFile) this.$source).getFile()));
                            MutableState<String> mutableState5 = this.$webpageIconPath$delegate;
                            WebAppIconExtractor webAppIconExtractor2 = WebAppIconExtractor.INSTANCE;
                            String absolutePath2 = ((WebAppSource.HostFile) this.$source).getFile().getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                            WebAppIconExtractor.IconCandidate iconCandidateExtractFromHtml2 = webAppIconExtractor2.extractFromHtml(absolutePath2);
                            mutableState5.setValue(iconCandidateExtractFromHtml2 != null ? iconCandidateExtractFromHtml2.getLocalPath() : null);
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$source, this.$context, this.$shortcutId, this.$copiedFile$delegate, this.$parsedTitle$delegate, this.$webpageIconPath$delegate, this.$copyFailed$delegate, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
