package com.omegabot.ui;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.verify.Verifier;
import com.openminis.app.BuildConfig;
import com.openminis.app.mibot.module.ModuleCapability;
import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: OmegaIcons.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0003\b\u0083\u0001\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0011\u0010$\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0011\u0010&\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0011\u0010(\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0011\u0010*\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0011\u0010,\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0011\u0010.\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0011\u00100\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0011\u00102\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u0011\u00104\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0011\u00106\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0011\u00108\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0011\u0010:\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u0011\u0010<\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0007R\u0011\u0010>\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0011\u0010@\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0007R\u0011\u0010B\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007R\u0011\u0010D\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0007R\u0011\u0010F\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0007R\u0011\u0010H\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0007R\u0011\u0010J\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0007R\u0011\u0010L\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0007R\u0011\u0010N\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0007R\u0011\u0010P\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0007R\u0011\u0010R\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0007R\u0011\u0010T\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0007R\u0011\u0010V\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\u0007R\u0011\u0010X\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\u0007R\u0011\u0010Z\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\u0007R\u0011\u0010\\\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\u0007R\u0011\u0010^\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0007R\u0011\u0010`\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\u0007R\u0011\u0010b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bc\u0010\u0007R\u0011\u0010d\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\be\u0010\u0007R\u0011\u0010f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bg\u0010\u0007R\u0011\u0010h\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bi\u0010\u0007R\u0011\u0010j\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bk\u0010\u0007R\u0011\u0010l\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bm\u0010\u0007R\u0011\u0010n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bo\u0010\u0007R\u0011\u0010p\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bq\u0010\u0007R\u0011\u0010r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bs\u0010\u0007R\u0011\u0010t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bu\u0010\u0007R\u0011\u0010v\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bw\u0010\u0007R\u0011\u0010x\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\by\u0010\u0007R\u0011\u0010z\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b{\u0010\u0007R\u0011\u0010|\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b}\u0010\u0007R\u0011\u0010~\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u0007R\u0013\u0010\u0080\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0007R\u0013\u0010\u0082\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0007R\u0013\u0010\u0084\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010\u0007R\u0013\u0010\u0086\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0007¨\u0006\u0088\u0001"}, d2 = {"Lcom/omegabot/ui/OmegaIcons;", "", "<init>", "()V", "menu", "Lcom/omegabot/ui/OmegaGlyphDef;", "getMenu", "()Lcom/omegabot/ui/OmegaGlyphDef;", "sidebar", "getSidebar", "chevDown", "getChevDown", "chevRight", "getChevRight", "chevLeft", "getChevLeft", "newChat", "getNewChat", "plus", "getPlus", "mic", "getMic", "arrowUp", "getArrowUp", "paperclip", "getPaperclip", "chat", "getChat", "tasks", "getTasks", "devices", "getDevices", "me", "getMe", Routes.SETTINGS, "getSettings", "palette", "getPalette", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "getType", "box", "getBox", "server", "getServer", "pulse", "getPulse", "search", "getSearch", "sparkles", "getSparkles", "brain", "getBrain", "puzzle", "getPuzzle", "plug", "getPlug", "file", "getFile", "trash", "getTrash", "x", "getX", "stop", "getStop", "pause", "getPause", Verifier.IMAGE, "getImage", "globe", "getGlobe", "zap", "getZap", "bell", "getBell", "shield", "getShield", "clock", "getClock", "eye", "getEye", "pen", "getPen", "download", "getDownload", "upload", "getUpload", "cpu", "getCpu", "folder", "getFolder", "history", "getHistory", "pin", "getPin", "check", "getCheck", "loader", "getLoader", "circle", "getCircle", "more", "getMore", "sort", "getSort", "key", "getKey", "terminal", "getTerminal", "code", "getCode", BuildConfig.FLAVOR, "getGithub", "database", "getDatabase", "calendar", "getCalendar", ModuleCapability.MAIL, "getMail", "languages", "getLanguages", "wand", "getWand", "layers", "getLayers", "smartphone", "getSmartphone", "refresh", "getRefresh", "info", "getInfo", PageDialog.ALERT, "getAlert", "star", "getStar", "bookmark", "getBookmark", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaIcons {
    public static final int $stable = 0;
    private static final OmegaGlyphDef alert;
    private static final OmegaGlyphDef bell;
    private static final OmegaGlyphDef bookmark;
    private static final OmegaGlyphDef box;
    private static final OmegaGlyphDef brain;
    private static final OmegaGlyphDef calendar;
    private static final OmegaGlyphDef chat;
    private static final OmegaGlyphDef check;
    private static final OmegaGlyphDef circle;
    private static final OmegaGlyphDef clock;
    private static final OmegaGlyphDef code;
    private static final OmegaGlyphDef cpu;
    private static final OmegaGlyphDef database;
    private static final OmegaGlyphDef devices;
    private static final OmegaGlyphDef download;
    private static final OmegaGlyphDef eye;
    private static final OmegaGlyphDef file;
    private static final OmegaGlyphDef folder;
    private static final OmegaGlyphDef github;
    private static final OmegaGlyphDef globe;
    private static final OmegaGlyphDef history;
    private static final OmegaGlyphDef image;
    private static final OmegaGlyphDef info;
    private static final OmegaGlyphDef key;
    private static final OmegaGlyphDef languages;
    private static final OmegaGlyphDef layers;
    private static final OmegaGlyphDef loader;
    private static final OmegaGlyphDef mail;
    private static final OmegaGlyphDef me;
    private static final OmegaGlyphDef more;
    private static final OmegaGlyphDef palette;
    private static final OmegaGlyphDef pause;
    private static final OmegaGlyphDef pen;
    private static final OmegaGlyphDef pin;
    private static final OmegaGlyphDef plug;
    private static final OmegaGlyphDef pulse;
    private static final OmegaGlyphDef puzzle;
    private static final OmegaGlyphDef refresh;
    private static final OmegaGlyphDef search;
    private static final OmegaGlyphDef server;
    private static final OmegaGlyphDef settings;
    private static final OmegaGlyphDef shield;
    private static final OmegaGlyphDef smartphone;
    private static final OmegaGlyphDef sort;
    private static final OmegaGlyphDef sparkles;
    private static final OmegaGlyphDef star;
    private static final OmegaGlyphDef stop;
    private static final OmegaGlyphDef tasks;
    private static final OmegaGlyphDef terminal;
    private static final OmegaGlyphDef trash;
    private static final OmegaGlyphDef type;
    private static final OmegaGlyphDef upload;
    private static final OmegaGlyphDef wand;
    private static final OmegaGlyphDef x;
    private static final OmegaGlyphDef zap;
    public static final OmegaIcons INSTANCE = new OmegaIcons();
    private static final OmegaGlyphDef menu = new OmegaGlyphDef("menu", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M4 7h16M4 12h16M4 17h10", null, 4, null)));
    private static final OmegaGlyphDef sidebar = new OmegaGlyphDef("sidebar", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M6.5 4.5H17.5A3 3 0 0 1 20.5 7.5V16.5A3 3 0 0 1 17.5 19.5H6.5A3 3 0 0 1 3.5 16.5V7.5A3 3 0 0 1 6.5 4.5Z", null, 4, null), new GlyphPart(PartKind.D, "M9.5 4.5V19.5", null, 4, null)}));
    private static final OmegaGlyphDef chevDown = new OmegaGlyphDef("chev_down", CollectionsKt.listOf(new GlyphPart(PartKind.D, "m6 9 6 6 6-6", null, 4, null)));
    private static final OmegaGlyphDef chevRight = new OmegaGlyphDef("chev_right", CollectionsKt.listOf(new GlyphPart(PartKind.D, "m9 6 6 6-6 6", null, 4, null)));
    private static final OmegaGlyphDef chevLeft = new OmegaGlyphDef("chev_left", CollectionsKt.listOf(new GlyphPart(PartKind.D, "m15 6-6 6 6 6", null, 4, null)));
    private static final OmegaGlyphDef newChat = new OmegaGlyphDef("new_chat", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M12 4H6a2 2 0 0 0-2 2v12a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2v-6", null, 4, null), new GlyphPart(PartKind.D, "M18.4 3.6a2 2 0 0 1 2.9 2.9L13 14.8l-3.8 1 1-3.8z", null, 4, null)}));
    private static final OmegaGlyphDef plus = new OmegaGlyphDef("plus", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M12 5v14M5 12h14", null, 4, null)));
    private static final OmegaGlyphDef mic = new OmegaGlyphDef("mic", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M12 3H12A3 3 0 0 1 15 6V11A3 3 0 0 1 12 14H12A3 3 0 0 1 9 11V6A3 3 0 0 1 12 3Z", null, 4, null), new GlyphPart(PartKind.D, "M5 11a7 7 0 0 0 14 0M12 18v3", null, 4, null)}));
    private static final OmegaGlyphDef arrowUp = new OmegaGlyphDef("arrow_up", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M12 19V5M6 11l6-6 6 6", null, 4, null)));
    private static final OmegaGlyphDef paperclip = new OmegaGlyphDef("paperclip", CollectionsKt.listOf(new GlyphPart(PartKind.D, "m20.5 11.5-8.6 8.6a5 5 0 0 1-7-7l8.6-8.6a3.3 3.3 0 0 1 4.7 4.7l-8.6 8.6a1.7 1.7 0 0 1-2.4-2.4l8-8", null, 4, null)));

    private OmegaIcons() {
    }

    static {
        PartKind partKind = PartKind.D;
        Float fValueOf = Float.valueOf(2.4f);
        chat = new OmegaGlyphDef("chat", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.S, "M20 12a8 8 0 0 1-11.6 7.1L4 20l.9-4.4A8 8 0 1 1 20 12z", null, 4, null), new GlyphPart(partKind, "M8.5 12h.01M12 12h.01M15.5 12h.01", fValueOf)}));
        tasks = new OmegaGlyphDef("tasks", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.S, "M8.5 3.5H15.5A5 5 0 0 1 20.5 8.5V15.5A5 5 0 0 1 15.5 20.5H8.5A5 5 0 0 1 3.5 15.5V8.5A5 5 0 0 1 8.5 3.5Z", null, 4, null), new GlyphPart(PartKind.D, "m8 12.2 2.8 2.8L16.2 9.5", null, 4, null)}));
        devices = new OmegaGlyphDef("devices", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.S, "M4.5 4H14.5A2 2 0 0 1 16.5 6V12.5A2 2 0 0 1 14.5 14.5H4.5A2 2 0 0 1 2.5 12.5V6A2 2 0 0 1 4.5 4Z", null, 4, null), new GlyphPart(PartKind.O, "M6 18.5h6M9.5 14.5v4", null, 4, null), new GlyphPart(PartKind.P, "M17.1 9H19.9A1.6 1.6 0 0 1 21.5 10.6V18.4A1.6 1.6 0 0 1 19.9 20H17.1A1.6 1.6 0 0 1 15.5 18.4V10.6A1.6 1.6 0 0 1 17.1 9Z", null, 4, null)}));
        me = new OmegaGlyphDef("me", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.S, "M8 8.2A4 4 0 1 0 16 8.2A4 4 0 1 0 8 8.2Z", null, 4, null), new GlyphPart(PartKind.S, "M4.5 20.2a7.5 7.5 0 0 1 15 0z", null, 4, null)}));
        settings = new OmegaGlyphDef(Routes.SETTINGS, CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M12.2 2.5h-.4a1.9 1.9 0 0 0-1.9 1.9v.2a1.9 1.9 0 0 1-1 1.6l-.4.2a1.9 1.9 0 0 1-1.9 0l-.1-.1a1.9 1.9 0 0 0-2.6.7l-.2.4a1.9 1.9 0 0 0 .7 2.6l.1.1a1.9 1.9 0 0 1 1 1.6v.5a1.9 1.9 0 0 1-1 1.6l-.1.1a1.9 1.9 0 0 0-.7 2.6l.2.4a1.9 1.9 0 0 0 2.6.7l.1-.1a1.9 1.9 0 0 1 1.9 0l.4.2a1.9 1.9 0 0 1 1 1.6v.2a1.9 1.9 0 0 0 1.9 1.9h.4a1.9 1.9 0 0 0 1.9-1.9v-.2a1.9 1.9 0 0 1 1-1.6l.4-.2a1.9 1.9 0 0 1 1.9 0l.1.1a1.9 1.9 0 0 0 2.6-.7l.2-.4a1.9 1.9 0 0 0-.7-2.6l-.1-.1a1.9 1.9 0 0 1-1-1.6v-.5a1.9 1.9 0 0 1 1-1.6l.1-.1a1.9 1.9 0 0 0 .7-2.6l-.2-.4a1.9 1.9 0 0 0-2.6-.7l-.1.1a1.9 1.9 0 0 1-1.9 0l-.4-.2a1.9 1.9 0 0 1-1-1.6v-.2a1.9 1.9 0 0 0-1.9-1.9z", null, 4, null), new GlyphPart(PartKind.D, "M9 12A3 3 0 1 0 15 12A3 3 0 1 0 9 12Z", null, 4, null)}));
        palette = new OmegaGlyphDef("palette", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M12 21a9 9 0 1 1 9-9c0 2.5-2 3.5-4 3.5h-1.6a1.6 1.6 0 0 0-1.2 2.7c.6.7.3 2.8-2.2 2.8z", null, 4, null), new GlyphPart(PartKind.D, "M6.5 11A1 1 0 1 0 8.5 11A1 1 0 1 0 6.5 11Z", null, 4, null), new GlyphPart(PartKind.D, "M9.5 7A1 1 0 1 0 11.5 7A1 1 0 1 0 9.5 7Z", null, 4, null), new GlyphPart(PartKind.D, "M14.5 7.5A1 1 0 1 0 16.5 7.5A1 1 0 1 0 14.5 7.5Z", null, 4, null)}));
        type = new OmegaGlyphDef(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, CollectionsKt.listOf(new GlyphPart(PartKind.D, "M4 7V5h16v2M9 19h6M12 5v14", null, 4, null)));
        box = new OmegaGlyphDef("box", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M21 8 12 3 3 8v8l9 5 9-5z", null, 4, null), new GlyphPart(PartKind.D, "m3 8 9 5 9-5M12 13v8", null, 4, null)}));
        server = new OmegaGlyphDef("server", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M5 3.5H19A2 2 0 0 1 21 5.5V8.5A2 2 0 0 1 19 10.5H5A2 2 0 0 1 3 8.5V5.5A2 2 0 0 1 5 3.5Z", null, 4, null), new GlyphPart(PartKind.D, "M5 13.5H19A2 2 0 0 1 21 15.5V18.5A2 2 0 0 1 19 20.5H5A2 2 0 0 1 3 18.5V15.5A2 2 0 0 1 5 13.5Z", null, 4, null), new GlyphPart(PartKind.D, "M7 7h.01M7 17h.01", fValueOf)}));
        pulse = new OmegaGlyphDef("pulse", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M3 12h4l2.5-6 5 12 2.5-6h4", null, 4, null)));
        search = new OmegaGlyphDef("search", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M4 11A7 7 0 1 0 18 11A7 7 0 1 0 4 11Z", null, 4, null), new GlyphPart(PartKind.D, "m20 20-3.5-3.5", null, 4, null)}));
        sparkles = new OmegaGlyphDef("sparkles", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M10 3.5 11.6 8a2 2 0 0 0 1.3 1.3l4.5 1.6-4.5 1.6a2 2 0 0 0-1.3 1.3L10 18.4l-1.6-4.6a2 2 0 0 0-1.3-1.3l-4.5-1.6 4.5-1.6A2 2 0 0 0 8.4 8z", null, 4, null), new GlyphPart(PartKind.D, "M18.5 3v4M16.5 5h4M19 17v3M17.5 18.5h3", null, 4, null)}));
        brain = new OmegaGlyphDef("brain", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M9.5 3.5a3 3 0 0 0-3 3 3 3 0 0 0-2 5 3 3 0 0 0 1.5 5 3 3 0 0 0 3.5 3.5 2.5 2.5 0 0 0 2.5-2.5v-11.5a2.5 2.5 0 0 0-2.5-2.5z", null, 4, null), new GlyphPart(PartKind.D, "M14.5 3.5a3 3 0 0 1 3 3 3 3 0 0 1 2 5 3 3 0 0 1-1.5 5 3 3 0 0 1-3.5 3.5 2.5 2.5 0 0 1-2.5-2.5", null, 4, null)}));
        puzzle = new OmegaGlyphDef("puzzle", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M14 4.5a2 2 0 1 0-4 0V6H6.5A1.5 1.5 0 0 0 5 7.5V11h1.5a2 2 0 1 1 0 4H5v3.5A1.5 1.5 0 0 0 6.5 20H10v-1.5a2 2 0 1 1 4 0V20h3.5a1.5 1.5 0 0 0 1.5-1.5V15h-1.5a2 2 0 1 1 0-4H19V7.5A1.5 1.5 0 0 0 17.5 6H14z", null, 4, null)));
        plug = new OmegaGlyphDef("plug", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M9 3v4M15 3v4M6.5 7h11v3a5.5 5.5 0 0 1-11 0zM12 15.5V21", null, 4, null)));
        file = new OmegaGlyphDef("file", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M14 3H7a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V8z", null, 4, null), new GlyphPart(PartKind.D, "M14 3v5h5M9 13h6M9 17h4", null, 4, null)}));
        trash = new OmegaGlyphDef("trash", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M4 7h16M10 11v6M14 11v6M6 7l1 12a2 2 0 0 0 2 2h6a2 2 0 0 0 2-2l1-12M9 7V4h6v3", null, 4, null)));
        x = new OmegaGlyphDef("x", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M6 6l12 12M18 6 6 18", null, 4, null)));
        stop = new OmegaGlyphDef("stop", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M8.5 6H15.5A2.5 2.5 0 0 1 18 8.5V15.5A2.5 2.5 0 0 1 15.5 18H8.5A2.5 2.5 0 0 1 6 15.5V8.5A2.5 2.5 0 0 1 8.5 6Z", null, 4, null)));
        pause = new OmegaGlyphDef("pause", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M9 5v14M15 5v14", null, 4, null)));
        image = new OmegaGlyphDef(Verifier.IMAGE, CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M6 4H18A3 3 0 0 1 21 7V17A3 3 0 0 1 18 20H6A3 3 0 0 1 3 17V7A3 3 0 0 1 6 4Z", null, 4, null), new GlyphPart(PartKind.D, "M7.2 10A1.8 1.8 0 1 0 10.8 10A1.8 1.8 0 1 0 7.2 10Z", null, 4, null), new GlyphPart(PartKind.D, "m21 16-5-5-9 9", null, 4, null)}));
        globe = new OmegaGlyphDef("globe", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M3 12A9 9 0 1 0 21 12A9 9 0 1 0 3 12Z", null, 4, null), new GlyphPart(PartKind.D, "M3 12h18M12 3a14 14 0 0 1 0 18M12 3a14 14 0 0 0 0 18", null, 4, null)}));
        zap = new OmegaGlyphDef("zap", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M13 2.5 4 14h7l-1 7.5L19 10h-7z", null, 4, null)));
        bell = new OmegaGlyphDef("bell", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M6 9a6 6 0 0 1 12 0c0 6 2.5 7.5 2.5 7.5h-17S6 15 6 9M10 20a2.2 2.2 0 0 0 4 0", null, 4, null)));
        shield = new OmegaGlyphDef("shield", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M12 21s7.5-3.5 7.5-9.5V5.5L12 3 4.5 5.5v6C4.5 17.5 12 21 12 21z", null, 4, null), new GlyphPart(PartKind.D, "m9 12 2 2 4-4", null, 4, null)}));
        clock = new OmegaGlyphDef("clock", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M3 12A9 9 0 1 0 21 12A9 9 0 1 0 3 12Z", null, 4, null), new GlyphPart(PartKind.D, "M12 7v5l3 2", null, 4, null)}));
        eye = new OmegaGlyphDef("eye", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M2.5 12S6 5.5 12 5.5 21.5 12 21.5 12 18 18.5 12 18.5 2.5 12 2.5 12z", null, 4, null), new GlyphPart(PartKind.D, "M9 12A3 3 0 1 0 15 12A3 3 0 1 0 9 12Z", null, 4, null)}));
        pen = new OmegaGlyphDef("pen", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M16.5 3.5a2.1 2.1 0 0 1 3 3L8 18l-4 1 1-4z", null, 4, null)));
        download = new OmegaGlyphDef("download", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M12 4v11M7 10.5l5 5 5-5M5 20h14", null, 4, null)));
        upload = new OmegaGlyphDef("upload", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M12 20V9M7 13.5l5-5 5 5M5 4h14", null, 4, null)));
        cpu = new OmegaGlyphDef("cpu", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M7.5 5H16.5A2.5 2.5 0 0 1 19 7.5V16.5A2.5 2.5 0 0 1 16.5 19H7.5A2.5 2.5 0 0 1 5 16.5V7.5A2.5 2.5 0 0 1 7.5 5Z", null, 4, null), new GlyphPart(PartKind.D, "M10 9H14A1 1 0 0 1 15 10V14A1 1 0 0 1 14 15H10A1 1 0 0 1 9 14V10A1 1 0 0 1 10 9Z", null, 4, null), new GlyphPart(PartKind.D, "M9 2.5V5M15 2.5V5M9 19v2.5M15 19v2.5M2.5 9H5M2.5 15H5M19 9h2.5M19 15h2.5", null, 4, null)}));
        folder = new OmegaGlyphDef("folder", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M3.5 7a2 2 0 0 1 2-2h4l2 2.5h7a2 2 0 0 1 2 2V17a2 2 0 0 1-2 2h-13a2 2 0 0 1-2-2z", null, 4, null)));
        history = new OmegaGlyphDef("history", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M3.5 12a8.5 8.5 0 1 0 2.5-6L3.5 8.5", null, 4, null), new GlyphPart(PartKind.D, "M3.5 4v4.5H8M12 8v4.5l3 1.8", null, 4, null)}));
        pin = new OmegaGlyphDef("pin", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M9 3.5h6l-1 5 3.5 3.5v1.5h-11V12L10 8.5zM12 13.5V21", null, 4, null)));
        check = new OmegaGlyphDef("check", CollectionsKt.listOf(new GlyphPart(PartKind.D, "m5 12.5 4.5 4.5L19 7.5", null, 4, null)));
        loader = new OmegaGlyphDef("loader", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M12 3a9 9 0 1 0 9 9", null, 4, null)));
        circle = new OmegaGlyphDef("circle", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M3.5 12A8.5 8.5 0 1 0 20.5 12A8.5 8.5 0 1 0 3.5 12Z", null, 4, null)));
        more = new OmegaGlyphDef("more", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M5 12h.01M12 12h.01M19 12h.01", Float.valueOf(3.0f))));
        sort = new OmegaGlyphDef("sort", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M4 7h16M7 12h10M10 17h4", null, 4, null)));
        key = new OmegaGlyphDef("key", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M3.5 15A4.5 4.5 0 1 0 12.5 15A4.5 4.5 0 1 0 3.5 15Z", null, 4, null), new GlyphPart(PartKind.D, "m11.2 11.8 8.3-8.3M16.5 6.5l2.5 2.5M14 9l2 2", null, 4, null)}));
        terminal = new OmegaGlyphDef("terminal", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M6 4H18A3 3 0 0 1 21 7V17A3 3 0 0 1 18 20H6A3 3 0 0 1 3 17V7A3 3 0 0 1 6 4Z", null, 4, null), new GlyphPart(PartKind.D, "m7.5 9.5 3 2.5-3 2.5M13 15h3.5", null, 4, null)}));
        code = new OmegaGlyphDef("code", CollectionsKt.listOf(new GlyphPart(PartKind.D, "m8 7-5 5 5 5M16 7l5 5-5 5", null, 4, null)));
        github = new OmegaGlyphDef(BuildConfig.FLAVOR, CollectionsKt.listOf(new GlyphPart(PartKind.D, "M9 19c-4.5 1.4-4.5-2.5-6.5-3m13 5v-3.5a3 3 0 0 0-.9-2.4c3-.3 6.1-1.5 6.1-6.6a5.2 5.2 0 0 0-1.4-3.6 4.8 4.8 0 0 0-.1-3.6s-1.1-.3-3.7 1.4a12.6 12.6 0 0 0-6.6 0C6.3 1.9 5.2 2.2 5.2 2.2a4.8 4.8 0 0 0-.1 3.6 5.2 5.2 0 0 0-1.4 3.6c0 5.1 3.1 6.3 6.1 6.6a3 3 0 0 0-.9 2.4V21", null, 4, null)));
        database = new OmegaGlyphDef("database", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M4.5 5.5A7.5 2.8 0 1 0 19.5 5.5A7.5 2.8 0 1 0 4.5 5.5Z", null, 4, null), new GlyphPart(PartKind.D, "M4.5 5.5v13c0 1.5 3.4 2.8 7.5 2.8s7.5-1.3 7.5-2.8v-13M4.5 12c0 1.5 3.4 2.8 7.5 2.8s7.5-1.3 7.5-2.8", null, 4, null)}));
        calendar = new OmegaGlyphDef("calendar", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M6.5 5H17.5A3 3 0 0 1 20.5 8V17.5A3 3 0 0 1 17.5 20.5H6.5A3 3 0 0 1 3.5 17.5V8A3 3 0 0 1 6.5 5Z", null, 4, null), new GlyphPart(PartKind.D, "M8 3v4M16 3v4M3.5 10h17", null, 4, null)}));
        mail = new OmegaGlyphDef(ModuleCapability.MAIL, CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M6 5H18A3 3 0 0 1 21 8V16A3 3 0 0 1 18 19H6A3 3 0 0 1 3 16V8A3 3 0 0 1 6 5Z", null, 4, null), new GlyphPart(PartKind.D, "m3.5 7 8.5 6 8.5-6", null, 4, null)}));
        languages = new OmegaGlyphDef("languages", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M4 5h9M8.5 3v2M6 5c.5 3 3 6 6 7.5M11 5c-.5 3-3 6.5-6.5 8M13 21l4-10 4 10M14.4 17.5h5.2", null, 4, null)));
        wand = new OmegaGlyphDef("wand", CollectionsKt.listOf(new GlyphPart(PartKind.D, "m15 4 1 2 2 1-2 1-1 2-1-2-2-1 2-1zM4 20l10-10", null, 4, null)));
        layers = new OmegaGlyphDef("layers", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "m12 3 9 5-9 5-9-5z", null, 4, null), new GlyphPart(PartKind.D, "m3 13 9 5 9-5", null, 4, null)}));
        smartphone = new OmegaGlyphDef("smartphone", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M9 2.5H15A2.5 2.5 0 0 1 17.5 5V19A2.5 2.5 0 0 1 15 21.5H9A2.5 2.5 0 0 1 6.5 19V5A2.5 2.5 0 0 1 9 2.5Z", null, 4, null), new GlyphPart(PartKind.D, "M11 18h2", null, 4, null)}));
        refresh = new OmegaGlyphDef("refresh", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M20 11a8 8 0 0 0-14.6-4.5L3.5 9M3.5 4v5h5M4 13a8 8 0 0 0 14.6 4.5l1.9-2.5M20.5 20v-5h-5", null, 4, null)));
        PartKind partKind2 = PartKind.D;
        Float fValueOf2 = Float.valueOf(2.2f);
        info = new OmegaGlyphDef("info", CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M3 12A9 9 0 1 0 21 12A9 9 0 1 0 3 12Z", null, 4, null), new GlyphPart(partKind2, "M12 11v5M12 8h.01", fValueOf2)}));
        alert = new OmegaGlyphDef(PageDialog.ALERT, CollectionsKt.listOf((Object[]) new GlyphPart[]{new GlyphPart(PartKind.D, "M12 3.5 2.5 20h19z", null, 4, null), new GlyphPart(PartKind.D, "M12 10v4.5M12 17.5h.01", fValueOf2)}));
        star = new OmegaGlyphDef("star", CollectionsKt.listOf(new GlyphPart(PartKind.D, "m12 3 2.7 5.6 6.1.9-4.4 4.3 1 6.1L12 17l-5.4 2.9 1-6.1-4.4-4.3 6.1-.9z", null, 4, null)));
        bookmark = new OmegaGlyphDef("bookmark", CollectionsKt.listOf(new GlyphPart(PartKind.D, "M6.5 3.5h11v17L12 16.5l-5.5 4z", null, 4, null)));
    }

    public final OmegaGlyphDef getMenu() {
        return menu;
    }

    public final OmegaGlyphDef getSidebar() {
        return sidebar;
    }

    public final OmegaGlyphDef getChevDown() {
        return chevDown;
    }

    public final OmegaGlyphDef getChevRight() {
        return chevRight;
    }

    public final OmegaGlyphDef getChevLeft() {
        return chevLeft;
    }

    public final OmegaGlyphDef getNewChat() {
        return newChat;
    }

    public final OmegaGlyphDef getPlus() {
        return plus;
    }

    public final OmegaGlyphDef getMic() {
        return mic;
    }

    public final OmegaGlyphDef getArrowUp() {
        return arrowUp;
    }

    public final OmegaGlyphDef getPaperclip() {
        return paperclip;
    }

    public final OmegaGlyphDef getChat() {
        return chat;
    }

    public final OmegaGlyphDef getTasks() {
        return tasks;
    }

    public final OmegaGlyphDef getDevices() {
        return devices;
    }

    public final OmegaGlyphDef getMe() {
        return me;
    }

    public final OmegaGlyphDef getSettings() {
        return settings;
    }

    public final OmegaGlyphDef getPalette() {
        return palette;
    }

    public final OmegaGlyphDef getType() {
        return type;
    }

    public final OmegaGlyphDef getBox() {
        return box;
    }

    public final OmegaGlyphDef getServer() {
        return server;
    }

    public final OmegaGlyphDef getPulse() {
        return pulse;
    }

    public final OmegaGlyphDef getSearch() {
        return search;
    }

    public final OmegaGlyphDef getSparkles() {
        return sparkles;
    }

    public final OmegaGlyphDef getBrain() {
        return brain;
    }

    public final OmegaGlyphDef getPuzzle() {
        return puzzle;
    }

    public final OmegaGlyphDef getPlug() {
        return plug;
    }

    public final OmegaGlyphDef getFile() {
        return file;
    }

    public final OmegaGlyphDef getTrash() {
        return trash;
    }

    public final OmegaGlyphDef getX() {
        return x;
    }

    public final OmegaGlyphDef getStop() {
        return stop;
    }

    public final OmegaGlyphDef getPause() {
        return pause;
    }

    public final OmegaGlyphDef getImage() {
        return image;
    }

    public final OmegaGlyphDef getGlobe() {
        return globe;
    }

    public final OmegaGlyphDef getZap() {
        return zap;
    }

    public final OmegaGlyphDef getBell() {
        return bell;
    }

    public final OmegaGlyphDef getShield() {
        return shield;
    }

    public final OmegaGlyphDef getClock() {
        return clock;
    }

    public final OmegaGlyphDef getEye() {
        return eye;
    }

    public final OmegaGlyphDef getPen() {
        return pen;
    }

    public final OmegaGlyphDef getDownload() {
        return download;
    }

    public final OmegaGlyphDef getUpload() {
        return upload;
    }

    public final OmegaGlyphDef getCpu() {
        return cpu;
    }

    public final OmegaGlyphDef getFolder() {
        return folder;
    }

    public final OmegaGlyphDef getHistory() {
        return history;
    }

    public final OmegaGlyphDef getPin() {
        return pin;
    }

    public final OmegaGlyphDef getCheck() {
        return check;
    }

    public final OmegaGlyphDef getLoader() {
        return loader;
    }

    public final OmegaGlyphDef getCircle() {
        return circle;
    }

    public final OmegaGlyphDef getMore() {
        return more;
    }

    public final OmegaGlyphDef getSort() {
        return sort;
    }

    public final OmegaGlyphDef getKey() {
        return key;
    }

    public final OmegaGlyphDef getTerminal() {
        return terminal;
    }

    public final OmegaGlyphDef getCode() {
        return code;
    }

    public final OmegaGlyphDef getGithub() {
        return github;
    }

    public final OmegaGlyphDef getDatabase() {
        return database;
    }

    public final OmegaGlyphDef getCalendar() {
        return calendar;
    }

    public final OmegaGlyphDef getMail() {
        return mail;
    }

    public final OmegaGlyphDef getLanguages() {
        return languages;
    }

    public final OmegaGlyphDef getWand() {
        return wand;
    }

    public final OmegaGlyphDef getLayers() {
        return layers;
    }

    public final OmegaGlyphDef getSmartphone() {
        return smartphone;
    }

    public final OmegaGlyphDef getRefresh() {
        return refresh;
    }

    public final OmegaGlyphDef getInfo() {
        return info;
    }

    public final OmegaGlyphDef getAlert() {
        return alert;
    }

    public final OmegaGlyphDef getStar() {
        return star;
    }

    public final OmegaGlyphDef getBookmark() {
        return bookmark;
    }
}
