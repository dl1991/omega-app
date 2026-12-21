package com.openminis.app.ui.chat;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.BuildKt;
import androidx.compose.material.icons.outlined.ExtensionKt;
import com.openminis.app.R;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ChatViewModelSlashExt.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0000\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\b\u001a\u00020\u0007*\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\n\u001a\u00020\u0007*\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H\u0000\u001a\f\u0010\u000b\u001a\u00020\u0005*\u00020\u0003H\u0000\u001a\u0014\u0010\f\u001a\u00020\u0005*\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0000¨\u0006\u000f"}, d2 = {"filteredSlashCommands", "", "Lcom/openminis/app/ui/chat/SlashCommand;", "Lcom/openminis/app/ui/chat/ChatViewModel;", "updateSlashMenuState", "", "text", "", "showSlashMenuOverInput", "currentInput", "dismissSlashMenu", "endSlashSessionForSend", "slashMenuSetSelectedIndex", "index", "", "app_githubDebug"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ChatViewModelSlashExtKt {
    /* JADX WARN: Code duplicated, block: B:100:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:101:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:103:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:104:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:107:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:109:0x0402  */
    /* JADX WARN: Code duplicated, block: B:137:0x0405 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x025a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final List<SlashCommand> filteredSlashCommands(ChatViewModel $this$filteredSlashCommands) {
        List skillRows;
        List mcpRows;
        List<SlashCommand> listPlus;
        boolean z;
        Collection destination$iv$iv;
        String lowerCase;
        StateFlow servers;
        Iterable iterable;
        StateFlow skills;
        Iterable iterable2;
        Intrinsics.checkNotNullParameter($this$filteredSlashCommands, "<this>");
        String filter = ((String) $this$filteredSlashCommands.get_slashFilter$app_githubDebug().getValue()).toLowerCase(Locale.ROOT);
        String str = "toLowerCase(...)";
        Intrinsics.checkNotNullExpressionValue(filter, "toLowerCase(...)");
        Iterable $this$map$iv = $this$filteredSlashCommands.getAvailableSlashCommands$app_githubDebug();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SlashCommand cmd = (SlashCommand) item$iv$iv;
            String id = cmd.getId();
            switch (id.hashCode()) {
                case -1077756671:
                    if (id.equals(Routes.MEMORY)) {
                        String string = $this$filteredSlashCommands.getContext().getString(((Boolean) $this$filteredSlashCommands.get_memoryEnabled$app_githubDebug().getValue()).booleanValue() ? R.string.slash_memory_writes_on : R.string.slash_memory_writes_off);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        cmd = SlashCommand.copy$default(cmd, null, null, null, string, false, false, 55, null);
                    }
                    break;
                case 94746189:
                    if (id.equals("clear")) {
                        String string2 = $this$filteredSlashCommands.getContext().getString(R.string.slash_clear_subtitle);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        cmd = SlashCommand.copy$default(cmd, null, null, null, string2, false, false, 55, null);
                    }
                    break;
                case 950483747:
                    if (id.equals("compact")) {
                        String string3 = $this$filteredSlashCommands.getContext().getString(R.string.slash_compact_subtitle);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        cmd = SlashCommand.copy$default(cmd, null, null, null, string3, false, false, 55, null);
                    }
                    break;
                case 1224578480:
                    if (id.equals("thinking")) {
                        String string4 = !$this$filteredSlashCommands.getCurrentModelSupportsReasoning() ? $this$filteredSlashCommands.getContext().getString(R.string.slash_thinking_unsupported) : $this$filteredSlashCommands.getContext().getString(R.string.slash_thinking_subtitle, ThinkingLevelLocalizedKt.localizedName((ThinkingLevel) $this$filteredSlashCommands.get_thinkingLevel$app_githubDebug().getValue(), $this$filteredSlashCommands.getContext()));
                        Intrinsics.checkNotNull(string4);
                        cmd = SlashCommand.copy$default(cmd, null, null, null, string4, false, false, 55, null);
                    }
                    break;
                default:
                    break;
            }
            destination$iv$iv2.add(cmd);
        }
        List base = (List) destination$iv$iv2;
        String sid = $this$filteredSlashCommands.getActiveSessionId$app_githubDebug();
        SkillRepository skillRepository = $this$filteredSlashCommands.getSkillRepository();
        if (skillRepository == null || (skills = skillRepository.getSkills()) == null || (iterable2 = (List) skills.getValue()) == null) {
            skillRows = CollectionsKt.emptyList();
        } else {
            Iterable $this$filter$iv = iterable2;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                SkillRepository.Skill it = (SkillRepository.Skill) element$iv$iv;
                if ($this$filteredSlashCommands.getSkillRepository().isEnabledForSession(it.getId(), sid)) {
                    destination$iv$iv3.add(element$iv$iv);
                }
            }
            Iterable $this$sortedBy$iv = CollectionsKt.sortedWith((List) destination$iv$iv3, new Comparator() { // from class: com.openminis.app.ui.chat.ChatViewModelSlashExtKt$filteredSlashCommands$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    SkillRepository.Skill it2 = (SkillRepository.Skill) t;
                    String lowerCase2 = it2.getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    SkillRepository.Skill it3 = (SkillRepository.Skill) t2;
                    String lowerCase3 = it3.getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase2, lowerCase3);
                }
            });
            if ($this$sortedBy$iv != null) {
                Iterable $this$map$iv2 = $this$sortedBy$iv;
                int $i$f$map = 0;
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    SkillRepository.Skill skill = (SkillRepository.Skill) item$iv$iv2;
                    String trimmed = StringsKt.trim(skill.getDescription()).toString();
                    String sub = trimmed.length() > 0 ? trimmed : "Skill · v" + skill.getVersion();
                    destination$iv$iv4.add(new SlashCommand("skill:" + skill.getId(), ExtensionKt.getExtension(Icons.Outlined.INSTANCE), skill.getName(), sub, true, false, 32, null));
                    $this$map$iv2 = $this$map$iv2;
                    $i$f$map = $i$f$map;
                }
                skillRows = (List) destination$iv$iv4;
            } else {
                skillRows = CollectionsKt.emptyList();
            }
        }
        MCPRepository mcpRepository = $this$filteredSlashCommands.getMcpRepository();
        if (mcpRepository != null && (servers = mcpRepository.getServers()) != null && (iterable = (List) servers.getValue()) != null) {
            Iterable $this$filter$iv2 = iterable;
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                MCPRepository.MCPServerConfig it2 = (MCPRepository.MCPServerConfig) element$iv$iv2;
                if ($this$filteredSlashCommands.getMcpRepository().isEnabledForSession(it2.getId(), sid)) {
                    destination$iv$iv5.add(element$iv$iv2);
                }
            }
            Iterable $this$sortedBy$iv2 = CollectionsKt.sortedWith((List) destination$iv$iv5, new Comparator() { // from class: com.openminis.app.ui.chat.ChatViewModelSlashExtKt$filteredSlashCommands$$inlined$sortedBy$2
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    MCPRepository.MCPServerConfig it3 = (MCPRepository.MCPServerConfig) t;
                    String lowerCase2 = it3.getId().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    MCPRepository.MCPServerConfig it4 = (MCPRepository.MCPServerConfig) t2;
                    String lowerCase3 = it4.getId().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase2, lowerCase3);
                }
            });
            if ($this$sortedBy$iv2 != null) {
                Iterable $this$map$iv3 = $this$sortedBy$iv2;
                int $i$f$map2 = 0;
                Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                for (Object item$iv$iv3 : $this$map$iv3) {
                    MCPRepository.MCPServerConfig server = (MCPRepository.MCPServerConfig) item$iv$iv3;
                    String note = server.getNote();
                    String note2 = note != null ? StringsKt.trim(note).toString() : null;
                    if (note2 == null) {
                        note2 = "";
                    }
                    String sid2 = sid;
                    String sub2 = note2.length() > 0 ? "[mcp] " + note2 : "[mcp] " + server.getTransportSummary();
                    destination$iv$iv6.add(new SlashCommand("mcp:" + server.getId(), BuildKt.getBuild(Icons.Outlined.INSTANCE), server.getId(), sub2, false, true, 16, null));
                    sid = sid2;
                    $this$map$iv3 = $this$map$iv3;
                    $i$f$map2 = $i$f$map2;
                }
                mcpRows = (List) destination$iv$iv6;
            }
            listPlus = CollectionsKt.plus(CollectionsKt.plus(base, skillRows), mcpRows);
            if (filter.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return listPlus;
            }
            List<SlashCommand> $this$filter$iv3 = listPlus;
            destination$iv$iv = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                SlashCommand it3 = (SlashCommand) element$iv$iv3;
                List skillRows2 = skillRows;
                lowerCase = it3.getTitle().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, str);
                String filter2 = filter;
                String str2 = str;
                List base2 = base;
                if (StringsKt.contains$default(lowerCase, filter, false, 2, (Object) null)) {
                    destination$iv$iv.add(element$iv$iv3);
                }
                skillRows = skillRows2;
                base = base2;
                filter = filter2;
                str = str2;
            }
            return (List) destination$iv$iv;
        }
        mcpRows = CollectionsKt.emptyList();
        listPlus = CollectionsKt.plus(CollectionsKt.plus(base, skillRows), mcpRows);
        if (filter.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return listPlus;
        }
        List<SlashCommand> $this$filter$iv4 = listPlus;
        destination$iv$iv = new ArrayList();
        while (r11.hasNext()) {
            SlashCommand it4 = (SlashCommand) element$iv$iv3;
            List skillRows3 = skillRows;
            lowerCase = it4.getTitle().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, str);
            String filter3 = filter;
            String str3 = str;
            List base3 = base;
            if (StringsKt.contains$default(lowerCase, filter, false, 2, (Object) null)) {
                destination$iv$iv.add(element$iv$iv3);
            }
            skillRows = skillRows3;
            base = base3;
            filter = filter3;
            str = str3;
        }
        return (List) destination$iv$iv;
    }

    public static final void updateSlashMenuState(ChatViewModel $this$updateSlashMenuState, String text) {
        Intrinsics.checkNotNullParameter($this$updateSlashMenuState, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        int i = -1;
        if ($this$updateSlashMenuState.getSavedInputBeforeSlash() == null) {
            boolean starts = StringsKt.startsWith$default(text, "/", false, 2, (Object) null);
            boolean starts2 = starts || StringsKt.startsWith$default(text, "／", false, 2, (Object) null);
            if (!starts2 || StringsKt.contains$default(text, "\n", false, 2, (Object) null) || text.length() >= 30) {
                $this$updateSlashMenuState.get_showSlashMenu$app_githubDebug().setValue(false);
                $this$updateSlashMenuState.get_slashMenuSelectedIndex$app_githubDebug().setValue(-1);
                return;
            } else {
                $this$updateSlashMenuState.get_showSlashMenu$app_githubDebug().setValue(true);
                $this$updateSlashMenuState.get_slashFilter$app_githubDebug().setValue(StringsKt.drop(text, 1));
                $this$updateSlashMenuState.get_slashMenuSelectedIndex$app_githubDebug().setValue(-1);
                return;
            }
        }
        boolean starts3 = StringsKt.startsWith$default(text, "/", false, 2, (Object) null) || StringsKt.startsWith$default(text, "／", false, 2, (Object) null);
        if (!starts3) {
            $this$updateSlashMenuState.setSavedInputBeforeSlash$app_githubDebug(null);
            $this$updateSlashMenuState.get_showSlashMenu$app_githubDebug().setValue(false);
            $this$updateSlashMenuState.get_slashMenuSelectedIndex$app_githubDebug().setValue(-1);
            return;
        }
        String afterSlash = StringsKt.drop(text, 1);
        String $this$indexOfFirst$iv = afterSlash;
        int length = $this$indexOfFirst$iv.length();
        for (int index$iv = 0; index$iv < length; index$iv++) {
            if (CharsKt.isWhitespace($this$indexOfFirst$iv.charAt(index$iv))) {
                i = index$iv;
                break;
            }
        }
        int it = i;
        if (it < 0) {
            it = afterSlash.length();
        }
        MutableStateFlow<String> mutableStateFlow = $this$updateSlashMenuState.get_slashFilter$app_githubDebug();
        String strSubstring = afterSlash.substring(0, it);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        mutableStateFlow.setValue(strSubstring);
        $this$updateSlashMenuState.get_showSlashMenu$app_githubDebug().setValue(true);
        $this$updateSlashMenuState.get_slashMenuSelectedIndex$app_githubDebug().setValue(-1);
    }

    public static final String showSlashMenuOverInput(ChatViewModel $this$showSlashMenuOverInput, String currentInput) {
        Intrinsics.checkNotNullParameter($this$showSlashMenuOverInput, "<this>");
        Intrinsics.checkNotNullParameter(currentInput, "currentInput");
        String trimmed = StringsKt.trim(currentInput).toString();
        if (StringsKt.startsWith$default(currentInput, "/", false, 2, (Object) null) || StringsKt.startsWith$default(currentInput, "／", false, 2, (Object) null)) {
            $this$showSlashMenuOverInput.setSavedInputBeforeSlash$app_githubDebug(null);
            updateSlashMenuState($this$showSlashMenuOverInput, currentInput);
            return currentInput;
        }
        if (trimmed.length() == 0) {
            $this$showSlashMenuOverInput.setSavedInputBeforeSlash$app_githubDebug(null);
            $this$showSlashMenuOverInput.get_showSlashMenu$app_githubDebug().setValue(true);
            $this$showSlashMenuOverInput.get_slashFilter$app_githubDebug().setValue("");
            $this$showSlashMenuOverInput.get_slashMenuSelectedIndex$app_githubDebug().setValue(-1);
            return "/";
        }
        $this$showSlashMenuOverInput.setSavedInputBeforeSlash$app_githubDebug(currentInput);
        $this$showSlashMenuOverInput.get_showSlashMenu$app_githubDebug().setValue(true);
        $this$showSlashMenuOverInput.get_slashFilter$app_githubDebug().setValue("");
        $this$showSlashMenuOverInput.get_slashMenuSelectedIndex$app_githubDebug().setValue(-1);
        $this$showSlashMenuOverInput.get_pendingCaret$app_githubDebug().setValue(1);
        return "/ " + currentInput;
    }

    public static final String dismissSlashMenu(ChatViewModel $this$dismissSlashMenu, String currentInput) {
        Intrinsics.checkNotNullParameter($this$dismissSlashMenu, "<this>");
        Intrinsics.checkNotNullParameter(currentInput, "currentInput");
        String saved = $this$dismissSlashMenu.getSavedInputBeforeSlash();
        $this$dismissSlashMenu.setSavedInputBeforeSlash$app_githubDebug(null);
        $this$dismissSlashMenu.get_showSlashMenu$app_githubDebug().setValue(false);
        $this$dismissSlashMenu.get_slashMenuSelectedIndex$app_githubDebug().setValue(-1);
        if (saved == null) {
            return (StringsKt.startsWith$default(currentInput, "/", false, 2, (Object) null) || StringsKt.startsWith$default(currentInput, "／", false, 2, (Object) null)) ? "" : currentInput;
        }
        $this$dismissSlashMenu.get_pendingCaret$app_githubDebug().setValue(Integer.valueOf(saved.length()));
        return saved;
    }

    public static final void endSlashSessionForSend(ChatViewModel $this$endSlashSessionForSend) {
        Intrinsics.checkNotNullParameter($this$endSlashSessionForSend, "<this>");
        $this$endSlashSessionForSend.setSavedInputBeforeSlash$app_githubDebug(null);
        $this$endSlashSessionForSend.get_showSlashMenu$app_githubDebug().setValue(false);
        $this$endSlashSessionForSend.get_slashMenuSelectedIndex$app_githubDebug().setValue(-1);
        $this$endSlashSessionForSend.get_slashFilter$app_githubDebug().setValue("");
    }

    public static final void slashMenuSetSelectedIndex(ChatViewModel $this$slashMenuSetSelectedIndex, int index) {
        Intrinsics.checkNotNullParameter($this$slashMenuSetSelectedIndex, "<this>");
        $this$slashMenuSetSelectedIndex.get_slashMenuSelectedIndex$app_githubDebug().setValue(Integer.valueOf(index));
    }
}
