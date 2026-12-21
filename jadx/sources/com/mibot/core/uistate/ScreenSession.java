package com.mibot.core.uistate;

import androidx.core.view.PointerIconCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.navigation.compose.DialogNavigator;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.web.BlobChunks;
import com.mibot.core.access.AppAccessState;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.net.UrlHost;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.Look;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.UntilOutcome;
import com.mibot.core.tool.Verb;
import com.mibot.core.vision.LocateRegistry;
import com.mibot.core.vision.Locator;
import com.mibot.core.vision.VisionService;
import com.mibot.core.visual.FrameDiff;
import com.mibot.core.visual.FrameGrid;
import com.mibot.core.visual.Recall;
import com.mibot.core.visual.Shots;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ScreenSession.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u009d\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001C\b\u0000\u0018\u00002\u00020\u0001:\u0002ª\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J2\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010 2\u001c\u0010!\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H 0#\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0086@¢\u0006\u0002\u0010$J\u0006\u0010U\u001a\u00020VJ\u0018\u0010X\u001a\u00020V2\b\b\u0002\u0010Y\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010ZJ\u000e\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\nJ\u0006\u0010b\u001a\u00020VJ\u0018\u0010c\u001a\u0002042\b\b\u0002\u0010d\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010ZJ\u0010\u0010e\u001a\u0004\u0018\u000104H\u0086@¢\u0006\u0002\u0010fJ*\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020\u00052\b\b\u0002\u0010j\u001a\u00020\u00052\b\b\u0002\u0010k\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010lJ\u001c\u0010m\u001a\u0010\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u0017\u0018\u00010nH\u0086@¢\u0006\u0002\u0010fJ\u0010\u0010p\u001a\u0004\u0018\u00010qH\u0086@¢\u0006\u0002\u0010fJ\u0016\u0010r\u001a\u00020h2\u0006\u0010s\u001a\u00020hH\u0086@¢\u0006\u0002\u0010tJ\u0016\u0010u\u001a\u00020h2\u0006\u0010s\u001a\u00020hH\u0086@¢\u0006\u0002\u0010tJ\u0006\u0010x\u001a\u00020VJ\u000e\u0010y\u001a\u00020VH\u0086@¢\u0006\u0002\u0010fJ\u0006\u0010{\u001a\u00020VJ\u001a\u0010|\u001a\u00020w2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010}J\u0010\u0010~\u001a\u0004\u0018\u00010\u007fH\u0082@¢\u0006\u0002\u0010fJ\\\u0010\u0080\u0001\u001a\u00020h2\u0006\u0010s\u001a\u00020h2\u0006\u0010|\u001a\u00020w2\b\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0083\u0001\u001a\u00020\u00172\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0010\u0010\u0086\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0087\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0003\u0010\u0089\u0001J\u0010\u0010\u008c\u0001\u001a\u00020\u00052\u0007\u0010\u008d\u0001\u001a\u000204J\u0019\u0010\u008e\u0001\u001a\u00020V2\u0007\u0010\u008f\u0001\u001a\u00020?H\u0082@¢\u0006\u0003\u0010\u0090\u0001J\u0014\u0010\u0091\u0001\u001a\u00030\u0092\u00012\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u0002J\u0014\u0010\u0095\u0001\u001a\u0004\u0018\u00010\n2\u0007\u0010\u008d\u0001\u001a\u000204H\u0002J'\u0010\u0096\u0001\u001a\u00020\n2\u0007\u0010\u008d\u0001\u001a\u0002042\b\u0010\u0097\u0001\u001a\u00030\u008b\u00012\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\nH\u0002J&\u0010\u0099\u0001\u001a\u00030\u009a\u00012\u0007\u0010\u008d\u0001\u001a\u0002042\u0011\b\u0002\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u009c\u00010\u0087\u0001H\u0002J\u001a\u0010\u009d\u0001\u001a\u00030\u009e\u00012\u0007\u0010\u008d\u0001\u001a\u000204H\u0082@¢\u0006\u0003\u0010\u009f\u0001J:\u0010 \u0001\u001a\u001a\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030\u009c\u0001\u0018\u00010\u0087\u0001\u0012\u0006\u0012\u0004\u0018\u00010\n0n2\u0007\u0010\u008d\u0001\u001a\u0002042\u0007\u0010¡\u0001\u001a\u00020?H\u0082@¢\u0006\u0003\u0010¢\u0001J\u0015\u0010£\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0097\u0001\u001a\u00030\u008b\u0001H\u0002J\"\u0010¤\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0097\u0001\u001a\u00030\u008b\u00012\u000b\b\u0002\u0010\u0098\u0001\u001a\u0004\u0018\u00010\nH\u0002J?\u0010¥\u0001\u001a\u00030¦\u00012\u0006\u0010i\u001a\u00020\u00052$\b\u0002\u0010§\u0001\u001a\u001d\b\u0001\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009a\u00010#\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\"H\u0086@¢\u0006\u0003\u0010¨\u0001J\u0014\u0010©\u0001\u001a\u00030\u0092\u00012\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0,X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010-\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00103\u001a\u0004\u0018\u000104X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0017\u00109\u001a\b\u0012\u0004\u0012\u0002040:¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u001d\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020?0>¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0010\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0004\n\u0002\u0010DR\u0011\u0010E\u001a\u00020F¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u001d\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020J0>¢\u0006\b\n\u0000\u001a\u0004\bK\u0010AR\u001a\u0010L\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0013\u0010Q\u001a\u0004\u0018\u00010R¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u000e\u0010W\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010^\u001a\u00020\u00172\u0006\u0010]\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0019R\u001e\u0010`\u001a\u00020\u00052\u0006\u0010]\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\ba\u0010NR\u0010\u0010v\u001a\u0004\u0018\u00010wX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010z\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u000204\u0018\u00010nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006«\u0001"}, d2 = {"Lcom/mibot/core/uistate/ScreenSession;", "", "surface", "Lcom/mibot/core/uistate/Surface;", "stableRefs", "", "visionEnabled", "recordFrames", "lastRead", "Lkotlin/Function0;", "", "shots", "Lcom/mibot/core/visual/Shots;", "vision", "Lcom/mibot/core/vision/VisionService;", "adaptiveVision", "<init>", "(Lcom/mibot/core/uistate/Surface;ZZZLkotlin/jvm/functions/Function0;Lcom/mibot/core/visual/Shots;Lcom/mibot/core/vision/VisionService;Z)V", "getSurface", "()Lcom/mibot/core/uistate/Surface;", "getShots", "()Lcom/mibot/core/visual/Shots;", "modelElementsLimit", "", "getModelElementsLimit", "()I", "screen", "Lcom/mibot/core/uistate/ScreenPort;", "getScreen", "()Lcom/mibot/core/uistate/ScreenPort;", "textOnlyDepth", "textOnly", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stabilizer", "Lcom/mibot/core/uistate/RefStabilizer;", "getStabilizer", "()Lcom/mibot/core/uistate/RefStabilizer;", "shown", "Lcom/mibot/core/uistate/ModelSnapshot;", "chain", "", "visible", "", "getVisible", "()Ljava/util/Set;", "setVisible", "(Ljava/util/Set;)V", "lastSnapshot", "Lcom/mibot/core/uistate/ScreenSnapshot;", "getLastSnapshot", "()Lcom/mibot/core/uistate/ScreenSnapshot;", "setLastSnapshot", "(Lcom/mibot/core/uistate/ScreenSnapshot;)V", "recentSnapshots", "Lkotlin/collections/ArrayDeque;", "getRecentSnapshots", "()Lkotlin/collections/ArrayDeque;", "readAt", "", "", "getReadAt", "()Ljava/util/Map;", "issued", "com/mibot/core/uistate/ScreenSession$issued$1", "Lcom/mibot/core/uistate/ScreenSession$issued$1;", "located", "Lcom/mibot/core/vision/LocateRegistry;", "getLocated", "()Lcom/mibot/core/vision/LocateRegistry;", "locatedInfo", "Lcom/mibot/core/uistate/Located;", "getLocatedInfo", "described", "getDescribed", "()Z", "setDescribed", "(Z)V", "locator", "Lcom/mibot/core/vision/Locator;", "getLocator", "()Lcom/mibot/core/vision/Locator;", "clearLocated", "", "accessRevision", "checkAppAccess", "current", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "owns", "snapshotId", "value", "reads", "getReads", "stale", "getStale", "movedByMika", "snapshot", "internal", "peek", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observe", "Lcom/mibot/core/tool/ToolExecution;", "withImage", "adaptiveImage", "recordFrame", "(ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentFrame", "Lkotlin/Pair;", "", "currentView", "Lcom/mibot/core/tool/ToolDispatcher$Glance;", "withFrame", "r", "(Lcom/mibot/core/tool/ToolExecution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withScreen", "pendingProbe", "Lcom/mibot/core/uistate/ScreenSession$EffectProbe;", "probeDone", "reprobe", "primed", "clearPrimed", "probe", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "grid", "Lcom/mibot/core/visual/FrameGrid;", "withEffect", "verb", "Lcom/mibot/core/tool/Verb;", "readsAtAction", "target", "Lcom/mibot/core/uistate/UiElement;", "region", "", "typed", "(Lcom/mibot/core/tool/ToolExecution;Lcom/mibot/core/uistate/ScreenSession$EffectProbe;Lcom/mibot/core/tool/Verb;ILcom/mibot/core/uistate/UiElement;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastTree", "Lcom/mibot/core/uistate/TreeCheck;", "treeBlind", "s", "settle", "ms", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openedJson", "Lkotlinx/serialization/json/JsonObject;", "o", "Lcom/mibot/core/uistate/OpenedElsewhere;", BlobChunks.UNREADABLE, "unreadableHint", "tree", "ocrStatus", "interfaceRead", "Lcom/mibot/core/observation/Observation;", OptionalModuleUtils.OCR, "Lcom/mibot/core/uistate/VisibleTextLine;", "readTree", "Lcom/mibot/core/uistate/TreeRead;", "(Lcom/mibot/core/uistate/ScreenSnapshot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visibleText", "waitMs", "(Lcom/mibot/core/uistate/ScreenSnapshot;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "quality", "treeHint", "freshLook", "Lcom/mibot/core/observation/Look;", "extra", "(ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSurface", "EffectProbe", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenSession {
    private long accessRevision;
    private final boolean adaptiveVision;
    private final List<String> chain;
    private boolean described;
    private final ScreenSession$issued$1 issued;
    private final Function0<String> lastRead;
    private ScreenSnapshot lastSnapshot;
    private TreeCheck lastTree;
    private final LocateRegistry located;
    private final Map<String, Located> locatedInfo;
    private final Locator locator;
    private EffectProbe pendingProbe;
    private Pair<String, ScreenSnapshot> primed;
    private final Map<String, Long> readAt;
    private int reads;
    private final ArrayDeque<ScreenSnapshot> recentSnapshots;
    private final boolean recordFrames;
    private final Shots shots;
    private ModelSnapshot shown;
    private final RefStabilizer stabilizer;
    private boolean stale;
    private final Surface surface;
    private int textOnlyDepth;
    private Set<String> visible;
    private final boolean visionEnabled;

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$currentFrame$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 1, 1, 2, 2}, l = {218, 221, 221}, m = "currentFrame", n = {"this", "this", "s", "this", "s"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.currentFrame(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$currentView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 3, 4, 4, 4, 5, 5, 5}, l = {233, 236, 241, 246, 249, 249}, m = "currentView", n = {"this", "this", "this", "obs", "shotId", "this", "obs", "shotId"}, s = {"L$0", "L$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
    static final class C13171 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13171(Continuation<? super C13171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.currentView(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$freshLook$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {534, 536, 539, 540}, m = "freshLook", n = {"this", "extra", "withImage", "this", "extra", "s", "extra", "s", "png", "s", "png", "seen"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C13181 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C13181(Continuation<? super C13181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.freshLook(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$grid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {}, l = {380}, m = "grid", n = {}, s = {})
    static final class C13191 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13191(Continuation<? super C13191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.grid(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$observe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {160, 161, 204}, m = "observe", n = {"this", "withImage", "adaptiveImage", "recordFrame", "this", "s", "withImage", "adaptiveImage", "recordFrame", "this", "s", OptionalModuleUtils.OCR, "seen", "content", "sendImage", "shotId"}, s = {"L$0", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
    static final class C13201 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        int label;
        /* synthetic */ Object result;

        C13201(Continuation<? super C13201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.observe(false, false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$peek$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {}, l = {157}, m = "peek", n = {}, s = {})
    static final class C13211 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13211(Continuation<? super C13211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.peek(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$probe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0, 0, 1, 1, 1}, l = {371, 376}, m = "probe", n = {"this", "ready", "frame", "this", "before", "frame"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C13221 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13221(Continuation<? super C13221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.probe(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$readTree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0}, l = {491}, m = "readTree", n = {"this", "tree"}, s = {"L$0", "L$1"})
    static final class C13231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13231(Continuation<? super C13231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.readTree(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$settle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {}, l = {454}, m = "settle", n = {}, s = {})
    static final class C13251 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13251(Continuation<? super C13251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.settle(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$snapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0}, l = {144}, m = "snapshot", n = {"this", "internal"}, s = {"L$0", "Z$0"})
    static final class C13261 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C13261(Continuation<? super C13261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.snapshot(false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$textOnly$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0}, l = {79}, m = "textOnly", n = {"this"}, s = {"L$0"})
    static final class C13271<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13271(Continuation<? super C13271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.textOnly(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$visibleText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0}, l = {TarConstants.XSTAR_MAGIC_OFFSET}, m = "visibleText", n = {"s", "timedOut"}, s = {"L$0", "L$1"})
    static final class C13281 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13281(Continuation<? super C13281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.visibleText(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$withEffect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {410}, m = "withEffect", n = {"this", "r", "probe", "verb", "target", "region", "c", "opened", "effect", "limit"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
    static final class C13291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C13291(Continuation<? super C13291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.withEffect(null, null, null, 0, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$withFrame$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0}, l = {260}, m = "withFrame", n = {"r"}, s = {"L$0"})
    static final class C13311 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13311(Continuation<? super C13311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.withFrame(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$withScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {272, LZMA2Options.NICE_LEN_MAX, 286, 321}, m = "withScreen", n = {"this", "r", "this", "r", "this", "r", "cur", "s", "seen", "this", "r", "s", "diff", "text", "read", "imageReason", "shotId", "sendImage"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"})
    static final class C13321 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C13321(Continuation<? super C13321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.withScreen(null, this);
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [com.mibot.core.uistate.ScreenSession$issued$1] */
    public ScreenSession(Surface surface, boolean stableRefs, boolean visionEnabled, boolean recordFrames, Function0<String> lastRead, Shots shots, VisionService vision, boolean adaptiveVision) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(lastRead, "lastRead");
        Intrinsics.checkNotNullParameter(shots, "shots");
        this.surface = surface;
        this.visionEnabled = visionEnabled;
        this.recordFrames = recordFrames;
        this.lastRead = lastRead;
        this.shots = shots;
        this.adaptiveVision = adaptiveVision;
        this.stabilizer = stableRefs ? new RefStabilizer(this.surface.getFamily().getSnapshotPrefix()) : null;
        this.chain = new ArrayList();
        this.recentSnapshots = new ArrayDeque<>();
        this.readAt = new LinkedHashMap();
        this.issued = new LinkedHashMap<String, Unit>() { // from class: com.mibot.core.uistate.ScreenSession$issued$1
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object key) {
                if (key instanceof String) {
                    return containsKey((String) key);
                }
                return false;
            }

            public /* bridge */ boolean containsKey(String p0) {
                return super.containsKey((Object) p0);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object value) {
                if (value instanceof Unit) {
                    return containsValue((Unit) value);
                }
                return false;
            }

            public /* bridge */ boolean containsValue(Unit p0) {
                return super.containsValue((Object) p0);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Unit>> entrySet() {
                return getEntries();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object key) {
                if (key instanceof String) {
                    return get((String) key);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Unit get(Object key) {
                if (key instanceof String) {
                    return get((String) key);
                }
                return null;
            }

            public /* bridge */ Unit get(String p0) {
                return (Unit) super.get((Object) p0);
            }

            public /* bridge */ Set<Map.Entry<String, Unit>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object key, Object defaultValue) {
                if (!(key instanceof String)) {
                    return defaultValue;
                }
                getOrDefault((String) key, (Unit) defaultValue);
                return Unit.INSTANCE;
            }

            public final /* bridge */ void getOrDefault(Object key, Unit defaultValue) {
                if (key instanceof String) {
                    getOrDefault((String) key, defaultValue);
                }
            }

            public /* bridge */ void getOrDefault(String p0, Unit p1) {
                super.getOrDefault((Object) p0, p1);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Unit> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object key) {
                if (key instanceof String) {
                    return remove((String) key);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Unit remove(Object key) {
                if (key instanceof String) {
                    return remove((String) key);
                }
                return null;
            }

            public /* bridge */ Unit remove(String p0) {
                return (Unit) super.remove((Object) p0);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object key, Object value) {
                if ((key instanceof String) && (value instanceof Unit)) {
                    return remove((String) key, (Unit) value);
                }
                return false;
            }

            public /* bridge */ boolean remove(String p0, Unit p1) {
                return super.remove((Object) p0, (Object) p1);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Unit> values() {
                return getValues();
            }

            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, Unit> eldest) {
                return size() > 256;
            }
        };
        this.located = new LocateRegistry(0, 1, null);
        this.locatedInfo = new LinkedHashMap();
        this.locator = vision != null ? new Locator(getScreen(), vision, this.located, this.surface.getFamily()) : null;
        this.accessRevision = getScreen().getAppAccess().current().getRevision();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ScreenSession(Surface surface, boolean z, boolean z2, boolean z3, Function0 function0, Shots shots, VisionService visionService, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        VisionService visionService2;
        boolean z5;
        if ((i & 64) == 0) {
            visionService2 = visionService;
        } else {
            visionService2 = null;
        }
        if ((i & 128) == 0) {
            z5 = z4;
        } else {
            z5 = false;
        }
        this(surface, z, z2, z3, function0, shots, visionService2, z5);
    }

    public final Surface getSurface() {
        return this.surface;
    }

    public final Shots getShots() {
        return this.shots;
    }

    private final int getModelElementsLimit() {
        return Intrinsics.areEqual(this.surface.getId(), "phone") ? Integer.MAX_VALUE : 200;
    }

    public final ScreenPort getScreen() {
        return this.surface.getScreen();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object textOnly(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) throws Throwable {
        C13271 c13271;
        ScreenSession screenSession;
        Object objInvoke;
        if (continuation instanceof C13271) {
            c13271 = (C13271) continuation;
            if ((c13271.label & Integer.MIN_VALUE) != 0) {
                c13271.label -= Integer.MIN_VALUE;
            } else {
                c13271 = new C13271(continuation);
            }
        } else {
            c13271 = new C13271(continuation);
        }
        Object $result = c13271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13271.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.textOnlyDepth++;
                try {
                    c13271.L$0 = this;
                    c13271.label = 1;
                    objInvoke = function1.invoke(c13271);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSession = this;
                    screenSession.textOnlyDepth--;
                    return objInvoke;
                } catch (Throwable th) {
                    th = th;
                    screenSession = this;
                    screenSession.textOnlyDepth--;
                    throw th;
                }
            case 1:
                screenSession = (ScreenSession) c13271.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objInvoke = $result;
                    screenSession.textOnlyDepth--;
                    return objInvoke;
                } catch (Throwable th2) {
                    th = th2;
                    screenSession.textOnlyDepth--;
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final RefStabilizer getStabilizer() {
        return this.stabilizer;
    }

    public final Set<String> getVisible() {
        return this.visible;
    }

    public final void setVisible(Set<String> set) {
        this.visible = set;
    }

    public final ScreenSnapshot getLastSnapshot() {
        return this.lastSnapshot;
    }

    public final void setLastSnapshot(ScreenSnapshot screenSnapshot) {
        this.lastSnapshot = screenSnapshot;
    }

    public final ArrayDeque<ScreenSnapshot> getRecentSnapshots() {
        return this.recentSnapshots;
    }

    public final Map<String, Long> getReadAt() {
        return this.readAt;
    }

    public final LocateRegistry getLocated() {
        return this.located;
    }

    public final Map<String, Located> getLocatedInfo() {
        return this.locatedInfo;
    }

    public final boolean getDescribed() {
        return this.described;
    }

    public final void setDescribed(boolean z) {
        this.described = z;
    }

    public final Locator getLocator() {
        return this.locator;
    }

    public final void clearLocated() {
        this.located.clear();
        this.locatedInfo.clear();
        this.described = false;
    }

    public static /* synthetic */ Object checkAppAccess$default(ScreenSession screenSession, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return screenSession.checkAppAccess(z, continuation);
    }

    public final Object checkAppAccess(boolean current, Continuation<? super Unit> continuation) {
        Object objCheckAppAccess;
        AppAccessState state = getScreen().getAppAccess().current();
        if (state.getRevision() != this.accessRevision) {
            clearLocated();
            clearPrimed();
            this.lastSnapshot = null;
            this.recentSnapshots.clear();
            this.readAt.clear();
            this.shown = null;
            this.chain.clear();
            this.stale = true;
            this.accessRevision = state.getRevision();
        }
        return (current && (objCheckAppAccess = getScreen().checkAppAccess(continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objCheckAppAccess : Unit.INSTANCE;
    }

    public final boolean owns(String snapshotId) {
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        return containsKey((Object) snapshotId) || this.located.has(snapshotId);
    }

    public final int getReads() {
        return this.reads;
    }

    public final boolean getStale() {
        return this.stale;
    }

    public final void movedByMika() {
        this.stale = true;
    }

    public static /* synthetic */ Object snapshot$default(ScreenSession screenSession, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return screenSession.snapshot(z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object snapshot(boolean internal, Continuation<? super ScreenSnapshot> continuation) {
        C13261 c13261;
        Object objSnapshot;
        ScreenSession screenSession;
        ScreenSnapshot it;
        ModelSnapshot next;
        if (continuation instanceof C13261) {
            c13261 = (C13261) continuation;
            if ((c13261.label & Integer.MIN_VALUE) != 0) {
                c13261.label -= Integer.MIN_VALUE;
            } else {
                c13261 = new C13261(continuation);
            }
        } else {
            c13261 = new C13261(continuation);
        }
        Object $result = c13261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13261.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screen = getScreen();
                c13261.L$0 = this;
                c13261.Z$0 = internal;
                c13261.label = 1;
                objSnapshot = screen.snapshot(c13261);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSession = this;
                break;
            case 1:
                internal = c13261.Z$0;
                screenSession = (ScreenSession) c13261.L$0;
                ResultKt.throwOnFailure($result);
                objSnapshot = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot p = (ScreenSnapshot) objSnapshot;
        RefStabilizer refStabilizer = screenSession.stabilizer;
        if (refStabilizer == null || (next = refStabilizer.next(p)) == null || (it = next.getScreen()) == null) {
            it = p;
        }
        screenSession.primed = internal ? TuplesKt.to(it.getSnapshotId(), p) : null;
        ScreenSnapshot it2 = it;
        screenSession.reads++;
        if (!internal) {
            screenSession.stale = false;
        }
        screenSession.lastSnapshot = it2;
        screenSession.recentSnapshots.addLast(it2);
        screenSession.readAt.put(it2.getSnapshotId(), Boxing.boxLong(System.currentTimeMillis()));
        screenSession.issued.put(it2.getSnapshotId(), Unit.INSTANCE);
        while (screenSession.recentSnapshots.size() > 8) {
            String id = screenSession.recentSnapshots.removeFirst().getSnapshotId();
            screenSession.readAt.remove(id);
        }
        return it;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object peek(Continuation<? super ScreenSnapshot> continuation) throws Exception {
        C13211 c13211;
        Object objPeek;
        if (continuation instanceof C13211) {
            c13211 = (C13211) continuation;
            if ((c13211.label & Integer.MIN_VALUE) != 0) {
                c13211.label -= Integer.MIN_VALUE;
            } else {
                c13211 = new C13211(continuation);
            }
        } else {
            c13211 = new C13211(continuation);
        }
        Object $result = c13211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13211.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    ScreenPort screen = getScreen();
                    c13211.label = 1;
                    objPeek = screen.peek(c13211);
                    return objPeek == coroutine_suspended ? coroutine_suspended : (ScreenSnapshot) objPeek;
                } catch (CancellationException e$iv) {
                    throw e$iv;
                } catch (Exception e) {
                    e$iv = e;
                    AppAccessFallbackKt.rethrowAppAccess(e$iv);
                    return null;
                }
            case 1:
                try {
                    ResultKt.throwOnFailure($result);
                    objPeek = $result;
                } catch (CancellationException e$iv2) {
                    throw e$iv2;
                } catch (Exception e2) {
                    e$iv = e2;
                    AppAccessFallbackKt.rethrowAppAccess(e$iv);
                    return null;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object observe$default(ScreenSession screenSession, boolean z, boolean z2, boolean z3, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        return screenSession.observe(z, z2, z3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:45:0x0146  */
    /* JADX WARN: Code duplicated, block: B:48:0x014d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0153 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0159 A[PHI: r11
      0x0159: PHI (r11v14 com.mibot.core.uistate.ScreenSession) = (r11v12 com.mibot.core.uistate.ScreenSession), (r11v16 com.mibot.core.uistate.ScreenSession) binds: [B:53:0x0157, B:46:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x015f  */
    /* JADX WARN: Code duplicated, block: B:68:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01da  */
    /* JADX WARN: Code duplicated, block: B:78:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e9  */
    public final Object observe(boolean withImage, boolean adaptiveImage, boolean recordFrame, Continuation<? super ToolExecution> continuation) throws Exception {
        C13201 c13201;
        ScreenSession screenSession;
        Object objSnapshot$default;
        boolean adaptiveImage2;
        boolean sendImage;
        boolean withImage2;
        ScreenSnapshot s;
        Object tree;
        ScreenSession screenSession2;
        ScreenSnapshot s2;
        final List<VisibleTextLine> listComponent2;
        String reason;
        int i;
        RefStabilizer refStabilizer;
        List<VisibleTextLine> listEmptyList;
        Observation seen;
        final ScreenSession screenSession3;
        ScreenSnapshot s3;
        JsonObject content;
        ScreenSession screenSession4;
        byte[] bArr;
        JsonObject content2;
        ScreenSession screenSession5;
        ScreenSnapshot s4;
        int shotId;
        List<VisibleTextLine> listEmptyList2;
        ScreenSnapshot s5;
        Object objScreenshotPng;
        ScreenSession screenSession6;
        List<VisibleTextLine> list;
        ModelSnapshot it;
        byte[] png;
        byte[] kept;
        boolean z;
        byte[] bArr2;
        if (continuation instanceof C13201) {
            c13201 = (C13201) continuation;
            if ((c13201.label & Integer.MIN_VALUE) != 0) {
                c13201.label -= Integer.MIN_VALUE;
            } else {
                c13201 = new C13201(continuation);
            }
        } else {
            c13201 = new C13201(continuation);
        }
        Object $result = c13201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13201.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                screenSession = this;
                c13201.L$0 = screenSession;
                c13201.Z$0 = withImage;
                c13201.Z$1 = adaptiveImage;
                c13201.Z$2 = recordFrame;
                c13201.label = 1;
                objSnapshot$default = snapshot$default(screenSession, false, c13201, 1, null);
                if (objSnapshot$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                adaptiveImage2 = adaptiveImage;
                sendImage = recordFrame;
                withImage2 = withImage;
                s = (ScreenSnapshot) objSnapshot$default;
                c13201.L$0 = screenSession;
                c13201.L$1 = s;
                c13201.Z$0 = withImage2;
                c13201.Z$1 = adaptiveImage2;
                c13201.Z$2 = sendImage;
                c13201.label = 2;
                tree = screenSession.readTree(s, c13201);
                if (tree == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSession2 = screenSession;
                s2 = s;
                TreeRead treeRead = (TreeRead) tree;
                final TreeCheck tree2 = treeRead.getTree();
                listComponent2 = treeRead.component2();
                final String ocrStatus = treeRead.getOcrStatus();
                if (adaptiveImage2 || !tree2.getPoor()) {
                    reason = null;
                } else {
                    reason = tree2.getReason();
                }
                final String imageReason = reason;
                if (withImage2 && imageReason == null) {
                    i = 0;
                } else {
                    i = 1;
                }
                refStabilizer = screenSession2.stabilizer;
                if (refStabilizer != null && (it = refStabilizer.getLatest()) != null) {
                    screenSession2.shown = it;
                    screenSession2.chain.clear();
                    screenSession2.chain.add(it.getSnapshotId());
                }
                if (listComponent2 == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = listComponent2;
                }
                seen = screenSession2.interfaceRead(s2, listEmptyList);
                Pair<JsonArray, Integer> pairElements = ScreenJson.INSTANCE.elements(s2, screenSession2.getModelElementsLimit());
                final JsonArray elements = pairElements.component1();
                final int hidden = pairElements.component2().intValue();
                final int shotId2 = screenSession2.shots.next();
                final ScreenSnapshot screenSnapshot = s2;
                screenSession3 = screenSession2;
                s3 = s2;
                content = ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.uistate.ScreenSession$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScreenSession.observe$lambda$16(screenSnapshot, shotId2, imageReason, screenSession3, tree2, ocrStatus, listComponent2, elements, hidden, (JsonObjectBuilder) obj);
                    }
                });
                if (i != 0) {
                    screenSession4 = screenSession3;
                    if (screenSession4.textOnlyDepth == 0) {
                        if (s3.getProtected() && s3.getCaptureError() == null) {
                            ScreenPort screen = screenSession4.getScreen();
                            c13201.L$0 = screenSession4;
                            s5 = s3;
                            c13201.L$1 = s5;
                            c13201.L$2 = listComponent2;
                            c13201.L$3 = seen;
                            c13201.L$4 = content;
                            c13201.I$0 = i;
                            c13201.I$1 = shotId2;
                            c13201.label = 3;
                            objScreenshotPng = screen.screenshotPng(c13201);
                            if (objScreenshotPng == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            shotId = shotId2;
                            screenSession6 = screenSession4;
                            list = listComponent2;
                            bArr = (byte[]) objScreenshotPng;
                            content2 = content;
                            s4 = s5;
                            screenSession5 = screenSession6;
                            listEmptyList2 = list;
                            png = bArr;
                            if (png == null && screenSession5.visionEnabled) {
                                kept = png;
                            } else {
                                kept = null;
                            }
                            Shots shots = screenSession5.shots;
                            int step = screenSession5.shots.getStep();
                            String packageName = s4.getPackageName();
                            if (listEmptyList2 == null) {
                                listEmptyList2 = CollectionsKt.emptyList();
                            }
                            shots.remember(new Recall(shotId, step, packageName, kept, ScreenSessionKt.observationText(s4, listEmptyList2)));
                            if (i != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                bArr2 = png;
                            } else {
                                bArr2 = null;
                            }
                            byte[] image = bArr2;
                            return new ToolExecution(content2, image, null, null, png, null, null, null, CollectionsKt.listOfNotNull(image != null ? Boxing.boxInt(shotId) : null), CollectionsKt.listOf(seen), null, 0L, 3308, null);
                        }
                    }
                    bArr = null;
                    content2 = content;
                    screenSession5 = screenSession4;
                    s4 = s3;
                    shotId = shotId2;
                    listEmptyList2 = listComponent2;
                    png = bArr;
                    if (png == null) {
                        kept = null;
                    } else {
                        kept = null;
                    }
                    Shots shots2 = screenSession5.shots;
                    int step2 = screenSession5.shots.getStep();
                    String packageName2 = s4.getPackageName();
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    shots2.remember(new Recall(shotId, step2, packageName2, kept, ScreenSessionKt.observationText(s4, listEmptyList2)));
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        bArr2 = png;
                    } else {
                        bArr2 = null;
                    }
                    byte[] image2 = bArr2;
                    return new ToolExecution(content2, image2, null, null, png, null, null, null, CollectionsKt.listOfNotNull(image2 != null ? Boxing.boxInt(shotId) : null), CollectionsKt.listOf(seen), null, 0L, 3308, null);
                }
                screenSession4 = screenSession3;
                if (!screenSession4.recordFrames && sendImage && screenSession4.textOnlyDepth == 0) {
                    if (s3.getProtected()) {
                    }
                }
                bArr = null;
                content2 = content;
                screenSession5 = screenSession4;
                s4 = s3;
                shotId = shotId2;
                listEmptyList2 = listComponent2;
                png = bArr;
                if (png == null) {
                    kept = null;
                } else {
                    kept = null;
                }
                Shots shots3 = screenSession5.shots;
                int step3 = screenSession5.shots.getStep();
                String packageName3 = s4.getPackageName();
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                shots3.remember(new Recall(shotId, step3, packageName3, kept, ScreenSessionKt.observationText(s4, listEmptyList2)));
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    bArr2 = png;
                } else {
                    bArr2 = null;
                }
                byte[] image3 = bArr2;
                return new ToolExecution(content2, image3, null, null, png, null, null, null, CollectionsKt.listOfNotNull(image3 != null ? Boxing.boxInt(shotId) : null), CollectionsKt.listOf(seen), null, 0L, 3308, null);
            case 1:
                sendImage = c13201.Z$2;
                adaptiveImage2 = c13201.Z$1;
                withImage2 = c13201.Z$0;
                screenSession = (ScreenSession) c13201.L$0;
                ResultKt.throwOnFailure($result);
                objSnapshot$default = $result;
                s = (ScreenSnapshot) objSnapshot$default;
                c13201.L$0 = screenSession;
                c13201.L$1 = s;
                c13201.Z$0 = withImage2;
                c13201.Z$1 = adaptiveImage2;
                c13201.Z$2 = sendImage;
                c13201.label = 2;
                tree = screenSession.readTree(s, c13201);
                if (tree == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSession2 = screenSession;
                s2 = s;
                TreeRead treeRead2 = (TreeRead) tree;
                final TreeCheck tree3 = treeRead2.getTree();
                listComponent2 = treeRead2.component2();
                final String ocrStatus2 = treeRead2.getOcrStatus();
                if (adaptiveImage2) {
                    reason = null;
                } else {
                    reason = null;
                }
                final String imageReason2 = reason;
                if (withImage2) {
                    i = 1;
                } else {
                    i = 1;
                }
                refStabilizer = screenSession2.stabilizer;
                if (refStabilizer != null) {
                    screenSession2.shown = it;
                    screenSession2.chain.clear();
                    screenSession2.chain.add(it.getSnapshotId());
                }
                if (listComponent2 == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = listComponent2;
                }
                seen = screenSession2.interfaceRead(s2, listEmptyList);
                Pair<JsonArray, Integer> pairElements2 = ScreenJson.INSTANCE.elements(s2, screenSession2.getModelElementsLimit());
                final JsonArray elements2 = pairElements2.component1();
                final int hidden2 = pairElements2.component2().intValue();
                final int shotId3 = screenSession2.shots.next();
                final ScreenSnapshot screenSnapshot2 = s2;
                screenSession3 = screenSession2;
                s3 = s2;
                content = ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.uistate.ScreenSession$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScreenSession.observe$lambda$16(screenSnapshot2, shotId3, imageReason2, screenSession3, tree3, ocrStatus2, listComponent2, elements2, hidden2, (JsonObjectBuilder) obj);
                    }
                });
                if (i != 0) {
                    screenSession4 = screenSession3;
                    if (screenSession4.textOnlyDepth == 0) {
                        if (s3.getProtected()) {
                        }
                        break;
                    }
                    bArr = null;
                    content2 = content;
                    screenSession5 = screenSession4;
                    s4 = s3;
                    shotId = shotId3;
                    listEmptyList2 = listComponent2;
                    png = bArr;
                    if (png == null) {
                        kept = null;
                    } else {
                        kept = null;
                    }
                    Shots shots4 = screenSession5.shots;
                    int step4 = screenSession5.shots.getStep();
                    String packageName4 = s4.getPackageName();
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    shots4.remember(new Recall(shotId, step4, packageName4, kept, ScreenSessionKt.observationText(s4, listEmptyList2)));
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        bArr2 = png;
                    } else {
                        bArr2 = null;
                    }
                    byte[] image4 = bArr2;
                    return new ToolExecution(content2, image4, null, null, png, null, null, null, CollectionsKt.listOfNotNull(image4 != null ? Boxing.boxInt(shotId) : null), CollectionsKt.listOf(seen), null, 0L, 3308, null);
                }
                screenSession4 = screenSession3;
                if (!screenSession4.recordFrames) {
                }
                bArr = null;
                content2 = content;
                screenSession5 = screenSession4;
                s4 = s3;
                shotId = shotId3;
                listEmptyList2 = listComponent2;
                png = bArr;
                if (png == null) {
                    kept = null;
                } else {
                    kept = null;
                }
                Shots shots5 = screenSession5.shots;
                int step5 = screenSession5.shots.getStep();
                String packageName5 = s4.getPackageName();
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                shots5.remember(new Recall(shotId, step5, packageName5, kept, ScreenSessionKt.observationText(s4, listEmptyList2)));
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    bArr2 = png;
                } else {
                    bArr2 = null;
                }
                byte[] image5 = bArr2;
                return new ToolExecution(content2, image5, null, null, png, null, null, null, CollectionsKt.listOfNotNull(image5 != null ? Boxing.boxInt(shotId) : null), CollectionsKt.listOf(seen), null, 0L, 3308, null);
            case 2:
                sendImage = c13201.Z$2;
                adaptiveImage2 = c13201.Z$1;
                withImage2 = c13201.Z$0;
                ScreenSnapshot s6 = (ScreenSnapshot) c13201.L$1;
                ScreenSession screenSession7 = (ScreenSession) c13201.L$0;
                ResultKt.throwOnFailure($result);
                tree = $result;
                s2 = s6;
                screenSession2 = screenSession7;
                TreeRead treeRead3 = (TreeRead) tree;
                final TreeCheck tree4 = treeRead3.getTree();
                listComponent2 = treeRead3.component2();
                final String ocrStatus3 = treeRead3.getOcrStatus();
                if (adaptiveImage2) {
                    reason = null;
                } else {
                    reason = null;
                }
                final String imageReason3 = reason;
                if (withImage2) {
                    i = 1;
                } else {
                    i = 1;
                }
                refStabilizer = screenSession2.stabilizer;
                if (refStabilizer != null) {
                    screenSession2.shown = it;
                    screenSession2.chain.clear();
                    screenSession2.chain.add(it.getSnapshotId());
                }
                if (listComponent2 == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = listComponent2;
                }
                seen = screenSession2.interfaceRead(s2, listEmptyList);
                Pair<JsonArray, Integer> pairElements3 = ScreenJson.INSTANCE.elements(s2, screenSession2.getModelElementsLimit());
                final JsonArray elements3 = pairElements3.component1();
                final int hidden3 = pairElements3.component2().intValue();
                final int shotId4 = screenSession2.shots.next();
                final ScreenSnapshot screenSnapshot3 = s2;
                screenSession3 = screenSession2;
                s3 = s2;
                content = ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.uistate.ScreenSession$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScreenSession.observe$lambda$16(screenSnapshot3, shotId4, imageReason3, screenSession3, tree4, ocrStatus3, listComponent2, elements3, hidden3, (JsonObjectBuilder) obj);
                    }
                });
                if (i != 0) {
                    screenSession4 = screenSession3;
                    if (screenSession4.textOnlyDepth == 0) {
                        if (s3.getProtected()) {
                        }
                        break;
                    }
                    bArr = null;
                    content2 = content;
                    screenSession5 = screenSession4;
                    s4 = s3;
                    shotId = shotId4;
                    listEmptyList2 = listComponent2;
                    png = bArr;
                    if (png == null) {
                        kept = null;
                    } else {
                        kept = null;
                    }
                    Shots shots6 = screenSession5.shots;
                    int step6 = screenSession5.shots.getStep();
                    String packageName6 = s4.getPackageName();
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    shots6.remember(new Recall(shotId, step6, packageName6, kept, ScreenSessionKt.observationText(s4, listEmptyList2)));
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        bArr2 = png;
                    } else {
                        bArr2 = null;
                    }
                    byte[] image6 = bArr2;
                    return new ToolExecution(content2, image6, null, null, png, null, null, null, CollectionsKt.listOfNotNull(image6 != null ? Boxing.boxInt(shotId) : null), CollectionsKt.listOf(seen), null, 0L, 3308, null);
                }
                screenSession4 = screenSession3;
                if (!screenSession4.recordFrames) {
                }
                bArr = null;
                content2 = content;
                screenSession5 = screenSession4;
                s4 = s3;
                shotId = shotId4;
                listEmptyList2 = listComponent2;
                png = bArr;
                if (png == null) {
                    kept = null;
                } else {
                    kept = null;
                }
                Shots shots7 = screenSession5.shots;
                int step7 = screenSession5.shots.getStep();
                String packageName7 = s4.getPackageName();
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                shots7.remember(new Recall(shotId, step7, packageName7, kept, ScreenSessionKt.observationText(s4, listEmptyList2)));
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    bArr2 = png;
                } else {
                    bArr2 = null;
                }
                byte[] image7 = bArr2;
                return new ToolExecution(content2, image7, null, null, png, null, null, null, CollectionsKt.listOfNotNull(image7 != null ? Boxing.boxInt(shotId) : null), CollectionsKt.listOf(seen), null, 0L, 3308, null);
            case 3:
                shotId = c13201.I$1;
                int i2 = c13201.I$0;
                content = (JsonObject) c13201.L$4;
                Observation seen2 = (Observation) c13201.L$3;
                list = (List) c13201.L$2;
                s5 = (ScreenSnapshot) c13201.L$1;
                screenSession6 = (ScreenSession) c13201.L$0;
                ResultKt.throwOnFailure($result);
                seen = seen2;
                i = i2;
                objScreenshotPng = $result;
                bArr = (byte[]) objScreenshotPng;
                content2 = content;
                s4 = s5;
                screenSession5 = screenSession6;
                listEmptyList2 = list;
                png = bArr;
                if (png == null) {
                    kept = null;
                } else {
                    kept = null;
                }
                Shots shots8 = screenSession5.shots;
                int step8 = screenSession5.shots.getStep();
                String packageName8 = s4.getPackageName();
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                shots8.remember(new Recall(shotId, step8, packageName8, kept, ScreenSessionKt.observationText(s4, listEmptyList2)));
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    bArr2 = png;
                } else {
                    bArr2 = null;
                }
                byte[] image8 = bArr2;
                return new ToolExecution(content2, image8, null, null, png, null, null, null, CollectionsKt.listOfNotNull(image8 != null ? Boxing.boxInt(shotId) : null), CollectionsKt.listOf(seen), null, 0L, 3308, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x0124  */
    /* JADX WARN: Code duplicated, block: B:51:0x0150  */
    /* JADX WARN: Code duplicated, block: B:53:0x0156  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$16(ScreenSnapshot $s, int $shotId, String $imageReason, ScreenSession this$0, TreeCheck $tree, String $ocrStatus, List $ocr, JsonArray $elements, int $hidden, JsonObjectBuilder okObj) {
        String it;
        PageDialog it2;
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        WebInfo w = $s.getWeb();
        if (w == null) {
            String packageName = $s.getPackageName();
            if (packageName == null) {
                packageName = $s.getUnreadableApp();
            }
            JsonElementBuildersKt.put(okObj, ScreenFamily.APP_PLACE, packageName);
        } else {
            JsonElementBuildersKt.put(okObj, ScreenFamily.SITE_PLACE, UrlHost.INSTANCE.of(w.getUrl()));
            JsonElementBuildersKt.put(okObj, ImagesContract.URL, w.getUrl());
            JsonElementBuildersKt.put(okObj, ChatSearchUnits.TITLE, w.getTitle());
            JsonElementBuildersKt.put(okObj, "tabId", w.getTabId());
        }
        if (w != null && (it2 = w.getDialog()) != null) {
            okObj.put(DialogNavigator.NAME, ScreenSessionKt.dialogJson(it2));
        }
        JsonElementBuildersKt.put(okObj, "snapshotId", $s.getSnapshotId());
        JsonElementBuildersKt.put(okObj, "screenshotId", Integer.valueOf($shotId));
        if ($imageReason != null) {
            JsonElementBuildersKt.put(okObj, "imageReason", $imageReason);
        }
        String it3 = this$0.quality($tree);
        if (it3 != null) {
            JsonElementBuildersKt.put(okObj, "treeQuality", it3);
        }
        if ($ocrStatus != null) {
            JsonElementBuildersKt.put(okObj, OptionalModuleUtils.OCR, $ocrStatus);
        }
        JsonElementBuildersKt.put(okObj, "screenChangedDuringRead", Boolean.valueOf($s.getChangedDuringRead()));
        if ($s.getChangedDuringRead()) {
            JsonElementBuildersKt.put(okObj, AppsAfterTask.KEY_NOTE, ToolResultsKt.getNOTE_CHANGED_DURING_READ());
        }
        OpenedElsewhere it4 = $s.getOpened();
        if (it4 != null) {
            okObj.put("opened", this$0.openedJson(it4));
        }
        boolean z = true;
        if ($s.getCaptureError() != null) {
            JsonElementBuildersKt.put(okObj, "captureError", $s.getCaptureError());
            JsonElementBuildersKt.put(okObj, "hint", ToolResultsKt.getHINT_DISPLAY_CAPTURE());
        } else if ($s.getProtected()) {
            JsonElementBuildersKt.put(okObj, "protected", (Boolean) true);
            JsonElementBuildersKt.put(okObj, "hint", ToolResultsKt.getHINT_PROTECTED());
        } else if (this$0.unreadable($s) != null) {
            List list = $ocr;
            if (list == null || list.isEmpty()) {
                JsonElementBuildersKt.put(okObj, "readable", (Boolean) false);
                JsonElementBuildersKt.put(okObj, "hint", this$0.unreadableHint($s, $tree, $ocrStatus));
            } else if ($s.getPackageName() == null) {
                it = this$0.treeHint($tree, $ocrStatus);
                if (it != null) {
                    JsonElementBuildersKt.put(okObj, "hint", it);
                }
            } else {
                it = this$0.treeHint($tree, $ocrStatus);
                if (it != null) {
                    JsonElementBuildersKt.put(okObj, "hint", it);
                }
            }
        } else if ($s.getPackageName() == null || !$s.getElements().isEmpty() || $s.getHasWindow()) {
            it = this$0.treeHint($tree, $ocrStatus);
            if (it != null) {
                JsonElementBuildersKt.put(okObj, "hint", it);
            }
        } else {
            JsonElementBuildersKt.put(okObj, "hint", Feedback.INSTANCE.get(this$0.surface.getFamily().getEmptyHint()));
        }
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "width", Integer.valueOf($s.getWidth()));
        JsonElementBuildersKt.put(builder$iv, "height", Integer.valueOf($s.getHeight()));
        Unit unit = Unit.INSTANCE;
        okObj.put("viewport", builder$iv.build());
        okObj.put("elements", $elements);
        if (Intrinsics.areEqual(this$0.surface.getId(), "phone") && !$s.getWindows().isEmpty()) {
            okObj.put("tree", UiTreeJson.INSTANCE.windows($s));
        }
        if ($ocr != null) {
            okObj.put("visibleText", VisibleText.INSTANCE.json($ocr));
        }
        if (Intrinsics.areEqual(this$0.surface.getId(), "phone")) {
            JsonObject it5 = ScreenMap.INSTANCE.json($s, $ocr == null ? CollectionsKt.emptyList() : $ocr);
            if (it5 != null) {
                okObj.put("screenMap", it5);
            }
        }
        WebInfo web = $s.getWeb();
        int omitted = web != null ? web.getOmitted() : 0;
        if ($hidden <= 0 && omitted <= 0) {
            z = false;
        }
        JsonElementBuildersKt.put(okObj, "truncated", Boolean.valueOf(z));
        if (omitted > 0) {
            JsonElementBuildersKt.put(okObj, "omitted", Integer.valueOf($hidden + omitted));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x009c  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e7 A[Catch: Exception -> 0x005a, CancellationException -> 0x0060, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x0060, Exception -> 0x005a, blocks: (B:20:0x0054, B:63:0x00dd, B:66:0x00e7), top: B:88:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:78:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x010f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object currentFrame(Continuation<? super Pair<byte[], Integer>> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        ScreenSnapshot screenSnapshot;
        ScreenSnapshot s;
        int $i$f$screenAttempt;
        Object objIsProtected;
        ScreenSnapshot s2;
        int $i$f$screenAttempt2;
        ScreenSession screenSession;
        ScreenSession screenSession2;
        Object objScreenshotPng;
        byte[] bArr;
        Object objPeek;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    screenSession2 = this;
                    if (!screenSession2.visionEnabled) {
                        return null;
                    }
                    ScreenPort screen = screenSession2.getScreen();
                    anonymousClass2.L$0 = screenSession2;
                    anonymousClass2.label = 1;
                    objPeek = screen.peek(anonymousClass2);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot = (ScreenSnapshot) objPeek;
                    if (screenSnapshot == null) {
                        return null;
                    }
                    s = screenSnapshot;
                    if (!s.getProtected() || s.getCaptureError() != null) {
                        return null;
                    }
                    if (s.getPackageName() == null && s.getElements().isEmpty() && !s.getHasWindow()) {
                        return null;
                    }
                    try {
                        ScreenPort screen2 = screenSession2.getScreen();
                        anonymousClass2.L$0 = screenSession2;
                        anonymousClass2.L$1 = s;
                        anonymousClass2.label = 2;
                        objIsProtected = screen2.isProtected(anonymousClass2);
                        if (objIsProtected == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ScreenSession screenSession3 = screenSession2;
                        s2 = s;
                        $i$f$screenAttempt2 = 0;
                        screenSession = screenSession3;
                        if (((Boolean) objIsProtected).booleanValue()) {
                            bArr = null;
                        } else {
                            ScreenPort screen3 = screenSession.getScreen();
                            anonymousClass2.L$0 = screenSession;
                            anonymousClass2.L$1 = s2;
                            anonymousClass2.label = 3;
                            objScreenshotPng = screen3.screenshotPng(anonymousClass2);
                            if (objScreenshotPng == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $i$f$screenAttempt = $i$f$screenAttempt2;
                            s = s2;
                            screenSession2 = screenSession;
                            bArr = (byte[]) objScreenshotPng;
                            screenSession = screenSession2;
                            s2 = s;
                        }
                        if (bArr == null) {
                            return null;
                        }
                        byte[] png = bArr;
                        int shotId = screenSession.shots.next();
                        screenSession.shots.remember(new Recall(shotId, screenSession.shots.getStep(), s2.getPackageName(), png, ScreenSessionKt.screenText(s2)));
                        return TuplesKt.to(png, Boxing.boxInt(shotId));
                    } catch (CancellationException e$iv) {
                        throw e$iv;
                    } catch (Exception e) {
                        e$iv = e;
                        $i$f$screenAttempt = 0;
                        AppAccessFallbackKt.rethrowAppAccess(e$iv);
                        bArr = null;
                        screenSession = screenSession2;
                        s2 = s;
                    }
                    break;
                case 1:
                    screenSession2 = (ScreenSession) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objPeek = $result;
                    screenSnapshot = (ScreenSnapshot) objPeek;
                    if (screenSnapshot == null) {
                        return null;
                    }
                    s = screenSnapshot;
                    if (!s.getProtected()) {
                        break;
                    }
                    return null;
                case 2:
                    $i$f$screenAttempt2 = 0;
                    s2 = (ScreenSnapshot) anonymousClass2.L$1;
                    screenSession = (ScreenSession) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objIsProtected = $result;
                        if (((Boolean) objIsProtected).booleanValue()) {
                            bArr = null;
                        } else {
                            ScreenPort screen4 = screenSession.getScreen();
                            anonymousClass2.L$0 = screenSession;
                            anonymousClass2.L$1 = s2;
                            anonymousClass2.label = 3;
                            objScreenshotPng = screen4.screenshotPng(anonymousClass2);
                            if (objScreenshotPng == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $i$f$screenAttempt = $i$f$screenAttempt2;
                            s = s2;
                            screenSession2 = screenSession;
                            bArr = (byte[]) objScreenshotPng;
                            screenSession = screenSession2;
                            s2 = s;
                        }
                    } catch (CancellationException e$iv2) {
                        throw e$iv2;
                    } catch (Exception e2) {
                        e$iv = e2;
                        $i$f$screenAttempt = $i$f$screenAttempt2;
                        s = s2;
                        screenSession2 = screenSession;
                        AppAccessFallbackKt.rethrowAppAccess(e$iv);
                        bArr = null;
                        screenSession = screenSession2;
                        s2 = s;
                    }
                    if (bArr == null) {
                        return null;
                    }
                    byte[] png2 = bArr;
                    int shotId2 = screenSession.shots.next();
                    screenSession.shots.remember(new Recall(shotId2, screenSession.shots.getStep(), s2.getPackageName(), png2, ScreenSessionKt.screenText(s2)));
                    return TuplesKt.to(png2, Boxing.boxInt(shotId2));
                case 3:
                    $i$f$screenAttempt = 0;
                    s = (ScreenSnapshot) anonymousClass2.L$1;
                    screenSession2 = (ScreenSession) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objScreenshotPng = $result;
                        bArr = (byte[]) objScreenshotPng;
                        screenSession = screenSession2;
                        s2 = s;
                    } catch (CancellationException e$iv3) {
                        throw e$iv3;
                    } catch (Exception e3) {
                        e$iv = e3;
                        AppAccessFallbackKt.rethrowAppAccess(e$iv);
                        bArr = null;
                        screenSession = screenSession2;
                        s2 = s;
                    }
                    if (bArr == null) {
                        return null;
                    }
                    byte[] png3 = bArr;
                    int shotId3 = screenSession.shots.next();
                    screenSession.shots.remember(new Recall(shotId3, screenSession.shots.getStep(), s2.getPackageName(), png3, ScreenSessionKt.screenText(s2)));
                    return TuplesKt.to(png3, Boxing.boxInt(shotId3));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e$iv4) {
            throw e$iv4;
        } catch (Exception e$iv5) {
            AppAccessFallbackKt.rethrowAppAccess(e$iv5);
            screenSnapshot = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x016b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0174  */
    /* JADX WARN: Code duplicated, block: B:110:0x018f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x01a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:139:0x0205 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:140:0x0206  */
    /* JADX WARN: Code duplicated, block: B:154:0x022d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:155:0x022e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0233 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:158:0x0234  */
    /* JADX WARN: Code duplicated, block: B:160:0x0240  */
    /* JADX WARN: Code duplicated, block: B:161:0x0244  */
    /* JADX WARN: Code duplicated, block: B:163:0x0247  */
    /* JADX WARN: Code duplicated, block: B:180:0x028a  */
    /* JADX WARN: Code duplicated, block: B:181:0x028c A[Catch: CancellationException -> 0x0063, Exception -> 0x02a4, TryCatch #18 {Exception -> 0x02a4, blocks: (B:184:0x02a0, B:178:0x0282, B:181:0x028c, B:173:0x0268, B:175:0x026e), top: B:230:0x0268 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x029f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:195:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:198:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:200:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:201:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:208:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:210:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:211:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:213:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:241:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:? A[LOOP:0: B:196:0x02c3->B:245:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x00db  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x012b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x012c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0139  */
    /* JADX WARN: Code duplicated, block: B:95:0x013d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0140  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [com.mibot.core.tool.ToolExecution] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [kotlinx.serialization.json.JsonPrimitive] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25, types: [kotlinx.serialization.json.JsonPrimitive] */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlinx.serialization.json.JsonPrimitive] */
    public final Object currentView(Continuation<? super ToolDispatcher.Glance> continuation) throws Exception {
        C13171 c13171;
        ScreenSnapshot screenSnapshot;
        ToolExecution toolExecution;
        ScreenSnapshot screenSnapshot2;
        ScreenSession screenSession;
        int i;
        int i2;
        ScreenSession screenSession2;
        Object objObserve$default;
        int i3;
        Object objObserve$default2;
        int i4;
        byte[] bArr;
        Object objObserve$default3;
        int i5;
        Object obj;
        Object obj2;
        ?? r9;
        String content;
        Integer intOrNull;
        JsonPrimitive jsonPrimitive;
        int i6;
        Exception e;
        ToolExecution toolExecution2;
        Object obj3;
        ?? r10;
        String content2;
        Integer intOrNull2;
        JsonPrimitive jsonPrimitive2;
        ToolExecution toolExecution3;
        ScreenSession screenSession3;
        ToolExecution toolExecution4;
        ScreenSnapshot screenSnapshot3;
        Object obj4;
        ?? r11;
        String content3;
        Integer intOrNull3;
        int iIntValue;
        byte[] bArr2;
        byte[] frame;
        Object objIsProtected;
        JsonPrimitive jsonPrimitive3;
        Object objScreenshotPng;
        byte[] bArr3;
        ArrayDeque<Recall> recalls;
        ListIterator<Recall> listIterator;
        int iNextIndex;
        Integer numBoxInt;
        Object obj5;
        boolean z;
        ScreenSession screenSession4;
        Object objPeek;
        if (continuation instanceof C13171) {
            c13171 = (C13171) continuation;
            if ((c13171.label & Integer.MIN_VALUE) != 0) {
                c13171.label -= Integer.MIN_VALUE;
            } else {
                c13171 = new C13171(continuation);
            }
        } else {
            c13171 = new C13171(continuation);
        }
        C13171 c13172 = c13171;
        Object obj6 = c13172.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (c13172.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj6);
                            screenSession4 = this;
                            if (!screenSession4.visionEnabled && !screenSession4.adaptiveVision) {
                                return null;
                            }
                            ScreenPort screen = screenSession4.getScreen();
                            c13172.L$0 = screenSession4;
                            c13172.label = 1;
                            objPeek = screen.peek(c13172);
                            if (objPeek == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            screenSnapshot = (ScreenSnapshot) objPeek;
                            if (screenSnapshot == null) {
                                return null;
                            }
                            screenSnapshot2 = screenSnapshot;
                            if (screenSnapshot2.getPackageName() != null && screenSnapshot2.getElements().isEmpty() && !screenSnapshot2.getHasWindow()) {
                                return null;
                            }
                            if (screenSession4.textOnlyDepth > 0) {
                                i4 = 0;
                                try {
                                    try {
                                        c13172.L$0 = null;
                                        c13172.label = 2;
                                        bArr = null;
                                        try {
                                            objObserve$default3 = observe$default(screenSession4, false, false, false, c13172, 2, null);
                                            if (objObserve$default3 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            obj = (ToolExecution) objObserve$default3;
                                        } catch (Exception e2) {
                                            e = e2;
                                            i5 = i4;
                                            AppAccessFallbackKt.rethrowAppAccess(e);
                                            obj = bArr;
                                        }
                                    } catch (CancellationException e3) {
                                        throw e3;
                                    }
                                    break;
                                } catch (Exception e4) {
                                    e = e4;
                                    bArr = null;
                                    i5 = i4;
                                    AppAccessFallbackKt.rethrowAppAccess(e);
                                    obj = bArr;
                                }
                                if (obj == null) {
                                    return bArr;
                                }
                                ?? r0 = obj;
                                obj2 = r0.getContent().get((Object) "screenshotId");
                                if (obj2 instanceof JsonPrimitive) {
                                    jsonPrimitive = (JsonPrimitive) obj2;
                                } else {
                                    r9 = bArr;
                                }
                                if (r9 == 0 && (content = r9.getContent()) != null && (intOrNull = StringsKt.toIntOrNull(content)) != null) {
                                    r9 = jsonPrimitive;
                                    return new ToolDispatcher.Glance(new JsonObject(MapsKt.minus(r0.getContent(), "ok")), bArr, intOrNull.intValue(), r0.getObservations());
                                }
                                r9 = jsonPrimitive;
                                r9 = jsonPrimitive;
                                r9 = jsonPrimitive;
                                return bArr;
                            }
                            screenSession = screenSession4;
                            toolExecution = null;
                            if (screenSession.adaptiveVision) {
                                i3 = 0;
                                try {
                                    boolean z2 = screenSession.visionEnabled;
                                    c13172.L$0 = null;
                                    c13172.label = 3;
                                    objObserve$default2 = observe$default(screenSession, false, z2, false, c13172, 4, null);
                                    if (objObserve$default2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    toolExecution2 = (ToolExecution) objObserve$default2;
                                    break;
                                } catch (CancellationException e5) {
                                    throw e5;
                                } catch (Exception e6) {
                                    e = e6;
                                    i6 = i3;
                                    AppAccessFallbackKt.rethrowAppAccess(e);
                                    toolExecution2 = toolExecution;
                                }
                                if (toolExecution2 == null) {
                                    return toolExecution;
                                }
                                ToolExecution toolExecution5 = toolExecution2;
                                obj3 = toolExecution5.getContent().get((Object) "screenshotId");
                                if (obj3 instanceof JsonPrimitive) {
                                    jsonPrimitive2 = (JsonPrimitive) obj3;
                                } else {
                                    r10 = toolExecution;
                                }
                                if (r10 == 0 && (content2 = r10.getContent()) != null && (intOrNull2 = StringsKt.toIntOrNull(content2)) != null) {
                                    r10 = jsonPrimitive2;
                                    return new ToolDispatcher.Glance(new JsonObject(MapsKt.minus(toolExecution5.getContent(), "ok")), toolExecution5.getImage(), intOrNull2.intValue(), toolExecution5.getObservations());
                                }
                                r10 = jsonPrimitive2;
                                r10 = jsonPrimitive2;
                                r10 = jsonPrimitive2;
                                return toolExecution;
                            }
                            i = 0;
                            try {
                                try {
                                    c13172.L$0 = screenSession;
                                    c13172.label = 4;
                                    try {
                                        objObserve$default = observe$default(screenSession, false, false, false, c13172, 6, null);
                                        if (objObserve$default == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        screenSession2 = screenSession;
                                        try {
                                            toolExecution3 = (ToolExecution) objObserve$default;
                                            screenSession3 = screenSession2;
                                        } catch (Exception e7) {
                                            e = e7;
                                            i2 = i;
                                            AppAccessFallbackKt.rethrowAppAccess(e);
                                            toolExecution3 = toolExecution;
                                            screenSession3 = screenSession2;
                                        }
                                        if (toolExecution3 == null) {
                                            return toolExecution;
                                        }
                                        toolExecution4 = toolExecution3;
                                        screenSnapshot3 = screenSession3.lastSnapshot;
                                        if (screenSnapshot3 == null) {
                                            return toolExecution;
                                        }
                                        obj4 = toolExecution4.getContent().get((Object) "screenshotId");
                                        if (obj4 instanceof JsonPrimitive) {
                                            jsonPrimitive3 = (JsonPrimitive) obj4;
                                        } else {
                                            r11 = toolExecution;
                                        }
                                        if (r11 != 0 || (content3 = r11.getContent()) == null || (intOrNull3 = StringsKt.toIntOrNull(content3)) == null) {
                                            r11 = jsonPrimitive3;
                                            r11 = jsonPrimitive3;
                                            r11 = jsonPrimitive3;
                                            return toolExecution;
                                        }
                                        iIntValue = intOrNull3.intValue();
                                        if (screenSnapshot3.getProtected() || screenSnapshot3.getCaptureError() != null) {
                                            r11 = jsonPrimitive3;
                                            r11 = jsonPrimitive3;
                                            bArr2 = toolExecution;
                                        } else {
                                            r11 = jsonPrimitive3;
                                            try {
                                                frame = toolExecution4.getFrame();
                                                if (frame == null) {
                                                    ScreenPort screen2 = screenSession3.getScreen();
                                                    c13172.L$0 = screenSession3;
                                                    c13172.L$1 = toolExecution4;
                                                    c13172.I$0 = iIntValue;
                                                    c13172.label = 5;
                                                    objIsProtected = screen2.isProtected(c13172);
                                                    if (objIsProtected == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    if (((Boolean) objIsProtected).booleanValue()) {
                                                        bArr2 = toolExecution;
                                                    } else {
                                                        ScreenPort screen3 = screenSession3.getScreen();
                                                        c13172.L$0 = screenSession3;
                                                        c13172.L$1 = toolExecution4;
                                                        c13172.I$0 = iIntValue;
                                                        c13172.label = 6;
                                                        objScreenshotPng = screen3.screenshotPng(c13172);
                                                        if (objScreenshotPng == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        frame = (byte[]) objScreenshotPng;
                                                        bArr2 = frame;
                                                    }
                                                } else {
                                                    bArr2 = frame;
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                                AppAccessFallbackKt.rethrowAppAccess(e);
                                                bArr2 = toolExecution;
                                            }
                                        }
                                        bArr3 = bArr2;
                                        recalls = screenSession3.shots.getRecalls();
                                        if (bArr3 != null) {
                                            ArrayDeque<Recall> arrayDeque = recalls;
                                            listIterator = arrayDeque.listIterator(arrayDeque.size());
                                            while (true) {
                                                if (listIterator.hasPrevious()) {
                                                    if (listIterator.previous().getId() == iIntValue) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (z) {
                                                        iNextIndex = listIterator.nextIndex();
                                                    }
                                                } else {
                                                    iNextIndex = -1;
                                                }
                                            }
                                            numBoxInt = Boxing.boxInt(iNextIndex);
                                            if (numBoxInt.intValue() >= 0) {
                                                obj5 = numBoxInt;
                                            } else {
                                                obj5 = toolExecution;
                                            }
                                            if (obj5 != null) {
                                                int iIntValue2 = ((Number) obj5).intValue();
                                                Recall recall = recalls.get(iIntValue2);
                                                recalls.set(iIntValue2, new Recall(recall.getId(), recall.getStep(), recall.getApp(), bArr3, recall.getElementsText()));
                                            }
                                        }
                                        return new ToolDispatcher.Glance(new JsonObject(MapsKt.minus(toolExecution4.getContent(), "ok")), bArr3, iIntValue, toolExecution4.getObservations());
                                    } catch (Exception e9) {
                                        e = e9;
                                        i2 = 0;
                                        screenSession2 = screenSession;
                                        AppAccessFallbackKt.rethrowAppAccess(e);
                                        toolExecution3 = toolExecution;
                                        screenSession3 = screenSession2;
                                        if (toolExecution3 == null) {
                                            return toolExecution;
                                        }
                                        toolExecution4 = toolExecution3;
                                        screenSnapshot3 = screenSession3.lastSnapshot;
                                        if (screenSnapshot3 == null) {
                                            return toolExecution;
                                        }
                                        obj4 = toolExecution4.getContent().get((Object) "screenshotId");
                                        if (obj4 instanceof JsonPrimitive) {
                                            jsonPrimitive3 = (JsonPrimitive) obj4;
                                        } else {
                                            r11 = toolExecution;
                                        }
                                        if (r11 != 0) {
                                        }
                                        r11 = jsonPrimitive3;
                                        r11 = jsonPrimitive3;
                                        r11 = jsonPrimitive3;
                                        return toolExecution;
                                    }
                                } catch (CancellationException e10) {
                                    throw e10;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                i2 = 0;
                                screenSession2 = screenSession;
                            }
                            break;
                        case 1:
                            screenSession4 = (ScreenSession) c13172.L$0;
                            ResultKt.throwOnFailure(obj6);
                            objPeek = obj6;
                            screenSnapshot = (ScreenSnapshot) objPeek;
                            if (screenSnapshot == null) {
                                return null;
                            }
                            screenSnapshot2 = screenSnapshot;
                            if (screenSnapshot2.getPackageName() != null) {
                                break;
                            }
                            if (screenSession4.textOnlyDepth > 0) {
                                i4 = 0;
                                c13172.L$0 = null;
                                c13172.label = 2;
                                bArr = null;
                                objObserve$default3 = observe$default(screenSession4, false, false, false, c13172, 2, null);
                                if (objObserve$default3 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj = (ToolExecution) objObserve$default3;
                                if (obj == null) {
                                    return bArr;
                                }
                                ?? r1 = obj;
                                obj2 = r1.getContent().get((Object) "screenshotId");
                                if (obj2 instanceof JsonPrimitive) {
                                    jsonPrimitive = (JsonPrimitive) obj2;
                                } else {
                                    r9 = bArr;
                                }
                                if (r9 == 0) {
                                    break;
                                }
                                r9 = jsonPrimitive;
                                r9 = jsonPrimitive;
                                r9 = jsonPrimitive;
                                return bArr;
                            }
                            screenSession = screenSession4;
                            toolExecution = null;
                            if (screenSession.adaptiveVision) {
                                i3 = 0;
                                boolean z3 = screenSession.visionEnabled;
                                c13172.L$0 = null;
                                c13172.label = 3;
                                objObserve$default2 = observe$default(screenSession, false, z3, false, c13172, 4, null);
                                if (objObserve$default2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                toolExecution2 = (ToolExecution) objObserve$default2;
                                if (toolExecution2 == null) {
                                    return toolExecution;
                                }
                                ToolExecution toolExecution6 = toolExecution2;
                                obj3 = toolExecution6.getContent().get((Object) "screenshotId");
                                if (obj3 instanceof JsonPrimitive) {
                                    jsonPrimitive2 = (JsonPrimitive) obj3;
                                } else {
                                    r10 = toolExecution;
                                }
                                if (r10 == 0) {
                                    break;
                                }
                                r10 = jsonPrimitive2;
                                r10 = jsonPrimitive2;
                                r10 = jsonPrimitive2;
                                return toolExecution;
                            }
                            i = 0;
                            c13172.L$0 = screenSession;
                            c13172.label = 4;
                            objObserve$default = observe$default(screenSession, false, false, false, c13172, 6, null);
                            if (objObserve$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            screenSession2 = screenSession;
                            toolExecution3 = (ToolExecution) objObserve$default;
                            screenSession3 = screenSession2;
                            if (toolExecution3 == null) {
                                return toolExecution;
                            }
                            toolExecution4 = toolExecution3;
                            screenSnapshot3 = screenSession3.lastSnapshot;
                            if (screenSnapshot3 == null) {
                                return toolExecution;
                            }
                            obj4 = toolExecution4.getContent().get((Object) "screenshotId");
                            if (obj4 instanceof JsonPrimitive) {
                                jsonPrimitive3 = (JsonPrimitive) obj4;
                            } else {
                                r11 = toolExecution;
                            }
                            if (r11 != 0) {
                                break;
                            }
                            r11 = jsonPrimitive3;
                            r11 = jsonPrimitive3;
                            r11 = jsonPrimitive3;
                            return toolExecution;
                        case 2:
                            i5 = 0;
                            try {
                                ResultKt.throwOnFailure(obj6);
                                i4 = 0;
                                bArr = null;
                                objObserve$default3 = obj6;
                                obj = (ToolExecution) objObserve$default3;
                                break;
                            } catch (CancellationException e12) {
                                throw e12;
                            } catch (Exception e13) {
                                e = e13;
                                bArr = null;
                                AppAccessFallbackKt.rethrowAppAccess(e);
                                obj = bArr;
                            }
                            if (obj == null) {
                                return bArr;
                            }
                            ?? r2 = obj;
                            obj2 = r2.getContent().get((Object) "screenshotId");
                            if (obj2 instanceof JsonPrimitive) {
                                jsonPrimitive = (JsonPrimitive) obj2;
                            } else {
                                r9 = bArr;
                            }
                            if (r9 == 0) {
                                break;
                            }
                            r9 = jsonPrimitive;
                            r9 = jsonPrimitive;
                            r9 = jsonPrimitive;
                            return bArr;
                        case 3:
                            i6 = 0;
                            try {
                                ResultKt.throwOnFailure(obj6);
                                i3 = 0;
                                toolExecution = null;
                                objObserve$default2 = obj6;
                                toolExecution2 = (ToolExecution) objObserve$default2;
                                break;
                            } catch (CancellationException e14) {
                                throw e14;
                            } catch (Exception e15) {
                                e = e15;
                                toolExecution = null;
                                AppAccessFallbackKt.rethrowAppAccess(e);
                                toolExecution2 = toolExecution;
                            }
                            if (toolExecution2 == null) {
                                return toolExecution;
                            }
                            ToolExecution toolExecution7 = toolExecution2;
                            obj3 = toolExecution7.getContent().get((Object) "screenshotId");
                            if (obj3 instanceof JsonPrimitive) {
                                jsonPrimitive2 = (JsonPrimitive) obj3;
                            } else {
                                r10 = toolExecution;
                            }
                            if (r10 == 0) {
                                break;
                            }
                            r10 = jsonPrimitive2;
                            r10 = jsonPrimitive2;
                            r10 = jsonPrimitive2;
                            return toolExecution;
                        case 4:
                            i2 = 0;
                            screenSession2 = (ScreenSession) c13172.L$0;
                            try {
                                ResultKt.throwOnFailure(obj6);
                                i = 0;
                                toolExecution = null;
                                objObserve$default = obj6;
                                toolExecution3 = (ToolExecution) objObserve$default;
                                screenSession3 = screenSession2;
                            } catch (CancellationException e16) {
                                throw e16;
                            } catch (Exception e17) {
                                e = e17;
                                toolExecution = null;
                                AppAccessFallbackKt.rethrowAppAccess(e);
                                toolExecution3 = toolExecution;
                                screenSession3 = screenSession2;
                                if (toolExecution3 == null) {
                                    return toolExecution;
                                }
                                toolExecution4 = toolExecution3;
                                screenSnapshot3 = screenSession3.lastSnapshot;
                                if (screenSnapshot3 == null) {
                                    return toolExecution;
                                }
                                obj4 = toolExecution4.getContent().get((Object) "screenshotId");
                                if (obj4 instanceof JsonPrimitive) {
                                    jsonPrimitive3 = (JsonPrimitive) obj4;
                                } else {
                                    r11 = toolExecution;
                                }
                                if (r11 != 0) {
                                    break;
                                }
                                r11 = jsonPrimitive3;
                                r11 = jsonPrimitive3;
                                r11 = jsonPrimitive3;
                                return toolExecution;
                            }
                            if (toolExecution3 == null) {
                                return toolExecution;
                            }
                            toolExecution4 = toolExecution3;
                            screenSnapshot3 = screenSession3.lastSnapshot;
                            if (screenSnapshot3 == null) {
                                return toolExecution;
                            }
                            obj4 = toolExecution4.getContent().get((Object) "screenshotId");
                            if (obj4 instanceof JsonPrimitive) {
                                jsonPrimitive3 = (JsonPrimitive) obj4;
                            } else {
                                r11 = toolExecution;
                            }
                            if (r11 != 0) {
                                break;
                            }
                            r11 = jsonPrimitive3;
                            r11 = jsonPrimitive3;
                            r11 = jsonPrimitive3;
                            return toolExecution;
                        case 5:
                            iIntValue = c13172.I$0;
                            toolExecution4 = (ToolExecution) c13172.L$1;
                            screenSession3 = (ScreenSession) c13172.L$0;
                            ResultKt.throwOnFailure(obj6);
                            toolExecution = null;
                            objIsProtected = obj6;
                            if (((Boolean) objIsProtected).booleanValue()) {
                                bArr2 = toolExecution;
                            } else {
                                ScreenPort screen4 = screenSession3.getScreen();
                                c13172.L$0 = screenSession3;
                                c13172.L$1 = toolExecution4;
                                c13172.I$0 = iIntValue;
                                c13172.label = 6;
                                objScreenshotPng = screen4.screenshotPng(c13172);
                                if (objScreenshotPng == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                frame = (byte[]) objScreenshotPng;
                                bArr2 = frame;
                            }
                            bArr3 = bArr2;
                            recalls = screenSession3.shots.getRecalls();
                            if (bArr3 != null) {
                                ArrayDeque<Recall> arrayDeque2 = recalls;
                                listIterator = arrayDeque2.listIterator(arrayDeque2.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        if (listIterator.previous().getId() == iIntValue) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            iNextIndex = listIterator.nextIndex();
                                        }
                                    } else {
                                        iNextIndex = -1;
                                    }
                                }
                                numBoxInt = Boxing.boxInt(iNextIndex);
                                if (numBoxInt.intValue() >= 0) {
                                    obj5 = numBoxInt;
                                } else {
                                    obj5 = toolExecution;
                                }
                                if (obj5 != null) {
                                    int iIntValue3 = ((Number) obj5).intValue();
                                    Recall recall2 = recalls.get(iIntValue3);
                                    recalls.set(iIntValue3, new Recall(recall2.getId(), recall2.getStep(), recall2.getApp(), bArr3, recall2.getElementsText()));
                                }
                            }
                            return new ToolDispatcher.Glance(new JsonObject(MapsKt.minus(toolExecution4.getContent(), "ok")), bArr3, iIntValue, toolExecution4.getObservations());
                        case 6:
                            iIntValue = c13172.I$0;
                            toolExecution4 = (ToolExecution) c13172.L$1;
                            screenSession3 = (ScreenSession) c13172.L$0;
                            ResultKt.throwOnFailure(obj6);
                            toolExecution = null;
                            objScreenshotPng = obj6;
                            frame = (byte[]) objScreenshotPng;
                            bArr2 = frame;
                            bArr3 = bArr2;
                            recalls = screenSession3.shots.getRecalls();
                            if (bArr3 != null) {
                                ArrayDeque<Recall> arrayDeque3 = recalls;
                                listIterator = arrayDeque3.listIterator(arrayDeque3.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        if (listIterator.previous().getId() == iIntValue) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            iNextIndex = listIterator.nextIndex();
                                        }
                                    } else {
                                        iNextIndex = -1;
                                    }
                                }
                                numBoxInt = Boxing.boxInt(iNextIndex);
                                if (numBoxInt.intValue() >= 0) {
                                    obj5 = numBoxInt;
                                } else {
                                    obj5 = toolExecution;
                                }
                                if (obj5 != null) {
                                    int iIntValue4 = ((Number) obj5).intValue();
                                    Recall recall3 = recalls.get(iIntValue4);
                                    recalls.set(iIntValue4, new Recall(recall3.getId(), recall3.getStep(), recall3.getApp(), bArr3, recall3.getElementsText()));
                                }
                            }
                            return new ToolDispatcher.Glance(new JsonObject(MapsKt.minus(toolExecution4.getContent(), "ok")), bArr3, iIntValue, toolExecution4.getObservations());
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Exception e18) {
                    e = e18;
                    toolExecution = null;
                    AppAccessFallbackKt.rethrowAppAccess(e);
                    bArr2 = toolExecution;
                }
            } catch (CancellationException e19) {
                throw e19;
            }
        } catch (CancellationException e20) {
            throw e20;
        } catch (Exception e21) {
            AppAccessFallbackKt.rethrowAppAccess(e21);
            screenSnapshot = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object withFrame(ToolExecution r, Continuation<? super ToolExecution> continuation) {
        C13311 c13311;
        Object objCurrentView;
        ToolExecution r2;
        if (continuation instanceof C13311) {
            c13311 = (C13311) continuation;
            if ((c13311.label & Integer.MIN_VALUE) != 0) {
                c13311.label -= Integer.MIN_VALUE;
            } else {
                c13311 = new C13311(continuation);
            }
        } else {
            c13311 = new C13311(continuation);
        }
        Object $result = c13311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13311.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c13311.L$0 = r;
                c13311.label = 1;
                objCurrentView = currentView(c13311);
                if (objCurrentView == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r2 = r;
                break;
                break;
            case 1:
                r2 = (ToolExecution) c13311.L$0;
                ResultKt.throwOnFailure($result);
                objCurrentView = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ToolDispatcher.Glance v = (ToolDispatcher.Glance) objCurrentView;
        if (v == null) {
            return r2;
        }
        JsonObject jsonObject = new JsonObject(MapsKt.plus(MapsKt.plus(r2.getContent(), TuplesKt.to("screen", v.getContent())), TuplesKt.to("screenshotId", JsonElementKt.JsonPrimitive(Boxing.boxInt(v.getImageId())))));
        List listListOfNotNull = CollectionsKt.listOfNotNull(v.getImage());
        Object obj = v.getContent().get((Object) "elements");
        JsonArray screenElements = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (screenElements == null) {
            screenElements = r2.getScreenElements();
        }
        return ToolExecution.with$default(r2, jsonObject, null, null, listListOfNotNull, null, screenElements, v.getImage() != null ? CollectionsKt.listOf(Boxing.boxInt(v.getImageId())) : CollectionsKt.emptyList(), CollectionsKt.plus((Collection) r2.getObservations(), (Iterable) v.getObservations()), null, 0L, 790, null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:117:0x030d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0333  */
    /* JADX WARN: Code duplicated, block: B:121:0x0339  */
    /* JADX WARN: Code duplicated, block: B:123:0x033f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0348  */
    /* JADX WARN: Code duplicated, block: B:130:0x034c  */
    /* JADX WARN: Code duplicated, block: B:132:0x034f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0379  */
    /* JADX WARN: Code duplicated, block: B:136:0x037f  */
    /* JADX WARN: Code duplicated, block: B:137:0x038d  */
    /* JADX WARN: Code duplicated, block: B:141:0x039e  */
    /* JADX WARN: Code duplicated, block: B:142:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:145:0x03b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:151:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:156:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:159:0x03db  */
    /* JADX WARN: Code duplicated, block: B:163:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:166:0x03e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:177:0x041f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:178:0x0420  */
    /* JADX WARN: Code duplicated, block: B:193:0x044c  */
    /* JADX WARN: Code duplicated, block: B:196:0x0453  */
    /* JADX WARN: Code duplicated, block: B:199:0x0477  */
    /* JADX WARN: Code duplicated, block: B:201:0x047a  */
    /* JADX WARN: Code duplicated, block: B:204:0x0486  */
    /* JADX WARN: Code duplicated, block: B:207:0x048a  */
    /* JADX WARN: Code duplicated, block: B:208:0x048d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0494  */
    /* JADX WARN: Code duplicated, block: B:215:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:216:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:220:0x04d7 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:221:0x04da  */
    /* JADX WARN: Code duplicated, block: B:223:0x04de  */
    /* JADX WARN: Code duplicated, block: B:225:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:228:0x0501  */
    /* JADX WARN: Code duplicated, block: B:229:0x050c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:58:0x0131  */
    /* JADX WARN: Code duplicated, block: B:61:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x014a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0172  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:75:0x0218  */
    /* JADX WARN: Code duplicated, block: B:77:0x022c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0242  */
    /* JADX WARN: Code duplicated, block: B:82:0x0246  */
    /* JADX WARN: Code duplicated, block: B:83:0x024b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0252  */
    /* JADX WARN: Code duplicated, block: B:88:0x025f  */
    /* JADX WARN: Code duplicated, block: B:91:0x026d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0280  */
    /* JADX WARN: Code duplicated, block: B:95:0x028e  */
    /* JADX WARN: Code duplicated, block: B:97:0x029f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    public final Object withScreen(ToolExecution toolExecution, Continuation<? super ToolExecution> continuation) {
        C13321 c13321;
        ?? r5;
        ScreenSession screenSession;
        ToolExecution toolExecution2;
        ModelSnapshot latest;
        int i;
        ScreenSnapshot screen;
        Object tree;
        ScreenSnapshot screenSnapshot;
        ToolExecution toolExecution3;
        int i2;
        ModelSnapshot modelSnapshot;
        ScreenSession screenSession2;
        boolean z;
        TreeCheck tree2;
        List<VisibleTextLine> listComponent2;
        String ocrStatus;
        int next;
        boolean z2;
        JsonObject jsonObjectBetween;
        Map mapEmptyMap;
        Map mapEmptyMap2;
        Map mapEmptyMap3;
        OpenedElsewhere opened;
        Map mapEmptyMap4;
        WebInfo web;
        Map mapEmptyMap5;
        String strQuality;
        Map mapEmptyMap6;
        Map mapEmptyMap7;
        String captureError;
        String strUnreadable;
        String strTreeHint;
        Map mapEmptyMap8;
        List<VisibleTextLine> list;
        boolean z3;
        JsonObject jsonObject;
        PageDialog dialog;
        List<VisibleTextLine> listEmptyList;
        JsonObject jsonObjectJson;
        List<VisibleTextLine> listEmptyList2;
        String strObservationText;
        Observation observationInterfaceRead;
        Observation observation;
        String reason;
        String str;
        int i3;
        int i4;
        String str2;
        int i5;
        JsonObject jsonObject2;
        int i6;
        ToolExecution toolExecution4;
        ScreenSession screenSession3;
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArr5;
        byte[] bArr6;
        byte[] frame;
        byte[] bArr7;
        List<byte[]> images;
        List<Integer> imageIds;
        boolean z4;
        ToolExecution toolExecution5;
        if (continuation instanceof C13321) {
            c13321 = (C13321) continuation;
            if ((c13321.label & Integer.MIN_VALUE) != 0) {
                c13321.label -= Integer.MIN_VALUE;
            } else {
                c13321 = new C13321(continuation);
            }
        } else {
            c13321 = new C13321(continuation);
        }
        C13321 c13322 = c13321;
        Object objScreenshotPng = c13322.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c13322.label;
        try {
            switch (i7) {
                case 0:
                    ResultKt.throwOnFailure(objScreenshotPng);
                    try {
                        try {
                            ScreenPort screen2 = getScreen();
                            c13322.L$0 = this;
                            c13322.L$1 = toolExecution;
                            c13322.label = 1;
                            if (screen2.waitStable(1500L, c13322) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            screenSession = this;
                            toolExecution2 = toolExecution;
                            try {
                                c13322.L$0 = screenSession;
                                c13322.L$1 = toolExecution2;
                                c13322.label = 2;
                                toolExecution2 = toolExecution2;
                                if (snapshot$default(screenSession, false, c13322, 1, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                RefStabilizer refStabilizer = screenSession.stabilizer;
                                Intrinsics.checkNotNull(refStabilizer);
                                latest = refStabilizer.getLatest();
                                Intrinsics.checkNotNull(latest);
                                Set<String> set = screenSession.visible;
                                if (!screenSession.chain.isEmpty() || screenSession.chain.size() - 1 >= 5) {
                                    i = 0;
                                } else {
                                    if (set != null) {
                                        List<String> list2 = screenSession.chain;
                                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                                            z = true;
                                        } else {
                                            Iterator it = list2.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    z = true;
                                                } else if (!set.contains((String) it.next())) {
                                                    z = false;
                                                }
                                            }
                                        }
                                        if (!z) {
                                            i = 0;
                                        }
                                    }
                                    i = 1;
                                }
                                screen = latest.getScreen();
                                c13322.L$0 = screenSession;
                                c13322.L$1 = toolExecution2;
                                c13322.L$2 = latest;
                                c13322.L$3 = screen;
                                c13322.I$0 = i;
                                c13322.label = 3;
                                tree = screenSession.readTree(screen, c13322);
                                if (tree == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                screenSnapshot = screen;
                                ScreenSession screenSession4 = screenSession;
                                toolExecution3 = toolExecution2;
                                i2 = i;
                                modelSnapshot = latest;
                                screenSession2 = screenSession4;
                                TreeRead treeRead = (TreeRead) tree;
                                tree2 = treeRead.getTree();
                                listComponent2 = treeRead.component2();
                                ocrStatus = treeRead.getOcrStatus();
                                next = screenSession2.shots.next();
                                if (screenSnapshot.getProtected()) {
                                    screenSession2.shown = null;
                                    screenSession2.chain.clear();
                                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "snapshotId", modelSnapshot.getSnapshotId());
                                    JsonElementBuildersKt.put(jsonObjectBuilder, ScreenFamily.APP_PLACE, screenSnapshot.getPackageName());
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "full", Boxing.boxBoolean(false));
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "protected", Boxing.boxBoolean(true));
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "hint", ToolResultsKt.getHINT_PROTECTED());
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "screenshotId", Boxing.boxInt(next));
                                    jsonObject = jsonObjectBuilder.build();
                                } else {
                                    InterfaceUpdate interfaceUpdate = InterfaceUpdate.INSTANCE;
                                    ModelSnapshot modelSnapshot2 = screenSession2.shown;
                                    if (i2 != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    jsonObjectBetween = interfaceUpdate.between(modelSnapshot2, modelSnapshot, z2, screenSession2.getModelElementsLimit());
                                    screenSession2.shown = modelSnapshot;
                                    if (Intrinsics.areEqual(jsonObjectBetween.get((Object) "full"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                        screenSession2.chain.clear();
                                    }
                                    screenSession2.chain.add(modelSnapshot.getSnapshotId());
                                    Map mapPlus = MapsKt.plus(jsonObjectBetween, TuplesKt.to("screenshotId", JsonElementKt.JsonPrimitive(Boxing.boxInt(next))));
                                    if (listComponent2 != null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.to("visibleText", VisibleText.INSTANCE.json(listComponent2)))) == null) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    }
                                    Map mapPlus2 = MapsKt.plus(mapPlus, mapEmptyMap);
                                    if (Intrinsics.areEqual(screenSession2.surface.getId(), "phone")) {
                                        ScreenMap screenMap = ScreenMap.INSTANCE;
                                        if (listComponent2 == null) {
                                            listEmptyList = CollectionsKt.emptyList();
                                        } else {
                                            listEmptyList = listComponent2;
                                        }
                                        jsonObjectJson = screenMap.json(screenSnapshot, listEmptyList);
                                        if (jsonObjectJson != null || (mapEmptyMap2 = MapsKt.mapOf(TuplesKt.to("screenMap", jsonObjectJson))) == null) {
                                            mapEmptyMap2 = MapsKt.emptyMap();
                                        }
                                    } else {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus3 = MapsKt.plus(mapPlus2, mapEmptyMap2);
                                    if (screenSnapshot.getChangedDuringRead()) {
                                        mapEmptyMap3 = MapsKt.mapOf(TuplesKt.to(AppsAfterTask.KEY_NOTE, JsonElementKt.JsonPrimitive(ToolResultsKt.getNOTE_CHANGED_DURING_READ())));
                                    } else {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus4 = MapsKt.plus(mapPlus3, mapEmptyMap3);
                                    opened = screenSnapshot.getOpened();
                                    if (opened != null || (mapEmptyMap4 = MapsKt.mapOf(TuplesKt.to("opened", screenSession2.openedJson(opened)))) == null) {
                                        mapEmptyMap4 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus5 = MapsKt.plus(mapPlus4, mapEmptyMap4);
                                    web = screenSnapshot.getWeb();
                                    if (web != null || (dialog = web.getDialog()) == null || (mapEmptyMap5 = MapsKt.mapOf(TuplesKt.to(DialogNavigator.NAME, ScreenSessionKt.dialogJson(dialog)))) == null) {
                                        mapEmptyMap5 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus6 = MapsKt.plus(mapPlus5, mapEmptyMap5);
                                    strQuality = screenSession2.quality(tree2);
                                    if (strQuality != null || (mapEmptyMap6 = MapsKt.mapOf(TuplesKt.to("treeQuality", JsonElementKt.JsonPrimitive(strQuality)))) == null) {
                                        mapEmptyMap6 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus7 = MapsKt.plus(mapPlus6, mapEmptyMap6);
                                    if (ocrStatus != null || (mapEmptyMap7 = MapsKt.mapOf(TuplesKt.to(OptionalModuleUtils.OCR, JsonElementKt.JsonPrimitive(ocrStatus)))) == null) {
                                        mapEmptyMap7 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus8 = MapsKt.plus(mapPlus7, mapEmptyMap7);
                                    captureError = screenSnapshot.getCaptureError();
                                    if (captureError != null || (mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("captureError", JsonElementKt.JsonPrimitive(captureError)), TuplesKt.to("hint", JsonElementKt.JsonPrimitive(ToolResultsKt.getHINT_DISPLAY_CAPTURE())))) == null) {
                                        strUnreadable = screenSession2.unreadable(screenSnapshot);
                                        if (strUnreadable == null) {
                                            strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                            if (strTreeHint != null) {
                                                mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                            } else {
                                                mapEmptyMap8 = MapsKt.emptyMap();
                                            }
                                        } else {
                                            list = listComponent2;
                                            if (list != null || list.isEmpty()) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (!z3) {
                                                strUnreadable = null;
                                            }
                                            if (strUnreadable != null || (mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("readable", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false))), TuplesKt.to("hint", JsonElementKt.JsonPrimitive(screenSession2.unreadableHint(screenSnapshot, tree2, ocrStatus))))) == null) {
                                                strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                                if (strTreeHint != null) {
                                                    mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                                } else {
                                                    mapEmptyMap8 = MapsKt.emptyMap();
                                                }
                                            }
                                        }
                                    }
                                    jsonObject = new JsonObject(MapsKt.plus(mapPlus8, mapEmptyMap8));
                                }
                                if (listComponent2 == null) {
                                    listEmptyList2 = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList2 = listComponent2;
                                }
                                strObservationText = ScreenSessionKt.observationText(screenSnapshot, listEmptyList2);
                                if (Intrinsics.areEqual(screenSession2.lastRead.invoke(), strObservationText)) {
                                    observationInterfaceRead = null;
                                } else {
                                    if (listComponent2 == null) {
                                        listComponent2 = CollectionsKt.emptyList();
                                    }
                                    observationInterfaceRead = screenSession2.interfaceRead(screenSnapshot, listComponent2);
                                }
                                observation = observationInterfaceRead;
                                if (!screenSession2.adaptiveVision && screenSession2.visionEnabled && tree2.getPoor()) {
                                    reason = tree2.getReason();
                                } else {
                                    reason = null;
                                }
                                str = reason;
                                if (screenSession2.visionEnabled || (screenSession2.adaptiveVision && str == null)) {
                                    i3 = 0;
                                } else {
                                    i3 = 1;
                                }
                                i4 = i3;
                                if (!(screenSession2.recordFrames && i4 == 0) && screenSession2.textOnlyDepth == 0 && !screenSnapshot.getProtected() && screenSnapshot.getCaptureError() == null) {
                                    try {
                                        try {
                                            ScreenPort screen3 = screenSession2.getScreen();
                                            c13322.L$0 = screenSession2;
                                            c13322.L$1 = toolExecution3;
                                            c13322.L$2 = screenSnapshot;
                                            c13322.L$3 = jsonObject;
                                            c13322.L$4 = strObservationText;
                                            c13322.L$5 = observation;
                                            c13322.L$6 = str;
                                            c13322.I$0 = next;
                                            c13322.I$1 = i4;
                                            c13322.label = 4;
                                            objScreenshotPng = screen3.screenshotPng(c13322);
                                            if (objScreenshotPng == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            str2 = strObservationText;
                                            i5 = next;
                                            jsonObject2 = jsonObject;
                                            toolExecution3 = toolExecution3;
                                            try {
                                                strObservationText = str2;
                                                int i8 = i5;
                                                bArr2 = (byte[]) objScreenshotPng;
                                                jsonObject = jsonObject2;
                                                next = i8;
                                                toolExecution5 = toolExecution3;
                                            } catch (Exception e) {
                                                e = e;
                                                AppAccessFallbackKt.rethrowAppAccess(e);
                                                strObservationText = str2;
                                                jsonObject = jsonObject2;
                                                next = i5;
                                                bArr2 = null;
                                                toolExecution5 = toolExecution3;
                                            }
                                            i6 = i4;
                                            toolExecution4 = toolExecution5;
                                            bArr = bArr2;
                                            screenSession3 = screenSession2;
                                        } catch (CancellationException e2) {
                                            throw e2;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        str2 = strObservationText;
                                        i5 = next;
                                        jsonObject2 = jsonObject;
                                        AppAccessFallbackKt.rethrowAppAccess(e);
                                        strObservationText = str2;
                                        jsonObject = jsonObject2;
                                        next = i5;
                                        bArr2 = null;
                                        toolExecution5 = toolExecution3;
                                        i6 = i4;
                                        toolExecution4 = toolExecution5;
                                        bArr = bArr2;
                                        screenSession3 = screenSession2;
                                        bArr3 = bArr;
                                        if (bArr3 == null) {
                                            bArr4 = null;
                                        } else {
                                            bArr4 = null;
                                        }
                                        bArr5 = bArr4;
                                        Observation observation2 = observation;
                                        screenSession3.shots.remember(new Recall(next, screenSession3.shots.getStep(), screenSnapshot.getPackageName(), bArr5, strObservationText));
                                        if (bArr5 != null) {
                                            if (i6 == 0) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                            }
                                            if (!z4) {
                                                bArr5 = null;
                                            }
                                        } else {
                                            bArr5 = null;
                                        }
                                        bArr6 = bArr5;
                                        if (str != null) {
                                            jsonObject = new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(str))));
                                        }
                                        JsonObject jsonObject3 = new JsonObject(MapsKt.plus(toolExecution4.getContent(), TuplesKt.to("screen", screenSession3.onSurface(jsonObject))));
                                        frame = toolExecution4.getFrame();
                                        if (frame == null) {
                                            bArr7 = frame;
                                        } else if (bArr3 == null) {
                                            bArr7 = null;
                                        }
                                        if (bArr6 != null) {
                                            images = toolExecution4.getImages();
                                        } else {
                                            images = toolExecution4.getImages();
                                        }
                                        List<byte[]> list3 = images;
                                        JsonArray first = ScreenJson.INSTANCE.elements(screenSnapshot, screenSession3.getModelElementsLimit()).getFirst();
                                        if (bArr6 != null) {
                                            imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                                        } else {
                                            imageIds = toolExecution4.getImageIds();
                                        }
                                        return ToolExecution.with$default(toolExecution4, jsonObject3, null, bArr7, list3, null, first, imageIds, null, null, 0L, 914, null).observing(observation2);
                                    }
                                } else {
                                    i6 = i4;
                                    toolExecution4 = toolExecution3;
                                    screenSession3 = screenSession2;
                                    bArr = null;
                                }
                                bArr3 = bArr;
                                if (bArr3 == null && screenSession3.visionEnabled) {
                                    bArr4 = bArr3;
                                } else {
                                    bArr4 = null;
                                }
                                bArr5 = bArr4;
                                Observation observation3 = observation;
                                screenSession3.shots.remember(new Recall(next, screenSession3.shots.getStep(), screenSnapshot.getPackageName(), bArr5, strObservationText));
                                if (bArr5 != null) {
                                    if (i6 == 0 && toolExecution4.getImages().isEmpty()) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        bArr5 = null;
                                    }
                                } else {
                                    bArr5 = null;
                                }
                                bArr6 = bArr5;
                                if (str != null) {
                                    jsonObject = new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(str))));
                                }
                                JsonObject jsonObject4 = new JsonObject(MapsKt.plus(toolExecution4.getContent(), TuplesKt.to("screen", screenSession3.onSurface(jsonObject))));
                                frame = toolExecution4.getFrame();
                                if (frame == null) {
                                    bArr7 = (bArr3 == null && screenSession3.recordFrames) ? bArr3 : null;
                                } else {
                                    bArr7 = frame;
                                }
                                if (bArr6 != null || (images = CollectionsKt.listOf(bArr6)) == null) {
                                    images = toolExecution4.getImages();
                                }
                                List<byte[]> list4 = images;
                                JsonArray first2 = ScreenJson.INSTANCE.elements(screenSnapshot, screenSession3.getModelElementsLimit()).getFirst();
                                if (bArr6 != null) {
                                    imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                                } else {
                                    imageIds = toolExecution4.getImageIds();
                                }
                                return ToolExecution.with$default(toolExecution4, jsonObject4, null, bArr7, list4, null, first2, imageIds, null, null, 0L, 914, null).observing(observation3);
                            } catch (Exception e4) {
                                e = e4;
                                r5 = toolExecution2;
                                AppAccessFallbackKt.rethrowAppAccess(e);
                                return r5;
                            }
                        } catch (CancellationException e5) {
                            throw e5;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        r5 = toolExecution;
                        AppAccessFallbackKt.rethrowAppAccess(e);
                        return r5;
                    }
                case 1:
                    ToolExecution toolExecution6 = (ToolExecution) c13322.L$1;
                    screenSession = (ScreenSession) c13322.L$0;
                    ResultKt.throwOnFailure(objScreenshotPng);
                    toolExecution2 = toolExecution6;
                    c13322.L$0 = screenSession;
                    c13322.L$1 = toolExecution2;
                    c13322.label = 2;
                    toolExecution2 = toolExecution2;
                    if (snapshot$default(screenSession, false, c13322, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    RefStabilizer refStabilizer2 = screenSession.stabilizer;
                    Intrinsics.checkNotNull(refStabilizer2);
                    latest = refStabilizer2.getLatest();
                    Intrinsics.checkNotNull(latest);
                    Set<String> set2 = screenSession.visible;
                    if (screenSession.chain.isEmpty()) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    screen = latest.getScreen();
                    c13322.L$0 = screenSession;
                    c13322.L$1 = toolExecution2;
                    c13322.L$2 = latest;
                    c13322.L$3 = screen;
                    c13322.I$0 = i;
                    c13322.label = 3;
                    tree = screenSession.readTree(screen, c13322);
                    if (tree == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot = screen;
                    ScreenSession screenSession5 = screenSession;
                    toolExecution3 = toolExecution2;
                    i2 = i;
                    modelSnapshot = latest;
                    screenSession2 = screenSession5;
                    TreeRead treeRead2 = (TreeRead) tree;
                    tree2 = treeRead2.getTree();
                    listComponent2 = treeRead2.component2();
                    ocrStatus = treeRead2.getOcrStatus();
                    next = screenSession2.shots.next();
                    if (screenSnapshot.getProtected()) {
                        screenSession2.shown = null;
                        screenSession2.chain.clear();
                        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "snapshotId", modelSnapshot.getSnapshotId());
                        JsonElementBuildersKt.put(jsonObjectBuilder2, ScreenFamily.APP_PLACE, screenSnapshot.getPackageName());
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "full", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "protected", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "hint", ToolResultsKt.getHINT_PROTECTED());
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "screenshotId", Boxing.boxInt(next));
                        jsonObject = jsonObjectBuilder2.build();
                    } else {
                        InterfaceUpdate interfaceUpdate2 = InterfaceUpdate.INSTANCE;
                        ModelSnapshot modelSnapshot3 = screenSession2.shown;
                        if (i2 != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        jsonObjectBetween = interfaceUpdate2.between(modelSnapshot3, modelSnapshot, z2, screenSession2.getModelElementsLimit());
                        screenSession2.shown = modelSnapshot;
                        if (Intrinsics.areEqual(jsonObjectBetween.get((Object) "full"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            screenSession2.chain.clear();
                        }
                        screenSession2.chain.add(modelSnapshot.getSnapshotId());
                        Map mapPlus9 = MapsKt.plus(jsonObjectBetween, TuplesKt.to("screenshotId", JsonElementKt.JsonPrimitive(Boxing.boxInt(next))));
                        if (listComponent2 != null) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        Map mapPlus10 = MapsKt.plus(mapPlus9, mapEmptyMap);
                        if (Intrinsics.areEqual(screenSession2.surface.getId(), "phone")) {
                            ScreenMap screenMap2 = ScreenMap.INSTANCE;
                            if (listComponent2 == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = listComponent2;
                            }
                            jsonObjectJson = screenMap2.json(screenSnapshot, listEmptyList);
                            if (jsonObjectJson != null) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            }
                        } else {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        }
                        Map mapPlus11 = MapsKt.plus(mapPlus10, mapEmptyMap2);
                        if (screenSnapshot.getChangedDuringRead()) {
                            mapEmptyMap3 = MapsKt.mapOf(TuplesKt.to(AppsAfterTask.KEY_NOTE, JsonElementKt.JsonPrimitive(ToolResultsKt.getNOTE_CHANGED_DURING_READ())));
                        } else {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        }
                        Map mapPlus12 = MapsKt.plus(mapPlus11, mapEmptyMap3);
                        opened = screenSnapshot.getOpened();
                        if (opened != null) {
                            mapEmptyMap4 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap4 = MapsKt.emptyMap();
                        }
                        Map mapPlus13 = MapsKt.plus(mapPlus12, mapEmptyMap4);
                        web = screenSnapshot.getWeb();
                        if (web != null) {
                            mapEmptyMap5 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap5 = MapsKt.emptyMap();
                        }
                        Map mapPlus14 = MapsKt.plus(mapPlus13, mapEmptyMap5);
                        strQuality = screenSession2.quality(tree2);
                        if (strQuality != null) {
                            mapEmptyMap6 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap6 = MapsKt.emptyMap();
                        }
                        Map mapPlus15 = MapsKt.plus(mapPlus14, mapEmptyMap6);
                        if (ocrStatus != null) {
                            mapEmptyMap7 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap7 = MapsKt.emptyMap();
                        }
                        Map mapPlus16 = MapsKt.plus(mapPlus15, mapEmptyMap7);
                        captureError = screenSnapshot.getCaptureError();
                        if (captureError != null) {
                            strUnreadable = screenSession2.unreadable(screenSnapshot);
                            if (strUnreadable == null) {
                                strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                if (strTreeHint != null) {
                                    mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                } else {
                                    mapEmptyMap8 = MapsKt.emptyMap();
                                }
                            } else {
                                list = listComponent2;
                                if (list != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    strUnreadable = null;
                                }
                                if (strUnreadable != null) {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                } else {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                }
                            }
                        } else {
                            strUnreadable = screenSession2.unreadable(screenSnapshot);
                            if (strUnreadable == null) {
                                strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                if (strTreeHint != null) {
                                    mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                } else {
                                    mapEmptyMap8 = MapsKt.emptyMap();
                                }
                            } else {
                                list = listComponent2;
                                if (list != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    strUnreadable = null;
                                }
                                if (strUnreadable != null) {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                } else {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                }
                            }
                        }
                        jsonObject = new JsonObject(MapsKt.plus(mapPlus16, mapEmptyMap8));
                    }
                    if (listComponent2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = listComponent2;
                    }
                    strObservationText = ScreenSessionKt.observationText(screenSnapshot, listEmptyList2);
                    if (Intrinsics.areEqual(screenSession2.lastRead.invoke(), strObservationText)) {
                        if (listComponent2 == null) {
                            listComponent2 = CollectionsKt.emptyList();
                        }
                        observationInterfaceRead = screenSession2.interfaceRead(screenSnapshot, listComponent2);
                    } else {
                        observationInterfaceRead = null;
                    }
                    observation = observationInterfaceRead;
                    if (!screenSession2.adaptiveVision) {
                        reason = null;
                    } else {
                        reason = null;
                    }
                    str = reason;
                    if (screenSession2.visionEnabled) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                    }
                    i4 = i3;
                    if (screenSession2.recordFrames) {
                        ScreenPort screen4 = screenSession2.getScreen();
                        c13322.L$0 = screenSession2;
                        c13322.L$1 = toolExecution3;
                        c13322.L$2 = screenSnapshot;
                        c13322.L$3 = jsonObject;
                        c13322.L$4 = strObservationText;
                        c13322.L$5 = observation;
                        c13322.L$6 = str;
                        c13322.I$0 = next;
                        c13322.I$1 = i4;
                        c13322.label = 4;
                        objScreenshotPng = screen4.screenshotPng(c13322);
                        if (objScreenshotPng == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = strObservationText;
                        i5 = next;
                        jsonObject2 = jsonObject;
                        toolExecution3 = toolExecution3;
                        strObservationText = str2;
                        int i9 = i5;
                        bArr2 = (byte[]) objScreenshotPng;
                        jsonObject = jsonObject2;
                        next = i9;
                        toolExecution5 = toolExecution3;
                        i6 = i4;
                        toolExecution4 = toolExecution5;
                        bArr = bArr2;
                        screenSession3 = screenSession2;
                    } else {
                        ScreenPort screen5 = screenSession2.getScreen();
                        c13322.L$0 = screenSession2;
                        c13322.L$1 = toolExecution3;
                        c13322.L$2 = screenSnapshot;
                        c13322.L$3 = jsonObject;
                        c13322.L$4 = strObservationText;
                        c13322.L$5 = observation;
                        c13322.L$6 = str;
                        c13322.I$0 = next;
                        c13322.I$1 = i4;
                        c13322.label = 4;
                        objScreenshotPng = screen5.screenshotPng(c13322);
                        if (objScreenshotPng == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = strObservationText;
                        i5 = next;
                        jsonObject2 = jsonObject;
                        toolExecution3 = toolExecution3;
                        strObservationText = str2;
                        int i10 = i5;
                        bArr2 = (byte[]) objScreenshotPng;
                        jsonObject = jsonObject2;
                        next = i10;
                        toolExecution5 = toolExecution3;
                        i6 = i4;
                        toolExecution4 = toolExecution5;
                        bArr = bArr2;
                        screenSession3 = screenSession2;
                    }
                    bArr3 = bArr;
                    if (bArr3 == null) {
                        bArr4 = null;
                    } else {
                        bArr4 = null;
                    }
                    bArr5 = bArr4;
                    Observation observation4 = observation;
                    screenSession3.shots.remember(new Recall(next, screenSession3.shots.getStep(), screenSnapshot.getPackageName(), bArr5, strObservationText));
                    if (bArr5 != null) {
                        if (i6 == 0) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        if (!z4) {
                            bArr5 = null;
                        }
                    } else {
                        bArr5 = null;
                    }
                    bArr6 = bArr5;
                    if (str != null) {
                        jsonObject = new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(str))));
                    }
                    JsonObject jsonObject5 = new JsonObject(MapsKt.plus(toolExecution4.getContent(), TuplesKt.to("screen", screenSession3.onSurface(jsonObject))));
                    frame = toolExecution4.getFrame();
                    if (frame == null) {
                        bArr7 = frame;
                    } else if (bArr3 == null) {
                        bArr7 = null;
                    }
                    if (bArr6 != null) {
                        images = toolExecution4.getImages();
                    } else {
                        images = toolExecution4.getImages();
                    }
                    List<byte[]> list5 = images;
                    JsonArray first3 = ScreenJson.INSTANCE.elements(screenSnapshot, screenSession3.getModelElementsLimit()).getFirst();
                    if (bArr6 != null) {
                        imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                    } else {
                        imageIds = toolExecution4.getImageIds();
                    }
                    return ToolExecution.with$default(toolExecution4, jsonObject5, null, bArr7, list5, null, first3, imageIds, null, null, 0L, 914, null).observing(observation4);
                case 2:
                    ToolExecution toolExecution7 = (ToolExecution) c13322.L$1;
                    screenSession = (ScreenSession) c13322.L$0;
                    ResultKt.throwOnFailure(objScreenshotPng);
                    toolExecution2 = toolExecution7;
                    RefStabilizer refStabilizer3 = screenSession.stabilizer;
                    Intrinsics.checkNotNull(refStabilizer3);
                    latest = refStabilizer3.getLatest();
                    Intrinsics.checkNotNull(latest);
                    Set<String> set3 = screenSession.visible;
                    if (screenSession.chain.isEmpty()) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    screen = latest.getScreen();
                    c13322.L$0 = screenSession;
                    c13322.L$1 = toolExecution2;
                    c13322.L$2 = latest;
                    c13322.L$3 = screen;
                    c13322.I$0 = i;
                    c13322.label = 3;
                    tree = screenSession.readTree(screen, c13322);
                    if (tree == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot = screen;
                    ScreenSession screenSession6 = screenSession;
                    toolExecution3 = toolExecution2;
                    i2 = i;
                    modelSnapshot = latest;
                    screenSession2 = screenSession6;
                    TreeRead treeRead3 = (TreeRead) tree;
                    tree2 = treeRead3.getTree();
                    listComponent2 = treeRead3.component2();
                    ocrStatus = treeRead3.getOcrStatus();
                    next = screenSession2.shots.next();
                    if (screenSnapshot.getProtected()) {
                        screenSession2.shown = null;
                        screenSession2.chain.clear();
                        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "snapshotId", modelSnapshot.getSnapshotId());
                        JsonElementBuildersKt.put(jsonObjectBuilder3, ScreenFamily.APP_PLACE, screenSnapshot.getPackageName());
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "full", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "protected", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "hint", ToolResultsKt.getHINT_PROTECTED());
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "screenshotId", Boxing.boxInt(next));
                        jsonObject = jsonObjectBuilder3.build();
                    } else {
                        InterfaceUpdate interfaceUpdate3 = InterfaceUpdate.INSTANCE;
                        ModelSnapshot modelSnapshot4 = screenSession2.shown;
                        if (i2 != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        jsonObjectBetween = interfaceUpdate3.between(modelSnapshot4, modelSnapshot, z2, screenSession2.getModelElementsLimit());
                        screenSession2.shown = modelSnapshot;
                        if (Intrinsics.areEqual(jsonObjectBetween.get((Object) "full"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            screenSession2.chain.clear();
                        }
                        screenSession2.chain.add(modelSnapshot.getSnapshotId());
                        Map mapPlus17 = MapsKt.plus(jsonObjectBetween, TuplesKt.to("screenshotId", JsonElementKt.JsonPrimitive(Boxing.boxInt(next))));
                        if (listComponent2 != null) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        Map mapPlus18 = MapsKt.plus(mapPlus17, mapEmptyMap);
                        if (Intrinsics.areEqual(screenSession2.surface.getId(), "phone")) {
                            ScreenMap screenMap3 = ScreenMap.INSTANCE;
                            if (listComponent2 == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = listComponent2;
                            }
                            jsonObjectJson = screenMap3.json(screenSnapshot, listEmptyList);
                            if (jsonObjectJson != null) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            }
                        } else {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        }
                        Map mapPlus19 = MapsKt.plus(mapPlus18, mapEmptyMap2);
                        if (screenSnapshot.getChangedDuringRead()) {
                            mapEmptyMap3 = MapsKt.mapOf(TuplesKt.to(AppsAfterTask.KEY_NOTE, JsonElementKt.JsonPrimitive(ToolResultsKt.getNOTE_CHANGED_DURING_READ())));
                        } else {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        }
                        Map mapPlus110 = MapsKt.plus(mapPlus19, mapEmptyMap3);
                        opened = screenSnapshot.getOpened();
                        if (opened != null) {
                            mapEmptyMap4 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap4 = MapsKt.emptyMap();
                        }
                        Map mapPlus111 = MapsKt.plus(mapPlus110, mapEmptyMap4);
                        web = screenSnapshot.getWeb();
                        if (web != null) {
                            mapEmptyMap5 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap5 = MapsKt.emptyMap();
                        }
                        Map mapPlus112 = MapsKt.plus(mapPlus111, mapEmptyMap5);
                        strQuality = screenSession2.quality(tree2);
                        if (strQuality != null) {
                            mapEmptyMap6 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap6 = MapsKt.emptyMap();
                        }
                        Map mapPlus113 = MapsKt.plus(mapPlus112, mapEmptyMap6);
                        if (ocrStatus != null) {
                            mapEmptyMap7 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap7 = MapsKt.emptyMap();
                        }
                        Map mapPlus114 = MapsKt.plus(mapPlus113, mapEmptyMap7);
                        captureError = screenSnapshot.getCaptureError();
                        if (captureError != null) {
                            strUnreadable = screenSession2.unreadable(screenSnapshot);
                            if (strUnreadable == null) {
                                strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                if (strTreeHint != null) {
                                    mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                } else {
                                    mapEmptyMap8 = MapsKt.emptyMap();
                                }
                            } else {
                                list = listComponent2;
                                if (list != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    strUnreadable = null;
                                }
                                if (strUnreadable != null) {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                } else {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                }
                            }
                        } else {
                            strUnreadable = screenSession2.unreadable(screenSnapshot);
                            if (strUnreadable == null) {
                                strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                if (strTreeHint != null) {
                                    mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                } else {
                                    mapEmptyMap8 = MapsKt.emptyMap();
                                }
                            } else {
                                list = listComponent2;
                                if (list != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    strUnreadable = null;
                                }
                                if (strUnreadable != null) {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                } else {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                }
                            }
                        }
                        jsonObject = new JsonObject(MapsKt.plus(mapPlus114, mapEmptyMap8));
                    }
                    if (listComponent2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = listComponent2;
                    }
                    strObservationText = ScreenSessionKt.observationText(screenSnapshot, listEmptyList2);
                    if (Intrinsics.areEqual(screenSession2.lastRead.invoke(), strObservationText)) {
                        if (listComponent2 == null) {
                            listComponent2 = CollectionsKt.emptyList();
                        }
                        observationInterfaceRead = screenSession2.interfaceRead(screenSnapshot, listComponent2);
                    } else {
                        observationInterfaceRead = null;
                    }
                    observation = observationInterfaceRead;
                    if (!screenSession2.adaptiveVision) {
                        reason = null;
                    } else {
                        reason = null;
                    }
                    str = reason;
                    if (screenSession2.visionEnabled) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                    }
                    i4 = i3;
                    if (screenSession2.recordFrames) {
                        ScreenPort screen6 = screenSession2.getScreen();
                        c13322.L$0 = screenSession2;
                        c13322.L$1 = toolExecution3;
                        c13322.L$2 = screenSnapshot;
                        c13322.L$3 = jsonObject;
                        c13322.L$4 = strObservationText;
                        c13322.L$5 = observation;
                        c13322.L$6 = str;
                        c13322.I$0 = next;
                        c13322.I$1 = i4;
                        c13322.label = 4;
                        objScreenshotPng = screen6.screenshotPng(c13322);
                        if (objScreenshotPng == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = strObservationText;
                        i5 = next;
                        jsonObject2 = jsonObject;
                        toolExecution3 = toolExecution3;
                        strObservationText = str2;
                        int i11 = i5;
                        bArr2 = (byte[]) objScreenshotPng;
                        jsonObject = jsonObject2;
                        next = i11;
                        toolExecution5 = toolExecution3;
                        i6 = i4;
                        toolExecution4 = toolExecution5;
                        bArr = bArr2;
                        screenSession3 = screenSession2;
                    } else {
                        ScreenPort screen7 = screenSession2.getScreen();
                        c13322.L$0 = screenSession2;
                        c13322.L$1 = toolExecution3;
                        c13322.L$2 = screenSnapshot;
                        c13322.L$3 = jsonObject;
                        c13322.L$4 = strObservationText;
                        c13322.L$5 = observation;
                        c13322.L$6 = str;
                        c13322.I$0 = next;
                        c13322.I$1 = i4;
                        c13322.label = 4;
                        objScreenshotPng = screen7.screenshotPng(c13322);
                        if (objScreenshotPng == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = strObservationText;
                        i5 = next;
                        jsonObject2 = jsonObject;
                        toolExecution3 = toolExecution3;
                        strObservationText = str2;
                        int i12 = i5;
                        bArr2 = (byte[]) objScreenshotPng;
                        jsonObject = jsonObject2;
                        next = i12;
                        toolExecution5 = toolExecution3;
                        i6 = i4;
                        toolExecution4 = toolExecution5;
                        bArr = bArr2;
                        screenSession3 = screenSession2;
                    }
                    bArr3 = bArr;
                    if (bArr3 == null) {
                        bArr4 = null;
                    } else {
                        bArr4 = null;
                    }
                    bArr5 = bArr4;
                    Observation observation5 = observation;
                    screenSession3.shots.remember(new Recall(next, screenSession3.shots.getStep(), screenSnapshot.getPackageName(), bArr5, strObservationText));
                    if (bArr5 != null) {
                        if (i6 == 0) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        if (!z4) {
                            bArr5 = null;
                        }
                    } else {
                        bArr5 = null;
                    }
                    bArr6 = bArr5;
                    if (str != null) {
                        jsonObject = new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(str))));
                    }
                    JsonObject jsonObject6 = new JsonObject(MapsKt.plus(toolExecution4.getContent(), TuplesKt.to("screen", screenSession3.onSurface(jsonObject))));
                    frame = toolExecution4.getFrame();
                    if (frame == null) {
                        bArr7 = frame;
                    } else if (bArr3 == null) {
                        bArr7 = null;
                    }
                    if (bArr6 != null) {
                        images = toolExecution4.getImages();
                    } else {
                        images = toolExecution4.getImages();
                    }
                    List<byte[]> list6 = images;
                    JsonArray first4 = ScreenJson.INSTANCE.elements(screenSnapshot, screenSession3.getModelElementsLimit()).getFirst();
                    if (bArr6 != null) {
                        imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                    } else {
                        imageIds = toolExecution4.getImageIds();
                    }
                    return ToolExecution.with$default(toolExecution4, jsonObject6, null, bArr7, list6, null, first4, imageIds, null, null, 0L, 914, null).observing(observation5);
                case 3:
                    i2 = c13322.I$0;
                    ScreenSnapshot screenSnapshot2 = (ScreenSnapshot) c13322.L$3;
                    ModelSnapshot modelSnapshot5 = (ModelSnapshot) c13322.L$2;
                    ToolExecution toolExecution8 = (ToolExecution) c13322.L$1;
                    ScreenSession screenSession7 = (ScreenSession) c13322.L$0;
                    ResultKt.throwOnFailure(objScreenshotPng);
                    tree = objScreenshotPng;
                    screenSnapshot = screenSnapshot2;
                    toolExecution3 = toolExecution8;
                    modelSnapshot = modelSnapshot5;
                    screenSession2 = screenSession7;
                    TreeRead treeRead4 = (TreeRead) tree;
                    tree2 = treeRead4.getTree();
                    listComponent2 = treeRead4.component2();
                    ocrStatus = treeRead4.getOcrStatus();
                    next = screenSession2.shots.next();
                    if (screenSnapshot.getProtected()) {
                        screenSession2.shown = null;
                        screenSession2.chain.clear();
                        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder4, "snapshotId", modelSnapshot.getSnapshotId());
                        JsonElementBuildersKt.put(jsonObjectBuilder4, ScreenFamily.APP_PLACE, screenSnapshot.getPackageName());
                        JsonElementBuildersKt.put(jsonObjectBuilder4, "full", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(jsonObjectBuilder4, "protected", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder4, "hint", ToolResultsKt.getHINT_PROTECTED());
                        JsonElementBuildersKt.put(jsonObjectBuilder4, "screenshotId", Boxing.boxInt(next));
                        jsonObject = jsonObjectBuilder4.build();
                    } else {
                        InterfaceUpdate interfaceUpdate4 = InterfaceUpdate.INSTANCE;
                        ModelSnapshot modelSnapshot6 = screenSession2.shown;
                        if (i2 != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        jsonObjectBetween = interfaceUpdate4.between(modelSnapshot6, modelSnapshot, z2, screenSession2.getModelElementsLimit());
                        screenSession2.shown = modelSnapshot;
                        if (Intrinsics.areEqual(jsonObjectBetween.get((Object) "full"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            screenSession2.chain.clear();
                        }
                        screenSession2.chain.add(modelSnapshot.getSnapshotId());
                        Map mapPlus115 = MapsKt.plus(jsonObjectBetween, TuplesKt.to("screenshotId", JsonElementKt.JsonPrimitive(Boxing.boxInt(next))));
                        if (listComponent2 != null) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        Map mapPlus116 = MapsKt.plus(mapPlus115, mapEmptyMap);
                        if (Intrinsics.areEqual(screenSession2.surface.getId(), "phone")) {
                            ScreenMap screenMap4 = ScreenMap.INSTANCE;
                            if (listComponent2 == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = listComponent2;
                            }
                            jsonObjectJson = screenMap4.json(screenSnapshot, listEmptyList);
                            if (jsonObjectJson != null) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            }
                        } else {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        }
                        Map mapPlus117 = MapsKt.plus(mapPlus116, mapEmptyMap2);
                        if (screenSnapshot.getChangedDuringRead()) {
                            mapEmptyMap3 = MapsKt.mapOf(TuplesKt.to(AppsAfterTask.KEY_NOTE, JsonElementKt.JsonPrimitive(ToolResultsKt.getNOTE_CHANGED_DURING_READ())));
                        } else {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        }
                        Map mapPlus118 = MapsKt.plus(mapPlus117, mapEmptyMap3);
                        opened = screenSnapshot.getOpened();
                        if (opened != null) {
                            mapEmptyMap4 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap4 = MapsKt.emptyMap();
                        }
                        Map mapPlus119 = MapsKt.plus(mapPlus118, mapEmptyMap4);
                        web = screenSnapshot.getWeb();
                        if (web != null) {
                            mapEmptyMap5 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap5 = MapsKt.emptyMap();
                        }
                        Map mapPlus1110 = MapsKt.plus(mapPlus119, mapEmptyMap5);
                        strQuality = screenSession2.quality(tree2);
                        if (strQuality != null) {
                            mapEmptyMap6 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap6 = MapsKt.emptyMap();
                        }
                        Map mapPlus1111 = MapsKt.plus(mapPlus1110, mapEmptyMap6);
                        if (ocrStatus != null) {
                            mapEmptyMap7 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap7 = MapsKt.emptyMap();
                        }
                        Map mapPlus1112 = MapsKt.plus(mapPlus1111, mapEmptyMap7);
                        captureError = screenSnapshot.getCaptureError();
                        if (captureError != null) {
                            strUnreadable = screenSession2.unreadable(screenSnapshot);
                            if (strUnreadable == null) {
                                strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                if (strTreeHint != null) {
                                    mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                } else {
                                    mapEmptyMap8 = MapsKt.emptyMap();
                                }
                            } else {
                                list = listComponent2;
                                if (list != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    strUnreadable = null;
                                }
                                if (strUnreadable != null) {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                } else {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                }
                            }
                        } else {
                            strUnreadable = screenSession2.unreadable(screenSnapshot);
                            if (strUnreadable == null) {
                                strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                if (strTreeHint != null) {
                                    mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                } else {
                                    mapEmptyMap8 = MapsKt.emptyMap();
                                }
                            } else {
                                list = listComponent2;
                                if (list != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    strUnreadable = null;
                                }
                                if (strUnreadable != null) {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                } else {
                                    strTreeHint = screenSession2.treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                }
                            }
                        }
                        jsonObject = new JsonObject(MapsKt.plus(mapPlus1112, mapEmptyMap8));
                    }
                    if (listComponent2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = listComponent2;
                    }
                    strObservationText = ScreenSessionKt.observationText(screenSnapshot, listEmptyList2);
                    if (Intrinsics.areEqual(screenSession2.lastRead.invoke(), strObservationText)) {
                        if (listComponent2 == null) {
                            listComponent2 = CollectionsKt.emptyList();
                        }
                        observationInterfaceRead = screenSession2.interfaceRead(screenSnapshot, listComponent2);
                    } else {
                        observationInterfaceRead = null;
                    }
                    observation = observationInterfaceRead;
                    if (!screenSession2.adaptiveVision) {
                        reason = null;
                    } else {
                        reason = null;
                    }
                    str = reason;
                    if (screenSession2.visionEnabled) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                    }
                    i4 = i3;
                    if (screenSession2.recordFrames) {
                        ScreenPort screen8 = screenSession2.getScreen();
                        c13322.L$0 = screenSession2;
                        c13322.L$1 = toolExecution3;
                        c13322.L$2 = screenSnapshot;
                        c13322.L$3 = jsonObject;
                        c13322.L$4 = strObservationText;
                        c13322.L$5 = observation;
                        c13322.L$6 = str;
                        c13322.I$0 = next;
                        c13322.I$1 = i4;
                        c13322.label = 4;
                        objScreenshotPng = screen8.screenshotPng(c13322);
                        if (objScreenshotPng == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = strObservationText;
                        i5 = next;
                        jsonObject2 = jsonObject;
                        toolExecution3 = toolExecution3;
                        strObservationText = str2;
                        int i13 = i5;
                        bArr2 = (byte[]) objScreenshotPng;
                        jsonObject = jsonObject2;
                        next = i13;
                        toolExecution5 = toolExecution3;
                        i6 = i4;
                        toolExecution4 = toolExecution5;
                        bArr = bArr2;
                        screenSession3 = screenSession2;
                    } else {
                        ScreenPort screen9 = screenSession2.getScreen();
                        c13322.L$0 = screenSession2;
                        c13322.L$1 = toolExecution3;
                        c13322.L$2 = screenSnapshot;
                        c13322.L$3 = jsonObject;
                        c13322.L$4 = strObservationText;
                        c13322.L$5 = observation;
                        c13322.L$6 = str;
                        c13322.I$0 = next;
                        c13322.I$1 = i4;
                        c13322.label = 4;
                        objScreenshotPng = screen9.screenshotPng(c13322);
                        if (objScreenshotPng == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = strObservationText;
                        i5 = next;
                        jsonObject2 = jsonObject;
                        toolExecution3 = toolExecution3;
                        strObservationText = str2;
                        int i14 = i5;
                        bArr2 = (byte[]) objScreenshotPng;
                        jsonObject = jsonObject2;
                        next = i14;
                        toolExecution5 = toolExecution3;
                        i6 = i4;
                        toolExecution4 = toolExecution5;
                        bArr = bArr2;
                        screenSession3 = screenSession2;
                    }
                    bArr3 = bArr;
                    if (bArr3 == null) {
                        bArr4 = null;
                    } else {
                        bArr4 = null;
                    }
                    bArr5 = bArr4;
                    Observation observation6 = observation;
                    screenSession3.shots.remember(new Recall(next, screenSession3.shots.getStep(), screenSnapshot.getPackageName(), bArr5, strObservationText));
                    if (bArr5 != null) {
                        if (i6 == 0) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        if (!z4) {
                            bArr5 = null;
                        }
                    } else {
                        bArr5 = null;
                    }
                    bArr6 = bArr5;
                    if (str != null) {
                        jsonObject = new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(str))));
                    }
                    JsonObject jsonObject7 = new JsonObject(MapsKt.plus(toolExecution4.getContent(), TuplesKt.to("screen", screenSession3.onSurface(jsonObject))));
                    frame = toolExecution4.getFrame();
                    if (frame == null) {
                        bArr7 = frame;
                    } else if (bArr3 == null) {
                        bArr7 = null;
                    }
                    if (bArr6 != null) {
                        images = toolExecution4.getImages();
                    } else {
                        images = toolExecution4.getImages();
                    }
                    List<byte[]> list7 = images;
                    JsonArray first5 = ScreenJson.INSTANCE.elements(screenSnapshot, screenSession3.getModelElementsLimit()).getFirst();
                    if (bArr6 != null) {
                        imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                    } else {
                        imageIds = toolExecution4.getImageIds();
                    }
                    return ToolExecution.with$default(toolExecution4, jsonObject7, null, bArr7, list7, null, first5, imageIds, null, null, 0L, 914, null).observing(observation6);
                case 4:
                    i4 = c13322.I$1;
                    i5 = c13322.I$0;
                    str = (String) c13322.L$6;
                    observation = (Observation) c13322.L$5;
                    str2 = (String) c13322.L$4;
                    jsonObject2 = (JsonObject) c13322.L$3;
                    screenSnapshot = (ScreenSnapshot) c13322.L$2;
                    toolExecution3 = (ToolExecution) c13322.L$1;
                    screenSession2 = (ScreenSession) c13322.L$0;
                    try {
                        ResultKt.throwOnFailure(objScreenshotPng);
                        toolExecution3 = toolExecution3;
                        strObservationText = str2;
                        int i15 = i5;
                        bArr2 = (byte[]) objScreenshotPng;
                        jsonObject = jsonObject2;
                        next = i15;
                        toolExecution5 = toolExecution3;
                    } catch (CancellationException e7) {
                        throw e7;
                    } catch (Exception e8) {
                        e = e8;
                        AppAccessFallbackKt.rethrowAppAccess(e);
                        strObservationText = str2;
                        jsonObject = jsonObject2;
                        next = i5;
                        bArr2 = null;
                        toolExecution5 = toolExecution3;
                        i6 = i4;
                        toolExecution4 = toolExecution5;
                        bArr = bArr2;
                        screenSession3 = screenSession2;
                        bArr3 = bArr;
                        if (bArr3 == null) {
                            bArr4 = null;
                        } else {
                            bArr4 = null;
                        }
                        bArr5 = bArr4;
                        Observation observation7 = observation;
                        screenSession3.shots.remember(new Recall(next, screenSession3.shots.getStep(), screenSnapshot.getPackageName(), bArr5, strObservationText));
                        if (bArr5 != null) {
                            if (i6 == 0) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            if (!z4) {
                                bArr5 = null;
                            }
                        } else {
                            bArr5 = null;
                        }
                        bArr6 = bArr5;
                        if (str != null) {
                            jsonObject = new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(str))));
                        }
                        JsonObject jsonObject8 = new JsonObject(MapsKt.plus(toolExecution4.getContent(), TuplesKt.to("screen", screenSession3.onSurface(jsonObject))));
                        frame = toolExecution4.getFrame();
                        if (frame == null) {
                            bArr7 = frame;
                        } else if (bArr3 == null) {
                            bArr7 = null;
                        }
                        if (bArr6 != null) {
                            images = toolExecution4.getImages();
                        } else {
                            images = toolExecution4.getImages();
                        }
                        List<byte[]> list8 = images;
                        JsonArray first6 = ScreenJson.INSTANCE.elements(screenSnapshot, screenSession3.getModelElementsLimit()).getFirst();
                        if (bArr6 != null) {
                            imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                        } else {
                            imageIds = toolExecution4.getImageIds();
                        }
                        return ToolExecution.with$default(toolExecution4, jsonObject8, null, bArr7, list8, null, first6, imageIds, null, null, 0L, 914, null).observing(observation7);
                    }
                    i6 = i4;
                    toolExecution4 = toolExecution5;
                    bArr = bArr2;
                    screenSession3 = screenSession2;
                    bArr3 = bArr;
                    if (bArr3 == null) {
                        bArr4 = null;
                    } else {
                        bArr4 = null;
                    }
                    bArr5 = bArr4;
                    Observation observation8 = observation;
                    screenSession3.shots.remember(new Recall(next, screenSession3.shots.getStep(), screenSnapshot.getPackageName(), bArr5, strObservationText));
                    if (bArr5 != null) {
                        if (i6 == 0) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        if (!z4) {
                            bArr5 = null;
                        }
                    } else {
                        bArr5 = null;
                    }
                    bArr6 = bArr5;
                    if (str != null) {
                        jsonObject = new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(str))));
                    }
                    JsonObject jsonObject9 = new JsonObject(MapsKt.plus(toolExecution4.getContent(), TuplesKt.to("screen", screenSession3.onSurface(jsonObject))));
                    frame = toolExecution4.getFrame();
                    if (frame == null) {
                        bArr7 = frame;
                    } else if (bArr3 == null) {
                        bArr7 = null;
                    }
                    if (bArr6 != null) {
                        images = toolExecution4.getImages();
                    } else {
                        images = toolExecution4.getImages();
                    }
                    List<byte[]> list9 = images;
                    JsonArray first7 = ScreenJson.INSTANCE.elements(screenSnapshot, screenSession3.getModelElementsLimit()).getFirst();
                    if (bArr6 != null) {
                        imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                    } else {
                        imageIds = toolExecution4.getImageIds();
                    }
                    return ToolExecution.with$default(toolExecution4, jsonObject9, null, bArr7, list9, null, first7, imageIds, null, null, 0L, 914, null).observing(observation8);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e9) {
            throw e9;
        } catch (Exception e10) {
            e = e10;
            r5 = i7;
        }
    }

    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R(\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/uistate/ScreenSession$EffectProbe;", "", "before", "Lcom/mibot/core/uistate/ScreenSnapshot;", "frame", "Lcom/mibot/core/visual/FrameGrid;", "<init>", "(Lcom/mibot/core/uistate/ScreenSnapshot;Lcom/mibot/core/visual/FrameGrid;)V", "value", "getBefore", "()Lcom/mibot/core/uistate/ScreenSnapshot;", "setBefore$core", "(Lcom/mibot/core/uistate/ScreenSnapshot;)V", "getFrame", "()Lcom/mibot/core/visual/FrameGrid;", "setFrame$core", "(Lcom/mibot/core/visual/FrameGrid;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EffectProbe {
        private ScreenSnapshot before;
        private FrameGrid frame;

        public EffectProbe(ScreenSnapshot before, FrameGrid frame) {
            this.before = before;
            this.frame = frame;
        }

        public final ScreenSnapshot getBefore() {
            return this.before;
        }

        public final void setBefore$core(ScreenSnapshot screenSnapshot) {
            this.before = screenSnapshot;
        }

        public final FrameGrid getFrame() {
            return this.frame;
        }

        public final void setFrame$core(FrameGrid frameGrid) {
            this.frame = frameGrid;
        }
    }

    public final void probeDone() {
        this.pendingProbe = null;
    }

    public final Object reprobe(Continuation<? super Unit> continuation) {
        EffectProbe p = this.pendingProbe;
        if (p == null) {
            return Unit.INSTANCE;
        }
        this.stale = true;
        return TimeoutKt.withTimeoutOrNull(1000L, new C13242(p, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$reprobe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession$reprobe$2", f = "ScreenSession.kt", i = {}, l = {354, 354}, m = "invokeSuspend", n = {}, s = {})
    static final class C13242 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EffectProbe $p;
        Object L$0;
        int label;
        final /* synthetic */ ScreenSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13242(EffectProbe effectProbe, ScreenSession screenSession, Continuation<? super C13242> continuation) {
            super(2, continuation);
            this.$p = effectProbe;
            this.this$0 = screenSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13242(this.$p, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13242) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0055 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x0056  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Exception {
            EffectProbe effectProbe;
            EffectProbe effectProbe2;
            Object objGrid;
            EffectProbe effectProbe3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    EffectProbe effectProbe4 = this.$p;
                    this.L$0 = effectProbe4;
                    this.label = 1;
                    Object objPeek = this.this$0.peek(this);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objPeek;
                    effectProbe = effectProbe4;
                    effectProbe.setBefore$core((ScreenSnapshot) $result);
                    effectProbe2 = this.$p;
                    this.L$0 = effectProbe2;
                    this.label = 2;
                    objGrid = this.this$0.grid(this);
                    if (objGrid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    effectProbe3 = effectProbe2;
                    $result = objGrid;
                    effectProbe3.setFrame$core((FrameGrid) $result);
                    return Unit.INSTANCE;
                case 1:
                    EffectProbe effectProbe5 = (EffectProbe) this.L$0;
                    ResultKt.throwOnFailure($result);
                    effectProbe = effectProbe5;
                    effectProbe.setBefore$core((ScreenSnapshot) $result);
                    effectProbe2 = this.$p;
                    this.L$0 = effectProbe2;
                    this.label = 2;
                    objGrid = this.this$0.grid(this);
                    if (objGrid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    effectProbe3 = effectProbe2;
                    $result = objGrid;
                    effectProbe3.setFrame$core((FrameGrid) $result);
                    return Unit.INSTANCE;
                case 2:
                    effectProbe3 = (EffectProbe) this.L$0;
                    ResultKt.throwOnFailure($result);
                    effectProbe3.setFrame$core((FrameGrid) $result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void clearPrimed() {
        this.primed = null;
    }

    public static /* synthetic */ Object probe$default(ScreenSession screenSession, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return screenSession.probe(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object probe(String snapshotId, Continuation<? super EffectProbe> continuation) {
        C13221 c13221;
        ScreenSession screenSession;
        ScreenSnapshot ready;
        Ref.ObjectRef before;
        Ref.ObjectRef before2;
        ScreenSnapshot ready2;
        Ref.ObjectRef frame;
        if (continuation instanceof C13221) {
            c13221 = (C13221) continuation;
            if ((c13221.label & Integer.MIN_VALUE) != 0) {
                c13221.label -= Integer.MIN_VALUE;
            } else {
                c13221 = new C13221(continuation);
            }
        } else {
            c13221 = new C13221(continuation);
        }
        Object $result = c13221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13221.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                screenSession = this;
                Pair<String, ScreenSnapshot> pair = screenSession.primed;
                if (pair == null) {
                    ready = null;
                } else {
                    if (!Intrinsics.areEqual(pair.getFirst(), snapshotId)) {
                        pair = null;
                    }
                    if (pair != null) {
                        ready = pair.getSecond();
                    } else {
                        ready = null;
                    }
                }
                screenSession.primed = null;
                if (ready != null) {
                    Ref.ObjectRef frame2 = new Ref.ObjectRef();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(frame2, screenSession, null);
                    c13221.L$0 = screenSession;
                    c13221.L$1 = ready;
                    c13221.L$2 = frame2;
                    c13221.label = 1;
                    if (TimeoutKt.withTimeoutOrNull(1000L, anonymousClass2, c13221) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ready2 = ready;
                    frame = frame2;
                    EffectProbe it = new EffectProbe(ready2, (FrameGrid) frame.element);
                    screenSession.pendingProbe = it;
                    return it;
                }
                Ref.ObjectRef before3 = new Ref.ObjectRef();
                Ref.ObjectRef frame3 = new Ref.ObjectRef();
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(before3, screenSession, frame3, null);
                c13221.L$0 = screenSession;
                c13221.L$1 = before3;
                c13221.L$2 = frame3;
                c13221.label = 2;
                if (TimeoutKt.withTimeoutOrNull(1000L, anonymousClass4, c13221) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                before = before3;
                before2 = frame3;
                EffectProbe it2 = new EffectProbe((ScreenSnapshot) before.element, (FrameGrid) before2.element);
                screenSession.pendingProbe = it2;
                return it2;
            case 1:
                frame = (Ref.ObjectRef) c13221.L$2;
                ready2 = (ScreenSnapshot) c13221.L$1;
                screenSession = (ScreenSession) c13221.L$0;
                ResultKt.throwOnFailure($result);
                EffectProbe it3 = new EffectProbe(ready2, (FrameGrid) frame.element);
                screenSession.pendingProbe = it3;
                return it3;
            case 2:
                before2 = (Ref.ObjectRef) c13221.L$2;
                before = (Ref.ObjectRef) c13221.L$1;
                screenSession = (ScreenSession) c13221.L$0;
                ResultKt.throwOnFailure($result);
                EffectProbe it4 = new EffectProbe((ScreenSnapshot) before.element, (FrameGrid) before2.element);
                screenSession.pendingProbe = it4;
                return it4;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$probe$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession$probe$2", f = "ScreenSession.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<FrameGrid> $frame;
        Object L$0;
        int label;
        final /* synthetic */ ScreenSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.ObjectRef<FrameGrid> objectRef, ScreenSession screenSession, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$frame = objectRef;
            this.this$0 = screenSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$frame, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Ref.ObjectRef<FrameGrid> objectRef;
            T t;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    objectRef = this.$frame;
                    this.L$0 = objectRef;
                    this.label = 1;
                    Object objGrid = this.this$0.grid(this);
                    if (objGrid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    t = objGrid;
                    break;
                case 1:
                    Ref.ObjectRef<FrameGrid> objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objectRef = objectRef2;
                    t = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef.element = t;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$probe$4, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession$probe$4", f = "ScreenSession.kt", i = {}, l = {376, 376}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<ScreenSnapshot> $before;
        final /* synthetic */ Ref.ObjectRef<FrameGrid> $frame;
        Object L$0;
        int label;
        final /* synthetic */ ScreenSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Ref.ObjectRef<ScreenSnapshot> objectRef, ScreenSession screenSession, Ref.ObjectRef<FrameGrid> objectRef2, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$before = objectRef;
            this.this$0 = screenSession;
            this.$frame = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$before, this.this$0, this.$frame, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0052 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x0053  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            T t;
            Ref.ObjectRef<ScreenSnapshot> objectRef;
            Ref.ObjectRef<FrameGrid> objectRef2;
            Object objGrid;
            Ref.ObjectRef<FrameGrid> objectRef3;
            T t2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Ref.ObjectRef<ScreenSnapshot> objectRef4 = this.$before;
                    this.L$0 = objectRef4;
                    this.label = 1;
                    Object objPeek = this.this$0.peek(this);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    t = objPeek;
                    objectRef = objectRef4;
                    objectRef.element = t;
                    objectRef2 = this.$frame;
                    this.L$0 = objectRef2;
                    this.label = 2;
                    objGrid = this.this$0.grid(this);
                    if (objGrid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef3 = objectRef2;
                    t2 = objGrid;
                    objectRef3.element = t2;
                    return Unit.INSTANCE;
                case 1:
                    Ref.ObjectRef<ScreenSnapshot> objectRef5 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objectRef = objectRef5;
                    t = obj;
                    objectRef.element = t;
                    objectRef2 = this.$frame;
                    this.L$0 = objectRef2;
                    this.label = 2;
                    objGrid = this.this$0.grid(this);
                    if (objGrid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef3 = objectRef2;
                    t2 = objGrid;
                    objectRef3.element = t2;
                    return Unit.INSTANCE;
                case 2:
                    objectRef3 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t2 = obj;
                    objectRef3.element = t2;
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object grid(Continuation<? super FrameGrid> continuation) throws Exception {
        C13191 c13191;
        Object objFrameGrid;
        if (continuation instanceof C13191) {
            c13191 = (C13191) continuation;
            if ((c13191.label & Integer.MIN_VALUE) != 0) {
                c13191.label -= Integer.MIN_VALUE;
            } else {
                c13191 = new C13191(continuation);
            }
        } else {
            c13191 = new C13191(continuation);
        }
        Object $result = c13191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13191.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    ScreenPort screen = getScreen();
                    c13191.label = 1;
                    objFrameGrid = screen.frameGrid(c13191);
                    return objFrameGrid == coroutine_suspended ? coroutine_suspended : (FrameGrid) objFrameGrid;
                } catch (CancellationException e$iv) {
                    throw e$iv;
                } catch (Exception e) {
                    e$iv = e;
                    AppAccessFallbackKt.rethrowAppAccess(e$iv);
                    return null;
                }
            case 1:
                try {
                    ResultKt.throwOnFailure($result);
                    objFrameGrid = $result;
                } catch (CancellationException e$iv2) {
                    throw e$iv2;
                } catch (Exception e2) {
                    e$iv = e2;
                    AppAccessFallbackKt.rethrowAppAccess(e$iv);
                    return null;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0136  */
    /* JADX WARN: Code duplicated, block: B:49:0x013b  */
    /* JADX WARN: Code duplicated, block: B:50:0x013d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0162  */
    /* JADX WARN: Code duplicated, block: B:54:0x0165  */
    /* JADX WARN: Code duplicated, block: B:56:0x0169  */
    /* JADX WARN: Code duplicated, block: B:57:0x016c  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x01af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x021e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, com.mibot.core.uistate.ActionEffect] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object withEffect(ToolExecution toolExecution, EffectProbe effectProbe, Verb verb, int i, UiElement uiElement, List<Integer> list, String str, Continuation<? super ToolExecution> continuation) {
        C13291 c13291;
        ScreenSession screenSession;
        EffectProbe effectProbe2;
        List<Integer> list2;
        Verb verb2;
        UiElement uiElement2;
        JsonObject content;
        JsonObject jsonObject;
        String content2;
        boolean z;
        boolean z2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        boolean z3;
        boolean z4;
        C13302 c13302;
        JsonObject jsonObject2;
        JsonObject jsonObject3;
        ToolExecution toolExecution2;
        ActionEffect actionEffectCopy$default;
        int i2;
        String str2;
        boolean z5;
        Map mapEmptyMap;
        Map mapEmptyMap2;
        TreeQuality quality;
        if (continuation instanceof C13291) {
            c13291 = (C13291) continuation;
            if ((c13291.label & Integer.MIN_VALUE) != 0) {
                c13291.label -= Integer.MIN_VALUE;
            } else {
                c13291 = new C13291(continuation);
            }
        } else {
            c13291 = new C13291(continuation);
        }
        Object obj = c13291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13291.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                screenSession = this;
                effectProbe2 = effectProbe;
                list2 = list;
                verb2 = verb;
                uiElement2 = uiElement;
                content = toolExecution.getContent();
                Object obj2 = content.get("opened");
                JsonObject jsonObject4 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                Boolean changed = toolExecution.getChanged();
                Object obj3 = content.get(UntilOutcome.APP_SWITCHED);
                JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                String content3 = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
                boolean zAreEqual = Intrinsics.areEqual(content.get("verification"), JsonElementKt.JsonPrimitive("match"));
                boolean zAreEqual2 = Intrinsics.areEqual(content.get("settled"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)));
                if (jsonObject4 != null) {
                    jsonObject = jsonObject4;
                    JsonObject jsonObject5 = Intrinsics.areEqual(jsonObject4.get((Object) "onUserScreen"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))) ? jsonObject : null;
                    if (jsonObject5 != null) {
                        Object obj4 = jsonObject5.get((Object) MainScreenWatch.KEY_PACKAGE);
                        JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                        content2 = jsonPrimitive2 != null ? jsonPrimitive2.getContent() : null;
                    }
                    PortFacts portFacts = new PortFacts(changed, content3, zAreEqual, zAreEqual2, content2);
                    if (toolExecution.getChanged() == null || content.containsKey((Object) "settled")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (screenSession.reads > i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objectRef = new Ref.ObjectRef();
                    objectRef.element = withEffect$judge(verb2, effectProbe2, portFacts, list2, uiElement2, str, content, null, null);
                    objectRef2 = new Ref.ObjectRef();
                    if (z2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    c13302 = new C13302(z3, z4, screenSession, objectRef2, effectProbe2, objectRef, verb2, portFacts, list2, uiElement2, str, content, null);
                    c13291.L$0 = screenSession;
                    c13291.L$1 = toolExecution;
                    c13291.L$2 = effectProbe2;
                    c13291.L$3 = verb2;
                    c13291.L$4 = uiElement2;
                    c13291.L$5 = list2;
                    c13291.L$6 = content;
                    jsonObject2 = jsonObject;
                    c13291.L$7 = jsonObject2;
                    c13291.L$8 = objectRef;
                    c13291.L$9 = objectRef2;
                    c13291.label = 1;
                    if (TimeoutKt.withTimeoutOrNull(2500L, c13302, c13291) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jsonObject3 = jsonObject2;
                    toolExecution2 = toolExecution;
                } else {
                    jsonObject = jsonObject4;
                }
                content2 = null;
                PortFacts portFacts2 = new PortFacts(changed, content3, zAreEqual, zAreEqual2, content2);
                if (toolExecution.getChanged() == null) {
                    z = true;
                } else {
                    z = true;
                }
                if (screenSession.reads > i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objectRef = new Ref.ObjectRef();
                objectRef.element = withEffect$judge(verb2, effectProbe2, portFacts2, list2, uiElement2, str, content, null, null);
                objectRef2 = new Ref.ObjectRef();
                if (z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c13302 = new C13302(z3, z4, screenSession, objectRef2, effectProbe2, objectRef, verb2, portFacts2, list2, uiElement2, str, content, null);
                c13291.L$0 = screenSession;
                c13291.L$1 = toolExecution;
                c13291.L$2 = effectProbe2;
                c13291.L$3 = verb2;
                c13291.L$4 = uiElement2;
                c13291.L$5 = list2;
                c13291.L$6 = content;
                jsonObject2 = jsonObject;
                c13291.L$7 = jsonObject2;
                c13291.L$8 = objectRef;
                c13291.L$9 = objectRef2;
                c13291.label = 1;
                if (TimeoutKt.withTimeoutOrNull(2500L, c13302, c13291) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jsonObject3 = jsonObject2;
                toolExecution2 = toolExecution;
                break;
            case 1:
                objectRef2 = (Ref.ObjectRef) c13291.L$9;
                objectRef = (Ref.ObjectRef) c13291.L$8;
                jsonObject3 = (JsonObject) c13291.L$7;
                content = (JsonObject) c13291.L$6;
                list2 = (List) c13291.L$5;
                uiElement2 = (UiElement) c13291.L$4;
                verb2 = (Verb) c13291.L$3;
                effectProbe2 = (EffectProbe) c13291.L$2;
                ToolExecution toolExecution3 = (ToolExecution) c13291.L$1;
                screenSession = (ScreenSession) c13291.L$0;
                ResultKt.throwOnFailure(obj);
                toolExecution2 = toolExecution3;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ActionEffect actionEffect = (ActionEffect) objectRef.element;
        if (actionEffect != null) {
            if (Intrinsics.areEqual(screenSession.surface.getId(), "phone")) {
                ScreenSnapshot before = effectProbe2.getBefore();
                if (before == null || (quality = TreeAdequacy.INSTANCE.ofTree(before).getQuality()) == null) {
                    TreeCheck treeCheck = screenSession.lastTree;
                    quality = treeCheck != null ? treeCheck.getQuality() : null;
                }
                TreeQuality treeQuality = quality;
                if (actionEffect.getKind() == EffectKind.NoEffect && ActionEffect.INSTANCE.treeBlind$core(verb2, treeQuality, effectProbe2.getBefore(), uiElement2, list2)) {
                    actionEffectCopy$default = ActionEffect.copy$default(actionEffect, null, null, null, null, null, false, true, 63, null);
                } else {
                    actionEffectCopy$default = actionEffect;
                }
            } else {
                actionEffectCopy$default = actionEffect;
            }
            if (actionEffectCopy$default != null) {
                ActionEffect actionEffect2 = actionEffectCopy$default;
                if (!content.containsKey((Object) "screen") && actionEffect2.getKind() != EffectKind.NoEffect) {
                    screenSession.stale = true;
                }
                boolean z6 = actionEffect2.getKind() != EffectKind.NoEffect;
                String[] strArr = new String[4];
                String str3 = (String) objectRef2.element;
                if (str3 != null) {
                    i2 = 0;
                    str2 = Feedback.INSTANCE.format("effect.limit_reached", TuplesKt.to("text", StringsKt.take(str3, 120)));
                } else {
                    i2 = 0;
                    str2 = null;
                }
                strArr[i2] = str2;
                strArr[1] = EffectFeedback.INSTANCE.hint(actionEffect2, verb2, (content.containsKey((Object) UntilOutcome.APP_SWITCHED) || jsonObject3 != null) ? 1 : i2);
                String str4 = Feedback.INSTANCE.get("effect.stale");
                if (((!screenSession.stale || actionEffect2.getKind() == EffectKind.SmallChange) ? i2 : 1) == 0) {
                    str4 = null;
                }
                strArr[2] = str4;
                Object obj5 = content.get("hint");
                JsonPrimitive jsonPrimitive3 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                strArr[3] = jsonPrimitive3 != null ? jsonPrimitive3.getContent() : null;
                List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
                Map mapPlus = MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.minus(content, "hint"), TuplesKt.to("effect", actionEffect2.toJson())), content.containsKey((Object) "changed") ? MapsKt.mapOf(TuplesKt.to("changed", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z6 ? 1 : i2)))) : MapsKt.emptyMap()), (verb2 == Verb.Scroll && actionEffect2.getKind() == EffectKind.NoEffect) ? MapsKt.mapOf(TuplesKt.to("atEnd", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) : MapsKt.emptyMap());
                if (screenSession.stale) {
                    z5 = true;
                    mapEmptyMap = MapsKt.mapOf(TuplesKt.to("interfaceStale", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))));
                } else {
                    z5 = true;
                    mapEmptyMap = MapsKt.emptyMap();
                }
                Map mapPlus2 = MapsKt.plus(mapPlus, mapEmptyMap);
                String str5 = (String) objectRef2.element;
                if (str5 == null || (mapEmptyMap2 = MapsKt.mapOf(TuplesKt.to("limitReached", JsonElementKt.JsonPrimitive(StringsKt.take(str5, 120))))) == null) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                }
                JsonObject jsonObject6 = new JsonObject(MapsKt.plus(MapsKt.plus(mapPlus2, mapEmptyMap2), !listListOfNotNull.isEmpty() ? MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(CollectionsKt.joinToString$default(listListOfNotNull, StringUtils.SPACE, null, null, 0, null, null, 62, null)))) : MapsKt.emptyMap()));
                boolean z7 = z5;
                if (!z6) {
                    z7 = i2;
                }
                return ToolExecution.with$default(toolExecution2, jsonObject6, Boxing.boxBoolean(z7), null, null, null, null, null, null, null, 0L, PointerIconCompat.TYPE_GRAB, null);
            }
        }
        return toolExecution2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionEffect withEffect$judge(Verb $verb, EffectProbe $probe, PortFacts port, List<Integer> list, UiElement $target, String $typed, JsonObject c, ScreenSnapshot after, FrameGrid frame) {
        return ActionEffect.INSTANCE.classify($verb, $probe.getBefore(), after, port, FrameDiff.INSTANCE.compare($probe.getFrame(), frame, list), $target, $typed, Intrinsics.areEqual(c.get("pressedEnter"), JsonElementKt.JsonPrimitive((Boolean) true)), Intrinsics.areEqual(c.get("secret"), JsonElementKt.JsonPrimitive((Boolean) true)));
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenSession$withEffect$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenSession$withEffect$2", f = "ScreenSession.kt", i = {}, l = {411, 412, 414, 417, 418, UnixStat.DEFAULT_FILE_PERM}, m = "invokeSuspend", n = {}, s = {})
    static final class C13302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ JsonObject $c;
        final /* synthetic */ Ref.ObjectRef<ActionEffect> $effect;
        final /* synthetic */ boolean $fresh;
        final /* synthetic */ Ref.ObjectRef<String> $limit;
        final /* synthetic */ PortFacts $port;
        final /* synthetic */ boolean $portWaited;
        final /* synthetic */ EffectProbe $probe;
        final /* synthetic */ List<Integer> $region;
        final /* synthetic */ UiElement $target;
        final /* synthetic */ String $typed;
        final /* synthetic */ Verb $verb;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        final /* synthetic */ ScreenSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13302(boolean z, boolean z2, ScreenSession screenSession, Ref.ObjectRef<String> objectRef, EffectProbe effectProbe, Ref.ObjectRef<ActionEffect> objectRef2, Verb verb, PortFacts portFacts, List<Integer> list, UiElement uiElement, String str, JsonObject jsonObject, Continuation<? super C13302> continuation) {
            super(2, continuation);
            this.$fresh = z;
            this.$portWaited = z2;
            this.this$0 = screenSession;
            this.$limit = objectRef;
            this.$probe = effectProbe;
            this.$effect = objectRef2;
            this.$verb = verb;
            this.$port = portFacts;
            this.$region = list;
            this.$target = uiElement;
            this.$typed = str;
            this.$c = jsonObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13302(this.$fresh, this.$portWaited, this.this$0, this.$limit, this.$probe, this.$effect, this.$verb, this.$port, this.$region, this.$target, this.$typed, this.$c, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:23:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:25:0x00dd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x00de  */
        /* JADX WARN: Code duplicated, block: B:30:0x0127 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x0128  */
        /* JADX WARN: Code duplicated, block: B:34:0x014b  */
        /* JADX WARN: Code duplicated, block: B:35:0x0150  */
        /* JADX WARN: Code duplicated, block: B:38:0x0155  */
        /* JADX WARN: Code duplicated, block: B:40:0x0175 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x0176  */
        /* JADX WARN: Code duplicated, block: B:44:0x0185 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:47:0x0192  */
        /* JADX WARN: Code duplicated, block: B:50:0x01d0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:51:0x01d1  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v4, types: [T, com.mibot.core.uistate.ActionEffect] */
        /* JADX WARN: Type inference failed for: r2v12, types: [T, com.mibot.core.uistate.ActionEffect] */
        /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object obj2;
            Object objPeek;
            Object obj3;
            Object obj4;
            ScreenSnapshot lastSnapshot;
            Ref.ObjectRef<ActionEffect> objectRef;
            Verb verb;
            EffectProbe effectProbe;
            PortFacts portFacts;
            List<Integer> list;
            UiElement uiElement;
            String str;
            JsonObject jsonObject;
            Object objGrid;
            Ref.ObjectRef<ActionEffect> objectRef2;
            ScreenSnapshot screenSnapshot;
            Object obj5;
            Object obj6;
            JsonObject jsonObject2;
            Verb verb2;
            String str2;
            EffectProbe effectProbe2;
            UiElement uiElement2;
            PortFacts portFacts2;
            ActionEffect actionEffect;
            EffectKind kind;
            Object obj7;
            Object objPeek2;
            ScreenSnapshot screenSnapshot2;
            String str3;
            T tFind;
            Ref.ObjectRef<ActionEffect> objectRef3;
            Verb verb3;
            EffectProbe effectProbe3;
            PortFacts portFacts3;
            List<Integer> list2;
            UiElement uiElement3;
            String str4;
            JsonObject jsonObject3;
            Object objGrid2;
            Object obj8;
            Ref.ObjectRef<ActionEffect> objectRef4;
            ScreenSnapshot screenSnapshot3;
            Verb verb4;
            JsonObject jsonObject4;
            String str5;
            EffectProbe effectProbe4;
            UiElement uiElement4;
            PortFacts portFacts4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj;
                    if (!this.$fresh && !this.$portWaited) {
                        this.label = 1;
                        if (this.this$0.settle(1500L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (this.$fresh) {
                        lastSnapshot = this.this$0.getLastSnapshot();
                    } else {
                        this.label = 2;
                        objPeek = this.this$0.peek(this);
                        if (objPeek == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj3 = obj2;
                        obj4 = objPeek;
                        Object obj9 = obj3;
                        lastSnapshot = (ScreenSnapshot) obj4;
                        obj2 = obj9;
                    }
                    this.$limit.element = LimitNotice.INSTANCE.find(this.$probe.getBefore(), lastSnapshot);
                    objectRef = this.$effect;
                    verb = this.$verb;
                    effectProbe = this.$probe;
                    portFacts = this.$port;
                    list = this.$region;
                    uiElement = this.$target;
                    str = this.$typed;
                    jsonObject = this.$c;
                    this.L$0 = objectRef;
                    this.L$1 = verb;
                    this.L$2 = effectProbe;
                    this.L$3 = portFacts;
                    this.L$4 = list;
                    this.L$5 = uiElement;
                    this.L$6 = str;
                    this.L$7 = jsonObject;
                    this.L$8 = lastSnapshot;
                    this.label = 3;
                    objGrid = this.this$0.grid(this);
                    if (objGrid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef;
                    screenSnapshot = lastSnapshot;
                    obj5 = obj2;
                    obj6 = objGrid;
                    jsonObject2 = jsonObject;
                    verb2 = verb;
                    str2 = str;
                    effectProbe2 = effectProbe;
                    uiElement2 = uiElement;
                    portFacts2 = portFacts;
                    objectRef2.element = ScreenSession.withEffect$judge(verb2, effectProbe2, portFacts2, list, uiElement2, str2, jsonObject2, screenSnapshot, (FrameGrid) obj6);
                    actionEffect = this.$effect.element;
                    if (actionEffect != null) {
                        kind = actionEffect.getKind();
                    } else {
                        kind = null;
                    }
                    if (kind == EffectKind.NoEffect) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.label = 4;
                        if (DelayKt.delay(700L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj7 = obj5;
                        this.label = 5;
                        objPeek2 = this.this$0.peek(this);
                        if (objPeek2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot2 = (ScreenSnapshot) objPeek2;
                        Ref.ObjectRef<String> objectRef5 = this.$limit;
                        str3 = this.$limit.element;
                        tFind = str3;
                        if (str3 == null) {
                            tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot2);
                        }
                        objectRef5.element = tFind;
                        objectRef3 = this.$effect;
                        verb3 = this.$verb;
                        effectProbe3 = this.$probe;
                        portFacts3 = this.$port;
                        list2 = this.$region;
                        uiElement3 = this.$target;
                        str4 = this.$typed;
                        jsonObject3 = this.$c;
                        this.L$0 = objectRef3;
                        this.L$1 = verb3;
                        this.L$2 = effectProbe3;
                        this.L$3 = portFacts3;
                        this.L$4 = list2;
                        this.L$5 = uiElement3;
                        this.L$6 = str4;
                        this.L$7 = jsonObject3;
                        this.L$8 = screenSnapshot2;
                        this.label = 6;
                        objGrid2 = this.this$0.grid(this);
                        if (objGrid2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj8 = objGrid2;
                        objectRef4 = objectRef3;
                        screenSnapshot3 = screenSnapshot2;
                        verb4 = verb3;
                        jsonObject4 = jsonObject3;
                        str5 = str4;
                        effectProbe4 = effectProbe3;
                        uiElement4 = uiElement3;
                        portFacts4 = portFacts3;
                        objectRef4.element = ScreenSession.withEffect$judge(verb4, effectProbe4, portFacts4, list2, uiElement4, str5, jsonObject4, screenSnapshot3, (FrameGrid) obj8);
                    }
                    return Unit.INSTANCE;
                case 1:
                    obj2 = obj;
                    ResultKt.throwOnFailure(obj2);
                    if (this.$fresh) {
                        lastSnapshot = this.this$0.getLastSnapshot();
                    } else {
                        this.label = 2;
                        objPeek = this.this$0.peek(this);
                        if (objPeek == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj3 = obj2;
                        obj4 = objPeek;
                        Object obj10 = obj3;
                        lastSnapshot = (ScreenSnapshot) obj4;
                        obj2 = obj10;
                    }
                    this.$limit.element = LimitNotice.INSTANCE.find(this.$probe.getBefore(), lastSnapshot);
                    objectRef = this.$effect;
                    verb = this.$verb;
                    effectProbe = this.$probe;
                    portFacts = this.$port;
                    list = this.$region;
                    uiElement = this.$target;
                    str = this.$typed;
                    jsonObject = this.$c;
                    this.L$0 = objectRef;
                    this.L$1 = verb;
                    this.L$2 = effectProbe;
                    this.L$3 = portFacts;
                    this.L$4 = list;
                    this.L$5 = uiElement;
                    this.L$6 = str;
                    this.L$7 = jsonObject;
                    this.L$8 = lastSnapshot;
                    this.label = 3;
                    objGrid = this.this$0.grid(this);
                    if (objGrid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef;
                    screenSnapshot = lastSnapshot;
                    obj5 = obj2;
                    obj6 = objGrid;
                    jsonObject2 = jsonObject;
                    verb2 = verb;
                    str2 = str;
                    effectProbe2 = effectProbe;
                    uiElement2 = uiElement;
                    portFacts2 = portFacts;
                    objectRef2.element = ScreenSession.withEffect$judge(verb2, effectProbe2, portFacts2, list, uiElement2, str2, jsonObject2, screenSnapshot, (FrameGrid) obj6);
                    actionEffect = this.$effect.element;
                    if (actionEffect != null) {
                        kind = actionEffect.getKind();
                    } else {
                        kind = null;
                    }
                    if (kind == EffectKind.NoEffect) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.label = 4;
                        if (DelayKt.delay(700L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj7 = obj5;
                        this.label = 5;
                        objPeek2 = this.this$0.peek(this);
                        if (objPeek2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot2 = (ScreenSnapshot) objPeek2;
                        Ref.ObjectRef<String> objectRef6 = this.$limit;
                        str3 = this.$limit.element;
                        tFind = str3;
                        if (str3 == null) {
                            tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot2);
                        }
                        objectRef6.element = tFind;
                        objectRef3 = this.$effect;
                        verb3 = this.$verb;
                        effectProbe3 = this.$probe;
                        portFacts3 = this.$port;
                        list2 = this.$region;
                        uiElement3 = this.$target;
                        str4 = this.$typed;
                        jsonObject3 = this.$c;
                        this.L$0 = objectRef3;
                        this.L$1 = verb3;
                        this.L$2 = effectProbe3;
                        this.L$3 = portFacts3;
                        this.L$4 = list2;
                        this.L$5 = uiElement3;
                        this.L$6 = str4;
                        this.L$7 = jsonObject3;
                        this.L$8 = screenSnapshot2;
                        this.label = 6;
                        objGrid2 = this.this$0.grid(this);
                        if (objGrid2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj8 = objGrid2;
                        objectRef4 = objectRef3;
                        screenSnapshot3 = screenSnapshot2;
                        verb4 = verb3;
                        jsonObject4 = jsonObject3;
                        str5 = str4;
                        effectProbe4 = effectProbe3;
                        uiElement4 = uiElement3;
                        portFacts4 = portFacts3;
                        objectRef4.element = ScreenSession.withEffect$judge(verb4, effectProbe4, portFacts4, list2, uiElement4, str5, jsonObject4, screenSnapshot3, (FrameGrid) obj8);
                    }
                    return Unit.INSTANCE;
                case 2:
                    obj4 = obj;
                    ResultKt.throwOnFailure(obj4);
                    obj3 = obj4;
                    Object obj11 = obj3;
                    lastSnapshot = (ScreenSnapshot) obj4;
                    obj2 = obj11;
                    this.$limit.element = LimitNotice.INSTANCE.find(this.$probe.getBefore(), lastSnapshot);
                    objectRef = this.$effect;
                    verb = this.$verb;
                    effectProbe = this.$probe;
                    portFacts = this.$port;
                    list = this.$region;
                    uiElement = this.$target;
                    str = this.$typed;
                    jsonObject = this.$c;
                    this.L$0 = objectRef;
                    this.L$1 = verb;
                    this.L$2 = effectProbe;
                    this.L$3 = portFacts;
                    this.L$4 = list;
                    this.L$5 = uiElement;
                    this.L$6 = str;
                    this.L$7 = jsonObject;
                    this.L$8 = lastSnapshot;
                    this.label = 3;
                    objGrid = this.this$0.grid(this);
                    if (objGrid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef;
                    screenSnapshot = lastSnapshot;
                    obj5 = obj2;
                    obj6 = objGrid;
                    jsonObject2 = jsonObject;
                    verb2 = verb;
                    str2 = str;
                    effectProbe2 = effectProbe;
                    uiElement2 = uiElement;
                    portFacts2 = portFacts;
                    objectRef2.element = ScreenSession.withEffect$judge(verb2, effectProbe2, portFacts2, list, uiElement2, str2, jsonObject2, screenSnapshot, (FrameGrid) obj6);
                    actionEffect = this.$effect.element;
                    if (actionEffect != null) {
                        kind = actionEffect.getKind();
                    } else {
                        kind = null;
                    }
                    if (kind == EffectKind.NoEffect) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.label = 4;
                        if (DelayKt.delay(700L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj7 = obj5;
                        this.label = 5;
                        objPeek2 = this.this$0.peek(this);
                        if (objPeek2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot2 = (ScreenSnapshot) objPeek2;
                        Ref.ObjectRef<String> objectRef7 = this.$limit;
                        str3 = this.$limit.element;
                        tFind = str3;
                        if (str3 == null) {
                            tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot2);
                        }
                        objectRef7.element = tFind;
                        objectRef3 = this.$effect;
                        verb3 = this.$verb;
                        effectProbe3 = this.$probe;
                        portFacts3 = this.$port;
                        list2 = this.$region;
                        uiElement3 = this.$target;
                        str4 = this.$typed;
                        jsonObject3 = this.$c;
                        this.L$0 = objectRef3;
                        this.L$1 = verb3;
                        this.L$2 = effectProbe3;
                        this.L$3 = portFacts3;
                        this.L$4 = list2;
                        this.L$5 = uiElement3;
                        this.L$6 = str4;
                        this.L$7 = jsonObject3;
                        this.L$8 = screenSnapshot2;
                        this.label = 6;
                        objGrid2 = this.this$0.grid(this);
                        if (objGrid2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj8 = objGrid2;
                        objectRef4 = objectRef3;
                        screenSnapshot3 = screenSnapshot2;
                        verb4 = verb3;
                        jsonObject4 = jsonObject3;
                        str5 = str4;
                        effectProbe4 = effectProbe3;
                        uiElement4 = uiElement3;
                        portFacts4 = portFacts3;
                        objectRef4.element = ScreenSession.withEffect$judge(verb4, effectProbe4, portFacts4, list2, uiElement4, str5, jsonObject4, screenSnapshot3, (FrameGrid) obj8);
                    }
                    return Unit.INSTANCE;
                case 3:
                    obj6 = obj;
                    ScreenSnapshot screenSnapshot4 = (ScreenSnapshot) this.L$8;
                    JsonObject jsonObject5 = (JsonObject) this.L$7;
                    String str6 = (String) this.L$6;
                    UiElement uiElement5 = (UiElement) this.L$5;
                    list = (List) this.L$4;
                    PortFacts portFacts5 = (PortFacts) this.L$3;
                    EffectProbe effectProbe5 = (EffectProbe) this.L$2;
                    Verb verb5 = (Verb) this.L$1;
                    Ref.ObjectRef<ActionEffect> objectRef8 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj6);
                    objectRef2 = objectRef8;
                    screenSnapshot = screenSnapshot4;
                    obj5 = obj6;
                    jsonObject2 = jsonObject5;
                    verb2 = verb5;
                    str2 = str6;
                    effectProbe2 = effectProbe5;
                    uiElement2 = uiElement5;
                    portFacts2 = portFacts5;
                    objectRef2.element = ScreenSession.withEffect$judge(verb2, effectProbe2, portFacts2, list, uiElement2, str2, jsonObject2, screenSnapshot, (FrameGrid) obj6);
                    actionEffect = this.$effect.element;
                    if (actionEffect != null) {
                        kind = actionEffect.getKind();
                    } else {
                        kind = null;
                    }
                    if (kind == EffectKind.NoEffect) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.label = 4;
                        if (DelayKt.delay(700L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj7 = obj5;
                        this.label = 5;
                        objPeek2 = this.this$0.peek(this);
                        if (objPeek2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot2 = (ScreenSnapshot) objPeek2;
                        Ref.ObjectRef<String> objectRef9 = this.$limit;
                        str3 = this.$limit.element;
                        tFind = str3;
                        if (str3 == null) {
                            tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot2);
                        }
                        objectRef9.element = tFind;
                        objectRef3 = this.$effect;
                        verb3 = this.$verb;
                        effectProbe3 = this.$probe;
                        portFacts3 = this.$port;
                        list2 = this.$region;
                        uiElement3 = this.$target;
                        str4 = this.$typed;
                        jsonObject3 = this.$c;
                        this.L$0 = objectRef3;
                        this.L$1 = verb3;
                        this.L$2 = effectProbe3;
                        this.L$3 = portFacts3;
                        this.L$4 = list2;
                        this.L$5 = uiElement3;
                        this.L$6 = str4;
                        this.L$7 = jsonObject3;
                        this.L$8 = screenSnapshot2;
                        this.label = 6;
                        objGrid2 = this.this$0.grid(this);
                        if (objGrid2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj8 = objGrid2;
                        objectRef4 = objectRef3;
                        screenSnapshot3 = screenSnapshot2;
                        verb4 = verb3;
                        jsonObject4 = jsonObject3;
                        str5 = str4;
                        effectProbe4 = effectProbe3;
                        uiElement4 = uiElement3;
                        portFacts4 = portFacts3;
                        objectRef4.element = ScreenSession.withEffect$judge(verb4, effectProbe4, portFacts4, list2, uiElement4, str5, jsonObject4, screenSnapshot3, (FrameGrid) obj8);
                    }
                    return Unit.INSTANCE;
                case 4:
                    obj7 = obj;
                    ResultKt.throwOnFailure(obj7);
                    this.label = 5;
                    objPeek2 = this.this$0.peek(this);
                    if (objPeek2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot2 = (ScreenSnapshot) objPeek2;
                    Ref.ObjectRef<String> objectRef10 = this.$limit;
                    str3 = this.$limit.element;
                    tFind = str3;
                    if (str3 == null) {
                        tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot2);
                    }
                    objectRef10.element = tFind;
                    objectRef3 = this.$effect;
                    verb3 = this.$verb;
                    effectProbe3 = this.$probe;
                    portFacts3 = this.$port;
                    list2 = this.$region;
                    uiElement3 = this.$target;
                    str4 = this.$typed;
                    jsonObject3 = this.$c;
                    this.L$0 = objectRef3;
                    this.L$1 = verb3;
                    this.L$2 = effectProbe3;
                    this.L$3 = portFacts3;
                    this.L$4 = list2;
                    this.L$5 = uiElement3;
                    this.L$6 = str4;
                    this.L$7 = jsonObject3;
                    this.L$8 = screenSnapshot2;
                    this.label = 6;
                    objGrid2 = this.this$0.grid(this);
                    if (objGrid2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj8 = objGrid2;
                    objectRef4 = objectRef3;
                    screenSnapshot3 = screenSnapshot2;
                    verb4 = verb3;
                    jsonObject4 = jsonObject3;
                    str5 = str4;
                    effectProbe4 = effectProbe3;
                    uiElement4 = uiElement3;
                    portFacts4 = portFacts3;
                    objectRef4.element = ScreenSession.withEffect$judge(verb4, effectProbe4, portFacts4, list2, uiElement4, str5, jsonObject4, screenSnapshot3, (FrameGrid) obj8);
                    return Unit.INSTANCE;
                case 5:
                    obj7 = obj;
                    ResultKt.throwOnFailure(obj7);
                    objPeek2 = obj7;
                    screenSnapshot2 = (ScreenSnapshot) objPeek2;
                    Ref.ObjectRef<String> objectRef11 = this.$limit;
                    str3 = this.$limit.element;
                    tFind = str3;
                    if (str3 == null) {
                        tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot2);
                    }
                    objectRef11.element = tFind;
                    objectRef3 = this.$effect;
                    verb3 = this.$verb;
                    effectProbe3 = this.$probe;
                    portFacts3 = this.$port;
                    list2 = this.$region;
                    uiElement3 = this.$target;
                    str4 = this.$typed;
                    jsonObject3 = this.$c;
                    this.L$0 = objectRef3;
                    this.L$1 = verb3;
                    this.L$2 = effectProbe3;
                    this.L$3 = portFacts3;
                    this.L$4 = list2;
                    this.L$5 = uiElement3;
                    this.L$6 = str4;
                    this.L$7 = jsonObject3;
                    this.L$8 = screenSnapshot2;
                    this.label = 6;
                    objGrid2 = this.this$0.grid(this);
                    if (objGrid2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj8 = objGrid2;
                    objectRef4 = objectRef3;
                    screenSnapshot3 = screenSnapshot2;
                    verb4 = verb3;
                    jsonObject4 = jsonObject3;
                    str5 = str4;
                    effectProbe4 = effectProbe3;
                    uiElement4 = uiElement3;
                    portFacts4 = portFacts3;
                    objectRef4.element = ScreenSession.withEffect$judge(verb4, effectProbe4, portFacts4, list2, uiElement4, str5, jsonObject4, screenSnapshot3, (FrameGrid) obj8);
                    return Unit.INSTANCE;
                case 6:
                    obj8 = obj;
                    ScreenSnapshot screenSnapshot5 = (ScreenSnapshot) this.L$8;
                    JsonObject jsonObject6 = (JsonObject) this.L$7;
                    String str7 = (String) this.L$6;
                    UiElement uiElement6 = (UiElement) this.L$5;
                    list2 = (List) this.L$4;
                    PortFacts portFacts6 = (PortFacts) this.L$3;
                    EffectProbe effectProbe6 = (EffectProbe) this.L$2;
                    Verb verb6 = (Verb) this.L$1;
                    Ref.ObjectRef<ActionEffect> objectRef12 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj8);
                    objectRef4 = objectRef12;
                    screenSnapshot3 = screenSnapshot5;
                    obj7 = obj8;
                    jsonObject4 = jsonObject6;
                    verb4 = verb6;
                    str5 = str7;
                    effectProbe4 = effectProbe6;
                    uiElement4 = uiElement6;
                    portFacts4 = portFacts6;
                    objectRef4.element = ScreenSession.withEffect$judge(verb4, effectProbe4, portFacts4, list2, uiElement4, str5, jsonObject4, screenSnapshot3, (FrameGrid) obj8);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final boolean treeBlind(ScreenSnapshot s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (!Intrinsics.areEqual(this.surface.getId(), "phone")) {
            return false;
        }
        TreeQuality it = TreeAdequacy.INSTANCE.ofTree(s).getQuality();
        if (it == null) {
            TreeCheck treeCheck = this.lastTree;
            it = treeCheck != null ? treeCheck.getQuality() : null;
        }
        return it == TreeQuality.Partial || it == TreeQuality.Unusable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object settle(long ms, Continuation<? super Unit> continuation) throws Exception {
        C13251 c13251;
        Object objWaitStable;
        if (continuation instanceof C13251) {
            c13251 = (C13251) continuation;
            if ((c13251.label & Integer.MIN_VALUE) != 0) {
                c13251.label -= Integer.MIN_VALUE;
            } else {
                c13251 = new C13251(continuation);
            }
        } else {
            c13251 = new C13251(continuation);
        }
        Object $result = c13251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13251.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    ScreenPort screen = getScreen();
                    c13251.label = 1;
                    objWaitStable = screen.waitStable(ms, c13251);
                    if (objWaitStable == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Boxing.boxBoolean(((Boolean) objWaitStable).booleanValue());
                    return Unit.INSTANCE;
                } catch (CancellationException e$iv) {
                    throw e$iv;
                } catch (Exception e) {
                    e$iv = e;
                    AppAccessFallbackKt.rethrowAppAccess(e$iv);
                }
                break;
            case 1:
                try {
                    ResultKt.throwOnFailure($result);
                    objWaitStable = $result;
                    Boxing.boxBoolean(((Boolean) objWaitStable).booleanValue());
                    break;
                } catch (CancellationException e$iv2) {
                    throw e$iv2;
                } catch (Exception e2) {
                    e$iv = e2;
                    AppAccessFallbackKt.rethrowAppAccess(e$iv);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final JsonObject openedJson(OpenedElsewhere o) {
        return new JsonObject(MapsKt.plus(o.toJson(), TuplesKt.to(AppsAfterTask.KEY_NOTE, JsonElementKt.JsonPrimitive(ScreenContextKt.openedHint(o)))));
    }

    private final String unreadable(ScreenSnapshot s) {
        boolean z;
        String app = s.getUnreadableApp();
        if (app == null) {
            return null;
        }
        Iterable $this$any$iv = s.getElements();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                UiElement it = (UiElement) element$iv;
                if (it.getMeaningful()) {
                    z = true;
                }
            }
            z = false;
        }
        if (z) {
            return null;
        }
        return Feedback.INSTANCE.format("unreadable_window", TuplesKt.to(KnowledgeIndex.APP, app));
    }

    private final String unreadableHint(ScreenSnapshot s, TreeCheck tree, String ocrStatus) {
        String fallback = treeHint(tree, ocrStatus);
        if (fallback == null) {
            String strUnreadable = unreadable(s);
            Intrinsics.checkNotNull(strUnreadable);
            return strUnreadable;
        }
        Feedback feedback = Feedback.INSTANCE;
        String unreadableApp = s.getUnreadableApp();
        Intrinsics.checkNotNull(unreadableApp);
        return feedback.format("unreadable_window.fallback", TuplesKt.to(KnowledgeIndex.APP, unreadableApp), TuplesKt.to("fallback", fallback));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Observation interfaceRead$default(ScreenSession screenSession, ScreenSnapshot screenSnapshot, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return screenSession.interfaceRead(screenSnapshot, list);
    }

    private final Observation interfaceRead(ScreenSnapshot s, List<VisibleTextLine> ocr) {
        Place place;
        String p0;
        Place placePage;
        InputFields f = ScreenSessionKt.inputFields(s);
        WebInfo web = s.getWeb();
        if (web == null || (p0 = web.getUrl()) == null || (placePage = Place.INSTANCE.page(p0)) == null) {
            String p1 = s.getPackageName();
            place = p1 != null ? Place.INSTANCE.app(p1) : null;
        } else {
            place = placePage;
        }
        ObsKind obsKind = ObsKind.Read;
        String strObservationText = ScreenSessionKt.observationText(s, ocr);
        String id = this.surface.getId();
        WebInfo web2 = s.getWeb();
        return new Observation(obsKind, strObservationText, id, place, web2 != null ? web2.getTitle() : null, null, s.getWeb() != null ? Trust.Untrusted : Trust.Trusted, null, new InputHints(f.getNames(), f.getFocused()), 0, 0L, 0, 3744, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readTree(ScreenSnapshot s, Continuation<? super TreeRead> continuation) throws Exception {
        C13231 c13231;
        TreeCheck tree;
        Object objVisibleText;
        ScreenSession screenSession;
        boolean z;
        if (continuation instanceof C13231) {
            c13231 = (C13231) continuation;
            if ((c13231.label & Integer.MIN_VALUE) != 0) {
                c13231.label -= Integer.MIN_VALUE;
            } else {
                c13231 = new C13231(continuation);
            }
        } else {
            c13231 = new C13231(continuation);
        }
        Object $result = c13231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13231.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                tree = TreeAdequacy.INSTANCE.ofTree(s);
                if (tree.getQuality() == TreeQuality.Adequate || tree.getQuality() == TreeQuality.Protected) {
                    TreeRead it = new TreeRead(tree, null, null);
                    this.lastTree = it.getTree();
                    return it;
                }
                long j = tree.getPoor() ? 5000L : 2000L;
                c13231.L$0 = this;
                c13231.L$1 = tree;
                c13231.label = 1;
                objVisibleText = visibleText(s, j, c13231);
                if (objVisibleText == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSession = this;
                break;
                break;
            case 1:
                TreeCheck tree2 = (TreeCheck) c13231.L$1;
                screenSession = (ScreenSession) c13231.L$0;
                ResultKt.throwOnFailure($result);
                tree = tree2;
                objVisibleText = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Pair pair = (Pair) objVisibleText;
        List<VisibleTextLine> list = (List) pair.component1();
        String str = (String) pair.component2();
        TreeCheck tree3 = TreeAdequacy.INSTANCE.withText(tree, list);
        screenSession.lastTree = tree3;
        if (screenSession.quality(tree3) != null) {
            List<VisibleTextLine> list2 = list;
            z = list2 == null || list2.isEmpty();
        }
        return new TreeRead(tree3, list, z ? str : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object visibleText(ScreenSnapshot s, long waitMs, Continuation<? super Pair<? extends List<VisibleTextLine>, String>> continuation) throws Exception {
        C13281 c13281;
        Object objWithTimeoutOrNull;
        ScreenSnapshot s2;
        Ref.BooleanRef timedOut;
        if (continuation instanceof C13281) {
            c13281 = (C13281) continuation;
            if ((c13281.label & Integer.MIN_VALUE) != 0) {
                c13281.label -= Integer.MIN_VALUE;
            } else {
                c13281 = new C13281(continuation);
            }
        } else {
            c13281 = new C13281(continuation);
        }
        Object $result = c13281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c13281.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!Intrinsics.areEqual(this.surface.getId(), "phone") || s.getProtected() || s.getCaptureError() != null || !s.getHasWindow()) {
                        return TuplesKt.to(null, null);
                    }
                    Ref.BooleanRef timedOut2 = new Ref.BooleanRef();
                    timedOut2.element = true;
                    ScreenSession$visibleText$raw$1 screenSession$visibleText$raw$1 = new ScreenSession$visibleText$raw$1(this, timedOut2, null);
                    c13281.L$0 = s;
                    c13281.L$1 = timedOut2;
                    c13281.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(waitMs, screenSession$visibleText$raw$1, c13281);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    s2 = s;
                    timedOut = timedOut2;
                    break;
                    break;
                case 1:
                    timedOut = (Ref.BooleanRef) c13281.L$1;
                    s2 = (ScreenSnapshot) c13281.L$0;
                    ResultKt.throwOnFailure($result);
                    objWithTimeoutOrNull = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List<VisibleTextLine> list = (List) objWithTimeoutOrNull;
            if (list == null) {
                return TuplesKt.to(null, timedOut.element ? "timeout" : "unavailable");
            }
            if (list.isEmpty()) {
                return TuplesKt.to(list, "empty");
            }
            List<VisibleTextLine> listLegible = VisibleText.INSTANCE.legible(list);
            return listLegible.isEmpty() ? TuplesKt.to(listLegible, "illegible") : TuplesKt.to(VisibleText.INSTANCE.missing(s2, listLegible), null);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            AppAccessFallbackKt.rethrowAppAccess(e2);
            return TuplesKt.to(null, "failed");
        }
    }

    private final String quality(TreeCheck tree) {
        TreeQuality quality = tree.getQuality();
        if (quality == null) {
            return null;
        }
        if (!(Intrinsics.areEqual(this.surface.getId(), "phone") && tree.getPoor())) {
            quality = null;
        }
        if (quality != null) {
            return quality.getWire();
        }
        return null;
    }

    private final String treeHint(TreeCheck tree, String ocrStatus) {
        if (quality(tree) == null) {
            return null;
        }
        if (ocrStatus != null && this.locator != null) {
            return Feedback.INSTANCE.format("tree_poor.no_text.visual", TuplesKt.to(OptionalModuleUtils.OCR, ocrStatus));
        }
        if (ocrStatus != null) {
            return Feedback.INSTANCE.format("tree_poor.no_text", TuplesKt.to(OptionalModuleUtils.OCR, ocrStatus));
        }
        return this.locator != null ? Feedback.INSTANCE.format("tree_poor.visual", TuplesKt.to("tree_poor", Feedback.INSTANCE.get("tree_poor"))) : Feedback.INSTANCE.get("tree_poor");
    }

    static /* synthetic */ String treeHint$default(ScreenSession screenSession, TreeCheck treeCheck, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return screenSession.treeHint(treeCheck, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object freshLook$default(ScreenSession screenSession, boolean z, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        return screenSession.freshLook(z, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0100  */
    /* JADX WARN: Code duplicated, block: B:58:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0116  */
    /* JADX WARN: Code duplicated, block: B:62:0x0124  */
    /* JADX WARN: Code duplicated, block: B:65:0x012e  */
    /* JADX WARN: Code duplicated, block: B:67:0x013c  */
    /* JADX WARN: Code duplicated, block: B:68:0x013e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0142  */
    /* JADX WARN: Code duplicated, block: B:72:0x0144  */
    /* JADX WARN: Code duplicated, block: B:73:0x0146 A[PHI: r0 r12 r13
      0x0146: PHI (r0v16 'png' byte[]) = (r0v14 'png' byte[]), (r0v20 'png' byte[]) binds: [B:55:0x00fe, B:72:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r12v8 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.mibot.core.observation.Observation>, ? extends java.lang.Object>) = 
      (r12v4 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.mibot.core.observation.Observation>, ? extends java.lang.Object>)
      (r12v12 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.mibot.core.observation.Observation>, ? extends java.lang.Object>)
     binds: [B:55:0x00fe, B:72:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r13v9 's' com.mibot.core.uistate.ScreenSnapshot) = (r13v5 's' com.mibot.core.uistate.ScreenSnapshot), (r13v11 's' com.mibot.core.uistate.ScreenSnapshot) binds: [B:55:0x00fe, B:72:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x0160 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:83:0x0175  */
    public final Object freshLook(boolean z, Function1<? super Continuation<? super Observation>, ? extends Object> function1, Continuation<? super Look> continuation) throws Exception {
        C13181 c13181;
        ScreenSnapshot screenSnapshot;
        ScreenSnapshot s;
        byte[] bArr;
        ScreenSnapshot s2;
        ScreenSession screenSession;
        ScreenSnapshot s3;
        Object objScreenshotPng;
        ScreenSession screenSession2;
        Function1<? super Continuation<? super Observation>, ? extends Object> function2;
        byte[] png;
        ScreenSnapshot it;
        Object tree;
        byte[] png2;
        Function1<? super Continuation<? super Observation>, ? extends Object> function3;
        Observation seen;
        Object objInvoke;
        byte[] png3;
        List<VisibleTextLine> ocr;
        boolean z2;
        boolean withImage;
        Object objSnapshot;
        if (continuation instanceof C13181) {
            c13181 = (C13181) continuation;
            if ((c13181.label & Integer.MIN_VALUE) != 0) {
                c13181.label -= Integer.MIN_VALUE;
            } else {
                c13181 = new C13181(continuation);
            }
        } else {
            c13181 = new C13181(continuation);
        }
        C13181 c13182 = c13181;
        Object $result = c13182.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z3 = false;
        Observation observation = null;
        try {
            switch (c13182.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    screenSession2 = this;
                    function2 = function1;
                    withImage = z;
                    ScreenPort screen = screenSession2.getScreen();
                    c13182.L$0 = screenSession2;
                    c13182.L$1 = function2;
                    c13182.Z$0 = withImage;
                    c13182.label = 1;
                    objSnapshot = screen.snapshot(c13182);
                    if (objSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot = (ScreenSnapshot) objSnapshot;
                    s = screenSnapshot;
                    if (withImage || s == null || s.getProtected() || s.getCaptureError() != null) {
                        bArr = null;
                        ScreenSession screenSession3 = screenSession2;
                        s2 = s;
                        screenSession = screenSession3;
                    } else {
                        try {
                            ScreenPort screen2 = screenSession2.getScreen();
                            c13182.L$0 = screenSession2;
                            c13182.L$1 = function2;
                            c13182.L$2 = s;
                            c13182.label = 2;
                            objScreenshotPng = screen2.screenshotPng(c13182);
                            if (objScreenshotPng == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            s3 = s;
                            bArr = (byte[]) objScreenshotPng;
                            screenSession = screenSession2;
                            s2 = s3;
                        } catch (CancellationException e$iv) {
                            throw e$iv;
                        } catch (Exception e) {
                            e$iv = e;
                            s3 = s;
                            AppAccessFallbackKt.rethrowAppAccess(e$iv);
                            bArr = null;
                        }
                    }
                    png = bArr;
                    if (s2 != null) {
                        it = s2;
                        c13182.L$0 = function2;
                        c13182.L$1 = s2;
                        c13182.L$2 = png;
                        c13182.L$3 = it;
                        c13182.L$4 = screenSession;
                        c13182.label = 3;
                        tree = screenSession.readTree(it, c13182);
                        if (tree == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Function1<? super Continuation<? super Observation>, ? extends Object> function4 = function2;
                        png2 = png;
                        function3 = function4;
                        ocr = ((TreeRead) tree).getOcr();
                        if (ocr == null) {
                            ocr = CollectionsKt.emptyList();
                        }
                        seen = screenSession.interfaceRead(it, ocr);
                        if (seen != null) {
                            if (seen.getText().length() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                seen = null;
                            }
                        } else {
                            png = png2;
                            function2 = function3;
                            function3 = function2;
                            png2 = png;
                            seen = null;
                        }
                    } else {
                        function3 = function2;
                        png2 = png;
                        seen = null;
                    }
                    if (s2 != null && function3 != null) {
                        c13182.L$0 = s2;
                        c13182.L$1 = png2;
                        c13182.L$2 = seen;
                        c13182.L$3 = null;
                        c13182.L$4 = null;
                        c13182.label = 4;
                        objInvoke = function3.invoke(c13182);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        png3 = png2;
                        observation = (Observation) objInvoke;
                        png2 = png3;
                    }
                    Observation more = observation;
                    List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new Observation[]{seen, more});
                    if (s2 != null && s2.getProtected()) {
                        z3 = true;
                    }
                    return new Look(listListOfNotNull, png2, z3);
                case 1:
                    withImage = c13182.Z$0;
                    function2 = (Function1) c13182.L$1;
                    screenSession2 = (ScreenSession) c13182.L$0;
                    ResultKt.throwOnFailure($result);
                    objSnapshot = $result;
                    screenSnapshot = (ScreenSnapshot) objSnapshot;
                    s = screenSnapshot;
                    if (withImage) {
                    }
                    bArr = null;
                    ScreenSession screenSession4 = screenSession2;
                    s2 = s;
                    screenSession = screenSession4;
                    png = bArr;
                    if (s2 != null) {
                        it = s2;
                        c13182.L$0 = function2;
                        c13182.L$1 = s2;
                        c13182.L$2 = png;
                        c13182.L$3 = it;
                        c13182.L$4 = screenSession;
                        c13182.label = 3;
                        tree = screenSession.readTree(it, c13182);
                        if (tree == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Function1<? super Continuation<? super Observation>, ? extends Object> function5 = function2;
                        png2 = png;
                        function3 = function5;
                        ocr = ((TreeRead) tree).getOcr();
                        if (ocr == null) {
                            ocr = CollectionsKt.emptyList();
                        }
                        seen = screenSession.interfaceRead(it, ocr);
                        if (seen != null) {
                            if (seen.getText().length() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                seen = null;
                            }
                        } else {
                            png = png2;
                            function2 = function3;
                            function3 = function2;
                            png2 = png;
                            seen = null;
                        }
                    } else {
                        function3 = function2;
                        png2 = png;
                        seen = null;
                    }
                    if (s2 != null) {
                        c13182.L$0 = s2;
                        c13182.L$1 = png2;
                        c13182.L$2 = seen;
                        c13182.L$3 = null;
                        c13182.L$4 = null;
                        c13182.label = 4;
                        objInvoke = function3.invoke(c13182);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        png3 = png2;
                        observation = (Observation) objInvoke;
                        png2 = png3;
                    }
                    Observation more2 = observation;
                    List listListOfNotNull2 = CollectionsKt.listOfNotNull((Object[]) new Observation[]{seen, more2});
                    if (s2 != null) {
                        z3 = true;
                    }
                    return new Look(listListOfNotNull2, png2, z3);
                case 2:
                    s3 = (ScreenSnapshot) c13182.L$2;
                    function2 = (Function1) c13182.L$1;
                    screenSession2 = (ScreenSession) c13182.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objScreenshotPng = $result;
                        bArr = (byte[]) objScreenshotPng;
                        break;
                    } catch (CancellationException e$iv2) {
                        throw e$iv2;
                    } catch (Exception e2) {
                        e$iv = e2;
                        AppAccessFallbackKt.rethrowAppAccess(e$iv);
                        bArr = null;
                    }
                    screenSession = screenSession2;
                    s2 = s3;
                    png = bArr;
                    if (s2 != null) {
                        it = s2;
                        c13182.L$0 = function2;
                        c13182.L$1 = s2;
                        c13182.L$2 = png;
                        c13182.L$3 = it;
                        c13182.L$4 = screenSession;
                        c13182.label = 3;
                        tree = screenSession.readTree(it, c13182);
                        if (tree == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Function1<? super Continuation<? super Observation>, ? extends Object> function6 = function2;
                        png2 = png;
                        function3 = function6;
                        ocr = ((TreeRead) tree).getOcr();
                        if (ocr == null) {
                            ocr = CollectionsKt.emptyList();
                        }
                        seen = screenSession.interfaceRead(it, ocr);
                        if (seen != null) {
                            if (seen.getText().length() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                seen = null;
                            }
                        } else {
                            png = png2;
                            function2 = function3;
                            function3 = function2;
                            png2 = png;
                            seen = null;
                        }
                    } else {
                        function3 = function2;
                        png2 = png;
                        seen = null;
                    }
                    if (s2 != null) {
                        c13182.L$0 = s2;
                        c13182.L$1 = png2;
                        c13182.L$2 = seen;
                        c13182.L$3 = null;
                        c13182.L$4 = null;
                        c13182.label = 4;
                        objInvoke = function3.invoke(c13182);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        png3 = png2;
                        observation = (Observation) objInvoke;
                        png2 = png3;
                    }
                    Observation more3 = observation;
                    List listListOfNotNull3 = CollectionsKt.listOfNotNull((Object[]) new Observation[]{seen, more3});
                    if (s2 != null) {
                        z3 = true;
                    }
                    return new Look(listListOfNotNull3, png2, z3);
                case 3:
                    screenSession = (ScreenSession) c13182.L$4;
                    it = (ScreenSnapshot) c13182.L$3;
                    png2 = (byte[]) c13182.L$2;
                    s2 = (ScreenSnapshot) c13182.L$1;
                    function3 = (Function1) c13182.L$0;
                    ResultKt.throwOnFailure($result);
                    tree = $result;
                    ocr = ((TreeRead) tree).getOcr();
                    if (ocr == null) {
                        ocr = CollectionsKt.emptyList();
                    }
                    seen = screenSession.interfaceRead(it, ocr);
                    if (seen != null) {
                        if (seen.getText().length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            seen = null;
                        }
                    } else {
                        png = png2;
                        function2 = function3;
                        function3 = function2;
                        png2 = png;
                        seen = null;
                    }
                    if (s2 != null) {
                        c13182.L$0 = s2;
                        c13182.L$1 = png2;
                        c13182.L$2 = seen;
                        c13182.L$3 = null;
                        c13182.L$4 = null;
                        c13182.label = 4;
                        objInvoke = function3.invoke(c13182);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        png3 = png2;
                        observation = (Observation) objInvoke;
                        png2 = png3;
                    }
                    Observation more4 = observation;
                    List listListOfNotNull4 = CollectionsKt.listOfNotNull((Object[]) new Observation[]{seen, more4});
                    if (s2 != null) {
                        z3 = true;
                    }
                    return new Look(listListOfNotNull4, png2, z3);
                case 4:
                    seen = (Observation) c13182.L$2;
                    png3 = (byte[]) c13182.L$1;
                    ScreenSnapshot s4 = (ScreenSnapshot) c13182.L$0;
                    ResultKt.throwOnFailure($result);
                    s2 = s4;
                    objInvoke = $result;
                    observation = (Observation) objInvoke;
                    png2 = png3;
                    Observation more5 = observation;
                    List listListOfNotNull5 = CollectionsKt.listOfNotNull((Object[]) new Observation[]{seen, more5});
                    if (s2 != null) {
                        z3 = true;
                    }
                    return new Look(listListOfNotNull5, png2, z3);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e$iv3) {
            throw e$iv3;
        } catch (Exception e$iv4) {
            AppAccessFallbackKt.rethrowAppAccess(e$iv4);
            screenSnapshot = null;
        }
    }

    private final JsonObject onSurface(JsonObject o) {
        String key = this.surface.getFamily().getPlaceKey();
        if (Intrinsics.areEqual(key, ScreenFamily.APP_PLACE) || !o.containsKey((Object) ScreenFamily.APP_PLACE)) {
            return o;
        }
        JsonObject $this$filterKeys$iv = o;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : $this$filterKeys$iv.entrySet()) {
            String it = entry.getKey();
            if (!Intrinsics.areEqual(it, ScreenFamily.APP_PLACE)) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap $this$filterKeys$iv2 = result$iv;
        JsonNull jsonNull = (JsonElement) o.get(ScreenFamily.APP_PLACE);
        if (jsonNull == null) {
            jsonNull = JsonNull.INSTANCE;
        }
        return new JsonObject(MapsKt.plus($this$filterKeys$iv2, TuplesKt.to(key, jsonNull)));
    }
}
