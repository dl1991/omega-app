package com.mibot.core.teach;

import androidx.core.app.NotificationCompat;
import com.mibot.core.memory.SensitiveFilter;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ*\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nJ\"\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\nH\u0002J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0002¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/teach/TeachTrace;", "", "<init>", "()V", "reduce", "Lcom/mibot/core/teach/TeachSession;", "session", NotificationCompat.CATEGORY_EVENT, "Lcom/mibot/core/teach/TeachObservation;", "ownPackage", "", "remove", "id", "", "annotate", "Lcom/mibot/core/teach/TeachEdit;", "correction", "explanation", "build", "Lcom/mibot/core/teach/TeachStep;", "pkg", "merge", "", "last", HelperHandoff.KEY_NEXT, "atMs", "", "sameField", "a", "b", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachTrace {
    public static final TeachTrace INSTANCE = new TeachTrace();

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TeachEventKind.values().length];
            try {
                iArr[TeachEventKind.Click.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TeachEventKind.LongClick.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TeachEventKind.Text.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[TeachEventKind.Scroll.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[TeachEventKind.Window.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TeachKind.values().length];
            try {
                iArr2[TeachKind.Type.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[TeachKind.Window.ordinal()] = 2;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[TeachKind.Click.ordinal()] = 3;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[TeachKind.LongClick.ordinal()] = 4;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[TeachKind.Scroll.ordinal()] = 5;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private TeachTrace() {
    }

    public final TeachSession reduce(TeachSession session, TeachObservation event, String ownPackage) {
        String packageName;
        String it;
        TeachStep built;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(ownPackage, "ownPackage");
        if (session.getPhase().collects() && event.getDisplayId() == 0 && (packageName = event.getPackageName()) != null && (it = StringsKt.trim((CharSequence) packageName).toString()) != null) {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null) {
                String pkg = it;
                if (Intrinsics.areEqual(pkg, ownPackage) || (built = build(session, event, pkg)) == null) {
                    return session;
                }
                TeachStep last = (TeachStep) CollectionsKt.lastOrNull((List) session.getSteps());
                if (last == null || !merge(last, built, event.getAtMs())) {
                    return session.getSteps().size() >= 24 ? session.copy((119 & 1) != 0 ? session.id : null, (119 & 2) != 0 ? session.goal : null, (119 & 4) != 0 ? session.phase : null, (119 & 8) != 0 ? session.steps : null, (119 & 16) != 0 ? session.truncated : true, (119 & 32) != 0 ? session.draftId : null, (119 & 64) != 0 ? session.updatedAt : event.getAtMs()) : session.copy((119 & 1) != 0 ? session.id : null, (119 & 2) != 0 ? session.goal : null, (119 & 4) != 0 ? session.phase : null, (119 & 8) != 0 ? session.steps : CollectionsKt.plus((Collection<? extends TeachStep>) session.getSteps(), built), (119 & 16) != 0 ? session.truncated : false, (119 & 32) != 0 ? session.draftId : null, (119 & 64) != 0 ? session.updatedAt : event.getAtMs());
                }
                long atMs = event.getAtMs();
                String nodeName = last.getNodeName();
                if (nodeName == null) {
                    nodeName = built.getNodeName();
                }
                String str = nodeName;
                String viewId = last.getViewId();
                if (viewId == null) {
                    viewId = built.getViewId();
                }
                String str2 = viewId;
                String window = last.getWindow();
                if (window == null) {
                    window = built.getWindow();
                }
                TeachStep merged = last.copy((1023 & 1) != 0 ? last.id : 0, (1023 & 2) != 0 ? last.atMs : atMs, (1023 & 4) != 0 ? last.packageName : null, (1023 & 8) != 0 ? last.window : window, (1023 & 16) != 0 ? last.kind : null, (1023 & 32) != 0 ? last.nodeName : str, (1023 & 64) != 0 ? last.viewId : str2, (1023 & 128) != 0 ? last.insufficient : (last.getNodeName() == null && last.getViewId() == null) ? built.getInsufficient() : last.getInsufficient(), (1023 & 256) != 0 ? last.sensitiveOmitted : last.getSensitiveOmitted() || built.getSensitiveOmitted(), (1023 & 512) != 0 ? last.needsClarification : (last.getNodeName() == null && last.getViewId() == null) ? built.getNeedsClarification() : last.getNeedsClarification(), (1023 & 1024) != 0 ? last.correction : null, (1023 & 2048) != 0 ? last.explanation : null);
                return session.copy((119 & 1) != 0 ? session.id : null, (119 & 2) != 0 ? session.goal : null, (119 & 4) != 0 ? session.phase : null, (119 & 8) != 0 ? session.steps : CollectionsKt.plus((Collection<? extends TeachStep>) CollectionsKt.dropLast(session.getSteps(), 1), merged), (119 & 16) != 0 ? session.truncated : false, (119 & 32) != 0 ? session.draftId : null, (119 & 64) != 0 ? session.updatedAt : event.getAtMs());
            }
        }
        return session;
    }

    public final TeachSession remove(TeachSession session, int id) {
        Intrinsics.checkNotNullParameter(session, "session");
        Iterable $this$filterNot$iv = session.getSteps();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            TeachStep it = (TeachStep) element$iv$iv;
            if (!(it.getId() == id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return session.copy((119 & 1) != 0 ? session.id : null, (119 & 2) != 0 ? session.goal : null, (119 & 4) != 0 ? session.phase : null, (119 & 8) != 0 ? session.steps : (List) destination$iv$iv, (119 & 16) != 0 ? session.truncated : false, (119 & 32) != 0 ? session.draftId : null, (119 & 64) != 0 ? session.updatedAt : 0L);
    }

    public final TeachEdit annotate(TeachSession session, int id, String correction, String explanation) {
        Intrinsics.checkNotNullParameter(session, "session");
        TeachStep step = session.step(id);
        if (step == null) {
            return TeachEdit.Missing.INSTANCE;
        }
        Note nextCorrection = TeachKt.cleanNote(correction);
        Note nextExplanation = TeachKt.cleanNote(explanation);
        if ((nextCorrection instanceof Note.Secret) || (nextExplanation instanceof Note.Secret)) {
            return TeachEdit.Secret.INSTANCE;
        }
        Note.Ok ok = nextCorrection instanceof Note.Ok ? (Note.Ok) nextCorrection : null;
        String text = ok != null ? ok.getText() : null;
        Note.Ok ok2 = nextExplanation instanceof Note.Ok ? (Note.Ok) nextExplanation : null;
        TeachStep updated = step.copy((1023 & 1) != 0 ? step.id : 0, (1023 & 2) != 0 ? step.atMs : 0L, (1023 & 4) != 0 ? step.packageName : null, (1023 & 8) != 0 ? step.window : null, (1023 & 16) != 0 ? step.kind : null, (1023 & 32) != 0 ? step.nodeName : null, (1023 & 64) != 0 ? step.viewId : null, (1023 & 128) != 0 ? step.insufficient : false, (1023 & 256) != 0 ? step.sensitiveOmitted : false, (1023 & 512) != 0 ? step.needsClarification : false, (1023 & 1024) != 0 ? step.correction : text, (1023 & 2048) != 0 ? step.explanation : ok2 != null ? ok2.getText() : null);
        Iterable $this$map$iv = session.getSteps();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            TeachStep it = (TeachStep) item$iv$iv;
            if (it.getId() == id) {
                it = updated;
            }
            destination$iv$iv.add(it);
        }
        return new TeachEdit.Ok(session.copy((119 & 1) != 0 ? session.id : null, (119 & 2) != 0 ? session.goal : null, (119 & 4) != 0 ? session.phase : null, (119 & 8) != 0 ? session.steps : (List) destination$iv$iv, (119 & 16) != 0 ? session.truncated : false, (119 & 32) != 0 ? session.draftId : null, (119 & 64) != 0 ? session.updatedAt : 0L));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    private final TeachStep build(TeachSession session, TeachObservation event, String pkg) {
        TeachKind kind;
        String strKeep;
        boolean insufficient;
        switch (WhenMappings.$EnumSwitchMapping$0[event.getKind().ordinal()]) {
            case 1:
                kind = TeachKind.Click;
                break;
            case 2:
                kind = TeachKind.LongClick;
                break;
            case 3:
                kind = TeachKind.Type;
                break;
            case 4:
                kind = TeachKind.Scroll;
                break;
            case 5:
                kind = TeachKind.Window;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String it = event.getText();
        Integer numValueOf = null;
        if (it == null) {
            it = null;
        } else if (!(kind == TeachKind.Type && (event.getPassword() || SensitiveFilter.INSTANCE.hit(it) != null))) {
            it = null;
        }
        String typedSecret = it;
        String strKeep2 = TeachKt.keep(event.getTitle(), typedSecret);
        if (strKeep2 == null) {
            strKeep2 = TeachKt.keep(TeachKt.specificClass(event.getClassName()), typedSecret);
        }
        String window = strKeep2;
        switch (WhenMappings.$EnumSwitchMapping$1[kind.ordinal()]) {
            case 1:
                strKeep = TeachKt.keep(event.getDescription(), typedSecret == null ? event.getText() : typedSecret);
                break;
            case 2:
                strKeep = null;
                break;
            default:
                strKeep = TeachKt.keep(event.getDescription(), typedSecret);
                if (strKeep == null) {
                    strKeep = TeachKt.keep(event.getText(), typedSecret);
                }
                break;
        }
        String name = strKeep;
        String scrub = (kind == TeachKind.Type && typedSecret == null) ? event.getText() : typedSecret;
        String viewId = event.getViewId();
        String viewId2 = TeachKt.keep(viewId != null ? StringsKt.substringAfterLast$default(viewId, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null) : null, scrub);
        boolean sensitive = (!event.getPassword() && typedSecret == null && (event.getText() == null || kind == TeachKind.Type || SensitiveFilter.INSTANCE.hit(event.getText()) == null || name != null)) ? false : true;
        switch (WhenMappings.$EnumSwitchMapping$1[kind.ordinal()]) {
            case 1:
            case 3:
            case 4:
                insufficient = name == null && viewId2 == null;
                break;
            case 2:
                insufficient = window == null;
                break;
            case 5:
                insufficient = false;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        boolean clarify = insufficient;
        Iterator<T> it2 = session.getSteps().iterator();
        if (it2.hasNext()) {
            numValueOf = Integer.valueOf(((TeachStep) it2.next()).getId());
            while (it2.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((TeachStep) it2.next()).getId());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        }
        Integer num = numValueOf;
        return new TeachStep(1 + (num != null ? num.intValue() : 0), event.getAtMs(), pkg, window, kind, name, viewId2, insufficient, sensitive, clarify, (String) null, (String) null, 3072, (DefaultConstructorMarker) null);
    }

    private final boolean merge(TeachStep last, TeachStep next, long atMs) {
        if (last.getKind() != next.getKind() || !Intrinsics.areEqual(last.getPackageName(), next.getPackageName())) {
            return false;
        }
        long gap = atMs - last.getAtMs();
        switch (WhenMappings.$EnumSwitchMapping$1[last.getKind().ordinal()]) {
            case 1:
                return ((0L > gap ? 1 : (0L == gap ? 0 : -1)) <= 0 && (gap > 2001L ? 1 : (gap == 2001L ? 0 : -1)) < 0) && sameField(last, next);
            case 2:
                return ((0L > gap ? 1 : (0L == gap ? 0 : -1)) <= 0 && (gap > 801L ? 1 : (gap == 801L ? 0 : -1)) < 0) && Intrinsics.areEqual(last.getWindow(), next.getWindow());
            case 3:
            case 4:
                return ((0L > gap ? 1 : (0L == gap ? 0 : -1)) <= 0 && (gap > 401L ? 1 : (gap == 401L ? 0 : -1)) < 0) && sameField(last, next);
            case 5:
                return ((0L > gap ? 1 : (0L == gap ? 0 : -1)) <= 0 && (gap > 1001L ? 1 : (gap == 1001L ? 0 : -1)) < 0) && Intrinsics.areEqual(last.getWindow(), next.getWindow());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final boolean sameField(TeachStep a, TeachStep b) {
        return Intrinsics.areEqual(a.getViewId(), b.getViewId()) && Intrinsics.areEqual(a.getNodeName(), b.getNodeName());
    }
}
