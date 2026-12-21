package com.openminis.app.browser;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.mibot.cap.web.SiteRegistry;
import com.mibot.cap.web.TabBudget;
import com.mibot.cap.web.WebFiles;
import com.mibot.cap.web.WebHost;
import com.mibot.cap.web.WebScreen;
import com.mibot.cap.web.WebTabPool;
import com.mibot.cap.web.cdp.WebDevtools;
import com.mibot.core.cap.web.DownloadInfo;
import com.mibot.core.cap.web.EvalJs;
import com.mibot.core.cap.web.NavResult;
import com.mibot.core.cap.web.PageText;
import com.mibot.core.cap.web.TabInfo;
import com.mibot.core.cap.web.WebPoint;
import com.mibot.core.cap.web.WebPort;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import com.mibot.core.uistate.WebInfo;
import com.openminis.app.data.model.SubAgentLimits;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: MikaBrowserAdapter.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0012\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0007H\u0002J,\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ\u0016\u0010!\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\"J\u0016\u0010$\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\"J\u001e\u0010%\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ\u001e\u0010&\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ\u001e\u0010'\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ\u001e\u0010(\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ\u001e\u0010)\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ\u0016\u0010*\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\"J\u001e\u0010+\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ\u001e\u0010,\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ\u0016\u0010-\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\"J\u001e\u0010.\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ\u001e\u0010/\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ\u0018\u00100\u001a\u00020\u00162\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0005H\u0002J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\n \r*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/openminis/app/browser/MikaBrowserAdapter;", "", "context", "Landroid/content/Context;", "taskId", "", "screenOverride", "Lcom/mibot/core/cap/web/WebPort;", "screenBuilder", "Lkotlin/Function0;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/mibot/core/cap/web/WebPort;Lkotlin/jvm/functions/Function0;)V", "appContext", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "screen", "building", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ensureScreen", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultStack", "execute", "Lcom/openminis/app/browser/BrowserActionResult;", "input", "Lcom/openminis/app/browser/BrowserActionInput;", "singleTab", "", "owner", "(Lcom/openminis/app/browser/BrowserActionInput;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "port", "(Lcom/mibot/core/cap/web/WebPort;Lcom/openminis/app/browser/BrowserActionInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "navigate", "getText", "(Lcom/mibot/core/cap/web/WebPort;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReadable", "getPageInfo", "click", "type", "scroll", "hover", "executeJs", "screenshot", "newTab", "closeTab", "listTabs", "findElements", "getBackbone", "resultOf", "r", "Lcom/mibot/core/uistate/ActionResult;", "label", "toJpeg", "", "bitmap", "Landroid/graphics/Bitmap;", "Companion", "app_githubDebug"}, k = BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class MikaBrowserAdapter {

    @Deprecated
    public static final int MAX_TEXT = 20000;
    private final Context appContext;
    private final AtomicBoolean building;
    private volatile WebPort screen;
    private final Function0<WebPort> screenBuilder;
    private final WebPort screenOverride;
    private final String taskId;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BrowserAction.values().length];
            try {
                iArr[BrowserAction.NAVIGATE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[BrowserAction.GET_TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[BrowserAction.GET_READABLE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[BrowserAction.GET_PAGE_INFO.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[BrowserAction.CLICK.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[BrowserAction.TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[BrowserAction.SCROLL.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[BrowserAction.HOVER.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[BrowserAction.EXECUTE_JS.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[BrowserAction.SCREENSHOT.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[BrowserAction.NEW_TAB.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr[BrowserAction.CLOSE_TAB.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr[BrowserAction.LIST_TABS.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr[BrowserAction.FIND_ELEMENTS.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr[BrowserAction.GET_BACKBONE.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$click$1, reason: invalid class name */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {0, 0, 0, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 2, 2, 2}, l = {182, 185, 191}, m = "click", n = {"this", "port", "input", "this", "el", "this", "x", "y"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.click(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$closeTab$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {0}, l = {257}, m = "closeTab", n = {"tabId"}, s = {"L$0"})
    static final class C00921 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00921(Continuation<? super C00921> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.closeTab(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {0, 0}, l = {99, 103}, m = "execute", n = {"this", "input"}, s = {"L$0", "L$1"})
    static final class C00941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00941(Continuation<? super C00941> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.execute(null, false, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$executeJs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {}, l = {225}, m = "executeJs", n = {}, s = {})
    static final class C00951 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00951(Continuation<? super C00951> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.executeJs(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$findElements$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {0}, l = {274}, m = "findElements", n = {"input"}, s = {"L$0"})
    static final class C00961 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00961(Continuation<? super C00961> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.findElements(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$getBackbone$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {0}, l = {287}, m = "getBackbone", n = {"input"}, s = {"L$0"})
    static final class C00971 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00971(Continuation<? super C00971> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.getBackbone(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$getPageInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {}, l = {164}, m = "getPageInfo", n = {}, s = {})
    static final class C00981 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00981(Continuation<? super C00981> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.getPageInfo(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$getReadable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {}, l = {155}, m = "getReadable", n = {}, s = {})
    static final class C00991 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00991(Continuation<? super C00991> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.getReadable(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$getText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {}, l = {147}, m = "getText", n = {}, s = {})
    static final class C01001 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01001(Continuation<? super C01001> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.getText(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$hover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {0, 0, 0}, l = {219}, m = "hover", n = {"this", "x", "y"}, s = {"L$0", "I$0", "I$1"})
    static final class C01011 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01011(Continuation<? super C01011> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.hover(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$listTabs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {}, l = {262}, m = "listTabs", n = {}, s = {})
    static final class C01021 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01021(Continuation<? super C01021> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.listTabs(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$navigate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {}, l = {133}, m = "navigate", n = {}, s = {})
    static final class C01031 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01031(Continuation<? super C01031> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.navigate(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$newTab$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {}, l = {248}, m = "newTab", n = {}, s = {})
    static final class C01041 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01041(Continuation<? super C01041> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.newTab(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$screenshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {0}, l = {233}, m = "screenshot", n = {"this"}, s = {"L$0"})
    static final class C01051 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01051(Continuation<? super C01051> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.screenshot(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$scroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {0, 0, 0, 0, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 2, 2}, l = {209, 211, 212}, m = "scroll", n = {"this", "port", "input", "down", "this", "down", "this", "down"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "I$0", "L$0", "I$0"})
    static final class C01061 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01061(Continuation<? super C01061> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.scroll(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$type$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter", f = "MikaBrowserAdapter.kt", i = {0, 0, 0, 0, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 2, 2}, l = {197, SubAgentLimits.DESCRIPTION_MAX_LENGTH, 202}, m = "type", n = {"this", "port", "input", "text", "this", "text", "this", "text"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0", "L$1"})
    static final class C01071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C01071(Continuation<? super C01071> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaBrowserAdapter.this.type(null, null, (Continuation) this);
        }
    }

    public MikaBrowserAdapter(Context context, String taskId, WebPort screenOverride, Function0<? extends WebPort> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.taskId = taskId;
        this.screenOverride = screenOverride;
        this.screenBuilder = function0;
        this.appContext = context.getApplicationContext();
        this.screen = this.screenOverride;
        this.building = new AtomicBoolean(false);
    }

    public /* synthetic */ MikaBrowserAdapter(Context context, String str, WebPort webPort, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? "mika" : str, (i & 4) != 0 ? null : webPort, (i & 8) != 0 ? null : function0);
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$ensureScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/web/WebPort;", "Lkotlinx/coroutines/CoroutineScope;"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.MikaBrowserAdapter$ensureScreen$3", f = "MikaBrowserAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebPort>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MikaBrowserAdapter.this.new AnonymousClass3(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WebPort> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            WebPort webPortDefaultStack;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (MikaBrowserAdapter.this.building.compareAndSet(false, true)) {
                        try {
                            MikaBrowserAdapter mikaBrowserAdapter = MikaBrowserAdapter.this;
                            Function0 function0 = MikaBrowserAdapter.this.screenBuilder;
                            if (function0 == null || (webPortDefaultStack = (WebPort) function0.invoke()) == null) {
                                webPortDefaultStack = MikaBrowserAdapter.this.defaultStack();
                            }
                            mikaBrowserAdapter.screen = webPortDefaultStack;
                            MikaBrowserAdapter.this.building.set(false);
                        } catch (Throwable th) {
                            MikaBrowserAdapter.this.building.set(false);
                            throw th;
                        }
                    }
                    WebPort webPort = MikaBrowserAdapter.this.screen;
                    if (webPort != null) {
                        return webPort;
                    }
                    throw new IllegalStateException("Omega browser stack not built".toString());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object ensureScreen(Continuation<? super WebPort> continuation) {
        WebPort it = this.screen;
        if (it != null) {
            return it;
        }
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebPort defaultStack() {
        DisplayMetrics dm = Resources.getSystem().getDisplayMetrics();
        Context context = this.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "appContext");
        WebHost host = new WebHost(context, dm.widthPixels, dm.heightPixels, dm.densityDpi);
        Context context2 = this.appContext;
        Intrinsics.checkNotNullExpressionValue(context2, "appContext");
        WebTabPool pool = new WebTabPool(context2, host, 0, (TabBudget) null, (List) null, (SiteRegistry) null, (WebDevtools) null, 124, (DefaultConstructorMarker) null);
        return new WebScreen(pool, this.taskId, host, C00931.INSTANCE, (WebFiles) null, (Function0) null, 48, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.MikaBrowserAdapter$defaultStack$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    /* synthetic */ class C00931 extends FunctionReferenceImpl implements Function0<Long> {
        public static final C00931 INSTANCE = new C00931();

        C00931() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m18invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public static /* synthetic */ Object execute$default(MikaBrowserAdapter mikaBrowserAdapter, BrowserActionInput browserActionInput, boolean z, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return mikaBrowserAdapter.execute(browserActionInput, z, str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object execute(BrowserActionInput input, boolean z, String str, Continuation<? super BrowserActionResult> continuation) {
        C00941 c00941;
        MikaBrowserAdapter mikaBrowserAdapter;
        Object objEnsureScreen;
        if (continuation instanceof C00941) {
            c00941 = (C00941) continuation;
            if ((c00941.label & Integer.MIN_VALUE) != 0) {
                c00941.label -= Integer.MIN_VALUE;
            } else {
                c00941 = new C00941(continuation);
            }
        } else {
            c00941 = new C00941(continuation);
        }
        Object $result = c00941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00941.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    mikaBrowserAdapter = this;
                    c00941.L$0 = mikaBrowserAdapter;
                    c00941.L$1 = input;
                    c00941.label = 1;
                    objEnsureScreen = mikaBrowserAdapter.ensureScreen(c00941);
                    if (objEnsureScreen == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                    input = (BrowserActionInput) c00941.L$1;
                    mikaBrowserAdapter = (MikaBrowserAdapter) c00941.L$0;
                    ResultKt.throwOnFailure($result);
                    objEnsureScreen = $result;
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            WebPort port = (WebPort) objEnsureScreen;
            c00941.L$0 = null;
            c00941.L$1 = null;
            c00941.label = 2;
            Object objDispatch = mikaBrowserAdapter.dispatch(port, input, c00941);
            if (objDispatch == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objDispatch;
        } catch (Throwable e) {
            BrowserActionResult.Companion companion = BrowserActionResult.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            return companion.error("Omega browser unavailable: " + message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dispatch(WebPort port, BrowserActionInput input, Continuation<? super BrowserActionResult> continuation) {
        switch (WhenMappings.$EnumSwitchMapping$0[input.getAction().ordinal()]) {
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                return navigate(port, input, continuation);
            case 2:
                return getText(port, continuation);
            case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                return getReadable(port, continuation);
            case 4:
                return getPageInfo(port, continuation);
            case 5:
                return click(port, input, continuation);
            case BrowserTabPool.MAX_TABS_WITH_AGENTS /* 6 */:
                return type(port, input, continuation);
            case 7:
                return scroll(port, input, continuation);
            case BrowserTabPoolRegistry.GLOBAL_TAB_CAP /* 8 */:
                return hover(port, input, continuation);
            case 9:
                return executeJs(port, input, continuation);
            case SubAgentLimits.MAX_COUNT /* 10 */:
                return screenshot(port, continuation);
            case 11:
                return newTab(port, input, continuation);
            case 12:
                return closeTab(port, input, continuation);
            case 13:
                return listTabs(port, continuation);
            case 14:
                return findElements(port, input, continuation);
            case 15:
                return getBackbone(port, input, continuation);
            default:
                return BrowserActionResult.INSTANCE.error("Omega browser: action '" + input.getAction().getValue() + "' is not wired in this bridge yet (pending = set_user_agent, set_viewport, get_cookies, set_cookies, fetch, scroll_and_collect, wait_for_dom_stable)");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object navigate(WebPort port, BrowserActionInput input, Continuation<? super BrowserActionResult> continuation) {
        C01031 c01031;
        Object objNavigate;
        if (continuation instanceof C01031) {
            c01031 = (C01031) continuation;
            if ((c01031.label & Integer.MIN_VALUE) != 0) {
                c01031.label -= Integer.MIN_VALUE;
            } else {
                c01031 = new C01031(continuation);
            }
        } else {
            c01031 = new C01031(continuation);
        }
        Object $result = c01031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01031.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String url = input.getUrl();
                if (url == null) {
                    return BrowserActionResult.INSTANCE.error("navigate needs a url");
                }
                c01031.label = 1;
                objNavigate = port.navigate(url, false, c01031);
                if (objNavigate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                ResultKt.throwOnFailure($result);
                objNavigate = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        NavResult r = (NavResult) objNavigate;
        StringBuilder $this$navigate_u24lambda_u246 = new StringBuilder();
        $this$navigate_u24lambda_u246.append(r.getLoaded() ? "Loaded" : "Navigating");
        $this$navigate_u24lambda_u246.append(": " + r.getTab().getUrl());
        Integer httpStatus = r.getHttpStatus();
        if (httpStatus != null) {
            $this$navigate_u24lambda_u246.append(" (HTTP " + httpStatus.intValue() + ")");
        }
        String it = r.getNetError();
        if (it != null) {
            $this$navigate_u24lambda_u246.append(" netError=" + it);
        }
        String it2 = r.getUpgradedFrom();
        if (it2 != null) {
            $this$navigate_u24lambda_u246.append(" upgraded from " + it2);
        }
        DownloadInfo it3 = r.getDownload();
        if (it3 != null) {
            $this$navigate_u24lambda_u246.append(" download=" + it3.getFile());
        }
        Boolean settled = r.getSettled();
        if (settled != null) {
            $this$navigate_u24lambda_u246.append(" settled=" + (settled.booleanValue()));
        }
        return new BrowserActionResult($this$navigate_u24lambda_u246.toString(), r.getLoaded() || r.getHttpStatus() != null, null, null, null, null, r.getTab().getUrl(), null, 188, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object getText(WebPort port, Continuation<? super BrowserActionResult> continuation) {
        C01001 c01001;
        Object objSnapshot;
        if (continuation instanceof C01001) {
            c01001 = (C01001) continuation;
            if ((c01001.label & Integer.MIN_VALUE) != 0) {
                c01001.label -= Integer.MIN_VALUE;
            } else {
                c01001 = new C01001(continuation);
            }
        } else {
            c01001 = new C01001(continuation);
        }
        Object $result = c01001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01001.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c01001.label = 1;
                objSnapshot = port.snapshot(c01001);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                ResultKt.throwOnFailure($result);
                objSnapshot = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot snap = (ScreenSnapshot) objSnapshot;
        String strJoinToString$default = CollectionsKt.joinToString$default(snap.getElements(), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.browser.MikaBrowserAdapter$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return MikaBrowserAdapter.getText$lambda$7((UiElement) obj);
            }
        }, 30, (Object) null);
        if (StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = "(no text)";
        }
        String text = strJoinToString$default;
        String strTake = StringsKt.take(text, MAX_TEXT);
        WebInfo web = snap.getWeb();
        return new BrowserActionResult(strTake, false, null, null, null, null, web != null ? web.getUrl() : null, null, 190, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getText$lambda$7(UiElement e) {
        String role;
        Intrinsics.checkNotNullParameter(e, "e");
        if (StringsKt.isBlank(e.getName())) {
            role = e.getRole();
        } else {
            role = e.getRole() + ": " + e.getName();
        }
        return role;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object getReadable(WebPort port, Continuation<? super BrowserActionResult> continuation) {
        C00991 c00991;
        Object page$default;
        if (continuation instanceof C00991) {
            c00991 = (C00991) continuation;
            if ((c00991.label & Integer.MIN_VALUE) != 0) {
                c00991.label -= Integer.MIN_VALUE;
            } else {
                c00991 = new C00991(continuation);
            }
        } else {
            c00991 = new C00991(continuation);
        }
        Object $result = c00991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00991.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c00991.label = 1;
                page$default = WebPort.DefaultImpls.readPage$default(port, MAX_TEXT, 0, false, c00991, 4, (Object) null);
                if (page$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                ResultKt.throwOnFailure($result);
                page$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PageText page = (PageText) page$default;
        String text = page.getText();
        if (StringsKt.isBlank(text)) {
            text = "(empty page)";
        }
        String body = text;
        return new BrowserActionResult(body, false, null, null, null, null, page.getUrl(), null, 190, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object getPageInfo(WebPort port, Continuation<? super BrowserActionResult> continuation) {
        C00981 c00981;
        Object objSnapshot;
        String url;
        String title;
        if (continuation instanceof C00981) {
            c00981 = (C00981) continuation;
            if ((c00981.label & Integer.MIN_VALUE) != 0) {
                c00981.label -= Integer.MIN_VALUE;
            } else {
                c00981 = new C00981(continuation);
            }
        } else {
            c00981 = new C00981(continuation);
        }
        Object $result = c00981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00981.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c00981.label = 1;
                objSnapshot = port.snapshot(c00981);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                ResultKt.throwOnFailure($result);
                objSnapshot = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot snap = (ScreenSnapshot) objSnapshot;
        WebInfo web = snap.getWeb();
        String title2 = "";
        if (web == null || (url = web.getUrl()) == null) {
            url = "";
        }
        WebInfo web2 = snap.getWeb();
        if (web2 != null && (title = web2.getTitle()) != null) {
            title2 = title;
        }
        int w = snap.getWidth();
        int h = snap.getHeight();
        int elems = snap.getElements().size();
        return new BrowserActionResult("URL: " + url + "\nTitle: " + title2 + "\nViewport: " + w + "x" + h + "\nElements: " + elems, false, null, null, null, null, url, null, 190, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0098  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:46:0x0117  */
    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x012c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0144 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x0171  */
    /* JADX WARN: Code duplicated, block: B:60:0x017a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object click(WebPort webPort, BrowserActionInput browserActionInput, Continuation<? super BrowserActionResult> continuation) {
        AnonymousClass1 anonymousClass1;
        BrowserActionInput input;
        WebPort port;
        MikaBrowserAdapter mikaBrowserAdapter;
        Object objSnapshot;
        MikaBrowserAdapter mikaBrowserAdapter2;
        BrowserActionInput input2;
        WebPort port2;
        Integer coordinateX;
        int x;
        Integer coordinateY;
        int y;
        Object objTapXY;
        int y2;
        ScreenSnapshot snap;
        Iterator it;
        Object element$iv;
        UiElement el;
        Object objTapRef;
        UiElement el2;
        UiElement it2;
        boolean z;
        String name;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                input = browserActionInput;
                port = webPort;
                if (input.getSelector() != null) {
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = port;
                    anonymousClass1.L$2 = input;
                    anonymousClass1.label = 1;
                    objSnapshot = port.snapshot(anonymousClass1);
                    if (objSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mikaBrowserAdapter2 = this;
                    input2 = input;
                    port2 = port;
                    snap = (ScreenSnapshot) objSnapshot;
                    Iterable $this$firstOrNull$iv = snap.getElements();
                    it = $this$firstOrNull$iv.iterator();
                    do {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (UiElement) element$iv;
                            if (!Intrinsics.areEqual(it2.getName(), input2.getSelector()) || Intrinsics.areEqual(it2.getRole(), input2.getSelector())) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            element$iv = null;
                        }
                        el = (UiElement) element$iv;
                        if (el != null) {
                            String ref = el.getRef();
                            String snapshotId = snap.getSnapshotId();
                            anonymousClass1.L$0 = mikaBrowserAdapter2;
                            anonymousClass1.L$1 = el;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 2;
                            objTapRef = port2.tapRef(ref, snapshotId, anonymousClass1);
                            if (objTapRef == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            el2 = el;
                            ActionResult actionResult = (ActionResult) objTapRef;
                            name = el2.getName();
                            if (StringsKt.isBlank(name)) {
                                name = el2.getRole();
                            }
                            return mikaBrowserAdapter2.resultOf(actionResult, "click '" + ((Object) name) + "'");
                        }
                        mikaBrowserAdapter = mikaBrowserAdapter2;
                        port = port2;
                        input = input2;
                    } while (!z);
                    el = (UiElement) element$iv;
                    if (el != null) {
                        String ref2 = el.getRef();
                        String snapshotId2 = snap.getSnapshotId();
                        anonymousClass1.L$0 = mikaBrowserAdapter2;
                        anonymousClass1.L$1 = el;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 2;
                        objTapRef = port2.tapRef(ref2, snapshotId2, anonymousClass1);
                        if (objTapRef == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        el2 = el;
                        ActionResult actionResult2 = (ActionResult) objTapRef;
                        name = el2.getName();
                        if (StringsKt.isBlank(name)) {
                            name = el2.getRole();
                        }
                        return mikaBrowserAdapter2.resultOf(actionResult2, "click '" + ((Object) name) + "'");
                    }
                    mikaBrowserAdapter = mikaBrowserAdapter2;
                    port = port2;
                    input = input2;
                } else {
                    mikaBrowserAdapter = this;
                }
                coordinateX = input.getCoordinateX();
                if (coordinateX == null) {
                    return BrowserActionResult.INSTANCE.error("click needs a selector or coordinate_x/y");
                }
                x = coordinateX.intValue();
                coordinateY = input.getCoordinateY();
                if (coordinateY == null) {
                    return BrowserActionResult.INSTANCE.error("click needs a coordinate_y");
                }
                y = coordinateY.intValue();
                anonymousClass1.L$0 = mikaBrowserAdapter;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.I$0 = x;
                anonymousClass1.I$1 = y;
                anonymousClass1.label = 3;
                objTapXY = port.tapXY(x, y, anonymousClass1);
                if (objTapXY == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y2 = y;
                ActionResult r = (ActionResult) objTapXY;
                return mikaBrowserAdapter.resultOf(r, "click @(" + x + "," + y2 + ")");
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                input2 = (BrowserActionInput) anonymousClass1.L$2;
                port2 = (WebPort) anonymousClass1.L$1;
                mikaBrowserAdapter2 = (MikaBrowserAdapter) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objSnapshot = $result;
                snap = (ScreenSnapshot) objSnapshot;
                Iterable $this$firstOrNull$iv2 = snap.getElements();
                it = $this$firstOrNull$iv2.iterator();
                do {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it2 = (UiElement) element$iv;
                        if (Intrinsics.areEqual(it2.getName(), input2.getSelector())) {
                            z = true;
                        } else {
                            z = true;
                        }
                    } else {
                        element$iv = null;
                    }
                    el = (UiElement) element$iv;
                    if (el != null) {
                        String ref3 = el.getRef();
                        String snapshotId3 = snap.getSnapshotId();
                        anonymousClass1.L$0 = mikaBrowserAdapter2;
                        anonymousClass1.L$1 = el;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 2;
                        objTapRef = port2.tapRef(ref3, snapshotId3, anonymousClass1);
                        if (objTapRef == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        el2 = el;
                        ActionResult actionResult3 = (ActionResult) objTapRef;
                        name = el2.getName();
                        if (StringsKt.isBlank(name)) {
                            name = el2.getRole();
                        }
                        return mikaBrowserAdapter2.resultOf(actionResult3, "click '" + ((Object) name) + "'");
                    }
                    mikaBrowserAdapter = mikaBrowserAdapter2;
                    port = port2;
                    input = input2;
                    coordinateX = input.getCoordinateX();
                    if (coordinateX == null) {
                        return BrowserActionResult.INSTANCE.error("click needs a selector or coordinate_x/y");
                    }
                    x = coordinateX.intValue();
                    coordinateY = input.getCoordinateY();
                    if (coordinateY == null) {
                        return BrowserActionResult.INSTANCE.error("click needs a coordinate_y");
                    }
                    y = coordinateY.intValue();
                    anonymousClass1.L$0 = mikaBrowserAdapter;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.I$0 = x;
                    anonymousClass1.I$1 = y;
                    anonymousClass1.label = 3;
                    objTapXY = port.tapXY(x, y, anonymousClass1);
                    if (objTapXY == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    y2 = y;
                    ActionResult r2 = (ActionResult) objTapXY;
                    return mikaBrowserAdapter.resultOf(r2, "click @(" + x + "," + y2 + ")");
                } while (!z);
                el = (UiElement) element$iv;
                if (el != null) {
                    String ref4 = el.getRef();
                    String snapshotId4 = snap.getSnapshotId();
                    anonymousClass1.L$0 = mikaBrowserAdapter2;
                    anonymousClass1.L$1 = el;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                    objTapRef = port2.tapRef(ref4, snapshotId4, anonymousClass1);
                    if (objTapRef == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    el2 = el;
                    ActionResult actionResult4 = (ActionResult) objTapRef;
                    name = el2.getName();
                    if (StringsKt.isBlank(name)) {
                        name = el2.getRole();
                    }
                    return mikaBrowserAdapter2.resultOf(actionResult4, "click '" + ((Object) name) + "'");
                }
                mikaBrowserAdapter = mikaBrowserAdapter2;
                port = port2;
                input = input2;
                coordinateX = input.getCoordinateX();
                if (coordinateX == null) {
                    return BrowserActionResult.INSTANCE.error("click needs a selector or coordinate_x/y");
                }
                x = coordinateX.intValue();
                coordinateY = input.getCoordinateY();
                if (coordinateY == null) {
                    return BrowserActionResult.INSTANCE.error("click needs a coordinate_y");
                }
                y = coordinateY.intValue();
                anonymousClass1.L$0 = mikaBrowserAdapter;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.I$0 = x;
                anonymousClass1.I$1 = y;
                anonymousClass1.label = 3;
                objTapXY = port.tapXY(x, y, anonymousClass1);
                if (objTapXY == coroutine_suspended) {
                    return coroutine_suspended;
                }
                y2 = y;
                ActionResult r3 = (ActionResult) objTapXY;
                return mikaBrowserAdapter.resultOf(r3, "click @(" + x + "," + y2 + ")");
            case 2:
                el2 = (UiElement) anonymousClass1.L$1;
                MikaBrowserAdapter mikaBrowserAdapter3 = (MikaBrowserAdapter) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                mikaBrowserAdapter2 = mikaBrowserAdapter3;
                objTapRef = $result;
                ActionResult actionResult5 = (ActionResult) objTapRef;
                name = el2.getName();
                if (StringsKt.isBlank(name)) {
                    name = el2.getRole();
                }
                return mikaBrowserAdapter2.resultOf(actionResult5, "click '" + ((Object) name) + "'");
            case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                y2 = anonymousClass1.I$1;
                x = anonymousClass1.I$0;
                mikaBrowserAdapter = (MikaBrowserAdapter) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objTapXY = $result;
                ActionResult r4 = (ActionResult) objTapXY;
                return mikaBrowserAdapter.resultOf(r4, "click @(" + x + "," + y2 + ")");
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x009b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:50:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object type(WebPort webPort, BrowserActionInput browserActionInput, Continuation<? super BrowserActionResult> continuation) {
        C01071 c01071;
        BrowserActionInput input;
        WebPort port;
        Object objSnapshot;
        MikaBrowserAdapter mikaBrowserAdapter;
        String text;
        ScreenSnapshot snap;
        String s;
        UiElement uiElement;
        UiElement el;
        Object objTypeText;
        String text2;
        MikaBrowserAdapter mikaBrowserAdapter2;
        Object objTypeText2;
        Iterator it;
        Object element$iv;
        UiElement it2;
        boolean z;
        ActionResult r;
        if (continuation instanceof C01071) {
            c01071 = (C01071) continuation;
            if ((c01071.label & Integer.MIN_VALUE) != 0) {
                c01071.label -= Integer.MIN_VALUE;
            } else {
                c01071 = new C01071(continuation);
            }
        } else {
            c01071 = new C01071(continuation);
        }
        Object $result = c01071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01071.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                input = browserActionInput;
                port = webPort;
                String text3 = input.getText();
                if (text3 == null) {
                    return BrowserActionResult.INSTANCE.error("type needs text");
                }
                c01071.L$0 = this;
                c01071.L$1 = port;
                c01071.L$2 = input;
                c01071.L$3 = text3;
                c01071.label = 1;
                objSnapshot = port.snapshot(c01071);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mikaBrowserAdapter = this;
                text = text3;
                snap = (ScreenSnapshot) objSnapshot;
                s = input.getSelector();
                if (s != null) {
                    Iterable $this$firstOrNull$iv = snap.getElements();
                    it = $this$firstOrNull$iv.iterator();
                    do {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (UiElement) element$iv;
                            if (!Intrinsics.areEqual(it2.getName(), s) || Intrinsics.areEqual(it2.getRole(), s)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            element$iv = null;
                        }
                        uiElement = (UiElement) element$iv;
                    } while (!z);
                    uiElement = (UiElement) element$iv;
                } else {
                    uiElement = null;
                }
                el = uiElement;
                if (el != null) {
                    c01071.L$0 = mikaBrowserAdapter;
                    c01071.L$1 = text;
                    c01071.L$2 = null;
                    c01071.L$3 = null;
                    c01071.label = 3;
                    objTypeText = port.typeText((String) null, (String) null, text, c01071);
                    if (objTypeText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    text2 = text;
                    mikaBrowserAdapter2 = mikaBrowserAdapter;
                    r = (ActionResult) objTypeText;
                    return mikaBrowserAdapter2.resultOf(r, "type '" + StringsKt.take(text2, 40) + "'");
                }
                String ref = el.getRef();
                String snapshotId = snap.getSnapshotId();
                c01071.L$0 = mikaBrowserAdapter;
                c01071.L$1 = text;
                c01071.L$2 = null;
                c01071.L$3 = null;
                c01071.label = 2;
                objTypeText2 = port.typeText(ref, snapshotId, text, c01071);
                if (objTypeText2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                text2 = text;
                mikaBrowserAdapter2 = mikaBrowserAdapter;
                r = (ActionResult) objTypeText2;
                return mikaBrowserAdapter2.resultOf(r, "type '" + StringsKt.take(text2, 40) + "'");
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                text = (String) c01071.L$3;
                input = (BrowserActionInput) c01071.L$2;
                port = (WebPort) c01071.L$1;
                mikaBrowserAdapter = (MikaBrowserAdapter) c01071.L$0;
                ResultKt.throwOnFailure($result);
                objSnapshot = $result;
                snap = (ScreenSnapshot) objSnapshot;
                s = input.getSelector();
                if (s != null) {
                    Iterable $this$firstOrNull$iv2 = snap.getElements();
                    it = $this$firstOrNull$iv2.iterator();
                    do {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (UiElement) element$iv;
                            if (Intrinsics.areEqual(it2.getName(), s)) {
                                z = true;
                            } else {
                                z = true;
                            }
                        } else {
                            element$iv = null;
                        }
                        uiElement = (UiElement) element$iv;
                    } while (!z);
                    uiElement = (UiElement) element$iv;
                } else {
                    uiElement = null;
                }
                el = uiElement;
                if (el != null) {
                    c01071.L$0 = mikaBrowserAdapter;
                    c01071.L$1 = text;
                    c01071.L$2 = null;
                    c01071.L$3 = null;
                    c01071.label = 3;
                    objTypeText = port.typeText((String) null, (String) null, text, c01071);
                    if (objTypeText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    text2 = text;
                    mikaBrowserAdapter2 = mikaBrowserAdapter;
                    r = (ActionResult) objTypeText;
                    return mikaBrowserAdapter2.resultOf(r, "type '" + StringsKt.take(text2, 40) + "'");
                }
                String ref2 = el.getRef();
                String snapshotId2 = snap.getSnapshotId();
                c01071.L$0 = mikaBrowserAdapter;
                c01071.L$1 = text;
                c01071.L$2 = null;
                c01071.L$3 = null;
                c01071.label = 2;
                objTypeText2 = port.typeText(ref2, snapshotId2, text, c01071);
                if (objTypeText2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                text2 = text;
                mikaBrowserAdapter2 = mikaBrowserAdapter;
                r = (ActionResult) objTypeText2;
                return mikaBrowserAdapter2.resultOf(r, "type '" + StringsKt.take(text2, 40) + "'");
            case 2:
                text2 = (String) c01071.L$1;
                mikaBrowserAdapter2 = (MikaBrowserAdapter) c01071.L$0;
                ResultKt.throwOnFailure($result);
                objTypeText2 = $result;
                r = (ActionResult) objTypeText2;
                return mikaBrowserAdapter2.resultOf(r, "type '" + StringsKt.take(text2, 40) + "'");
            case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                text2 = (String) c01071.L$1;
                mikaBrowserAdapter2 = (MikaBrowserAdapter) c01071.L$0;
                ResultKt.throwOnFailure($result);
                objTypeText = $result;
                r = (ActionResult) objTypeText;
                return mikaBrowserAdapter2.resultOf(r, "type '" + StringsKt.take(text2, 40) + "'");
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:56:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0113  */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object scroll(WebPort webPort, BrowserActionInput browserActionInput, Continuation<? super BrowserActionResult> continuation) {
        C01061 c01061;
        BrowserActionInput input;
        WebPort port;
        Object objSnapshot;
        MikaBrowserAdapter mikaBrowserAdapter;
        int i;
        ScreenSnapshot snap;
        String s;
        UiElement uiElement;
        UiElement el;
        boolean z;
        Object objScroll;
        int i2;
        MikaBrowserAdapter mikaBrowserAdapter2;
        boolean z2;
        Object objScroll2;
        Iterator it;
        Object element$iv;
        UiElement it2;
        boolean z3;
        ActionResult r;
        String str;
        if (continuation instanceof C01061) {
            c01061 = (C01061) continuation;
            if ((c01061.label & Integer.MIN_VALUE) != 0) {
                c01061.label -= Integer.MIN_VALUE;
            } else {
                c01061 = new C01061(continuation);
            }
        } else {
            c01061 = new C01061(continuation);
        }
        Object $result = c01061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01061.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                input = browserActionInput;
                port = webPort;
                int i3 = input.getDirection() != ScrollDirection.UP ? 1 : 0;
                c01061.L$0 = this;
                c01061.L$1 = port;
                c01061.L$2 = input;
                c01061.I$0 = i3;
                c01061.label = 1;
                objSnapshot = port.snapshot(c01061);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                int i4 = i3;
                mikaBrowserAdapter = this;
                i = i4;
                snap = (ScreenSnapshot) objSnapshot;
                s = input.getSelector();
                if (s != null) {
                    Iterable $this$firstOrNull$iv = snap.getElements();
                    it = $this$firstOrNull$iv.iterator();
                    do {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (UiElement) element$iv;
                            if (!Intrinsics.areEqual(it2.getName(), s) || Intrinsics.areEqual(it2.getRole(), s)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else {
                            element$iv = null;
                        }
                        uiElement = (UiElement) element$iv;
                    } while (!z3);
                    uiElement = (UiElement) element$iv;
                } else {
                    uiElement = null;
                }
                el = uiElement;
                if (el != null) {
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c01061.L$0 = mikaBrowserAdapter;
                    c01061.L$1 = null;
                    c01061.L$2 = null;
                    c01061.I$0 = i;
                    c01061.label = 3;
                    objScroll = port.scroll((String) null, (String) null, z, c01061);
                    if (objScroll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i;
                    mikaBrowserAdapter2 = mikaBrowserAdapter;
                    r = (ActionResult) objScroll;
                    if (i2 != 0) {
                        str = "down";
                    } else {
                        str = "up";
                    }
                    return mikaBrowserAdapter2.resultOf(r, "scroll " + str);
                }
                String ref = el.getRef();
                String snapshotId = snap.getSnapshotId();
                if (i != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c01061.L$0 = mikaBrowserAdapter;
                c01061.L$1 = null;
                c01061.L$2 = null;
                c01061.I$0 = i;
                c01061.label = 2;
                objScroll2 = port.scroll(ref, snapshotId, z2, c01061);
                if (objScroll2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = i;
                mikaBrowserAdapter2 = mikaBrowserAdapter;
                r = (ActionResult) objScroll2;
                if (i2 != 0) {
                    str = "down";
                } else {
                    str = "up";
                }
                return mikaBrowserAdapter2.resultOf(r, "scroll " + str);
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                i = c01061.I$0;
                input = (BrowserActionInput) c01061.L$2;
                port = (WebPort) c01061.L$1;
                mikaBrowserAdapter = (MikaBrowserAdapter) c01061.L$0;
                ResultKt.throwOnFailure($result);
                objSnapshot = $result;
                snap = (ScreenSnapshot) objSnapshot;
                s = input.getSelector();
                if (s != null) {
                    Iterable $this$firstOrNull$iv2 = snap.getElements();
                    it = $this$firstOrNull$iv2.iterator();
                    do {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (UiElement) element$iv;
                            if (Intrinsics.areEqual(it2.getName(), s)) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                        } else {
                            element$iv = null;
                        }
                        uiElement = (UiElement) element$iv;
                    } while (!z3);
                    uiElement = (UiElement) element$iv;
                } else {
                    uiElement = null;
                }
                el = uiElement;
                if (el != null) {
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c01061.L$0 = mikaBrowserAdapter;
                    c01061.L$1 = null;
                    c01061.L$2 = null;
                    c01061.I$0 = i;
                    c01061.label = 3;
                    objScroll = port.scroll((String) null, (String) null, z, c01061);
                    if (objScroll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i;
                    mikaBrowserAdapter2 = mikaBrowserAdapter;
                    r = (ActionResult) objScroll;
                    if (i2 != 0) {
                        str = "down";
                    } else {
                        str = "up";
                    }
                    return mikaBrowserAdapter2.resultOf(r, "scroll " + str);
                }
                String ref2 = el.getRef();
                String snapshotId2 = snap.getSnapshotId();
                if (i != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c01061.L$0 = mikaBrowserAdapter;
                c01061.L$1 = null;
                c01061.L$2 = null;
                c01061.I$0 = i;
                c01061.label = 2;
                objScroll2 = port.scroll(ref2, snapshotId2, z2, c01061);
                if (objScroll2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = i;
                mikaBrowserAdapter2 = mikaBrowserAdapter;
                r = (ActionResult) objScroll2;
                if (i2 != 0) {
                    str = "down";
                } else {
                    str = "up";
                }
                return mikaBrowserAdapter2.resultOf(r, "scroll " + str);
            case 2:
                i2 = c01061.I$0;
                mikaBrowserAdapter2 = (MikaBrowserAdapter) c01061.L$0;
                ResultKt.throwOnFailure($result);
                objScroll2 = $result;
                r = (ActionResult) objScroll2;
                if (i2 != 0) {
                    str = "down";
                } else {
                    str = "up";
                }
                return mikaBrowserAdapter2.resultOf(r, "scroll " + str);
            case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                i2 = c01061.I$0;
                mikaBrowserAdapter2 = (MikaBrowserAdapter) c01061.L$0;
                ResultKt.throwOnFailure($result);
                objScroll = $result;
                r = (ActionResult) objScroll;
                if (i2 != 0) {
                    str = "down";
                } else {
                    str = "up";
                }
                return mikaBrowserAdapter2.resultOf(r, "scroll " + str);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object hover(WebPort port, BrowserActionInput input, Continuation<? super BrowserActionResult> continuation) {
        C01011 c01011;
        int x;
        int x2;
        Object objHover;
        MikaBrowserAdapter mikaBrowserAdapter;
        if (continuation instanceof C01011) {
            c01011 = (C01011) continuation;
            if ((c01011.label & Integer.MIN_VALUE) != 0) {
                c01011.label -= Integer.MIN_VALUE;
            } else {
                c01011 = new C01011(continuation);
            }
        } else {
            c01011 = new C01011(continuation);
        }
        Object $result = c01011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01011.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Integer coordinateX = input.getCoordinateX();
                if (coordinateX == null) {
                    return BrowserActionResult.INSTANCE.error("hover needs coordinate_x/y");
                }
                x = coordinateX.intValue();
                Integer coordinateY = input.getCoordinateY();
                if (coordinateY == null) {
                    return BrowserActionResult.INSTANCE.error("hover needs coordinate_y");
                }
                x2 = coordinateY.intValue();
                WebPoint xy = new WebPoint.Xy(x, x2);
                c01011.L$0 = this;
                c01011.I$0 = x;
                c01011.I$1 = x2;
                c01011.label = 1;
                objHover = port.hover(xy, c01011);
                if (objHover == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mikaBrowserAdapter = this;
                break;
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                int y = c01011.I$1;
                int x3 = c01011.I$0;
                mikaBrowserAdapter = (MikaBrowserAdapter) c01011.L$0;
                ResultKt.throwOnFailure($result);
                x = x3;
                x2 = y;
                objHover = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ActionResult r = (ActionResult) objHover;
        return mikaBrowserAdapter.resultOf(r, "hover @(" + x + "," + x2 + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object executeJs(WebPort webPort, BrowserActionInput input, Continuation<? super BrowserActionResult> continuation) throws NoWhenBranchMatchedException {
        C00951 c00951;
        Object objEvaluate$default;
        if (continuation instanceof C00951) {
            c00951 = (C00951) continuation;
            if ((c00951.label & Integer.MIN_VALUE) != 0) {
                c00951.label -= Integer.MIN_VALUE;
            } else {
                c00951 = new C00951(continuation);
            }
        } else {
            c00951 = new C00951(continuation);
        }
        Object $result = c00951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00951.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String script = input.getScript();
                if (script == null) {
                    return BrowserActionResult.INSTANCE.error("execute_js needs a script");
                }
                Integer timeoutMs = input.getTimeoutMs();
                long jIntValue = timeoutMs != null ? timeoutMs.intValue() : 10000L;
                c00951.label = 1;
                objEvaluate$default = WebPort.DefaultImpls.evaluate$default(webPort, script, jIntValue, (JsonObject) null, c00951, 4, (Object) null);
                if (objEvaluate$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                ResultKt.throwOnFailure($result);
                objEvaluate$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        EvalJs.Ok ok = (EvalJs) objEvaluate$default;
        if (ok instanceof EvalJs.Ok) {
            return new BrowserActionResult(StringsKt.take(ok.getJson(), MAX_TEXT), false, null, null, null, null, null, null, 254, null);
        }
        if (!(ok instanceof EvalJs.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        return BrowserActionResult.INSTANCE.error(((EvalJs.Failed) ok).getError() + ": " + ((EvalJs.Failed) ok).getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object screenshot(WebPort port, Continuation<? super BrowserActionResult> continuation) {
        C01051 c01051;
        Object objScreenshotPng;
        MikaBrowserAdapter mikaBrowserAdapter;
        if (continuation instanceof C01051) {
            c01051 = (C01051) continuation;
            if ((c01051.label & Integer.MIN_VALUE) != 0) {
                c01051.label -= Integer.MIN_VALUE;
            } else {
                c01051 = new C01051(continuation);
            }
        } else {
            c01051 = new C01051(continuation);
        }
        Object $result = c01051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01051.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c01051.L$0 = this;
                c01051.label = 1;
                objScreenshotPng = port.screenshotPng(c01051);
                if (objScreenshotPng == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mikaBrowserAdapter = this;
                break;
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                mikaBrowserAdapter = (MikaBrowserAdapter) c01051.L$0;
                ResultKt.throwOnFailure($result);
                objScreenshotPng = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        byte[] png = (byte[]) objScreenshotPng;
        if (png != null) {
            Bitmap bmp = BitmapFactory.decodeByteArray(png, 0, png.length);
            if (bmp == null) {
                return BrowserActionResult.INSTANCE.error("could not decode frame");
            }
            byte[] jpg = mikaBrowserAdapter.toJpeg(bmp);
            return new BrowserActionResult("Screenshot captured (" + bmp.getWidth() + "x" + bmp.getHeight() + ")", false, Base64.encodeToString(jpg, 2), null, null, null, null, null, 250, null);
        }
        return BrowserActionResult.INSTANCE.error("no frame available (host may be detached)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object newTab(WebPort webPort, BrowserActionInput input, Continuation<? super BrowserActionResult> continuation) {
        C01041 c01041;
        Object objNavigate;
        if (continuation instanceof C01041) {
            c01041 = (C01041) continuation;
            if ((c01041.label & Integer.MIN_VALUE) != 0) {
                c01041.label -= Integer.MIN_VALUE;
            } else {
                c01041 = new C01041(continuation);
            }
        } else {
            c01041 = new C01041(continuation);
        }
        Object $result = c01041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01041.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String url = input.getUrl();
                if (url == null) {
                    url = "about:blank";
                }
                c01041.label = 1;
                objNavigate = webPort.navigate(url, true, c01041);
                if (objNavigate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                ResultKt.throwOnFailure($result);
                objNavigate = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        NavResult r = (NavResult) objNavigate;
        return new BrowserActionResult("New tab " + r.getTab().getTabId() + ": " + r.getTab().getUrl(), false, null, null, null, null, r.getTab().getUrl(), null, 190, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object closeTab(WebPort port, BrowserActionInput input, Continuation<? super BrowserActionResult> continuation) {
        C00921 c00921;
        String tabId;
        Object objCloseTab;
        String tabId2;
        StringBuilder sb;
        String str;
        if (continuation instanceof C00921) {
            c00921 = (C00921) continuation;
            if ((c00921.label & Integer.MIN_VALUE) != 0) {
                c00921.label -= Integer.MIN_VALUE;
            } else {
                c00921 = new C00921(continuation);
            }
        } else {
            c00921 = new C00921(continuation);
        }
        Object $result = c00921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00921.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Integer tabId3 = input.getTabId();
                if (tabId3 == null || (tabId = tabId3.toString()) == null) {
                    return BrowserActionResult.INSTANCE.error("close_tab needs tab_id");
                }
                c00921.L$0 = tabId;
                c00921.label = 1;
                objCloseTab = port.closeTab(tabId, c00921);
                if (objCloseTab == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tabId2 = tabId;
                break;
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                tabId2 = (String) c00921.L$0;
                ResultKt.throwOnFailure($result);
                objCloseTab = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean ok = ((Boolean) objCloseTab).booleanValue();
        if (ok) {
            sb = new StringBuilder();
            str = "Closed tab ";
        } else {
            sb = new StringBuilder();
            str = "No such tab ";
        }
        return new BrowserActionResult(sb.append(str).append(tabId2).toString(), ok, null, null, null, null, null, null, 252, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object listTabs(WebPort port, Continuation<? super BrowserActionResult> continuation) {
        C01021 c01021;
        Object objTabs;
        if (continuation instanceof C01021) {
            c01021 = (C01021) continuation;
            if ((c01021.label & Integer.MIN_VALUE) != 0) {
                c01021.label -= Integer.MIN_VALUE;
            } else {
                c01021 = new C01021(continuation);
            }
        } else {
            c01021 = new C01021(continuation);
        }
        Object $result = c01021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01021.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c01021.label = 1;
                objTabs = port.tabs(c01021);
                if (objTabs == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                ResultKt.throwOnFailure($result);
                objTabs = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List tabs = (List) objTabs;
        if (tabs.isEmpty()) {
            return new BrowserActionResult("(no tabs)", false, null, null, null, null, null, null, 254, null);
        }
        String text = CollectionsKt.joinToString$default(tabs, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.browser.MikaBrowserAdapter$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MikaBrowserAdapter.listTabs$lambda$17((TabInfo) obj);
            }
        }, 30, (Object) null);
        return new BrowserActionResult(text, false, null, null, null, null, null, null, 254, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence listTabs$lambda$17(TabInfo t) {
        Intrinsics.checkNotNullParameter(t, "t");
        String cur = t.getCurrent() ? "*" : " ";
        String tabId = t.getTabId();
        String title = t.getTitle();
        if (StringsKt.isBlank(title)) {
            title = t.getUrl();
        }
        return cur + tabId + "  " + ((Object) title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object findElements(WebPort port, BrowserActionInput input, Continuation<? super BrowserActionResult> continuation) {
        C00961 c00961;
        Object objSnapshot;
        BrowserActionInput input2;
        if (continuation instanceof C00961) {
            c00961 = (C00961) continuation;
            if ((c00961.label & Integer.MIN_VALUE) != 0) {
                c00961.label -= Integer.MIN_VALUE;
            } else {
                c00961 = new C00961(continuation);
            }
        } else {
            c00961 = new C00961(continuation);
        }
        Object $result = c00961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00961.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c00961.L$0 = input;
                c00961.label = 1;
                objSnapshot = port.snapshot(c00961);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                input2 = input;
                break;
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                input2 = (BrowserActionInput) c00961.L$0;
                ResultKt.throwOnFailure($result);
                objSnapshot = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot snap = (ScreenSnapshot) objSnapshot;
        String sel = input2.getSelector();
        if (sel == null) {
            sel = "";
        }
        Iterable $this$filterTo$iv$iv = snap.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            UiElement e = (UiElement) element$iv$iv;
            if (StringsKt.isBlank(sel) || StringsKt.contains(e.getName(), sel, true) || StringsKt.contains(e.getRole(), sel, true)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List matched = (List) destination$iv$iv;
        if (matched.isEmpty()) {
            return new BrowserActionResult("(no elements match '" + sel + "')", false, null, null, null, null, null, null, 254, null);
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(matched, 50), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.browser.MikaBrowserAdapter$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return MikaBrowserAdapter.findElements$lambda$19((UiElement) obj);
            }
        }, 30, (Object) null);
        WebInfo web = snap.getWeb();
        return new BrowserActionResult(strJoinToString$default, false, null, null, null, null, web != null ? web.getUrl() : null, null, 190, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence findElements$lambda$19(UiElement e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return "ref=" + e.getRef() + " role=" + e.getRole() + " name=" + e.getName() + " @(" + e.getCenterX() + "," + e.getCenterY() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object getBackbone(WebPort port, BrowserActionInput input, Continuation<? super BrowserActionResult> continuation) {
        C00971 c00971;
        Object objSnapshot;
        BrowserActionInput input2;
        if (continuation instanceof C00971) {
            c00971 = (C00971) continuation;
            if ((c00971.label & Integer.MIN_VALUE) != 0) {
                c00971.label -= Integer.MIN_VALUE;
            } else {
                c00971 = new C00971(continuation);
            }
        } else {
            c00971 = new C00971(continuation);
        }
        Object $result = c00971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00971.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c00971.L$0 = input;
                c00971.label = 1;
                objSnapshot = port.snapshot(c00971);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                input2 = input;
                break;
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                input2 = (BrowserActionInput) c00971.L$0;
                ResultKt.throwOnFailure($result);
                objSnapshot = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot snap = (ScreenSnapshot) objSnapshot;
        Integer maxDepth = input2.getMaxDepth();
        int maxDepth2 = maxDepth != null ? maxDepth.intValue() : 5;
        StringBuilder sb = new StringBuilder();
        Iterable $this$forEach$iv = CollectionsKt.take(snap.getElements(), SubAgentLimits.DESCRIPTION_MAX_LENGTH);
        for (Object element$iv : $this$forEach$iv) {
            UiElement it = (UiElement) element$iv;
            getBackbone$walk(maxDepth2, sb, it, 0);
        }
        String string = sb.toString();
        if (StringsKt.isBlank(string)) {
            string = "(empty)";
        }
        Intrinsics.checkNotNullExpressionValue(string, "ifBlank(...)");
        String str = string;
        WebInfo web = snap.getWeb();
        return new BrowserActionResult(str, false, null, null, null, null, web != null ? web.getUrl() : null, null, 190, null);
    }

    private static final void getBackbone$walk(int maxDepth, StringBuilder sb, UiElement e, int depth) {
        if (depth > maxDepth) {
            return;
        }
        sb.append(StringsKt.repeat("  ", depth)).append(e.getRole()).append(' ').append(StringsKt.take(e.getName(), 60)).append(" @").append(e.getRef()).append('\n');
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final BrowserActionResult resultOf(ActionResult r, String label) throws NoWhenBranchMatchedException {
        String it;
        if (r instanceof ActionResult.Ok) {
            return new BrowserActionResult(label + ": ok", true, null, null, null, null, null, null, 252, null);
        }
        if (!(r instanceof ActionResult.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        BrowserActionResult.Companion companion = BrowserActionResult.INSTANCE;
        String reason = ((ActionResult.Failed) r).getReason();
        String it2 = ((ActionResult.Failed) r).getHint();
        if (it2 == null || (it = " (" + it2 + ")") == null) {
            it = "";
        }
        return companion.error(label + " failed: " + reason + it);
    }

    private final byte[] toJpeg(Bitmap bitmap) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, out);
        byte[] byteArray = out.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX INFO: compiled from: MikaBrowserAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/browser/MikaBrowserAdapter$Companion;", "", "<init>", "()V", "MAX_TEXT", "", "app_githubDebug"}, k = BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
