package com.mibot.core.mcp;

import com.mibot.core.action.ApprovalSettings;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.run.Attendance;
import com.mibot.core.run.MemoryRunStore;
import com.mibot.core.run.RunId;
import com.mibot.core.run.RunOrigin;
import com.mibot.core.run.RunProvenance;
import com.mibot.core.run.RunSpec;
import com.mibot.core.run.RunStore;
import com.mibot.core.tool.ToolDispatcher;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: McpServer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/mcp/McpServer;", "", "assemble", "Lkotlin/Function1;", "Lcom/mibot/core/run/RunSpec;", "Lcom/mibot/core/tool/ToolDispatcher;", "tasks", "Lcom/mibot/core/mcp/McpTaskHost;", "store", "Lcom/mibot/core/run/RunStore;", "approvals", "Lcom/mibot/core/action/ApprovalSettings;", "clock", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/mibot/core/mcp/McpTaskHost;Lcom/mibot/core/run/RunStore;Lcom/mibot/core/action/ApprovalSettings;Lkotlin/jvm/functions/Function0;)V", "openToolSession", "Lcom/mibot/core/mcp/McpToolSession;", "threadId", "", "attendance", "Lcom/mibot/core/run/Attendance;", "submitTask", "Lcom/mibot/core/mcp/McpTaskLink;", "goal", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpServer {
    private final ApprovalSettings approvals;
    private final Function1<RunSpec, ToolDispatcher> assemble;
    private final Function0<Long> clock;
    private final RunStore store;
    private final McpTaskHost tasks;

    /* JADX WARN: Multi-variable type inference failed */
    public McpServer(Function1<? super RunSpec, ToolDispatcher> assemble, McpTaskHost tasks, RunStore store, ApprovalSettings approvals, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(assemble, "assemble");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(approvals, "approvals");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.assemble = assemble;
        this.tasks = tasks;
        this.store = store;
        this.approvals = approvals;
        this.clock = clock;
    }

    public /* synthetic */ McpServer(Function1 function1, McpTaskHost mcpTaskHost, RunStore runStore, ApprovalSettings approvalSettings, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, mcpTaskHost, (i & 4) != 0 ? new MemoryRunStore() : runStore, (i & 8) != 0 ? ApprovalSettings.INSTANCE.getASK() : approvalSettings, (i & 16) != 0 ? AnonymousClass1.INSTANCE : function0);
    }

    /* JADX INFO: renamed from: com.mibot.core.mcp.McpServer$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpServer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public static /* synthetic */ McpToolSession openToolSession$default(McpServer mcpServer, String str, Attendance attendance, int i, Object obj) {
        if ((i & 2) != 0) {
            attendance = Attendance.Unattended;
        }
        return mcpServer.openToolSession(str, attendance);
    }

    public final McpToolSession openToolSession(String threadId, Attendance attendance) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(attendance, "attendance");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        RunSpec spec = new RunSpec(RunId.m8825constructorimpl(string), "MCP tool session", threadId, null, new RunProvenance(RunOrigin.Mcp, attendance), null, false, null, null, TarConstants.XSTAR_CTIME_OFFSET, null);
        return new McpToolSession(spec, this.assemble.invoke(spec), this.store, this.approvals, this.clock);
    }

    public static /* synthetic */ McpTaskLink submitTask$default(McpServer mcpServer, String str, String str2, Attendance attendance, int i, Object obj) {
        if ((i & 4) != 0) {
            attendance = Attendance.Unattended;
        }
        return mcpServer.submitTask(str, str2, attendance);
    }

    public final McpTaskLink submitTask(String goal, String threadId, Attendance attendance) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(attendance, "attendance");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        RunSpec spec = new RunSpec(RunId.m8825constructorimpl(string), goal, threadId, null, new RunProvenance(RunOrigin.Mcp, attendance), null, false, null, null, TarConstants.XSTAR_CTIME_OFFSET, null);
        return this.tasks.submit(spec);
    }
}
