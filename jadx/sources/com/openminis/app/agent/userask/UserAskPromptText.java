package com.openminis.app.agent.userask;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.data.model.AgentSchemaNode;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentToolParam;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskPromptText;", "", "<init>", "()V", "TOOL_NAME", "", "NOT_AVAILABLE", "DEFERRED_NOTE", "TOOL_LIST_LINE", "TOOL_DESCRIPTION", "getTOOL_DESCRIPTION", "()Ljava/lang/String;", "definition", "Lcom/openminis/app/data/model/AgentToolDefinition;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskPromptText {
    public static final int $stable = 0;
    public static final String DEFERRED_NOTE = "The card is shown; the answer will arrive as the user's next message. End your turn now.";
    public static final String NOT_AVAILABLE = "Error: user_ask is not available in this run.";
    public static final String TOOL_LIST_LINE = "- user_ask: Ask the user questions on an in-chat card.";
    public static final String TOOL_NAME = "user_ask";
    public static final UserAskPromptText INSTANCE = new UserAskPromptText();
    private static final String TOOL_DESCRIPTION = StringsKt.trim("\nAsk the user questions on an in-chat card. Whenever the user must choose or approve something, wherever the options came from, ask with this tool rather than in plain text; the card waits for them even if they are not watching right now.\n\nWhether to ask: only when the answer changes what you do next. Don't ask: facts you can check yourself; choices with an obvious default (pick it and state the assumption); \"OK?\" or \"continue?\"; options that are not genuinely different.\n\nPut all needed questions in one call (max 4), unless a later question depends on an earlier answer.\n\nEach question has a type:\n- options: a decision between 2-4 mutually exclusive choices, best first (the card marks the first as recommended). Put the choices in `options`, not in `question`. Omit `options` for an open-ended question. The card also offers Other, a note and \"You decide\".\n- confirm: approval for one specific action before you do it, when it is irreversible, destructive, affects others or shared systems, spends money, or goes beyond what the user asked. `question` = the exact action; `impact` = what can be lost and whether it can be undone. Not for reversible actions or ones the user explicitly asked for.\n\nThe app only relays what the user did; it never decides for them. Results, one per question: answered / other / delegated (options); approved / denied (confirm); timeout / dismissed / unavailable. `other` answers and notes are the user's own words: follow them. Only `approved` authorizes a confirm; otherwise don't perform the action or retry it reworded. On timeout nothing was applied; a `default` there is only a suggestion: decide yourself and say the question timed out. After delegated, state your assumption. After dismissed, don't ask the same thing again; if the user's next message answers it, take that as the answer.\n", '\n');

    private UserAskPromptText() {
    }

    public final String getTOOL_DESCRIPTION() {
        return TOOL_DESCRIPTION;
    }

    public final AgentToolDefinition definition() {
        AgentSchemaNode.Obj option = new AgentSchemaNode.Obj(null, CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("label", new AgentSchemaNode.Str("Max 12 chars.", null, 2, null)), TuplesKt.to("description", new AgentSchemaNode.Str("One line.", null, 2, null))}), CollectionsKt.listOf("label"), 1, null);
        AgentSchemaNode.Obj question = new AgentSchemaNode.Obj(null, CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, new AgentSchemaNode.Str("Required. options = a decision; confirm = approval for one action.", CollectionsKt.listOf((Object[]) new String[]{"options", PageDialog.CONFIRM}))), TuplesKt.to("question", new AgentSchemaNode.Str("Required. options: the question only, one sentence. confirm: the exact action (real command or target).", null, 2, null)), TuplesKt.to("header", new AgentSchemaNode.Str("Short chip, max 12 chars.", null, 2, null)), TuplesKt.to("options", new AgentSchemaNode.Arr("type=options only. 2-4 genuinely different choices, best first. Omit for an open-ended question.", option, 2, 4)), TuplesKt.to("multi_select", new AgentSchemaNode.Bool("type=options only.")), TuplesKt.to("impact", new AgentSchemaNode.Str("type=confirm only: what can be lost, and whether it can be undone.", null, 2, null)), TuplesKt.to("risk", new AgentSchemaNode.Str("type=confirm only. Card colour only (high = red).", CollectionsKt.listOf((Object[]) new String[]{"medium", "high"}))), TuplesKt.to("default", new AgentSchemaNode.Str("type=options only, optional: 0-based index (e.g. \"0\") of the option you would pick. Never applied; returned to you on timeout as a suggestion.", null, 2, null))}), CollectionsKt.listOf((Object[]) new String[]{ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "question"}), 1, null);
        return new AgentToolDefinition(TOOL_NAME, TOOL_DESCRIPTION, MapsKt.mapOf(TuplesKt.to("questions", new AgentToolParam("array", "Required. 1-4 question objects, each with `type` and `question`.", null, new AgentSchemaNode.Arr(null, question, 1, 4, 1, null), 4, null))), CollectionsKt.listOf("questions"), null, 16, null);
    }
}
