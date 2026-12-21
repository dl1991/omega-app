package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RecoveryPermissions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0018\u0010\b\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0018\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0018\u0010\f\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/shell/AccessibilityList;", "", "<init>", "()V", "entries", "", "", "raw", "contains", "", "component", "with", "without", "same", "a", "b", "expand", "c", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccessibilityList {
    public static final AccessibilityList INSTANCE = new AccessibilityList();

    private AccessibilityList() {
    }

    public final List<String> entries(String raw) {
        String v = raw != null ? StringsKt.trim((CharSequence) raw).toString() : null;
        if (v == null) {
            v = "";
        }
        if (Intrinsics.areEqual(v, AbstractJsonLexerKt.NULL)) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) v, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }

    public final boolean contains(String raw, String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Iterable $this$any$iv = entries(raw);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (INSTANCE.same(it, component)) {
                return true;
            }
        }
        return false;
    }

    public final String with(String raw, String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Iterable iterableEntries = entries(raw);
        Iterable $this$any$iv = iterableEntries;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (INSTANCE.same(it, component)) {
                    z = true;
                    break;
                }
            }
        }
        return CollectionsKt.joinToString$default(z ? iterableEntries : CollectionsKt.plus((Collection<? extends String>) iterableEntries, component), ":", null, null, 0, null, null, 62, null);
    }

    public final String without(String raw, String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Iterable $this$filterNot$iv = entries(raw);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            String it = (String) element$iv$iv;
            if (!INSTANCE.same(it, component)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, ":", null, null, 0, null, null, 62, null);
    }

    private final boolean same(String a, String b) {
        return Intrinsics.areEqual(expand(a), expand(b));
    }

    private final String expand(String c) {
        if (!StringsKt.contains$default((CharSequence) c, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
            return c;
        }
        String pkg = StringsKt.substringBefore$default(c, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        String cls = StringsKt.substringAfter$default(c, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        return StringsKt.startsWith$default((CharSequence) cls, '.', false, 2, (Object) null) ? pkg + "/" + pkg + cls : c;
    }
}
