package com.openminis.app.mibot.design;

import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: MibotUi.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001c\u0010\u0007R\u0013\u0010\u001d\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001e\u0010\u0007R\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010)\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&¨\u0006+"}, d2 = {"Lcom/openminis/app/mibot/design/MibotType;", "", "<init>", "()V", "PageHeader", "Landroidx/compose/ui/unit/TextUnit;", "getPageHeader-XSAIIZE", "()J", "J", "Title", "getTitle-XSAIIZE", "TitleSmall", "getTitleSmall-XSAIIZE", "Body", "getBody-XSAIIZE", "BodyLine", "getBodyLine-XSAIIZE", "Secondary", "getSecondary-XSAIIZE", "SecondaryLine", "getSecondaryLine-XSAIIZE", "Caption", "getCaption-XSAIIZE", "Footnote", "getFootnote-XSAIIZE", "Section", "getSection-XSAIIZE", "Button", "getButton-XSAIIZE", "Hero", "getHero-XSAIIZE", "Family", "Landroidx/compose/ui/text/font/FontFamily;", "getFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "Regular", "Landroidx/compose/ui/text/font/FontWeight;", "getRegular", "()Landroidx/compose/ui/text/font/FontWeight;", "Medium", "getMedium", "Semi", "getSemi", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MibotType {
    public static final int $stable = 0;
    public static final MibotType INSTANCE = new MibotType();
    private static final long PageHeader = TextUnitKt.getSp(20);
    private static final long Title = TextUnitKt.getSp(17);
    private static final long TitleSmall = TextUnitKt.getSp(15);
    private static final long Body = TextUnitKt.getSp(14);
    private static final long BodyLine = TextUnitKt.getSp(20);
    private static final long Secondary = TextUnitKt.getSp(12.5d);
    private static final long SecondaryLine = TextUnitKt.getSp(17);
    private static final long Caption = TextUnitKt.getSp(11);
    private static final long Footnote = TextUnitKt.getSp(11.5d);
    private static final long Section = TextUnitKt.getSp(13);
    private static final long Button = TextUnitKt.getSp(14);
    private static final long Hero = TextUnitKt.getSp(22);
    private static final FontFamily Family = FontFamily.INSTANCE.getDefault();
    private static final FontWeight Regular = FontWeight.INSTANCE.getNormal();
    private static final FontWeight Medium = FontWeight.INSTANCE.getMedium();
    private static final FontWeight Semi = FontWeight.INSTANCE.getSemiBold();

    private MibotType() {
    }

    /* JADX INFO: renamed from: getPageHeader-XSAIIZE, reason: not valid java name */
    public final long m9830getPageHeaderXSAIIZE() {
        return PageHeader;
    }

    /* JADX INFO: renamed from: getTitle-XSAIIZE, reason: not valid java name */
    public final long m9834getTitleXSAIIZE() {
        return Title;
    }

    /* JADX INFO: renamed from: getTitleSmall-XSAIIZE, reason: not valid java name */
    public final long m9835getTitleSmallXSAIIZE() {
        return TitleSmall;
    }

    /* JADX INFO: renamed from: getBody-XSAIIZE, reason: not valid java name */
    public final long m9824getBodyXSAIIZE() {
        return Body;
    }

    /* JADX INFO: renamed from: getBodyLine-XSAIIZE, reason: not valid java name */
    public final long m9825getBodyLineXSAIIZE() {
        return BodyLine;
    }

    /* JADX INFO: renamed from: getSecondary-XSAIIZE, reason: not valid java name */
    public final long m9831getSecondaryXSAIIZE() {
        return Secondary;
    }

    /* JADX INFO: renamed from: getSecondaryLine-XSAIIZE, reason: not valid java name */
    public final long m9832getSecondaryLineXSAIIZE() {
        return SecondaryLine;
    }

    /* JADX INFO: renamed from: getCaption-XSAIIZE, reason: not valid java name */
    public final long m9827getCaptionXSAIIZE() {
        return Caption;
    }

    /* JADX INFO: renamed from: getFootnote-XSAIIZE, reason: not valid java name */
    public final long m9828getFootnoteXSAIIZE() {
        return Footnote;
    }

    /* JADX INFO: renamed from: getSection-XSAIIZE, reason: not valid java name */
    public final long m9833getSectionXSAIIZE() {
        return Section;
    }

    /* JADX INFO: renamed from: getButton-XSAIIZE, reason: not valid java name */
    public final long m9826getButtonXSAIIZE() {
        return Button;
    }

    /* JADX INFO: renamed from: getHero-XSAIIZE, reason: not valid java name */
    public final long m9829getHeroXSAIIZE() {
        return Hero;
    }

    public final FontFamily getFamily() {
        return Family;
    }

    public final FontWeight getRegular() {
        return Regular;
    }

    public final FontWeight getMedium() {
        return Medium;
    }

    public final FontWeight getSemi() {
        return Semi;
    }
}
