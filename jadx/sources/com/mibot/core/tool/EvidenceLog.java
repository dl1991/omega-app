package com.mibot.core.tool;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObsForm;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.verify.EvidenceLedger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: EvidenceLog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020'J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0013J\u0010\u0010,\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0013H\u0002J\u000e\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020\u0013J:\u0010/\u001a\u00020*2\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u00010\u00132\b\u00103\u001a\u0004\u0018\u00010\u00132\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00068"}, d2 = {"Lcom/mibot/core/tool/EvidenceLog;", "", "clock", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "ledger", "Lcom/mibot/core/verify/EvidenceLedger;", "getLedger", "()Lcom/mibot/core/verify/EvidenceLedger;", "step", "", "getStep", "()I", "setStep", "(I)V", "recentReads", "Lkotlin/collections/ArrayDeque;", "", "getRecentReads", "()Lkotlin/collections/ArrayDeque;", "actionLog", "getActionLog", "userFacts", "getUserFacts", "appLabels", "", "getAppLabels", "()Ljava/util/Map;", "takeovers", "", "getTakeovers", "()Ljava/util/List;", "writtenPaths", "", "getWrittenPaths", "()Ljava/util/Set;", "observe", "Lcom/mibot/core/observation/Observation;", "o", "noteTyped", "", "text", "noteUserFact", "noteTakeover", "line", "logAction", "label", HintConstants.AUTOFILL_HINT_NAME, "target", "typed", "r", "Lcom/mibot/core/tool/ToolExecution;", "wide", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvidenceLog {
    private final ArrayDeque<String> actionLog;
    private final Map<String, String> appLabels;
    private final Function0<Long> clock;
    private final EvidenceLedger ledger;
    private final ArrayDeque<String> recentReads;
    private int step;
    private final List<String> takeovers;
    private final ArrayDeque<String> userFacts;
    private final Set<String> writtenPaths;

    /* JADX WARN: Multi-variable type inference failed */
    public EvidenceLog() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: com.mibot.core.tool.EvidenceLog$1, reason: invalid class name */
    /* JADX INFO: compiled from: EvidenceLog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public EvidenceLog(Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
        this.ledger = new EvidenceLedger(0, 1, null);
        this.recentReads = new ArrayDeque<>();
        this.actionLog = new ArrayDeque<>();
        this.userFacts = new ArrayDeque<>();
        this.appLabels = new LinkedHashMap();
        this.takeovers = new ArrayList();
        this.writtenPaths = new LinkedHashSet();
    }

    public /* synthetic */ EvidenceLog(AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final EvidenceLedger getLedger() {
        return this.ledger;
    }

    public final int getStep() {
        return this.step;
    }

    public final void setStep(int i) {
        this.step = i;
    }

    public final ArrayDeque<String> getRecentReads() {
        return this.recentReads;
    }

    public final ArrayDeque<String> getActionLog() {
        return this.actionLog;
    }

    public final ArrayDeque<String> getUserFacts() {
        return this.userFacts;
    }

    public final Map<String, String> getAppLabels() {
        return this.appLabels;
    }

    public final List<String> getTakeovers() {
        return this.takeovers;
    }

    public final Set<String> getWrittenPaths() {
        return this.writtenPaths;
    }

    public final Observation observe(Observation o) {
        Intrinsics.checkNotNullParameter(o, "o");
        if (o.getKind() == ObsKind.UserSaid) {
            noteUserFact(o.getText());
            return null;
        }
        if (o.getForm() == ObsForm.Interface) {
            this.recentReads.addLast(o.getText());
            while (this.recentReads.size() > 3) {
                this.recentReads.removeFirst();
            }
        }
        return this.ledger.add(o, this.step, this.clock.invoke().longValue());
    }

    public final void noteTyped(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.ledger.noteTyped(text);
    }

    private final void noteUserFact(String text) {
        String str;
        ArrayDeque<String> arrayDeque = this.userFacts;
        if (text.length() <= 4000) {
            str = text;
        } else {
            str = StringsKt.take(text, 3000) + "\n…(中间省略)…\n" + StringsKt.takeLast(text, 1000);
        }
        arrayDeque.addLast(str);
        while (this.userFacts.size() > 6) {
            this.userFacts.removeFirst();
        }
    }

    public final void noteTakeover(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        this.ledger.noteTakeover();
        this.takeovers.add(line);
        this.actionLog.addLast(line);
        while (this.actionLog.size() > 30) {
            this.actionLog.removeFirst();
        }
    }

    public final void logAction(String label, String name, String target, String typed, ToolExecution r, boolean wide) {
        String effect;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(r, "r");
        String strTake = null;
        if (Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            effect = Intrinsics.areEqual((Object) r.getChanged(), (Object) false) ? "画面没变化" : "生效";
        } else {
            Object obj = r.getContent().get("error");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null || (effect = jsonPrimitive.getContent()) == null) {
                Object obj2 = r.getContent().get("exitCode");
                JsonPrimitive it = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                effect = it != null ? "退出码 " + it.getContent() : "失败";
            }
        }
        String[] strArr = new String[2];
        if (target != null) {
            strTake = StringsKt.take(target, wide ? 120 : 40);
        }
        strArr[0] = strTake;
        strArr[1] = typed;
        String what = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null);
        this.actionLog.addLast(label + StringUtils.SPACE + name + "(" + what + ") " + effect);
        while (this.actionLog.size() > 30) {
            this.actionLog.removeFirst();
        }
    }
}
