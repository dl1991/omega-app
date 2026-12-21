package com.openminis.app.ui.chat;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0010J\u0010\u0010\u001f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u0010J\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010#\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u0010J\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u0010J\u0010\u0010'\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b(\u0010\u0010J\u0010\u0010)\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b*\u0010\u0010J\u0010\u0010+\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b,\u0010\u0010J\u0010\u0010-\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b.\u0010\u0010Jt\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u000208HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\u0007\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\t\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\n\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\u000b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0019\u0010\u0010R\u0013\u0010\f\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u001a\u0010\u0010¨\u00069"}, d2 = {"Lcom/openminis/app/ui/chat/MdColors;", "", "text", "Landroidx/compose/ui/graphics/Color;", "codeText", "codeBg", "inlineCodeText", "inlineCodeBg", "link", "blockquote", "divider", "tableBorder", "tableHeaderBg", "<init>", "(JJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getText-0d7_KjU", "()J", "J", "getCodeText-0d7_KjU", "getCodeBg-0d7_KjU", "getInlineCodeText-0d7_KjU", "getInlineCodeBg-0d7_KjU", "getLink-0d7_KjU", "getBlockquote-0d7_KjU", "getDivider-0d7_KjU", "getTableBorder-0d7_KjU", "getTableHeaderBg-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "component6", "component6-0d7_KjU", "component7", "component7-0d7_KjU", "component8", "component8-0d7_KjU", "component9", "component9-0d7_KjU", "component10", "component10-0d7_KjU", "copy", "copy--K518z4", "(JJJJJJJJJJ)Lcom/openminis/app/ui/chat/MdColors;", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class MdColors {
    private final long blockquote;
    private final long codeBg;
    private final long codeText;
    private final long divider;
    private final long inlineCodeBg;
    private final long inlineCodeText;
    private final long link;
    private final long tableBorder;
    private final long tableHeaderBg;
    private final long text;

    public /* synthetic */ MdColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component10-0d7_KjU, reason: not valid java name and from getter */
    public final long getTableHeaderBg() {
        return this.tableHeaderBg;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getCodeText() {
        return this.codeText;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getCodeBg() {
        return this.codeBg;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getInlineCodeText() {
        return this.inlineCodeText;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getInlineCodeBg() {
        return this.inlineCodeBg;
    }

    /* JADX INFO: renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
    public final long getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component7-0d7_KjU, reason: not valid java name and from getter */
    public final long getBlockquote() {
        return this.blockquote;
    }

    /* JADX INFO: renamed from: component8-0d7_KjU, reason: not valid java name and from getter */
    public final long getDivider() {
        return this.divider;
    }

    /* JADX INFO: renamed from: component9-0d7_KjU, reason: not valid java name and from getter */
    public final long getTableBorder() {
        return this.tableBorder;
    }

    /* JADX INFO: renamed from: copy--K518z4, reason: not valid java name */
    public final MdColors m10707copyK518z4(long text, long codeText, long codeBg, long inlineCodeText, long inlineCodeBg, long link, long blockquote, long divider, long tableBorder, long tableHeaderBg) {
        return new MdColors(text, codeText, codeBg, inlineCodeText, inlineCodeBg, link, blockquote, divider, tableBorder, tableHeaderBg, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MdColors)) {
            return false;
        }
        MdColors mdColors = (MdColors) other;
        return Color.m5204equalsimpl0(this.text, mdColors.text) && Color.m5204equalsimpl0(this.codeText, mdColors.codeText) && Color.m5204equalsimpl0(this.codeBg, mdColors.codeBg) && Color.m5204equalsimpl0(this.inlineCodeText, mdColors.inlineCodeText) && Color.m5204equalsimpl0(this.inlineCodeBg, mdColors.inlineCodeBg) && Color.m5204equalsimpl0(this.link, mdColors.link) && Color.m5204equalsimpl0(this.blockquote, mdColors.blockquote) && Color.m5204equalsimpl0(this.divider, mdColors.divider) && Color.m5204equalsimpl0(this.tableBorder, mdColors.tableBorder) && Color.m5204equalsimpl0(this.tableHeaderBg, mdColors.tableHeaderBg);
    }

    public int hashCode() {
        return (((((((((((((((((Color.m5210hashCodeimpl(this.text) * 31) + Color.m5210hashCodeimpl(this.codeText)) * 31) + Color.m5210hashCodeimpl(this.codeBg)) * 31) + Color.m5210hashCodeimpl(this.inlineCodeText)) * 31) + Color.m5210hashCodeimpl(this.inlineCodeBg)) * 31) + Color.m5210hashCodeimpl(this.link)) * 31) + Color.m5210hashCodeimpl(this.blockquote)) * 31) + Color.m5210hashCodeimpl(this.divider)) * 31) + Color.m5210hashCodeimpl(this.tableBorder)) * 31) + Color.m5210hashCodeimpl(this.tableHeaderBg);
    }

    public String toString() {
        return "MdColors(text=" + Color.m5211toStringimpl(this.text) + ", codeText=" + Color.m5211toStringimpl(this.codeText) + ", codeBg=" + Color.m5211toStringimpl(this.codeBg) + ", inlineCodeText=" + Color.m5211toStringimpl(this.inlineCodeText) + ", inlineCodeBg=" + Color.m5211toStringimpl(this.inlineCodeBg) + ", link=" + Color.m5211toStringimpl(this.link) + ", blockquote=" + Color.m5211toStringimpl(this.blockquote) + ", divider=" + Color.m5211toStringimpl(this.divider) + ", tableBorder=" + Color.m5211toStringimpl(this.tableBorder) + ", tableHeaderBg=" + Color.m5211toStringimpl(this.tableHeaderBg) + ")";
    }

    private MdColors(long text, long codeText, long codeBg, long inlineCodeText, long inlineCodeBg, long link, long blockquote, long divider, long tableBorder, long tableHeaderBg) {
        this.text = text;
        this.codeText = codeText;
        this.codeBg = codeBg;
        this.inlineCodeText = inlineCodeText;
        this.inlineCodeBg = inlineCodeBg;
        this.link = link;
        this.blockquote = blockquote;
        this.divider = divider;
        this.tableBorder = tableBorder;
        this.tableHeaderBg = tableHeaderBg;
    }

    /* JADX INFO: renamed from: getText-0d7_KjU, reason: not valid java name */
    public final long m10717getText0d7_KjU() {
        return this.text;
    }

    /* JADX INFO: renamed from: getCodeText-0d7_KjU, reason: not valid java name */
    public final long m10710getCodeText0d7_KjU() {
        return this.codeText;
    }

    /* JADX INFO: renamed from: getCodeBg-0d7_KjU, reason: not valid java name */
    public final long m10709getCodeBg0d7_KjU() {
        return this.codeBg;
    }

    /* JADX INFO: renamed from: getInlineCodeText-0d7_KjU, reason: not valid java name */
    public final long m10713getInlineCodeText0d7_KjU() {
        return this.inlineCodeText;
    }

    /* JADX INFO: renamed from: getInlineCodeBg-0d7_KjU, reason: not valid java name */
    public final long m10712getInlineCodeBg0d7_KjU() {
        return this.inlineCodeBg;
    }

    /* JADX INFO: renamed from: getLink-0d7_KjU, reason: not valid java name */
    public final long m10714getLink0d7_KjU() {
        return this.link;
    }

    /* JADX INFO: renamed from: getBlockquote-0d7_KjU, reason: not valid java name */
    public final long m10708getBlockquote0d7_KjU() {
        return this.blockquote;
    }

    /* JADX INFO: renamed from: getDivider-0d7_KjU, reason: not valid java name */
    public final long m10711getDivider0d7_KjU() {
        return this.divider;
    }

    /* JADX INFO: renamed from: getTableBorder-0d7_KjU, reason: not valid java name */
    public final long m10715getTableBorder0d7_KjU() {
        return this.tableBorder;
    }

    /* JADX INFO: renamed from: getTableHeaderBg-0d7_KjU, reason: not valid java name */
    public final long m10716getTableHeaderBg0d7_KjU() {
        return this.tableHeaderBg;
    }
}
