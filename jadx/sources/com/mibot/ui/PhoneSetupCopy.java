package com.mibot.ui;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.shell.BuiltinShellFailure;
import com.mibot.core.shell.BuiltinShellFix;
import com.mibot.core.shell.BuiltinShellStatus;
import com.mibot.core.shell.HelperRestart;
import com.mibot.core.shell.RootGrant;
import com.mibot.core.shell.SetupStep;
import com.mibot.core.shell.SetupSuspect;
import com.mibot.i18n.UiTextKt;
import com.mibot.ui.components.ValueTone;
import com.openminis.app.R;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneSetupCopy.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b1\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004Û\u0001Ü\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010.\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020/J\u000e\u00100\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010]\u001a\u00020\u00052\u0006\u0010^\u001a\u00020_J\u001a\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050o2\u0006\u0010^\u001a\u00020_J\u000e\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020sJ\u000e\u0010t\u001a\u00020\u00052\u0006\u0010u\u001a\u00020vJ\u000e\u0010y\u001a\u00020z2\u0006\u0010\u0018\u001a\u00020{J\u000f\u0010\u0080\u0001\u001a\u00020\u00052\u0006\u0010^\u001a\u00020_J\u001c\u0010\u0081\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030\u0082\u00010o2\u0006\u0010\u0018\u001a\u00020{J%\u0010\u0083\u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020{2\t\b\u0002\u0010\u0084\u0001\u001a\u00020z2\t\b\u0002\u0010\u0085\u0001\u001a\u00020zJ\u0010\u0010¨\u0001\u001a\u00020\u00052\u0007\u0010©\u0001\u001a\u00020zJ\u0011\u0010ª\u0001\u001a\u00020\u00052\b\u0010«\u0001\u001a\u00030¬\u0001J\u0011\u0010\u00ad\u0001\u001a\u00020\u00052\b\u0010«\u0001\u001a\u00030¬\u0001J\u001a\u0010®\u0001\u001a\u00020\u00052\u0007\u0010¯\u0001\u001a\u00020z2\b\u0010«\u0001\u001a\u00030¬\u0001J\u000f\u0010Î\u0001\u001a\u00020\u00052\u0006\u0010r\u001a\u00020sR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b#\u0010\u0007R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010\u0007R\u0011\u0010*\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u0007R\u0011\u0010,\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010\u0007R\u0011\u00101\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b2\u0010\u0007R\u0011\u00103\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b4\u0010\u0007R\u0011\u00105\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b6\u0010\u0007R\u0011\u00107\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b8\u0010\u0007R\u0011\u00109\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b:\u0010\u0007R\u0011\u0010;\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b<\u0010\u0007R\u0011\u0010=\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b>\u0010\u0007R\u0011\u0010?\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b@\u0010\u0007R\u0011\u0010A\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bB\u0010\u0007R\u0011\u0010C\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bD\u0010\u0007R\u0011\u0010E\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bF\u0010\u0007R\u0011\u0010G\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bH\u0010\u0007R\u0011\u0010I\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bJ\u0010\u0007R\u0011\u0010K\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bL\u0010\u0007R\u0011\u0010M\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bN\u0010\u0007R\u0011\u0010O\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bP\u0010\u0007R\u0011\u0010Q\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bR\u0010\u0007R\u0011\u0010S\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bT\u0010\u0007R\u0011\u0010U\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bV\u0010\u0007R\u0011\u0010W\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bX\u0010\u0007R\u0011\u0010Y\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bZ\u0010\u0007R\u0011\u0010[\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\\\u0010\u0007R\u0011\u0010`\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\ba\u0010\u0007R\u0011\u0010b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bc\u0010\u0007R\u0011\u0010d\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\be\u0010\u0007R\u0011\u0010f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bg\u0010\u0007R\u0011\u0010h\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bi\u0010\u0007R\u0011\u0010j\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bk\u0010\u0007R\u0011\u0010l\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bm\u0010\u0007R\u0011\u0010w\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bx\u0010\u0007R\u0011\u0010|\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b}\u0010\u0007R\u0011\u0010~\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u007f\u0010\u0007R\u0013\u0010\u0086\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010\u0007R\u0013\u0010\u0088\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010\u0007R\u001b\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020s0\u008b\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0013\u0010\u008e\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010\u0007R\u0013\u0010\u0090\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010\u0007R\u0013\u0010\u0092\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010\u0007R\u0013\u0010\u0094\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010\u0007R\u0013\u0010\u0096\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010\u0007R\u0013\u0010\u0098\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010\u0007R\u0013\u0010\u009a\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010\u0007R\u0013\u0010\u009c\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010\u0007R\u0013\u0010\u009e\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010\u0007R\u0013\u0010 \u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010\u0007R\u0013\u0010¢\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b£\u0001\u0010\u0007R\u0013\u0010¤\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010\u0007R\u0013\u0010¦\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b§\u0001\u0010\u0007R\u0013\u0010°\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b±\u0001\u0010\u0007R\u0013\u0010²\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b³\u0001\u0010\u0007R\u0013\u0010´\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010\u0007R\u0013\u0010¶\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b·\u0001\u0010\u0007R\u0013\u0010¸\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010\u0007R\u0013\u0010º\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b»\u0001\u0010\u0007R\u0013\u0010¼\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b½\u0001\u0010\u0007R\u0013\u0010¾\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010\u0007R\u0013\u0010À\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010\u0007R\u0013\u0010Â\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010\u0007R\u0013\u0010Ä\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010\u0007R\u0013\u0010Æ\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÇ\u0001\u0010\u0007R\u0013\u0010È\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010\u0007R\u0013\u0010Ê\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bË\u0001\u0010\u0007R\u0013\u0010Ì\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010\u0007R\u0013\u0010Ï\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÐ\u0001\u0010\u0007R\u0013\u0010Ñ\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÒ\u0001\u0010\u0007R\u0013\u0010Ó\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÔ\u0001\u0010\u0007R\u0013\u0010Õ\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÖ\u0001\u0010\u0007R\u0013\u0010×\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bØ\u0001\u0010\u0007R\u0013\u0010Ù\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÚ\u0001\u0010\u0007¨\u0006Ý\u0001"}, d2 = {"Lcom/mibot/ui/PhoneSetupCopy;", "", "<init>", "()V", "TITLE", "", "getTITLE", "()Ljava/lang/String;", "INTRO", "getINTRO", "DIAGNOSTICS", "getDIAGNOSTICS", "LATER", "getLATER", "BAR_TITLE", "getBAR_TITLE", "SKIP_NOTE", "getSKIP_NOTE", "UNAVAILABLE", "getUNAVAILABLE", "UNAVAILABLE_REASON", "getUNAVAILABLE_REASON", "step", "Lcom/mibot/ui/PhoneSetupCopy$StepCopy;", "s", "Lcom/mibot/core/shell/SetupStep;", "ACCESSIBILITY_SKIP", "getACCESSIBILITY_SKIP", "ACCESSIBILITY_SKIPPED", "getACCESSIBILITY_SKIPPED", "APP_INFO", "getAPP_INFO", "AUTO_READ_HINT", "getAUTO_READ_HINT", "AUTO_READ_FALLBACK", "getAUTO_READ_FALLBACK", "NOTIFY_GUIDE", "", "getNOTIFY_GUIDE", "()Ljava/util/List;", "TURNED_ON_NEXT", "getTURNED_ON_NEXT", "REVISIT_BACK", "getREVISIT_BACK", "REVISIT_NOTE", "getREVISIT_NOTE", "suspect", "Lcom/mibot/core/shell/SetupSuspect;", "goBackTo", "PORT_FOUND", "getPORT_FOUND", "NEED_NOTIFICATIONS", "getNEED_NOTIFICATIONS", "ALLOW_NOTIFICATIONS", "getALLOW_NOTIFICATIONS", "PAIRING_CHANNEL_OFF", "getPAIRING_CHANNEL_OFF", "OPEN_PAIRING_CHANNEL", "getOPEN_PAIRING_CHANNEL", "PAIRING_LOWERED", "getPAIRING_LOWERED", "HEADS_UP_LOWERED", "getHEADS_UP_LOWERED", "OPEN_HEADS_UP", "getOPEN_HEADS_UP", "MANUAL_TOGGLE", "getMANUAL_TOGGLE", "MANUAL_HINT", "getMANUAL_HINT", "CODE_LABEL", "getCODE_LABEL", "PORT_LABEL", "getPORT_LABEL", "PORT_HINT", "getPORT_HINT", "SUBMIT", "getSUBMIT", "CODE_INVALID", "getCODE_INVALID", "PORT_INVALID", "getPORT_INVALID", "WORKING", "getWORKING", "SCANNING_PORTS", "getSCANNING_PORTS", "CONNECT_PORT_LABEL", "getCONNECT_PORT_LABEL", "CONNECT_PORT_HINT", "getCONNECT_PORT_HINT", "CONNECT_PORT_SUBMIT", "getCONNECT_PORT_SUBMIT", "SUCCESS_LINE", "getSUCCESS_LINE", "successNote", "restart", "Lcom/mibot/core/shell/HelperRestart;", "START_USING", "getSTART_USING", "SUCCESS_DONE", "getSUCCESS_DONE", "USB_ASK", "getUSB_ASK", "USB_TITLE", "getUSB_TITLE", "USB_BODY", "getUSB_BODY", "USB_COPY", "getUSB_COPY", "USB_COPIED", "getUSB_COPIED", "usbCard", "Lkotlin/Pair;", "failure", "Lcom/mibot/ui/PhoneSetupCopy$FailureCopy;", "f", "Lcom/mibot/core/shell/BuiltinShellFailure;", "fixLabel", "fix", "Lcom/mibot/core/shell/BuiltinShellFix;", "RECONNECT", "getRECONNECT", "canReconnect", "", "Lcom/mibot/core/shell/BuiltinShellStatus;", "ROW_TITLE", "getROW_TITLE", "ROW_SUBTITLE", "getROW_SUBTITLE", "usageNote", "statusValue", "Lcom/mibot/ui/components/ValueTone;", "statusLine", "usbDebugging", "rootStart", "NO_WIFI_LINE", "getNO_WIFI_LINE", "ROOT_STARTING_LINE", "getROOT_STARTING_LINE", "ROOT_FAILURES", "", "getROOT_FAILURES", "()Ljava/util/Set;", "ROOT_GROUP", "getROOT_GROUP", "ROOT_STATUS_TITLE", "getROOT_STATUS_TITLE", "ROOT_AVAILABLE", "getROOT_AVAILABLE", "ROOT_AUTO", "getROOT_AUTO", "ROOT_START", "getROOT_START", "ROOT_COMMANDS_GROUP", "getROOT_COMMANDS_GROUP", "ROOT_COMMANDS", "getROOT_COMMANDS", "ROOT_COMMANDS_TITLE", "getROOT_COMMANDS_TITLE", "ROOT_COMMANDS_WARNING", "getROOT_COMMANDS_WARNING", "ROOT_COMMANDS_CONFIRM", "getROOT_COMMANDS_CONFIRM", "ROOT_NOTE", "getROOT_NOTE", "ROOT_COMMANDS_NOTE", "getROOT_COMMANDS_NOTE", "ROOT_PENDING", "getROOT_PENDING", "rootEntryLine", RootControl.KEY_COMMANDS, "rootStatusLine", "grant", "Lcom/mibot/core/shell/RootGrant;", "rootStartLine", "rootCommandsLine", "on", "WIFI_NOT_ALLOWED_LINE", "getWIFI_NOT_ALLOWED_LINE", "REPAIR", "getREPAIR", "REPAIR_SUBTITLE", "getREPAIR_SUBTITLE", "UNPAIR", "getUNPAIR", "UNPAIR_SUBTITLE", "getUNPAIR_SUBTITLE", "UNPAIR_TITLE", "getUNPAIR_TITLE", "UNPAIR_BODY", "getUNPAIR_BODY", "UNPAIR_CONFIRM", "getUNPAIR_CONFIRM", "DEGRADED_LINE", "getDEGRADED_LINE", "DEGRADED_ACTION", "getDEGRADED_ACTION", "CHANNEL_NAME", "getCHANNEL_NAME", "NOTIFY_ENTER_TITLE", "getNOTIFY_ENTER_TITLE", "NOTIFY_ENTER_TEXT", "getNOTIFY_ENTER_TEXT", "NOTIFY_WINDOW_FOUND", "getNOTIFY_WINDOW_FOUND", "NOTIFY_CODE_INVALID", "getNOTIFY_CODE_INVALID", "notifyRetry", "NOTIFY_ACTION", "getNOTIFY_ACTION", "NOTIFY_INPUT_LABEL", "getNOTIFY_INPUT_LABEL", "NOTIFY_WORKING", "getNOTIFY_WORKING", "NOTIFY_DONE_TITLE", "getNOTIFY_DONE_TITLE", "NOTIFY_DONE_TEXT", "getNOTIFY_DONE_TEXT", "NOTIFY_PROBLEM_TEXT", "getNOTIFY_PROBLEM_TEXT", "StepCopy", "FailureCopy", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneSetupCopy {
    public static final PhoneSetupCopy INSTANCE = new PhoneSetupCopy();
    private static final Set<BuiltinShellFailure> ROOT_FAILURES = SetsKt.setOf((Object[]) new BuiltinShellFailure[]{BuiltinShellFailure.RootDenied, BuiltinShellFailure.RootNoAnswer, BuiltinShellFailure.RootUnavailable, BuiltinShellFailure.RootNoShellUid});
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PhoneSetupCopy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[SetupStep.values().length];
            try {
                iArr[SetupStep.DeveloperOptions.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SetupStep.UsbDebugging.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SetupStep.Accessibility.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[SetupStep.WirelessDebugging.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[SetupStep.PairingCode.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[SetupStep.Connect.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[BuiltinShellFailure.values().length];
            try {
                iArr2[BuiltinShellFailure.WrongCode.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[BuiltinShellFailure.PairingWindowClosed.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[BuiltinShellFailure.NoWifi.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[BuiltinShellFailure.WifiNotAllowed.ordinal()] = 4;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr2[BuiltinShellFailure.ConnectFailed.ordinal()] = 5;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr2[BuiltinShellFailure.NotLocal.ordinal()] = 6;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr2[BuiltinShellFailure.AuthorizationRevoked.ordinal()] = 7;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr2[BuiltinShellFailure.KeyUnreadable.ordinal()] = 8;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr2[BuiltinShellFailure.HelperStartFailed.ordinal()] = 9;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr2[BuiltinShellFailure.UsbHelperStopped.ordinal()] = 10;
            } catch (NoSuchFieldError e16) {
            }
            try {
                iArr2[BuiltinShellFailure.RootDenied.ordinal()] = 11;
            } catch (NoSuchFieldError e17) {
            }
            try {
                iArr2[BuiltinShellFailure.RootNoAnswer.ordinal()] = 12;
            } catch (NoSuchFieldError e18) {
            }
            try {
                iArr2[BuiltinShellFailure.RootUnavailable.ordinal()] = 13;
            } catch (NoSuchFieldError e19) {
            }
            try {
                iArr2[BuiltinShellFailure.RootNoShellUid.ordinal()] = 14;
            } catch (NoSuchFieldError e20) {
            }
            try {
                iArr2[BuiltinShellFailure.Unknown.ordinal()] = 15;
            } catch (NoSuchFieldError e21) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[BuiltinShellFix.values().length];
            try {
                iArr3[BuiltinShellFix.Retry.ordinal()] = 1;
            } catch (NoSuchFieldError e22) {
            }
            try {
                iArr3[BuiltinShellFix.RePair.ordinal()] = 2;
            } catch (NoSuchFieldError e23) {
            }
            try {
                iArr3[BuiltinShellFix.OpenWifi.ordinal()] = 3;
            } catch (NoSuchFieldError e24) {
            }
            try {
                iArr3[BuiltinShellFix.OpenWirelessDebugging.ordinal()] = 4;
            } catch (NoSuchFieldError e25) {
            }
            try {
                iArr3[BuiltinShellFix.RunUsbCommand.ordinal()] = 5;
            } catch (NoSuchFieldError e26) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[RootGrant.values().length];
            try {
                iArr4[RootGrant.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError e27) {
            }
            try {
                iArr4[RootGrant.Denied.ordinal()] = 2;
            } catch (NoSuchFieldError e28) {
            }
            try {
                iArr4[RootGrant.NoAnswer.ordinal()] = 3;
            } catch (NoSuchFieldError e29) {
            }
            try {
                iArr4[RootGrant.NoShellUid.ordinal()] = 4;
            } catch (NoSuchFieldError e30) {
            }
            try {
                iArr4[RootGrant.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError e31) {
            }
            try {
                iArr4[RootGrant.Granted.ordinal()] = 6;
            } catch (NoSuchFieldError e32) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    private PhoneSetupCopy() {
    }

    public final String getTITLE() {
        return UiTextKt.tr(R.string.phone_title, new Object[0]);
    }

    public final String getINTRO() {
        return UiTextKt.tr(R.string.phone_intro, new Object[0]);
    }

    public final String getDIAGNOSTICS() {
        return UiTextKt.tr(R.string.diagnostics_copy, new Object[0]);
    }

    public final String getLATER() {
        return UiTextKt.tr(R.string.phone_later, new Object[0]);
    }

    public final String getBAR_TITLE() {
        return UiTextKt.tr(R.string.phone_bar_title, new Object[0]);
    }

    public final String getSKIP_NOTE() {
        return UiTextKt.tr(R.string.phone_skip_note, new Object[0]);
    }

    public final String getUNAVAILABLE() {
        return UiTextKt.tr(R.string.phone_unavailable, new Object[0]);
    }

    public final String getUNAVAILABLE_REASON() {
        return UiTextKt.tr(R.string.phone_unavailable_reason, new Object[0]);
    }

    /* JADX INFO: compiled from: PhoneSetupCopy.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/mibot/ui/PhoneSetupCopy$StepCopy;", "", ChatSearchUnits.TITLE, "", ChatSearchUnits.BODY, "action", "done", "brief", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "getAction", "getDone", "getBrief", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StepCopy {
        public static final int $stable = 0;
        private final String action;
        private final String body;
        private final String brief;
        private final String done;
        private final String title;

        public static /* synthetic */ StepCopy copy$default(StepCopy stepCopy, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = stepCopy.title;
            }
            if ((i & 2) != 0) {
                str2 = stepCopy.body;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = stepCopy.action;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = stepCopy.done;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = stepCopy.brief;
            }
            return stepCopy.copy(str, str6, str7, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDone() {
            return this.done;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBrief() {
            return this.brief;
        }

        public final StepCopy copy(String title, String body, String action, String done, String brief) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(done, "done");
            Intrinsics.checkNotNullParameter(brief, "brief");
            return new StepCopy(title, body, action, done, brief);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StepCopy)) {
                return false;
            }
            StepCopy stepCopy = (StepCopy) other;
            return Intrinsics.areEqual(this.title, stepCopy.title) && Intrinsics.areEqual(this.body, stepCopy.body) && Intrinsics.areEqual(this.action, stepCopy.action) && Intrinsics.areEqual(this.done, stepCopy.done) && Intrinsics.areEqual(this.brief, stepCopy.brief);
        }

        public int hashCode() {
            return (((((((this.title.hashCode() * 31) + this.body.hashCode()) * 31) + (this.action == null ? 0 : this.action.hashCode())) * 31) + this.done.hashCode()) * 31) + this.brief.hashCode();
        }

        public String toString() {
            return "StepCopy(title=" + this.title + ", body=" + this.body + ", action=" + this.action + ", done=" + this.done + ", brief=" + this.brief + ")";
        }

        public StepCopy(String title, String body, String action, String done, String brief) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(done, "done");
            Intrinsics.checkNotNullParameter(brief, "brief");
            this.title = title;
            this.body = body;
            this.action = action;
            this.done = done;
            this.brief = brief;
        }

        public final String getAction() {
            return this.action;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getBrief() {
            return this.brief;
        }

        public final String getDone() {
            return this.done;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public final StepCopy step(SetupStep s) {
        Intrinsics.checkNotNullParameter(s, "s");
        switch (WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
                return new StepCopy(UiTextKt.tr(R.string.phone_step_dev, new Object[0]), UiTextKt.tr(R.string.phone_step_dev_body, new Object[0]), UiTextKt.tr(R.string.phone_step_dev_action, new Object[0]), UiTextKt.tr(R.string.phone_done_on, new Object[0]), UiTextKt.tr(R.string.phone_step_dev_brief, new Object[0]));
            case 2:
                return new StepCopy(UiTextKt.tr(R.string.phone_step_usb, new Object[0]), UiTextKt.tr(R.string.phone_step_usb_body, new Object[0]), UiTextKt.tr(R.string.phone_open_dev_options, new Object[0]), UiTextKt.tr(R.string.phone_done_on, new Object[0]), UiTextKt.tr(R.string.phone_step_usb_brief, new Object[0]));
            case 3:
                return new StepCopy(UiTextKt.tr(R.string.phone_step_a11y, new Object[0]), UiTextKt.tr(R.string.phone_step_a11y_body, new Object[0]), UiTextKt.tr(R.string.phone_step_a11y_action, new Object[0]), UiTextKt.tr(R.string.phone_done_on, new Object[0]), UiTextKt.tr(R.string.phone_step_a11y_brief, new Object[0]));
            case 4:
                return new StepCopy(UiTextKt.tr(R.string.phone_step_wireless, new Object[0]), UiTextKt.tr(R.string.phone_step_wireless_body, new Object[0]), UiTextKt.tr(R.string.phone_open_dev_options, new Object[0]), UiTextKt.tr(R.string.phone_done_on, new Object[0]), UiTextKt.tr(R.string.phone_step_wireless_brief, new Object[0]));
            case 5:
                return new StepCopy(UiTextKt.tr(R.string.phone_step_pair, new Object[0]), UiTextKt.tr(R.string.phone_step_pair_body, new Object[0]), UiTextKt.tr(R.string.phone_step_pair_action, new Object[0]), UiTextKt.tr(R.string.phone_paired, new Object[0]), UiTextKt.tr(R.string.phone_step_pair_brief, new Object[0]));
            case 6:
                return new StepCopy(UiTextKt.tr(R.string.phone_step_connect, new Object[0]), UiTextKt.tr(R.string.phone_step_connect_body, new Object[0]), null, UiTextKt.tr(R.string.phone_connected, new Object[0]), UiTextKt.tr(R.string.phone_step_connect_brief, new Object[0]));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getACCESSIBILITY_SKIP() {
        return UiTextKt.tr(R.string.phone_a11y_skip, new Object[0]);
    }

    public final String getACCESSIBILITY_SKIPPED() {
        return UiTextKt.tr(R.string.phone_a11y_skipped, new Object[0]);
    }

    public final String getAPP_INFO() {
        return UiTextKt.tr(R.string.phone_app_info, new Object[0]);
    }

    public final String getAUTO_READ_HINT() {
        return UiTextKt.tr(R.string.phone_auto_read, new Object[0]);
    }

    public final String getAUTO_READ_FALLBACK() {
        return UiTextKt.tr(R.string.phone_auto_read_fallback, getNOTIFY_ENTER_TITLE());
    }

    public final List<String> getNOTIFY_GUIDE() {
        return CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.phone_guide_1, new Object[0]), UiTextKt.tr(R.string.phone_guide_2, new Object[0]), UiTextKt.tr(R.string.phone_guide_3, getNOTIFY_ACTION())});
    }

    public final String getTURNED_ON_NEXT() {
        return UiTextKt.tr(R.string.phone_turned_on_next, new Object[0]);
    }

    public final String getREVISIT_BACK() {
        return UiTextKt.tr(R.string.phone_revisit_back, new Object[0]);
    }

    public final String getREVISIT_NOTE() {
        return UiTextKt.tr(R.string.phone_revisit_note, new Object[0]);
    }

    public final String suspect(SetupSuspect s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getStep() == SetupStep.DeveloperOptions) {
            return UiTextKt.tr(R.string.phone_suspect_dev, new Object[0]);
        }
        return s.getUnreadable() ? UiTextKt.tr(R.string.phone_suspect_wireless_unreadable, new Object[0]) : UiTextKt.tr(R.string.phone_suspect_wireless_off, new Object[0]);
    }

    public final String goBackTo(SetupStep s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return UiTextKt.tr(R.string.phone_suspect_go_back, step(s).getTitle());
    }

    public final String getPORT_FOUND() {
        return UiTextKt.tr(R.string.phone_port_found, new Object[0]);
    }

    public final String getNEED_NOTIFICATIONS() {
        return UiTextKt.tr(R.string.phone_need_notif, new Object[0]);
    }

    public final String getALLOW_NOTIFICATIONS() {
        return UiTextKt.tr(R.string.explain_notif, new Object[0]);
    }

    public final String getPAIRING_CHANNEL_OFF() {
        return UiTextKt.tr(R.string.phone_pairing_channel_off, getCHANNEL_NAME());
    }

    public final String getOPEN_PAIRING_CHANNEL() {
        return UiTextKt.tr(R.string.phone_open_pairing_channel, getCHANNEL_NAME());
    }

    public final String getPAIRING_LOWERED() {
        return UiTextKt.tr(R.string.phone_pairing_lowered, getCHANNEL_NAME());
    }

    public final String getHEADS_UP_LOWERED() {
        return UiTextKt.tr(R.string.phone_heads_up_lowered, new Object[0]);
    }

    public final String getOPEN_HEADS_UP() {
        return UiTextKt.tr(R.string.heads_up_action, new Object[0]);
    }

    public final String getMANUAL_TOGGLE() {
        return UiTextKt.tr(R.string.phone_manual_toggle, new Object[0]);
    }

    public final String getMANUAL_HINT() {
        return UiTextKt.tr(R.string.phone_manual_hint, new Object[0]);
    }

    public final String getCODE_LABEL() {
        return UiTextKt.tr(R.string.phone_code_label, new Object[0]);
    }

    public final String getPORT_LABEL() {
        return UiTextKt.tr(R.string.phone_port_label, new Object[0]);
    }

    public final String getPORT_HINT() {
        return UiTextKt.tr(R.string.phone_port_hint, new Object[0]);
    }

    public final String getSUBMIT() {
        return UiTextKt.tr(R.string.phone_submit, new Object[0]);
    }

    public final String getCODE_INVALID() {
        return UiTextKt.tr(R.string.phone_code_invalid, new Object[0]);
    }

    public final String getPORT_INVALID() {
        return UiTextKt.tr(R.string.phone_port_invalid, new Object[0]);
    }

    public final String getWORKING() {
        return UiTextKt.tr(R.string.phone_working, new Object[0]);
    }

    public final String getSCANNING_PORTS() {
        return UiTextKt.tr(R.string.phone_scanning_ports, new Object[0]);
    }

    public final String getCONNECT_PORT_LABEL() {
        return UiTextKt.tr(R.string.phone_connect_port_label, new Object[0]);
    }

    public final String getCONNECT_PORT_HINT() {
        return UiTextKt.tr(R.string.phone_connect_port_hint, new Object[0]);
    }

    public final String getCONNECT_PORT_SUBMIT() {
        return UiTextKt.tr(R.string.phone_connect_port_submit, new Object[0]);
    }

    public final String getSUCCESS_LINE() {
        return UiTextKt.tr(R.string.phone_success, new Object[0]);
    }

    public final String successNote(HelperRestart restart) {
        Intrinsics.checkNotNullParameter(restart, "restart");
        return restart == HelperRestart.UsbCommand ? UiTextKt.tr(R.string.phone_success_note_usb, new Object[0]) : UiTextKt.tr(R.string.phone_success_note, new Object[0]);
    }

    public final String getSTART_USING() {
        return UiTextKt.tr(R.string.phone_start_using, new Object[0]);
    }

    public final String getSUCCESS_DONE() {
        return UiTextKt.tr(R.string.done, new Object[0]);
    }

    public final String getUSB_ASK() {
        return UiTextKt.tr(R.string.phone_usb_ask, new Object[0]);
    }

    public final String getUSB_TITLE() {
        return UiTextKt.tr(R.string.phone_usb_title, new Object[0]);
    }

    public final String getUSB_BODY() {
        return UiTextKt.tr(R.string.phone_usb_body, new Object[0]);
    }

    public final String getUSB_COPY() {
        return UiTextKt.tr(R.string.phone_usb_copy, new Object[0]);
    }

    public final String getUSB_COPIED() {
        return UiTextKt.tr(R.string.phone_usb_copied, new Object[0]);
    }

    public final Pair<String, String> usbCard(HelperRestart restart) {
        Intrinsics.checkNotNullParameter(restart, "restart");
        return restart == HelperRestart.UsbCommand ? TuplesKt.to(UiTextKt.tr(R.string.phone_usb_again_title, new Object[0]), UiTextKt.tr(R.string.phone_usb_again_body, new Object[0])) : TuplesKt.to(getUSB_TITLE(), getUSB_BODY());
    }

    /* JADX INFO: compiled from: PhoneSetupCopy.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/ui/PhoneSetupCopy$FailureCopy;", "", ChatSearchUnits.TITLE, "", ChatSearchUnits.BODY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FailureCopy {
        public static final int $stable = 0;
        private final String body;
        private final String title;

        public static /* synthetic */ FailureCopy copy$default(FailureCopy failureCopy, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failureCopy.title;
            }
            if ((i & 2) != 0) {
                str2 = failureCopy.body;
            }
            return failureCopy.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final FailureCopy copy(String title, String body) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            return new FailureCopy(title, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailureCopy)) {
                return false;
            }
            FailureCopy failureCopy = (FailureCopy) other;
            return Intrinsics.areEqual(this.title, failureCopy.title) && Intrinsics.areEqual(this.body, failureCopy.body);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.body.hashCode();
        }

        public String toString() {
            return "FailureCopy(title=" + this.title + ", body=" + this.body + ")";
        }

        public FailureCopy(String title, String body) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            this.title = title;
            this.body = body;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public final FailureCopy failure(BuiltinShellFailure f) {
        Intrinsics.checkNotNullParameter(f, "f");
        switch (WhenMappings.$EnumSwitchMapping$1[f.ordinal()]) {
            case 1:
                return new FailureCopy(UiTextKt.tr(R.string.fail_wrong_code, new Object[0]), UiTextKt.tr(R.string.fail_wrong_code_body, new Object[0]));
            case 2:
                return new FailureCopy(UiTextKt.tr(R.string.fail_window_closed, new Object[0]), UiTextKt.tr(R.string.fail_window_closed_body, new Object[0]));
            case 3:
                return new FailureCopy(UiTextKt.tr(R.string.fail_no_wifi, new Object[0]), UiTextKt.tr(R.string.fail_no_wifi_body, new Object[0]));
            case 4:
                return new FailureCopy(UiTextKt.tr(R.string.fail_wifi_not_allowed, new Object[0]), UiTextKt.tr(R.string.fail_wifi_not_allowed_body, new Object[0]));
            case 5:
                return new FailureCopy(UiTextKt.tr(R.string.fail_connect, new Object[0]), UiTextKt.tr(R.string.fail_connect_body, new Object[0]));
            case 6:
                return new FailureCopy(UiTextKt.tr(R.string.fail_not_local, new Object[0]), UiTextKt.tr(R.string.fail_not_local_body, new Object[0]));
            case 7:
                return new FailureCopy(UiTextKt.tr(R.string.fail_revoked, new Object[0]), UiTextKt.tr(R.string.fail_revoked_body, new Object[0]));
            case 8:
                return new FailureCopy(UiTextKt.tr(R.string.fail_key_unreadable, new Object[0]), UiTextKt.tr(R.string.fail_key_unreadable_body, new Object[0]));
            case 9:
                return new FailureCopy(UiTextKt.tr(R.string.fail_helper, new Object[0]), UiTextKt.tr(R.string.fail_helper_body, new Object[0]));
            case 10:
                return new FailureCopy(UiTextKt.tr(R.string.fail_usb_stopped, new Object[0]), UiTextKt.tr(R.string.fail_usb_stopped_body, new Object[0]));
            case 11:
                return new FailureCopy(UiTextKt.tr(R.string.fail_root_denied, new Object[0]), UiTextKt.tr(R.string.fail_root_denied_body, new Object[0]));
            case 12:
                return new FailureCopy(UiTextKt.tr(R.string.fail_root_no_answer, new Object[0]), UiTextKt.tr(R.string.fail_root_no_answer_body, new Object[0]));
            case 13:
                return new FailureCopy(UiTextKt.tr(R.string.fail_root_gone, new Object[0]), UiTextKt.tr(R.string.fail_root_gone_body, new Object[0]));
            case 14:
                return new FailureCopy(UiTextKt.tr(R.string.fail_root_no_shell, new Object[0]), UiTextKt.tr(R.string.fail_root_no_shell_body, new Object[0]));
            case 15:
                return new FailureCopy(UiTextKt.tr(R.string.fail_unknown, new Object[0]), UiTextKt.tr(R.string.fail_unknown_body, new Object[0]));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String fixLabel(BuiltinShellFix fix) {
        Intrinsics.checkNotNullParameter(fix, "fix");
        switch (WhenMappings.$EnumSwitchMapping$2[fix.ordinal()]) {
            case 1:
                return UiTextKt.tr(R.string.retry, new Object[0]);
            case 2:
                return UiTextKt.tr(R.string.phone_repair, new Object[0]);
            case 3:
                return UiTextKt.tr(R.string.phone_open_wifi, new Object[0]);
            case 4:
                return UiTextKt.tr(R.string.phone_open_wireless, new Object[0]);
            case 5:
                return getUSB_COPY();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getRECONNECT() {
        return UiTextKt.tr(R.string.phone_reconnect, new Object[0]);
    }

    public final boolean canReconnect(BuiltinShellStatus s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return (s instanceof BuiltinShellStatus.Failed) && ((BuiltinShellStatus.Failed) s).getFix() == BuiltinShellFix.Retry;
    }

    public final String getROW_TITLE() {
        return UiTextKt.tr(R.string.settings_phone_ops, new Object[0]);
    }

    public final String getROW_SUBTITLE() {
        return UiTextKt.tr(R.string.phone_row_sub, new Object[0]);
    }

    public final String usageNote(HelperRestart restart) {
        Intrinsics.checkNotNullParameter(restart, "restart");
        return restart == HelperRestart.UsbCommand ? UiTextKt.tr(R.string.phone_usage_note_usb, new Object[0]) : UiTextKt.tr(R.string.phone_usage_note, new Object[0]);
    }

    public final Pair<String, ValueTone> statusValue(BuiltinShellStatus s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (Intrinsics.areEqual(s, BuiltinShellStatus.Running.INSTANCE)) {
            return TuplesKt.to(UiTextKt.tr(R.string.sandbox_ready, new Object[0]), ValueTone.Ok);
        }
        if (Intrinsics.areEqual(s, BuiltinShellStatus.NotPaired.INSTANCE)) {
            return TuplesKt.to(UiTextKt.tr(R.string.settings_not_set, new Object[0]), ValueTone.Bad);
        }
        if (Intrinsics.areEqual(s, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE)) {
            return TuplesKt.to(UiTextKt.tr(R.string.phone_wireless_off, new Object[0]), ValueTone.Bad);
        }
        if (Intrinsics.areEqual(s, BuiltinShellStatus.Connecting.INSTANCE)) {
            return TuplesKt.to(UiTextKt.tr(R.string.phone_connecting, new Object[0]), ValueTone.Plain);
        }
        if (s instanceof BuiltinShellStatus.Failed) {
            return TuplesKt.to(UiTextKt.tr(R.string.phone_error, new Object[0]), ValueTone.Bad);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ String statusLine$default(PhoneSetupCopy phoneSetupCopy, BuiltinShellStatus builtinShellStatus, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return phoneSetupCopy.statusLine(builtinShellStatus, z, z2);
    }

    public final String statusLine(BuiltinShellStatus s, boolean usbDebugging, boolean rootStart) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (Intrinsics.areEqual(s, BuiltinShellStatus.Running.INSTANCE)) {
            return (usbDebugging || rootStart) ? UiTextKt.tr(R.string.phone_line_running, new Object[0]) : UiTextKt.tr(R.string.phone_line_running_no_usb, new Object[0]);
        }
        if (Intrinsics.areEqual(s, BuiltinShellStatus.NotPaired.INSTANCE)) {
            return UiTextKt.tr(R.string.phone_line_not_paired, new Object[0]);
        }
        if (Intrinsics.areEqual(s, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE)) {
            return UiTextKt.tr(R.string.phone_line_wireless_off, new Object[0]);
        }
        if (Intrinsics.areEqual(s, BuiltinShellStatus.Connecting.INSTANCE)) {
            return rootStart ? getROOT_STARTING_LINE() : UiTextKt.tr(R.string.phone_connecting, new Object[0]);
        }
        if (!(s instanceof BuiltinShellStatus.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        BuiltinShellFailure reason = ((BuiltinShellStatus.Failed) s).getReason();
        int i = WhenMappings.$EnumSwitchMapping$1[reason.ordinal()];
        if (i == 3) {
            return getNO_WIFI_LINE();
        }
        if (i == 4) {
            return UiTextKt.tr(R.string.phone_line_joined, failure(((BuiltinShellStatus.Failed) s).getReason()).getTitle(), getWIFI_NOT_ALLOWED_LINE());
        }
        if (i == 10 || ROOT_FAILURES.contains(reason)) {
            return failure(((BuiltinShellStatus.Failed) s).getReason()).getBody();
        }
        return failure(((BuiltinShellStatus.Failed) s).getReason()).getTitle();
    }

    public final String getNO_WIFI_LINE() {
        return UiTextKt.tr(R.string.phone_no_wifi_line, new Object[0]);
    }

    public final String getROOT_STARTING_LINE() {
        return UiTextKt.tr(R.string.phone_root_line_starting, new Object[0]);
    }

    public final Set<BuiltinShellFailure> getROOT_FAILURES() {
        return ROOT_FAILURES;
    }

    public final String getROOT_GROUP() {
        return UiTextKt.tr(R.string.phone_root_group, new Object[0]);
    }

    public final String getROOT_STATUS_TITLE() {
        return UiTextKt.tr(R.string.phone_root_status, new Object[0]);
    }

    public final String getROOT_AVAILABLE() {
        return UiTextKt.tr(R.string.phone_root_available, new Object[0]);
    }

    public final String getROOT_AUTO() {
        return UiTextKt.tr(R.string.phone_root_auto, new Object[0]);
    }

    public final String getROOT_START() {
        return UiTextKt.tr(R.string.phone_root_start, new Object[0]);
    }

    public final String getROOT_COMMANDS_GROUP() {
        return UiTextKt.tr(R.string.phone_root_commands_group, new Object[0]);
    }

    public final String getROOT_COMMANDS() {
        return UiTextKt.tr(R.string.phone_root_commands, new Object[0]);
    }

    public final String getROOT_COMMANDS_TITLE() {
        return UiTextKt.tr(R.string.phone_root_commands_title, new Object[0]);
    }

    public final String getROOT_COMMANDS_WARNING() {
        return UiTextKt.tr(R.string.phone_root_commands_warning, new Object[0]);
    }

    public final String getROOT_COMMANDS_CONFIRM() {
        return UiTextKt.tr(R.string.phone_root_commands_confirm, new Object[0]);
    }

    public final String getROOT_NOTE() {
        return UiTextKt.tr(R.string.phone_root_note, new Object[0]);
    }

    public final String getROOT_COMMANDS_NOTE() {
        return UiTextKt.tr(R.string.phone_root_commands_note, new Object[0]);
    }

    public final String getROOT_PENDING() {
        return UiTextKt.tr(R.string.phone_root_pending, new Object[0]);
    }

    public final String rootEntryLine(boolean commands) {
        return UiTextKt.tr(commands ? R.string.phone_root_entry_on : R.string.phone_root_entry_off, new Object[0]);
    }

    public final String rootStatusLine(RootGrant grant) {
        Intrinsics.checkNotNullParameter(grant, "grant");
        return UiTextKt.tr(grant == RootGrant.Granted ? R.string.phone_root_authorized : R.string.phone_root_unauthorized, new Object[0]);
    }

    public final String rootStartLine(RootGrant grant) {
        Intrinsics.checkNotNullParameter(grant, "grant");
        switch (WhenMappings.$EnumSwitchMapping$3[grant.ordinal()]) {
            case 1:
                return getROOT_PENDING();
            case 2:
                return UiTextKt.tr(R.string.phone_root_denied_sub, new Object[0]);
            case 3:
                return UiTextKt.tr(R.string.phone_root_no_answer_sub, new Object[0]);
            case 4:
                return UiTextKt.tr(R.string.phone_root_no_shell_sub, new Object[0]);
            case 5:
                return UiTextKt.tr(R.string.phone_root_authorize, new Object[0]);
            case 6:
                return UiTextKt.tr(R.string.phone_root_start_sub, new Object[0]);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String rootCommandsLine(boolean on, RootGrant grant) {
        Intrinsics.checkNotNullParameter(grant, "grant");
        if (grant == RootGrant.Pending) {
            return getROOT_PENDING();
        }
        if (on || !(grant == RootGrant.Denied || grant == RootGrant.NoAnswer)) {
            return on ? UiTextKt.tr(R.string.phone_root_commands_on, new Object[0]) : UiTextKt.tr(R.string.phone_root_commands_sub, new Object[0]);
        }
        return UiTextKt.tr(R.string.phone_root_commands_denied, new Object[0]);
    }

    public final String getWIFI_NOT_ALLOWED_LINE() {
        return UiTextKt.tr(R.string.phone_wifi_not_allowed_line, new Object[0]);
    }

    public final String getREPAIR() {
        return UiTextKt.tr(R.string.phone_repair, new Object[0]);
    }

    public final String getREPAIR_SUBTITLE() {
        return UiTextKt.tr(R.string.phone_repair_sub, new Object[0]);
    }

    public final String getUNPAIR() {
        return UiTextKt.tr(R.string.phone_unpair, new Object[0]);
    }

    public final String getUNPAIR_SUBTITLE() {
        return UiTextKt.tr(R.string.phone_unpair_sub, new Object[0]);
    }

    public final String getUNPAIR_TITLE() {
        return UiTextKt.tr(R.string.phone_unpair_title, new Object[0]);
    }

    public final String getUNPAIR_BODY() {
        return UiTextKt.tr(R.string.phone_unpair_body, new Object[0]);
    }

    public final String getUNPAIR_CONFIRM() {
        return UiTextKt.tr(R.string.phone_unpair_confirm, new Object[0]);
    }

    public final String getDEGRADED_LINE() {
        return UiTextKt.tr(R.string.phone_degraded, new Object[0]);
    }

    public final String getDEGRADED_ACTION() {
        return UiTextKt.tr(R.string.chat_go_settings, new Object[0]);
    }

    public final String getCHANNEL_NAME() {
        return UiTextKt.tr(R.string.phone_channel, new Object[0]);
    }

    public final String getNOTIFY_ENTER_TITLE() {
        return UiTextKt.tr(R.string.phone_notify_enter_title, new Object[0]);
    }

    public final String getNOTIFY_ENTER_TEXT() {
        return UiTextKt.tr(R.string.phone_notify_enter_text, new Object[0]);
    }

    public final String getNOTIFY_WINDOW_FOUND() {
        return UiTextKt.tr(R.string.phone_notify_window_found, new Object[0]);
    }

    public final String getNOTIFY_CODE_INVALID() {
        return UiTextKt.tr(R.string.phone_notify_code_invalid, new Object[0]);
    }

    public final String notifyRetry(BuiltinShellFailure f) {
        Intrinsics.checkNotNullParameter(f, "f");
        switch (WhenMappings.$EnumSwitchMapping$1[f.ordinal()]) {
            case 1:
                return UiTextKt.tr(R.string.phone_notify_retry_code, new Object[0]);
            case 2:
                return UiTextKt.tr(R.string.phone_notify_retry_window, new Object[0]);
            default:
                return failure(f).getTitle();
        }
    }

    public final String getNOTIFY_ACTION() {
        return UiTextKt.tr(R.string.phone_notify_action, new Object[0]);
    }

    public final String getNOTIFY_INPUT_LABEL() {
        return UiTextKt.tr(R.string.phone_notify_input, new Object[0]);
    }

    public final String getNOTIFY_WORKING() {
        return UiTextKt.tr(R.string.phone_notify_working, new Object[0]);
    }

    public final String getNOTIFY_DONE_TITLE() {
        return UiTextKt.tr(R.string.phone_notify_done_title, new Object[0]);
    }

    public final String getNOTIFY_DONE_TEXT() {
        return UiTextKt.tr(R.string.phone_notify_done_text, new Object[0]);
    }

    public final String getNOTIFY_PROBLEM_TEXT() {
        return UiTextKt.tr(R.string.phone_notify_problem, new Object[0]);
    }
}
