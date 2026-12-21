package com.mibot.core.agent;

import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.model.Part;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolGroups;
import com.mibot.core.userscreen.UserScreen;
import com.mibot.core.userscreen.UserScreenMessage;
import com.mibot.core.userscreen.UserScreenPrompt;
import com.mibot.core.userscreen.UserScreenSource;
import com.mibot.core.verify.Verifier;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: UserScreenTurns.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001'BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0086@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0019J\u0018\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010\u0019J&\u0010\"\u001a\u0004\u0018\u0001H#\"\u0004\b\u0000\u0010#2\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H#0%H\u0082\b¢\u0006\u0002\u0010&R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0013j\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/mibot/core/agent/UserScreenTurns;", "", "source", "Lcom/mibot/core/userscreen/UserScreenSource;", "zone", "Ljava/time/ZoneId;", "seesImages", "", "canAskVision", Verifier.IMAGE, "Lkotlin/Function1;", "", "Lcom/mibot/core/model/Part$Image;", "seen", "Lcom/mibot/core/userscreen/UserScreen;", "", "<init>", "(Lcom/mibot/core/userscreen/UserScreenSource;Ljava/time/ZoneId;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "cache", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "render", "Lcom/mibot/core/agent/UserScreenTurns$Rendered;", "raw", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collapse", "", "Lcom/mibot/core/agent/Turn;", "turns", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "asText", "load", "id", "read", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Rendered", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserScreenTurns {
    private final HashMap<String, UserScreen> cache;
    private final boolean canAskVision;
    private final Function1<byte[], Part.Image> image;
    private final Function1<UserScreen, Unit> seen;
    private final boolean seesImages;
    private final UserScreenSource source;
    private final ZoneId zone;

    /* JADX INFO: renamed from: com.mibot.core.agent.UserScreenTurns$asText$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserScreenTurns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.UserScreenTurns", f = "UserScreenTurns.kt", i = {0}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "asText", n = {"raw"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserScreenTurns.this.asText(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.UserScreenTurns$collapse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserScreenTurns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.UserScreenTurns", f = "UserScreenTurns.kt", i = {0, 0}, l = {54}, m = "collapse", n = {"this", "turns"}, s = {"L$0", "L$1"})
    static final class C11471 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11471(Continuation<? super C11471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserScreenTurns.this.collapse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.UserScreenTurns$load$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserScreenTurns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.UserScreenTurns", f = "UserScreenTurns.kt", i = {0, 0}, l = {65}, m = "load", n = {"id", "$this$getOrPut$iv"}, s = {"L$0", "L$1"})
    static final class C11481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11481(Continuation<? super C11481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserScreenTurns.this.load(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.UserScreenTurns$render$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserScreenTurns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.UserScreenTurns", f = "UserScreenTurns.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_7, MotionEventCompat.AXIS_GENERIC_12}, m = "render", n = {"this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "destination$iv$iv", "this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, ToolGroups.SCREENS, "said", "destination$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C11491 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C11491(Continuation<? super C11491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserScreenTurns.this.render(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserScreenTurns(UserScreenSource source, ZoneId zone, boolean seesImages, boolean canAskVision, Function1<? super byte[], Part.Image> image, Function1<? super UserScreen, Unit> seen) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(seen, "seen");
        this.source = source;
        this.zone = zone;
        this.seesImages = seesImages;
        this.canAskVision = canAskVision;
        this.image = image;
        this.seen = seen;
        this.cache = new HashMap<>();
    }

    public /* synthetic */ UserScreenTurns(UserScreenSource userScreenSource, ZoneId zoneId, boolean z, boolean z2, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Function1 function3;
        if ((i & 32) == 0) {
            function3 = function2;
        } else {
            function3 = new Function1() { // from class: com.mibot.core.agent.UserScreenTurns$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UserScreenTurns._init_$lambda$0((UserScreen) obj);
                }
            };
        }
        this(userScreenSource, zoneId, z, z2, function1, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(UserScreen it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: UserScreenTurns.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/agent/UserScreenTurns$Rendered;", "", "said", "", "images", "", "Lcom/mibot/core/model/Part;", "details", "Lkotlin/Pair;", "words", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getSaid", "()Ljava/lang/String;", "getImages", "()Ljava/util/List;", "getDetails", "getWords", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Rendered {
        private final List<Pair<String, String>> details;
        private final List<Part> images;
        private final String said;
        private final String words;

        /* JADX WARN: Multi-variable type inference failed */
        public Rendered(String said, List<? extends Part> images, List<Pair<String, String>> details, String words) {
            Intrinsics.checkNotNullParameter(said, "said");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(details, "details");
            Intrinsics.checkNotNullParameter(words, "words");
            this.said = said;
            this.images = images;
            this.details = details;
            this.words = words;
        }

        public final List<Pair<String, String>> getDetails() {
            return this.details;
        }

        public final List<Part> getImages() {
            return this.images;
        }

        public final String getSaid() {
            return this.said;
        }

        public final String getWords() {
            return this.words;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ed -> B:31:0x00fa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0235 -> B:121:0x0240). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x025a -> B:83:0x0274). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x026b -> B:83:0x0274). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object render(java.lang.String r30, kotlin.coroutines.Continuation<? super com.mibot.core.agent.UserScreenTurns.Rendered> r31) {
        /*
            Method dump skipped, instruction units count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.agent.UserScreenTurns.render(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object collapse(List<Turn> list, Continuation<? super List<Turn>> continuation) {
        C11471 c11471;
        boolean z;
        boolean z2;
        boolean z3;
        UserScreenTurns userScreenTurns;
        Iterator it;
        Iterable iterable;
        Continuation<? super List<Turn>> continuation2 = continuation;
        if (continuation2 instanceof C11471) {
            c11471 = (C11471) continuation2;
            if ((c11471.label & Integer.MIN_VALUE) != 0) {
                c11471.label -= Integer.MIN_VALUE;
            } else {
                c11471 = new C11471(continuation2);
            }
        } else {
            c11471 = new C11471(continuation2);
        }
        Object $result = c11471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11471.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                List<Turn> $this$none$iv = list;
                if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
                    z = true;
                } else {
                    Iterator it2 = $this$none$iv.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object element$iv = it2.next();
                            Turn t = (Turn) element$iv;
                            if (UserScreenMessage.INSTANCE.has(t.getUserText())) {
                                z2 = true;
                            } else {
                                Iterable $this$any$iv = t.getSteers();
                                UserScreenMessage userScreenMessage = UserScreenMessage.INSTANCE;
                                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                    z3 = false;
                                } else {
                                    Iterator it3 = $this$any$iv.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            Object element$iv2 = it3.next();
                                            String p0 = (String) element$iv2;
                                            if (userScreenMessage.has(p0)) {
                                                z3 = true;
                                            }
                                        } else {
                                            z3 = false;
                                        }
                                    }
                                }
                                if (z3) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            if (z2) {
                                z = false;
                            }
                        } else {
                            z = true;
                        }
                    }
                }
                if (z) {
                    return list;
                }
                List<Turn> $this$flatMapTo$iv$iv = list;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
                    Turn it4 = (Turn) element$iv$iv;
                    Iterable list$iv$iv = CollectionsKt.plus((Collection) CollectionsKt.listOf(it4.getUserText()), (Iterable) it4.getSteers());
                    CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
                }
                Iterable $this$flatMapTo$iv$iv2 = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$flatMapTo$iv$iv2) {
                    Iterable list$iv$iv2 = UserScreenMessage.INSTANCE.parse((String) element$iv$iv2).getScreens();
                    CollectionsKt.addAll(destination$iv$iv2, list$iv$iv2);
                }
                Iterable $this$forEach$iv = CollectionsKt.distinct((List) destination$iv$iv2);
                userScreenTurns = this;
                it = $this$forEach$iv.iterator();
                iterable = list;
                break;
                break;
            case 1:
                it = (Iterator) c11471.L$2;
                iterable = (List) c11471.L$1;
                userScreenTurns = (UserScreenTurns) c11471.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            Object element$iv3 = it.next();
            String it5 = (String) element$iv3;
            c11471.L$0 = userScreenTurns;
            c11471.L$1 = iterable;
            c11471.L$2 = it;
            c11471.label = 1;
            if (userScreenTurns.load(it5, c11471) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Iterable $this$map$iv = iterable;
        int i = 10;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Turn t2 = (Turn) item$iv$iv;
            String strCollapse$one = collapse$one(userScreenTurns, t2.getUserText());
            Iterable $this$map$iv2 = t2.getSteers();
            Continuation<? super List<Turn>> continuation3 = continuation2;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, i));
            for (Object item$iv$iv2 : $this$map$iv2) {
                String p1 = (String) item$iv$iv2;
                destination$iv$iv4.add(collapse$one(userScreenTurns, p1));
            }
            destination$iv$iv3.add(t2.copy((523262 & 1) != 0 ? t2.userText : strCollapse$one, (523262 & 2) != 0 ? t2.outcome : null, (523262 & 4) != 0 ? t2.status : null, (523262 & 8) != 0 ? t2.note : null, (523262 & 16) != 0 ? t2.runId : null, (523262 & 32) != 0 ? t2.memoryNotes : null, (523262 & 64) != 0 ? t2.usedMemory : null, (523262 & 128) != 0 ? t2.skillNotes : null, (523262 & 256) != 0 ? t2.unconfirmed : null, (523262 & 512) != 0 ? t2.result : null, (523262 & 1024) != 0 ? t2.steers : (List) destination$iv$iv4, (523262 & 2048) != 0 ? t2.interruptedReplies : null, (523262 & 4096) != 0 ? t2.finishedReplies : null, (523262 & 8192) != 0 ? t2.groups : null, (523262 & 16384) != 0 ? t2.keptPage : null, (523262 & 32768) != 0 ? t2.keptPageClosed : null, (523262 & 65536) != 0 ? t2.atMs : null, (523262 & 131072) != 0 ? t2.verified : null, (523262 & 262144) != 0 ? t2.remoteTaskId : null));
            continuation2 = continuation3;
            i = 10;
        }
        return (List) destination$iv$iv3;
    }

    private static final String collapse$one(final UserScreenTurns this$0, String text) {
        return UserScreenPrompt.INSTANCE.collapse(text, new Function1() { // from class: com.mibot.core.agent.UserScreenTurns$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserScreenTurns.collapse$one$lambda$12(this.f$0, (String) obj);
            }
        }, this$0.zone);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserScreen collapse$one$lambda$12(UserScreenTurns this$0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.cache.get(it);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object asText(String raw, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objRender;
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
                anonymousClass1.L$0 = raw;
                anonymousClass1.label = 1;
                objRender = render(raw, anonymousClass1);
                if (objRender == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                raw = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objRender = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Rendered r = (Rendered) objRender;
        if (r == null) {
            return raw;
        }
        List listListOf = CollectionsKt.listOf(r.getSaid());
        Iterable $this$map$iv = r.getDetails();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it = (Pair) item$iv$iv;
            destination$iv$iv.add((String) it.getSecond());
        }
        return CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) listListOf, destination$iv$iv), "\n\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object load(String str, Continuation<? super UserScreen> continuation) {
        C11481 c11481;
        String id;
        HashMap<String, UserScreen> $this$getOrPut$iv;
        int $i$f$read;
        int i;
        int $i$f$read2;
        Object objScreen;
        if (continuation instanceof C11481) {
            c11481 = (C11481) continuation;
            if ((c11481.label & Integer.MIN_VALUE) != 0) {
                c11481.label -= Integer.MIN_VALUE;
            } else {
                c11481 = new C11481(continuation);
            }
        } else {
            c11481 = new C11481(continuation);
        }
        Object $result = c11481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        UserScreen userScreen = null;
        switch (c11481.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                id = str;
                $this$getOrPut$iv = this.cache;
                Object value$iv = $this$getOrPut$iv.get(id);
                if (value$iv != null) {
                    return value$iv;
                }
                $i$f$read = 0;
                try {
                    UserScreenSource userScreenSource = this.source;
                    if (userScreenSource != null) {
                        c11481.L$0 = id;
                        c11481.L$1 = $this$getOrPut$iv;
                        c11481.label = 1;
                        objScreen = userScreenSource.screen(id, c11481);
                        if (objScreen == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i = 0;
                        try {
                            userScreen = (UserScreen) objScreen;
                        } catch (CancellationException e$iv) {
                            throw e$iv;
                        } catch (Exception e) {
                            $i$f$read2 = $i$f$read;
                        }
                    }
                } catch (CancellationException e$iv2) {
                    throw e$iv2;
                } catch (Exception e2) {
                    i = 0;
                    $i$f$read2 = 0;
                    UserScreen userScreen2 = userScreen;
                    $this$getOrPut$iv.put(id, userScreen2);
                    return userScreen2;
                }
                UserScreen userScreen3 = userScreen;
                $this$getOrPut$iv.put(id, userScreen3);
                return userScreen3;
            case 1:
                i = 0;
                $i$f$read2 = 0;
                $this$getOrPut$iv = (Map) c11481.L$1;
                id = (String) c11481.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    $i$f$read = 0;
                    objScreen = $result;
                    userScreen = (UserScreen) objScreen;
                } catch (CancellationException e$iv3) {
                    throw e$iv3;
                } catch (Exception e3) {
                    UserScreen userScreen4 = userScreen;
                    $this$getOrPut$iv.put(id, userScreen4);
                    return userScreen4;
                }
                UserScreen userScreen5 = userScreen;
                $this$getOrPut$iv.put(id, userScreen5);
                return userScreen5;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final <T> T read(Function0<? extends T> block) {
        try {
            return block.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return null;
        }
    }
}
