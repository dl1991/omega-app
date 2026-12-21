package com.mibot.core.agent;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.protobuf.DescriptorProtos;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.action.ActionExecutor;
import com.mibot.core.action.ActionRecorder;
import com.mibot.core.action.ApprovalSettings;
import com.mibot.core.action.ConfirmChoice;
import com.mibot.core.action.OutwardPacing;
import com.mibot.core.gate.ConfirmationGate;
import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.guard.OperationGuards;
import com.mibot.core.knowledge.ChannelAdvisor;
import com.mibot.core.knowledge.ChannelFacts;
import com.mibot.core.knowledge.GuideCatalog;
import com.mibot.core.knowledge.GuideCatalogKt;
import com.mibot.core.knowledge.KnowledgeEntry;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.knowledge.KnowledgeStore;
import com.mibot.core.memory.MemoryStore;
import com.mibot.core.memory.ProfileEntry;
import com.mibot.core.memory.UserUtterances;
import com.mibot.core.model.Author;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.model.Usage;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.PlaceKind;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.record.Redactor;
import com.mibot.core.record.RunEvent;
import com.mibot.core.record.RunSink;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.replay.RouteMatcher;
import com.mibot.core.run.Delivery;
import com.mibot.core.run.Interaction;
import com.mibot.core.run.LocalInteraction;
import com.mibot.core.run.RunEventBus;
import com.mibot.core.run.RunInbox;
import com.mibot.core.run.RunOrigin;
import com.mibot.core.run.RunProvenance;
import com.mibot.core.run.RunSpec;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.CallJsonKt;
import com.mibot.core.tool.HandBack;
import com.mibot.core.tool.HandBackOutcome;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolGroups;
import com.mibot.core.tool.Verb;
import com.mibot.core.trace.RunTrace;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.userscreen.UserScreenSource;
import com.mibot.core.verify.Verifier;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.sandbox.offload.SessionsUpdateRules;
import com.openminis.app.ui.navigation.Routes;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000²\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u008e\u00022\u00020\u0001:\u0002\u008e\u0002B\u009d\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012A\b\u0002\u0010\n\u001a;\b\u0001\u0012!\u0012\u001f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u00120\b\u0002\u0010\u0017\u001a*\b\u0001\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00190\u00180\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010#\u001a\u00020!\u0012 \b\u0002\u0010$\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f\u0012\b\b\u0002\u0010&\u001a\u00020'\u0012\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020!0)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u000100\u0012\b\b\u0002\u00101\u001a\u000202\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u00105\u001a\u000206\u0012\b\b\u0002\u00107\u001a\u000208\u00123\b\u0002\u00109\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(:\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0012\b\b\u0002\u0010<\u001a\u00020=\u0012\u000e\b\u0002\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u0018\u0012\b\b\u0002\u0010@\u001a\u000202\u0012\b\b\u0002\u0010A\u001a\u000202\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010C\u0012\b\b\u0002\u0010D\u001a\u000202\u0012\b\b\u0002\u0010E\u001a\u00020F\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010H¢\u0006\u0004\bI\u0010JJ$\u0010\u008b\u0001\u001a\u00020\r2\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0086@¢\u0006\u0003\u0010\u0090\u0001J+\u0010\u008b\u0001\u001a\u00020\r2\u0007\u0010\u0091\u0001\u001a\u00020\u00072\u0010\b\u0002\u0010\u0092\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010\u0018H\u0086@¢\u0006\u0003\u0010\u0094\u0001JH\u0010\u0095\u0001\u001a\u00020\r2\u0007\u0010\u0091\u0001\u001a\u00020\u00072\u000e\u0010\u0092\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010\u00182\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u00012\b\u0010\u0096\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u0007H\u0082@¢\u0006\u0003\u0010\u0098\u0001J5\u0010\u0099\u0001\u001a\u00020\r2\u0007\u0010\u0091\u0001\u001a\u00020\u00072\u000e\u0010\u0092\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010\u00182\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0082@¢\u0006\u0003\u0010\u009a\u0001J\u0010\u0010\u009b\u0001\u001a\u00020\u000eH\u0082@¢\u0006\u0003\u0010\u009c\u0001J\u001a\u0010\u009d\u0001\u001a\u00020\u000e2\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001H\u0086@¢\u0006\u0003\u0010 \u0001J\u001a\u0010¡\u0001\u001a\u0002022\b\u0010¢\u0001\u001a\u00030£\u0001H\u0086@¢\u0006\u0003\u0010¤\u0001J\u0019\u0010¡\u0001\u001a\u0002022\u0007\u0010¥\u0001\u001a\u00020\u0007H\u0086@¢\u0006\u0003\u0010¦\u0001J\u0019\u0010§\u0001\u001a\u0002022\u0007\u0010¨\u0001\u001a\u00020\u0007H\u0086@¢\u0006\u0003\u0010¦\u0001J\u0010\u0010©\u0001\u001a\u0002022\u0007\u0010ª\u0001\u001a\u00020\u0007J\u0019\u0010«\u0001\u001a\u0002022\u0007\u0010¬\u0001\u001a\u000202H\u0086@¢\u0006\u0003\u0010\u00ad\u0001J\u001a\u0010«\u0001\u001a\u0002022\b\u0010®\u0001\u001a\u00030¯\u0001H\u0086@¢\u0006\u0003\u0010°\u0001J\u0007\u0010±\u0001\u001a\u00020\u000eJ5\u0010²\u0001\u001a\u00020\r2\u0007\u0010³\u0001\u001a\u00020\u00072\u000e\u0010´\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010\u00182\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0082@¢\u0006\u0003\u0010\u009a\u0001J\u001f\u0010µ\u0001\u001a\u00020\u000e2\n\u0010¶\u0001\u001a\u0005\u0018\u00010·\u00012\b\u0010¸\u0001\u001a\u00030¹\u0001H\u0002J&\u0010º\u0001\u001a\u00020\u000e2\u000f\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010\u0083\u00012\n\u0010½\u0001\u001a\u0005\u0018\u00010¾\u0001H\u0002JL\u0010¿\u0001\u001a\u00020\u000e2\u000f\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010\u0083\u00012\n\u0010À\u0001\u001a\u0005\u0018\u00010Á\u00012\u0014\u0010Â\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070Ã\u00012\u0007\u0010Ä\u0001\u001a\u00020\tH\u0082@¢\u0006\u0003\u0010Å\u0001J\u001e\u0010Æ\u0001\u001a\u00020\u00072\u0007\u0010³\u0001\u001a\u00020\u00072\n\u0010Ç\u0001\u001a\u0005\u0018\u00010È\u0001H\u0002J\"\u0010É\u0001\u001a\u0004\u0018\u00010\u00072\u000e\u0010Ê\u0001\u001a\t\u0012\u0005\u0012\u00030¾\u00010\u0018H\u0082@¢\u0006\u0003\u0010Ë\u0001J-\u0010Ì\u0001\u001a\u0002022\u000f\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010\u0083\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0082@¢\u0006\u0003\u0010Í\u0001J1\u0010Ì\u0001\u001a\u0002022\u000f\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010\u0083\u00012\u000e\u0010Î\u0001\u001a\t\u0012\u0005\u0012\u00030Ï\u00010\u0018H\u0082@¢\u0006\u0003\u0010Ð\u0001J-\u0010Ñ\u0001\u001a\u0002022\u000f\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010\u0083\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0082@¢\u0006\u0003\u0010Í\u0001J\u008a\u0001\u0010Ò\u0001\u001a\u0011\u0012\u0005\u0012\u00030Ó\u0001\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00192\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u000e\u0010»\u0001\u001a\t\u0012\u0005\u0012\u00030¼\u00010\u00182\u000e\u0010Ô\u0001\u001a\t\u0012\u0005\u0012\u00030Õ\u00010\u00182\b\u0010Ö\u0001\u001a\u00030×\u00012\u0007\u0010Ä\u0001\u001a\u00020\t2\u0013\u0010Ø\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e0\f2\u0015\u0010Ù\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fH\u0082@¢\u0006\u0003\u0010Ú\u0001J6\u0010Û\u0001\u001a\u00020\u000e2\u000f\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010\u0083\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0007\u0010Ä\u0001\u001a\u00020\tH\u0082@¢\u0006\u0003\u0010Ü\u0001J \u0010Ý\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0007\u0010Ä\u0001\u001a\u00020\tH\u0002J\u0089\u0002\u0010Þ\u0001\u001a\u0004\u0018\u00010\r2\b\u0010ß\u0001\u001a\u00030à\u00012\u000e\u0010á\u0001\u001a\t\u0012\u0005\u0012\u00030â\u00010\u00182\u000f\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010\u0083\u00012\u000e\u0010Ô\u0001\u001a\t\u0012\u0005\u0012\u00030Õ\u00010\u00182\b\u0010ã\u0001\u001a\u00030ä\u00012\b\u0010å\u0001\u001a\u00030æ\u00012\b\u0010Ö\u0001\u001a\u00030×\u00012\u0007\u0010Ä\u0001\u001a\u00020\t2\u0007\u0010¥\u0001\u001a\u00020\u00072\t\u0010ç\u0001\u001a\u0004\u0018\u00010\u00072\t\u0010è\u0001\u001a\u0004\u0018\u00010\u00072\t\u0010é\u0001\u001a\u0004\u0018\u00010\u00072\u0015\u0010ê\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u000e0\f2\u0014\u0010ë\u0001\u001a\u000f\u0012\u0005\u0012\u00030Á\u0001\u0012\u0004\u0012\u00020\u000e0\f2\r\u0010ì\u0001\u001a\b\u0012\u0004\u0012\u0002020)2-\u0010í\u0001\u001a(\u0012\u0005\u0012\u00030ï\u0001\u0012\u0007\u0012\u0005\u0018\u00010ð\u0001\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ñ\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00070î\u0001H\u0082@¢\u0006\u0003\u0010ò\u0001J\u0013\u0010ó\u0001\u001a\u0002022\b\u0010¸\u0001\u001a\u00030¹\u0001H\u0002J\u0016\u0010ô\u0001\u001a\u0004\u0018\u00010\u00072\t\u0010õ\u0001\u001a\u0004\u0018\u00010\u0007H\u0002JI\u0010ö\u0001\u001a\u0004\u0018\u00010\r2\u0007\u0010\u0091\u0001\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00072\u0007\u0010Ä\u0001\u001a\u00020\t2\b\u0010÷\u0001\u001a\u00030ø\u00012\u0011\u0010»\u0001\u001a\f\u0012\u0005\u0012\u00030¼\u0001\u0018\u00010\u0083\u0001H\u0082@¢\u0006\u0003\u0010ù\u0001J\u009f\u0001\u0010ú\u0001\u001a\u00020\r2\u0007\u0010\u0091\u0001\u001a\u00020\u00072\u000f\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010\u0083\u00012\u000e\u0010Ô\u0001\u001a\t\u0012\u0005\u0012\u00030Õ\u00010\u00182\u0007\u0010Ä\u0001\u001a\u00020\t2\u0014\u0010Â\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070Ã\u00012\n\u0010À\u0001\u001a\u0005\u0018\u00010Á\u00012\b\u0010û\u0001\u001a\u00030ü\u00012\b\u0010÷\u0001\u001a\u00030ø\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u00012\n\b\u0002\u0010ý\u0001\u001a\u00030þ\u00012\f\b\u0002\u0010ÿ\u0001\u001a\u0005\u0018\u00010\u0080\u0002H\u0082@¢\u0006\u0003\u0010\u0081\u0002J\t\u0010\u0082\u0002\u001a\u00020!H\u0002J\u0012\u0010\u0083\u0002\u001a\u00020\u00072\u0007\u0010\u0084\u0002\u001a\u00020\u0007H\u0002J\u0019\u0010\u0085\u0002\u001a\u00020\u000e2\r\u0010\u0086\u0002\u001a\b\u0012\u0004\u0012\u00020\u000e0)H\u0082\bJ\u0013\u0010\u0087\u0002\u001a\u00020\u000e2\b\u0010½\u0001\u001a\u00030\u0088\u0002H\u0002J\u0015\u0010\u0089\u0002\u001a\u00030\u008a\u00022\t\u0010\u008b\u0002\u001a\u0004\u0018\u00010\rH\u0002J\u0013\u0010\u008c\u0002\u001a\u00030\u008d\u00022\u0007\u0010\u0084\u0002\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000RI\u0010\n\u001a;\b\u0001\u0012!\u0012\u001f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010KR\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R8\u0010\u0017\u001a*\b\u0001\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00190\u00180\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010LR\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010$\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010LR\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020!0)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R;\u00109\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(:\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010KR\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010O\u001a\u00020P¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u000e\u0010\u0015\u001a\u00020SX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010WX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010\\X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010^\u001a\u0004\u0018\u00010\u00072\b\u0010]\u001a\u0004\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u000e\u0010a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010b\u001a\b\u0012\u0004\u0012\u00020\r0cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\r0e¢\u0006\b\n\u0000\u001a\u0004\bf\u0010gR\u0014\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00070\u00188F¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00070m8F¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0016\u0010p\u001a\u0004\u0018\u00010q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010sR\u000e\u0010t\u001a\u00020uX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010v\u001a\u0004\u0018\u00010wX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010x\u001a\u0004\u0018\u00010yX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010~\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u007f\u001a\u00030\u0080\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0081\u0001\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\t0\u0083\u00010\u0082\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0085\u0001\u001a\u00030\u0086\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u00018F¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008f\u0002"}, d2 = {"Lcom/mibot/core/agent/AgentLoop;", "", "model", "Lcom/mibot/core/model/ChatModel;", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "basePrompt", "", "maxSteps", "", "gate", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lcom/mibot/core/agent/TaskState;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "setWaiting", "Lkotlin/coroutines/Continuation;", "knowledge", "Lcom/mibot/core/knowledge/KnowledgeStore;", "sink", "Lcom/mibot/core/record/RunSink;", "installedApps", "", "Lkotlin/Pair;", "verifier", "Lcom/mibot/core/verify/Verifier;", "confirmations", "Lcom/mibot/core/gate/ConfirmationGate;", "approvals", "Lcom/mibot/core/action/ApprovalSettings;", "confirmTimeoutMs", "", "selfPackage", "inputTimeoutMs", "channelFacts", "Lcom/mibot/core/knowledge/ChannelFacts;", "flags", "Lcom/mibot/core/agent/SpeedFlags;", "clock", "Lkotlin/Function0;", "router", "Lcom/mibot/core/agent/ModelRouter;", "intentJudge", "routes", "Lcom/mibot/core/replay/RouteMatcher;", Routes.SKILLS, "Lcom/mibot/core/knowledge/GuideCatalog;", "recommendSkills", "", Routes.MEMORY, "Lcom/mibot/core/memory/MemoryStore;", "zone", "Ljava/time/ZoneId;", "retry", "Lcom/mibot/core/agent/RetryPolicy;", "beforeAccept", "answer", "Lcom/mibot/core/agent/BeforeAccept;", "interaction", "Lcom/mibot/core/run/Interaction;", "profileSnapshot", "Lcom/mibot/core/memory/ProfileEntry;", "autonomous", "streamReplies", "userScreens", "Lcom/mibot/core/userscreen/UserScreenSource;", "reviewFinalAnswer", "outwardPacing", "Lcom/mibot/core/action/OutwardPacing;", "trace", "Lcom/mibot/core/trace/RunTrace;", "<init>", "(Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/tool/ToolDispatcher;Ljava/lang/String;ILkotlin/jvm/functions/Function2;Lcom/mibot/core/knowledge/KnowledgeStore;Lcom/mibot/core/record/RunSink;Lkotlin/jvm/functions/Function1;Lcom/mibot/core/verify/Verifier;Lcom/mibot/core/gate/ConfirmationGate;Lcom/mibot/core/action/ApprovalSettings;Ljava/lang/Long;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lcom/mibot/core/agent/SpeedFlags;Lkotlin/jvm/functions/Function0;Lcom/mibot/core/agent/ModelRouter;Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/replay/RouteMatcher;Lcom/mibot/core/knowledge/GuideCatalog;ZLcom/mibot/core/memory/MemoryStore;Ljava/time/ZoneId;Lcom/mibot/core/agent/RetryPolicy;Lkotlin/jvm/functions/Function2;Lcom/mibot/core/run/Interaction;Ljava/util/List;ZZLcom/mibot/core/userscreen/UserScreenSource;ZLcom/mibot/core/action/OutwardPacing;Lcom/mibot/core/trace/RunTrace;)V", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function1;", "getFlags", "()Lcom/mibot/core/agent/SpeedFlags;", "events", "Lcom/mibot/core/run/RunEventBus;", "getEvents", "()Lcom/mibot/core/run/RunEventBus;", "Lcom/mibot/core/agent/RecordOrder;", "caller", "Lcom/mibot/core/agent/ModelCaller;", "intentGate", "Lcom/mibot/core/agent/IntentGate;", "routeMatcher", "ctx", "Lcom/mibot/core/agent/ContextBuilder;", ToolGroups.SCREENS, "Lcom/mibot/core/agent/UserScreenTurns;", "value", "taskText", "getTaskText", "()Ljava/lang/String;", "latestWords", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "usedMemory", "usedMemoryIds", "getUsedMemoryIds", "()Ljava/util/List;", "usedGroups", "", "getUsedGroups", "()Ljava/util/Set;", "utterances", "Lcom/mibot/core/memory/UserUtterances;", "getUtterances", "()Lcom/mibot/core/memory/UserUtterances;", "user", "Lcom/mibot/core/agent/UserExchange;", "replay", "Lcom/mibot/core/agent/RouteReplay;", "job", "Lkotlinx/coroutines/Job;", "gateState", "cancelRequested", "interruptedStep", "earlierGoals", "lastEnd", "review", "Lcom/mibot/core/agent/AnswerReview;", SessionStorage.MEDIA_DIR, "", "", "gapsNudged", "provenance", "Lcom/mibot/core/run/RunProvenance;", "activeAsk", "Lcom/mibot/core/run/Delivery$Ask;", "getActiveAsk", "()Lcom/mibot/core/run/Delivery$Ask;", "run", "spec", "Lcom/mibot/core/run/RunSpec;", "inbox", "Lcom/mibot/core/run/RunInbox;", "(Lcom/mibot/core/run/RunSpec;Lcom/mibot/core/run/RunInbox;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MainScreenWatch.KEY_TASK, "priorTurns", "Lcom/mibot/core/agent/Turn;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runInternal", "runProvenance", "threadId", "(Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/run/RunInbox;Lcom/mibot/core/run/RunProvenance;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runLoop", "(Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/run/RunInbox;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitGate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "noteOutcome", "outcome", "Lcom/mibot/core/agent/RunOutcome;", "(Lcom/mibot/core/agent/RunOutcome;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeAfterTakeover", "result", "Lcom/mibot/core/tool/HandBack;", "(Lcom/mibot/core/tool/HandBack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppsAfterTask.KEY_NOTE, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answerInput", "text", "cancelInput", "askId", "answerConfirmation", "approved", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "choice", "Lcom/mibot/core/action/ConfirmChoice;", "(Lcom/mibot/core/action/ConfirmChoice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "loop", "raw", "rawPrior", "noteResultEvents", "verb", "Lcom/mibot/core/tool/Verb;", "content", "Lkotlinx/serialization/json/JsonObject;", "injectKnowledge", "history", "Lcom/mibot/core/model/Message;", "e", "Lcom/mibot/core/knowledge/KnowledgeEntry;", "appendRuntimeState", "place", "Lcom/mibot/core/observation/Place;", "labels", "", "step", "(Ljava/util/List;Lcom/mibot/core/observation/Place;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ownWords", "shown", "Lcom/mibot/core/agent/UserScreenTurns$Rendered;", "channelLine", "matched", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appendSteers", "(Ljava/util/List;Lcom/mibot/core/run/RunInbox;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updates", "Lcom/mibot/core/run/RunInbox$UserSteer;", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "keepFinished", "routedOrRedirect", "Lcom/mibot/core/model/ModelReply;", "specs", "Lcom/mibot/core/model/ToolSpec;", "track", "Lcom/mibot/core/agent/StepTrack;", "restarted", "onText", "(Lcom/mibot/core/run/RunInbox;Ljava/util/List;Ljava/util/List;Lcom/mibot/core/agent/StepTrack;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "keepInterrupted", "(Ljava/util/List;Lcom/mibot/core/run/RunInbox;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "previewFor", "batch", "first", "Lcom/mibot/core/model/Part$ToolCall;", "skipped", "Lcom/mibot/core/model/Part$ToolResult;", "guards", "Lcom/mibot/core/guard/OperationGuards;", "executor", "Lcom/mibot/core/action/ActionExecutor;", "tool", HelperHandoff.KEY_REASON, "narration", "recordReply", KnowledgeIndex.APP, "steerWaiting", "noteVerdicts", "Lkotlin/Function3;", "Lcom/mibot/core/agent/BatchStep;", "Lcom/mibot/core/tool/ToolExecution;", "Lcom/mibot/core/guard/GuardVerdict;", "(Lcom/mibot/core/model/Part$ToolCall;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/mibot/core/guard/OperationGuards;Lcom/mibot/core/action/ActionExecutor;Lcom/mibot/core/agent/StepTrack;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ranAnyStep", "owedFollowUp", "answered", "conclude", "facts", "Lcom/mibot/core/agent/ReviewFacts;", "(Ljava/lang/String;Ljava/lang/String;ILcom/mibot/core/agent/ReviewFacts;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finalTurn", "recorder", "Lcom/mibot/core/action/ActionRecorder;", "closeout", "Lcom/mibot/core/agent/Closeout;", "completion", "Lcom/mibot/core/agent/CompletionPlan;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/Map;Lcom/mibot/core/observation/Place;Lcom/mibot/core/action/ActionRecorder;Lcom/mibot/core/agent/ReviewFacts;Lcom/mibot/core/run/RunInbox;Lcom/mibot/core/agent/Closeout;Lcom/mibot/core/agent/CompletionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MainScreenWatch.KEY_NOW, "detail", "s", "record", "block", "emit", "Lcom/mibot/core/record/RunEvent;", "ended", "Lcom/mibot/core/record/RunEvent$TaskEnded;", "end", "waitingEvent", "Lcom/mibot/core/record/RunEvent$State;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgentLoop {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long DEFAULT_INPUT_TIMEOUT_MS = 900000;
    public static final int DEFAULT_MAX_STEPS = 60;
    private static final String PAYMENT = "payment";
    public static final String STEER_MARKER = "<user_interjection>";
    public static final String UNCONFIRMED_NOTE = "未确认:";
    public static final int UNLIMITED_STEPS = Integer.MAX_VALUE;
    public static final String VERIFYING_NOTE = "正在核实结果";
    private final MutableStateFlow<TaskState> _state;
    private final ApprovalSettings approvals;
    private final boolean autonomous;
    private final String basePrompt;
    private final Function2<String, Continuation<? super BeforeAccept>, Object> beforeAccept;
    private final ModelCaller caller;
    private volatile boolean cancelRequested;
    private final Function1<Continuation<? super ChannelFacts>, Object> channelFacts;
    private final Function0<Long> clock;
    private final ConfirmationGate confirmations;
    private ContextBuilder ctx;
    private List<String> earlierGoals;
    private final RunEventBus events;
    private final SpeedFlags flags;
    private boolean gapsNudged;
    private final Function2<Function1<? super TaskState, Unit>, Continuation<? super Unit>, Object> gate;
    private volatile TaskState gateState;
    private final Function1<Continuation<? super List<Pair<String, String>>>, Object> installedApps;
    private final IntentGate intentGate;
    private final Interaction interaction;
    private volatile int interruptedStep;
    private volatile Job job;
    private final KnowledgeStore knowledge;
    private volatile TaskState lastEnd;
    private String latestWords;
    private final int maxSteps;
    private final Map<Integer, List<Integer>> media;
    private final MemoryStore memory;
    private final ChatModel model;
    private final OutwardPacing outwardPacing;
    private final List<ProfileEntry> profileSnapshot;
    private RunProvenance provenance;
    private final boolean recommendSkills;
    private final RouteReplay replay;
    private final AnswerReview review;
    private final boolean reviewFinalAnswer;
    private final RouteMatcher routeMatcher;
    private UserScreenTurns screens;
    private final String selfPackage;
    private final RecordOrder sink;
    private final GuideCatalog skills;
    private final StateFlow<TaskState> state;
    private final boolean streamReplies;
    private volatile String taskText;
    private final ToolDispatcher tools;
    private final RunTrace trace;
    private volatile List<String> usedMemory;
    private final UserExchange user;
    private final UserScreenSource userScreens;
    private final Verifier verifier;
    private final ZoneId zone;

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$appendRuntimeState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0, 0, 0, 0, 0}, l = {783}, m = "appendRuntimeState", n = {"this", "history", "place", "labels", "step"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class C11261 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C11261(Continuation<? super C11261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoop.this.appendRuntimeState(null, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$appendSteers$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0, 0, 0, 0}, l = {812}, m = "appendSteers", n = {"this", "history", "updates", "update"}, s = {"L$0", "L$1", "L$2", "L$4"})
    static final class C11272 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C11272(Continuation<? super C11272> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoop.this.appendSteers((List<Message>) null, (List<RunInbox.UserSteer>) null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$awaitGate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0}, l = {300}, m = "awaitGate", n = {"this"}, s = {"L$0"})
    static final class C11281 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11281(Continuation<? super C11281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoop.this.awaitGate(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$batch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {907, 914}, m = "batch", n = {"this", "first", "skipped", "history", "guards", "executor", "track", "recordReply", KnowledgeIndex.APP, "steps", "runner", "step", "started", "this", "first", "history", "guards", "executor", "track", "recordReply", KnowledgeIndex.APP, "runner", "exec", "step", "durationMs", "isError"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "J$0", "I$1"})
    static final class C11291 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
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

        C11291(Continuation<? super C11291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoop.this.batch(null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$channelLine$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0, 0}, l = {799}, m = "channelLine", n = {"this", "matched"}, s = {"L$0", "L$1"})
    static final class C11301 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11301(Continuation<? super C11301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoop.this.channelLine(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$conclude$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0, 0, 1, 1, 1, 1}, l = {963, 967}, m = "conclude", n = {"this", "answer", "this", "answer", "history", "step"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0"})
    static final class C11311 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11311(Continuation<? super C11311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoop.this.conclude(null, null, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$finalTurn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 5, 5, 5, 5, 5}, l = {993, 994, DescriptorProtos.Edition.EDITION_PROTO2_VALUE, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, PointerIconCompat.TYPE_GRAB, 1024}, m = "finalTurn", n = {"this", MainScreenWatch.KEY_TASK, "history", "specs", "labels", "place", "recorder", "facts", "inbox", "closeout", "step", "attempt", "this", MainScreenWatch.KEY_TASK, "history", "specs", "labels", "place", "recorder", "facts", "inbox", "closeout", "step", "attempt", "this", MainScreenWatch.KEY_TASK, "history", "specs", "labels", "place", "recorder", "facts", "inbox", "closeout", "step", "attempt", "asked", "this", MainScreenWatch.KEY_TASK, "history", "specs", "labels", "place", "recorder", "facts", "inbox", "closeout", "text", "calls", "reply", NotificationCompat.CATEGORY_CALL, "step", "this", "recorder", NotificationCompat.CATEGORY_CALL, "step", "started"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "L$0", "L$1", "L$2", "I$0", "J$0"})
    static final class C11321 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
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

        C11321(Continuation<? super C11321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoop.this.finalTurn(null, null, null, 0, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$keepFinished$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {}, l = {836}, m = "keepFinished", n = {}, s = {})
    static final class C11331 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11331(Continuation<? super C11331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoop.this.keepFinished(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$loop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22}, l = {344, 348, 417, 427, 483, 485, 490, 492, 497, TarConstants.SPARSELEN_GNU_SPARSE, 511, 516, 549, 575, 596, 599, 633, 641, 651, 734, 750, 751, 753, 755}, m = "loop", n = {"this", "raw", "rawPrior", "inbox", "shots", "this", "raw", "rawPrior", "inbox", "opening", MainScreenWatch.KEY_TASK, "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "context", "block", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "matched", "index", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intentAssessed", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "reviewRoute", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "asked", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intentAssessed", "asked", "reply", "used", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "asked", "reply", "used", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "reply", "text", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "text", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "reply", "used", "text", "tool", "first", "args", "verb", "advice", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "retryWaitMs", "repliedAtMs", "latencyMs", "offScreen", "this", "inbox", "opening", MainScreenWatch.KEY_TASK, "priorTurns", "openGroups", "batchSpec", "everything", "specs", "guards", "recorder", "executor", "acted", "paymentHandedOver", "answered", "followUpNudged", AppsAfterTask.KEY_NOTE, "labels", "history", "visitedSites", "place", "stuck", "lastProgressVersion", "track", "completion", "newData", "intent", "intentAssessed", "emptyNudged", "resultReadNudged", "languageNudged", "leakNudged", "step", "this", "inbox", MainScreenWatch.KEY_TASK, "openGroups", "batchSpec", "specs", "recorder", "acted", "paymentHandedOver", "labels", "history", "place"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "L$28", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "L$28", "L$29", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "L$28", "L$29", "L$30", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "L$28", "L$29", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "L$28", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "L$28", "L$29", "L$30", "L$31", "L$32", "L$33", "L$34", "L$35", "I$0", "I$1", "I$2", "I$3", "I$4", "J$0", "J$1", "J$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11"})
    static final class C11341 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$20;
        Object L$21;
        Object L$22;
        Object L$23;
        Object L$24;
        Object L$25;
        Object L$26;
        Object L$27;
        Object L$28;
        Object L$29;
        Object L$3;
        Object L$30;
        Object L$31;
        Object L$32;
        Object L$33;
        Object L$34;
        Object L$35;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11341(Continuation<? super C11341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoop.this.loop(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$runInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0, 0}, l = {264}, m = "runInternal", n = {"this", "inbox"}, s = {"L$0", "L$1"})
    static final class C11371 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11371(Continuation<? super C11371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoop.this.runInternal(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$runLoop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0}, l = {278}, m = "runLoop", n = {"this"}, s = {"L$0"})
    static final class C11391 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11391(Continuation<? super C11391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoop.this.runLoop(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AgentLoop(ChatModel model, ToolDispatcher tools, String basePrompt, int i, Function2<? super Function1<? super TaskState, Unit>, ? super Continuation<? super Unit>, ? extends Object> gate, KnowledgeStore knowledgeStore, RunSink sink, Function1<? super Continuation<? super List<Pair<String, String>>>, ? extends Object> installedApps, Verifier verifier, ConfirmationGate confirmationGate, ApprovalSettings approvals, Long l, String str, long j, Function1<? super Continuation<? super ChannelFacts>, ? extends Object> function1, SpeedFlags flags, Function0<Long> clock, ModelRouter modelRouter, ChatModel chatModel, RouteMatcher routeMatcher, GuideCatalog guideCatalog, boolean z, MemoryStore memoryStore, ZoneId zone, RetryPolicy retry, Function2<? super String, ? super Continuation<? super BeforeAccept>, ? extends Object> beforeAccept, Interaction interaction, List<ProfileEntry> profileSnapshot, boolean z2, boolean z3, UserScreenSource userScreenSource, boolean z4, OutwardPacing outwardPacing, RunTrace runTrace) {
        IntentGate intentGate;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(basePrompt, "basePrompt");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(installedApps, "installedApps");
        Intrinsics.checkNotNullParameter(approvals, "approvals");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(retry, "retry");
        Intrinsics.checkNotNullParameter(beforeAccept, "beforeAccept");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(profileSnapshot, "profileSnapshot");
        Intrinsics.checkNotNullParameter(outwardPacing, "outwardPacing");
        this.model = model;
        this.tools = tools;
        this.basePrompt = basePrompt;
        this.maxSteps = i;
        this.gate = gate;
        this.knowledge = knowledgeStore;
        this.installedApps = installedApps;
        this.verifier = verifier;
        this.confirmations = confirmationGate;
        this.approvals = approvals;
        this.selfPackage = str;
        this.channelFacts = function1;
        this.flags = flags;
        this.clock = clock;
        this.skills = guideCatalog;
        this.recommendSkills = z;
        this.memory = memoryStore;
        this.zone = zone;
        this.beforeAccept = beforeAccept;
        this.interaction = interaction;
        this.profileSnapshot = profileSnapshot;
        this.autonomous = z2;
        this.streamReplies = z3;
        this.userScreens = userScreenSource;
        this.reviewFinalAnswer = z4;
        this.outwardPacing = outwardPacing;
        this.trace = runTrace;
        if ((this.maxSteps > 0) != true) {
            throw new IllegalArgumentException("maxSteps must be positive".toString());
        }
        this.tools.setCaptureTargets(this.flags.getReplay());
        RunEventBus runEventBus = new RunEventBus();
        runEventBus.subscribe(sink);
        RunTrace runTrace2 = this.trace;
        if (runTrace2 != null) {
            runEventBus.subscribe(runTrace2);
        }
        this.events = runEventBus;
        final RecordOrder recordOrder = new RecordOrder(this.events);
        this.tools.setObserver(new Function1() { // from class: com.mibot.core.agent.AgentLoop$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentLoop.sink$lambda$5$lambda$4(this.f$0, recordOrder, (Observation) obj);
            }
        });
        this.sink = recordOrder;
        this.caller = new ModelCaller(this.model, this.tools, modelRouter, this.flags, retry, new AgentLoop$caller$1(this), new AgentLoop$caller$2(this), this.autonomous, this.trace);
        ContextBudget contextBudget = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (chatModel != null) {
            ChatModel chatModel2 = this.model;
            intentGate = new IntentGate(chatModel, chatModel2 == chatModel ? null : chatModel2);
        } else {
            intentGate = null;
        }
        this.intentGate = intentGate;
        this.routeMatcher = routeMatcher;
        this.ctx = new ContextBuilder(contextBudget, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        this.latestWords = "";
        this._state = StateFlowKt.MutableStateFlow(TaskState.Idle.INSTANCE);
        this.state = FlowKt.asStateFlow(this._state);
        this.usedMemory = CollectionsKt.emptyList();
        this.user = new UserExchange(this.tools, this.confirmations, l, j, new Function0() { // from class: com.mibot.core.agent.AgentLoop$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getUtterances();
            }
        }, new Function1() { // from class: com.mibot.core.agent.AgentLoop$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentLoop.user$lambda$9(this.f$0, (TaskState) obj);
            }
        }, new AgentLoop$user$3(this), new AgentLoop$user$4(this));
        this.replay = routeMatcher != null ? new RouteReplay(routeMatcher, this.tools, new AgentLoop$replay$1$1(this), new Function1() { // from class: com.mibot.core.agent.AgentLoop$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentLoop.replay$lambda$11$lambda$10(this.f$0, (TaskState.Running) obj);
            }
        }, new AgentLoop$replay$1$3(this), this.clock) : null;
        this.gateState = TaskState.Idle.INSTANCE;
        this.earlierGoals = CollectionsKt.emptyList();
        this.review = new AnswerReview(this.tools, this.verifier, new AgentLoop$review$1(this), new AgentLoop$review$2(this));
        this.media = new LinkedHashMap();
        this.provenance = new RunProvenance(null, null, 3, null);
    }

    public /* synthetic */ AgentLoop(ChatModel chatModel, ToolDispatcher toolDispatcher, String str, int i, Function2 function2, KnowledgeStore knowledgeStore, RunSink runSink, Function1 function1, Verifier verifier, ConfirmationGate confirmationGate, ApprovalSettings approvalSettings, Long l, String str2, long j, Function1 function3, SpeedFlags speedFlags, Function0 function0, ModelRouter modelRouter, ChatModel chatModel2, RouteMatcher routeMatcher, GuideCatalog guideCatalog, boolean z, MemoryStore memoryStore, ZoneId zoneId, RetryPolicy retryPolicy, Function2 function4, Interaction interaction, List list, boolean z2, boolean z3, UserScreenSource userScreenSource, boolean z4, OutwardPacing outwardPacing, RunTrace runTrace, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, toolDispatcher, str, (i2 & 8) != 0 ? 60 : i, (i2 & 16) != 0 ? new AnonymousClass1(null) : function2, (i2 & 32) != 0 ? null : knowledgeStore, (i2 & 64) != 0 ? RunSink.INSTANCE.getNONE() : runSink, (i2 & 128) != 0 ? new AnonymousClass2(null) : function1, (i2 & 256) != 0 ? null : verifier, (i2 & 512) != 0 ? new ConfirmationGate() : confirmationGate, (i2 & 1024) != 0 ? ApprovalSettings.INSTANCE.getASK() : approvalSettings, (i2 & 2048) != 0 ? null : l, (i2 & 4096) != 0 ? null : str2, (i2 & 8192) != 0 ? 900000L : j, (i2 & 16384) != 0 ? null : function3, (32768 & i2) != 0 ? SpeedFlags.INSTANCE.getOFF() : speedFlags, (65536 & i2) != 0 ? AnonymousClass3.INSTANCE : function0, (131072 & i2) != 0 ? null : modelRouter, (262144 & i2) != 0 ? null : chatModel2, (524288 & i2) != 0 ? null : routeMatcher, (1048576 & i2) != 0 ? null : guideCatalog, (2097152 & i2) != 0 ? true : z, (4194304 & i2) != 0 ? null : memoryStore, (8388608 & i2) != 0 ? ZoneId.systemDefault() : zoneId, (16777216 & i2) != 0 ? new RetryPolicy(0, 0L, 0L, 0L, 0L, null, 63, null) : retryPolicy, (33554432 & i2) != 0 ? new AnonymousClass4(null) : function4, (67108864 & i2) != 0 ? LocalInteraction.INSTANCE : interaction, (134217728 & i2) != 0 ? CollectionsKt.emptyList() : list, (268435456 & i2) != 0 ? false : z2, (536870912 & i2) != 0 ? false : z3, (1073741824 & i2) != 0 ? null : userScreenSource, (i2 & Integer.MIN_VALUE) != 0 ? true : z4, (i3 & 1) != 0 ? OutwardPacing.INSTANCE.getOff() : outwardPacing, (i3 & 2) != 0 ? null : runTrace);
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$1, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", "Lcom/mibot/core/agent/TaskState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop$1", f = "AgentLoop.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Function1<? super TaskState, ? extends Unit>, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Function1<? super TaskState, ? extends Unit> function1, Continuation<? super Unit> continuation) {
            return invoke2((Function1<? super TaskState, Unit>) function1, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Function1<? super TaskState, Unit> function1, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$2, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop$2", f = "AgentLoop.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super List<? extends Pair<? extends String, ? extends String>>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends Pair<? extends String, ? extends String>>> continuation) {
            return invoke2((Continuation<? super List<Pair<String, String>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super List<Pair<String, String>>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return CollectionsKt.emptyList();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final SpeedFlags getFlags() {
        return this.flags;
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$3, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$4, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/agent/BeforeAccept$Accept;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop$4", f = "AgentLoop.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<String, Continuation<? super BeforeAccept.Accept>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super BeforeAccept.Accept> continuation) {
            return ((AnonymousClass4) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return BeforeAccept.Accept.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final RunEventBus getEvents() {
        return this.events;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sink$lambda$5$lambda$4(AgentLoop this$0, RecordOrder $order, Observation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            $order.observed(RunEvent.Observed.INSTANCE.of(it));
        } catch (CancellationException e$iv) {
            throw e$iv;
        } catch (Throwable th) {
        }
        return Unit.INSTANCE;
    }

    public final String getTaskText() {
        return this.taskText;
    }

    public final StateFlow<TaskState> getState() {
        return this.state;
    }

    public final List<String> getUsedMemoryIds() {
        return this.usedMemory;
    }

    public final Set<String> getUsedGroups() {
        return this.tools.getUsed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserUtterances getUtterances() {
        return this.tools.getUtterances();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit user$lambda$9(AgentLoop this$0, TaskState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this$0._state.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit replay$lambda$11$lambda$10(AgentLoop this$0, TaskState.Running r) {
        Intrinsics.checkNotNullParameter(r, "r");
        this$0.gateState = r;
        this$0._state.setValue(r);
        return Unit.INSTANCE;
    }

    public final Delivery.Ask getActiveAsk() {
        return this.user.getActiveAsk();
    }

    public final Object run(RunSpec spec, RunInbox inbox, Continuation<? super TaskState> continuation) {
        return runInternal(spec.getGoal(), spec.getPriorTurns(), inbox, spec.getProvenance(), spec.getThreadId(), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object run$default(AgentLoop agentLoop, String str, List list, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return agentLoop.run(str, (List<Turn>) list, (Continuation<? super TaskState>) continuation);
    }

    public final Object run(String task, List<Turn> list, Continuation<? super TaskState> continuation) {
        return runInternal(task, list, null, new RunProvenance(null, null, 3, null), ImagesContract.LOCAL, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:59:0x0115  */
    /* JADX WARN: Code duplicated, block: B:76:0x013e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.mibot.core.run.RunInbox] */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.mibot.core.run.RunInbox] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object runInternal(String str, List<Turn> list, RunInbox runInbox, RunProvenance runProvenance, String str2, Continuation<? super TaskState> continuation) throws Throwable {
        C11371 c11371;
        AgentLoop agentLoop;
        String str3;
        TaskState taskState;
        Object objRunLoop;
        String strName;
        if (continuation instanceof C11371) {
            c11371 = (C11371) continuation;
            if ((c11371.label & Integer.MIN_VALUE) != 0) {
                c11371.label -= Integer.MIN_VALUE;
            } else {
                c11371 = new C11371(continuation);
            }
        } else {
            c11371 = new C11371(continuation);
        }
        C11371 c11372 = c11371;
        Object obj = c11372.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        RunInbox runInbox2 = c11372.label;
        TaskState taskState2 = null;
        try {
            switch (runInbox2) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    agentLoop = this;
                    agentLoop.cancelRequested = false;
                    agentLoop.provenance = runProvenance;
                    agentLoop.user.begin(str2, runProvenance, agentLoop.interaction);
                    if (runInbox != null) {
                        runInbox.bind$core(new RunInbox.Handler() { // from class: com.mibot.core.agent.AgentLoop.runInternal.2
                            @Override // com.mibot.core.run.RunInbox.Handler
                            public Object answer(String text, String askId, Continuation<? super Boolean> continuation2) {
                                return Boxing.boxBoolean(AgentLoop.this.user.answerInput(text, askId));
                            }

                            @Override // com.mibot.core.run.RunInbox.Handler
                            public Object confirm(ConfirmChoice choice, String askId, Continuation<? super Boolean> continuation2) {
                                return Boxing.boxBoolean(AgentLoop.this.user.answerConfirmation(choice, askId));
                            }

                            @Override // com.mibot.core.run.RunInbox.Handler
                            public Object handBack(HandBack result, String askId, Continuation<? super Boolean> continuation2) {
                                return Boxing.boxBoolean(AgentLoop.this.user.resumeAfterTakeover(result, askId));
                            }

                            @Override // com.mibot.core.run.RunInbox.Handler
                            public void cancel() {
                                AgentLoop.this.cancel();
                            }
                        });
                    }
                    agentLoop.caller.reset(agentLoop.basePrompt);
                    ConfirmationGate confirmationGate = agentLoop.confirmations;
                    if (confirmationGate != null) {
                        confirmationGate.reset();
                    }
                    UserUtterances utterances = agentLoop.getUtterances();
                    if (utterances != null) {
                        utterances.clear();
                    }
                    long jNow = agentLoop.now();
                    String strText = Redactor.INSTANCE.text(str);
                    String name = agentLoop.model.getModel();
                    RunOrigin origin = runProvenance.getOrigin();
                    if (!(origin != RunOrigin.Ui)) {
                        origin = null;
                    }
                    if (origin == null || (strName = origin.name()) == null) {
                        str3 = null;
                    } else {
                        String lowerCase = strName.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        str3 = lowerCase;
                    }
                    Integer numBoxInt = Boxing.boxInt(agentLoop.maxSteps);
                    agentLoop.emit(new RunEvent.TaskStarted(jNow, strText, name, str3, (numBoxInt.intValue() != Integer.MAX_VALUE ? 1 : 0) != 0 ? numBoxInt : null));
                    taskState = null;
                    RouteReplay routeReplay = agentLoop.replay;
                    if (routeReplay != null) {
                        routeReplay.reset();
                    }
                    agentLoop.lastEnd = null;
                    try {
                        c11372.L$0 = agentLoop;
                        c11372.L$1 = runInbox;
                        c11372.label = 1;
                        objRunLoop = agentLoop.runLoop(str, list, runInbox, c11372);
                        if (objRunLoop == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        runInbox2 = runInbox;
                        try {
                            TaskState taskState3 = (TaskState) objRunLoop;
                            try {
                                agentLoop.lastEnd = taskState3;
                                agentLoop.emit(agentLoop.ended(taskState3));
                                if (runInbox2 != 0) {
                                    runInbox2.close$core();
                                }
                                return taskState3;
                            } catch (CancellationException e) {
                                e = e;
                                TaskState.Cancelled cancelled = TaskState.Cancelled.INSTANCE;
                                throw e;
                            }
                        } catch (CancellationException e2) {
                            e = e2;
                        } catch (Throwable th) {
                            th = th;
                            taskState2 = taskState;
                            agentLoop.emit(agentLoop.ended(taskState2));
                            if (runInbox2 != 0) {
                                runInbox2.close$core();
                            }
                            throw th;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        TaskState.Cancelled cancelled2 = TaskState.Cancelled.INSTANCE;
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        taskState2 = null;
                        runInbox2 = runInbox;
                        agentLoop.emit(agentLoop.ended(taskState2));
                        if (runInbox2 != 0) {
                            runInbox2.close$core();
                        }
                        throw th;
                    }
                    break;
                case 1:
                    runInbox2 = (RunInbox) c11372.L$1;
                    agentLoop = (AgentLoop) c11372.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        taskState = null;
                        objRunLoop = obj;
                        runInbox2 = runInbox2;
                        TaskState taskState4 = (TaskState) objRunLoop;
                        agentLoop.lastEnd = taskState4;
                        agentLoop.emit(agentLoop.ended(taskState4));
                        if (runInbox2 != 0) {
                            runInbox2.close$core();
                        }
                        return taskState4;
                    } catch (CancellationException e4) {
                        e = e4;
                        TaskState.Cancelled cancelled3 = TaskState.Cancelled.INSTANCE;
                        throw e;
                    } catch (Throwable th3) {
                        th = th3;
                        agentLoop.emit(agentLoop.ended(taskState2));
                        if (runInbox2 != 0) {
                            runInbox2.close$core();
                        }
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x0073 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0031, B:32:0x006f, B:34:0x0073, B:41:0x008e), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e A[Catch: all -> 0x0037, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0031, B:32:0x006f, B:34:0x0073, B:41:0x008e), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6 */
    public final Object runLoop(String str, List<Turn> list, RunInbox inbox, Continuation<? super TaskState> continuation) {
        C11391 c11391;
        AgentLoop agentLoop;
        Object objCoroutineScope;
        CancellationException e;
        AgentLoop agentLoop2;
        ConfirmationGate confirmationGate;
        TaskState end;
        ConfirmationGate confirmationGate2;
        if (continuation instanceof C11391) {
            c11391 = (C11391) continuation;
            if ((c11391.label & Integer.MIN_VALUE) != 0) {
                c11391.label -= Integer.MIN_VALUE;
            } else {
                c11391 = new C11391(continuation);
            }
        } else {
            c11391 = new C11391(continuation);
        }
        Object $result = c11391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11391.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    agentLoop = this;
                    try {
                        AgentLoop$runLoop$end$1 agentLoop$runLoop$end$1 = new AgentLoop$runLoop$end$1(inbox, agentLoop, str, list, null);
                        c11391.L$0 = agentLoop;
                        c11391.label = 1;
                        objCoroutineScope = CoroutineScopeKt.coroutineScope(agentLoop$runLoop$end$1, c11391);
                        if (objCoroutineScope == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        end = (TaskState) objCoroutineScope;
                        agentLoop.job = null;
                        agentLoop.user.clear();
                        confirmationGate2 = agentLoop.confirmations;
                        if (confirmationGate2 != null) {
                            confirmationGate2.reset();
                        }
                    } catch (CancellationException e2) {
                        e = e2;
                        agentLoop2 = agentLoop;
                        if (agentLoop2.cancelRequested) {
                            throw e;
                        }
                        TaskState.Cancelled cancelled = TaskState.Cancelled.INSTANCE;
                        agentLoop2.job = null;
                        agentLoop2.user.clear();
                        confirmationGate = agentLoop2.confirmations;
                        if (confirmationGate != null) {
                            confirmationGate.reset();
                        }
                        agentLoop = agentLoop2;
                        end = cancelled;
                    } catch (Throwable th) {
                        e = th;
                        str = agentLoop;
                        str.job = null;
                        str.user.clear();
                        ConfirmationGate confirmationGate3 = str.confirmations;
                        if (confirmationGate3 != null) {
                            confirmationGate3.reset();
                        }
                        throw e;
                    }
                    agentLoop._state.setValue(end);
                    return end;
                case 1:
                    agentLoop2 = (AgentLoop) c11391.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        agentLoop = agentLoop2;
                        objCoroutineScope = $result;
                        end = (TaskState) objCoroutineScope;
                        agentLoop.job = null;
                        agentLoop.user.clear();
                        confirmationGate2 = agentLoop.confirmations;
                        if (confirmationGate2 != null) {
                            confirmationGate2.reset();
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        if (agentLoop2.cancelRequested) {
                            throw e;
                        }
                        TaskState.Cancelled cancelled2 = TaskState.Cancelled.INSTANCE;
                        agentLoop2.job = null;
                        agentLoop2.user.clear();
                        confirmationGate = agentLoop2.confirmations;
                        if (confirmationGate != null) {
                            confirmationGate.reset();
                        }
                        agentLoop = agentLoop2;
                        end = cancelled2;
                    }
                    agentLoop._state.setValue(end);
                    return end;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            e = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitGate(Continuation<? super Unit> continuation) throws Throwable {
        C11281 c11281;
        Throwable th;
        AgentLoop agentLoop;
        if (continuation instanceof C11281) {
            c11281 = (C11281) continuation;
            if ((c11281.label & Integer.MIN_VALUE) != 0) {
                c11281.label -= Integer.MIN_VALUE;
            } else {
                c11281 = new C11281(continuation);
            }
        } else {
            c11281 = new C11281(continuation);
        }
        Object $result = c11281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11281.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    Function2<Function1<? super TaskState, Unit>, Continuation<? super Unit>, Object> function2 = this.gate;
                    Function1<? super TaskState, Unit> function1 = new Function1() { // from class: com.mibot.core.agent.AgentLoop$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AgentLoop.awaitGate$lambda$14(this.f$0, (TaskState) obj);
                        }
                    };
                    c11281.L$0 = this;
                    c11281.label = 1;
                    if (function2.invoke(function1, c11281) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    agentLoop = this;
                    agentLoop._state.setValue(agentLoop.gateState);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    agentLoop = this;
                    agentLoop._state.setValue(agentLoop.gateState);
                    throw th;
                }
            case 1:
                agentLoop = (AgentLoop) c11281.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    agentLoop._state.setValue(agentLoop.gateState);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    agentLoop._state.setValue(agentLoop.gateState);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit awaitGate$lambda$14(AgentLoop this$0, TaskState waiting) {
        this$0._state.setValue(waiting == null ? this$0.gateState : waiting);
        if (waiting != null) {
            this$0.emit(this$0.waitingEvent(waiting));
        }
        return Unit.INSTANCE;
    }

    public final Object noteOutcome(RunOutcome outcome, Continuation<? super Unit> continuation) {
        RouteReplay routeReplay;
        Object objNoteResult;
        TaskState end = this.lastEnd;
        return (end == null || (routeReplay = this.replay) == null || (objNoteResult = routeReplay.noteResult(end, outcome, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objNoteResult;
    }

    public final Object resumeAfterTakeover(HandBack result, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(UserExchange.resumeAfterTakeover$default(this.user, result, null, 2, null));
    }

    public final Object resumeAfterTakeover(String note, Continuation<? super Boolean> continuation) {
        return resumeAfterTakeover(new HandBack(HandBackOutcome.complete, Intrinsics.areEqual(note, INSTANCE.getUSER_FINISHED_NOTE()), null, null, null, null, 60, null), continuation);
    }

    public final Object answerInput(String text, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(UserExchange.answerInput$default(this.user, text, null, 2, null));
    }

    public final boolean cancelInput(String askId) {
        Intrinsics.checkNotNullParameter(askId, "askId");
        return this.user.cancelInput(askId);
    }

    public final Object answerConfirmation(boolean approved, Continuation<? super Boolean> continuation) {
        return answerConfirmation(approved ? ConfirmChoice.Once : ConfirmChoice.Deny, continuation);
    }

    public final Object answerConfirmation(ConfirmChoice choice, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(UserExchange.answerConfirmation$default(this.user, choice, null, 2, null));
    }

    public final void cancel() {
        this.cancelRequested = true;
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:119:0x1389  */
    /* JADX WARN: Code duplicated, block: B:482:0x2c0f  */
    /* JADX WARN: Code duplicated, block: B:496:0x2c49  */
    /* JADX WARN: Code duplicated, block: B:590:0x35e2 A[LOOP:4: B:588:0x35d3->B:590:0x35e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:593:0x366a  */
    /* JADX WARN: Code duplicated, block: B:597:0x3678  */
    /* JADX WARN: Code duplicated, block: B:601:0x368a  */
    /* JADX WARN: Code duplicated, block: B:604:0x3693  */
    /* JADX WARN: Code duplicated, block: B:606:0x3697  */
    /* JADX WARN: Code duplicated, block: B:608:0x3707  */
    /* JADX WARN: Code duplicated, block: B:609:0x3714  */
    /* JADX WARN: Code duplicated, block: B:611:0x3816 A[PHI: r189
      0x3816: PHI (r189v8 java.util.List) = (r189v7 java.util.List), (r189v11 java.util.List) binds: [B:598:0x3684, B:605:0x3695] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:613:0x3855  */
    /* JADX WARN: Code duplicated, block: B:632:0x3bf8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:633:0x3bf9  */
    /* JADX WARN: Code duplicated, block: B:636:0x3c6d  */
    /* JADX WARN: Code duplicated, block: B:638:0x3c70  */
    /* JADX WARN: Code duplicated, block: B:640:0x3c74  */
    /* JADX WARN: Code duplicated, block: B:642:0x3c7a  */
    /* JADX WARN: Code duplicated, block: B:644:0x3cab  */
    /* JADX WARN: Code duplicated, block: B:646:0x3cba  */
    /* JADX WARN: Code duplicated, block: B:647:0x3d21  */
    /* JADX WARN: Code duplicated, block: B:649:0x3d2a  */
    /* JADX WARN: Code duplicated, block: B:653:0x3d3d  */
    /* JADX WARN: Code duplicated, block: B:655:0x3d40  */
    /* JADX WARN: Code duplicated, block: B:657:0x3d59  */
    /* JADX WARN: Code duplicated, block: B:658:0x3d5c  */
    /* JADX WARN: Code duplicated, block: B:660:0x3db9  */
    /* JADX WARN: Code duplicated, block: B:662:0x3dec  */
    /* JADX WARN: Code duplicated, block: B:664:0x3df0  */
    /* JADX WARN: Code duplicated, block: B:666:0x3dfe  */
    /* JADX WARN: Code duplicated, block: B:667:0x3e1c  */
    /* JADX WARN: Code duplicated, block: B:670:0x3e2b  */
    /* JADX WARN: Code duplicated, block: B:672:0x3e35  */
    /* JADX WARN: Code duplicated, block: B:673:0x3e39  */
    /* JADX WARN: Code duplicated, block: B:675:0x3e3c  */
    /* JADX WARN: Code duplicated, block: B:676:0x3e41  */
    /* JADX WARN: Code duplicated, block: B:679:0x3e4a  */
    /* JADX WARN: Code duplicated, block: B:682:0x3e5b  */
    /* JADX WARN: Code duplicated, block: B:683:0x3e5f  */
    /* JADX WARN: Code duplicated, block: B:685:0x3e62  */
    /* JADX WARN: Code duplicated, block: B:686:0x3e6f  */
    /* JADX WARN: Code duplicated, block: B:689:0x3e7f  */
    /* JADX WARN: Code duplicated, block: B:692:0x3e90  */
    /* JADX WARN: Code duplicated, block: B:693:0x3e93  */
    /* JADX WARN: Code duplicated, block: B:696:0x3ea1  */
    /* JADX WARN: Code duplicated, block: B:700:0x3ea9  */
    /* JADX WARN: Code duplicated, block: B:703:0x3eb5  */
    /* JADX WARN: Code duplicated, block: B:704:0x3ebc  */
    /* JADX WARN: Code duplicated, block: B:707:0x3ecf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:714:0x3eed  */
    /* JADX WARN: Code duplicated, block: B:721:0x3f2b  */
    /* JADX WARN: Code duplicated, block: B:724:0x3f3b  */
    /* JADX WARN: Code duplicated, block: B:725:0x3f3d  */
    /* JADX WARN: Code duplicated, block: B:73:0x121b  */
    /* JADX WARN: Code duplicated, block: B:740:0x40bc  */
    /* JADX WARN: Code duplicated, block: B:742:0x40f9  */
    /* JADX WARN: Code duplicated, block: B:744:0x4149  */
    /* JADX WARN: Code duplicated, block: B:747:0x4193  */
    /* JADX WARN: Code duplicated, block: B:749:0x419b  */
    /* JADX WARN: Code duplicated, block: B:752:0x41ad  */
    /* JADX WARN: Code duplicated, block: B:753:0x41af  */
    /* JADX WARN: Code duplicated, block: B:756:0x41e3  */
    /* JADX WARN: Code duplicated, block: B:759:0x41fb  */
    /* JADX WARN: Code duplicated, block: B:760:0x41fd  */
    /* JADX WARN: Code duplicated, block: B:764:0x420d  */
    /* JADX WARN: Code duplicated, block: B:768:0x421b  */
    /* JADX WARN: Code duplicated, block: B:769:0x4227  */
    /* JADX WARN: Code duplicated, block: B:773:0x4232  */
    /* JADX WARN: Code duplicated, block: B:777:0x4243  */
    /* JADX WARN: Code duplicated, block: B:778:0x424f  */
    /* JADX WARN: Code duplicated, block: B:784:0x4266  */
    /* JADX WARN: Code duplicated, block: B:786:0x4331 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:787:0x4332  */
    /* JADX WARN: Code duplicated, block: B:789:0x433a  */
    /* JADX WARN: Code duplicated, block: B:791:0x437b  */
    /* JADX WARN: Code duplicated, block: B:793:0x4413 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:794:0x4414  */
    /* JADX WARN: Code duplicated, block: B:796:0x441c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:801:0x44a8  */
    /* JADX WARN: Code duplicated, block: B:892:0x364b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:897:0x422e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:898:0x4256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:899:0x423f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:900:0x4217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:902:0x4207 A[SYNTHETIC] */
    /* JADX WARN: Failed to apply debug info
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 179381. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:61)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:298)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyDebugInfo(TypeUpdate.java:77)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:137)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:133)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.searchAndApplyVarDebugInfo(DebugInfoApplyVisitor.java:75)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.lambda$applyDebugInfo$0(DebugInfoApplyVisitor.java:68)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:68)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.visit(DebugInfoApplyVisitor.java:55)
     */
    /* JADX WARN: Multi-variable search skipped. Vars limit reached: 6683 (expected less than 5000) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1020, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v44, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v980, types: [kotlinx.serialization.json.JsonObject] */
    /* JADX WARN: Type inference failed for: r0v985, names: [it], types: [T, com.mibot.core.observation.Place] */
    /* JADX WARN: Type inference failed for: r15v113, names: [note], types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r15v114, names: [note], types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r193v2 */
    /* JADX WARN: Type inference failed for: r195v2 */
    /* JADX WARN: Type inference failed for: r1v282, types: [T, com.mibot.core.model.ModelReply] */
    /* JADX WARN: Type inference failed for: r1v283, types: [T, com.mibot.core.model.ChatModel] */
    /* JADX WARN: Type inference failed for: r1v299, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r281v34, names: [step], types: [int] */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r3v253, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v49, types: [T, com.mibot.core.agent.StuckState] */
    /* JADX WARN: Type inference failed for: r3v54, types: [T, com.mibot.core.agent.CompletionPlan] */
    /* JADX WARN: Type inference failed for: r4v164, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v165, names: [$i$a$-ifEmpty-AgentLoop$loop$11], types: [T, int] */
    /* JADX WARN: Type inference failed for: r4v204, names: [$i$a$-ifEmpty-AgentLoop$loop$11], types: [int] */
    /* JADX WARN: Type inference failed for: r77v8 */
    /* JADX WARN: Type inference failed for: r7v67, names: [it], types: [T, com.mibot.core.observation.Place] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:525:0x2e62 -> B:798:0x4477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:531:0x2eeb -> B:798:0x4477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:538:0x303f -> B:798:0x4477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:544:0x30b8 -> B:798:0x4477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:548:0x311b -> B:798:0x4477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:568:0x33ac -> B:798:0x4477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:582:0x345b -> B:798:0x4477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:583:0x34bb -> B:798:0x4477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:629:0x3a26 -> B:798:0x4477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:737:0x4016 -> B:738:0x403a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:797:0x442a -> B:798:0x4477). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:638:0x3c70
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object loop(java.lang.String r279, java.util.List<com.mibot.core.agent.Turn> r280, com.mibot.core.run.RunInbox r281, kotlin.coroutines.Continuation<? super com.mibot.core.agent.TaskState> r282) {
        /*
            Method dump skipped, instruction units count: 17938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.agent.AgentLoop.loop(java.lang.String, java.util.List, com.mibot.core.run.RunInbox, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$loop$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C11352 extends FunctionReferenceImpl implements Function2<String, Continuation<? super String>, Object>, SuspendFunction {
        C11352(Object obj) {
            super(2, obj, UserScreenTurns.class, "asText", "asText(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String p0, Continuation<? super String> continuation) {
            return ((UserScreenTurns) this.receiver).asText(p0, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Part.Image loop$lambda$16(AgentLoop this$0, byte[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.tools.modelImage(it, null);
    }

    private static final boolean loop$keep(AgentLoop this$0, ToolSpec s) {
        Verb verb = this$0.tools.verb(s.getName());
        return ((this$0.confirmations == null && verb == Verb.RequestConfirmation) || (this$0.memory == null && CollectionsKt.contains(AgentLoopKt.MEMORY_VERBS, verb))) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [T, java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.Object, java.util.List] */
    private static final void loop$refreshOffer(AgentLoop this$0, ToolSpec batchSpec, Ref.ObjectRef<List<ToolSpec>> objectRef, Ref.ObjectRef<Set<String>> objectRef2) {
        Iterable $this$filter$iv = ToolDispatcher.offeredNow$default(this$0.tools, CollectionsKt.listOfNotNull(batchSpec), false, 2, null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ToolSpec p0 = (ToolSpec) element$iv$iv;
            if (loop$keep(this$0, p0)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        ?? r5 = (List) destination$iv$iv;
        if (Intrinsics.areEqual((Object) r5, objectRef.element)) {
            return;
        }
        objectRef.element = r5;
        this$0.caller.setSystemPrompt(SystemPrompt.INSTANCE.assemble(this$0.basePrompt, ToolDispatcher.promptSections$default(this$0.tools, objectRef.element, false, 2, null)));
        Iterable $this$forEach$iv = SetsKt.minus((Set) this$0.tools.getExpanded(), (Iterable) objectRef2.element);
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            this$0.emit(new RunEvent.State(this$0.now(), "tools_opened", it));
        }
        objectRef2.element = this$0.tools.getExpanded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loop$lambda$25(AgentLoop this$0, int id, byte[] png) {
        Intrinsics.checkNotNullParameter(png, "png");
        this$0.sink.media(id, png);
        return Unit.INSTANCE;
    }

    private static final ReviewFacts loop$facts(Ref.BooleanRef acted, Ref.BooleanRef paymentHandedOver, ActionRecorder recorder, AgentLoop this$0) {
        boolean z = acted.element;
        boolean z2 = false;
        boolean z3 = paymentHandedOver.element || recorder.getOutwardActs() > 0;
        Integer lastChangeMark = recorder.getLastChangeMark();
        if (lastChangeMark != null) {
            int it = lastChangeMark.intValue();
            if (!this$0.tools.readSince(it)) {
                z2 = true;
            }
        }
        return new ReviewFacts(z, z3, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, com.mibot.core.agent.StuckState] */
    public static final String loop$stuckAdvice(OperationGuards guards, Ref.ObjectRef<StuckState> objectRef, Ref.ObjectRef<Place> objectRef2, Ref.LongRef lastProgressVersion, List<GuardVerdict> list, String typed) {
        long version = guards.getProgressVersion();
        StuckAdvice stuckAdvice = StuckAdvice.INSTANCE;
        StuckState stuckState = objectRef.element;
        Place place = objectRef2.element;
        Pair<StuckState, String> next = stuckAdvice.next(stuckState, new StuckInput(list, typed, place != null ? place.getName() : null, version != lastProgressVersion.element));
        StuckState stuckStateComponent1 = next.component1();
        String advice = next.component2();
        lastProgressVersion.element = version;
        objectRef.element = stuckStateComponent1;
        return advice;
    }

    private static final RunProgress.Task loop$progressState(Ref.ObjectRef<CompletionPlan> objectRef) {
        ProgressMetric metric = objectRef.element.getMetric();
        if (metric != null) {
            return metric.state();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, com.mibot.core.agent.CompletionPlan, java.lang.Object] */
    private static final String loop$progressText(AgentLoop this$0, Ref.ObjectRef<CompletionPlan> objectRef, String raw) {
        CompletionPlanBlock.Extracted parsed = CompletionPlanBlock.INSTANCE.extract(raw);
        Iterable $this$forEach$iv = parsed.getErrors();
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            this$0.emit(new RunEvent.State(this$0.now(), "task_progress_invalid", RunEvent.INSTANCE.clip(it)));
        }
        Iterable $this$forEach$iv2 = parsed.getUpdates();
        for (Object element$iv2 : $this$forEach$iv2) {
            CompletionUpdate update = (CompletionUpdate) element$iv2;
            try {
                ?? Apply = objectRef.element.apply(update);
                if (!Intrinsics.areEqual((Object) Apply, objectRef.element)) {
                    objectRef.element = Apply;
                    this$0.emit(objectRef.element.event(this$0.now()));
                }
            } catch (IllegalArgumentException e) {
                long jNow = this$0.now();
                RunEvent.Companion companion = RunEvent.INSTANCE;
                String message = e.getMessage();
                if (message == null) {
                    message = "invalid progress";
                }
                this$0.emit(new RunEvent.State(jNow, "task_progress_invalid", companion.clip(message)));
            }
        }
        return parsed.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object loop$assessIntent(Ref.BooleanRef intentAssessed, UserScreenTurns.Rendered opening, AgentLoop this$0, String task, List<Turn> list, Continuation<? super IntentGate.Intent> continuation) {
        AgentLoop$loop$assessIntent$1 agentLoop$loop$assessIntent$1;
        IntentGate.Intent result;
        IntentGate intentGate;
        Object objAssess;
        String strName;
        if (continuation instanceof AgentLoop$loop$assessIntent$1) {
            agentLoop$loop$assessIntent$1 = (AgentLoop$loop$assessIntent$1) continuation;
            if ((agentLoop$loop$assessIntent$1.label & Integer.MIN_VALUE) != 0) {
                agentLoop$loop$assessIntent$1.label -= Integer.MIN_VALUE;
            } else {
                agentLoop$loop$assessIntent$1 = new AgentLoop$loop$assessIntent$1(continuation);
            }
        } else {
            agentLoop$loop$assessIntent$1 = new AgentLoop$loop$assessIntent$1(continuation);
        }
        Object $result = agentLoop$loop$assessIntent$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (agentLoop$loop$assessIntent$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                intentAssessed.element = true;
                result = null;
                if (opening == null) {
                    intentGate = this$0.intentGate;
                    if (intentGate != null) {
                        agentLoop$loop$assessIntent$1.L$0 = this$0;
                        agentLoop$loop$assessIntent$1.label = 1;
                        objAssess = intentGate.assess(task, list, agentLoop$loop$assessIntent$1);
                        if (objAssess == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        result = (IntentGate.Intent) objAssess;
                    }
                } else {
                    if (!(opening.getWords().length() == 0)) {
                        intentGate = this$0.intentGate;
                        if (intentGate != null) {
                            agentLoop$loop$assessIntent$1.L$0 = this$0;
                            agentLoop$loop$assessIntent$1.label = 1;
                            objAssess = intentGate.assess(task, list, agentLoop$loop$assessIntent$1);
                            if (objAssess == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            result = (IntentGate.Intent) objAssess;
                        }
                    }
                }
                long jNow = this$0.now();
                if (result != null || (strName = result.name()) == null) {
                    strName = "unavailable";
                }
                this$0.emit(new RunEvent.State(jNow, "intent_gate", strName));
                return result;
            case 1:
                AgentLoop this$1 = (AgentLoop) agentLoop$loop$assessIntent$1.L$0;
                ResultKt.throwOnFailure($result);
                this$0 = this$1;
                objAssess = $result;
                result = (IntentGate.Intent) objAssess;
                long jNow2 = this$0.now();
                if (result != null) {
                    strName = "unavailable";
                } else {
                    strName = "unavailable";
                }
                this$0.emit(new RunEvent.State(jNow2, "intent_gate", strName));
                return result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loop$lambda$38(Ref.LongRef $asked, long it) {
        $asked.element = it;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence loop$lambda$39(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loop$recordReply(AgentLoop this$0, int step, String text, String tool, Ref.ObjectRef<ModelReply> objectRef, long latencyMs, Ref.ObjectRef<ChatModel> objectRef2, long retryWaitMs, long repliedAtMs, String argsJson) {
        long jNow = this$0.now();
        String strClip = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(text));
        Usage usage = objectRef.element.getUsage();
        Integer numValueOf = usage != null ? Integer.valueOf(usage.getInputTokens()) : null;
        Usage usage2 = objectRef.element.getUsage();
        Integer numValueOf2 = usage2 != null ? Integer.valueOf(usage2.getOutputTokens()) : null;
        Usage usage3 = objectRef.element.getUsage();
        this$0.emit(new RunEvent.ModelReply(jNow, step, strClip, tool, argsJson, numValueOf, numValueOf2, usage3 != null ? Integer.valueOf(usage3.getCachedInputTokens()) : null, latencyMs, this$0.caller.getRecordRoles() ? objectRef2.element.getModel() : null, this$0.caller.getRecordRoles() ? this$0.caller.roleOf(objectRef2.element) : null, retryWaitMs, Long.valueOf(repliedAtMs)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit loop$lambda$53(Ref.ObjectRef $place, Place it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $place.element = it;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean loop$lambda$54(RunInbox $inbox) {
        return $inbox != null && $inbox.hasSteers();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String loop$lambda$55(AgentLoop this$0, OperationGuards $guards, Ref.ObjectRef $stuck, Ref.ObjectRef $place, Ref.LongRef $lastProgressVersion, BatchStep s, ToolExecution sub, List v) {
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(v, "v");
        String typed = StuckAdvice.INSTANCE.typedText(this$0.tools.verb(s.getTool()), CallJsonKt.parseArgs(s.getArgsJson()), sub != null ? sub.getContent() : null);
        return loop$stuckAdvice($guards, $stuck, $place, $lastProgressVersion, v, typed);
    }

    private final void noteResultEvents(Verb verb, JsonObject content) {
        String content2;
        JsonPrimitive jsonPrimitive;
        String content3;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        String content4;
        String it;
        if (verb == Verb.HandleObstacle && Intrinsics.areEqual(content.get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            Object obj = content.get("kind");
            JsonPrimitive jsonPrimitive4 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive4 != null && (it = JsonElementKt.getContentOrNull(jsonPrimitive4)) != null) {
                emit(new RunEvent.Barrier(now(), it));
            }
        }
        String it2 = GuideRecommender.INSTANCE.viewedPersonal(verb, content);
        if (it2 != null) {
            emit(new RunEvent.SkillUsed(now(), it2, "viewed"));
        }
        if (verb == Verb.MemorySave && Intrinsics.areEqual(content.get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            long jNow = now();
            JsonElement jsonElement = (JsonElement) content.get("id");
            String str = (jsonElement == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (content4 = jsonPrimitive3.getContent()) == null) ? "" : content4;
            JsonElement jsonElement2 = (JsonElement) content.get("kind");
            if (jsonElement2 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (content2 = jsonPrimitive2.getContent()) == null) {
                content2 = "";
            }
            JsonElement jsonElement3 = (JsonElement) content.get(NotificationCompat.CATEGORY_STATUS);
            emit(new RunEvent.MemorySaved(jNow, str, content2, (jsonElement3 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (content3 = jsonPrimitive.getContent()) == null) ? "" : content3));
        }
    }

    private final void injectKnowledge(List<Message> history, KnowledgeEntry e) {
        Message m = this.ctx.knowledge(e, GuideCatalogKt.toolsNote(this.tools.scriptsOffered()), this.flags.getDeepLinks());
        if (m != null) {
            if (this.flags.getDeepLinks()) {
                Intrinsics.checkNotNull(e);
                if (!e.getLinks().isEmpty()) {
                    this.tools.allowLinks(e.getLinks());
                }
            }
            history.add(m);
            boolean z = false;
            if (e != null && e.getTrial()) {
                z = true;
            }
            if (z) {
                emit(new RunEvent.State(now(), "knowledge_trial_used", e.getName()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object appendRuntimeState(List<Message> list, Place place, Map<String, String> map, int i, Continuation<? super Unit> continuation) {
        C11261 c11261;
        AgentLoop agentLoop;
        Place place2;
        int step;
        List<Message> list2;
        Map<String, String> map2;
        String mode;
        Place place3;
        Object objPlaceMode;
        int step2;
        Map<String, String> map3;
        String str;
        Part.Text state;
        Message last;
        String p0;
        if (continuation instanceof C11261) {
            c11261 = (C11261) continuation;
            if ((c11261.label & Integer.MIN_VALUE) != 0) {
                c11261.label -= Integer.MIN_VALUE;
            } else {
                c11261 = new C11261(continuation);
            }
        } else {
            c11261 = new C11261(continuation);
        }
        Object $result = c11261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11261.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                agentLoop = this;
                place2 = place;
                step = i;
                list2 = list;
                map2 = map;
                if ((place2 != null ? place2.getKind() : null) == PlaceKind.Site) {
                    ToolDispatcher toolDispatcher = agentLoop.tools;
                    c11261.L$0 = agentLoop;
                    c11261.L$1 = list2;
                    c11261.L$2 = place2;
                    c11261.L$3 = map2;
                    c11261.I$0 = step;
                    c11261.label = 1;
                    objPlaceMode = toolDispatcher.placeMode(c11261);
                    if (objPlaceMode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    step2 = step;
                    map3 = map2;
                    map2 = map3;
                    place3 = place2;
                    mode = (String) objPlaceMode;
                    step = step2;
                } else {
                    mode = null;
                    place3 = place2;
                }
                ContextBuilder contextBuilder = agentLoop.ctx;
                if (place3 != null || (p0 = place3.getName()) == null) {
                    str = null;
                } else {
                    str = map2.get(p0);
                }
                state = contextBuilder.runtimeState(place3, str, mode, step, agentLoop.maxSteps, agentLoop.now(), agentLoop.latestWords);
                last = (Message) CollectionsKt.lastOrNull((List) list2);
                if (last != null || last.getRole() == Role.Assistant) {
                    list2.add(new Message(Role.User, CollectionsKt.listOf(state), Author.Mika));
                } else {
                    list2.set(CollectionsKt.getLastIndex(list2), Message.copy$default(last, null, CollectionsKt.plus((Collection<? extends Part.Text>) last.getParts(), state), null, 5, null));
                }
                return Unit.INSTANCE;
            case 1:
                step2 = c11261.I$0;
                map3 = (Map) c11261.L$3;
                place2 = (Place) c11261.L$2;
                list2 = (List) c11261.L$1;
                agentLoop = (AgentLoop) c11261.L$0;
                ResultKt.throwOnFailure($result);
                objPlaceMode = $result;
                map2 = map3;
                place3 = place2;
                mode = (String) objPlaceMode;
                step = step2;
                ContextBuilder contextBuilder2 = agentLoop.ctx;
                if (place3 != null) {
                    str = null;
                } else {
                    str = null;
                }
                state = contextBuilder2.runtimeState(place3, str, mode, step, agentLoop.maxSteps, agentLoop.now(), agentLoop.latestWords);
                last = (Message) CollectionsKt.lastOrNull((List) list2);
                if (last != null) {
                    list2.add(new Message(Role.User, CollectionsKt.listOf(state), Author.Mika));
                } else {
                    list2.add(new Message(Role.User, CollectionsKt.listOf(state), Author.Mika));
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final String ownWords(String raw, UserScreenTurns.Rendered shown) {
        String words;
        UserWords userWords = UserWords.INSTANCE;
        if (shown == null || (words = shown.getWords()) == null) {
            words = raw;
        }
        return userWords.typed(words, this.tools);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object channelLine(List<KnowledgeEntry> list, Continuation<? super String> continuation) {
        C11301 c11301;
        Object objInvoke;
        AgentLoop agentLoop;
        if (continuation instanceof C11301) {
            c11301 = (C11301) continuation;
            if ((c11301.label & Integer.MIN_VALUE) != 0) {
                c11301.label -= Integer.MIN_VALUE;
            } else {
                c11301 = new C11301(continuation);
            }
        } else {
            c11301 = new C11301(continuation);
        }
        Object $result = c11301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11301.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Function1<Continuation<? super ChannelFacts>, Object> function1 = this.channelFacts;
                    if (function1 == null) {
                        return null;
                    }
                    c11301.L$0 = this;
                    c11301.L$1 = list;
                    c11301.label = 1;
                    objInvoke = function1.invoke(c11301);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    agentLoop = this;
                    break;
                case 1:
                    list = (List) c11301.L$1;
                    agentLoop = (AgentLoop) c11301.L$0;
                    ResultKt.throwOnFailure($result);
                    objInvoke = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ChannelFacts f = (ChannelFacts) objInvoke;
            return ChannelAdvisor.INSTANCE.line(list, agentLoop.tools.getSkillCatalog$core(), f);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object appendSteers(List<Message> list, RunInbox inbox, Continuation<? super Boolean> continuation) {
        List<RunInbox.UserSteer> listTakeSteers$core = inbox != null ? inbox.takeSteers$core() : null;
        if (listTakeSteers$core == null) {
            listTakeSteers$core = CollectionsKt.emptyList();
        }
        return appendSteers(list, listTakeSteers$core, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    /* JADX WARN: Code duplicated, block: B:20:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:40:0x0109  */
    /* JADX WARN: Code duplicated, block: B:45:0x011c A[LOOP:0: B:43:0x0116->B:45:0x011c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0146  */
    /* JADX WARN: Code duplicated, block: B:51:0x014a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0150  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008f -> B:22:0x0097). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009a -> B:24:0x009f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:49:0x0146
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object appendSteers(java.util.List<com.mibot.core.model.Message> r19, java.util.List<com.mibot.core.run.RunInbox.UserSteer> r20, kotlin.coroutines.Continuation<? super java.lang.Boolean> r21) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.agent.AgentLoop.appendSteers(java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object keepFinished(List<Message> list, RunInbox inbox, Continuation<? super Boolean> continuation) {
        C11331 c11331;
        String preview;
        if (continuation instanceof C11331) {
            c11331 = (C11331) continuation;
            if ((c11331.label & Integer.MIN_VALUE) != 0) {
                c11331.label -= Integer.MIN_VALUE;
            } else {
                c11331 = new C11331(continuation);
            }
        } else {
            c11331 = new C11331(continuation);
        }
        Object $result = c11331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11331.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                List<RunInbox.UserSteer> listTakeSteers$core = inbox != null ? inbox.takeSteers$core() : null;
                if (listTakeSteers$core == null) {
                    listTakeSteers$core = CollectionsKt.emptyList();
                }
                List<RunInbox.UserSteer> list2 = listTakeSteers$core;
                if (list2.isEmpty()) {
                    return Boxing.boxBoolean(false);
                }
                TaskState value = this._state.getValue();
                TaskState.Running current = value instanceof TaskState.Running ? (TaskState.Running) value : null;
                String string = (current == null || (preview = current.getPreview()) == null) ? null : StringsKt.trim((CharSequence) preview).toString();
                if ((current != null ? current.getPreview() : null) != null) {
                    this._state.setValue(TaskState.Running.copy$default(current, 0, null, null, null, null, null, null, 63, null));
                }
                String str = string;
                if (!(str == null || str.length() == 0)) {
                    emit(new RunEvent.State(now(), "reply_finished_before_steer", Redactor.INSTANCE.text(string)));
                }
                c11331.label = 1;
                if (appendSteers(list, list2, c11331) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AgentLoop$routedOrRedirect$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/mibot/core/model/ModelReply;", "Lcom/mibot/core/model/ChatModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AgentLoop$routedOrRedirect$2", f = "AgentLoop.kt", i = {}, l = {1088}, m = "invokeSuspend", n = {}, s = {})
    static final class C11362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>>, Object> {
        final /* synthetic */ List<Message> $history;
        final /* synthetic */ RunInbox $inbox;
        final /* synthetic */ Function1<String, Unit> $onText;
        final /* synthetic */ Function1<Long, Unit> $restarted;
        final /* synthetic */ List<ToolSpec> $specs;
        final /* synthetic */ int $step;
        final /* synthetic */ StepTrack $track;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C11362(List<Message> list, List<ToolSpec> list2, StepTrack stepTrack, int i, Function1<? super Long, Unit> function1, Function1<? super String, Unit> function2, RunInbox runInbox, Continuation<? super C11362> continuation) {
            super(2, continuation);
            this.$history = list;
            this.$specs = list2;
            this.$track = stepTrack;
            this.$step = i;
            this.$restarted = function1;
            this.$onText = function2;
            this.$inbox = runInbox;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11362 c11362 = AgentLoop.this.new C11362(this.$history, this.$specs, this.$track, this.$step, this.$restarted, this.$onText, this.$inbox, continuation);
            c11362.L$0 = obj;
            return c11362;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<ModelReply, ? extends ChatModel>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<ModelReply, ? extends ChatModel>> continuation) {
            return ((C11362) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                    Deferred pending = BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new AgentLoop$routedOrRedirect$2$pending$1(AgentLoop.this, this.$history, this.$specs, this.$track, this.$step, this.$restarted, this.$onText, null), 3, null);
                    RunInbox runInbox = this.$inbox;
                    SelectImplementation $this$select_u24lambda_u240$iv = new SelectImplementation(get$context());
                    SelectImplementation $this$invokeSuspend_u24lambda_u240 = $this$select_u24lambda_u240$iv;
                    $this$invokeSuspend_u24lambda_u240.invoke(pending.getOnAwait(), new AgentLoop$routedOrRedirect$2$1$1(null));
                    $this$invokeSuspend_u24lambda_u240.invoke(runInbox.getRedirects$core().getOnReceive(), new AgentLoop$routedOrRedirect$2$1$2(pending, null));
                    this.label = 1;
                    Object objDoSelect = $this$select_u24lambda_u240$iv.doSelect(this);
                    if (objDoSelect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objDoSelect;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object routedOrRedirect(RunInbox inbox, List<Message> list, List<ToolSpec> list2, StepTrack track, int step, Function1<? super Long, Unit> function1, Function1<? super String, Unit> function2, Continuation<? super Pair<ModelReply, ? extends ChatModel>> continuation) {
        return inbox == null ? this.caller.routed(list, list2, track, step, function1, function2, continuation) : CoroutineScopeKt.coroutineScope(new C11362(list, list2, track, step, function1, function2, inbox, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    public final Object keepInterrupted(List<Message> list, RunInbox inbox, int step, Continuation<? super Unit> continuation) {
        String string;
        String preview;
        List<RunInbox.UserSteer> listTakeSteers$core = inbox != null ? inbox.takeSteers$core() : null;
        if (listTakeSteers$core == null) {
            listTakeSteers$core = CollectionsKt.emptyList();
        }
        this.interruptedStep = step;
        TaskState value = this._state.getValue();
        TaskState.Running current = value instanceof TaskState.Running ? (TaskState.Running) value : null;
        boolean z = true;
        if (current != null) {
            TaskState.Running it = current;
            TaskState.Running running = it.getStep() == step ? current : null;
            if (running == null || (preview = running.getPreview()) == null) {
                string = null;
            } else {
                string = StringsKt.trim((CharSequence) preview).toString();
            }
        } else {
            string = null;
        }
        String str = string;
        if ((current != null ? current.getPreview() : null) != null) {
            this._state.setValue(TaskState.Running.copy$default(current, 0, null, null, null, null, null, null, 63, null));
        }
        String str2 = str;
        if (str2 != null && str2.length() != 0) {
            z = false;
        }
        if (!z && !listTakeSteers$core.isEmpty()) {
            list.add(new Message(Role.Assistant, CollectionsKt.listOf(new Part.Text(str)), Author.Mika));
            emit(new RunEvent.State(now(), "reply_interrupted", RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(str))));
        }
        Object objAppendSteers = appendSteers(list, listTakeSteers$core, (Continuation<? super Boolean>) continuation);
        return objAppendSteers == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAppendSteers : Unit.INSTANCE;
    }

    private final Function1<String, Unit> previewFor(final int step) {
        if (this.streamReplies) {
            return new Function1() { // from class: com.mibot.core.agent.AgentLoop$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AgentLoop.previewFor$lambda$72(this.f$0, step, (String) obj);
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit previewFor$lambda$72(AgentLoop this$0, int $step, String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String preview = CompletionPlanBlock.INSTANCE.visible(raw);
        TaskState value = this$0._state.getValue();
        TaskState.Running current = value instanceof TaskState.Running ? (TaskState.Running) value : null;
        if ((current != null && current.getStep() == $step) && this$0.interruptedStep != $step) {
            this$0._state.setValue(TaskState.Running.copy$default(current, 0, null, null, null, null, null, preview.length() > 0 ? preview : null, 63, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:106:0x050d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0512  */
    /* JADX WARN: Code duplicated, block: B:115:0x0527  */
    /* JADX WARN: Code duplicated, block: B:116:0x052c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0541  */
    /* JADX WARN: Code duplicated, block: B:121:0x0546 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:136:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:137:0x05b0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0303 A[LOOP:0: B:51:0x02fd->B:53:0x0303, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x031f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0321  */
    /* JADX WARN: Code duplicated, block: B:68:0x0399  */
    /* JADX WARN: Code duplicated, block: B:70:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:71:0x03da  */
    /* JADX WARN: Code duplicated, block: B:73:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x043c  */
    /* JADX WARN: Code duplicated, block: B:79:0x044a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0475  */
    /* JADX WARN: Code duplicated, block: B:83:0x047a  */
    /* JADX WARN: Code duplicated, block: B:86:0x04af  */
    /* JADX WARN: Code duplicated, block: B:89:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:93:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:96:0x04f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x04f8  */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.lang.Throwable] */
    public final Object batch(Part.ToolCall toolCall, List<Part.ToolResult> list, List<Message> list2, List<ToolSpec> list3, OperationGuards operationGuards, ActionExecutor actionExecutor, StepTrack stepTrack, int i, String str, String str2, String str3, String str4, Function1<? super String, Unit> function1, Function1<? super Place, Unit> function2, Function0<Boolean> function0, Function3<? super BatchStep, ? super ToolExecution, ? super List<GuardVerdict>, String> function3, Continuation<? super TaskState> continuation) {
        C11291 c11291;
        AgentLoop agentLoop;
        List<Part.ToolResult> list4;
        Object obj;
        List<BatchStep> listComponent1;
        long jNow;
        int i2;
        List<Message> list5;
        C11291 c11292;
        Part.ToolCall toolCall2;
        OperationGuards operationGuards2;
        AgentLoop agentLoop2;
        Object objRun;
        Object obj2;
        BatchRunner batchRunner;
        ActionExecutor actionExecutor2;
        Function1<? super String, Unit> function4;
        StepTrack stepTrack2;
        Function1<? super Place, Unit> function5;
        ToolExecution toolExecution;
        Function1<? super Place, Unit> function6;
        ActionExecutor actionExecutor3;
        BatchRunner batchRunner2;
        Function1<? super String, Unit> function7;
        long jNow2;
        int i3;
        int i4;
        BatchRunner batchRunner3;
        Function1<? super Place, Unit> function8;
        Function1<? super String, Unit> function9;
        StepTrack stepTrack3;
        ActionExecutor actionExecutor4;
        ArrayList arrayList;
        Iterator<T> it;
        boolean z;
        int i5;
        StepTrack stepTrack4;
        boolean z2;
        ActionExecutor actionExecutor5;
        OperationGuards operationGuards3;
        Function1<? super Place, Unit> function10;
        Function1<? super String, Unit> function11;
        long j;
        BatchRunner batchRunner4;
        AgentLoop agentLoop3;
        ToolExecution toolExecution2;
        Object objLookNow;
        OperationGuards operationGuards4;
        Function1<? super Place, Unit> function12;
        List<Message> list6;
        AgentLoop agentLoop4;
        ToolExecution toolExecution3;
        BatchRunner batchRunner5;
        int i6;
        byte[] frame;
        Integer numBoxInt;
        long waitedMs;
        Place place;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String name;
        GuardVerdict stop;
        List<GuardVerdict> verdicts;
        ToolDispatcher.Glance glance;
        byte[] image;
        Part partModelImage;
        if (continuation instanceof C11291) {
            c11291 = (C11291) continuation;
            if ((c11291.label & Integer.MIN_VALUE) != 0) {
                c11291.label -= Integer.MIN_VALUE;
            } else {
                c11291 = new C11291(continuation);
            }
        } else {
            c11291 = new C11291(continuation);
        }
        C11291 c11293 = c11291;
        Object obj3 = c11293.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str5 = "error";
        String str6 = "ok";
        switch (c11293.label) {
            case 0:
                ResultKt.throwOnFailure(obj3);
                agentLoop = this;
                list4 = list;
                BatchRunner.Companion companion = BatchRunner.INSTANCE;
                String argsJson = toolCall.getArgsJson();
                List<ToolSpec> listDefinitions = agentLoop.tools.definitions();
                obj = coroutine_suspended;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDefinitions, 10));
                Iterator<T> it2 = listDefinitions.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ToolSpec) it2.next()).getName());
                }
                Pair<List<BatchStep>, String> pair = companion.parse(argsJson, CollectionsKt.toSet(arrayList2), agentLoop.tools.batchable());
                listComponent1 = pair.component1();
                String strComponent2 = pair.component2();
                String strMixedSurface = listComponent1 != null ? BatchRunner.INSTANCE.mixedSurface(listComponent1, new AgentLoop$batch$mixed$1$1(agentLoop.tools)) : null;
                if ((strMixedSurface == null ? 1 : 0) == 0) {
                    listComponent1 = null;
                }
                TaskState.Running running = new TaskState.Running(i, str, str2, listComponent1 != null ? new RunProgress.Batch(listComponent1.size()) : null, str3, str4, null, 64, null);
                if (listComponent1 != null) {
                    agentLoop._state.setValue(running);
                }
                jNow = agentLoop.now();
                if (listComponent1 == null) {
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "error", strMixedSurface != null ? "mixed_surface" : SessionsUpdateRules.INVALID_ARGUMENTS);
                    if (strMixedSurface == null) {
                        strMixedSurface = strComponent2;
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, "message", strMixedSurface);
                    JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
                    toolExecution = new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
                    operationGuards2 = operationGuards;
                    function6 = function2;
                    str5 = "error";
                    actionExecutor3 = actionExecutor;
                    str6 = "ok";
                    c11292 = c11293;
                    stepTrack2 = stepTrack;
                    batchRunner2 = null;
                    list5 = list2;
                    function7 = function1;
                    i2 = i;
                    toolCall2 = toolCall;
                } else {
                    agentLoop.gateState = running;
                    i2 = i;
                    list5 = list2;
                    BatchRunner batchRunner6 = new BatchRunner(agentLoop.tools, operationGuards, actionExecutor, function3, function0);
                    String id = toolCall.getId();
                    c11292 = c11293;
                    c11292.L$0 = agentLoop;
                    toolCall2 = toolCall;
                    c11292.L$1 = toolCall2;
                    c11292.L$2 = list4;
                    c11292.L$3 = list5;
                    operationGuards2 = operationGuards;
                    c11292.L$4 = operationGuards2;
                    c11292.L$5 = actionExecutor;
                    c11292.L$6 = stepTrack;
                    c11292.L$7 = function1;
                    c11292.L$8 = function2;
                    c11292.L$9 = listComponent1;
                    c11292.L$10 = batchRunner6;
                    c11292.I$0 = i2;
                    c11292.J$0 = jNow;
                    agentLoop2 = agentLoop;
                    c11292.label = 1;
                    objRun = batchRunner6.run(listComponent1, id, i2, c11292);
                    obj2 = obj;
                    if (objRun == obj2) {
                        return obj2;
                    }
                    batchRunner = batchRunner6;
                    actionExecutor2 = actionExecutor;
                    function4 = function1;
                    stepTrack2 = stepTrack;
                    function5 = function2;
                    obj = obj2;
                    function6 = function5;
                    actionExecutor3 = actionExecutor2;
                    toolExecution = (ToolExecution) objRun;
                    agentLoop = agentLoop2;
                    Function1<? super String, Unit> function13 = function4;
                    batchRunner2 = batchRunner;
                    function7 = function13;
                }
                jNow2 = agentLoop.now() - jNow;
                i3 = !Intrinsics.areEqual(toolExecution.getContent().get((Object) str6), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))) ? 1 : 0;
                List<Message> list7 = list5;
                i4 = i2;
                Role role = Role.Tool;
                batchRunner3 = batchRunner2;
                String id2 = toolCall2.getId();
                function8 = function6;
                String string = toolExecution.getContent().toString();
                function9 = function7;
                List<Observation> observations = toolExecution.getObservations();
                stepTrack3 = stepTrack2;
                actionExecutor4 = actionExecutor3;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(observations, 10));
                it = observations.iterator();
                while (it.hasNext()) {
                    arrayList.add(ObservationKt.getTag((Observation) it.next()));
                }
                ArrayList arrayList3 = arrayList;
                if (i3 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                list7.add(new Message(role, CollectionsKt.plus((Collection) CollectionsKt.listOf(new Part.ToolResult(id2, string, z, arrayList3)), (Iterable) list4), Author.Mika));
                if (listComponent1 == null && agentLoop.ranAnyStep(toolExecution.getContent())) {
                    ToolDispatcher toolDispatcher = agentLoop.tools;
                    c11292.L$0 = agentLoop;
                    c11292.L$1 = toolCall2;
                    c11292.L$2 = list5;
                    c11292.L$3 = operationGuards2;
                    c11292.L$4 = actionExecutor4;
                    stepTrack4 = stepTrack3;
                    c11292.L$5 = stepTrack4;
                    c11292.L$6 = function9;
                    c11292.L$7 = function8;
                    c11292.L$8 = batchRunner3;
                    c11292.L$9 = toolExecution;
                    c11292.L$10 = null;
                    c11292.I$0 = i4;
                    ToolExecution toolExecution4 = toolExecution;
                    AgentLoop agentLoop5 = agentLoop;
                    c11292.J$0 = jNow2;
                    c11292.I$1 = i3;
                    c11292.label = 2;
                    objLookNow = toolDispatcher.lookNow(c11292);
                    Object obj4 = obj;
                    if (objLookNow == obj4) {
                        return obj4;
                    }
                    operationGuards4 = operationGuards2;
                    function12 = function8;
                    j = jNow2;
                    list6 = list5;
                    agentLoop4 = agentLoop5;
                    actionExecutor5 = actionExecutor4;
                    function11 = function9;
                    toolExecution3 = toolExecution4;
                    batchRunner5 = batchRunner3;
                    i6 = i4;
                    glance = (ToolDispatcher.Glance) objLookNow;
                    if (glance != null) {
                        List<Message> list8 = list6;
                        Role role2 = Role.User;
                        Part[] partArr = new Part[2];
                        z2 = false;
                        partArr[0] = new Part.Text(AgentLoopKt.batchViewNote(glance.getContent().toString()));
                        image = glance.getImage();
                        if (image != null) {
                            partModelImage = agentLoop4.tools.modelImage(image, Boxing.boxInt(glance.getImageId()));
                        } else {
                            partModelImage = null;
                        }
                        partArr[1] = partModelImage;
                        list8.add(new Message(role2, CollectionsKt.listOfNotNull((Object[]) partArr), Author.Mika));
                        Unit unit = Unit.INSTANCE;
                    } else {
                        agentLoop4 = agentLoop4;
                        z2 = false;
                    }
                    i3 = i3;
                    operationGuards3 = operationGuards4;
                    toolExecution2 = toolExecution3;
                    batchRunner4 = batchRunner5;
                    function10 = function12;
                    agentLoop3 = agentLoop4;
                    i5 = i6;
                } else {
                    i5 = i4;
                    stepTrack4 = stepTrack3;
                    z2 = false;
                    actionExecutor5 = actionExecutor4;
                    operationGuards3 = operationGuards2;
                    function10 = function8;
                    function11 = function9;
                    j = jNow2;
                    batchRunner4 = batchRunner3;
                    agentLoop3 = agentLoop;
                    toolExecution2 = toolExecution;
                }
                function11.invoke(BatchRunner.INSTANCE.redactArgs(toolCall2.getArgsJson()));
                frame = toolExecution2.getFrame();
                if (frame != null) {
                    numBoxInt = Boxing.boxInt(actionExecutor5.getRecorder().nextShot());
                } else {
                    numBoxInt = null;
                }
                long jNow3 = agentLoop3.now();
                String name2 = toolCall2.getName();
                OperationGuards operationGuards5 = operationGuards3;
                String strClipResult = RunEvent.INSTANCE.clipResult(Redactor.INSTANCE.text(toolExecution2.getContent().toString()));
                Boolean changed = toolExecution2.getChanged();
                if (batchRunner4 != null) {
                    waitedMs = batchRunner4.getWaitedMs();
                } else {
                    waitedMs = 0;
                }
                agentLoop3.emit(new RunEvent.ToolResult(jNow3, i5, name2, strClipResult, changed, numBoxInt, j, waitedMs, (String) null, toolCall2.getId(), 256, (DefaultConstructorMarker) null));
                place = toolExecution2.getPlace();
                if (place != null) {
                    function10.invoke(place);
                    Unit unit2 = Unit.INSTANCE;
                }
                if (!Intrinsics.areEqual(toolExecution2.getContent().get((Object) str5), JsonElementKt.JsonPrimitive("confirmation_required")) || Intrinsics.areEqual(toolExecution2.getContent().get((Object) HelperHandoff.KEY_REASON), JsonElementKt.JsonPrimitive("skipped_for_new_message"))) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                Verb verb = agentLoop3.tools.verb(toolCall2.getName());
                if (i3 != 0 || z3) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                if (batchRunner4 == null && (verdicts = batchRunner4.getVerdicts()) != null) {
                    z5 = true;
                    if (!verdicts.isEmpty()) {
                        z6 = true;
                    }
                    if (!z6 && toolExecution2.getContent().get((Object) "advice") == null) {
                        z5 = z2;
                    }
                    Boolean changed2 = toolExecution2.getChanged();
                    if (place != null) {
                        name = place.getName();
                    } else {
                        name = null;
                    }
                    stepTrack4.after(verb, z4, z5, changed2, false, name);
                    if (i3 != 0) {
                        stepTrack4.markRecovery();
                    }
                    if (frame == null && numBoxInt != null) {
                        try {
                            agentLoop3.sink.media(numBoxInt.intValue(), frame);
                            break;
                        } catch (CancellationException e) {
                            throw e;
                        } catch (Throwable th) {
                        }
                        Map<Integer, List<Integer>> map = agentLoop3.media;
                        Integer numBoxInt2 = Boxing.boxInt(i5);
                        List<Integer> arrayList4 = map.get(numBoxInt2);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            map.put(numBoxInt2, arrayList4);
                        }
                        arrayList4.add(numBoxInt);
                        agentLoop3.emit(new RunEvent.Media(agentLoop3.now(), numBoxInt.intValue(), i5, RunEvent.INSTANCE.placeLabel(place)));
                    }
                    stop = operationGuards5.getStop();
                    if (stop != null) {
                        return StopRules.INSTANCE.guard(stop);
                    }
                    return null;
                }
                z5 = true;
                z6 = z2;
                if (!z6) {
                    z5 = z2;
                }
                Boolean changed3 = toolExecution2.getChanged();
                if (place != null) {
                    name = place.getName();
                } else {
                    name = null;
                }
                stepTrack4.after(verb, z4, z5, changed3, false, name);
                if (i3 != 0) {
                    stepTrack4.markRecovery();
                }
                if (frame == null) {
                }
                stop = operationGuards5.getStop();
                if (stop != null) {
                    return StopRules.INSTANCE.guard(stop);
                }
                return null;
            case 1:
                long j2 = c11293.J$0;
                int i7 = c11293.I$0;
                batchRunner = (BatchRunner) c11293.L$10;
                List<BatchStep> list9 = (List) c11293.L$9;
                function5 = (Function1) c11293.L$8;
                function4 = (Function1) c11293.L$7;
                StepTrack stepTrack5 = (StepTrack) c11293.L$6;
                ActionExecutor actionExecutor6 = (ActionExecutor) c11293.L$5;
                OperationGuards operationGuards6 = (OperationGuards) c11293.L$4;
                List<Message> list10 = (List) c11293.L$3;
                List<Part.ToolResult> list11 = (List) c11293.L$2;
                Part.ToolCall toolCall3 = (Part.ToolCall) c11293.L$1;
                AgentLoop agentLoop6 = (AgentLoop) c11293.L$0;
                ResultKt.throwOnFailure(obj3);
                agentLoop2 = agentLoop6;
                objRun = obj3;
                listComponent1 = list9;
                stepTrack2 = stepTrack5;
                operationGuards2 = operationGuards6;
                list5 = list10;
                i2 = i7;
                list4 = list11;
                toolCall2 = toolCall3;
                c11292 = c11293;
                jNow = j2;
                obj2 = coroutine_suspended;
                actionExecutor2 = actionExecutor6;
                obj = obj2;
                function6 = function5;
                actionExecutor3 = actionExecutor2;
                toolExecution = (ToolExecution) objRun;
                agentLoop = agentLoop2;
                Function1<? super String, Unit> function14 = function4;
                batchRunner2 = batchRunner;
                function7 = function14;
                jNow2 = agentLoop.now() - jNow;
                i3 = !Intrinsics.areEqual(toolExecution.getContent().get((Object) str6), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))) ? 1 : 0;
                List<Message> list12 = list5;
                i4 = i2;
                Role role3 = Role.Tool;
                batchRunner3 = batchRunner2;
                String id3 = toolCall2.getId();
                function8 = function6;
                String string2 = toolExecution.getContent().toString();
                function9 = function7;
                List<Observation> observations2 = toolExecution.getObservations();
                stepTrack3 = stepTrack2;
                actionExecutor4 = actionExecutor3;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(observations2, 10));
                it = observations2.iterator();
                while (it.hasNext()) {
                    arrayList.add(ObservationKt.getTag((Observation) it.next()));
                }
                ArrayList arrayList5 = arrayList;
                if (i3 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                list12.add(new Message(role3, CollectionsKt.plus((Collection) CollectionsKt.listOf(new Part.ToolResult(id3, string2, z, arrayList5)), (Iterable) list4), Author.Mika));
                if (listComponent1 == null) {
                    break;
                }
                i5 = i4;
                stepTrack4 = stepTrack3;
                z2 = false;
                actionExecutor5 = actionExecutor4;
                operationGuards3 = operationGuards2;
                function10 = function8;
                function11 = function9;
                j = jNow2;
                batchRunner4 = batchRunner3;
                agentLoop3 = agentLoop;
                toolExecution2 = toolExecution;
                function11.invoke(BatchRunner.INSTANCE.redactArgs(toolCall2.getArgsJson()));
                frame = toolExecution2.getFrame();
                if (frame != null) {
                    numBoxInt = Boxing.boxInt(actionExecutor5.getRecorder().nextShot());
                } else {
                    numBoxInt = null;
                }
                long jNow4 = agentLoop3.now();
                String name3 = toolCall2.getName();
                OperationGuards operationGuards7 = operationGuards3;
                String strClipResult2 = RunEvent.INSTANCE.clipResult(Redactor.INSTANCE.text(toolExecution2.getContent().toString()));
                Boolean changed4 = toolExecution2.getChanged();
                if (batchRunner4 != null) {
                    waitedMs = batchRunner4.getWaitedMs();
                } else {
                    waitedMs = 0;
                }
                agentLoop3.emit(new RunEvent.ToolResult(jNow4, i5, name3, strClipResult2, changed4, numBoxInt, j, waitedMs, (String) null, toolCall2.getId(), 256, (DefaultConstructorMarker) null));
                place = toolExecution2.getPlace();
                if (place != null) {
                    function10.invoke(place);
                    Unit unit3 = Unit.INSTANCE;
                }
                if (Intrinsics.areEqual(toolExecution2.getContent().get((Object) str5), JsonElementKt.JsonPrimitive("confirmation_required"))) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                Verb verb2 = agentLoop3.tools.verb(toolCall2.getName());
                if (i3 != 0) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (batchRunner4 == null) {
                    z5 = true;
                    z6 = z2;
                } else {
                    z5 = true;
                    z6 = z2;
                }
                if (!z6) {
                    z5 = z2;
                }
                Boolean changed5 = toolExecution2.getChanged();
                if (place != null) {
                    name = place.getName();
                } else {
                    name = null;
                }
                stepTrack4.after(verb2, z4, z5, changed5, false, name);
                if (i3 != 0) {
                    stepTrack4.markRecovery();
                }
                if (frame == null) {
                }
                stop = operationGuards7.getStop();
                if (stop != null) {
                    return StopRules.INSTANCE.guard(stop);
                }
                return null;
            case 2:
                int i8 = c11293.I$1;
                long j3 = c11293.J$0;
                i6 = c11293.I$0;
                ToolExecution toolExecution5 = (ToolExecution) c11293.L$9;
                BatchRunner batchRunner7 = (BatchRunner) c11293.L$8;
                Function1<? super Place, Unit> function15 = (Function1) c11293.L$7;
                function11 = (Function1) c11293.L$6;
                StepTrack stepTrack6 = (StepTrack) c11293.L$5;
                ActionExecutor actionExecutor7 = (ActionExecutor) c11293.L$4;
                OperationGuards operationGuards8 = (OperationGuards) c11293.L$3;
                List<Message> list13 = (List) c11293.L$2;
                Part.ToolCall toolCall4 = (Part.ToolCall) c11293.L$1;
                AgentLoop agentLoop7 = (AgentLoop) c11293.L$0;
                ResultKt.throwOnFailure(obj3);
                i3 = i8;
                agentLoop4 = agentLoop7;
                str5 = "error";
                stepTrack4 = stepTrack6;
                function12 = function15;
                list6 = list13;
                c11292 = c11293;
                objLookNow = obj3;
                operationGuards4 = operationGuards8;
                batchRunner5 = batchRunner7;
                toolCall2 = toolCall4;
                toolExecution3 = toolExecution5;
                actionExecutor5 = actionExecutor7;
                j = j3;
                glance = (ToolDispatcher.Glance) objLookNow;
                if (glance != null) {
                    List<Message> list14 = list6;
                    Role role4 = Role.User;
                    Part[] partArr2 = new Part[2];
                    z2 = false;
                    partArr2[0] = new Part.Text(AgentLoopKt.batchViewNote(glance.getContent().toString()));
                    image = glance.getImage();
                    if (image != null) {
                        partModelImage = agentLoop4.tools.modelImage(image, Boxing.boxInt(glance.getImageId()));
                    } else {
                        partModelImage = null;
                    }
                    partArr2[1] = partModelImage;
                    list14.add(new Message(role4, CollectionsKt.listOfNotNull((Object[]) partArr2), Author.Mika));
                    Unit unit4 = Unit.INSTANCE;
                } else {
                    agentLoop4 = agentLoop4;
                    z2 = false;
                }
                i3 = i3;
                operationGuards3 = operationGuards4;
                toolExecution2 = toolExecution3;
                batchRunner4 = batchRunner5;
                function10 = function12;
                agentLoop3 = agentLoop4;
                i5 = i6;
                function11.invoke(BatchRunner.INSTANCE.redactArgs(toolCall2.getArgsJson()));
                frame = toolExecution2.getFrame();
                if (frame != null) {
                    numBoxInt = Boxing.boxInt(actionExecutor5.getRecorder().nextShot());
                } else {
                    numBoxInt = null;
                }
                long jNow5 = agentLoop3.now();
                String name4 = toolCall2.getName();
                OperationGuards operationGuards9 = operationGuards3;
                String strClipResult3 = RunEvent.INSTANCE.clipResult(Redactor.INSTANCE.text(toolExecution2.getContent().toString()));
                Boolean changed6 = toolExecution2.getChanged();
                if (batchRunner4 != null) {
                    waitedMs = batchRunner4.getWaitedMs();
                } else {
                    waitedMs = 0;
                }
                agentLoop3.emit(new RunEvent.ToolResult(jNow5, i5, name4, strClipResult3, changed6, numBoxInt, j, waitedMs, (String) null, toolCall2.getId(), 256, (DefaultConstructorMarker) null));
                place = toolExecution2.getPlace();
                if (place != null) {
                    function10.invoke(place);
                    Unit unit5 = Unit.INSTANCE;
                }
                if (Intrinsics.areEqual(toolExecution2.getContent().get((Object) str5), JsonElementKt.JsonPrimitive("confirmation_required"))) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                Verb verb3 = agentLoop3.tools.verb(toolCall2.getName());
                if (i3 != 0) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (batchRunner4 == null) {
                    z5 = true;
                    z6 = z2;
                } else {
                    z5 = true;
                    z6 = z2;
                }
                if (!z6) {
                    z5 = z2;
                }
                Boolean changed7 = toolExecution2.getChanged();
                if (place != null) {
                    name = place.getName();
                } else {
                    name = null;
                }
                stepTrack4.after(verb3, z4, z5, changed7, false, name);
                if (i3 != 0) {
                    stepTrack4.markRecovery();
                }
                if (frame == null) {
                }
                stop = operationGuards9.getStop();
                if (stop != null) {
                    return StopRules.INSTANCE.guard(stop);
                }
                return null;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final boolean ranAnyStep(JsonObject content) {
        boolean z;
        Object obj = content.get("steps");
        Iterable iterable = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (iterable == null) {
            return false;
        }
        Iterable $this$any$iv = iterable;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                JsonElement it = (JsonElement) element$iv;
                JsonObject jsonObject = it instanceof JsonObject ? (JsonObject) it : null;
                if (!Intrinsics.areEqual(jsonObject != null ? (JsonElement) jsonObject.get((Object) "executed") : null, JsonElementKt.JsonPrimitive((Boolean) false))) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    private final String owedFollowUp(String answered) {
        ConfirmationRequest r;
        ConfirmationGate confirmationGate = this.confirmations;
        String it = null;
        if (confirmationGate == null || (r = confirmationGate.getGranted()) == null) {
            if (answered != null) {
                return Feedback.INSTANCE.format("followup_answered", TuplesKt.to(PageDialog.PROMPT, StringsKt.take(answered, 200)));
            }
            return null;
        }
        String[] strArr = new String[3];
        strArr[0] = r.getAction().name();
        String p0 = r.getTarget();
        if (StringsKt.isBlank(p0)) {
            p0 = null;
        }
        strArr[1] = p0;
        String p1 = r.getContent();
        if (StringsKt.isBlank(p1)) {
            p1 = null;
        }
        if (p1 != null) {
            String it2 = p1;
            it = "「" + it2 + "」";
        }
        strArr[2] = it;
        String what = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null);
        return Feedback.INSTANCE.format("followup_approved", TuplesKt.to("action", what));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x0128  */
    /* JADX WARN: Code duplicated, block: B:41:0x0148 A[LOOP:0: B:39:0x0142->B:41:0x0148, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x0176  */
    /* JADX WARN: Code duplicated, block: B:48:0x018e  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object conclude(String task, String str, final int step, ReviewFacts facts, List<Message> list, Continuation<? super TaskState> continuation) {
        C11311 c11311;
        String answer;
        List<Message> list2;
        Object objReview;
        String answer2;
        AgentLoop agentLoop;
        int step2;
        Object objSourcesOnly;
        AgentLoop agentLoop2;
        List sources;
        AnswerReview.Review r;
        List<String> unconfirmed;
        Collection destination$iv$iv;
        if (continuation instanceof C11311) {
            c11311 = (C11311) continuation;
            if ((c11311.label & Integer.MIN_VALUE) != 0) {
                c11311.label -= Integer.MIN_VALUE;
            } else {
                c11311 = new C11311(continuation);
            }
        } else {
            c11311 = new C11311(continuation);
        }
        Object $result = c11311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11311.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                answer = str;
                if (!this.reviewFinalAnswer) {
                    AnswerReview answerReview = this.review;
                    Map<Integer, List<Integer>> map = this.media;
                    c11311.L$0 = this;
                    c11311.L$1 = answer;
                    c11311.label = 1;
                    objSourcesOnly = answerReview.sourcesOnly(task, answer, map, c11311);
                    if (objSourcesOnly == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    agentLoop2 = this;
                    sources = (List) objSourcesOnly;
                    if (!sources.isEmpty()) {
                        agentLoop2.emit(new RunEvent.Sources(agentLoop2.now(), sources));
                    }
                    return new TaskState.Succeeded(answer, false, null, sources, null, false, 20, null);
                }
                AnswerReview answerReview2 = this.review;
                List<String> list3 = this.earlierGoals;
                Map<Integer, List<Integer>> map2 = this.media;
                Function0<Unit> function0 = new Function0() { // from class: com.mibot.core.agent.AgentLoop$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AgentLoop.conclude$lambda$91(this.f$0, step);
                    }
                };
                c11311.L$0 = this;
                c11311.L$1 = answer;
                c11311.L$2 = list;
                c11311.I$0 = step;
                c11311.label = 2;
                list2 = list;
                objReview = answerReview2.review(task, answer, step, facts, list3, map2, function0, c11311);
                if (objReview == coroutine_suspended) {
                    return coroutine_suspended;
                }
                answer2 = answer;
                agentLoop = this;
                step2 = step;
                r = (AnswerReview.Review) objReview;
                unconfirmed = r.getUnconfirmed();
                if (unconfirmed.isEmpty() && list2 != null && !agentLoop.gapsNudged) {
                    agentLoop.gapsNudged = true;
                    Notice it = TurnPolicy.INSTANCE.unconfirmed(r.getGaps(), r.getObjections());
                    list2.add(agentLoop.ctx.notice(it.getSource(), it.getText()));
                    return null;
                }
                if (!unconfirmed.isEmpty()) {
                    long jNow = agentLoop.now();
                    List<String> $this$map$iv = unconfirmed;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        String p0 = (String) item$iv$iv;
                        destination$iv$iv.add(agentLoop.detail(p0));
                    }
                    agentLoop.emit(new RunEvent.Unconfirmed(jNow, step2, (List) destination$iv$iv));
                }
                if (!r.getSources().isEmpty()) {
                    agentLoop.emit(new RunEvent.Sources(agentLoop.now(), r.getSources()));
                }
                if (unconfirmed.isEmpty()) {
                    return new TaskState.Succeeded(answer2, r.getVerified(), r.getNote(), r.getSources(), null, r.getReviewed(), 16, null);
                }
                return new TaskState.Succeeded(answer2, false, UNCONFIRMED_NOTE + CollectionsKt.joinToString$default(unconfirmed, "、", null, null, 0, null, null, 62, null), r.getSources(), unconfirmed, false, 32, null);
            case 1:
                String answer3 = (String) c11311.L$1;
                agentLoop2 = (AgentLoop) c11311.L$0;
                ResultKt.throwOnFailure($result);
                answer = answer3;
                objSourcesOnly = $result;
                sources = (List) objSourcesOnly;
                if (!sources.isEmpty()) {
                    agentLoop2.emit(new RunEvent.Sources(agentLoop2.now(), sources));
                }
                return new TaskState.Succeeded(answer, false, null, sources, null, false, 20, null);
            case 2:
                int step3 = c11311.I$0;
                List<Message> list4 = (List) c11311.L$2;
                answer2 = (String) c11311.L$1;
                agentLoop = (AgentLoop) c11311.L$0;
                ResultKt.throwOnFailure($result);
                list2 = list4;
                step2 = step3;
                objReview = $result;
                r = (AnswerReview.Review) objReview;
                unconfirmed = r.getUnconfirmed();
                if (unconfirmed.isEmpty()) {
                }
                if (!unconfirmed.isEmpty()) {
                    long jNow2 = agentLoop.now();
                    List<String> $this$map$iv2 = unconfirmed;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    while (r15.hasNext()) {
                        String p1 = (String) item$iv$iv;
                        destination$iv$iv.add(agentLoop.detail(p1));
                    }
                    agentLoop.emit(new RunEvent.Unconfirmed(jNow2, step2, (List) destination$iv$iv));
                }
                if (!r.getSources().isEmpty()) {
                    agentLoop.emit(new RunEvent.Sources(agentLoop.now(), r.getSources()));
                }
                if (unconfirmed.isEmpty()) {
                    return new TaskState.Succeeded(answer2, r.getVerified(), r.getNote(), r.getSources(), null, r.getReviewed(), 16, null);
                }
                return new TaskState.Succeeded(answer2, false, UNCONFIRMED_NOTE + CollectionsKt.joinToString$default(unconfirmed, "、", null, null, 0, null, null, 62, null), r.getSources(), unconfirmed, false, 32, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit conclude$lambda$91(AgentLoop this$0, int $step) {
        MutableStateFlow<TaskState> mutableStateFlow = this$0._state;
        TaskState value = this$0._state.getValue();
        TaskState.Running running = value instanceof TaskState.Running ? (TaskState.Running) value : null;
        mutableStateFlow.setValue(new TaskState.Running($step, VERIFYING_NOTE, null, null, VERIFYING_NOTE, null, running != null ? running.getPreview() : null, 44, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:152:0x0469 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0440  */
    /* JADX WARN: Code duplicated, block: B:67:0x046c A[LOOP:2: B:62:0x043a->B:67:0x046c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x0562 -> B:94:0x057b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object finalTurn(java.lang.String r46, java.util.List<com.mibot.core.model.Message> r47, java.util.List<com.mibot.core.model.ToolSpec> r48, int r49, java.util.Map<java.lang.String, java.lang.String> r50, com.mibot.core.observation.Place r51, com.mibot.core.action.ActionRecorder r52, com.mibot.core.agent.ReviewFacts r53, com.mibot.core.run.RunInbox r54, com.mibot.core.agent.Closeout r55, com.mibot.core.agent.CompletionPlan r56, kotlin.coroutines.Continuation<? super com.mibot.core.agent.TaskState> r57) {
        /*
            Method dump skipped, instruction units count: 1820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.agent.AgentLoop.finalTurn(java.lang.String, java.util.List, java.util.List, int, java.util.Map, com.mibot.core.observation.Place, com.mibot.core.action.ActionRecorder, com.mibot.core.agent.ReviewFacts, com.mibot.core.run.RunInbox, com.mibot.core.agent.Closeout, com.mibot.core.agent.CompletionPlan, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object finalTurn$default(AgentLoop agentLoop, String str, List list, List list2, int i, Map map, Place place, ActionRecorder actionRecorder, ReviewFacts reviewFacts, RunInbox runInbox, Closeout closeout, CompletionPlan completionPlan, Continuation continuation, int i2, Object obj) {
        Closeout closeout2;
        CompletionPlan completionPlan2;
        if ((i2 & 512) == 0) {
            closeout2 = closeout;
        } else {
            closeout2 = Closeout.StepLimit;
        }
        if ((i2 & 1024) == 0) {
            completionPlan2 = completionPlan;
        } else {
            completionPlan2 = null;
        }
        return agentLoop.finalTurn(str, list, list2, i, map, place, actionRecorder, reviewFacts, runInbox, closeout2, completionPlan2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence finalTurn$lambda$98$lambda$95(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0013\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/agent/AgentLoop$Companion;", "", "<init>", "()V", "STEER_MARKER", "", "DEFAULT_MAX_STEPS", "", "UNLIMITED_STEPS", "VERIFYING_NOTE", "APPROVED_STEP_FIRST", "getAPPROVED_STEP_FIRST", "()Ljava/lang/String;", "UNCONFIRMED_NOTE", "PAYMENT", "DEFAULT_INPUT_TIMEOUT_MS", "", "HANDBACK_NOTE", "getHANDBACK_NOTE", "USER_FINISHED_NOTE", "getUSER_FINISHED_NOTE", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getAPPROVED_STEP_FIRST() {
            return Feedback.INSTANCE.get("approved_step_first");
        }

        public final String getHANDBACK_NOTE() {
            return UserExchange.INSTANCE.getHANDBACK_NOTE();
        }

        public final String getUSER_FINISHED_NOTE() {
            return Feedback.INSTANCE.get("user_finished_note");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long now() {
        return this.clock.invoke().longValue();
    }

    private final String detail(String s) {
        return RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(s));
    }

    private final void record(Function0<Unit> block) {
        try {
            block.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emit(RunEvent e) {
        try {
            this.sink.event(e);
        } catch (CancellationException e$iv) {
            throw e$iv;
        } catch (Throwable th) {
        }
    }

    private final RunEvent.TaskEnded ended(TaskState end) {
        if (end instanceof TaskState.Succeeded) {
            return new RunEvent.TaskEnded(now(), ((TaskState.Succeeded) end).getDoubtful() ? "unverified" : "succeeded", Redactor.INSTANCE.text(((TaskState.Succeeded) end).getAnswer()), (String) null, 8, (DefaultConstructorMarker) null);
        }
        if (!(end instanceof TaskState.Failed)) {
            return Intrinsics.areEqual(end, TaskState.Cancelled.INSTANCE) ? new RunEvent.TaskEnded(now(), RemoteStatus.CANCELLED, Conversation.CANCELLED_OUTCOME, (String) null, 8, (DefaultConstructorMarker) null) : new RunEvent.TaskEnded(now(), "error", "任务异常中断", (String) null, 8, (DefaultConstructorMarker) null);
        }
        long jNow = now();
        String strText = Redactor.INSTANCE.text(((TaskState.Failed) end).getReason());
        String lowerCase = ((TaskState.Failed) end).getKind().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new RunEvent.TaskEnded(jNow, "failed", strText, lowerCase);
    }

    private final RunEvent.State waitingEvent(TaskState s) {
        if (s instanceof TaskState.Held) {
            return new RunEvent.State(now(), ((TaskState.Held) s).getReason().getCode(), detail(((TaskState.Held) s).getReason().getWhy()));
        }
        long jNow = now();
        String simpleName = Reflection.getOrCreateKotlinClass(s.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        return new RunEvent.State(jNow, simpleName, "");
    }
}
