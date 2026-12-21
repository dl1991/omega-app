package com.openminis.app.data.repository;

import com.openminis.app.data.db.WebAppShortcutDao;
import com.openminis.app.data.db.WebAppShortcutEntity;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebAppShortcutRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JL\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015H\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/data/repository/WebAppShortcutRepository;", "", "dao", "Lcom/openminis/app/data/db/WebAppShortcutDao;", "<init>", "(Lcom/openminis/app/data/db/WebAppShortcutDao;)V", "create", "Lcom/openminis/app/data/db/WebAppShortcutEntity;", "htmlPath", "", "pathScope", "scopeContext", ChatSearchUnits.TITLE, "iconRef", "iconCachePath", "sourceSessionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "", "update", "entity", "(Lcom/openminis/app/data/db/WebAppShortcutEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebAppShortcutRepository {
    public static final String SCOPE_MOUNT = "mount";
    public static final String SCOPE_SESSION_ATTACHMENT = "session_attachment";
    public static final String SCOPE_SHARED = "shared";
    private final WebAppShortcutDao dao;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.data.repository.WebAppShortcutRepository$create$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebAppShortcutRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.WebAppShortcutRepository", f = "WebAppShortcutRepository.kt", i = {0}, l = {35}, m = "create", n = {"entity"}, s = {"L$0"})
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
            return WebAppShortcutRepository.this.create(null, null, null, null, null, null, null, this);
        }
    }

    public WebAppShortcutRepository(WebAppShortcutDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.dao = dao;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object create(String str, String str2, String str3, String str4, String str5, String str6, String str7, Continuation<? super WebAppShortcutEntity> continuation) {
        AnonymousClass1 anonymousClass1;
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
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                WebAppShortcutEntity entity = new WebAppShortcutEntity(string, str, str2, str3, str4, str5, str6, System.currentTimeMillis(), str7);
                WebAppShortcutDao webAppShortcutDao = this.dao;
                anonymousClass1.L$0 = entity;
                anonymousClass1.label = 1;
                if (webAppShortcutDao.insert(entity, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return entity;
            case 1:
                WebAppShortcutEntity entity2 = (WebAppShortcutEntity) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                return entity2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object get(String id, Continuation<? super WebAppShortcutEntity> continuation) {
        return this.dao.getById(id, continuation);
    }

    public final Object list(Continuation<? super List<WebAppShortcutEntity>> continuation) {
        return this.dao.getAll(continuation);
    }

    public final Object delete(String id, Continuation<? super Unit> continuation) {
        Object objDeleteById = this.dao.deleteById(id, continuation);
        return objDeleteById == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteById : Unit.INSTANCE;
    }

    public final Object update(WebAppShortcutEntity entity, Continuation<? super Unit> continuation) {
        Object objUpdate = this.dao.update(entity, continuation);
        return objUpdate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdate : Unit.INSTANCE;
    }
}
