package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.Verb;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: Interfaces.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"DESCRIBED_ELEMENT", "", "DESCRIBED_ROLE", "DESCRIBED_CONFLICTS", "", "DIALOG_OPEN_CODE", "DESCRIBED_LISTED", "", "SIGHT_MISSED", "", "APP_TARGET_VERBS", "Lcom/mibot/core/tool/Verb;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class InterfacesKt {
    public static final String DESCRIBED_ELEMENT = "element";
    private static final int DESCRIBED_LISTED = 6;
    public static final String DESCRIBED_ROLE = "role";
    private static final String DIALOG_OPEN_CODE = "dialog_open";
    private static final List<String> DESCRIBED_CONFLICTS = CollectionsKt.listOf((Object[]) new String[]{"ref", "snapshotId", "x", "y"});
    private static final Set<String> SIGHT_MISSED = SetsKt.setOf((Object[]) new String[]{"not_found", "name_mismatch", "not_confirmed", "unverified_grounding", "vision_unavailable"});
    private static final Set<Verb> APP_TARGET_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.LaunchApp, Verb.OpenLink, Verb.ShareText, Verb.SetAlarm, Verb.SetTimer, Verb.ShowAlarms, Verb.AddCalendarEvent});
}
