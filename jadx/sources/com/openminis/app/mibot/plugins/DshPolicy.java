package com.openminis.app.mibot.plugins;

import androidx.autofill.HintConstants;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: DshHost.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005¨\u0006\t"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshPolicy;", "", "<init>", "()V", "blockReason", "", "fullName", "pkgText", "patchText", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DshPolicy {
    public static final int $stable = 0;
    public static final DshPolicy INSTANCE = new DshPolicy();

    private DshPolicy() {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    public final String blockReason(String fullName, String pkgText, String patchText) {
        String pkgName;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        String repo = StringsKt.substringAfter$default(fullName, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(repo, "toLowerCase(...)");
        if (pkgText != null) {
            DshPolicy dshPolicy = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(pkgText).optString(HintConstants.AUTOFILL_HINT_NAME));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            String str = (String) objM13175constructorimpl;
            if (str != null) {
                pkgName = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(pkgName, "toLowerCase(...)");
            } else {
                pkgName = null;
            }
        } else {
            pkgName = null;
        }
        if (pkgName == null) {
            pkgName = "";
        }
        boolean z = false;
        if (StringsKt.contains$default((CharSequence) repo, (CharSequence) "dsh-purge", false, 2, (Object) null) || Intrinsics.areEqual(pkgName, "dsh-purge") || StringsKt.endsWith$default(pkgName, "/dsh-purge", false, 2, (Object) null)) {
            return "dsh-purge（及其分叉/镜像）是越狱「破甲」插件，并改写 DSH 宿主自身文件，Omega 不运行";
        }
        if (Intrinsics.areEqual(repo, "dsh-market") || Intrinsics.areEqual(pkgName, "dsh-market") || StringsKt.endsWith$default(pkgName, "/dsh-market", false, 2, (Object) null)) {
            return "dsh-market 管理的是 DSH 桌面配置，Omega 有自己的插件市场";
        }
        if (patchText != null) {
            List<String> foreignOverrides = DshPatch.INSTANCE.analyze(patchText).getForeignOverrides();
            if (!foreignOverrides.isEmpty()) {
                return "改写 DSH 内部条目（" + CollectionsKt.joinToString$default(CollectionsKt.take(foreignOverrides, 4), null, null, null, 0, null, null, 63, null) + "），Omega 不允许插件改写宿主";
            }
        }
        String hay = (pkgText != null ? pkgText : "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(hay, "toLowerCase(...)");
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"original-fs", "restart-desktop", "asar extract", "\"asar\""});
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (StringsKt.contains$default((CharSequence) hay, (CharSequence) it, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            return "会修改 DSH 桌面安装（asar / original-fs / 重启桌面端）";
        }
        return null;
    }
}
