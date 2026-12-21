package com.openminis.app.agent;

import android.content.Context;
import com.mibot.core.oauth.OpenRouterAuth;
import com.omegabot.core.OmegaScope;
import com.omegabot.core.OmegaTaste;
import com.openminis.app.logging.AppLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SoulStore.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/agent/SystemPromptBuilder;", "", "<init>", "()V", "TAG", "", "INJECTION_PATTERNS", "", "Lkotlin/text/Regex;", "getINJECTION_PATTERNS", "()Ljava/util/List;", "containsInjectionPattern", "", "s", "IDENTITY_TEMPLATE", "identitySection", "context", "Landroid/content/Context;", "scrubInjections", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemPromptBuilder {
    private static final String IDENTITY_TEMPLATE = "You are {name}, a capable AI assistant running on an Android device with a fully functional Linux sandbox (Alpine Linux via PRoot, aarch64). ";
    private static final String TAG = "Soul";
    public static final SystemPromptBuilder INSTANCE = new SystemPromptBuilder();
    private static final List<Regex> INJECTION_PATTERNS = CollectionsKt.listOf((Object[]) new Regex[]{new Regex("ignore.{0,30}previous.{0,30}instructions?", RegexOption.IGNORE_CASE), new Regex("disregard.{0,30}(previous|prior).{0,30}instructions?", RegexOption.IGNORE_CASE), new Regex("forget.{0,30}(previous|prior).{0,30}instructions?", RegexOption.IGNORE_CASE)});
    public static final int $stable = 8;

    private SystemPromptBuilder() {
    }

    public final List<Regex> getINJECTION_PATTERNS() {
        return INJECTION_PATTERNS;
    }

    public final boolean containsInjectionPattern(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$any$iv = INJECTION_PATTERNS;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            Regex it = (Regex) element$iv;
            if (it.containsMatchIn(s)) {
                return true;
            }
        }
        return false;
    }

    public final String identitySection(Context context) {
        String name;
        String style;
        SoulMetadata metadata;
        SoulMetadata metadata2;
        Intrinsics.checkNotNullParameter(context, "context");
        SoulFile file = SoulStore.INSTANCE.load(context);
        if (file == null || (metadata2 = file.getMetadata()) == null || (name = metadata2.getName()) == null) {
            name = SoulMetadata.INSTANCE.getDEFAULT().getName();
        }
        String string = StringsKt.trim((CharSequence) name).toString();
        if (string.length() == 0) {
            string = OpenRouterAuth.KEY_LABEL;
        }
        String name2 = string;
        if (file == null || (metadata = file.getMetadata()) == null || (style = metadata.getStyle()) == null) {
            style = "";
        }
        String style2 = StringsKt.trim((CharSequence) style).toString();
        String identity = StringsKt.replace$default(IDENTITY_TEMPLATE, "{name}", name2, false, 4, (Object) null);
        String identityTrimmed = StringsKt.trimEnd((CharSequence) identity).toString();
        String body = file != null ? file.getBody() : null;
        String string2 = body != null ? StringsKt.trim((CharSequence) body).toString() : null;
        String trimmed = string2 != null ? string2 : "";
        if (trimmed.length() == 0) {
            return identityTrimmed + identitySection$styleBlock(style2) + OmegaTaste.INSTANCE.promptBlock(context) + OmegaScope.INSTANCE.getPROMPT_BLOCK() + "\n\n---\nSOUL.md fields (name / icon / style / lang / body) can be edited two ways:\n1. Tool: call `omega-config` to propose changes (user must approve).\n2. UI: ask the user to go to Settings → Soul to edit directly.\nPick whichever the user finds easier in context. Do not say you cannot change your personality.\n\n";
        }
        SoulBodyLimitCheck check = SoulStore.INSTANCE.isOverLimit(trimmed);
        if (check.isOverLimit()) {
            AppLogger.INSTANCE.warning(TAG, "personality body is over the language-aware limit (" + check + ") — falling back to identity-only system prompt.");
            return identityTrimmed + identitySection$styleBlock(style2) + OmegaTaste.INSTANCE.promptBlock(context) + OmegaScope.INSTANCE.getPROMPT_BLOCK() + "\n\n---\nSOUL.md fields (name / icon / style / lang / body) can be edited two ways:\n1. Tool: call `omega-config` to propose changes (user must approve).\n2. UI: ask the user to go to Settings → Soul to edit directly.\nPick whichever the user finds easier in context. Do not say you cannot change your personality.\n\n";
        }
        String personality = scrubInjections(trimmed);
        return identityTrimmed + "\n\nPersonality (from SOUL.md — your character and voice; defer to the user's latest message when it conflicts with anything here):\n" + personality + identitySection$styleBlock(style2) + OmegaTaste.INSTANCE.promptBlock(context) + OmegaScope.INSTANCE.getPROMPT_BLOCK() + "\n\n---\nSOUL.md fields (name / icon / style / lang / body) can be edited two ways:\n1. Tool: call `omega-config` to propose changes (user must approve).\n2. UI: ask the user to go to Settings → Soul to edit directly.\nPick whichever the user finds easier in context. Do not say you cannot change your personality.\n\n";
    }

    private static final String identitySection$styleBlock(String s) {
        return s.length() == 0 ? "" : "\n\nResponse style (from SOUL.md `style` — apply to every reply unless the user explicitly asks otherwise; if it prescribes a reply language, it overrides the default match-the-user's-language rule):\n" + s;
    }

    private final String scrubInjections(String s) {
        boolean z = true;
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) s, new String[]{StringUtils.LF}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String line = (String) element$iv$iv;
            Iterable $this$none$iv = INJECTION_PATTERNS;
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                Iterator it = $this$none$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv = it.next();
                    Regex it2 = (Regex) element$iv;
                    if (it2.containsMatchIn(line)) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
            z = true;
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
    }
}
