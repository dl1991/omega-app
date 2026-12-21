package com.openminis.app.ui.chat;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.TextSnippetKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PastedTextBuffer.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a.\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u001a4\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u001a\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0016\u001a#\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u001bH\u0007¢\u0006\u0002\u0010\u001c\u001a#\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001bH\u0003¢\u0006\u0002\u0010\u001c\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"PLACEHOLDER_REGEX", "Lkotlin/text/Regex;", "expandPastePlaceholders", "Lkotlin/Pair;", "", "", "", "text", "buffer", "", "Lcom/openminis/app/ui/chat/PastedText;", "splitPastePlaceholders", "Lcom/openminis/app/ui/chat/PasteChunk;", "PASTE_AS_FILE_THRESHOLD", "isLongPastedText", "", "inserted", "foldLongPasteIfNeeded", "Landroidx/compose/ui/text/input/TextFieldValue;", "old", "new", "stash", "Lkotlin/Function1;", "PastedTextChip", "", "pasted", "onRemove", "Lkotlin/Function0;", "(Lcom/openminis/app/ui/chat/PastedText;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PastedTextPreviewDialog", "onDismiss", "app_githubDebug", "showPreview"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class PastedTextBufferKt {
    public static final int PASTE_AS_FILE_THRESHOLD = 15000;
    private static final Regex PLACEHOLDER_REGEX = new Regex("\\[[Pp]asted#(\\d+)]");

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PastedTextChip$lambda$17(PastedText pastedText, Function0 function0, int i, Composer composer, int i2) {
        PastedTextChip(pastedText, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PastedTextPreviewDialog$lambda$18(PastedText pastedText, Function0 function0, int i, Composer composer, int i2) {
        PastedTextPreviewDialog(pastedText, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Pair<String, Set<Integer>> expandPastePlaceholders(String text, List<PastedText> list) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(list, "buffer");
        if ((text.length() == 0) || list.isEmpty()) {
            return TuplesKt.to(text, SetsKt.emptySet());
        }
        List<PastedText> $this$associateBy$iv = list;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            PastedText it = (PastedText) element$iv$iv;
            destination$iv$iv.put(Integer.valueOf(it.getId()), element$iv$iv);
        }
        Set consumed = new LinkedHashSet();
        StringBuilder out = new StringBuilder(text.length());
        int cursor = 0;
        for (MatchResult match : Regex.findAll$default(PLACEHOLDER_REGEX, text, 0, 2, (Object) null)) {
            Integer id = StringsKt.toIntOrNull((String) match.getGroupValues().get(1));
            if (id != null) {
                int it2 = id.intValue();
                PastedText entry = (PastedText) destination$iv$iv.get(Integer.valueOf(it2));
                if (entry != null) {
                    out.append((CharSequence) text, cursor, match.getRange().getFirst());
                    out.append(entry.getText());
                    cursor = match.getRange().getLast() + 1;
                    consumed.add(Integer.valueOf(entry.getId()));
                }
            }
        }
        if (consumed.isEmpty()) {
            return TuplesKt.to(text, SetsKt.emptySet());
        }
        out.append((CharSequence) text, cursor, text.length());
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return TuplesKt.to(string, consumed);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0132  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ad  */
    public static final Pair<List<PasteChunk>, Set<Integer>> splitPastePlaceholders(String text, List<PastedText> list) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(list, "buffer");
        if ((text.length() == 0) || list.isEmpty()) {
            Iterable $this$filterNot$iv = CollectionsKt.listOf(new PasteChunk.Text(text));
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNot$iv) {
                PasteChunk it = (PasteChunk) element$iv$iv;
                if (!(it instanceof PasteChunk.Text)) {
                    z = false;
                } else if (((PasteChunk.Text) it).getValue().length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$filterNot$iv2 = SetsKt.emptySet();
            return TuplesKt.to((List) destination$iv$iv, $this$filterNot$iv2);
        }
        List<PastedText> $this$associateBy$iv = list;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv2 : $this$associateBy$iv) {
            destination$iv$iv2.put(Integer.valueOf(((PastedText) element$iv$iv2).getId()), element$iv$iv2);
        }
        Set consumed = new LinkedHashSet();
        List chunks = new ArrayList();
        int cursor = 0;
        for (MatchResult match : Regex.findAll$default(PLACEHOLDER_REGEX, text, 0, 2, (Object) null)) {
            Integer id = StringsKt.toIntOrNull((String) match.getGroupValues().get(1));
            if (id != null && destination$iv$iv2.containsKey(id)) {
                String before = text.substring(cursor, match.getRange().getFirst());
                Intrinsics.checkNotNullExpressionValue(before, "substring(...)");
                if (before.length() > 0) {
                    chunks.add(new PasteChunk.Text(before));
                }
                chunks.add(new PasteChunk.Pasted(id.intValue()));
                cursor = match.getRange().getLast() + 1;
                consumed.add(id);
            }
        }
        if (consumed.isEmpty()) {
            Iterable $this$filterNot$iv3 = CollectionsKt.listOf(new PasteChunk.Text(text));
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : $this$filterNot$iv3) {
                PasteChunk it2 = (PasteChunk) element$iv$iv3;
                if (!(it2 instanceof PasteChunk.Text)) {
                    z2 = false;
                } else if (((PasteChunk.Text) it2).getValue().length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
            }
            return TuplesKt.to((List) destination$iv$iv3, SetsKt.emptySet());
        }
        String tail = text.substring(cursor);
        Intrinsics.checkNotNullExpressionValue(tail, "substring(...)");
        if (tail.length() > 0) {
            chunks.add(new PasteChunk.Text(tail));
        }
        return TuplesKt.to(chunks, consumed);
    }

    public static final boolean isLongPastedText(String inserted) {
        int count$iv;
        Intrinsics.checkNotNullParameter(inserted, "inserted");
        String $this$count$iv = inserted;
        int count$iv2 = 0;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= $this$count$iv.length()) {
                break;
            }
            char element$iv = $this$count$iv.charAt(i);
            if (!('A' <= element$iv && element$iv < '[')) {
                if (!('a' <= element$iv && element$iv < '{')) {
                    z = false;
                }
            }
            if (z) {
                count$iv2++;
            }
            i++;
        }
        int asciiLetters = count$iv2;
        boolean englishDominant = asciiLetters > inserted.length() / 2;
        if (!englishDominant) {
            return inserted.length() > 1200;
        }
        Iterable<String> $this$count$iv2 = StringsKt.split$default(inserted, new char[]{' ', '\n', '\t', '\r'}, false, 0, 6, (Object) null);
        if (($this$count$iv2 instanceof Collection) && ((Collection) $this$count$iv2).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (String it : $this$count$iv2) {
                if ((it.length() > 0) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return count$iv > 1000;
    }

    public static final TextFieldValue foldLongPasteIfNeeded(TextFieldValue old, TextFieldValue textFieldValue, Function1<? super String, String> function1) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(textFieldValue, "new");
        Intrinsics.checkNotNullParameter(function1, "stash");
        String oldText = old.getText();
        String newText = textFieldValue.getText();
        int delta = newText.length() - oldText.length();
        if (delta <= 0) {
            return textFieldValue;
        }
        int prefix = 0;
        int maxPrefix = Math.min(oldText.length(), newText.length());
        while (prefix < maxPrefix && oldText.charAt(prefix) == newText.charAt(prefix)) {
            prefix++;
        }
        int suffix = 0;
        int maxSuffix = Math.min(oldText.length() - prefix, newText.length() - prefix);
        while (suffix < maxSuffix && oldText.charAt((oldText.length() - 1) - suffix) == newText.charAt((newText.length() - 1) - suffix)) {
            suffix++;
        }
        int insertedStart = prefix;
        int insertedEnd = newText.length() - suffix;
        if (insertedEnd <= insertedStart) {
            return textFieldValue;
        }
        String inserted = newText.substring(insertedStart, insertedEnd);
        Intrinsics.checkNotNullExpressionValue(inserted, "substring(...)");
        if (!isLongPastedText(inserted)) {
            return textFieldValue;
        }
        String marker = (String) function1.invoke(inserted);
        String strSubstring = newText.substring(0, insertedStart);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = newText.substring(insertedEnd);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String folded = strSubstring + marker + strSubstring2;
        int caret = marker.length() + insertedStart;
        return new TextFieldValue(folded, TextRangeKt.TextRange(caret), (TextRange) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:61:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:72:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:75:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x070b  */
    /* JADX WARN: Code duplicated, block: B:93:0x072b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0747  */
    public static final void PastedTextChip(final PastedText pasted, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        MeasurePolicy measurePolicy$iv;
        boolean invalid$iv;
        Object it$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean invalid$iv2;
        Object it$iv2;
        Intrinsics.checkNotNullParameter(pasted, "pasted");
        Intrinsics.checkNotNullParameter(function0, "onRemove");
        Composer $composer2 = $composer.startRestartGroup(-64810600);
        ComposerKt.sourceInformation($composer2, "C(PastedTextChip)P(1)383@16634L45,385@16729L2377,442@19192L23,442@19139L77:PastedTextBuffer.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(pasted) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-64810600, $dirty2, -1, "com.openminis.app.ui.chat.PastedTextChip (PastedTextBuffer.kt:382)");
            }
            int id = pasted.getId();
            $composer2.startReplaceGroup(-1946762967);
            ComposerKt.sourceInformation($composer2, "CC(remember):PastedTextBuffer.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(id);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv3 = value$iv;
            }
            final MutableState showPreview$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8));
            Modifier modifier$iv = SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(72), Dp.constructor-impl(70));
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i2 = ((6 >> 6) & 112) | 6;
                BoxScope $this$PastedTextChip_u24lambda_u2414 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 2042458156, "C391@16990L11,392@17059L10,393@17125L22,386@16800L1503,426@18600L11,427@18666L10,422@18451L649:PastedTextBuffer.kt#6dln9g");
                Modifier modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU(ClipKt.clip(SizeKt.size-3ABfNKs($this$PastedTextChip_u24lambda_u2414.align(Modifier.Companion, Alignment.Companion.getBottomStart()), Dp.constructor-impl(64)), shape), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), shape), Dp.constructor-impl(1), ChatColorsKt.getChatColors($composer2, 0).getThumbnailBorder-0d7_KjU(), shape);
                $composer2.startReplaceGroup(204441201);
                ComposerKt.sourceInformation($composer2, "CC(remember):PastedTextBuffer.kt#9igjgp");
                invalid$iv = $composer2.changed(showPreview$delegate);
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.PastedTextBufferKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return PastedTextBufferKt.PastedTextChip$lambda$14$lambda$11$lambda$10(showPreview$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv$iv = ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null);
                Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical center = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv2 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 97185791, "C403@17640L11,397@17291L441,406@17745L40,409@17882L10,410@17966L11,407@17798L234,415@18137L10,416@18220L11,413@18045L248:PastedTextBuffer.kt#6dln9g");
                IconKt.Icon-ww6aTOc(TextSnippetKt.getTextSnippet(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer2, 6);
                TextKt.Text--4IGK_g("#" + pasted.getId(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 3072, 57338);
                TextKt.Text--4IGK_g(String.valueOf(pasted.getText().length()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 3072, 57338);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifier$iv2 = ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs($this$PastedTextChip_u24lambda_u2414.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface-0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), Dp.constructor-impl((float) 0.5d), ChatColorsKt.getChatColors($composer2, 0).getThumbnailBorder-0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
                Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer2.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 98721190, "C435@18986L11,432@18863L227:PastedTextBuffer.kt#6dln9g");
                IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(13)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (PastedTextChip$lambda$8(showPreview$delegate)) {
                    $composer2.startReplaceGroup(-1946681133);
                    ComposerKt.sourceInformation($composer2, "CC(remember):PastedTextBuffer.kt#9igjgp");
                    invalid$iv2 = $composer2.changed(showPreview$delegate);
                    it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.PastedTextBufferKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return PastedTextBufferKt.PastedTextChip$lambda$16$lambda$15(showPreview$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv2 = value$iv3;
                    }
                    $composer2.endReplaceGroup();
                    PastedTextPreviewDialog(pasted, (Function0) it$iv2, $composer2, $dirty2 & 14);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i8 = ((6 >> 6) & 112) | 6;
            BoxScope $this$PastedTextChip_u24lambda_u2415 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 2042458156, "C391@16990L11,392@17059L10,393@17125L22,386@16800L1503,426@18600L11,427@18666L10,422@18451L649:PastedTextBuffer.kt#6dln9g");
            Modifier modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU(ClipKt.clip(SizeKt.size-3ABfNKs($this$PastedTextChip_u24lambda_u2415.align(Modifier.Companion, Alignment.Companion.getBottomStart()), Dp.constructor-impl(64)), shape), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), shape), Dp.constructor-impl(1), ChatColorsKt.getChatColors($composer2, 0).getThumbnailBorder-0d7_KjU(), shape);
            $composer2.startReplaceGroup(204441201);
            ComposerKt.sourceInformation($composer2, "CC(remember):PastedTextBuffer.kt#9igjgp");
            invalid$iv = $composer2.changed(showPreview$delegate);
            it$iv = $composer2.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.PastedTextBufferKt$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return PastedTextBufferKt.PastedTextChip$lambda$14$lambda$11$lambda$10(showPreview$delegate);
                }
            };
            $composer2.updateRememberedValue(value$iv4);
            it$iv = value$iv4;
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv2 = ClickableKt.clickable-oSLSa3U$default(modifier2, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null);
            Alignment.Horizontal centerHorizontally2 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical center2 = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(center2, centerHorizontally2, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv4 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i10 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 97185791, "C403@17640L11,397@17291L441,406@17745L40,409@17882L10,410@17966L11,407@17798L234,415@18137L10,416@18220L11,413@18045L248:PastedTextBuffer.kt#6dln9g");
            IconKt.Icon-ww6aTOc(TextSnippetKt.getTextSnippet(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer2, 6);
            TextKt.Text--4IGK_g("#" + pasted.getId(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 3072, 57338);
            TextKt.Text--4IGK_g(String.valueOf(pasted.getText().length()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 3072, 57338);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier$iv3 = ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs($this$PastedTextChip_u24lambda_u2415.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface-0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), Dp.constructor-impl((float) 0.5d), ChatColorsKt.getChatColors($composer2, 0).getThumbnailBorder-0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv5 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer2.createNode(factory$iv$iv$iv6);
            } else {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i12 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 98721190, "C435@18986L11,432@18863L227:PastedTextBuffer.kt#6dln9g");
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(13)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (PastedTextChip$lambda$8(showPreview$delegate)) {
                $composer2.startReplaceGroup(-1946681133);
                ComposerKt.sourceInformation($composer2, "CC(remember):PastedTextBuffer.kt#9igjgp");
                invalid$iv2 = $composer2.changed(showPreview$delegate);
                it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.PastedTextBufferKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return PastedTextBufferKt.PastedTextChip$lambda$16$lambda$15(showPreview$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv2 = value$iv5;
                } else {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.PastedTextBufferKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return PastedTextBufferKt.PastedTextChip$lambda$16$lambda$15(showPreview$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv2 = value$iv6;
                }
                $composer2.endReplaceGroup();
                PastedTextPreviewDialog(pasted, (Function0) it$iv2, $composer2, $dirty2 & 14);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.PastedTextBufferKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return PastedTextBufferKt.PastedTextChip$lambda$17(pasted, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean PastedTextChip$lambda$8(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void PastedTextChip$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PastedTextChip$lambda$14$lambda$11$lambda$10(MutableState $showPreview$delegate) {
        PastedTextChip$lambda$9($showPreview$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PastedTextChip$lambda$16$lambda$15(MutableState $showPreview$delegate) {
        PastedTextChip$lambda$9($showPreview$delegate, false);
        return Unit.INSTANCE;
    }

    private static final void PastedTextPreviewDialog(final PastedText pasted, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-2030711988);
        ComposerKt.sourceInformation($composer2, "C(PastedTextPreviewDialog)P(1)465@20118L1793,465@20081L1830:PastedTextBuffer.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(pasted) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2030711988, $dirty2, -1, "com.openminis.app.ui.chat.PastedTextPreviewDialog (PastedTextBuffer.kt:464)");
            }
            AndroidDialog_androidKt.Dialog(function0, (DialogProperties) null, ComposableLambdaKt.rememberComposableLambda(-664160299, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.PastedTextBufferKt.PastedTextPreviewDialog.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C468@20246L11,470@20312L1593,466@20128L1777:PastedTextBuffer.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-664160299, $changed2, -1, "com.openminis.app.ui.chat.PastedTextPreviewDialog.<anonymous> (PastedTextBuffer.kt:466)");
                        }
                        Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM());
                        long j = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface-0d7_KjU();
                        float f = Dp.constructor-impl(6);
                        final PastedText pastedText = pasted;
                        final Function0<Unit> function1 = function0;
                        SurfaceKt.Surface-T9BRK9s((Modifier) null, shape, j, 0L, f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(537313754, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.PastedTextBufferKt.PastedTextPreviewDialog.1.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                Function0 factory$iv$iv$iv;
                                ComposerKt.sourceInformation($composer4, "C471@20326L1569:PastedTextBuffer.kt#6dln9g");
                                if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(537313754, $changed3, -1, "com.openminis.app.ui.chat.PastedTextPreviewDialog.<anonymous>.<anonymous> (PastedTextBuffer.kt:471)");
                                    }
                                    Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20));
                                    PastedText pastedText2 = pastedText;
                                    Function0<Unit> function2 = function1;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                    int $changed$iv$iv = (6 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                    CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                                    Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer4.startReusableNode();
                                    if ($composer4.getInserting()) {
                                        $composer4.createNode(factory$iv$iv$iv2);
                                    } else {
                                        $composer4.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                                    }
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                    int i = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                    int i2 = ((6 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 919488752, "C474@20513L10,475@20578L11,472@20387L231,479@20723L10,480@20787L11,486@21142L21,477@20635L548,488@21200L681:PastedTextBuffer.kt#6dln9g");
                                    TextKt.Text--4IGK_g(pastedText2.getPlaceholder() + "  ·  " + pastedText2.getText().length(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getTitleSmall(), $composer4, 0, 0, 65530);
                                    TextKt.Text--4IGK_g(pastedText2.getText(), ScrollKt.verticalScroll$default(SizeKt.heightIn-VpY3zN4$default(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), 0.0f, Dp.constructor-impl(420), 1, (Object) null), ScrollKt.rememberScrollState(0, $composer4, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 0, 65528);
                                    Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getEnd();
                                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                    int $changed$iv$iv2 = (54 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                    CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                                    Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer4.startReusableNode();
                                    if ($composer4.getInserting()) {
                                        factory$iv$iv$iv = factory$iv$iv$iv3;
                                        $composer4.createNode(factory$iv$iv$iv);
                                    } else {
                                        factory$iv$iv$iv = factory$iv$iv$iv3;
                                        $composer4.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                                    }
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScope rowScope = RowScopeInstance.INSTANCE;
                                    int i4 = ((54 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 556967598, "C498@21742L121:PastedTextBuffer.kt#6dln9g");
                                    ButtonKt.TextButton(function2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PastedTextBufferKt.INSTANCE.m443getLambda1$app_githubDebug(), $composer4, 805306368, 510);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    $composer4.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    $composer4.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 12607488, 105);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty2 >> 3) & 14) | 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.PastedTextBufferKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return PastedTextBufferKt.PastedTextPreviewDialog$lambda$18(pasted, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
