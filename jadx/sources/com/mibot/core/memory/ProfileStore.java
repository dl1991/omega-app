package com.mibot.core.memory;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.CharUtils;

/* JADX INFO: compiled from: ProfileStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bJ\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bJ \u0010\u0017\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\bH\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/memory/ProfileStore;", "", "backend", "Lcom/mibot/core/memory/ProfileBackend;", "clock", "Lkotlin/Function0;", "", "ids", "", "capacity", "", "<init>", "(Lcom/mibot/core/memory/ProfileBackend;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V", "snapshot", "", "Lcom/mibot/core/memory/ProfileEntry;", "add", "Lcom/mibot/core/memory/ProfileChange;", "text", "replace", "segment", "replacement", "delete", "unique", "active", "valid", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfileStore {
    private final ProfileBackend backend;
    private final int capacity;
    private final Function0<Long> clock;
    private final Function0<String> ids;

    /* JADX INFO: renamed from: com.mibot.core.memory.ProfileStore$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProfileStore.kt */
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

    public ProfileStore(ProfileBackend backend, Function0<Long> clock, Function0<String> ids, int capacity) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.backend = backend;
        this.clock = clock;
        this.ids = ids;
        this.capacity = capacity;
    }

    public /* synthetic */ ProfileStore(ProfileBackend profileBackend, AnonymousClass1 anonymousClass1, Function0 function0, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(profileBackend, (i2 & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, function0, (i2 & 8) != 0 ? 20 : i);
    }

    public final synchronized List<ProfileEntry> snapshot() {
        Collection destination$iv$iv;
        Iterable $this$filter$iv = this.backend.read();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ProfileEntry it = (ProfileEntry) element$iv$iv;
            if (it.getStatus() == ProfileStatus.active) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv2;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProfileEntry it2 = (ProfileEntry) item$iv$iv;
            destination$iv$iv.add(ProfileEntry.copy$default(it2, null, null, 0L, null, null, 31, null));
        }
        return (List) destination$iv$iv;
    }

    public final synchronized ProfileChange add(String text) {
        boolean z;
        ProfileEntry it;
        Intrinsics.checkNotNullParameter(text, "text");
        Iterable iterable = this.backend.read();
        Iterable $this$filter$iv = iterable;
        Collection destination$iv$iv = new ArrayList();
        Iterator it2 = $this$filter$iv.iterator();
        while (true) {
            z = true;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv$iv = it2.next();
            ProfileEntry it3 = (ProfileEntry) element$iv$iv;
            if (it3.getStatus() != ProfileStatus.active) {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List active = (List) destination$iv$iv;
        String clean = StringsKt.trim((CharSequence) text).toString();
        if (!valid(clean)) {
            return new ProfileChange.Rejected("invalid_sentence", active);
        }
        List $this$any$iv = active;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it4 = $this$any$iv.iterator();
            do {
                if (!it4.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it4.next();
                it = (ProfileEntry) element$iv;
            } while (!Intrinsics.areEqual(it.getText(), clean));
        } else {
            z = false;
        }
        if (z) {
            return new ProfileChange.Rejected("duplicate", active);
        }
        if (active.size() >= this.capacity) {
            return new ProfileChange.Rejected("profile_full", active);
        }
        ProfileEntry entry = new ProfileEntry(this.ids.invoke(), clean, this.clock.invoke().longValue(), ProfileStatus.active, (Long) null, 16, (DefaultConstructorMarker) null);
        this.backend.write(CollectionsKt.plus((Collection<? extends ProfileEntry>) iterable, entry));
        return new ProfileChange.Applied(entry);
    }

    public final synchronized ProfileChange replace(String segment, String replacement) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        Iterable iterable = this.backend.read();
        Iterable $this$filter$iv = iterable;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((ProfileEntry) element$iv$iv).getStatus() == ProfileStatus.active) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List active = (List) destination$iv$iv;
        ProfileEntry match = unique(active, segment);
        if (match == null) {
            return new ProfileChange.Rejected("match_not_unique", active);
        }
        String clean = StringsKt.trim((CharSequence) replacement).toString();
        String nextText = StringsKt.replace$default(match.getText(), segment, clean, false, 4, (Object) null);
        if (valid(nextText)) {
            if (!(clean.length() == 0)) {
                ProfileEntry next = new ProfileEntry(this.ids.invoke(), nextText, this.clock.invoke().longValue(), ProfileStatus.active, (Long) null, 16, (DefaultConstructorMarker) null);
                ProfileBackend profileBackend = this.backend;
                Iterable $this$map$iv = iterable;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    ProfileEntry it = (ProfileEntry) item$iv$iv;
                    String nextText2 = nextText;
                    destination$iv$iv2.add(Intrinsics.areEqual(it.getId(), match.getId()) ? ProfileEntry.copy$default(it, null, null, 0L, ProfileStatus.superseded, Long.valueOf(next.getAtMs()), 7, null) : it);
                    nextText = nextText2;
                }
                profileBackend.write(CollectionsKt.plus((Collection<? extends ProfileEntry>) destination$iv$iv2, next));
                return new ProfileChange.Applied(next);
            }
        }
        return new ProfileChange.Rejected("invalid_sentence", active);
    }

    public final synchronized ProfileChange delete(String segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Iterable iterable = this.backend.read();
        Iterable $this$filter$iv = iterable;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((ProfileEntry) element$iv$iv).getStatus() == ProfileStatus.active) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List active = (List) destination$iv$iv;
        ProfileEntry match = unique(active, segment);
        if (match == null) {
            return new ProfileChange.Rejected("match_not_unique", active);
        }
        ProfileBackend profileBackend = this.backend;
        Iterable $this$map$iv = iterable;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProfileEntry it = (ProfileEntry) item$iv$iv;
            destination$iv$iv2.add(Intrinsics.areEqual(it.getId(), match.getId()) ? ProfileEntry.copy$default(it, null, null, 0L, ProfileStatus.superseded, this.clock.invoke(), 7, null) : it);
        }
        profileBackend.write((List) destination$iv$iv2);
        return new ProfileChange.Applied(null);
    }

    private final ProfileEntry unique(List<ProfileEntry> active, String segment) {
        int count$iv;
        String key = !StringsKt.isBlank(segment) ? segment : null;
        if (key == null) {
            return null;
        }
        List<ProfileEntry> $this$singleOrNull$iv = active;
        Object single$iv = null;
        boolean found$iv = false;
        Iterator it = $this$singleOrNull$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (!found$iv) {
                    single$iv = null;
                    break;
                }
                break;
            }
            Object element$iv = it.next();
            ProfileEntry it2 = (ProfileEntry) element$iv;
            if (StringsKt.contains$default((CharSequence) it2.getText(), (CharSequence) key, false, 2, (Object) null)) {
                if (found$iv) {
                    single$iv = null;
                    break;
                }
                single$iv = element$iv;
                found$iv = true;
            }
        }
        ProfileEntry row = (ProfileEntry) single$iv;
        if (row == null) {
            return null;
        }
        Iterable<String> $this$count$iv = StringsKt.windowed$default(row.getText(), segment.length(), 0, false, 6, null);
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (String it3 : $this$count$iv) {
                if (Intrinsics.areEqual(it3, segment) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (count$iv == 1) {
            return row;
        }
        return null;
    }

    private final boolean valid(String text) {
        if (StringsKt.isBlank(text) || text.length() > 160 || StringsKt.contains$default((CharSequence) text, '\n', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) text, CharUtils.CR, false, 2, (Object) null) || SensitiveFilter.INSTANCE.hit(text) != null) {
            return false;
        }
        String $this$count$iv = text;
        int count$iv = 0;
        for (int i = 0; i < $this$count$iv.length(); i++) {
            char element$iv = $this$count$iv.charAt(i);
            if (StringsKt.contains$default((CharSequence) "。！？.!?", element$iv, false, 2, (Object) null)) {
                count$iv++;
            }
        }
        return count$iv <= 1;
    }
}
