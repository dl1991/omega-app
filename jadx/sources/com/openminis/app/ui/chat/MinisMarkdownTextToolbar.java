package com.openminis.app.ui.chat;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.SystemClock;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.core.app.NotificationCompat;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MinisMarkdownTextToolbar.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001NB\u00ad\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010%\u001a\u00020\tH\u0000¢\u0006\u0002\b&JP\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020-2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u0016J\b\u00102\u001a\u00020\tH\u0016J\r\u00103\u001a\u00020\tH\u0000¢\u0006\u0002\b4J\r\u00105\u001a\u00020\tH\u0000¢\u0006\u0002\b6J\r\u0010;\u001a\u00020\tH\u0000¢\u0006\u0002\b<J\r\u0010=\u001a\u00020\tH\u0000¢\u0006\u0002\b>J\u001c\u0010A\u001a\u00020\t2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0002J\b\u0010C\u001a\u00020DH\u0002J\r\u0010E\u001a\u00020\tH\u0000¢\u0006\u0002\bFJ\r\u0010G\u001a\u00020\tH\u0000¢\u0006\u0002\bHJ\r\u0010I\u001a\u00020\tH\u0000¢\u0006\u0002\bJJ\u0010\u0010K\u001a\u00020\t2\u0006\u0010L\u001a\u00020MH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0011\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00188@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0014\u0010'\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u00107\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\"R\u0014\u00109\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\"R\u0014\u0010?\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\"¨\u0006O"}, d2 = {"Lcom/openminis/app/ui/chat/MinisMarkdownTextToolbar;", "Landroidx/compose/ui/platform/TextToolbar;", "context", "Landroid/content/Context;", "registry", "Lcom/openminis/app/ui/chat/MessageBoundsRegistry;", "onAddToInput", "Lkotlin/Function1;", "", "", "onReadAloud", "onReadFromStart", "isStreamingNow", "Lkotlin/Function0;", "", "selectionController", "Lcom/openminis/app/ui/chat/SelectionController;", "onShareChat", "onSearchInChat", "<init>", "(Landroid/content/Context;Lcom/openminis/app/ui/chat/MessageBoundsRegistry;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/openminis/app/ui/chat/SelectionController;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getSelectionController$app_githubDebug", "()Lcom/openminis/app/ui/chat/SelectionController;", "<set-?>", "Lcom/openminis/app/ui/chat/MinisMarkdownTextToolbar$ToolbarState;", "state", "getState$app_githubDebug", "()Lcom/openminis/app/ui/chat/MinisMarkdownTextToolbar$ToolbarState;", "setState", "(Lcom/openminis/app/ui/chat/MinisMarkdownTextToolbar$ToolbarState;)V", "state$delegate", "Landroidx/compose/runtime/MutableState;", "canAddToInput", "getCanAddToInput$app_githubDebug", "()Z", "canShareChat", "getCanShareChat$app_githubDebug", "shareChat", "shareChat$app_githubDebug", NotificationCompat.CATEGORY_STATUS, "Landroidx/compose/ui/platform/TextToolbarStatus;", "getStatus", "()Landroidx/compose/ui/platform/TextToolbarStatus;", "showMenu", "rect", "Landroidx/compose/ui/geometry/Rect;", "onCopyRequested", "onPasteRequested", "onCutRequested", "onSelectAllRequested", "hide", "addSelectionToInput", "addSelectionToInput$app_githubDebug", "readAloudSelection", "readAloudSelection$app_githubDebug", "canReadAloud", "getCanReadAloud$app_githubDebug", "canSearchInChat", "getCanSearchInChat$app_githubDebug", "searchSelectionInChat", "searchSelectionInChat$app_githubDebug", "readFromStart", "readFromStart$app_githubDebug", "canReadFromStart", "getCanReadFromStart$app_githubDebug", "withSelection", "sink", "clipboard", "Landroid/content/ClipboardManager;", "copyMarkdown", "copyMarkdown$app_githubDebug", "copyRichText", "copyRichText$app_githubDebug", "copyPlainText", "copyPlainText$app_githubDebug", "toast", "resId", "", "ToolbarState", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisMarkdownTextToolbar implements TextToolbar {
    public static final int $stable = 8;
    private final Context context;
    private final Function0<Boolean> isStreamingNow;
    private final Function1<String, Unit> onAddToInput;
    private final Function1<String, Unit> onReadAloud;
    private final Function1<String, Unit> onReadFromStart;
    private final Function1<String, Unit> onSearchInChat;
    private final Function1<String, Unit> onShareChat;
    private final MessageBoundsRegistry registry;
    private final SelectionController selectionController;

    /* JADX INFO: renamed from: state$delegate, reason: from kotlin metadata */
    private final MutableState state;

    /* JADX WARN: Multi-variable type inference failed */
    public MinisMarkdownTextToolbar(Context context, MessageBoundsRegistry registry, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function1<? super String, Unit> function3, Function0<Boolean> isStreamingNow, SelectionController selectionController, Function1<? super String, Unit> function4, Function1<? super String, Unit> function5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(isStreamingNow, "isStreamingNow");
        this.context = context;
        this.registry = registry;
        this.onAddToInput = function1;
        this.onReadAloud = function2;
        this.onReadFromStart = function3;
        this.isStreamingNow = isStreamingNow;
        this.selectionController = selectionController;
        this.onShareChat = function4;
        this.onSearchInChat = function5;
        this.state = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new ToolbarState(false, null, null, null, 0L, 31, null), null, 2, null);
    }

    public /* synthetic */ MinisMarkdownTextToolbar(Context context, MessageBoundsRegistry messageBoundsRegistry, Function1 function1, Function1 function2, Function1 function3, Function0 function0, SelectionController selectionController, Function1 function4, Function1 function5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, messageBoundsRegistry, (i & 4) != 0 ? null : function1, (i & 8) != 0 ? null : function2, (i & 16) != 0 ? null : function3, (i & 32) != 0 ? new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbar$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(MinisMarkdownTextToolbar._init_$lambda$0());
            }
        } : function0, (i & 64) != 0 ? null : selectionController, (i & 128) != 0 ? null : function4, (i & 256) != 0 ? null : function5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    /* JADX INFO: renamed from: getSelectionController$app_githubDebug, reason: from getter */
    public final SelectionController getSelectionController() {
        return this.selectionController;
    }

    private final void setState(ToolbarState toolbarState) {
        MutableState $this$setValue$iv = this.state;
        $this$setValue$iv.setValue(toolbarState);
    }

    public final ToolbarState getState$app_githubDebug() {
        State $this$getValue$iv = this.state;
        return (ToolbarState) $this$getValue$iv.getValue();
    }

    public final boolean getCanAddToInput$app_githubDebug() {
        return this.onAddToInput != null;
    }

    public final boolean getCanShareChat$app_githubDebug() {
        return this.onShareChat != null;
    }

    public final void shareChat$app_githubDebug() {
        String messageId;
        MutableState<TextSelection> selection;
        TextSelection value;
        TextPosition start;
        TextShardId shard;
        Function1<String, Unit> function1 = this.onShareChat;
        if (function1 == null) {
            return;
        }
        SelectionController selectionController = this.selectionController;
        if (selectionController == null || (messageId = selectionController.singleMessageId()) == null) {
            SelectionController selectionController2 = this.selectionController;
            messageId = (selectionController2 == null || (selection = selectionController2.getSelection()) == null || (value = selection.getValue()) == null || (start = value.getStart()) == null || (shard = start.getShard()) == null) ? null : shard.getMessageId();
        }
        function1.invoke(messageId);
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public TextToolbarStatus getStatus() {
        return getState$app_githubDebug().getVisible() ? TextToolbarStatus.Shown : TextToolbarStatus.Hidden;
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public void showMenu(Rect rect, Function0<Unit> onCopyRequested, Function0<Unit> onPasteRequested, Function0<Unit> onCutRequested, Function0<Unit> onSelectAllRequested) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        setState(new ToolbarState(true, rect, onCopyRequested, this.registry.markdownAt(rect), SystemClock.uptimeMillis()));
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public void hide() {
        setState(ToolbarState.copy$default(getState$app_githubDebug(), false, null, null, null, 0L, 30, null));
    }

    public final void addSelectionToInput$app_githubDebug() {
        Function1<String, Unit> function1 = this.onAddToInput;
        if (function1 == null) {
            return;
        }
        withSelection(function1);
    }

    public final void readAloudSelection$app_githubDebug() {
        Function1<String, Unit> function1 = this.onReadAloud;
        if (function1 == null) {
            return;
        }
        withSelection(function1);
    }

    public final boolean getCanReadAloud$app_githubDebug() {
        return this.onReadAloud != null;
    }

    public final boolean getCanSearchInChat$app_githubDebug() {
        return this.onSearchInChat != null;
    }

    public final void searchSelectionInChat$app_githubDebug() {
        Function1<String, Unit> function1 = this.onSearchInChat;
        if (function1 == null) {
            return;
        }
        withSelection(function1);
    }

    public final void readFromStart$app_githubDebug() {
        String source;
        Function1<String, Unit> function1 = this.onReadFromStart;
        if (function1 != null && (source = getState$app_githubDebug().getOriginatingMarkdown()) != null && !StringsKt.isBlank(source)) {
            function1.invoke(source);
        }
    }

    public final boolean getCanReadFromStart$app_githubDebug() {
        return (this.onReadFromStart == null || getState$app_githubDebug().getOriginatingMarkdown() == null || this.isStreamingNow.invoke().booleanValue()) ? false : true;
    }

    private final void withSelection(Function1<? super String, Unit> sink) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        ClipData.Item itemAt;
        CharSequence charSequenceCoerceToText;
        Function0<Unit> onCopyRequested = getState$app_githubDebug().getOnCopyRequested();
        if (onCopyRequested == null) {
            return;
        }
        ClipboardManager cm = clipboard();
        try {
            Result.Companion companion = Result.INSTANCE;
            MinisMarkdownTextToolbar minisMarkdownTextToolbar = this;
            objM13175constructorimpl = Result.m13175constructorimpl(cm.getPrimaryClip());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        ClipData original = (ClipData) objM13175constructorimpl;
        try {
            onCopyRequested.invoke();
            try {
                Result.Companion companion3 = Result.INSTANCE;
                MinisMarkdownTextToolbar $this$withSelection_u24lambda_u242 = this;
                ClipData primaryClip = cm.getPrimaryClip();
                objM13175constructorimpl2 = Result.m13175constructorimpl((primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null || (charSequenceCoerceToText = itemAt.coerceToText($this$withSelection_u24lambda_u242.context)) == null) ? null : charSequenceCoerceToText.toString());
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = null;
            }
            String str = (String) objM13175constructorimpl2;
            String selection = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
            if (selection == null) {
                selection = "";
            }
            if (selection.length() > 0) {
                sink.invoke(selection);
            }
            if (original != null) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    MinisMarkdownTextToolbar minisMarkdownTextToolbar2 = this;
                    cm.setPrimaryClip(original);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
            }
        } catch (Throwable th4) {
            if (original != null) {
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    cm.setPrimaryClip(original);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    Result.Companion companion8 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th5));
                }
            }
            throw th4;
        }
    }

    private final ClipboardManager clipboard() {
        Object systemService = this.context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        return (ClipboardManager) systemService;
    }

    public final void copyMarkdown$app_githubDebug() {
        String md = getState$app_githubDebug().getOriginatingMarkdown();
        if (md == null) {
            return;
        }
        MarkdownClipboard.copyMarkdown$default(MarkdownClipboard.INSTANCE, this.context, md, null, 4, null);
        toast(R.string.selection_copied_as_markdown_toast);
    }

    public final void copyRichText$app_githubDebug() {
        String md = getState$app_githubDebug().getOriginatingMarkdown();
        if (md == null) {
            return;
        }
        MarkdownClipboard.copyRichText$default(MarkdownClipboard.INSTANCE, this.context, md, null, 4, null);
        toast(R.string.selection_copied_as_rich_text_toast);
    }

    public final void copyPlainText$app_githubDebug() {
        String md = getState$app_githubDebug().getOriginatingMarkdown();
        if (md == null) {
            return;
        }
        MarkdownClipboard.copyPlain$default(MarkdownClipboard.INSTANCE, this.context, md, null, 4, null);
        toast(R.string.selection_copied_as_plain_text_toast);
    }

    private final void toast(int resId) {
        Toast.makeText(this.context, this.context.getString(resId), 0).show();
    }

    /* JADX INFO: compiled from: MinisMarkdownTextToolbar.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\fHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/openminis/app/ui/chat/MinisMarkdownTextToolbar$ToolbarState;", "", "visible", "", "rect", "Landroidx/compose/ui/geometry/Rect;", "onCopyRequested", "Lkotlin/Function0;", "", "originatingMarkdown", "", "lastShownAtMs", "", "<init>", "(ZLandroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function0;Ljava/lang/String;J)V", "getVisible", "()Z", "getRect", "()Landroidx/compose/ui/geometry/Rect;", "getOnCopyRequested", "()Lkotlin/jvm/functions/Function0;", "getOriginatingMarkdown", "()Ljava/lang/String;", "getLastShownAtMs", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ToolbarState {
        public static final int $stable = 0;
        private final long lastShownAtMs;
        private final Function0<Unit> onCopyRequested;
        private final String originatingMarkdown;
        private final Rect rect;
        private final boolean visible;

        public ToolbarState() {
            this(false, null, null, null, 0L, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ToolbarState copy$default(ToolbarState toolbarState, boolean z, Rect rect, Function0 function0, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                z = toolbarState.visible;
            }
            if ((i & 2) != 0) {
                rect = toolbarState.rect;
            }
            Rect rect2 = rect;
            if ((i & 4) != 0) {
                function0 = toolbarState.onCopyRequested;
            }
            Function0 function1 = function0;
            if ((i & 8) != 0) {
                str = toolbarState.originatingMarkdown;
            }
            String str2 = str;
            if ((i & 16) != 0) {
                j = toolbarState.lastShownAtMs;
            }
            return toolbarState.copy(z, rect2, function1, str2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getVisible() {
            return this.visible;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Rect getRect() {
            return this.rect;
        }

        public final Function0<Unit> component3() {
            return this.onCopyRequested;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOriginatingMarkdown() {
            return this.originatingMarkdown;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getLastShownAtMs() {
            return this.lastShownAtMs;
        }

        public final ToolbarState copy(boolean visible, Rect rect, Function0<Unit> onCopyRequested, String originatingMarkdown, long lastShownAtMs) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            return new ToolbarState(visible, rect, onCopyRequested, originatingMarkdown, lastShownAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolbarState)) {
                return false;
            }
            ToolbarState toolbarState = (ToolbarState) other;
            return this.visible == toolbarState.visible && Intrinsics.areEqual(this.rect, toolbarState.rect) && Intrinsics.areEqual(this.onCopyRequested, toolbarState.onCopyRequested) && Intrinsics.areEqual(this.originatingMarkdown, toolbarState.originatingMarkdown) && this.lastShownAtMs == toolbarState.lastShownAtMs;
        }

        public int hashCode() {
            return (((((((Boolean.hashCode(this.visible) * 31) + this.rect.hashCode()) * 31) + (this.onCopyRequested == null ? 0 : this.onCopyRequested.hashCode())) * 31) + (this.originatingMarkdown != null ? this.originatingMarkdown.hashCode() : 0)) * 31) + Long.hashCode(this.lastShownAtMs);
        }

        public String toString() {
            return "ToolbarState(visible=" + this.visible + ", rect=" + this.rect + ", onCopyRequested=" + this.onCopyRequested + ", originatingMarkdown=" + this.originatingMarkdown + ", lastShownAtMs=" + this.lastShownAtMs + ")";
        }

        public ToolbarState(boolean visible, Rect rect, Function0<Unit> function0, String originatingMarkdown, long lastShownAtMs) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            this.visible = visible;
            this.rect = rect;
            this.onCopyRequested = function0;
            this.originatingMarkdown = originatingMarkdown;
            this.lastShownAtMs = lastShownAtMs;
        }

        public /* synthetic */ ToolbarState(boolean z, Rect rect, Function0 function0, String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? Rect.INSTANCE.getZero() : rect, (i & 4) != 0 ? null : function0, (i & 8) == 0 ? str : null, (i & 16) != 0 ? 0L : j);
        }

        public final boolean getVisible() {
            return this.visible;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final Function0<Unit> getOnCopyRequested() {
            return this.onCopyRequested;
        }

        public final String getOriginatingMarkdown() {
            return this.originatingMarkdown;
        }

        public final long getLastShownAtMs() {
            return this.lastShownAtMs;
        }
    }
}
