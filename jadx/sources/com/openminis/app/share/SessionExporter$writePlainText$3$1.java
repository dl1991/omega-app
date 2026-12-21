package com.openminis.app.share;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.oauth.OpenRouterAuth;
import com.openminis.app.data.db.MessageEntity;
import java.io.IOException;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: SessionExporter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "row", "Lcom/openminis/app/data/db/MessageEntity;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.share.SessionExporter$writePlainText$3$1", f = "SessionExporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SessionExporter$writePlainText$3$1 extends SuspendLambda implements Function2<MessageEntity, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.IntRef $done;
    final /* synthetic */ Function2<Integer, Integer, Unit> $onProgress;
    final /* synthetic */ Writer $out;
    final /* synthetic */ Ref.IntRef $sinceProgress;
    final /* synthetic */ Ref.ObjectRef<SessionExporter.Summary> $summary;
    final /* synthetic */ SimpleDateFormat $timeFmt;
    final /* synthetic */ int $total;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SessionExporter$writePlainText$3$1(Ref.IntRef intRef, Ref.ObjectRef<SessionExporter.Summary> objectRef, Writer writer, SimpleDateFormat simpleDateFormat, Ref.IntRef intRef2, Function2<? super Integer, ? super Integer, Unit> function2, int i, Continuation<? super SessionExporter$writePlainText$3$1> continuation) {
        super(2, continuation);
        this.$done = intRef;
        this.$summary = objectRef;
        this.$out = writer;
        this.$timeFmt = simpleDateFormat;
        this.$sinceProgress = intRef2;
        this.$onProgress = function2;
        this.$total = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SessionExporter$writePlainText$3$1 sessionExporter$writePlainText$3$1 = new SessionExporter$writePlainText$3$1(this.$done, this.$summary, this.$out, this.$timeFmt, this.$sinceProgress, this.$onProgress, this.$total, continuation);
        sessionExporter$writePlainText$3$1.L$0 = obj;
        return sessionExporter$writePlainText$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MessageEntity messageEntity, Continuation<? super Unit> continuation) {
        return ((SessionExporter$writePlainText$3$1) create(messageEntity, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x012b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0135  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r4v13, types: [T, com.openminis.app.share.SessionExporter$Summary] */
    /* JADX WARN: Type inference failed for: r7v5, types: [T, com.openminis.app.share.SessionExporter$Summary] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        String it;
        String it2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                MessageEntity row = (MessageEntity) this.L$0;
                this.$done.element++;
                List parts = SessionExporter.INSTANCE.parseParts(row.getPartsJson());
                if (SessionExporter.INSTANCE.isToolResultOnly(parts)) {
                    return Unit.INSTANCE;
                }
                List lines = new ArrayList();
                Iterator it3 = parts.iterator();
                while (true) {
                    boolean z = false;
                    if (!it3.hasNext()) {
                        String body = CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (body.length() > 0) {
                            String role = Intrinsics.areEqual(row.getRole(), "user") ? "User" : OpenRouterAuth.KEY_LABEL;
                            this.$out.write("\n[" + role + "] " + this.$timeFmt.format(new Date(row.getCreatedAt())) + StringUtils.LF + body + "\n---\n");
                            this.$summary.element = SessionExporter.INSTANCE.countMessage(this.$summary.element, row.getCreatedAt());
                        }
                        this.$sinceProgress.element++;
                        if (this.$sinceProgress.element >= 50) {
                            this.$sinceProgress.element = 0;
                            this.$out.flush();
                            this.$onProgress.invoke(Boxing.boxInt(this.$done.element), Boxing.boxInt(Math.max(this.$total, this.$done.element)));
                        }
                        return Unit.INSTANCE;
                    }
                    JSONObject p = (JSONObject) it3.next();
                    JSONObject v = p.optJSONObject("value");
                    String strOptString = p.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                    if (strOptString != null) {
                        String str = "";
                        switch (strOptString.hashCode()) {
                            case -1140106033:
                                if (strOptString.equals("toolUse")) {
                                    if (v == null || (it2 = v.optString("description")) == null) {
                                        it = v != null ? v.optString(HintConstants.AUTOFILL_HINT_NAME) : null;
                                        if (it != null) {
                                            str = it;
                                        }
                                    } else {
                                        if (!(it2.length() > 0)) {
                                            it2 = null;
                                        }
                                        if (it2 == null) {
                                            if (v != null) {
                                            }
                                            if (it != null) {
                                                str = it;
                                            }
                                        } else {
                                            str = it2;
                                        }
                                    }
                                    lines.add("[Tool: " + str + "]");
                                }
                                break;
                            case -900786673:
                                if (strOptString.equals("mediaRef")) {
                                    lines.add("[Attachment]");
                                    Ref.ObjectRef<SessionExporter.Summary> objectRef = this.$summary;
                                    SessionExporter sessionExporter = SessionExporter.INSTANCE;
                                    SessionExporter.Summary summary = this.$summary.element;
                                    it = v != null ? v.optString("mimeType") : null;
                                    objectRef.element = sessionExporter.countMedia(summary, it != null ? it : "");
                                }
                                break;
                            case -395736107:
                                if (strOptString.equals("toolResult")) {
                                    if (v != null && !v.optBoolean("success", true)) {
                                        z = true;
                                    }
                                    lines.add("[Result: " + (!z ? "ok" : "failed") + "]");
                                }
                                break;
                            case 3556653:
                                if (strOptString.equals("text")) {
                                    String it4 = p.optString("value");
                                    Intrinsics.checkNotNull(it4);
                                    it = it4.length() > 0 ? it4 : null;
                                    if (it != null) {
                                        Boxing.boxBoolean(lines.add(it));
                                    }
                                }
                                break;
                        }
                    }
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
