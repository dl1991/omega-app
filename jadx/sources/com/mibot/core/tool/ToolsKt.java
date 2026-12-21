package com.mibot.core.tool;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.risk.IrrevAction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Tools.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"PACKAGE_NAME_RE", "Lkotlin/text/Regex;", "getPACKAGE_NAME_RE", "()Lkotlin/text/Regex;", "RECALL_KEEP", "", "RECALL_MAX_IDS", "FAILURE_SUBTYPES", "", "", "getFAILURE_SUBTYPES", "()Ljava/util/List;", "CONFIRM_FIELD_MAX", "CONFIRM_ACTIONS", "getCONFIRM_ACTIONS", "BARRIER_KINDS", "getBARRIER_KINDS", "TAKEOVER_REASONS", "getTAKEOVER_REASONS", "TAKEOVER_REASON_ALIASES", "", "getTAKEOVER_REASON_ALIASES", "()Ljava/util/Map;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ToolsKt {
    private static final List<String> BARRIER_KINDS;
    private static final List<String> CONFIRM_ACTIONS;
    public static final int CONFIRM_FIELD_MAX = 200;
    public static final int RECALL_KEEP = 20;
    public static final int RECALL_MAX_IDS = 5;
    private static final List<String> TAKEOVER_REASONS;
    private static final Map<String, String> TAKEOVER_REASON_ALIASES;
    private static final Regex PACKAGE_NAME_RE = new Regex("^[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z0-9_]+)+$");
    private static final List<String> FAILURE_SUBTYPES = CollectionsKt.listOf((Object[]) new String[]{"blocked", "login_incomplete", "captcha_incomplete", "route_failed", "device_unavailable", "interaction_failed"});

    static {
        Iterable $this$filter$iv = IrrevAction.getEntries();
        Collection destination$iv$iv = new ArrayList();
        for (IrrevAction irrevAction : $this$filter$iv) {
            IrrevAction it = irrevAction;
            if (it != IrrevAction.pay) {
                destination$iv$iv.add(irrevAction);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            IrrevAction it2 = (IrrevAction) item$iv$iv;
            destination$iv$iv2.add(it2.name());
        }
        CONFIRM_ACTIONS = (List) destination$iv$iv2;
        BARRIER_KINDS = CollectionsKt.listOf((Object[]) new String[]{UntilOutcome.POPUP, "login", "captcha", "access_blocked", "payment"});
        TAKEOVER_REASONS = CollectionsKt.listOf((Object[]) new String[]{"captcha", "login", "access_blocked", "payment", "decision", "other"});
        TAKEOVER_REASON_ALIASES = MapsKt.mapOf(TuplesKt.to("password_required", "login"), TuplesKt.to("2fa", "login"), TuplesKt.to("manual_review", "other"), TuplesKt.to("risk_control", "access_blocked"));
    }

    public static final Regex getPACKAGE_NAME_RE() {
        return PACKAGE_NAME_RE;
    }

    public static final List<String> getFAILURE_SUBTYPES() {
        return FAILURE_SUBTYPES;
    }

    public static final List<String> getCONFIRM_ACTIONS() {
        return CONFIRM_ACTIONS;
    }

    public static final List<String> getBARRIER_KINDS() {
        return BARRIER_KINDS;
    }

    public static final List<String> getTAKEOVER_REASONS() {
        return TAKEOVER_REASONS;
    }

    public static final Map<String, String> getTAKEOVER_REASON_ALIASES() {
        return TAKEOVER_REASON_ALIASES;
    }
}
