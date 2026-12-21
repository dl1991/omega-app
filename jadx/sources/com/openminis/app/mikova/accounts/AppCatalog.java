package com.openminis.app.mikova.accounts;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AlternateEmailKt;
import androidx.compose.material.icons.outlined.AutoAwesomeKt;
import androidx.compose.material.icons.outlined.BuildKt;
import androidx.compose.material.icons.outlined.CloudKt;
import androidx.compose.material.icons.outlined.CodeKt;
import androidx.compose.material.icons.outlined.DescriptionKt;
import androidx.compose.material.icons.outlined.EmailKt;
import androidx.compose.material.icons.outlined.ExtensionKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.MicKt;
import androidx.compose.material.icons.outlined.PsychologyKt;
import androidx.compose.material.icons.outlined.SmartToyKt;
import com.openminis.app.BuildConfig;
import com.openminis.app.mibot.design.MibotTokens;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccountModels.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\r0\u0005R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/mikova/accounts/AppCatalog;", "", "<init>", "()V", "all", "", "Lcom/openminis/app/mikova/accounts/AppTemplate;", "getAll", "()Ljava/util/List;", "byId", "id", "", "grouped", "Lkotlin/Pair;", "Lcom/openminis/app/mikova/accounts/AppCategory;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppCatalog {
    public static final AppCatalog INSTANCE = new AppCatalog();
    private static final List<AppTemplate> all = CollectionsKt.listOf((Object[]) new AppTemplate[]{new AppTemplate("deepseek", "DeepSeek", SmartToyKt.getSmartToy(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9800getBrick0d7_KjU(), AppCategory.AI, AuthType.APIKEY, "用你的 DeepSeek API Key，作为对话 / 推理模型使用。", CollectionsKt.listOf((Object[]) new String[]{"按 Key 额度计费", "不读取你的聊天历史"}), null), new AppTemplate("kimi", "Kimi", AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9806getPurple0d7_KjU(), AppCategory.AI, AuthType.APIKEY, "用你的 Kimi (Moonshot) API Key，作为对话 / 长文本模型使用。", CollectionsKt.listOf((Object[]) new String[]{"按 Key 额度计费", "不读取你的聊天历史"}), null), new AppTemplate("zhipu", "智谱 GLM", PsychologyKt.getPsychology(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9811getSky0d7_KjU(), AppCategory.AI, AuthType.APIKEY, "用你的智谱开放平台 API Key，调用 GLM 系列模型。", CollectionsKt.listOf((Object[]) new String[]{"按 Key 额度计费", "不读取你的聊天历史"}), null), new AppTemplate("qwen", "通义千问", CloudKt.getCloud(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9815getTeal0d7_KjU(), AppCategory.AI, AuthType.APIKEY, "用你的阿里云百炼 / 通义 API Key，调用 Qwen 系列模型。", CollectionsKt.listOf((Object[]) new String[]{"按 Key 额度计费", "不读取你的聊天历史"}), null), new AppTemplate("gemini", "Gemini", LanguageKt.getLanguage(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9799getAmber0d7_KjU(), AppCategory.AI, AuthType.OAUTH, "用 Google 账号授权 Gemini，让 Omega 代你调用 Gemini 模型。", CollectionsKt.listOf((Object[]) new String[]{"访问 Gemini API", "读取你的 Google 账号邮箱（仅用于识别账号）"}), null), new AppTemplate("openai", "OpenAI", ExtensionKt.getExtension(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9812getSlate0d7_KjU(), AppCategory.AI, AuthType.OAUTH, "用 OpenAI 账号授权，让 Omega 使用你的 ChatGPT 额度 / API。", CollectionsKt.listOf((Object[]) new String[]{"访问 OpenAI API", "读取账号标识"}), null), new AppTemplate("claude", "Claude", DescriptionKt.getDescription(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9804getNavy0d7_KjU(), AppCategory.AI, AuthType.OAUTH, "用 Claude 账号授权，让 Omega 使用你的 Claude 额度 / API。", CollectionsKt.listOf((Object[]) new String[]{"访问 Claude API", "读取账号标识"}), null), new AppTemplate("gmail", "Gmail", EmailKt.getEmail(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9807getRed0d7_KjU(), AppCategory.COMMS, AuthType.OAUTH, "连接 Gmail，让 Omega 帮你读信、起草与整理邮件。", CollectionsKt.listOf((Object[]) new String[]{"读取邮件", "发送邮件（每次操作仍会向你确认）"}), null), new AppTemplate("outlook", "Outlook", AlternateEmailKt.getAlternateEmail(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9804getNavy0d7_KjU(), AppCategory.COMMS, AuthType.OAUTH, "连接 Microsoft 邮箱，让 Omega 帮你读信、起草与整理邮件。", CollectionsKt.listOf((Object[]) new String[]{"读取邮件", "发送邮件（每次操作仍会向你确认）"}), null), new AppTemplate("notion", "Notion", BuildKt.getBuild(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9813getSteel0d7_KjU(), AppCategory.TOOLS, AuthType.OAUTH, "连接 Notion 工作区，让 Omega 帮你写入 / 检索笔记与数据库。", CollectionsKt.listOf((Object[]) new String[]{"读取你授权的页面与数据库", "写入内容（每次操作仍会向你确认）"}), null), new AppTemplate(BuildConfig.FLAVOR, "GitHub", CodeKt.getCode(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9814getTaupe0d7_KjU(), AppCategory.TOOLS, AuthType.OAUTH, "连接 GitHub，让 Omega 帮你读写仓库、Issue 与 Pull Request。", CollectionsKt.listOf((Object[]) new String[]{"读取你授权的仓库", "写入代码 / Issue / PR（每次操作仍会向你确认）"}), null), new AppTemplate("sesame", "Sesame", MicKt.getMic(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9803getGreen0d7_KjU(), AppCategory.OTHER, AuthType.BROWSER, "用你已登录的浏览器会话接入 Sesame，抓取登录凭据后由 Omega 代你使用。", CollectionsKt.listOf((Object[]) new String[]{"仅保存你手动确认的登录凭据", "Omega 不会自动改你的账号设置"}), null)});
    public static final int $stable = 8;

    private AppCatalog() {
    }

    public final List<AppTemplate> getAll() {
        return all;
    }

    public final AppTemplate byId(String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = all;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            AppTemplate it2 = (AppTemplate) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (AppTemplate) element$iv;
            }
        }
        element$iv = null;
        return (AppTemplate) element$iv;
    }

    public final List<Pair<AppCategory, List<AppTemplate>>> grouped() {
        Iterable $this$map$iv = AppCategory.getEntries();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AppCategory cat = (AppCategory) item$iv$iv;
            Iterable $this$filter$iv = all;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                AppTemplate it = (AppTemplate) element$iv$iv;
                Iterable $this$map$iv2 = $this$map$iv;
                if (it.getCategory() == cat) {
                    destination$iv$iv2.add(element$iv$iv);
                }
                $this$map$iv = $this$map$iv2;
            }
            destination$iv$iv.add(TuplesKt.to(cat, (List) destination$iv$iv2));
            $this$map$iv = $this$map$iv;
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            Pair it2 = (Pair) element$iv$iv2;
            if (!((Collection) it2.getSecond()).isEmpty()) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        return (List) destination$iv$iv3;
    }
}
