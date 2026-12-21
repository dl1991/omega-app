package com.openminis.app.mibot.providers;

import android.content.Context;
import android.content.SharedPreferences;
import com.mibot.core.verify.Verifier;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import java.util.Collection;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelTools.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0006J\u001d\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0006J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mibot/providers/FreeModels;", "", "<init>", "()V", "siliconFree", "", "", "ruleFor", "Lcom/openminis/app/mibot/providers/FreeModels$Rule;", "inst", "Lcom/openminis/app/data/model/ProviderInstance;", "isFree", "", "rule", "modelId", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "showPaid", "instanceId", "setShowPaid", "", "v", "Rule", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FreeModels {
    public static final FreeModels INSTANCE = new FreeModels();
    private static final Set<String> siliconFree = SetsKt.setOf((Object[]) new String[]{"Qwen/Qwen2.5-7B-Instruct", "Qwen/Qwen2.5-Coder-7B-Instruct", "Qwen/Qwen2-7B-Instruct", "Qwen/Qwen3-8B", "THUDM/glm-4-9b-chat", "THUDM/GLM-4-9B-0414", "THUDM/GLM-Z1-9B-0414", "THUDM/GLM-4.1V-9B-Thinking", "deepseek-ai/DeepSeek-R1-Distill-Qwen-7B", "deepseek-ai/DeepSeek-R1-0528-Qwen3-8B", "internlm/internlm2_5-7b-chat", "BAAI/bge-m3", "BAAI/bge-large-zh-v1.5", "BAAI/bge-reranker-v2-m3", "netease-youdao/bce-embedding-base_v1", "FunAudioLLM/SenseVoiceSmall", "Kwai-Kolors/Kolors"});
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ModelTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Rule.values().length];
            try {
                iArr[Rule.OPENROUTER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Rule.ZHIPU.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Rule.SILICONFLOW.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Rule.GEMINI.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Rule.QIANFAN.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[Rule.ALL_FREE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: ModelTools.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/mibot/providers/FreeModels$Rule;", "", "<init>", "(Ljava/lang/String;I)V", "OPENROUTER", "ZHIPU", "SILICONFLOW", "GEMINI", "QIANFAN", "ALL_FREE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Rule {
        OPENROUTER,
        ZHIPU,
        SILICONFLOW,
        GEMINI,
        QIANFAN,
        ALL_FREE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Rule> getEntries() {
            return $ENTRIES;
        }
    }

    private FreeModels() {
    }

    public final Rule ruleFor(ProviderInstance inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        String effectiveBaseURL = inst.getEffectiveBaseURL();
        if (effectiveBaseURL == null) {
            effectiveBaseURL = "";
        }
        String host = effectiveBaseURL.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(host, "toLowerCase(...)");
        if (inst.getProviderType() == ProviderType.openRouter || StringsKt.contains$default((CharSequence) host, (CharSequence) "openrouter.ai", false, 2, (Object) null)) {
            return Rule.OPENROUTER;
        }
        if (StringsKt.contains$default((CharSequence) host, (CharSequence) "bigmodel.cn", false, 2, (Object) null)) {
            return Rule.ZHIPU;
        }
        if (StringsKt.contains$default((CharSequence) host, (CharSequence) "siliconflow", false, 2, (Object) null)) {
            return Rule.SILICONFLOW;
        }
        if (inst.getProviderType() == ProviderType.gemini || StringsKt.contains$default((CharSequence) host, (CharSequence) "generativelanguage.googleapis.com", false, 2, (Object) null)) {
            return Rule.GEMINI;
        }
        if (StringsKt.contains$default((CharSequence) host, (CharSequence) "qianfan.baidubce.com", false, 2, (Object) null)) {
            return Rule.QIANFAN;
        }
        if (StringsKt.contains$default((CharSequence) host, (CharSequence) "api.groq.com", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) host, (CharSequence) "api.cloudflare.com", false, 2, (Object) null)) {
            return Rule.ALL_FREE;
        }
        return null;
    }

    public final boolean isFree(Rule rule, String modelId) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        String id = StringsKt.trim((CharSequence) modelId).toString();
        String l = id.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(l, "toLowerCase(...)");
        switch (WhenMappings.$EnumSwitchMapping$0[rule.ordinal()]) {
            case 1:
                return StringsKt.endsWith$default(l, ":free", false, 2, (Object) null);
            case 2:
                return new Regex("flash(-\\d+)?$").containsMatchIn(l) && !StringsKt.contains$default((CharSequence) l, (CharSequence) "flashx", false, 2, (Object) null);
            case 3:
                if (siliconFree.contains(id)) {
                    return true;
                }
                return !StringsKt.startsWith$default(id, "Pro/", false, 2, (Object) null) && new Regex("(^|[-_/])(0\\.5|1\\.5|1|3|6|7|8|9)b([-_]|$)").containsMatchIn(l);
            case 4:
                return (StringsKt.contains$default((CharSequence) l, (CharSequence) "flash", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) l, (CharSequence) "gemma", false, 2, (Object) null)) && !StringsKt.contains$default((CharSequence) l, (CharSequence) Verifier.IMAGE, false, 2, (Object) null);
            case 5:
                Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"ernie-speed", "ernie-lite", "ernie-tiny"});
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    return false;
                }
                for (Object element$iv : $this$any$iv) {
                    String it = (String) element$iv;
                    if (StringsKt.contains$default((CharSequence) l, (CharSequence) it, false, 2, (Object) null)) {
                        return true;
                    }
                }
                return false;
            case 6:
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final SharedPreferences prefs(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences("mibot_models", 0);
    }

    public final boolean showPaid(Context ctx, String instanceId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return prefs(ctx).getBoolean("paid." + instanceId, false);
    }

    public final void setShowPaid(Context ctx, String instanceId, boolean v) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        prefs(ctx).edit().putBoolean("paid." + instanceId, v).apply();
    }
}
