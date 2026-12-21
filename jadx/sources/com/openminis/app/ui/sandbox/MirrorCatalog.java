package com.openminis.app.ui.sandbox;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MirrorSettingsScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0002J2\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0002J2\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0002J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001e\u001a\u00020\u0005J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010!\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013¨\u0006\""}, d2 = {"Lcom/openminis/app/ui/sandbox/MirrorCatalog;", "", "<init>", "()V", "ALPINE_PROBE", "", "alpine", "Lcom/openminis/app/ui/sandbox/MirrorEntry;", "id", HintConstants.AUTOFILL_HINT_NAME, ImagesContract.URL, "region", "official", "", "pip", "npm", "alpineMirrors", "", "getAlpineMirrors", "()Ljava/util/List;", "pipMirrors", "getPipMirrors", "npmMirrors", "getNpmMirrors", "allMirrors", "getAllMirrors", "mirrors", "category", "Lcom/openminis/app/ui/sandbox/MirrorCategory;", "findByBaseURL", "baseURL", "findById", "categoryFromKey", "key", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MirrorCatalog {
    private static final String ALPINE_PROBE = "v3.21/main/aarch64/APKINDEX.tar.gz";
    public static final MirrorCatalog INSTANCE = new MirrorCatalog();
    private static final List<MirrorEntry> alpineMirrors = CollectionsKt.listOf((Object[]) new MirrorEntry[]{INSTANCE.alpine("official", "Official CDN", "https://dl-cdn.alpinelinux.org/alpine/", "Global", true), alpine$default(INSTANCE, "tuna", "Tsinghua TUNA", "https://mirrors.tuna.tsinghua.edu.cn/alpine/", "China", false, 16, null), alpine$default(INSTANCE, "aliyun", "Alibaba", "https://mirrors.aliyun.com/alpine/", "China", false, 16, null), alpine$default(INSTANCE, "ustc", "USTC", "https://mirrors.ustc.edu.cn/alpine/", "China", false, 16, null), alpine$default(INSTANCE, "huawei", "Huawei", "https://repo.huaweicloud.com/alpine/", "China", false, 16, null), alpine$default(INSTANCE, "tencent", "Tencent", "https://mirrors.cloud.tencent.com/alpine/", "China", false, 16, null), alpine$default(INSTANCE, "leaseweb", "LEASEWEB UK", "https://mirror.leaseweb.com/alpine/", "Europe", false, 16, null), alpine$default(INSTANCE, "rwth", "RWTH Germany", "https://ftp.halifax.rwth-aachen.de/alpine/", "Europe", false, 16, null), alpine$default(INSTANCE, "jaist", "JAIST Japan", "https://ftp.jaist.ac.jp/pub/Linux/alpine/", "Asia", false, 16, null), alpine$default(INSTANCE, "kakao", "Kakao Korea", "https://mirror.kakao.com/alpine/", "Asia", false, 16, null)});
    private static final List<MirrorEntry> pipMirrors = CollectionsKt.listOf((Object[]) new MirrorEntry[]{INSTANCE.pip("official", "Official PyPI", "https://pypi.org/simple/", "Global", true), pip$default(INSTANCE, "tuna", "Tsinghua TUNA", "https://pypi.tuna.tsinghua.edu.cn/simple/", "China", false, 16, null), pip$default(INSTANCE, "aliyun", "Alibaba", "https://mirrors.aliyun.com/pypi/simple/", "China", false, 16, null), pip$default(INSTANCE, "ustc", "USTC", "https://mirrors.ustc.edu.cn/pypi/web/simple/", "China", false, 16, null), pip$default(INSTANCE, "huawei", "Huawei", "https://repo.huaweicloud.com/repository/pypi/simple/", "China", false, 16, null), pip$default(INSTANCE, "tencent", "Tencent", "https://mirrors.cloud.tencent.com/pypi/simple/", "China", false, 16, null)});
    private static final List<MirrorEntry> npmMirrors = CollectionsKt.listOf((Object[]) new MirrorEntry[]{INSTANCE.npm("official", "Official npm", "https://registry.npmjs.org/", "Global", true), npm$default(INSTANCE, "npmmirror", "npmmirror", "https://registry.npmmirror.com/", "China", false, 16, null), npm$default(INSTANCE, "huawei", "Huawei", "https://repo.huaweicloud.com/repository/npm/", "China", false, 16, null), npm$default(INSTANCE, "tencent", "Tencent", "https://mirrors.cloud.tencent.com/npm/", "China", false, 16, null)});
    private static final List<MirrorEntry> allMirrors = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) alpineMirrors, (Iterable) pipMirrors), (Iterable) npmMirrors);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MirrorCategory.values().length];
            try {
                iArr[MirrorCategory.ALPINE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MirrorCategory.PIP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MirrorCategory.NPM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private MirrorCatalog() {
    }

    static /* synthetic */ MirrorEntry alpine$default(MirrorCatalog mirrorCatalog, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return mirrorCatalog.alpine(str, str2, str3, str4, z);
    }

    private final MirrorEntry alpine(String id, String name, String url, String region, boolean official) {
        return new MirrorEntry("alpine." + id, name, url, url + ALPINE_PROBE, MirrorCategory.ALPINE, region, official);
    }

    static /* synthetic */ MirrorEntry pip$default(MirrorCatalog mirrorCatalog, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return mirrorCatalog.pip(str, str2, str3, str4, z);
    }

    private final MirrorEntry pip(String id, String name, String url, String region, boolean official) {
        return new MirrorEntry("pip." + id, name, url, url, MirrorCategory.PIP, region, official);
    }

    static /* synthetic */ MirrorEntry npm$default(MirrorCatalog mirrorCatalog, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return mirrorCatalog.npm(str, str2, str3, str4, z);
    }

    private final MirrorEntry npm(String id, String name, String url, String region, boolean official) {
        return new MirrorEntry("npm." + id, name, url, url, MirrorCategory.NPM, region, official);
    }

    public final List<MirrorEntry> getAlpineMirrors() {
        return alpineMirrors;
    }

    public final List<MirrorEntry> getPipMirrors() {
        return pipMirrors;
    }

    public final List<MirrorEntry> getNpmMirrors() {
        return npmMirrors;
    }

    public final List<MirrorEntry> getAllMirrors() {
        return allMirrors;
    }

    public final List<MirrorEntry> mirrors(MirrorCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        switch (WhenMappings.$EnumSwitchMapping$0[category.ordinal()]) {
            case 1:
                return alpineMirrors;
            case 2:
                return pipMirrors;
            case 3:
                return npmMirrors;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final MirrorEntry findByBaseURL(String baseURL) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
        Iterable $this$firstOrNull$iv = allMirrors;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            MirrorEntry it2 = (MirrorEntry) element$iv;
            if (Intrinsics.areEqual(it2.getBaseURL(), baseURL)) {
                return (MirrorEntry) element$iv;
            }
        }
        element$iv = null;
        return (MirrorEntry) element$iv;
    }

    public final MirrorEntry findById(String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = allMirrors;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            MirrorEntry it2 = (MirrorEntry) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (MirrorEntry) element$iv;
            }
        }
        element$iv = null;
        return (MirrorEntry) element$iv;
    }

    public final MirrorCategory categoryFromKey(String key) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterable $this$firstOrNull$iv = MirrorCategory.getEntries();
        Iterator<MirrorCategory> it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            MirrorCategory it2 = (MirrorCategory) element$iv;
            if (Intrinsics.areEqual(it2.getKey(), key)) {
                return (MirrorCategory) element$iv;
            }
        }
        element$iv = null;
        return (MirrorCategory) element$iv;
    }
}
