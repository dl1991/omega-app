package com.mibot.core.knowledge;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.a11y.SystemPickers;
import com.mibot.core.net.UrlHost;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChannelAdvisor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\b\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fJ2\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/knowledge/ChannelAdvisor;", "", "<init>", "()V", "HEADER", "", "MAX_CHANNELS", "", "line", "entries", "", "Lcom/mibot/core/knowledge/KnowledgeEntry;", Routes.SKILLS, "Lcom/mibot/core/knowledge/GuideCatalog;", "facts", "Lcom/mibot/core/knowledge/ChannelFacts;", "channel", HintConstants.AUTOFILL_HINT_NAME, "same", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelAdvisor {
    private static final String HEADER = "Available channels: ";
    public static final ChannelAdvisor INSTANCE = new ChannelAdvisor();
    private static final int MAX_CHANNELS = 3;

    private ChannelAdvisor() {
    }

    public final String line(List<KnowledgeEntry> entries, GuideCatalog skills, ChannelFacts facts) {
        Object answer$iv$iv$iv;
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(facts, "facts");
        List<KnowledgeEntry> $this$groupBy$iv = entries;
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            KnowledgeEntry it = (KnowledgeEntry) element$iv$iv;
            String service = it.getService();
            Object value$iv$iv$iv = destination$iv$iv.get(service);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(service, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
        }
        Map $this$mapNotNull$iv = destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Map.Entry element$iv$iv$iv : $this$mapNotNull$iv.entrySet()) {
            String name = (String) element$iv$iv$iv.getKey();
            Map $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            String strChannel = INSTANCE.channel(name, (List) element$iv$iv$iv.getValue(), skills, facts);
            if (strChannel != null) {
                destination$iv$iv2.add(strChannel);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
        }
        List parts = CollectionsKt.take((List) destination$iv$iv2, 3);
        if (parts.isEmpty()) {
            return null;
        }
        return HEADER + CollectionsKt.joinToString$default(parts, " | ", null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x023e  */
    private final String channel(String name, List<KnowledgeEntry> same, GuideCatalog skills, ChannelFacts facts) {
        Object element$iv;
        String state;
        String web;
        List<KnowledgeEntry> $this$flatMap$iv = same;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$flatMap$iv.iterator();
        while (it.hasNext()) {
            Iterable list$iv$iv = ((KnowledgeEntry) it.next()).getPackages();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        List packages = CollectionsKt.distinct((List) destination$iv$iv);
        List<KnowledgeEntry> $this$flatMap$iv2 = same;
        Collection destination$iv$iv2 = new ArrayList();
        for (KnowledgeEntry it2 : $this$flatMap$iv2) {
            Iterable list$iv$iv2 = CollectionsKt.plus((Collection) it2.getDomains(), (Iterable) (it2.getSurface() == Surface.Android ? it2.getRelated() : CollectionsKt.emptyList()));
            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv2);
        }
        Iterable $this$map$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String lowerCase = StringsKt.trim((CharSequence) item$iv$iv).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv3.add(StringsKt.removePrefix(lowerCase, (CharSequence) "www."));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv3;
        Collection destination$iv$iv4 = new ArrayList();
        Iterator it3 = $this$filter$iv.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object element$iv$iv = it3.next();
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv4.add(element$iv$iv);
            }
        }
        List domains = CollectionsKt.distinct((List) destination$iv$iv4);
        if (packages.isEmpty()) {
            state = null;
        } else {
            List $this$firstOrNull$iv = packages;
            Iterator it4 = $this$firstOrNull$iv.iterator();
            do {
                if (!it4.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it4.next();
            } while (!facts.getInstalled().contains((String) element$iv));
            String it5 = (String) element$iv;
            if (it5 == null || (state = "app: installed (" + it5 + ")") == null) {
                state = "app: not installed";
            }
            if (skills != null && skills.hasRoute(name, SystemPickers.SYSTEM_PACKAGE)) {
                state = state + ", known way to do it in the app";
            }
        }
        String d = (String) CollectionsKt.firstOrNull(domains);
        if (d == null) {
            web = null;
        } else {
            if (!facts.getWebAvailable()) {
                d = null;
            }
            if (d != null) {
                String loggedIn = channel$lambda$14$ofSite(domains, facts.getLoggedInSites());
                String challenged = channel$lambda$14$ofSite(domains, facts.getChallengedSites());
                String[] strArr = new String[3];
                strArr[0] = skills != null && skills.hasRoute(name, "browser") ? "known way to do it on the web" : null;
                strArr[1] = loggedIn != null ? "signed in within Omega (" + loggedIn + ")" : null;
                strArr[2] = challenged != null ? "recently hit a verification or block here (" + challenged + "); the user can clear this site's data in settings" : null;
                List notes = CollectionsKt.listOfNotNull((Object[]) strArr);
                web = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf("web: " + d), (Iterable) notes), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null);
            } else {
                web = null;
            }
        }
        if (state == null && web == null) {
            return null;
        }
        return ((KnowledgeEntry) CollectionsKt.first((List) same)).getDisplay() + " — " + CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{state, web}), ReadableCore.clauseSeparatorKey, null, null, 0, null, null, 62, null);
    }

    private static final String channel$lambda$14$ofSite(List<String> list, Set<String> set) {
        Object element$iv;
        boolean z;
        Set<String> $this$firstOrNull$iv = set;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            String s = (String) element$iv;
            List<String> $this$any$iv = list;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it2.next();
                    String dd = (String) element$iv2;
                    if (UrlHost.INSTANCE.sameSite("https://" + dd, "https://" + s)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return (String) element$iv;
            }
        }
        element$iv = null;
        return (String) element$iv;
    }
}
