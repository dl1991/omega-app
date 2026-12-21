package com.mibot.core.tool;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.capability.Capability;
import com.mibot.core.capability.Paced;
import com.mibot.core.capability.PromptEnv;
import com.mibot.core.capability.PromptSections;
import com.mibot.core.guard.OffScreenGuard;
import com.mibot.core.knowledge.BundledScripts;
import com.mibot.core.knowledge.GuideCatalog;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.knowledge.Link;
import com.mibot.core.memory.Change;
import com.mibot.core.memory.UserUtterances;
import com.mibot.core.model.Part;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.observation.Look;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.uistate.UiStates;
import com.mibot.core.userscreen.ScreenLine;
import com.mibot.core.userscreen.UserScreen;
import com.mibot.core.verify.Evidence;
import com.mibot.core.verify.EvidenceLedger;
import com.mibot.core.verify.Verifier;
import com.mibot.core.vision.ImageOps;
import com.mibot.core.vision.ModelImage;
import com.mibot.core.vision.VisionService;
import com.mibot.core.visual.Recall;
import com.mibot.core.visual.Shots;
import com.openminis.app.backup.BackupHistory;
import com.openminis.app.ui.chat.share.ChatShareContent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ToolDispatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ü\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 í\u00012\u00020\u0001:\u0004ì\u0001í\u0001B\u00ad\u0001\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u001a\b\u0002\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00030\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00112\u0006\u0010#\u001a\u00020\u0006H\u0002J\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0011J\"\u00106\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\u0006\u00107\u001a\u00020\u00112\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001109J\u000e\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u0011J\u000e\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110!H\u0002J&\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u00032\u000e\b\u0002\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u00032\b\b\u0002\u0010@\u001a\u000204J\u0010\u0010]\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010^J\u0006\u0010_\u001a\u000204J$\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\f\u0010a\u001a\b\u0012\u0004\u0012\u00020>0\u00032\b\b\u0002\u0010@\u001a\u000204J\b\u0010b\u001a\u0004\u0018\u00010cJ\f\u0010d\u001a\b\u0012\u0004\u0012\u00020>0\u0003J\u000e\u0010e\u001a\u0002042\u0006\u0010f\u001a\u00020\u0011J\u000e\u0010g\u001a\u0002042\u0006\u0010f\u001a\u00020\u0011J\u0018\u0010h\u001a\u0004\u0018\u00010\u00112\u0006\u0010f\u001a\u00020\u00112\u0006\u0010i\u001a\u00020jJ\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003J\u0012\u0010p\u001a\u0004\u0018\u00010q2\b\u0010f\u001a\u0004\u0018\u00010\u0011J\u0010\u0010r\u001a\u0004\u0018\u00010\u00112\u0006\u0010f\u001a\u00020\u0011J\u000e\u0010s\u001a\u0002042\u0006\u0010f\u001a\u00020\u0011J\u0010\u0010t\u001a\u0004\u0018\u00010u2\u0006\u0010f\u001a\u00020\u0011J\u0014\u0010v\u001a\u00020w2\f\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00110!J\u0016\u0010y\u001a\u00020w2\u0006\u0010f\u001a\u00020\u00112\u0006\u0010i\u001a\u00020jJ\u000e\u0010z\u001a\u00020w2\u0006\u0010{\u001a\u000204J\u0018\u0010|\u001a\u0004\u0018\u00010}2\u0006\u0010f\u001a\u00020\u00112\u0006\u0010i\u001a\u00020jJ&\u0010~\u001a\u00020}2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\f\b\u0002\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0086@¢\u0006\u0003\u0010\u0083\u0001J?\u0010\u0084\u0001\u001a\u00020}2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\f\b\u0002\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u00012\f\b\u0002\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0086@¢\u0006\u0003\u0010\u0089\u0001J1\u0010\u008b\u0001\u001a\u00020}2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0082@¢\u0006\u0003\u0010\u008c\u0001J:\u0010\u008d\u0001\u001a\u00020}2\u0007\u0010\u008e\u0001\u001a\u00020\u00062\u0007\u0010\u007f\u001a\u00030\u0080\u00012\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0082@¢\u0006\u0003\u0010\u008f\u0001JC\u0010\u0090\u0001\u001a\u00020}2\u0007\u0010\u008e\u0001\u001a\u00020\u00062\u0007\u0010i\u001a\u00030\u0091\u00012\u0007\u0010\u007f\u001a\u00030\u0080\u00012\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0082@¢\u0006\u0003\u0010\u0092\u0001J+\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u00010\u00032\u000e\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u00010\u00032\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0011H\u0002J\u0019\u0010\u009c\u0001\u001a\u00020}2\u0006\u0010f\u001a\u00020\u00112\u0006\u0010i\u001a\u00020jH\u0002J\b\u0010\u009d\u0001\u001a\u00030\u0082\u0001J\u0011\u0010\u009e\u0001\u001a\u0002042\b\u0010\u009f\u0001\u001a\u00030\u0082\u0001J\u0019\u0010 \u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010f\u001a\u00020\u0011H\u0000¢\u0006\u0003\b¡\u0001J\u0012\u0010¢\u0001\u001a\u0005\u0018\u00010£\u00012\u0006\u0010f\u001a\u00020\u0011J\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010¥\u00012\u0006\u0010f\u001a\u00020\u00112\b\b\u0002\u0010i\u001a\u00020jJ\u0011\u0010¦\u0001\u001a\u00020w2\b\u0010§\u0001\u001a\u00030¨\u0001J\u0019\u0010©\u0001\u001a\u00020w2\u0007\u0010ª\u0001\u001a\u00020\u00112\u0007\u0010«\u0001\u001a\u00020\u0011J'\u0010¬\u0001\u001a\u00030\u00ad\u00012\t\b\u0002\u0010®\u0001\u001a\u0002042\t\b\u0002\u0010¯\u0001\u001a\u000204H\u0086@¢\u0006\u0003\u0010°\u0001J\u0018\u0010¶\u0001\u001a\u00020j2\u0007\u0010\u008e\u0001\u001a\u00020\u00112\u0006\u0010i\u001a\u00020jJ\u001a\u0010·\u0001\u001a\u00020w2\b\u0010¸\u0001\u001a\u00030¹\u0001H\u0086@¢\u0006\u0003\u0010º\u0001J\u0015\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003H\u0086@¢\u0006\u0002\u0010^J<\u0010¼\u0001\u001a\u00030½\u00012\b\u0010¾\u0001\u001a\u00030¿\u00012\u000f\u0010À\u0001\u001a\n\u0012\u0005\u0012\u00030¹\u00010Á\u00012\u000e\u0010Â\u0001\u001a\t\u0012\u0004\u0012\u0002040Á\u0001H\u0086@¢\u0006\u0003\u0010Ã\u0001J\u0010\u0010Ä\u0001\u001a\u00020w2\u0007\u0010Å\u0001\u001a\u00020\u0011J\u0019\u0010Æ\u0001\u001a\u00020w2\u0007\u0010Å\u0001\u001a\u00020\u00112\u0007\u0010Ç\u0001\u001a\u000204J&\u0010È\u0001\u001a\u00030É\u00012\u0007\u0010\u008e\u0001\u001a\u00020\u00112\u0007\u0010Ê\u0001\u001a\u000204H\u0080@¢\u0006\u0006\bË\u0001\u0010Ì\u0001J!\u0010Í\u0001\u001a\u00020w2\u0007\u0010\u008e\u0001\u001a\u00020\u00112\u0007\u0010Î\u0001\u001a\u00020jH\u0000¢\u0006\u0003\bÏ\u0001J\u001a\u0010Ð\u0001\u001a\u00020w2\u0007\u0010Ñ\u0001\u001a\u00020\u00112\b\u0010Ò\u0001\u001a\u00030Ó\u0001J\t\u0010Ô\u0001\u001a\u00020\u0011H\u0002J$\u0010Õ\u0001\u001a\u00030Ö\u00012\b\u0010×\u0001\u001a\u00030Ø\u00012\n\u0010Ù\u0001\u001a\u0005\u0018\u00010\u0082\u0001¢\u0006\u0003\u0010Ú\u0001J \u0010Û\u0001\u001a\u0013\u0012\u0005\u0012\u00030Ø\u0001\u0012\u0005\u0012\u00030\u0082\u0001\u0018\u00010Ü\u0001H\u0086@¢\u0006\u0002\u0010^J\u0012\u0010Ý\u0001\u001a\u0005\u0018\u00010Þ\u0001H\u0086@¢\u0006\u0002\u0010^J(\u0010ß\u0001\u001a\u0002042\t\u0010à\u0001\u001a\u0004\u0018\u00010\u00112\t\u0010á\u0001\u001a\u0004\u0018\u00010\u00112\t\u0010â\u0001\u001a\u0004\u0018\u00010\u0011J\u0017\u0010ã\u0001\u001a\u00020w2\u000e\u0010ä\u0001\u001a\t\u0012\u0005\u0012\u00030å\u00010\u0003J\u000f\u0010ê\u0001\u001a\u000204H\u0000¢\u0006\u0003\bë\u0001R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00110'j\b\u0012\u0004\u0012\u00020\u0011`(X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00110'j\b\u0012\u0004\u0012\u00020\u0011`(X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010,R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00110!8F¢\u0006\u0006\u001a\u0004\b0\u0010,R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00110!8F¢\u0006\u0006\u001a\u0004\b2\u0010,R\u0011\u0010A\u001a\u00020B¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010E\u001a\u0004\u0018\u00010F8F¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0011\u0010I\u001a\u0002048F¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0011\u0010L\u001a\u0002048F¢\u0006\u0006\u001a\u0004\bM\u0010KR\u0013\u0010N\u001a\u0004\u0018\u00010O8F¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0016\u0010R\u001a\u0004\u0018\u00010S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0016\u0010V\u001a\u0004\u0018\u00010W8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0011\u0010Z\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0011\u0010k\u001a\u00020l8F¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0010\u0010\u008a\u0001\u001a\u00030\u0082\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u0097\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0094\u0001\u0012\u0004\u0012\u00020w\u0018\u00010\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R)\u0010²\u0001\u001a\u0002042\u0007\u0010±\u0001\u001a\u0002048F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b³\u0001\u0010K\"\u0006\b´\u0001\u0010µ\u0001R\u001b\u0010æ\u0001\u001a\t\u0012\u0005\u0012\u00030ç\u00010\u00038F¢\u0006\b\u001a\u0006\bè\u0001\u0010é\u0001¨\u0006î\u0001"}, d2 = {"Lcom/mibot/core/tool/ToolDispatcher;", "", "capabilities", "", "Lcom/mibot/core/capability/Capability;", "tools", "Lcom/mibot/core/tool/AgentTool;", "sections", "Lcom/mibot/core/capability/PromptSections;", "config", "Lcom/mibot/core/tool/ToolConfig;", "surfaceLayer", "Lkotlin/Function1;", "Lcom/mibot/core/tool/ToolContext;", "Lcom/mibot/core/tool/SurfaceLayer;", "formerPrefix", "", "", "renamed", "retired", "moved", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/mibot/core/tool/ToolConfig;Lkotlin/jvm/functions/Function1;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "evidenceLog", "Lcom/mibot/core/tool/EvidenceLog;", "shots", "Lcom/mibot/core/visual/Shots;", "ctx", "getCtx$core", "()Lcom/mibot/core/tool/ToolContext;", "surfaces", "folding", "screenGroups", "", "groupOf", "t", "registry", "Lcom/mibot/core/tool/ToolRegistry;", "opened", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "usedGroups", "entryless", "getEntryless", "()Ljava/util/Set;", "entryless$delegate", "Lkotlin/Lazy;", UiStates.EXPANDED, "getExpanded", "used", "getUsed", "expand", "", "group", "preload", MainScreenWatch.KEY_TASK, "previous", "", "userWords", "text", "openSet", "offeredNow", "Lcom/mibot/core/model/ToolSpec;", "screenExtra", "all", ChatShareContent.LEGACY_BLOCK_ID, "Lcom/mibot/core/tool/LegacyNames;", "getLegacy", "()Lcom/mibot/core/tool/LegacyNames;", "vision", "Lcom/mibot/core/vision/VisionService;", "getVision", "()Lcom/mibot/core/vision/VisionService;", "seesImages", "getSeesImages", "()Z", "inlineScreen", "getInlineScreen", "utterances", "Lcom/mibot/core/memory/UserUtterances;", "getUtterances", "()Lcom/mibot/core/memory/UserUtterances;", "imageOps", "Lcom/mibot/core/vision/ImageOps;", "getImageOps", "()Lcom/mibot/core/vision/ImageOps;", "skillCatalog", "Lcom/mibot/core/knowledge/GuideCatalog;", "getSkillCatalog$core", "()Lcom/mibot/core/knowledge/GuideCatalog;", "surface", "getSurface", "()Ljava/lang/String;", "placeMode", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scriptsOffered", "promptSections", "specs", "offScreenGuard", "Lcom/mibot/core/guard/OffScreenGuard;", "definitions", "writesScreen", HintConstants.AUTOFILL_HINT_NAME, "offScreen", "callReason", "args", "Lkotlinx/serialization/json/JsonObject;", "index", "Lcom/mibot/core/tool/ToolIndex;", "getIndex", "()Lcom/mibot/core/tool/ToolIndex;", "batchable", "verb", "Lcom/mibot/core/tool/Verb;", "surfaceOf", "composite", "gateTarget", "Lcom/mibot/core/risk/GateTarget;", "setVisibleObservations", "", "readIds", "aim", "release", "succeeded", "misaimed", "Lcom/mibot/core/tool/ToolExecution;", "executeRead", NotificationCompat.CATEGORY_CALL, "Lcom/mibot/core/model/Part$ToolCall;", "step", "", "(Lcom/mibot/core/model/Part$ToolCall;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "pass", "Lcom/mibot/core/tool/ActionPass;", "sub", "Lcom/mibot/core/tool/SubActions;", "(Lcom/mibot/core/model/Part$ToolCall;Lcom/mibot/core/tool/ActionPass;Ljava/lang/Integer;Lcom/mibot/core/tool/SubActions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executed", "dispatch", "(Lcom/mibot/core/model/Part$ToolCall;Ljava/lang/Integer;Lcom/mibot/core/tool/SubActions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchTool", "tool", "(Lcom/mibot/core/tool/AgentTool;Lcom/mibot/core/model/Part$ToolCall;Ljava/lang/Integer;Lcom/mibot/core/tool/SubActions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/AgentTool;Lcom/mibot/core/tool/Args;Lcom/mibot/core/model/Part$ToolCall;Ljava/lang/Integer;Lcom/mibot/core/tool/SubActions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remember", "Lcom/mibot/core/observation/Observation;", "observations", "capability", "observer", "getObserver", "()Lkotlin/jvm/functions/Function1;", "setObserver", "(Lkotlin/jvm/functions/Function1;)V", "unknown", "ledgerMark", "readSince", "mark", "declared", "declared$core", "declaredRisk", "Lcom/mibot/core/tool/Risk;", "approvalRisk", "Lcom/mibot/core/action/Risk;", "noteUserScreen", "screen", "Lcom/mibot/core/userscreen/UserScreen;", "noteUserAnswer", PageDialog.PROMPT, "answer", "evidence", "Lcom/mibot/core/verify/Evidence;", "withImage", "fresh", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "captureTargets", "getCaptureTargets", "setCaptureTargets", "(Z)V", "portRecord", "settle", "timeoutMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visibleText", "waitUntil", "Lcom/mibot/core/tool/UntilOutcome;", "until", "Lcom/mibot/core/tool/Until;", "clock", "Lkotlin/Function0;", BackupHistory.INTERRUPTED_MARKER, "(Lcom/mibot/core/tool/Until;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "outwardStart", KnowledgeIndex.SITE, "outwardEnd", "done", "beforeWrite", "Lcom/mibot/core/capability/Paced;", "outward", "beforeWrite$core", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterWrite", "result", "afterWrite$core", "noteTakeover", HelperHandoff.KEY_REASON, "back", "Lcom/mibot/core/tool/HandBack;", "stepLabel", "modelImage", "Lcom/mibot/core/model/Part$Image;", "img", "", "screenshotId", "([BLjava/lang/Integer;)Lcom/mibot/core/model/Part$Image;", "imageNow", "Lkotlin/Pair;", "lookNow", "Lcom/mibot/core/tool/ToolDispatcher$Glance;", "linkAllowed", "action", "uri", "pkg", "allowLinks", "links", "Lcom/mibot/core/knowledge/Link;", "savedChanges", "Lcom/mibot/core/memory/Change;", "getSavedChanges", "()Ljava/util/List;", "keepsRecallImages", "keepsRecallImages$core", "Glance", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolDispatcher {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String MORE_TOOLS = "moreTools";
    private final List<Capability> capabilities;
    private final ToolContext ctx;

    /* JADX INFO: renamed from: entryless$delegate, reason: from kotlin metadata */
    private final Lazy entryless;
    private final EvidenceLog evidenceLog;
    private int executed;
    private final List<String> folding;
    private final LegacyNames legacy;
    private Function1<? super Observation, Unit> observer;
    private final LinkedHashSet<String> opened;
    private final ToolRegistry registry;
    private final Set<String> screenGroups;
    private final List<PromptSections> sections;
    private final Shots shots;
    private final SurfaceLayer surfaces;
    private final LinkedHashSet<String> usedGroups;

    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HandBackOutcome.values().length];
            try {
                iArr[HandBackOutcome.complete.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[HandBackOutcome.skipped.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[HandBackOutcome.timeout.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[HandBackOutcome.aborted.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.tool.ToolDispatcher$dispatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {0, 0}, l = {241}, m = "dispatch", n = {"this", "opening"}, s = {"L$0", "L$1"})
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
            return ToolDispatcher.this.dispatch(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.tool.ToolDispatcher$dispatchTool$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {0, 0}, l = {260}, m = "dispatchTool", n = {"this", "ok"}, s = {"L$0", "L$1"})
    static final class C12731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12731(Continuation<? super C12731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ToolDispatcher.this.dispatchTool(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.tool.ToolDispatcher$evidence$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {0, 0}, l = {363}, m = "evidence", n = {"this", "e"}, s = {"L$0", "L$1"})
    static final class C12741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12741(Continuation<? super C12741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ToolDispatcher.this.evidence(false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.tool.ToolDispatcher$lookNow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {0}, l = {432}, m = "lookNow", n = {"this"}, s = {"L$0"})
    static final class C12751 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12751(Continuation<? super C12751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ToolDispatcher.this.lookNow(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.tool.ToolDispatcher$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {0, 0, 0, 0, 0}, l = {278}, m = "run", n = {"this", "tool", "args", "outerWait", "outerIdle"}, s = {"L$0", "L$1", "L$2", "J$0", "I$0"})
    static final class C12761 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12761(Continuation<? super C12761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ToolDispatcher.this.run(null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ToolDispatcher(List<? extends Capability> capabilities, List<? extends AgentTool> tools, List<? extends PromptSections> sections, ToolConfig config, Function1<? super ToolContext, ? extends SurfaceLayer> surfaceLayer, Map<String, String> formerPrefix, Map<String, String> renamed, Map<String, String> retired, Map<String, ? extends List<String>> moved) {
        BundledScripts bundledScripts;
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(surfaceLayer, "surfaceLayer");
        Intrinsics.checkNotNullParameter(formerPrefix, "formerPrefix");
        Intrinsics.checkNotNullParameter(renamed, "renamed");
        Intrinsics.checkNotNullParameter(retired, "retired");
        Intrinsics.checkNotNullParameter(moved, "moved");
        this.capabilities = capabilities;
        this.sections = sections;
        this.evidenceLog = new EvidenceLog(null, 1, 0 == true ? 1 : 0);
        this.shots = new Shots();
        EvidenceLog evidenceLog = this.evidenceLog;
        ToolIndex toolIndex = new ToolIndex(tools, null, 2, null);
        Iterator<T> it = this.capabilities.iterator();
        while (true) {
            if (!it.hasNext()) {
                bundledScripts = null;
                break;
            }
            BundledScripts scripts = ((Capability) it.next()).getScripts();
            if (scripts != null) {
                bundledScripts = scripts;
                break;
            }
        }
        this.ctx = new ToolContext(config, evidenceLog, toolIndex, bundledScripts, this.shots);
        this.surfaces = surfaceLayer.invoke(this.ctx);
        Iterator<T> it2 = this.capabilities.iterator();
        while (it2.hasNext()) {
            ((Capability) it2.next()).onTaskStart(this.ctx);
        }
        List<Capability> list = this.capabilities;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Capability) obj).getFolds()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Capability) it3.next()).getId());
        }
        this.folding = arrayList3;
        List<Capability> list2 = this.capabilities;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list2) {
            Capability capability = (Capability) obj2;
            if (capability.getFolds() && capability.getFamily() != null) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((Capability) it4.next()).getId());
        }
        this.screenGroups = CollectionsKt.toSet(arrayList6);
        this.registry = new ToolRegistry(this.ctx, tools, new ToolDispatcher$registry$1(this));
        this.opened = new LinkedHashSet<>();
        this.usedGroups = new LinkedHashSet<>();
        this.entryless = LazyKt.lazy(new Function0() { // from class: com.mibot.core.tool.ToolDispatcher$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ToolDispatcher.entryless_delegate$lambda$7(this.f$0);
            }
        });
        this.legacy = new LegacyNames(this.ctx.getTools(), formerPrefix, renamed, retired, moved);
    }

    public /* synthetic */ ToolDispatcher(List list, List list2, List list3, ToolConfig toolConfig, Function1 function1, Map map, Map map2, Map map3, Map map4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, toolConfig, function1, (i & 32) != 0 ? MapsKt.emptyMap() : map, (i & 64) != 0 ? MapsKt.emptyMap() : map2, (i & 128) != 0 ? MapsKt.emptyMap() : map3, (i & 256) != 0 ? MapsKt.emptyMap() : map4);
    }

    /* JADX INFO: renamed from: getCtx$core, reason: from getter */
    public final ToolContext getCtx() {
        return this.ctx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String groupOf(AgentTool t) {
        if (CollectionsKt.contains(this.folding, t.getCapability())) {
            return t.getCapability();
        }
        if (!t.getWithScreens() || this.screenGroups.isEmpty()) {
            return null;
        }
        return ToolGroups.SCREENS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set entryless_delegate$lambda$7(ToolDispatcher this$0) {
        Iterable $this$filter$iv = this$0.folding;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if ((this$0.registry.members(it).isEmpty() || this$0.registry.hasEntry(it)) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    private final Set<String> getEntryless() {
        return (Set) this.entryless.getValue();
    }

    public final Set<String> getExpanded() {
        return SetsKt.plus((Set) getEntryless(), (Iterable) this.opened);
    }

    public final Set<String> getUsed() {
        return CollectionsKt.toSet(this.usedGroups);
    }

    public final boolean expand(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        return this.folding.contains(group) && !getEntryless().contains(group) && !this.registry.members(group).isEmpty() && this.opened.add(group);
    }

    public final List<String> preload(String task, Collection<String> previous) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(previous, "previous");
        Iterable $this$filter$iv = this.capabilities;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Capability it = (Capability) element$iv$iv;
            if (it.getFolds() && (previous.contains(it.getId()) || it.preload(task))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(((Capability) item$iv$iv).getId());
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String p0 = (String) element$iv$iv2;
            if (expand(p0)) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        return (List) destination$iv$iv3;
    }

    public final String userWords(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Iterable $this$fold$iv = this.capabilities;
        String strUserWords = text;
        for (Object element$iv : $this$fold$iv) {
            Capability c = (Capability) element$iv;
            String t = strUserWords;
            strUserWords = c.userWords(t);
        }
        return strUserWords;
    }

    private final Set<String> openSet() {
        Set<String> expanded = getExpanded();
        Set<String> $this$any$iv = expanded;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (this.screenGroups.contains(it)) {
                    z = true;
                    break;
                }
            }
        }
        return z ? SetsKt.plus(expanded, ToolGroups.SCREENS) : expanded;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List offeredNow$default(ToolDispatcher toolDispatcher, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return toolDispatcher.offeredNow(list, z);
    }

    public final List<ToolSpec> offeredNow(List<ToolSpec> screenExtra, boolean all) {
        Intrinsics.checkNotNullParameter(screenExtra, "screenExtra");
        List<ToolSpec> listLayered = this.registry.layered(all ? SetsKt.plus((Set<? extends String>) CollectionsKt.toSet(this.folding), ToolGroups.SCREENS) : openSet(), this.screenGroups.isEmpty() ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to(ToolGroups.SCREENS, screenExtra)));
        return this.screenGroups.isEmpty() ? CollectionsKt.plus((Collection) listLayered, (Iterable) screenExtra) : listLayered;
    }

    public final LegacyNames getLegacy() {
        return this.legacy;
    }

    public final VisionService getVision() {
        return this.ctx.getConfig().getVision();
    }

    public final boolean getSeesImages() {
        return this.ctx.getConfig().getVisionEnabled();
    }

    public final boolean getInlineScreen() {
        return this.ctx.getConfig().getInlineScreen();
    }

    public final UserUtterances getUtterances() {
        return this.ctx.getConfig().getUtterances();
    }

    private final ImageOps getImageOps() {
        return this.ctx.getConfig().getImageOps();
    }

    public final GuideCatalog getSkillCatalog$core() {
        return this.ctx.getConfig().getSkills();
    }

    public final String getSurface() {
        return this.surfaces.getCurrent();
    }

    public final Object placeMode(Continuation<? super String> continuation) {
        return this.surfaces.mode(continuation);
    }

    public final boolean scriptsOffered() {
        BundledScripts scripts = this.ctx.getScripts();
        return scripts != null && scripts.offered();
    }

    public static /* synthetic */ List promptSections$default(ToolDispatcher toolDispatcher, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return toolDispatcher.promptSections(list, z);
    }

    public final List<String> promptSections(List<ToolSpec> specs, boolean all) {
        int screens;
        boolean z;
        Set open;
        int openScreens;
        boolean z2;
        Intrinsics.checkNotNullParameter(specs, "specs");
        List<ToolSpec> $this$map$iv = specs;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(((ToolSpec) item$iv$iv).getName());
        }
        Set offered = CollectionsKt.toSet((List) destination$iv$iv);
        Iterable $this$filter$iv = this.capabilities;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((Capability) element$iv$iv).getFamily() != null) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$count$iv = (List) destination$iv$iv2;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            screens = 0;
        } else {
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Capability c = (Capability) element$iv;
                Set $this$any$iv = offered;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv2 = it.next();
                        String n = (String) element$iv2;
                        ToolInfo toolInfo = this.ctx.getTools().get(n);
                        if (Intrinsics.areEqual(toolInfo != null ? toolInfo.getCapability() : null, c.getId())) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    count$iv++;
                    if (count$iv < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            screens = count$iv;
        }
        if (all) {
            open = null;
        } else {
            Iterable $this$filter$iv2 = this.capabilities;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                Capability it2 = (Capability) element$iv$iv2;
                if (!it2.getFolds() || getExpanded().contains(it2.getId())) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            }
            Iterable $this$map$iv2 = (List) destination$iv$iv3;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                destination$iv$iv4.add(((Capability) item$iv$iv2).getId());
            }
            open = CollectionsKt.toSet((List) destination$iv$iv4);
        }
        Iterable $this$filter$iv3 = this.capabilities;
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv3) {
            Capability it3 = (Capability) element$iv$iv3;
            if (it3.getFamily() != null && (open == null || open.contains(it3.getId()))) {
                destination$iv$iv5.add(element$iv$iv3);
            }
        }
        Iterable $this$count$iv2 = (List) destination$iv$iv5;
        if (($this$count$iv2 instanceof Collection) && ((Collection) $this$count$iv2).isEmpty()) {
            openScreens = 0;
        } else {
            int count$iv2 = 0;
            for (Object element$iv3 : $this$count$iv2) {
                Capability c2 = (Capability) element$iv3;
                Set $this$any$iv2 = offered;
                if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                    $this$count$iv2 = $this$count$iv2;
                    z2 = false;
                } else {
                    Iterator it4 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            $this$count$iv2 = $this$count$iv2;
                            z2 = false;
                            break;
                        }
                        Object element$iv4 = it4.next();
                        String n2 = (String) element$iv4;
                        $this$count$iv2 = $this$count$iv2;
                        ToolInfo toolInfo2 = this.ctx.getTools().get(n2);
                        String capability = toolInfo2 != null ? toolInfo2.getCapability() : null;
                        String n3 = c2.getId();
                        if (Intrinsics.areEqual(capability, n3)) {
                            z2 = true;
                            break;
                        }
                        $this$count$iv2 = $this$count$iv2;
                    }
                }
                if (z2) {
                    count$iv2++;
                    if (count$iv2 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            openScreens = count$iv2;
        }
        PromptEnv env = new PromptEnv(offered, getInlineScreen(), screens, open, openScreens);
        Iterable $this$flatMap$iv = this.sections;
        Collection destination$iv$iv6 = new ArrayList();
        Iterator it5 = $this$flatMap$iv.iterator();
        while (it5.hasNext()) {
            Iterable list$iv$iv = ((PromptSections) it5.next()).sections(env);
            CollectionsKt.addAll(destination$iv$iv6, list$iv$iv);
        }
        return (List) destination$iv$iv6;
    }

    public final OffScreenGuard offScreenGuard() {
        for (Capability it : this.capabilities) {
            OffScreenGuard offScreenGuardGuard = it.guard();
            if (offScreenGuardGuard != null) {
                return offScreenGuardGuard;
            }
        }
        return null;
    }

    public final List<ToolSpec> definitions() {
        return this.registry.definitions();
    }

    public final boolean writesScreen(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AgentTool agentToolDeclared = this.registry.declared(name);
        return agentToolDeclared != null && AgentToolKt.getWritesScreen(agentToolDeclared);
    }

    public final boolean offScreen(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AgentTool agentToolDeclared = this.registry.declared(name);
        return agentToolDeclared != null && agentToolDeclared.getOffScreen();
    }

    public final String callReason(String name, JsonObject args) {
        String content;
        String string;
        ToolDef def;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        AgentTool agentToolDeclared = this.registry.declared(name);
        String str = null;
        if ((agentToolDeclared == null || (def = agentToolDeclared.getDef()) == null || !def.getOwnReason()) ? false : true) {
            return null;
        }
        Object obj = args.get(HelperHandoff.KEY_REASON);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || (string = StringsKt.trim((CharSequence) content).toString()) == null) {
            return null;
        }
        String str2 = string;
        if (!(str2.length() == 0)) {
            str = str2;
        }
        return str;
    }

    public final ToolIndex getIndex() {
        return this.ctx.getTools();
    }

    public final List<String> batchable() {
        return this.registry.batchable();
    }

    public final Verb verb(String name) {
        return this.ctx.getTools().verb(name);
    }

    public final String surfaceOf(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.surfaces.surfaceOf(this.registry.declared(name));
    }

    public final boolean composite(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AgentTool agentToolDeclared = this.registry.declared(name);
        return agentToolDeclared != null && agentToolDeclared.getComposite();
    }

    public final GateTarget gateTarget(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AgentTool it = this.registry.declared(name);
        if (it == null) {
            return null;
        }
        if (!(it.getRisk() == Risk.External)) {
            it = null;
        }
        if (it != null) {
            return it.getGateTarget();
        }
        return null;
    }

    public final void setVisibleObservations(Set<String> readIds) {
        Intrinsics.checkNotNullParameter(readIds, "readIds");
        this.surfaces.setVisible(readIds);
    }

    public final void aim(String name, JsonObject args) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        SurfaceLayer surfaceLayer = this.surfaces;
        AgentTool agentToolDeclared = this.registry.declared(name);
        surfaceLayer.enter(agentToolDeclared != null ? agentToolDeclared.aimAt(args) : null);
    }

    public final void release(boolean succeeded) {
        this.surfaces.leave(succeeded);
    }

    public final ToolExecution misaimed(String name, JsonObject args) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        AgentTool it = this.registry.declared(name);
        if (it != null) {
            return this.surfaces.misaimed(it, args, this.ctx.getTools());
        }
        return null;
    }

    public static /* synthetic */ Object executeRead$default(ToolDispatcher toolDispatcher, Part.ToolCall toolCall, Integer num, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return toolDispatcher.executeRead(toolCall, num, continuation);
    }

    public final Object executeRead(Part.ToolCall call, Integer step, Continuation<? super ToolExecution> continuation) {
        AgentTool tool = this.registry.declared(call.getName());
        return (tool == null || AgentToolKt.getReadOnly(tool)) ? dispatch(call, step, null, continuation) : ToolResultsKt.fail("not_a_read", Feedback.INSTANCE.format("not_a_read", TuplesKt.to("tool", call.getName())), false);
    }

    public static /* synthetic */ Object execute$default(ToolDispatcher toolDispatcher, Part.ToolCall toolCall, ActionPass actionPass, Integer num, SubActions subActions, Continuation continuation, int i, Object obj) {
        Integer num2;
        SubActions subActions2;
        if ((i & 4) == 0) {
            num2 = num;
        } else {
            num2 = null;
        }
        if ((i & 8) == 0) {
            subActions2 = subActions;
        } else {
            subActions2 = null;
        }
        return toolDispatcher.execute(toolCall, actionPass, num2, subActions2, continuation);
    }

    public final Object execute(Part.ToolCall call, ActionPass pass, Integer step, SubActions sub, Continuation<? super ToolExecution> continuation) {
        return dispatch(call, step, sub, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object dispatch(Part.ToolCall call, Integer step, SubActions sub, Continuation<? super ToolExecution> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String opening;
        Object objDispatchTool;
        ToolDispatcher toolDispatcher;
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
                this.surfaces.skip();
                AgentTool tool = this.registry.get(call.getName());
                if (tool == null) {
                    return unknown(call.getName(), CallJsonKt.parseArgs(call.getArgsJson()));
                }
                String group = groupOf(tool);
                if (group != null && !Intrinsics.areEqual(group, ToolGroups.SCREENS) && tool.getEntry() != Entry.Alone) {
                    this.usedGroups.add(group);
                }
                if (group == null || tool.getEntry() == Entry.Alone) {
                    group = null;
                } else if (Intrinsics.areEqual(group, ToolGroups.SCREENS)) {
                    String it = this.surfaces.getCurrent();
                    group = this.screenGroups.contains(it) ? it : null;
                }
                if (group != null) {
                    String p0 = group;
                    if (!expand(p0)) {
                        group = null;
                    }
                } else {
                    group = null;
                }
                opening = group;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = opening;
                anonymousClass1.label = 1;
                objDispatchTool = dispatchTool(tool, call, step, sub, anonymousClass1);
                if (objDispatchTool == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolDispatcher = this;
                break;
                break;
            case 1:
                String opening2 = (String) anonymousClass1.L$1;
                toolDispatcher = (ToolDispatcher) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                opening = opening2;
                objDispatchTool = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ToolExecution result = (ToolExecution) objDispatchTool;
        if (opening == null) {
            return result;
        }
        JsonObject content = result.getContent();
        Feedback feedback = Feedback.INSTANCE;
        Pair<String, ? extends Object>[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("group", opening);
        Iterable $this$filterTo$iv$iv = toolDispatcher.registry.members(opening);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            AgentTool agentTool = toolDispatcher.registry.get((String) element$iv$iv);
            if ((agentTool != null ? agentTool.getEntry() : null) == null) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        pairArr[1] = TuplesKt.to("examples", CollectionsKt.joinToString$default(CollectionsKt.take((List) destination$iv$iv, 4), null, null, null, 0, null, null, 63, null));
        return ToolExecution.with$default(result, new JsonObject(MapsKt.plus(content, TuplesKt.to(MORE_TOOLS, JsonElementKt.JsonPrimitive(feedback.format("group_opened", pairArr))))), null, null, null, null, null, null, null, null, 0L, 1022, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object dispatchTool(AgentTool tool, Part.ToolCall call, Integer step, SubActions sub, Continuation<? super ToolExecution> continuation) throws Throwable {
        C12731 c12731;
        ToolDispatcher toolDispatcher;
        Ref.BooleanRef ok;
        Object objRun;
        ToolDispatcher toolDispatcher2;
        Throwable th;
        if (continuation instanceof C12731) {
            c12731 = (C12731) continuation;
            if ((c12731.label & Integer.MIN_VALUE) != 0) {
                c12731.label -= Integer.MIN_VALUE;
            } else {
                c12731 = new C12731(continuation);
            }
        } else {
            c12731 = new C12731(continuation);
        }
        C12731 c12732 = c12731;
        Object $result = c12732.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12732.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                toolDispatcher = this;
                try {
                    JsonObject el = StringsKt.isBlank(call.getArgsJson()) ? new JsonObject(MapsKt.emptyMap()) : Json.INSTANCE.parseToJsonElement(call.getArgsJson());
                    ToolDef toolDefDef = tool.def(toolDispatcher.ctx);
                    JsonObject jsonObject = el instanceof JsonObject ? (JsonObject) el : null;
                    if (jsonObject != null) {
                        Args args = new Args(toolDefDef, jsonObject);
                        ToolExecution it = toolDispatcher.shots.idAsSnapshot(args.getO());
                        if (it != null) {
                            return it;
                        }
                        ToolExecution it2 = toolDispatcher.misaimed(call.getName(), args.getO());
                        if (it2 != null) {
                            return it2;
                        }
                        toolDispatcher.aim(call.getName(), args.getO());
                        ok = new Ref.BooleanRef();
                        try {
                            c12732.L$0 = toolDispatcher;
                            c12732.L$1 = ok;
                            c12732.label = 1;
                            objRun = toolDispatcher.run(tool, args, call, step, sub, c12732);
                            if (objRun == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ok.element = Intrinsics.areEqual(((ToolExecution) objRun).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
                            toolDispatcher.release(ok.element);
                            return objRun;
                        } catch (Throwable th2) {
                            th = th2;
                            toolDispatcher2 = toolDispatcher;
                            toolDispatcher2.release(ok.element);
                            throw th;
                        }
                    }
                    throw new ArgError("arguments", "must be a JSON object");
                } catch (ArgError e) {
                    return ToolResultsKt.invalid(e);
                } catch (SerializationException e2) {
                    return ToolResultsKt.invalid(new ArgError("arguments", "not valid JSON"));
                }
            case 1:
                ok = (Ref.BooleanRef) c12732.L$1;
                toolDispatcher2 = (ToolDispatcher) c12732.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    toolDispatcher = toolDispatcher2;
                    objRun = $result;
                    ok.element = Intrinsics.areEqual(((ToolExecution) objRun).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
                    toolDispatcher.release(ok.element);
                    return objRun;
                } catch (Throwable th3) {
                    th = th3;
                    toolDispatcher2.release(ok.element);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object run(AgentTool tool, Args args, Part.ToolCall call, Integer step, SubActions sub, Continuation<? super ToolExecution> continuation) {
        C12761 c12761;
        int outerIdle;
        Object objAround;
        ToolDispatcher toolDispatcher;
        Args args2;
        AgentTool tool2;
        long outerWait;
        String p0;
        if (continuation instanceof C12761) {
            c12761 = (C12761) continuation;
            if ((c12761.label & Integer.MIN_VALUE) != 0) {
                c12761.label -= Integer.MIN_VALUE;
            } else {
                c12761 = new C12761(continuation);
            }
        } else {
            c12761 = new C12761(continuation);
        }
        Object $result = c12761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12761.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.executed++;
                this.ctx.setCurrentStep(step != null ? step.intValue() : this.executed);
                this.evidenceLog.setStep(this.ctx.getCurrentStep());
                this.ctx.setCallId(call.getId());
                this.ctx.setSub(sub);
                long outerWait2 = this.ctx.getPacedWaitMs();
                int outerIdle2 = this.ctx.getIdleScrolls();
                this.ctx.setPacedWaitMs(0L);
                this.ctx.setIdleScrolls(0);
                SurfaceLayer surfaceLayer = this.surfaces;
                JsonObject o = args.getO();
                boolean inlineScreen = getInlineScreen();
                ToolDispatcher$run$result$1 toolDispatcher$run$result$1 = new ToolDispatcher$run$result$1(this, tool, args, null);
                c12761.L$0 = this;
                c12761.L$1 = tool;
                c12761.L$2 = args;
                c12761.J$0 = outerWait2;
                c12761.I$0 = outerIdle2;
                c12761.label = 1;
                outerIdle = outerIdle2;
                objAround = surfaceLayer.around(tool, o, inlineScreen, toolDispatcher$run$result$1, c12761);
                if (objAround == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolDispatcher = this;
                args2 = args;
                tool2 = tool;
                outerWait = outerWait2;
                break;
                break;
            case 1:
                int outerIdle3 = c12761.I$0;
                outerWait = c12761.J$0;
                args2 = (Args) c12761.L$2;
                tool2 = (AgentTool) c12761.L$1;
                toolDispatcher = (ToolDispatcher) c12761.L$0;
                ResultKt.throwOnFailure($result);
                outerIdle = outerIdle3;
                objAround = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ToolExecution result = (ToolExecution) objAround;
        long waited = toolDispatcher.ctx.getPacedWaitMs();
        toolDispatcher.ctx.setPacedWaitMs(outerWait + waited);
        int idled = toolDispatcher.ctx.getIdleScrolls();
        toolDispatcher.ctx.setIdleScrolls(outerIdle + idled);
        boolean ok = Intrinsics.areEqual(result.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
        if (tool2.getLogged()) {
            toolDispatcher.evidenceLog.logAction(toolDispatcher.stepLabel(), tool2.getName(), tool2.logTarget(args2.getO(), result, toolDispatcher.ctx), tool2.logTyped(args2.getO(), result), result, tool2.getWideTarget());
        }
        List<Observation> listRemember = toolDispatcher.remember(CollectionsKt.plus((Collection) result.getObservations(), (Iterable) tool2.observations(args2.getO(), result, toolDispatcher.evidenceLog)), tool2.getCapability());
        if (tool2.getVerb() == Verb.TypeText && ok && Intrinsics.areEqual(result.getContent().get("secret"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false))) && (p0 = EvidenceLogKt.argStr(args2.getO(), "text")) != null) {
            toolDispatcher.evidenceLog.noteTyped(p0);
        }
        JsonObject record = idled > 0 ? new JsonObject(MapsKt.plus(result.getRecord(), TuplesKt.to("idleScrolls", JsonElementKt.JsonPrimitive(Boxing.boxInt(idled))))) : result.getRecord();
        return ToolExecution.with$default(result, null, null, null, null, record, null, null, listRemember, CallJsonKt.placeAfter(tool2.getVerb(), result.getContent()), waited, 111, null);
    }

    private final List<Observation> remember(List<Observation> observations, String capability) {
        List<Observation> $this$mapNotNull$iv = observations;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Observation o = (Observation) element$iv$iv$iv;
            Observation it = this.evidenceLog.observe(o.getSource() != null ? o : o.copy((4091 & 1) != 0 ? o.kind : null, (4091 & 2) != 0 ? o.text : null, (4091 & 4) != 0 ? o.source : capability == null ? ObservationKt.CORE_SOURCE : capability, (4091 & 8) != 0 ? o.place : null, (4091 & 16) != 0 ? o.title : null, (4091 & 32) != 0 ? o.media : null, (4091 & 64) != 0 ? o.trust : null, (4091 & 128) != 0 ? o.authored : null, (4091 & 256) != 0 ? o.inputs : null, (4091 & 512) != 0 ? o.step : 0, (4091 & 1024) != 0 ? o.atMs : 0L, (4091 & 2048) != 0 ? o.id : 0));
            if (it != null) {
                Function1<? super Observation, Unit> function1 = this.observer;
                if (function1 != null) {
                    function1.invoke(it);
                }
            } else {
                it = null;
            }
            if (it != null) {
                destination$iv$iv.add(it);
            }
        }
        return (List) destination$iv$iv;
    }

    public final Function1<Observation, Unit> getObserver() {
        return this.observer;
    }

    public final void setObserver(Function1<? super Observation, Unit> function1) {
        this.observer = function1;
    }

    private final ToolExecution unknown(String name, JsonObject args) {
        String str;
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", "unknown_tool");
        JsonElementBuildersKt.put(builder$iv, "tool", name);
        Iterable $this$filter$iv = this.legacy.replacements(name, args);
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            String it2 = (String) element$iv$iv;
            int $i$f$buildJsonObject2 = $i$f$buildJsonObject;
            if (this.registry.get(it2) != null) {
                destination$iv$iv.add(element$iv$iv);
            }
            $i$f$buildJsonObject = $i$f$buildJsonObject2;
        }
        List now = (List) destination$iv$iv;
        String instead = this.legacy.retiredAs(name);
        if (instead != null) {
            str = Feedback.INSTANCE.format("unknown_tool_retired", TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, name), TuplesKt.to("instead", instead));
        } else {
            str = !now.isEmpty() ? Feedback.INSTANCE.format("unknown_tool_renamed", TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, name), TuplesKt.to("tools", CollectionsKt.joinToString$default(now, " or ", null, null, 0, null, null, 62, null))) : Feedback.INSTANCE.format("unknown_tool", TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, name), TuplesKt.to("tools", CollectionsKt.joinToString$default(this.registry.listedNames(), null, null, null, 0, null, null, 63, null)));
        }
        JsonElementBuildersKt.put(builder$iv, "message", str);
        JsonElementBuildersKt.put(builder$iv, "recoverable", (Boolean) true);
        return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }

    public final int ledgerMark() {
        return this.evidenceLog.getLedger().getSeq();
    }

    public final boolean readSince(int mark) {
        return this.evidenceLog.getLedger().readSince(mark);
    }

    public final AgentTool declared$core(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.registry.declared(name);
    }

    public final Risk declaredRisk(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AgentTool agentToolDeclared = this.registry.declared(name);
        if (agentToolDeclared != null) {
            return agentToolDeclared.getRisk();
        }
        return null;
    }

    public static /* synthetic */ com.mibot.core.action.Risk approvalRisk$default(ToolDispatcher toolDispatcher, String str, JsonObject jsonObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        return toolDispatcher.approvalRisk(str, jsonObject);
    }

    public final com.mibot.core.action.Risk approvalRisk(String name, JsonObject args) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        AgentTool agentToolDeclared = this.registry.declared(name);
        if (agentToolDeclared != null) {
            return agentToolDeclared.approvalRisk(args);
        }
        return null;
    }

    public final void noteUserScreen(UserScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        if (!screen.getBlocked() && !screen.getLines().isEmpty()) {
            EvidenceLog evidenceLog = this.evidenceLog;
            ObsKind obsKind = ObsKind.Read;
            String strJoinToString$default = CollectionsKt.joinToString$default(screen.getLines(), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.tool.ToolDispatcher$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ToolDispatcher.noteUserScreen$lambda$40((ScreenLine) obj);
                }
            }, 30, null);
            String p0 = screen.getPackageName();
            evidenceLog.observe(new Observation(obsKind, strJoinToString$default, ObservationKt.CORE_SOURCE, p0 != null ? Place.INSTANCE.app(p0) : null, null, null, Trust.Untrusted, null, null, 0, 0L, 0, 4016, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence noteUserScreen$lambda$40(ScreenLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public final void noteUserAnswer(String prompt, String answer) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(answer, "answer");
        this.evidenceLog.observe(new Observation(ObsKind.UserSaid, "问用户「" + StringsKt.take(prompt, 200) + "」,用户答:" + answer, ObservationKt.CORE_SOURCE, null, null, null, null, null, null, 0, 0L, 0, 4088, null));
        Iterable $this$forEach$iv = this.capabilities;
        for (Object element$iv : $this$forEach$iv) {
            Capability it = (Capability) element$iv;
            it.onUserAnswered(this.ctx);
        }
    }

    public static /* synthetic */ Object evidence$default(ToolDispatcher toolDispatcher, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return toolDispatcher.evidence(z, z2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object evidence(boolean withImage, boolean fresh, Continuation<? super Evidence> continuation) {
        C12741 c12741;
        ToolDispatcher toolDispatcher;
        EvidenceLog e;
        Look look;
        Object element$iv;
        Capability capability;
        boolean z;
        Object objFreshLook;
        EvidenceLog e2;
        Capability it;
        Look look2;
        List<Observation> listEmptyList;
        byte[] image;
        boolean z2;
        if (continuation instanceof C12741) {
            c12741 = (C12741) continuation;
            if ((c12741.label & Integer.MIN_VALUE) != 0) {
                c12741.label -= Integer.MIN_VALUE;
            } else {
                c12741 = new C12741(continuation);
            }
        } else {
            c12741 = new C12741(continuation);
        }
        Object $result = c12741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12741.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                toolDispatcher = this;
                e = toolDispatcher.evidenceLog;
                if (fresh) {
                    Iterable $this$firstOrNull$iv = toolDispatcher.capabilities;
                    Iterator it2 = $this$firstOrNull$iv.iterator();
                    do {
                        if (it2.hasNext()) {
                            element$iv = it2.next();
                            it = (Capability) element$iv;
                        } else {
                            element$iv = null;
                        }
                        capability = (Capability) element$iv;
                        if (capability != null) {
                            ToolContext toolContext = toolDispatcher.ctx;
                            if (withImage) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c12741.L$0 = toolDispatcher;
                            c12741.L$1 = e;
                            c12741.label = 1;
                            objFreshLook = capability.freshLook(toolContext, z, c12741);
                            if (objFreshLook == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            e2 = e;
                            look = (Look) objFreshLook;
                            e = e2;
                        } else {
                            look = null;
                        }
                    } while (!Intrinsics.areEqual(it.getId(), toolDispatcher.getSurface()));
                    capability = (Capability) element$iv;
                    if (capability != null) {
                        ToolContext toolContext2 = toolDispatcher.ctx;
                        if (withImage) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c12741.L$0 = toolDispatcher;
                        c12741.L$1 = e;
                        c12741.label = 1;
                        objFreshLook = capability.freshLook(toolContext2, z, c12741);
                        if (objFreshLook == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        e2 = e;
                        look = (Look) objFreshLook;
                        e = e2;
                    } else {
                        look = null;
                    }
                } else {
                    look = null;
                }
                look2 = look;
                if (look2 != null) {
                    listEmptyList = look2.getObservations();
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<Observation> list = listEmptyList;
                if (look2 != null) {
                    image = look2.getImage();
                } else {
                    image = null;
                }
                EvidenceLedger evidenceLedgerCopy = e.getLedger().copy();
                List list2 = CollectionsKt.toList(e.getActionLog());
                if (look2 == null && look2.getProtected()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return new Evidence(list, image, evidenceLedgerCopy, list2, z2, toolDispatcher.ctx.getAppOpened(), CollectionsKt.toList(e.getTakeovers()), CollectionsKt.toList(e.getUserFacts()), 0L, null, 768, null);
            case 1:
                e2 = (EvidenceLog) c12741.L$1;
                toolDispatcher = (ToolDispatcher) c12741.L$0;
                ResultKt.throwOnFailure($result);
                objFreshLook = $result;
                look = (Look) objFreshLook;
                e = e2;
                look2 = look;
                if (look2 != null) {
                    listEmptyList = look2.getObservations();
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<Observation> list3 = listEmptyList;
                if (look2 != null) {
                    image = look2.getImage();
                } else {
                    image = null;
                }
                EvidenceLedger evidenceLedgerCopy2 = e.getLedger().copy();
                List list4 = CollectionsKt.toList(e.getActionLog());
                if (look2 == null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new Evidence(list3, image, evidenceLedgerCopy2, list4, z2, toolDispatcher.ctx.getAppOpened(), CollectionsKt.toList(e.getTakeovers()), CollectionsKt.toList(e.getUserFacts()), 0L, null, 768, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final boolean getCaptureTargets() {
        return this.surfaces.getCaptureTargets();
    }

    public final void setCaptureTargets(boolean v) {
        this.surfaces.setCaptureTargets(v);
    }

    public final JsonObject portRecord(String tool, JsonObject args) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        return this.surfaces.portRecord(this.registry.declared(tool), args);
    }

    public final Object settle(long timeoutMs, Continuation<? super Unit> continuation) {
        Object obj = this.surfaces.settle(timeoutMs, continuation);
        return obj == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? obj : Unit.INSTANCE;
    }

    public final Object visibleText(Continuation<? super List<String>> continuation) {
        return this.surfaces.visibleText(continuation);
    }

    public final Object waitUntil(Until until, Function0<Long> function0, Function0<Boolean> function1, Continuation<? super UntilOutcome> continuation) {
        return this.surfaces.waitUntil(until, function0, function1, continuation);
    }

    public final void outwardStart(String site) {
        Object element$iv;
        Capability it;
        Intrinsics.checkNotNullParameter(site, "site");
        Iterable $this$firstOrNull$iv = this.capabilities;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (Capability) element$iv;
            }
        } while (!Intrinsics.areEqual(it.getId(), getSurface()));
        Capability capability = (Capability) element$iv;
        if (capability != null) {
            capability.onOutwardStart(this.ctx, site);
        }
    }

    public final void outwardEnd(String site, boolean done) {
        Object element$iv;
        Capability it;
        Intrinsics.checkNotNullParameter(site, "site");
        Iterable $this$firstOrNull$iv = this.capabilities;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (Capability) element$iv;
            }
        } while (!Intrinsics.areEqual(it.getId(), getSurface()));
        Capability capability = (Capability) element$iv;
        if (capability != null) {
            capability.onOutwardEnd(this.ctx, site, done);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object beforeWrite$core(String tool, boolean outward, Continuation<? super Paced> continuation) {
        ToolDispatcher$beforeWrite$1 toolDispatcher$beforeWrite$1;
        Object element$iv;
        Capability capability;
        boolean z;
        Object objBeforeWrite;
        Capability it;
        Paced paced;
        if (continuation instanceof ToolDispatcher$beforeWrite$1) {
            toolDispatcher$beforeWrite$1 = (ToolDispatcher$beforeWrite$1) continuation;
            if ((toolDispatcher$beforeWrite$1.label & Integer.MIN_VALUE) != 0) {
                toolDispatcher$beforeWrite$1.label -= Integer.MIN_VALUE;
            } else {
                toolDispatcher$beforeWrite$1 = new ToolDispatcher$beforeWrite$1(this, continuation);
            }
        } else {
            toolDispatcher$beforeWrite$1 = new ToolDispatcher$beforeWrite$1(this, continuation);
        }
        Object $result = toolDispatcher$beforeWrite$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (toolDispatcher$beforeWrite$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Iterable $this$firstOrNull$iv = this.capabilities;
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (it2.hasNext()) {
                        element$iv = it2.next();
                        it = (Capability) element$iv;
                    } else {
                        element$iv = null;
                    }
                    capability = (Capability) element$iv;
                    if (capability != null) {
                        ToolContext toolContext = this.ctx;
                        Verb verb = verb(tool);
                        if (outward) {
                            z = true;
                        } else {
                            z = false;
                        }
                        toolDispatcher$beforeWrite$1.label = 1;
                        objBeforeWrite = capability.beforeWrite(toolContext, verb, z, toolDispatcher$beforeWrite$1);
                        if (objBeforeWrite == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        paced = (Paced) objBeforeWrite;
                        if (paced != null) {
                            return paced;
                        }
                    }
                    return Paced.INSTANCE.getNONE();
                } while (!Intrinsics.areEqual(it.getId(), getSurface()));
                capability = (Capability) element$iv;
                if (capability != null) {
                    ToolContext toolContext2 = this.ctx;
                    Verb verb2 = verb(tool);
                    if (outward) {
                        z = true;
                    } else {
                        z = false;
                    }
                    toolDispatcher$beforeWrite$1.label = 1;
                    objBeforeWrite = capability.beforeWrite(toolContext2, verb2, z, toolDispatcher$beforeWrite$1);
                    if (objBeforeWrite == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    paced = (Paced) objBeforeWrite;
                    if (paced != null) {
                        return paced;
                    }
                }
                return Paced.INSTANCE.getNONE();
            case 1:
                ResultKt.throwOnFailure($result);
                objBeforeWrite = $result;
                paced = (Paced) objBeforeWrite;
                if (paced != null) {
                    return paced;
                }
                return Paced.INSTANCE.getNONE();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void afterWrite$core(String tool, JsonObject result) {
        Object element$iv;
        Capability it;
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(result, "result");
        Iterable $this$firstOrNull$iv = this.capabilities;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (Capability) element$iv;
            }
        } while (!Intrinsics.areEqual(it.getId(), getSurface()));
        Capability capability = (Capability) element$iv;
        if (capability != null) {
            capability.afterWrite(this.ctx, verb(tool), result);
        }
    }

    public final void noteTakeover(String reason, HandBack back) {
        String effect;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(back, "back");
        switch (WhenMappings.$EnumSwitchMapping$0[back.getOutcome().ordinal()]) {
            case 1:
                effect = back.getUserFinished() ? "用户说已自己办完(未核实)" : "用户已交回(未核实)";
                break;
            case 2:
                effect = "接管被跳过";
                break;
            case 3:
                effect = "接管超时,无人处理";
                break;
            case 4:
                effect = "任务被取消";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.evidenceLog.noteTakeover(stepLabel() + StringUtils.SPACE + ToolIndex.nameOf$default(this.ctx.getTools(), Verb.HandToUser, null, 2, null) + "(" + reason + ") " + effect);
        if (back.getOutcome() != HandBackOutcome.complete) {
            return;
        }
        Iterable $this$forEach$iv = this.capabilities;
        for (Object element$iv : $this$forEach$iv) {
            Capability it = (Capability) element$iv;
            it.onUserAnswered(this.ctx);
        }
    }

    private final String stepLabel() {
        if (this.ctx.getCurrentStep() <= 0) {
            return "回放";
        }
        return "第" + this.ctx.getCurrentStep() + "步";
    }

    public final Part.Image modelImage(byte[] img, Integer screenshotId) {
        Intrinsics.checkNotNullParameter(img, "img");
        return ModelImage.INSTANCE.part(img, getImageOps(), screenshotId);
    }

    public final Object imageNow(Continuation<? super Pair<byte[], Integer>> continuation) {
        return this.surfaces.imageNow(continuation);
    }

    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/tool/ToolDispatcher$Glance;", "", "content", "Lkotlinx/serialization/json/JsonObject;", Verifier.IMAGE, "", "imageId", "", "observations", "", "Lcom/mibot/core/observation/Observation;", "<init>", "(Lkotlinx/serialization/json/JsonObject;[BILjava/util/List;)V", "getContent", "()Lkotlinx/serialization/json/JsonObject;", "getImage", "()[B", "getImageId", "()I", "getObservations", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Glance {
        private final JsonObject content;
        private final byte[] image;
        private final int imageId;
        private final List<Observation> observations;

        public Glance(JsonObject content, byte[] image, int imageId, List<Observation> observations) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(observations, "observations");
            this.content = content;
            this.image = image;
            this.imageId = imageId;
            this.observations = observations;
        }

        public /* synthetic */ Glance(JsonObject jsonObject, byte[] bArr, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(jsonObject, bArr, i, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final JsonObject getContent() {
            return this.content;
        }

        public final byte[] getImage() {
            return this.image;
        }

        public final int getImageId() {
            return this.imageId;
        }

        public final List<Observation> getObservations() {
            return this.observations;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object lookNow(Continuation<? super Glance> continuation) {
        C12751 c12751;
        Object objViewNow;
        ToolDispatcher toolDispatcher;
        if (continuation instanceof C12751) {
            c12751 = (C12751) continuation;
            if ((c12751.label & Integer.MIN_VALUE) != 0) {
                c12751.label -= Integer.MIN_VALUE;
            } else {
                c12751 = new C12751(continuation);
            }
        } else {
            c12751 = new C12751(continuation);
        }
        Object $result = c12751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12751.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                SurfaceLayer surfaceLayer = this.surfaces;
                c12751.L$0 = this;
                c12751.label = 1;
                objViewNow = surfaceLayer.viewNow(c12751);
                if (objViewNow == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolDispatcher = this;
                break;
            case 1:
                toolDispatcher = (ToolDispatcher) c12751.L$0;
                ResultKt.throwOnFailure($result);
                objViewNow = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Glance v = (Glance) objViewNow;
        if (v != null) {
            return new Glance(v.getContent(), v.getImage(), v.getImageId(), toolDispatcher.remember(v.getObservations(), toolDispatcher.getSurface()));
        }
        return null;
    }

    public final boolean linkAllowed(String action, String uri, String pkg) {
        return LinkPolicy.INSTANCE.check(action, uri, pkg) == null && (action != null || CollectionsKt.contains(this.ctx.getAllowedLinks(), TuplesKt.to(uri, pkg)));
    }

    public final void allowLinks(List<Link> links) {
        Intrinsics.checkNotNullParameter(links, "links");
        List<Link> $this$forEach$iv = links;
        for (Object element$iv : $this$forEach$iv) {
            Link it = (Link) element$iv;
            this.ctx.getAllowedLinks().add(TuplesKt.to(it.getUri(), it.getPackageName()));
        }
    }

    public final List<Change> getSavedChanges() {
        return this.ctx.getSavedChanges();
    }

    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/tool/ToolDispatcher$Companion;", "", "<init>", "()V", "MORE_TOOLS", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final boolean keepsRecallImages$core() {
        Iterable $this$any$iv = this.shots.getRecalls();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            Recall it = (Recall) element$iv;
            if (it.getPng() != null) {
                return true;
            }
        }
        return false;
    }
}
