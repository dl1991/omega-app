package com.mibot.core.uistate;

import com.mibot.core.capability.CapabilityKey;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.UntilOutcome;
import com.mibot.core.vision.LocateRegistry;
import com.mibot.core.vision.Locator;
import com.openminis.app.ui.navigation.Routes;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenContext.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\f\u00107\u001a\u000208*\u00020\u0006H\u0000\u001a\u0014\u00109\u001a\u00020:*\u00020\u00062\u0006\u0010;\u001a\u00020<H\u0000\u001a\u0010\u0010=\u001a\u00020\r2\u0006\u0010>\u001a\u00020?H\u0000\u001aZ\u0010@\u001a\u00020:*\u00020\u00062\u0014\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010B20\u0010C\u001a,\b\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010B\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0E\u0012\u0006\u0012\u0004\u0018\u00010F0DH\u0080@¢\u0006\u0002\u0010G\u001a\u0012\u0010H\u001a\u00020!*\u00020\u0006H\u0080@¢\u0006\u0002\u0010I\u001a\u0014\u0010J\u001a\u00020\r*\u00020\u00062\u0006\u0010K\u001a\u00020\rH\u0000\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0002*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0018\u0010\u0005\u001a\u00020\u0002*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\n\"$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0011\u001a\u00020\u0012*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0018\u0010\u0015\u001a\u00020\u000e*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u0018\u001a\u00020\u0019*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0018\u0010\u001c\u001a\u00020\u001d*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001a\u0010 \u001a\u0004\u0018\u00010!*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u0018\u0010$\u001a\u00020%*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\"$\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*0)*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0010\"(\u0010.\u001a\u00020-*\u00020\u00062\u0006\u0010,\u001a\u00020-8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102\"\u001a\u00103\u001a\u0004\u0018\u000104*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006L"}, d2 = {"INTERFACES", "Lcom/mibot/core/capability/CapabilityKey;", "Lcom/mibot/core/uistate/Interfaces;", "getINTERFACES", "()Lcom/mibot/core/capability/CapabilityKey;", "interfaces", "Lcom/mibot/core/tool/ToolContext;", "getInterfaces", "(Lcom/mibot/core/tool/ToolContext;)Lcom/mibot/core/uistate/Interfaces;", "Lcom/mibot/core/tool/ToolDispatcher;", "(Lcom/mibot/core/tool/ToolDispatcher;)Lcom/mibot/core/uistate/Interfaces;", Routes.SESSION_LIST, "", "", "Lcom/mibot/core/uistate/ScreenSession;", "getSessions", "(Lcom/mibot/core/tool/ToolContext;)Ljava/util/Map;", "focus", "Lcom/mibot/core/uistate/SurfaceFocus;", "getFocus", "(Lcom/mibot/core/tool/ToolContext;)Lcom/mibot/core/uistate/SurfaceFocus;", "session", "getSession", "(Lcom/mibot/core/tool/ToolContext;)Lcom/mibot/core/uistate/ScreenSession;", "screen", "Lcom/mibot/core/uistate/ScreenPort;", "getScreen", "(Lcom/mibot/core/tool/ToolContext;)Lcom/mibot/core/uistate/ScreenPort;", "surface", "Lcom/mibot/core/uistate/Surface;", "getSurface", "(Lcom/mibot/core/tool/ToolContext;)Lcom/mibot/core/uistate/Surface;", "lastSnapshot", "Lcom/mibot/core/uistate/ScreenSnapshot;", "getLastSnapshot", "(Lcom/mibot/core/tool/ToolContext;)Lcom/mibot/core/uistate/ScreenSnapshot;", "located", "Lcom/mibot/core/vision/LocateRegistry;", "getLocated", "(Lcom/mibot/core/tool/ToolContext;)Lcom/mibot/core/vision/LocateRegistry;", "locatedInfo", "", "Lcom/mibot/core/uistate/Located;", "getLocatedInfo", "v", "", "described", "getDescribed", "(Lcom/mibot/core/tool/ToolContext;)Z", "setDescribed", "(Lcom/mibot/core/tool/ToolContext;Z)V", "locator", "Lcom/mibot/core/vision/Locator;", "getLocator", "(Lcom/mibot/core/tool/ToolContext;)Lcom/mibot/core/vision/Locator;", "clearLocated", "", "action", "Lcom/mibot/core/tool/ToolExecution;", "r", "Lcom/mibot/core/uistate/ActionResult;", "openedHint", "o", "Lcom/mibot/core/uistate/OpenedElsewhere;", "withPortRef", "ref", "Lkotlin/Pair;", "act", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/mibot/core/tool/ToolContext;Lkotlin/Pair;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastOrSnapshot", "(Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmTarget", KnowledgeIndex.APP, ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScreenContextKt {
    private static final CapabilityKey<Interfaces> INTERFACES = new CapabilityKey<>("interfaces");

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenContextKt$withPortRef$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenContext.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenContextKt", f = "ScreenContext.kt", i = {1}, l = {133, 138}, m = "withPortRef", n = {"r"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenContextKt.withPortRef(null, null, null, this);
        }
    }

    public static final CapabilityKey<Interfaces> getINTERFACES() {
        return INTERFACES;
    }

    public static final Interfaces getInterfaces(ToolContext $this$interfaces) {
        Intrinsics.checkNotNullParameter($this$interfaces, "<this>");
        Interfaces interfaces = (Interfaces) $this$interfaces.get(INTERFACES);
        if (interfaces != null) {
            return interfaces;
        }
        throw new IllegalStateException("interfaces not attached".toString());
    }

    public static final Interfaces getInterfaces(ToolDispatcher $this$interfaces) {
        Intrinsics.checkNotNullParameter($this$interfaces, "<this>");
        return getInterfaces($this$interfaces.getCtx());
    }

    public static final Map<String, ScreenSession> getSessions(ToolContext $this$sessions) {
        Intrinsics.checkNotNullParameter($this$sessions, "<this>");
        return getInterfaces($this$sessions).getSessions();
    }

    public static final SurfaceFocus getFocus(ToolContext $this$focus) {
        Intrinsics.checkNotNullParameter($this$focus, "<this>");
        return getInterfaces($this$focus).getFocus();
    }

    public static final ScreenSession getSession(ToolContext $this$session) {
        Intrinsics.checkNotNullParameter($this$session, "<this>");
        return (ScreenSession) MapsKt.getValue(getSessions($this$session), getFocus($this$session).getCurrent().getId());
    }

    public static final ScreenPort getScreen(ToolContext $this$screen) {
        Intrinsics.checkNotNullParameter($this$screen, "<this>");
        return getSession($this$screen).getScreen();
    }

    public static final Surface getSurface(ToolContext $this$surface) {
        Intrinsics.checkNotNullParameter($this$surface, "<this>");
        return getFocus($this$surface).getCurrent();
    }

    public static final ScreenSnapshot getLastSnapshot(ToolContext $this$lastSnapshot) {
        Intrinsics.checkNotNullParameter($this$lastSnapshot, "<this>");
        return getSession($this$lastSnapshot).getLastSnapshot();
    }

    public static final LocateRegistry getLocated(ToolContext $this$located) {
        Intrinsics.checkNotNullParameter($this$located, "<this>");
        return getSession($this$located).getLocated();
    }

    public static final Map<String, Located> getLocatedInfo(ToolContext $this$locatedInfo) {
        Intrinsics.checkNotNullParameter($this$locatedInfo, "<this>");
        return getSession($this$locatedInfo).getLocatedInfo();
    }

    public static final boolean getDescribed(ToolContext $this$described) {
        Intrinsics.checkNotNullParameter($this$described, "<this>");
        return getSession($this$described).getDescribed();
    }

    public static final void setDescribed(ToolContext $this$described, boolean v) {
        Intrinsics.checkNotNullParameter($this$described, "<this>");
        getSession($this$described).setDescribed(v);
    }

    public static final Locator getLocator(ToolContext $this$locator) {
        Intrinsics.checkNotNullParameter($this$locator, "<this>");
        return getSession($this$locator).getLocator();
    }

    public static final void clearLocated(ToolContext $this$clearLocated) {
        Intrinsics.checkNotNullParameter($this$clearLocated, "<this>");
        getSession($this$clearLocated).clearLocated();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0118  */
    /* JADX WARN: Code duplicated, block: B:75:0x015c  */
    public static final ToolExecution action(ToolContext $this$action, final ActionResult r) {
        String it;
        String it2;
        String str;
        String it3;
        String it4;
        Integer profileUser;
        Intrinsics.checkNotNullParameter($this$action, "<this>");
        Intrinsics.checkNotNullParameter(r, "r");
        String str2 = null;
        if (!(r instanceof ActionResult.Ok)) {
            if (!(r instanceof ActionResult.Failed)) {
                throw new NoWhenBranchMatchedException();
            }
            if (Intrinsics.areEqual(((ActionResult.Failed) r).getReason(), "ref_expired")) {
                return ToolResultsKt.refExpired(Feedback.INSTANCE.get("ref_expired"), "element_lost");
            }
            String code = ((ActionResult.Failed) r).getReason();
            if (!new Regex("^[a-z][a-z0-9_]*$").matches(code)) {
                code = null;
            }
            if (code == null) {
                code = "action_failed";
            }
            String str3 = ToolResultsKt.getFAILURE_MESSAGES().get(code);
            if (str3 == null) {
                str3 = Feedback.INSTANCE.format("action_failed", TuplesKt.to(HelperHandoff.KEY_REASON, ((ActionResult.Failed) r).getReason()));
            }
            String message = str3;
            String it5 = ((ActionResult.Failed) r).getHint();
            if (it5 == null || (it = message + StringUtils.SPACE + it5) == null) {
                it = message;
            }
            return ToolResultsKt.fail$default(code, it, false, 4, null);
        }
        if (((ActionResult.Ok) r).getAppSwitched() != null && !((ActionResult.Ok) r).getSwitchedByTarget()) {
            $this$action.setRefusedPay(null);
        }
        String[] strArr = new String[9];
        String hint_tap_unchanged = ToolResultsKt.getHINT_TAP_UNCHANGED();
        if (!(Intrinsics.areEqual((Object) ((ActionResult.Ok) r).getChanged(), (Object) false) && !$this$action.getReportsEffect() && ((ActionResult.Ok) r).getOpened() == null)) {
            hint_tap_unchanged = null;
        }
        strArr[0] = hint_tap_unchanged;
        String it6 = ((ActionResult.Ok) r).getAppSwitched();
        if (it6 == null) {
            it2 = null;
        } else {
            if (!(((ActionResult.Ok) r).getOpened() == null)) {
                it6 = null;
            }
            if (it6 != null) {
                it2 = ToolResultsKt.switchHint(it6, ((ActionResult.Ok) r).getSwitchedByTarget());
            } else {
                it2 = null;
            }
        }
        strArr[1] = it2;
        String hint_not_settled = ToolResultsKt.getHINT_NOT_SETTLED();
        if (!Intrinsics.areEqual((Object) ((ActionResult.Ok) r).getSettled(), (Object) false)) {
            hint_not_settled = null;
        }
        strArr[2] = hint_not_settled;
        String it7 = ((ActionResult.Ok) r).getCoveredBy();
        strArr[3] = it7 != null ? Feedback.INSTANCE.format("covered_by", TuplesKt.to("pkg", it7)) : null;
        OpenedElsewhere it8 = ((ActionResult.Ok) r).getOpened();
        strArr[4] = it8 != null ? openedHint(it8) : null;
        LaunchChoice it9 = ((ActionResult.Ok) r).getChooser();
        if (it9 == null) {
            str = null;
        } else {
            OpenedElsewhere opened = ((ActionResult.Ok) r).getOpened();
            if (opened != null && opened.getPicker()) {
                it9 = null;
            }
            if (it9 != null) {
                str = Feedback.INSTANCE.format("launch.chooser", TuplesKt.to("pkg", it9.getPackageName()));
            } else {
                str = null;
            }
        }
        strArr[5] = str;
        OpenedElsewhere opened2 = ((ActionResult.Ok) r).getOpened();
        if (opened2 == null || (it3 = opened2.getInProfile()) == null) {
            it3 = ((ActionResult.Ok) r).getInProfile();
        }
        if (it3 == null) {
            it4 = null;
        } else {
            if (!(Intrinsics.areEqual(it3, "other") && ((ActionResult.Ok) r).getRequestedUser() == null)) {
                it3 = null;
            }
            if (it3 != null) {
                it4 = Feedback.INSTANCE.get("profile.other");
            } else {
                it4 = null;
            }
        }
        strArr[6] = it4;
        Integer requestedUser = ((ActionResult.Ok) r).getRequestedUser();
        if (requestedUser != null) {
            if (((((ActionResult.Ok) r).getProfileUser() == null || ((profileUser = ((ActionResult.Ok) r).getProfileUser()) != null && profileUser.intValue() == requestedUser.intValue())) ? 0 : 1) == 0) {
                requestedUser = null;
            }
            if (requestedUser != null) {
                int wanted = requestedUser.intValue();
                str2 = Intrinsics.areEqual(((ActionResult.Ok) r).getInProfile(), "main") ? Feedback.INSTANCE.get("profile.main_not_requested") : Feedback.INSTANCE.format("profile.copy_not_requested", TuplesKt.to("user", String.valueOf(((ActionResult.Ok) r).getProfileUser())), TuplesKt.to("wanted", String.valueOf(wanted)));
            }
        }
        strArr[7] = str2;
        strArr[8] = ((ActionResult.Ok) r).getHint();
        final List hints = CollectionsKt.listOfNotNull((Object[]) strArr);
        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.uistate.ScreenContextKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScreenContextKt.action$lambda$23(r, hints, (JsonObjectBuilder) obj);
            }
        }), null, ((ActionResult.Ok) r).getChanged(), null, null, null, null, null, null, null, null, 0L, 4090, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit action$lambda$23(ActionResult $r, List $hints, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        Boolean changed = ((ActionResult.Ok) $r).getChanged();
        if (changed != null) {
            JsonElementBuildersKt.put(okObj, "changed", Boolean.valueOf(changed.booleanValue()));
        }
        String it = ((ActionResult.Ok) $r).getAppSwitched();
        if (it != null) {
            JsonElementBuildersKt.put(okObj, UntilOutcome.APP_SWITCHED, it);
        }
        if (((ActionResult.Ok) $r).getAppSwitched() != null && ((ActionResult.Ok) $r).getSwitchedByTarget()) {
            JsonElementBuildersKt.put(okObj, "opened_by_target", (Boolean) true);
        }
        if (((ActionResult.Ok) $r).getRelocated()) {
            JsonElementBuildersKt.put(okObj, "relocated", (Boolean) true);
        }
        String it2 = ((ActionResult.Ok) $r).getRelocatedTo();
        if (it2 != null) {
            if (!((ActionResult.Ok) $r).getRelocated()) {
                it2 = null;
            }
            if (it2 != null) {
                JsonElementBuildersKt.put(okObj, "relocatedTo", it2);
            }
        }
        if (Intrinsics.areEqual((Object) ((ActionResult.Ok) $r).getSettled(), (Object) false)) {
            JsonElementBuildersKt.put(okObj, "settled", (Boolean) false);
        }
        String it3 = ((ActionResult.Ok) $r).getCoveredBy();
        if (it3 != null) {
            JsonElementBuildersKt.put(okObj, "coveredBy", it3);
        }
        LaunchChoice it4 = ((ActionResult.Ok) $r).getChooser();
        if (it4 != null) {
            okObj.put("chooser", it4.toJson());
        }
        OpenedElsewhere it5 = ((ActionResult.Ok) $r).getOpened();
        if (it5 != null) {
            okObj.put("opened", it5.toJson());
        }
        String it6 = ((ActionResult.Ok) $r).getInProfile();
        if (it6 != null) {
            JsonElementBuildersKt.put(okObj, "inProfile", it6);
        }
        Integer profileUser = ((ActionResult.Ok) $r).getProfileUser();
        if (profileUser != null) {
            JsonElementBuildersKt.put(okObj, "profileUser", Integer.valueOf(profileUser.intValue()));
        }
        Integer requestedUser = ((ActionResult.Ok) $r).getRequestedUser();
        if (requestedUser != null) {
            int wanted = requestedUser.intValue();
            Integer profileUser2 = ((ActionResult.Ok) $r).getProfileUser();
            if (profileUser2 != null) {
                JsonElementBuildersKt.put(okObj, "requestedCopy", Boolean.valueOf(profileUser2.intValue() == wanted));
            }
        }
        if (!$hints.isEmpty()) {
            JsonElementBuildersKt.put(okObj, "hint", CollectionsKt.joinToString$default($hints, StringUtils.SPACE, null, null, 0, null, null, 62, null));
        }
        return Unit.INSTANCE;
    }

    public static final String openedHint(OpenedElsewhere o) {
        Intrinsics.checkNotNullParameter(o, "o");
        String app = o.getApp();
        if (app == null) {
            app = o.getPackageName();
        }
        if (o.getClosed()) {
            return Feedback.INSTANCE.get("spill.picker_closed");
        }
        if (o.getByUser()) {
            return Feedback.INSTANCE.format("spill.user_done", TuplesKt.to(KnowledgeIndex.APP, app));
        }
        if (o.getPicker() && o.getOnUserScreen()) {
            return Feedback.INSTANCE.format("spill.user_picking", TuplesKt.to(KnowledgeIndex.APP, app));
        }
        if (o.getNeedsUser() && o.getOnUserScreen()) {
            return Feedback.INSTANCE.format("spill.user_popup", TuplesKt.to(KnowledgeIndex.APP, app));
        }
        return o.getOnUserScreen() ? Feedback.INSTANCE.format("spill.in_use", TuplesKt.to(KnowledgeIndex.APP, app)) : Feedback.INSTANCE.format("spill.pulled_back", TuplesKt.to(KnowledgeIndex.APP, app));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object withPortRef(ToolContext $this$withPortRef, Pair<String, String> pair, Function2<? super Pair<String, String>, ? super Continuation<? super ToolExecution>, ? extends Object> function2, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objInvoke;
        Resolved.Current r;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                RefStabilizer st = getSession($this$withPortRef).getStabilizer();
                if (st == null || pair == null) {
                    anonymousClass1.label = 1;
                    Object objInvoke2 = function2.invoke(pair, anonymousClass1);
                    return objInvoke2 == coroutine_suspended ? coroutine_suspended : objInvoke2;
                }
                Resolved resolved = st.resolve(pair.getFirst(), pair.getSecond());
                if (!(resolved instanceof Resolved.Current)) {
                    if (resolved instanceof Resolved.Stale) {
                        return ToolResultsKt.refExpired(Feedback.INSTANCE.get("ref_expired"), ((Resolved.Stale) resolved).getCause().getWire());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Resolved.Current r2 = (Resolved.Current) resolved;
                Pair pair2 = TuplesKt.to(r2.getPortRef(), r2.getPortSnapshotId());
                anonymousClass1.L$0 = r2;
                anonymousClass1.label = 2;
                objInvoke = function2.invoke(pair2, anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r = r2;
                break;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                r = (Resolved.Current) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ToolExecution e = (ToolExecution) objInvoke;
        JsonObject content = (r.getRelocated() && Intrinsics.areEqual(e.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) ? new JsonObject(MapsKt.plus(e.getContent(), TuplesKt.to("relocated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))))) : e.getContent();
        Boolean changed = e.getChanged();
        Outcome outcome = e.getOutcome();
        byte[] frame = e.getFrame();
        List<byte[]> images = e.getImages();
        JsonObject record = e.getRecord();
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "portRef", r.getPortRef());
        JsonElementBuildersKt.put(builder$iv, "portSnapshotId", r.getPortSnapshotId());
        Unit unit = Unit.INSTANCE;
        return new ToolExecution(content, null, changed, outcome, frame, images, new JsonObject(MapsKt.plus(record, builder$iv.build())), null, null, null, null, 0L, 3970, null);
    }

    public static final Object lastOrSnapshot(ToolContext $this$lastOrSnapshot, Continuation<? super ScreenSnapshot> continuation) {
        ScreenSnapshot lastSnapshot = getSession($this$lastOrSnapshot).getLastSnapshot();
        return lastSnapshot == null ? ScreenSession.snapshot$default(getSession($this$lastOrSnapshot), false, continuation, 1, null) : lastSnapshot;
    }

    public static final String confirmTarget(ToolContext $this$confirmTarget, String app) {
        Intrinsics.checkNotNullParameter($this$confirmTarget, "<this>");
        Intrinsics.checkNotNullParameter(app, "app");
        return getSurface($this$confirmTarget).getDeclaredTarget().invoke(app);
    }
}
