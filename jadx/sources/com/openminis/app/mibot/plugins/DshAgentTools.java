package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.util.Log;
import com.omegabot.core.OmegaControl;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.vault.VaultBroker;
import com.openminis.app.mibot.vault.VaultConfirmBus;
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.tools.ToolExecutionResult;
import com.openminis.app.ui.DisplayBitmapLimits;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DshAgentTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005J8\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001dJ.\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\u0016\u0010%\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0005J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(H\u0002J\u001a\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010,H\u0002J.\u0010-\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u000200\u0018\u00010.2\u0006\u0010\u0018\u001a\u00020\u00192\b\u00101\u001a\u0004\u0018\u000102H\u0082@¢\u0006\u0002\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u00052\u0006\u00105\u001a\u00020/H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshAgentTools;", "", "<init>", "()V", "TAG", "", "TIMEOUT_MS", "", "MAX_IMAGE_BYTES", "runMemory", "Lcom/openminis/app/mibot/plugins/DshToolPolicy$RunMemory;", "frozen", "Lcom/openminis/app/mibot/plugins/DshToolSnapshot;", "definitions", "", "Lcom/openminis/app/data/model/AgentToolDefinition;", "isPluginTool", "", "name", "resetDeclined", "", "agentName", "execute", "Lcom/openminis/app/tools/ToolExecutionResult;", "ctx", "Landroid/content/Context;", "argsJson", "callId", "runKey", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPolicy", "fullName", "key", "risk", "Lcom/openminis/app/mibot/plugins/DshToolRisk;", "setting", "Lcom/openminis/app/mibot/plugins/DshToolPolicy$Setting;", "resetPolicy", "pluginLabel", "p", "Lcom/openminis/app/mibot/plugins/InstalledPlugin;", "hostDownText", "label", "r", "Lcom/openminis/app/mibot/plugins/HostResult;", "firstImage", "Lkotlin/Pair;", "Ljava/io/File;", "", "images", "Lorg/json/JSONArray;", "(Landroid/content/Context;Lorg/json/JSONArray;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mime", "f", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class DshAgentTools {
    private static final long MAX_IMAGE_BYTES = 5242880;
    private static final String TAG = "DshAgentTools";
    private static final long TIMEOUT_MS = 60000;
    public static final DshAgentTools INSTANCE = new DshAgentTools();
    private static final DshToolPolicy.RunMemory runMemory = new DshToolPolicy.RunMemory(0, 1, null);
    private static volatile DshToolSnapshot frozen = DshToolSnapshot.INSTANCE.getEMPTY();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: DshAgentTools.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[DshToolRisk.values().length];
            try {
                iArr[DshToolRisk.READ.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[DshToolRisk.WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[DshToolRisk.EXTERNAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VaultConfirmBus.Choice.values().length];
            try {
                iArr2[VaultConfirmBus.Choice.DENY.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[VaultConfirmBus.Choice.ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[VaultConfirmBus.Choice.ONCE.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[DshToolPolicy.Decision.values().length];
            try {
                iArr3[DshToolPolicy.Decision.DENY.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr3[DshToolPolicy.Decision.DECLINED.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr3[DshToolPolicy.Decision.ASK.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr3[DshToolPolicy.Decision.RUN.ordinal()] = 4;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshAgentTools$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: DshAgentTools.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshAgentTools", f = "DshAgentTools.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4}, l = {92, 113, 123, 131, 164}, m = "execute", n = {"this", "name", "callId", "runKey", "app", "tool", "args", "title", "key", "label", "what", "this", "name", "callId", "app", "tool", "args", "title", "label", "this", "name", "callId", "app", "tool", "args", "title", "this", "name", "app", "tool", "args", "title", "secrets", "timeout", "title", "output", "ok"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$1", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DshAgentTools.this.execute(null, null, null, null, null, (Continuation) this);
        }
    }

    private DshAgentTools() {
    }

    public final List<AgentToolDefinition> definitions() {
        DshToolSnapshot snap = DshToolRegistry.INSTANCE.snapshot();
        frozen = snap;
        return snap.getDefinitions();
    }

    public final boolean isPluginTool(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt.startsWith$default(name, DshToolRegistry.PREFIX, false, 2, (Object) null);
    }

    public final void resetDeclined(String agentName) {
        Intrinsics.checkNotNullParameter(agentName, "agentName");
        runMemory.forget(agentName);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x0550  */
    /* JADX WARN: Code duplicated, block: B:103:0x056e A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:106:0x0581  */
    /* JADX WARN: Code duplicated, block: B:108:0x0590  */
    /* JADX WARN: Code duplicated, block: B:111:0x05d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:115:0x05de  */
    /* JADX WARN: Code duplicated, block: B:116:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:119:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:125:0x0623  */
    /* JADX WARN: Code duplicated, block: B:128:0x064d  */
    /* JADX WARN: Code duplicated, block: B:130:0x06a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:134:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:136:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:143:0x0702  */
    /* JADX WARN: Code duplicated, block: B:144:0x0712  */
    /* JADX WARN: Code duplicated, block: B:146:0x0734  */
    /* JADX WARN: Code duplicated, block: B:149:0x0755  */
    /* JADX WARN: Code duplicated, block: B:150:0x075a  */
    /* JADX WARN: Code duplicated, block: B:158:0x07a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:159:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:188:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:191:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:193:0x0900  */
    /* JADX WARN: Code duplicated, block: B:194:0x0904  */
    /* JADX WARN: Code duplicated, block: B:195:0x0909  */
    /* JADX WARN: Code duplicated, block: B:198:0x090e  */
    /* JADX WARN: Code duplicated, block: B:202:0x0914  */
    /* JADX WARN: Code duplicated, block: B:204:0x091c  */
    /* JADX WARN: Code duplicated, block: B:205:0x091f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0925  */
    /* JADX WARN: Code duplicated, block: B:208:0x0928  */
    /* JADX WARN: Code duplicated, block: B:211:0x0936  */
    /* JADX WARN: Code duplicated, block: B:212:0x0938  */
    /* JADX WARN: Code duplicated, block: B:214:0x093b  */
    /* JADX WARN: Code duplicated, block: B:216:0x093e  */
    /* JADX WARN: Code duplicated, block: B:217:0x0941  */
    /* JADX WARN: Code duplicated, block: B:221:0x0972  */
    /* JADX WARN: Code duplicated, block: B:223:0x098d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0990  */
    /* JADX WARN: Code duplicated, block: B:227:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:229:0x09f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:231:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:234:0x0a05  */
    /* JADX WARN: Code duplicated, block: B:235:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:237:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:238:0x0a24  */
    /* JADX WARN: Code duplicated, block: B:240:0x0a28  */
    /* JADX WARN: Code duplicated, block: B:243:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:246:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:247:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:250:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:99:0x0549  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object execute(Context ctx, String str, String argsJson, String str2, String runKey, Continuation<? super ToolExecutionResult> continuation) throws JSONException, NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        String runKey2;
        DshAgentTools dshAgentTools;
        String key;
        String callId;
        Context app;
        Object obj;
        String callId2;
        String name;
        DshAgentTool tool;
        String str3;
        String str4;
        String label;
        String what;
        String risk;
        String runKey3;
        String title;
        String key2;
        Object $result;
        JSONObject args;
        DshAgentTools dshAgentTools2;
        Object obj2;
        Context app2;
        JSONObject args2;
        String label2;
        Context app3;
        JSONObject args3;
        DshAgentTools dshAgentTools3;
        String label3;
        String label4;
        DshAgentTool tool2;
        String hostTool;
        Object objStart;
        Object obj3;
        JSONObject args4;
        String label5;
        String name2;
        List secrets;
        JSONObject prepared;
        String string;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String callId3;
        List secrets2;
        String name3;
        Context app4;
        DshAgentTools dshAgentTools4;
        String name4;
        JSONObject sendArgs;
        DshAgentTool tool3;
        DshAgentTools dshAgentTools5;
        String callId4;
        Object objSubstitute;
        String name5;
        Object obj4;
        HostResult r;
        String state;
        Long timeoutMs;
        long jLongValue;
        long timeout;
        boolean z;
        DshAgentTool tool4;
        Context app5;
        long timeout2;
        JSONObject args5;
        String title2;
        List secrets3;
        Object objWithTimeout;
        String name6;
        VaultBroker.Substitution sub;
        List secrets4;
        Object obj5;
        JSONObject jSONObjectPut;
        String title3;
        JSONObject args6;
        Context app6;
        String str10;
        boolean z2;
        JSONObject raw;
        boolean ok;
        Object obj6;
        List listEmptyList;
        Object it;
        String string2;
        String str11;
        String str12;
        boolean z3;
        String output;
        String hostTool2;
        String str13;
        byte[] bArr;
        Pair pair;
        String output2;
        String title4;
        Object objFirstImage;
        String str14;
        Pair image;
        byte[] bArr2;
        String strMime;
        String absolutePath;
        boolean z4;
        File file;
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
        Object $result2 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String title5 = "（";
        String str15 = "/";
        String str16 = "工具 ";
        String str17 = "ok";
        switch (anonymousClass2.label) {
            case 0:
                runKey2 = DshToolRegistry.COMMAND_TOOL;
                ResultKt.throwOnFailure($result2);
                dshAgentTools = this;
                key = str;
                callId = str2;
                app = ctx.getApplicationContext();
                DshAgentTool dshAgentTool = frozen.get(key);
                if (dshAgentTool == null && (dshAgentTool = DshToolRegistry.INSTANCE.snapshot().get(key)) == null) {
                    return new ToolExecutionResult("Plugin tool " + key + " is not available (the plugin was stopped or no longer offers it). Do not retry it this turn.", false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                }
                DshAgentTool tool5 = dshAgentTool;
                try {
                    Result.Companion companion = Result.Companion;
                    String str18 = argsJson;
                    if (StringsKt.isBlank(str18)) {
                        str18 = "{}";
                    }
                    obj = Result.constructor-impl(new JSONObject(str18));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.exceptionOrNull-impl(obj) != null) {
                    return new ToolExecutionResult("Arguments must be a JSON object.", false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                }
                JSONObject args7 = (JSONObject) obj;
                String title6 = args7.optString(DshToolRegistry.TITLE);
                callId2 = "ok";
                name = "output";
                tool = tool5;
                List<String> listValidateArgs = DshToolRegistry.INSTANCE.validateArgs(tool, args7);
                if (!(!listValidateArgs.isEmpty())) {
                    listValidateArgs = null;
                }
                if (listValidateArgs != null) {
                    String str19 = "Invalid arguments for " + key + ": " + CollectionsKt.joinToString$default(listValidateArgs, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    Intrinsics.checkNotNull(title6);
                    return new ToolExecutionResult(str19, false, (byte[]) null, (String) null, title6, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                }
                PluginStore pluginStore = PluginStore.INSTANCE;
                Intrinsics.checkNotNull(app);
                str3 = ": ";
                InstalledPlugin plugin = pluginStore.get(app, tool.getPluginFullName());
                if (plugin == null) {
                    String str20 = "The plugin " + tool.getPluginFullName() + " is no longer installed.";
                    Intrinsics.checkNotNull(title6);
                    return new ToolExecutionResult(str20, false, (byte[]) null, (String) null, title6, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                }
                if (tool.isCommand() && !Intrinsics.areEqual(args7.optString("action"), "run")) {
                    List<DshCommandSpec> listCommandsOf = DshToolRegistry.INSTANCE.commandsOf(tool.getPluginFullName());
                    if (listCommandsOf.isEmpty()) {
                        Iterable $this$map$iv = tool.getCommands();
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            destination$iv$iv.add(new DshCommandSpec((String) item$iv$iv, null, 2, null));
                        }
                        listCommandsOf = (List) destination$iv$iv;
                    }
                    List<DshCommandSpec> list = listCommandsOf;
                    String text = list.isEmpty() ? "This plugin has no commands right now." : CollectionsKt.joinToString$default(list, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.DshAgentTools$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj7) {
                            return DshAgentTools.execute$lambda$7((DshCommandSpec) obj7);
                        }
                    }, 30, (Object) null);
                    Intrinsics.checkNotNull(title6);
                    return new ToolExecutionResult(text, true, (byte[]) null, (String) null, title6, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                }
                String key3 = DshToolPolicy.INSTANCE.keyOf(tool);
                str4 = "timeout";
                DshToolPolicy.Setting setting = DshToolPolicy.INSTANCE.settingOf(plugin.getToolPolicy(), key3, tool.getRisk());
                label = dshAgentTools.pluginLabel(plugin);
                switch (WhenMappings.$EnumSwitchMapping$2[DshToolPolicy.INSTANCE.decide(setting, tool.getRisk(), runMemory.declined(runKey, key)).ordinal()]) {
                    case OmegaControl.AUTONOMY_SEMI /* 1 */:
                        String hostTool3 = tool.getHostTool();
                        if (hostTool3 == null) {
                            hostTool3 = runKey2;
                        }
                        String str21 = "The user has set plugin tool " + hostTool3 + " (" + label + ") to 禁止 (deny). Do not call it; tell the user if it is needed (they can change it on the plugin page).";
                        Intrinsics.checkNotNull(title6);
                        return new ToolExecutionResult(str21, false, (byte[]) null, (String) null, title6, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                    case OmegaControl.AUTONOMY_FULL /* 2 */:
                        String str22 = "The user already declined " + key + " in this run. Do not call it again; ask the user how to continue.";
                        Intrinsics.checkNotNull(title6);
                        return new ToolExecutionResult(str22, false, (byte[]) null, (String) null, title6, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                    case 3:
                        what = tool.getHostTool();
                        if (what == null) {
                            runKey2 = runKey2;
                            what = "/" + args7.optString(runKey2);
                        } else {
                            runKey2 = runKey2;
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[tool.getRisk().ordinal()]) {
                            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                                risk = LangKt.tc(app, "只读", "read-only");
                                break;
                            case OmegaControl.AUTONOMY_FULL /* 2 */:
                                risk = LangKt.tc(app, "可能修改内容", "may change things");
                                break;
                            case 3:
                                risk = LangKt.tc(app, "会对外部发起操作", "acts outside the phone");
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        String preview = DshToolPolicy.preview$default(DshToolPolicy.INSTANCE, args7, 0, 2, null);
                        VaultConfirmBus vaultConfirmBus = VaultConfirmBus.INSTANCE;
                        String strTc = LangKt.tc(app, "允许插件工具运行？", "Allow a plugin tool?");
                        String strTc2 = LangKt.tc(app, "插件：" + label + "\n工具：" + what + "（" + risk + "）\n参数：" + preview, "Plugin: " + label + "\nTool: " + what + " (" + risk + ")\nArguments: " + preview);
                        boolean z5 = tool.getRisk() == DshToolRisk.EXTERNAL;
                        anonymousClass2.L$0 = dshAgentTools;
                        anonymousClass2.L$1 = key;
                        anonymousClass2.L$2 = callId;
                        runKey3 = runKey;
                        anonymousClass2.L$3 = runKey3;
                        anonymousClass2.L$4 = app;
                        anonymousClass2.L$5 = tool;
                        anonymousClass2.L$6 = args7;
                        title = title6;
                        anonymousClass2.L$7 = title;
                        key2 = key3;
                        anonymousClass2.L$8 = key2;
                        anonymousClass2.L$9 = label;
                        anonymousClass2.L$10 = what;
                        anonymousClass2.label = 1;
                        Object objAskChoice = vaultConfirmBus.askChoice(strTc, strTc2, z5, anonymousClass2);
                        $result = coroutine_suspended;
                        if (objAskChoice == $result) {
                            return $result;
                        }
                        args = args7;
                        dshAgentTools2 = dshAgentTools;
                        obj2 = objAskChoice;
                        app2 = app;
                        switch (WhenMappings.$EnumSwitchMapping$1[((VaultConfirmBus.Choice) obj2).ordinal()]) {
                            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                                runMemory.decline(runKey3, key);
                                DshHostManager dshHostManager = DshHostManager.INSTANCE;
                                Intrinsics.checkNotNull(app2);
                                dshHostManager.log(app2, tool.getPluginFullName(), str16 + what + "：用户拒绝");
                                String str23 = "The user declined " + key + ". Do not call it again in this run; ask the user how to continue.";
                                Intrinsics.checkNotNull(title);
                                return new ToolExecutionResult(str23, false, (byte[]) null, (String) null, title, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                            case OmegaControl.AUTONOMY_FULL /* 2 */:
                                Intrinsics.checkNotNull(app2);
                                dshAgentTools2.setPolicy(app2, tool.getPluginFullName(), key2, tool.getRisk(), DshToolPolicy.INSTANCE.afterAlways(tool.getRisk()));
                            case 3:
                                dshAgentTools = dshAgentTools2;
                                label2 = label;
                                Context context = app2;
                                args2 = args;
                                app = context;
                                if (DshHostManager.INSTANCE.isRunning(tool.getPluginFullName())) {
                                    app3 = app;
                                    args3 = args2;
                                    dshAgentTools3 = dshAgentTools;
                                    label3 = key;
                                    label4 = callId;
                                    tool2 = tool;
                                } else {
                                    DshHostManager dshHostManager2 = DshHostManager.INSTANCE;
                                    Intrinsics.checkNotNull(app);
                                    String pluginFullName = tool.getPluginFullName();
                                    hostTool = tool.getHostTool();
                                    if (hostTool == null) {
                                        hostTool = runKey2;
                                    }
                                    dshHostManager2.log(app, pluginFullName, "Agent 调用 " + hostTool + "：启动宿主 …");
                                    DshHostManager dshHostManager3 = DshHostManager.INSTANCE;
                                    String pluginFullName2 = tool.getPluginFullName();
                                    anonymousClass2.L$0 = dshAgentTools;
                                    anonymousClass2.L$1 = key;
                                    anonymousClass2.L$2 = callId;
                                    anonymousClass2.L$3 = app;
                                    anonymousClass2.L$4 = tool;
                                    anonymousClass2.L$5 = args2;
                                    anonymousClass2.L$6 = title;
                                    anonymousClass2.L$7 = label2;
                                    anonymousClass2.L$8 = null;
                                    anonymousClass2.L$9 = null;
                                    anonymousClass2.L$10 = null;
                                    anonymousClass2.label = 2;
                                    objStart = dshHostManager3.start(app, pluginFullName2, anonymousClass2);
                                    if (objStart == $result) {
                                        return $result;
                                    }
                                    obj3 = objStart;
                                    args4 = args2;
                                    label5 = label2;
                                    label3 = key;
                                    name2 = title;
                                    r = (HostResult) obj3;
                                    if (r != null) {
                                        state = r.getState();
                                    } else {
                                        state = null;
                                    }
                                    if (Intrinsics.areEqual(state, "RUNNING") || !DshHostManager.INSTANCE.isRunning(tool.getPluginFullName())) {
                                        String strHostDownText = dshAgentTools.hostDownText(label5, r);
                                        Intrinsics.checkNotNull(name2);
                                        return new ToolExecutionResult(strHostDownText, false, (byte[]) null, (String) null, name2, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                                    }
                                    app3 = app;
                                    dshAgentTools3 = dshAgentTools;
                                    title = name2;
                                    label4 = callId;
                                    args3 = args4;
                                    tool2 = tool;
                                }
                                secrets = CollectionsKt.emptyList();
                                prepared = DshToolRegistry.INSTANCE.prepareArgs(tool2, args3);
                                string = prepared.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                if (StringsKt.contains$default(string, "{{vault:", false, 2, (Object) null)) {
                                    VaultBroker vaultBroker = VaultBroker.INSTANCE;
                                    Intrinsics.checkNotNull(app3);
                                    String string3 = prepared.toString();
                                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                    String str24 = "plugin:" + tool2.getPluginFullName();
                                    anonymousClass2.L$0 = dshAgentTools3;
                                    anonymousClass2.L$1 = label3;
                                    anonymousClass2.L$2 = label4;
                                    anonymousClass2.L$3 = app3;
                                    anonymousClass2.L$4 = tool2;
                                    anonymousClass2.L$5 = args3;
                                    anonymousClass2.L$6 = title;
                                    anonymousClass2.L$7 = null;
                                    anonymousClass2.L$8 = null;
                                    anonymousClass2.L$9 = null;
                                    anonymousClass2.L$10 = null;
                                    anonymousClass2.label = 3;
                                    str5 = runKey2;
                                    str6 = callId2;
                                    dshAgentTools5 = dshAgentTools3;
                                    callId4 = label4;
                                    callId3 = null;
                                    str7 = name;
                                    str8 = str3;
                                    str9 = str16;
                                    objSubstitute = vaultBroker.substitute(app3, string3, str24, label3, true, anonymousClass2);
                                    if (objSubstitute == $result) {
                                        return $result;
                                    }
                                    tool3 = tool2;
                                    app4 = app3;
                                    name5 = label3;
                                    obj4 = objSubstitute;
                                    sub = (VaultBroker.Substitution) obj4;
                                    if (sub.getError() != null) {
                                        String error = sub.getError();
                                        Intrinsics.checkNotNull(title);
                                        return new ToolExecutionResult(error, false, (byte[]) null, (String) null, title, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                                    }
                                    secrets4 = sub.getSecrets();
                                    try {
                                        Result.Companion companion3 = Result.Companion;
                                        obj5 = Result.constructor-impl(new JSONObject(sub.getText()));
                                    } catch (Throwable th2) {
                                        Result.Companion companion4 = Result.Companion;
                                        obj5 = Result.constructor-impl(ResultKt.createFailure(th2));
                                    }
                                    if (Result.exceptionOrNull-impl(obj5) == null) {
                                        Intrinsics.checkNotNull(title);
                                        return new ToolExecutionResult("Arguments became invalid after vault substitution.", false, (byte[]) null, (String) null, title, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                                    }
                                    dshAgentTools4 = dshAgentTools5;
                                    String str25 = callId4;
                                    sendArgs = (JSONObject) obj5;
                                    name4 = str25;
                                    name3 = name5;
                                    secrets2 = secrets4;
                                } else {
                                    DshAgentTools dshAgentTools6 = dshAgentTools3;
                                    String callId5 = label4;
                                    str5 = runKey2;
                                    str6 = callId2;
                                    str7 = name;
                                    str8 = str3;
                                    str9 = str16;
                                    callId3 = null;
                                    secrets2 = secrets;
                                    name3 = label3;
                                    app4 = app3;
                                    dshAgentTools4 = dshAgentTools6;
                                    name4 = callId5;
                                    sendArgs = prepared;
                                    tool3 = tool2;
                                }
                                timeoutMs = tool3.getTimeoutMs();
                                if (timeoutMs != null) {
                                    jLongValue = timeoutMs.longValue();
                                } else {
                                    jLongValue = 60000;
                                }
                                timeout = RangesKt.coerceIn(jLongValue, 1000L, 60000L);
                                long j = ((long) 10000) + timeout;
                                try {
                                    try {
                                        try {
                                            try {
                                                DshAgentTools$execute$raw$1 dshAgentTools$execute$raw$1 = new DshAgentTools$execute$raw$1(tool3, args3, sendArgs, name4, timeout, null);
                                                anonymousClass2.L$0 = dshAgentTools4;
                                                anonymousClass2.L$1 = name3;
                                                anonymousClass2.L$2 = app4;
                                                anonymousClass2.L$3 = tool3;
                                                anonymousClass2.L$4 = args3;
                                                anonymousClass2.L$5 = title;
                                                anonymousClass2.L$6 = secrets2;
                                                anonymousClass2.L$7 = callId3;
                                                anonymousClass2.L$8 = callId3;
                                                anonymousClass2.L$9 = callId3;
                                                anonymousClass2.L$10 = callId3;
                                                anonymousClass2.J$0 = timeout;
                                                anonymousClass2.label = 4;
                                                secrets3 = secrets2;
                                                try {
                                                    objWithTimeout = TimeoutKt.withTimeout(j, dshAgentTools$execute$raw$1, anonymousClass2);
                                                    if (objWithTimeout == $result) {
                                                        return $result;
                                                    }
                                                    tool4 = tool3;
                                                    app5 = app4;
                                                    name6 = name3;
                                                    timeout2 = timeout;
                                                    args5 = args3;
                                                    title2 = title;
                                                    secrets2 = secrets3;
                                                    try {
                                                        Intrinsics.checkNotNull(objWithTimeout);
                                                        jSONObjectPut = (JSONObject) objWithTimeout;
                                                        title3 = title2;
                                                        args6 = args5;
                                                        app6 = app5;
                                                        str10 = str4;
                                                        str17 = str6;
                                                        z2 = true;
                                                        z = false;
                                                    } catch (TimeoutCancellationException e) {
                                                        str17 = str6;
                                                        z = false;
                                                        str10 = str4;
                                                        z2 = true;
                                                        jSONObjectPut = new JSONObject().put(str17, z).put(str10, true).put(str7, "timed out after " + (timeout2 / ((long) 1000)) + "s");
                                                        Intrinsics.checkNotNull(jSONObjectPut);
                                                        title3 = title2;
                                                        args6 = args5;
                                                        app6 = app5;
                                                    } catch (Throwable th3) {
                                                        t = th3;
                                                        name3 = name6;
                                                        String str26 = str8;
                                                        Log.w(TAG, name3 + str26 + t.getMessage());
                                                        str17 = str6;
                                                        z = false;
                                                        JSONObject jSONObjectPut2 = new JSONObject().put(str17, false).put(str7, t.getClass().getSimpleName() + str26 + t.getMessage());
                                                        Intrinsics.checkNotNull(jSONObjectPut2);
                                                        jSONObjectPut = jSONObjectPut2;
                                                        title3 = title2;
                                                        args6 = args5;
                                                        app6 = app5;
                                                        str10 = str4;
                                                        z2 = true;
                                                    }
                                                    raw = jSONObjectPut;
                                                    ok = raw.optBoolean(str17, z);
                                                    try {
                                                        Result.Companion companion5 = Result.Companion;
                                                        VaultBroker vaultBroker2 = VaultBroker.INSTANCE;
                                                        Intrinsics.checkNotNull(app6);
                                                        obj6 = Result.constructor-impl(vaultBroker2.knownSecrets(app6));
                                                        break;
                                                    } catch (Throwable th4) {
                                                        Result.Companion companion6 = Result.Companion;
                                                        obj6 = Result.constructor-impl(ResultKt.createFailure(th4));
                                                    }
                                                    listEmptyList = CollectionsKt.emptyList();
                                                    if (Result.isFailure-impl(obj6)) {
                                                        obj6 = listEmptyList;
                                                    }
                                                    List known = (List) obj6;
                                                    List known2 = CollectionsKt.distinct(CollectionsKt.plus(secrets2, known));
                                                    it = raw.opt(str7);
                                                    if (it == null) {
                                                        string2 = null;
                                                    } else if (it instanceof String) {
                                                        string2 = (String) it;
                                                    } else {
                                                        string2 = it.toString();
                                                    }
                                                    str11 = "";
                                                    if (string2 == null) {
                                                        string2 = "";
                                                    }
                                                    String body = string2;
                                                    if (!ok) {
                                                        if (raw.optBoolean("denied")) {
                                                            str11 = "Refused by the plugin: ";
                                                        } else if (raw.optBoolean(str10)) {
                                                            str11 = "Plugin tool timed out: ";
                                                        } else {
                                                            str11 = "Plugin tool failed: ";
                                                        }
                                                    }
                                                    DshToolPolicy dshToolPolicy = DshToolPolicy.INSTANCE;
                                                    str12 = body;
                                                    if (str12.length() == 0) {
                                                        z3 = z2;
                                                    } else {
                                                        z3 = z;
                                                    }
                                                    if (z3) {
                                                        if (ok) {
                                                            str14 = "(no output)";
                                                        } else {
                                                            str14 = "no details";
                                                        }
                                                        str12 = str14;
                                                    }
                                                    output = DshToolPolicy.finish$default(dshToolPolicy, str11 + ((Object) str12), known2, 0, 4, null);
                                                    DshHostManager dshHostManager4 = DshHostManager.INSTANCE;
                                                    Intrinsics.checkNotNull(app6);
                                                    String pluginFullName3 = tool4.getPluginFullName();
                                                    hostTool2 = tool4.getHostTool();
                                                    if (hostTool2 == null) {
                                                        hostTool2 = str15 + args6.optString(str5);
                                                    }
                                                    if (ok) {
                                                        str13 = "完成";
                                                    } else {
                                                        str13 = "失败";
                                                    }
                                                    dshHostManager4.log(app6, pluginFullName3, str9 + hostTool2 + "：" + str13 + title5 + output.length() + " 字）");
                                                    if (ok) {
                                                        JSONArray jSONArrayOptJSONArray = raw.optJSONArray("images");
                                                        anonymousClass2.L$0 = title3;
                                                        anonymousClass2.L$1 = output;
                                                        bArr = null;
                                                        anonymousClass2.L$2 = null;
                                                        anonymousClass2.L$3 = null;
                                                        anonymousClass2.L$4 = null;
                                                        anonymousClass2.L$5 = null;
                                                        anonymousClass2.L$6 = null;
                                                        anonymousClass2.L$7 = null;
                                                        anonymousClass2.L$8 = null;
                                                        anonymousClass2.L$9 = null;
                                                        anonymousClass2.L$10 = null;
                                                        anonymousClass2.Z$0 = ok;
                                                        anonymousClass2.label = 5;
                                                        objFirstImage = dshAgentTools4.firstImage(app6, jSONArrayOptJSONArray, anonymousClass2);
                                                        if (objFirstImage == $result) {
                                                            return $result;
                                                        }
                                                        pair = (Pair) objFirstImage;
                                                        output2 = output;
                                                        title4 = title3;
                                                    } else {
                                                        bArr = null;
                                                        pair = null;
                                                        output2 = output;
                                                        title4 = title3;
                                                    }
                                                    image = pair;
                                                    Intrinsics.checkNotNull(title4);
                                                    if (image != null) {
                                                        bArr2 = (byte[]) image.getSecond();
                                                    } else {
                                                        bArr2 = bArr;
                                                    }
                                                    if (image != null) {
                                                        strMime = INSTANCE.mime((File) image.getFirst());
                                                    } else {
                                                        strMime = bArr;
                                                    }
                                                    if (image != null || (file = (File) image.getFirst()) == null) {
                                                        absolutePath = bArr;
                                                    } else {
                                                        absolutePath = file.getAbsolutePath();
                                                    }
                                                    if (ok) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = z;
                                                    }
                                                    return new ToolExecutionResult(output2, z4, bArr2, strMime, title4, (String) null, absolutePath, (String) null, false, 416, (DefaultConstructorMarker) null);
                                                } catch (TimeoutCancellationException e2) {
                                                    tool4 = tool3;
                                                    app5 = app4;
                                                    timeout2 = timeout;
                                                    args5 = args3;
                                                    title2 = title;
                                                    secrets2 = secrets3;
                                                    str17 = str6;
                                                    z = false;
                                                    str10 = str4;
                                                    z2 = true;
                                                    jSONObjectPut = new JSONObject().put(str17, z).put(str10, true).put(str7, "timed out after " + (timeout2 / ((long) 1000)) + "s");
                                                    Intrinsics.checkNotNull(jSONObjectPut);
                                                    title3 = title2;
                                                    args6 = args5;
                                                    app6 = app5;
                                                    raw = jSONObjectPut;
                                                    ok = raw.optBoolean(str17, z);
                                                    Result.Companion companion7 = Result.Companion;
                                                    VaultBroker vaultBroker3 = VaultBroker.INSTANCE;
                                                    Intrinsics.checkNotNull(app6);
                                                    obj6 = Result.constructor-impl(vaultBroker3.knownSecrets(app6));
                                                    listEmptyList = CollectionsKt.emptyList();
                                                    if (Result.isFailure-impl(obj6)) {
                                                        obj6 = listEmptyList;
                                                    }
                                                    List known3 = (List) obj6;
                                                    List known4 = CollectionsKt.distinct(CollectionsKt.plus(secrets2, known3));
                                                    it = raw.opt(str7);
                                                    if (it == null) {
                                                        string2 = null;
                                                    } else if (it instanceof String) {
                                                        string2 = (String) it;
                                                    } else {
                                                        string2 = it.toString();
                                                    }
                                                    str11 = "";
                                                    if (string2 == null) {
                                                        string2 = "";
                                                    }
                                                    String body2 = string2;
                                                    if (!ok) {
                                                        if (raw.optBoolean("denied")) {
                                                            str11 = "Refused by the plugin: ";
                                                        } else if (raw.optBoolean(str10)) {
                                                            str11 = "Plugin tool timed out: ";
                                                        } else {
                                                            str11 = "Plugin tool failed: ";
                                                        }
                                                    }
                                                    DshToolPolicy dshToolPolicy2 = DshToolPolicy.INSTANCE;
                                                    str12 = body2;
                                                    if (str12.length() == 0) {
                                                        z3 = z2;
                                                    } else {
                                                        z3 = z;
                                                    }
                                                    if (z3) {
                                                        if (ok) {
                                                            str14 = "(no output)";
                                                        } else {
                                                            str14 = "no details";
                                                        }
                                                        str12 = str14;
                                                    }
                                                    output = DshToolPolicy.finish$default(dshToolPolicy2, str11 + ((Object) str12), known4, 0, 4, null);
                                                    DshHostManager dshHostManager5 = DshHostManager.INSTANCE;
                                                    Intrinsics.checkNotNull(app6);
                                                    String pluginFullName4 = tool4.getPluginFullName();
                                                    hostTool2 = tool4.getHostTool();
                                                    if (hostTool2 == null) {
                                                        hostTool2 = str15 + args6.optString(str5);
                                                    }
                                                    if (ok) {
                                                        str13 = "完成";
                                                    } else {
                                                        str13 = "失败";
                                                    }
                                                    dshHostManager5.log(app6, pluginFullName4, str9 + hostTool2 + "：" + str13 + title5 + output.length() + " 字）");
                                                    if (ok) {
                                                        JSONArray jSONArrayOptJSONArray2 = raw.optJSONArray("images");
                                                        anonymousClass2.L$0 = title3;
                                                        anonymousClass2.L$1 = output;
                                                        bArr = null;
                                                        anonymousClass2.L$2 = null;
                                                        anonymousClass2.L$3 = null;
                                                        anonymousClass2.L$4 = null;
                                                        anonymousClass2.L$5 = null;
                                                        anonymousClass2.L$6 = null;
                                                        anonymousClass2.L$7 = null;
                                                        anonymousClass2.L$8 = null;
                                                        anonymousClass2.L$9 = null;
                                                        anonymousClass2.L$10 = null;
                                                        anonymousClass2.Z$0 = ok;
                                                        anonymousClass2.label = 5;
                                                        objFirstImage = dshAgentTools4.firstImage(app6, jSONArrayOptJSONArray2, anonymousClass2);
                                                        if (objFirstImage == $result) {
                                                            return $result;
                                                        }
                                                        pair = (Pair) objFirstImage;
                                                        output2 = output;
                                                        title4 = title3;
                                                    } else {
                                                        bArr = null;
                                                        pair = null;
                                                        output2 = output;
                                                        title4 = title3;
                                                    }
                                                    image = pair;
                                                    Intrinsics.checkNotNull(title4);
                                                    if (image != null) {
                                                        bArr2 = (byte[]) image.getSecond();
                                                    } else {
                                                        bArr2 = bArr;
                                                    }
                                                    if (image != null) {
                                                        strMime = INSTANCE.mime((File) image.getFirst());
                                                    } else {
                                                        strMime = bArr;
                                                    }
                                                    if (image != null) {
                                                        absolutePath = bArr;
                                                    } else {
                                                        absolutePath = bArr;
                                                    }
                                                    if (ok) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = z;
                                                    }
                                                    return new ToolExecutionResult(output2, z4, bArr2, strMime, title4, (String) null, absolutePath, (String) null, false, 416, (DefaultConstructorMarker) null);
                                                } catch (Throwable th5) {
                                                    t = th5;
                                                    tool4 = tool3;
                                                    app5 = app4;
                                                    args5 = args3;
                                                    title2 = title;
                                                    secrets2 = secrets3;
                                                    String str27 = str8;
                                                    Log.w(TAG, name3 + str27 + t.getMessage());
                                                    str17 = str6;
                                                    z = false;
                                                    JSONObject jSONObjectPut3 = new JSONObject().put(str17, false).put(str7, t.getClass().getSimpleName() + str27 + t.getMessage());
                                                    Intrinsics.checkNotNull(jSONObjectPut3);
                                                    jSONObjectPut = jSONObjectPut3;
                                                    title3 = title2;
                                                    args6 = args5;
                                                    app6 = app5;
                                                    str10 = str4;
                                                    z2 = true;
                                                    raw = jSONObjectPut;
                                                    ok = raw.optBoolean(str17, z);
                                                    Result.Companion companion8 = Result.Companion;
                                                    VaultBroker vaultBroker4 = VaultBroker.INSTANCE;
                                                    Intrinsics.checkNotNull(app6);
                                                    obj6 = Result.constructor-impl(vaultBroker4.knownSecrets(app6));
                                                    listEmptyList = CollectionsKt.emptyList();
                                                    if (Result.isFailure-impl(obj6)) {
                                                        obj6 = listEmptyList;
                                                    }
                                                    List known5 = (List) obj6;
                                                    List known6 = CollectionsKt.distinct(CollectionsKt.plus(secrets2, known5));
                                                    it = raw.opt(str7);
                                                    if (it == null) {
                                                        string2 = null;
                                                    } else if (it instanceof String) {
                                                        string2 = (String) it;
                                                    } else {
                                                        string2 = it.toString();
                                                    }
                                                    str11 = "";
                                                    if (string2 == null) {
                                                        string2 = "";
                                                    }
                                                    String body3 = string2;
                                                    if (!ok) {
                                                        if (raw.optBoolean("denied")) {
                                                            str11 = "Refused by the plugin: ";
                                                        } else if (raw.optBoolean(str10)) {
                                                            str11 = "Plugin tool timed out: ";
                                                        } else {
                                                            str11 = "Plugin tool failed: ";
                                                        }
                                                    }
                                                    DshToolPolicy dshToolPolicy3 = DshToolPolicy.INSTANCE;
                                                    str12 = body3;
                                                    if (str12.length() == 0) {
                                                        z3 = z2;
                                                    } else {
                                                        z3 = z;
                                                    }
                                                    if (z3) {
                                                        if (ok) {
                                                            str14 = "(no output)";
                                                        } else {
                                                            str14 = "no details";
                                                        }
                                                        str12 = str14;
                                                    }
                                                    output = DshToolPolicy.finish$default(dshToolPolicy3, str11 + ((Object) str12), known6, 0, 4, null);
                                                    DshHostManager dshHostManager6 = DshHostManager.INSTANCE;
                                                    Intrinsics.checkNotNull(app6);
                                                    String pluginFullName5 = tool4.getPluginFullName();
                                                    hostTool2 = tool4.getHostTool();
                                                    if (hostTool2 == null) {
                                                        hostTool2 = str15 + args6.optString(str5);
                                                    }
                                                    if (ok) {
                                                        str13 = "完成";
                                                    } else {
                                                        str13 = "失败";
                                                    }
                                                    dshHostManager6.log(app6, pluginFullName5, str9 + hostTool2 + "：" + str13 + title5 + output.length() + " 字）");
                                                    if (ok) {
                                                        JSONArray jSONArrayOptJSONArray3 = raw.optJSONArray("images");
                                                        anonymousClass2.L$0 = title3;
                                                        anonymousClass2.L$1 = output;
                                                        bArr = null;
                                                        anonymousClass2.L$2 = null;
                                                        anonymousClass2.L$3 = null;
                                                        anonymousClass2.L$4 = null;
                                                        anonymousClass2.L$5 = null;
                                                        anonymousClass2.L$6 = null;
                                                        anonymousClass2.L$7 = null;
                                                        anonymousClass2.L$8 = null;
                                                        anonymousClass2.L$9 = null;
                                                        anonymousClass2.L$10 = null;
                                                        anonymousClass2.Z$0 = ok;
                                                        anonymousClass2.label = 5;
                                                        objFirstImage = dshAgentTools4.firstImage(app6, jSONArrayOptJSONArray3, anonymousClass2);
                                                        if (objFirstImage == $result) {
                                                            return $result;
                                                        }
                                                        pair = (Pair) objFirstImage;
                                                        output2 = output;
                                                        title4 = title3;
                                                    } else {
                                                        bArr = null;
                                                        pair = null;
                                                        output2 = output;
                                                        title4 = title3;
                                                    }
                                                    image = pair;
                                                    Intrinsics.checkNotNull(title4);
                                                    if (image != null) {
                                                        bArr2 = (byte[]) image.getSecond();
                                                    } else {
                                                        bArr2 = bArr;
                                                    }
                                                    if (image != null) {
                                                        strMime = INSTANCE.mime((File) image.getFirst());
                                                    } else {
                                                        strMime = bArr;
                                                    }
                                                    if (image != null) {
                                                        absolutePath = bArr;
                                                    } else {
                                                        absolutePath = bArr;
                                                    }
                                                    if (ok) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = z;
                                                    }
                                                    return new ToolExecutionResult(output2, z4, bArr2, strMime, title4, (String) null, absolutePath, (String) null, false, 416, (DefaultConstructorMarker) null);
                                                }
                                            } catch (TimeoutCancellationException e3) {
                                                tool4 = tool3;
                                                app5 = app4;
                                                timeout2 = timeout;
                                                args5 = args3;
                                                title2 = title;
                                                str17 = str6;
                                                z = false;
                                            }
                                        } catch (Throwable th6) {
                                            t = th6;
                                            tool4 = tool3;
                                            app5 = app4;
                                            args5 = args3;
                                            title2 = title;
                                        }
                                    } catch (CancellationException e4) {
                                        throw e4;
                                    }
                                } catch (TimeoutCancellationException e5) {
                                    str17 = str6;
                                    z = false;
                                    tool4 = tool3;
                                    app5 = app4;
                                    timeout2 = timeout;
                                    args5 = args3;
                                    title2 = title;
                                }
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        break;
                    case 4:
                        title5 = "（";
                        str15 = "/";
                        $result = coroutine_suspended;
                        title = title6;
                        args2 = args7;
                        label2 = label;
                        if (DshHostManager.INSTANCE.isRunning(tool.getPluginFullName())) {
                            DshHostManager dshHostManager7 = DshHostManager.INSTANCE;
                            Intrinsics.checkNotNull(app);
                            String pluginFullName6 = tool.getPluginFullName();
                            hostTool = tool.getHostTool();
                            if (hostTool == null) {
                                hostTool = runKey2;
                            }
                            dshHostManager7.log(app, pluginFullName6, "Agent 调用 " + hostTool + "：启动宿主 …");
                            DshHostManager dshHostManager8 = DshHostManager.INSTANCE;
                            String pluginFullName7 = tool.getPluginFullName();
                            anonymousClass2.L$0 = dshAgentTools;
                            anonymousClass2.L$1 = key;
                            anonymousClass2.L$2 = callId;
                            anonymousClass2.L$3 = app;
                            anonymousClass2.L$4 = tool;
                            anonymousClass2.L$5 = args2;
                            anonymousClass2.L$6 = title;
                            anonymousClass2.L$7 = label2;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.label = 2;
                            objStart = dshHostManager8.start(app, pluginFullName7, anonymousClass2);
                            if (objStart == $result) {
                                return $result;
                            }
                            obj3 = objStart;
                            args4 = args2;
                            label5 = label2;
                            label3 = key;
                            name2 = title;
                            r = (HostResult) obj3;
                            if (r != null) {
                                state = r.getState();
                            } else {
                                state = null;
                            }
                            if (Intrinsics.areEqual(state, "RUNNING")) {
                                break;
                            }
                            String strHostDownText2 = dshAgentTools.hostDownText(label5, r);
                            Intrinsics.checkNotNull(name2);
                            return new ToolExecutionResult(strHostDownText2, false, (byte[]) null, (String) null, name2, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                        }
                        app3 = app;
                        args3 = args2;
                        dshAgentTools3 = dshAgentTools;
                        label3 = key;
                        label4 = callId;
                        tool2 = tool;
                        secrets = CollectionsKt.emptyList();
                        prepared = DshToolRegistry.INSTANCE.prepareArgs(tool2, args3);
                        string = prepared.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (StringsKt.contains$default(string, "{{vault:", false, 2, (Object) null)) {
                            VaultBroker vaultBroker5 = VaultBroker.INSTANCE;
                            Intrinsics.checkNotNull(app3);
                            String string4 = prepared.toString();
                            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                            String str28 = "plugin:" + tool2.getPluginFullName();
                            anonymousClass2.L$0 = dshAgentTools3;
                            anonymousClass2.L$1 = label3;
                            anonymousClass2.L$2 = label4;
                            anonymousClass2.L$3 = app3;
                            anonymousClass2.L$4 = tool2;
                            anonymousClass2.L$5 = args3;
                            anonymousClass2.L$6 = title;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.label = 3;
                            str5 = runKey2;
                            str6 = callId2;
                            dshAgentTools5 = dshAgentTools3;
                            callId4 = label4;
                            callId3 = null;
                            str7 = name;
                            str8 = str3;
                            str9 = str16;
                            objSubstitute = vaultBroker5.substitute(app3, string4, str28, label3, true, anonymousClass2);
                            if (objSubstitute == $result) {
                                return $result;
                            }
                            tool3 = tool2;
                            app4 = app3;
                            name5 = label3;
                            obj4 = objSubstitute;
                            sub = (VaultBroker.Substitution) obj4;
                            if (sub.getError() != null) {
                                String error2 = sub.getError();
                                Intrinsics.checkNotNull(title);
                                return new ToolExecutionResult(error2, false, (byte[]) null, (String) null, title, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                            }
                            secrets4 = sub.getSecrets();
                            Result.Companion companion9 = Result.Companion;
                            obj5 = Result.constructor-impl(new JSONObject(sub.getText()));
                            if (Result.exceptionOrNull-impl(obj5) == null) {
                                Intrinsics.checkNotNull(title);
                                return new ToolExecutionResult("Arguments became invalid after vault substitution.", false, (byte[]) null, (String) null, title, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                            }
                            dshAgentTools4 = dshAgentTools5;
                            String str29 = callId4;
                            sendArgs = (JSONObject) obj5;
                            name4 = str29;
                            name3 = name5;
                            secrets2 = secrets4;
                        } else {
                            DshAgentTools dshAgentTools7 = dshAgentTools3;
                            String callId6 = label4;
                            str5 = runKey2;
                            str6 = callId2;
                            str7 = name;
                            str8 = str3;
                            str9 = str16;
                            callId3 = null;
                            secrets2 = secrets;
                            name3 = label3;
                            app4 = app3;
                            dshAgentTools4 = dshAgentTools7;
                            name4 = callId6;
                            sendArgs = prepared;
                            tool3 = tool2;
                        }
                        timeoutMs = tool3.getTimeoutMs();
                        if (timeoutMs != null) {
                            jLongValue = timeoutMs.longValue();
                        } else {
                            jLongValue = 60000;
                        }
                        timeout = RangesKt.coerceIn(jLongValue, 1000L, 60000L);
                        long j2 = ((long) 10000) + timeout;
                        DshAgentTools$execute$raw$1 dshAgentTools$execute$raw$2 = new DshAgentTools$execute$raw$1(tool3, args3, sendArgs, name4, timeout, null);
                        anonymousClass2.L$0 = dshAgentTools4;
                        anonymousClass2.L$1 = name3;
                        anonymousClass2.L$2 = app4;
                        anonymousClass2.L$3 = tool3;
                        anonymousClass2.L$4 = args3;
                        anonymousClass2.L$5 = title;
                        anonymousClass2.L$6 = secrets2;
                        anonymousClass2.L$7 = callId3;
                        anonymousClass2.L$8 = callId3;
                        anonymousClass2.L$9 = callId3;
                        anonymousClass2.L$10 = callId3;
                        anonymousClass2.J$0 = timeout;
                        anonymousClass2.label = 4;
                        secrets3 = secrets2;
                        objWithTimeout = TimeoutKt.withTimeout(j2, dshAgentTools$execute$raw$2, anonymousClass2);
                        if (objWithTimeout == $result) {
                            return $result;
                        }
                        tool4 = tool3;
                        app5 = app4;
                        name6 = name3;
                        timeout2 = timeout;
                        args5 = args3;
                        title2 = title;
                        secrets2 = secrets3;
                        Intrinsics.checkNotNull(objWithTimeout);
                        jSONObjectPut = (JSONObject) objWithTimeout;
                        title3 = title2;
                        args6 = args5;
                        app6 = app5;
                        str10 = str4;
                        str17 = str6;
                        z2 = true;
                        z = false;
                        raw = jSONObjectPut;
                        ok = raw.optBoolean(str17, z);
                        Result.Companion companion10 = Result.Companion;
                        VaultBroker vaultBroker6 = VaultBroker.INSTANCE;
                        Intrinsics.checkNotNull(app6);
                        obj6 = Result.constructor-impl(vaultBroker6.knownSecrets(app6));
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.isFailure-impl(obj6)) {
                            obj6 = listEmptyList;
                        }
                        List known7 = (List) obj6;
                        List known8 = CollectionsKt.distinct(CollectionsKt.plus(secrets2, known7));
                        it = raw.opt(str7);
                        if (it == null) {
                            string2 = null;
                        } else if (it instanceof String) {
                            string2 = (String) it;
                        } else {
                            string2 = it.toString();
                        }
                        str11 = "";
                        if (string2 == null) {
                            string2 = "";
                        }
                        String body4 = string2;
                        if (!ok) {
                            if (raw.optBoolean("denied")) {
                                str11 = "Refused by the plugin: ";
                            } else if (raw.optBoolean(str10)) {
                                str11 = "Plugin tool timed out: ";
                            } else {
                                str11 = "Plugin tool failed: ";
                            }
                        }
                        DshToolPolicy dshToolPolicy4 = DshToolPolicy.INSTANCE;
                        str12 = body4;
                        if (str12.length() == 0) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        if (z3) {
                            if (ok) {
                                str14 = "(no output)";
                            } else {
                                str14 = "no details";
                            }
                            str12 = str14;
                        }
                        output = DshToolPolicy.finish$default(dshToolPolicy4, str11 + ((Object) str12), known8, 0, 4, null);
                        DshHostManager dshHostManager9 = DshHostManager.INSTANCE;
                        Intrinsics.checkNotNull(app6);
                        String pluginFullName8 = tool4.getPluginFullName();
                        hostTool2 = tool4.getHostTool();
                        if (hostTool2 == null) {
                            hostTool2 = str15 + args6.optString(str5);
                        }
                        if (ok) {
                            str13 = "完成";
                        } else {
                            str13 = "失败";
                        }
                        dshHostManager9.log(app6, pluginFullName8, str9 + hostTool2 + "：" + str13 + title5 + output.length() + " 字）");
                        if (ok) {
                            JSONArray jSONArrayOptJSONArray4 = raw.optJSONArray("images");
                            anonymousClass2.L$0 = title3;
                            anonymousClass2.L$1 = output;
                            bArr = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.Z$0 = ok;
                            anonymousClass2.label = 5;
                            objFirstImage = dshAgentTools4.firstImage(app6, jSONArrayOptJSONArray4, anonymousClass2);
                            if (objFirstImage == $result) {
                                return $result;
                            }
                            pair = (Pair) objFirstImage;
                            output2 = output;
                            title4 = title3;
                        } else {
                            bArr = null;
                            pair = null;
                            output2 = output;
                            title4 = title3;
                        }
                        image = pair;
                        Intrinsics.checkNotNull(title4);
                        if (image != null) {
                            bArr2 = (byte[]) image.getSecond();
                        } else {
                            bArr2 = bArr;
                        }
                        if (image != null) {
                            strMime = INSTANCE.mime((File) image.getFirst());
                        } else {
                            strMime = bArr;
                        }
                        if (image != null) {
                            absolutePath = bArr;
                        } else {
                            absolutePath = bArr;
                        }
                        if (ok) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        return new ToolExecutionResult(output2, z4, bArr2, strMime, title4, (String) null, absolutePath, (String) null, false, 416, (DefaultConstructorMarker) null);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                break;
                break;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                runKey2 = DshToolRegistry.COMMAND_TOOL;
                String what2 = (String) anonymousClass2.L$10;
                String label6 = (String) anonymousClass2.L$9;
                String key4 = (String) anonymousClass2.L$8;
                String title7 = (String) anonymousClass2.L$7;
                JSONObject args8 = (JSONObject) anonymousClass2.L$6;
                DshAgentTool tool6 = (DshAgentTool) anonymousClass2.L$5;
                Context app7 = (Context) anonymousClass2.L$4;
                String runKey4 = (String) anonymousClass2.L$3;
                String callId7 = (String) anonymousClass2.L$2;
                String name7 = (String) anonymousClass2.L$1;
                dshAgentTools2 = (DshAgentTools) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result2);
                args = args8;
                app2 = app7;
                str3 = ": ";
                str16 = "工具 ";
                str4 = "timeout";
                what = what2;
                key2 = key4;
                title = title7;
                callId = callId7;
                key = name7;
                callId2 = "ok";
                name = "output";
                tool = tool6;
                label = label6;
                obj2 = $result2;
                $result = coroutine_suspended;
                runKey3 = runKey4;
                switch (WhenMappings.$EnumSwitchMapping$1[((VaultConfirmBus.Choice) obj2).ordinal()]) {
                    case OmegaControl.AUTONOMY_SEMI /* 1 */:
                        runMemory.decline(runKey3, key);
                        DshHostManager dshHostManager10 = DshHostManager.INSTANCE;
                        Intrinsics.checkNotNull(app2);
                        dshHostManager10.log(app2, tool.getPluginFullName(), str16 + what + "：用户拒绝");
                        String str210 = "The user declined " + key + ". Do not call it again in this run; ask the user how to continue.";
                        Intrinsics.checkNotNull(title);
                        return new ToolExecutionResult(str210, false, (byte[]) null, (String) null, title, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                    case OmegaControl.AUTONOMY_FULL /* 2 */:
                        Intrinsics.checkNotNull(app2);
                        dshAgentTools2.setPolicy(app2, tool.getPluginFullName(), key2, tool.getRisk(), DshToolPolicy.INSTANCE.afterAlways(tool.getRisk()));
                    case 3:
                        dshAgentTools = dshAgentTools2;
                        label2 = label;
                        Context context2 = app2;
                        args2 = args;
                        app = context2;
                        if (DshHostManager.INSTANCE.isRunning(tool.getPluginFullName())) {
                            DshHostManager dshHostManager11 = DshHostManager.INSTANCE;
                            Intrinsics.checkNotNull(app);
                            String pluginFullName9 = tool.getPluginFullName();
                            hostTool = tool.getHostTool();
                            if (hostTool == null) {
                                hostTool = runKey2;
                            }
                            dshHostManager11.log(app, pluginFullName9, "Agent 调用 " + hostTool + "：启动宿主 …");
                            DshHostManager dshHostManager12 = DshHostManager.INSTANCE;
                            String pluginFullName10 = tool.getPluginFullName();
                            anonymousClass2.L$0 = dshAgentTools;
                            anonymousClass2.L$1 = key;
                            anonymousClass2.L$2 = callId;
                            anonymousClass2.L$3 = app;
                            anonymousClass2.L$4 = tool;
                            anonymousClass2.L$5 = args2;
                            anonymousClass2.L$6 = title;
                            anonymousClass2.L$7 = label2;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.label = 2;
                            objStart = dshHostManager12.start(app, pluginFullName10, anonymousClass2);
                            if (objStart == $result) {
                                return $result;
                            }
                            obj3 = objStart;
                            args4 = args2;
                            label5 = label2;
                            label3 = key;
                            name2 = title;
                            r = (HostResult) obj3;
                            if (r != null) {
                                state = r.getState();
                            } else {
                                state = null;
                            }
                            if (Intrinsics.areEqual(state, "RUNNING")) {
                                break;
                            }
                            String strHostDownText3 = dshAgentTools.hostDownText(label5, r);
                            Intrinsics.checkNotNull(name2);
                            return new ToolExecutionResult(strHostDownText3, false, (byte[]) null, (String) null, name2, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                        }
                        app3 = app;
                        args3 = args2;
                        dshAgentTools3 = dshAgentTools;
                        label3 = key;
                        label4 = callId;
                        tool2 = tool;
                        secrets = CollectionsKt.emptyList();
                        prepared = DshToolRegistry.INSTANCE.prepareArgs(tool2, args3);
                        string = prepared.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (StringsKt.contains$default(string, "{{vault:", false, 2, (Object) null)) {
                            VaultBroker vaultBroker7 = VaultBroker.INSTANCE;
                            Intrinsics.checkNotNull(app3);
                            String string5 = prepared.toString();
                            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                            String str211 = "plugin:" + tool2.getPluginFullName();
                            anonymousClass2.L$0 = dshAgentTools3;
                            anonymousClass2.L$1 = label3;
                            anonymousClass2.L$2 = label4;
                            anonymousClass2.L$3 = app3;
                            anonymousClass2.L$4 = tool2;
                            anonymousClass2.L$5 = args3;
                            anonymousClass2.L$6 = title;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.label = 3;
                            str5 = runKey2;
                            str6 = callId2;
                            dshAgentTools5 = dshAgentTools3;
                            callId4 = label4;
                            callId3 = null;
                            str7 = name;
                            str8 = str3;
                            str9 = str16;
                            objSubstitute = vaultBroker7.substitute(app3, string5, str211, label3, true, anonymousClass2);
                            if (objSubstitute == $result) {
                                return $result;
                            }
                            tool3 = tool2;
                            app4 = app3;
                            name5 = label3;
                            obj4 = objSubstitute;
                            sub = (VaultBroker.Substitution) obj4;
                            if (sub.getError() != null) {
                                String error3 = sub.getError();
                                Intrinsics.checkNotNull(title);
                                return new ToolExecutionResult(error3, false, (byte[]) null, (String) null, title, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                            }
                            secrets4 = sub.getSecrets();
                            Result.Companion companion11 = Result.Companion;
                            obj5 = Result.constructor-impl(new JSONObject(sub.getText()));
                            if (Result.exceptionOrNull-impl(obj5) == null) {
                                Intrinsics.checkNotNull(title);
                                return new ToolExecutionResult("Arguments became invalid after vault substitution.", false, (byte[]) null, (String) null, title, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                            }
                            dshAgentTools4 = dshAgentTools5;
                            String str212 = callId4;
                            sendArgs = (JSONObject) obj5;
                            name4 = str212;
                            name3 = name5;
                            secrets2 = secrets4;
                        } else {
                            DshAgentTools dshAgentTools8 = dshAgentTools3;
                            String callId8 = label4;
                            str5 = runKey2;
                            str6 = callId2;
                            str7 = name;
                            str8 = str3;
                            str9 = str16;
                            callId3 = null;
                            secrets2 = secrets;
                            name3 = label3;
                            app4 = app3;
                            dshAgentTools4 = dshAgentTools8;
                            name4 = callId8;
                            sendArgs = prepared;
                            tool3 = tool2;
                        }
                        timeoutMs = tool3.getTimeoutMs();
                        if (timeoutMs != null) {
                            jLongValue = timeoutMs.longValue();
                        } else {
                            jLongValue = 60000;
                        }
                        timeout = RangesKt.coerceIn(jLongValue, 1000L, 60000L);
                        long j3 = ((long) 10000) + timeout;
                        DshAgentTools$execute$raw$1 dshAgentTools$execute$raw$3 = new DshAgentTools$execute$raw$1(tool3, args3, sendArgs, name4, timeout, null);
                        anonymousClass2.L$0 = dshAgentTools4;
                        anonymousClass2.L$1 = name3;
                        anonymousClass2.L$2 = app4;
                        anonymousClass2.L$3 = tool3;
                        anonymousClass2.L$4 = args3;
                        anonymousClass2.L$5 = title;
                        anonymousClass2.L$6 = secrets2;
                        anonymousClass2.L$7 = callId3;
                        anonymousClass2.L$8 = callId3;
                        anonymousClass2.L$9 = callId3;
                        anonymousClass2.L$10 = callId3;
                        anonymousClass2.J$0 = timeout;
                        anonymousClass2.label = 4;
                        secrets3 = secrets2;
                        objWithTimeout = TimeoutKt.withTimeout(j3, dshAgentTools$execute$raw$3, anonymousClass2);
                        if (objWithTimeout == $result) {
                            return $result;
                        }
                        tool4 = tool3;
                        app5 = app4;
                        name6 = name3;
                        timeout2 = timeout;
                        args5 = args3;
                        title2 = title;
                        secrets2 = secrets3;
                        Intrinsics.checkNotNull(objWithTimeout);
                        jSONObjectPut = (JSONObject) objWithTimeout;
                        title3 = title2;
                        args6 = args5;
                        app6 = app5;
                        str10 = str4;
                        str17 = str6;
                        z2 = true;
                        z = false;
                        raw = jSONObjectPut;
                        ok = raw.optBoolean(str17, z);
                        Result.Companion companion12 = Result.Companion;
                        VaultBroker vaultBroker8 = VaultBroker.INSTANCE;
                        Intrinsics.checkNotNull(app6);
                        obj6 = Result.constructor-impl(vaultBroker8.knownSecrets(app6));
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.isFailure-impl(obj6)) {
                            obj6 = listEmptyList;
                        }
                        List known9 = (List) obj6;
                        List known10 = CollectionsKt.distinct(CollectionsKt.plus(secrets2, known9));
                        it = raw.opt(str7);
                        if (it == null) {
                            string2 = null;
                        } else if (it instanceof String) {
                            string2 = (String) it;
                        } else {
                            string2 = it.toString();
                        }
                        str11 = "";
                        if (string2 == null) {
                            string2 = "";
                        }
                        String body5 = string2;
                        if (!ok) {
                            if (raw.optBoolean("denied")) {
                                str11 = "Refused by the plugin: ";
                            } else if (raw.optBoolean(str10)) {
                                str11 = "Plugin tool timed out: ";
                            } else {
                                str11 = "Plugin tool failed: ";
                            }
                        }
                        DshToolPolicy dshToolPolicy5 = DshToolPolicy.INSTANCE;
                        str12 = body5;
                        if (str12.length() == 0) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        if (z3) {
                            if (ok) {
                                str14 = "(no output)";
                            } else {
                                str14 = "no details";
                            }
                            str12 = str14;
                        }
                        output = DshToolPolicy.finish$default(dshToolPolicy5, str11 + ((Object) str12), known10, 0, 4, null);
                        DshHostManager dshHostManager13 = DshHostManager.INSTANCE;
                        Intrinsics.checkNotNull(app6);
                        String pluginFullName11 = tool4.getPluginFullName();
                        hostTool2 = tool4.getHostTool();
                        if (hostTool2 == null) {
                            hostTool2 = str15 + args6.optString(str5);
                        }
                        if (ok) {
                            str13 = "完成";
                        } else {
                            str13 = "失败";
                        }
                        dshHostManager13.log(app6, pluginFullName11, str9 + hostTool2 + "：" + str13 + title5 + output.length() + " 字）");
                        if (ok) {
                            JSONArray jSONArrayOptJSONArray5 = raw.optJSONArray("images");
                            anonymousClass2.L$0 = title3;
                            anonymousClass2.L$1 = output;
                            bArr = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.L$8 = null;
                            anonymousClass2.L$9 = null;
                            anonymousClass2.L$10 = null;
                            anonymousClass2.Z$0 = ok;
                            anonymousClass2.label = 5;
                            objFirstImage = dshAgentTools4.firstImage(app6, jSONArrayOptJSONArray5, anonymousClass2);
                            if (objFirstImage == $result) {
                                return $result;
                            }
                            pair = (Pair) objFirstImage;
                            output2 = output;
                            title4 = title3;
                        } else {
                            bArr = null;
                            pair = null;
                            output2 = output;
                            title4 = title3;
                        }
                        image = pair;
                        Intrinsics.checkNotNull(title4);
                        if (image != null) {
                            bArr2 = (byte[]) image.getSecond();
                        } else {
                            bArr2 = bArr;
                        }
                        if (image != null) {
                            strMime = INSTANCE.mime((File) image.getFirst());
                        } else {
                            strMime = bArr;
                        }
                        if (image != null) {
                            absolutePath = bArr;
                        } else {
                            absolutePath = bArr;
                        }
                        if (ok) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        return new ToolExecutionResult(output2, z4, bArr2, strMime, title4, (String) null, absolutePath, (String) null, false, 416, (DefaultConstructorMarker) null);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                break;
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                runKey2 = DshToolRegistry.COMMAND_TOOL;
                String label7 = (String) anonymousClass2.L$7;
                name2 = (String) anonymousClass2.L$6;
                JSONObject args9 = (JSONObject) anonymousClass2.L$5;
                DshAgentTool tool7 = (DshAgentTool) anonymousClass2.L$4;
                Context app8 = (Context) anonymousClass2.L$3;
                String callId9 = (String) anonymousClass2.L$2;
                String name8 = (String) anonymousClass2.L$1;
                DshAgentTools dshAgentTools9 = (DshAgentTools) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result2);
                label5 = label7;
                app = app8;
                callId2 = "ok";
                name = "output";
                str3 = ": ";
                str16 = "工具 ";
                obj3 = $result2;
                $result = coroutine_suspended;
                title5 = "（";
                str15 = "/";
                str4 = "timeout";
                tool = tool7;
                args4 = args9;
                callId = callId9;
                dshAgentTools = dshAgentTools9;
                label3 = name8;
                r = (HostResult) obj3;
                if (r != null) {
                    state = r.getState();
                } else {
                    state = null;
                }
                if (Intrinsics.areEqual(state, "RUNNING")) {
                    break;
                }
                String strHostDownText4 = dshAgentTools.hostDownText(label5, r);
                Intrinsics.checkNotNull(name2);
                return new ToolExecutionResult(strHostDownText4, false, (byte[]) null, (String) null, name2, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
            case 3:
                String title8 = (String) anonymousClass2.L$6;
                JSONObject args10 = (JSONObject) anonymousClass2.L$5;
                tool3 = (DshAgentTool) anonymousClass2.L$4;
                app4 = (Context) anonymousClass2.L$3;
                String callId10 = (String) anonymousClass2.L$2;
                String name9 = (String) anonymousClass2.L$1;
                DshAgentTools dshAgentTools10 = (DshAgentTools) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result2);
                callId4 = callId10;
                dshAgentTools5 = dshAgentTools10;
                str6 = "ok";
                str7 = "output";
                str8 = ": ";
                str9 = "工具 ";
                obj4 = $result2;
                $result = coroutine_suspended;
                title5 = "（";
                str15 = "/";
                str4 = "timeout";
                str5 = DshToolRegistry.COMMAND_TOOL;
                callId3 = null;
                title = title8;
                args3 = args10;
                name5 = name9;
                sub = (VaultBroker.Substitution) obj4;
                if (sub.getError() != null) {
                    String error4 = sub.getError();
                    Intrinsics.checkNotNull(title);
                    return new ToolExecutionResult(error4, false, (byte[]) null, (String) null, title, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                }
                secrets4 = sub.getSecrets();
                Result.Companion companion13 = Result.Companion;
                obj5 = Result.constructor-impl(new JSONObject(sub.getText()));
                if (Result.exceptionOrNull-impl(obj5) == null) {
                    Intrinsics.checkNotNull(title);
                    return new ToolExecutionResult("Arguments became invalid after vault substitution.", false, (byte[]) null, (String) null, title, (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                }
                dshAgentTools4 = dshAgentTools5;
                String str213 = callId4;
                sendArgs = (JSONObject) obj5;
                name4 = str213;
                name3 = name5;
                secrets2 = secrets4;
                timeoutMs = tool3.getTimeoutMs();
                if (timeoutMs != null) {
                    jLongValue = timeoutMs.longValue();
                } else {
                    jLongValue = 60000;
                }
                timeout = RangesKt.coerceIn(jLongValue, 1000L, 60000L);
                long j4 = ((long) 10000) + timeout;
                DshAgentTools$execute$raw$1 dshAgentTools$execute$raw$4 = new DshAgentTools$execute$raw$1(tool3, args3, sendArgs, name4, timeout, null);
                anonymousClass2.L$0 = dshAgentTools4;
                anonymousClass2.L$1 = name3;
                anonymousClass2.L$2 = app4;
                anonymousClass2.L$3 = tool3;
                anonymousClass2.L$4 = args3;
                anonymousClass2.L$5 = title;
                anonymousClass2.L$6 = secrets2;
                anonymousClass2.L$7 = callId3;
                anonymousClass2.L$8 = callId3;
                anonymousClass2.L$9 = callId3;
                anonymousClass2.L$10 = callId3;
                anonymousClass2.J$0 = timeout;
                anonymousClass2.label = 4;
                secrets3 = secrets2;
                objWithTimeout = TimeoutKt.withTimeout(j4, dshAgentTools$execute$raw$4, anonymousClass2);
                if (objWithTimeout == $result) {
                    return $result;
                }
                tool4 = tool3;
                app5 = app4;
                name6 = name3;
                timeout2 = timeout;
                args5 = args3;
                title2 = title;
                secrets2 = secrets3;
                Intrinsics.checkNotNull(objWithTimeout);
                jSONObjectPut = (JSONObject) objWithTimeout;
                title3 = title2;
                args6 = args5;
                app6 = app5;
                str10 = str4;
                str17 = str6;
                z2 = true;
                z = false;
                raw = jSONObjectPut;
                ok = raw.optBoolean(str17, z);
                Result.Companion companion14 = Result.Companion;
                VaultBroker vaultBroker9 = VaultBroker.INSTANCE;
                Intrinsics.checkNotNull(app6);
                obj6 = Result.constructor-impl(vaultBroker9.knownSecrets(app6));
                listEmptyList = CollectionsKt.emptyList();
                if (Result.isFailure-impl(obj6)) {
                    obj6 = listEmptyList;
                }
                List known11 = (List) obj6;
                List known12 = CollectionsKt.distinct(CollectionsKt.plus(secrets2, known11));
                it = raw.opt(str7);
                if (it == null) {
                    string2 = null;
                } else if (it instanceof String) {
                    string2 = (String) it;
                } else {
                    string2 = it.toString();
                }
                str11 = "";
                if (string2 == null) {
                    string2 = "";
                }
                String body6 = string2;
                if (!ok) {
                    if (raw.optBoolean("denied")) {
                        str11 = "Refused by the plugin: ";
                    } else if (raw.optBoolean(str10)) {
                        str11 = "Plugin tool timed out: ";
                    } else {
                        str11 = "Plugin tool failed: ";
                    }
                }
                DshToolPolicy dshToolPolicy6 = DshToolPolicy.INSTANCE;
                str12 = body6;
                if (str12.length() == 0) {
                    z3 = z2;
                } else {
                    z3 = z;
                }
                if (z3) {
                    if (ok) {
                        str14 = "(no output)";
                    } else {
                        str14 = "no details";
                    }
                    str12 = str14;
                }
                output = DshToolPolicy.finish$default(dshToolPolicy6, str11 + ((Object) str12), known12, 0, 4, null);
                DshHostManager dshHostManager14 = DshHostManager.INSTANCE;
                Intrinsics.checkNotNull(app6);
                String pluginFullName12 = tool4.getPluginFullName();
                hostTool2 = tool4.getHostTool();
                if (hostTool2 == null) {
                    hostTool2 = str15 + args6.optString(str5);
                }
                if (ok) {
                    str13 = "完成";
                } else {
                    str13 = "失败";
                }
                dshHostManager14.log(app6, pluginFullName12, str9 + hostTool2 + "：" + str13 + title5 + output.length() + " 字）");
                if (ok) {
                    JSONArray jSONArrayOptJSONArray6 = raw.optJSONArray("images");
                    anonymousClass2.L$0 = title3;
                    anonymousClass2.L$1 = output;
                    bArr = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.L$4 = null;
                    anonymousClass2.L$5 = null;
                    anonymousClass2.L$6 = null;
                    anonymousClass2.L$7 = null;
                    anonymousClass2.L$8 = null;
                    anonymousClass2.L$9 = null;
                    anonymousClass2.L$10 = null;
                    anonymousClass2.Z$0 = ok;
                    anonymousClass2.label = 5;
                    objFirstImage = dshAgentTools4.firstImage(app6, jSONArrayOptJSONArray6, anonymousClass2);
                    if (objFirstImage == $result) {
                        return $result;
                    }
                    pair = (Pair) objFirstImage;
                    output2 = output;
                    title4 = title3;
                } else {
                    bArr = null;
                    pair = null;
                    output2 = output;
                    title4 = title3;
                }
                image = pair;
                Intrinsics.checkNotNull(title4);
                if (image != null) {
                    bArr2 = (byte[]) image.getSecond();
                } else {
                    bArr2 = bArr;
                }
                if (image != null) {
                    strMime = INSTANCE.mime((File) image.getFirst());
                } else {
                    strMime = bArr;
                }
                if (image != null) {
                    absolutePath = bArr;
                } else {
                    absolutePath = bArr;
                }
                if (ok) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                return new ToolExecutionResult(output2, z4, bArr2, strMime, title4, (String) null, absolutePath, (String) null, false, 416, (DefaultConstructorMarker) null);
            case 4:
                timeout2 = anonymousClass2.J$0;
                secrets2 = (List) anonymousClass2.L$6;
                title2 = (String) anonymousClass2.L$5;
                args5 = (JSONObject) anonymousClass2.L$4;
                tool4 = (DshAgentTool) anonymousClass2.L$3;
                app5 = (Context) anonymousClass2.L$2;
                name6 = (String) anonymousClass2.L$1;
                DshAgentTools dshAgentTools11 = (DshAgentTools) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result2);
                    str6 = "ok";
                    str7 = "output";
                    str8 = ": ";
                    str9 = "工具 ";
                    objWithTimeout = $result2;
                    $result = coroutine_suspended;
                    title5 = "（";
                    str15 = "/";
                    str5 = DshToolRegistry.COMMAND_TOOL;
                    dshAgentTools4 = dshAgentTools11;
                    str4 = "timeout";
                    Intrinsics.checkNotNull(objWithTimeout);
                    jSONObjectPut = (JSONObject) objWithTimeout;
                    title3 = title2;
                    args6 = args5;
                    app6 = app5;
                    str10 = str4;
                    str17 = str6;
                    z2 = true;
                    z = false;
                } catch (TimeoutCancellationException e6) {
                    str7 = "output";
                    str9 = "工具 ";
                    $result = coroutine_suspended;
                    title5 = "（";
                    str15 = "/";
                    str5 = DshToolRegistry.COMMAND_TOOL;
                    dshAgentTools4 = dshAgentTools11;
                    z = false;
                    str4 = "timeout";
                    str10 = str4;
                    z2 = true;
                    jSONObjectPut = new JSONObject().put(str17, z).put(str10, true).put(str7, "timed out after " + (timeout2 / ((long) 1000)) + "s");
                    Intrinsics.checkNotNull(jSONObjectPut);
                    title3 = title2;
                    args6 = args5;
                    app6 = app5;
                    raw = jSONObjectPut;
                    ok = raw.optBoolean(str17, z);
                    Result.Companion companion15 = Result.Companion;
                    VaultBroker vaultBroker10 = VaultBroker.INSTANCE;
                    Intrinsics.checkNotNull(app6);
                    obj6 = Result.constructor-impl(vaultBroker10.knownSecrets(app6));
                    listEmptyList = CollectionsKt.emptyList();
                    if (Result.isFailure-impl(obj6)) {
                        obj6 = listEmptyList;
                    }
                    List known13 = (List) obj6;
                    List known14 = CollectionsKt.distinct(CollectionsKt.plus(secrets2, known13));
                    it = raw.opt(str7);
                    if (it == null) {
                        string2 = null;
                    } else if (it instanceof String) {
                        string2 = (String) it;
                    } else {
                        string2 = it.toString();
                    }
                    str11 = "";
                    if (string2 == null) {
                        string2 = "";
                    }
                    String body7 = string2;
                    if (!ok) {
                        if (raw.optBoolean("denied")) {
                            str11 = "Refused by the plugin: ";
                        } else if (raw.optBoolean(str10)) {
                            str11 = "Plugin tool timed out: ";
                        } else {
                            str11 = "Plugin tool failed: ";
                        }
                    }
                    DshToolPolicy dshToolPolicy7 = DshToolPolicy.INSTANCE;
                    str12 = body7;
                    if (str12.length() == 0) {
                        z3 = z2;
                    } else {
                        z3 = z;
                    }
                    if (z3) {
                        if (ok) {
                            str14 = "(no output)";
                        } else {
                            str14 = "no details";
                        }
                        str12 = str14;
                    }
                    output = DshToolPolicy.finish$default(dshToolPolicy7, str11 + ((Object) str12), known14, 0, 4, null);
                    DshHostManager dshHostManager15 = DshHostManager.INSTANCE;
                    Intrinsics.checkNotNull(app6);
                    String pluginFullName13 = tool4.getPluginFullName();
                    hostTool2 = tool4.getHostTool();
                    if (hostTool2 == null) {
                        hostTool2 = str15 + args6.optString(str5);
                    }
                    if (ok) {
                        str13 = "完成";
                    } else {
                        str13 = "失败";
                    }
                    dshHostManager15.log(app6, pluginFullName13, str9 + hostTool2 + "：" + str13 + title5 + output.length() + " 字）");
                    if (ok) {
                        JSONArray jSONArrayOptJSONArray7 = raw.optJSONArray("images");
                        anonymousClass2.L$0 = title3;
                        anonymousClass2.L$1 = output;
                        bArr = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.L$8 = null;
                        anonymousClass2.L$9 = null;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.Z$0 = ok;
                        anonymousClass2.label = 5;
                        objFirstImage = dshAgentTools4.firstImage(app6, jSONArrayOptJSONArray7, anonymousClass2);
                        if (objFirstImage == $result) {
                            return $result;
                        }
                        pair = (Pair) objFirstImage;
                        output2 = output;
                        title4 = title3;
                    } else {
                        bArr = null;
                        pair = null;
                        output2 = output;
                        title4 = title3;
                    }
                    image = pair;
                    Intrinsics.checkNotNull(title4);
                    if (image != null) {
                        bArr2 = (byte[]) image.getSecond();
                    } else {
                        bArr2 = bArr;
                    }
                    if (image != null) {
                        strMime = INSTANCE.mime((File) image.getFirst());
                    } else {
                        strMime = bArr;
                    }
                    if (image != null) {
                        absolutePath = bArr;
                    } else {
                        absolutePath = bArr;
                    }
                    if (ok) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    return new ToolExecutionResult(output2, z4, bArr2, strMime, title4, (String) null, absolutePath, (String) null, false, 416, (DefaultConstructorMarker) null);
                } catch (CancellationException e7) {
                    throw e7;
                } catch (Throwable th7) {
                    t = th7;
                    str6 = "ok";
                    str7 = "output";
                    str8 = ": ";
                    str9 = "工具 ";
                    $result = coroutine_suspended;
                    title5 = "（";
                    str15 = "/";
                    str5 = DshToolRegistry.COMMAND_TOOL;
                    name3 = name6;
                    dshAgentTools4 = dshAgentTools11;
                    str4 = "timeout";
                    String str214 = str8;
                    Log.w(TAG, name3 + str214 + t.getMessage());
                    str17 = str6;
                    z = false;
                    JSONObject jSONObjectPut4 = new JSONObject().put(str17, false).put(str7, t.getClass().getSimpleName() + str214 + t.getMessage());
                    Intrinsics.checkNotNull(jSONObjectPut4);
                    jSONObjectPut = jSONObjectPut4;
                    title3 = title2;
                    args6 = args5;
                    app6 = app5;
                    str10 = str4;
                    z2 = true;
                    raw = jSONObjectPut;
                    ok = raw.optBoolean(str17, z);
                    Result.Companion companion16 = Result.Companion;
                    VaultBroker vaultBroker11 = VaultBroker.INSTANCE;
                    Intrinsics.checkNotNull(app6);
                    obj6 = Result.constructor-impl(vaultBroker11.knownSecrets(app6));
                    listEmptyList = CollectionsKt.emptyList();
                    if (Result.isFailure-impl(obj6)) {
                        obj6 = listEmptyList;
                    }
                    List known15 = (List) obj6;
                    List known16 = CollectionsKt.distinct(CollectionsKt.plus(secrets2, known15));
                    it = raw.opt(str7);
                    if (it == null) {
                        string2 = null;
                    } else if (it instanceof String) {
                        string2 = (String) it;
                    } else {
                        string2 = it.toString();
                    }
                    str11 = "";
                    if (string2 == null) {
                        string2 = "";
                    }
                    String body8 = string2;
                    if (!ok) {
                        if (raw.optBoolean("denied")) {
                            str11 = "Refused by the plugin: ";
                        } else if (raw.optBoolean(str10)) {
                            str11 = "Plugin tool timed out: ";
                        } else {
                            str11 = "Plugin tool failed: ";
                        }
                    }
                    DshToolPolicy dshToolPolicy8 = DshToolPolicy.INSTANCE;
                    str12 = body8;
                    if (str12.length() == 0) {
                        z3 = z2;
                    } else {
                        z3 = z;
                    }
                    if (z3) {
                        if (ok) {
                            str14 = "(no output)";
                        } else {
                            str14 = "no details";
                        }
                        str12 = str14;
                    }
                    output = DshToolPolicy.finish$default(dshToolPolicy8, str11 + ((Object) str12), known16, 0, 4, null);
                    DshHostManager dshHostManager16 = DshHostManager.INSTANCE;
                    Intrinsics.checkNotNull(app6);
                    String pluginFullName14 = tool4.getPluginFullName();
                    hostTool2 = tool4.getHostTool();
                    if (hostTool2 == null) {
                        hostTool2 = str15 + args6.optString(str5);
                    }
                    if (ok) {
                        str13 = "完成";
                    } else {
                        str13 = "失败";
                    }
                    dshHostManager16.log(app6, pluginFullName14, str9 + hostTool2 + "：" + str13 + title5 + output.length() + " 字）");
                    if (ok) {
                        JSONArray jSONArrayOptJSONArray8 = raw.optJSONArray("images");
                        anonymousClass2.L$0 = title3;
                        anonymousClass2.L$1 = output;
                        bArr = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.L$8 = null;
                        anonymousClass2.L$9 = null;
                        anonymousClass2.L$10 = null;
                        anonymousClass2.Z$0 = ok;
                        anonymousClass2.label = 5;
                        objFirstImage = dshAgentTools4.firstImage(app6, jSONArrayOptJSONArray8, anonymousClass2);
                        if (objFirstImage == $result) {
                            return $result;
                        }
                        pair = (Pair) objFirstImage;
                        output2 = output;
                        title4 = title3;
                    } else {
                        bArr = null;
                        pair = null;
                        output2 = output;
                        title4 = title3;
                    }
                    image = pair;
                    Intrinsics.checkNotNull(title4);
                    if (image != null) {
                        bArr2 = (byte[]) image.getSecond();
                    } else {
                        bArr2 = bArr;
                    }
                    if (image != null) {
                        strMime = INSTANCE.mime((File) image.getFirst());
                    } else {
                        strMime = bArr;
                    }
                    if (image != null) {
                        absolutePath = bArr;
                    } else {
                        absolutePath = bArr;
                    }
                    if (ok) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    return new ToolExecutionResult(output2, z4, bArr2, strMime, title4, (String) null, absolutePath, (String) null, false, 416, (DefaultConstructorMarker) null);
                }
                raw = jSONObjectPut;
                ok = raw.optBoolean(str17, z);
                Result.Companion companion17 = Result.Companion;
                VaultBroker vaultBroker12 = VaultBroker.INSTANCE;
                Intrinsics.checkNotNull(app6);
                obj6 = Result.constructor-impl(vaultBroker12.knownSecrets(app6));
                listEmptyList = CollectionsKt.emptyList();
                if (Result.isFailure-impl(obj6)) {
                    obj6 = listEmptyList;
                }
                List known17 = (List) obj6;
                List known18 = CollectionsKt.distinct(CollectionsKt.plus(secrets2, known17));
                it = raw.opt(str7);
                if (it == null) {
                    string2 = null;
                } else if (it instanceof String) {
                    string2 = (String) it;
                } else {
                    string2 = it.toString();
                }
                str11 = "";
                if (string2 == null) {
                    string2 = "";
                }
                String body9 = string2;
                if (!ok) {
                    if (raw.optBoolean("denied")) {
                        str11 = "Refused by the plugin: ";
                    } else if (raw.optBoolean(str10)) {
                        str11 = "Plugin tool timed out: ";
                    } else {
                        str11 = "Plugin tool failed: ";
                    }
                }
                DshToolPolicy dshToolPolicy9 = DshToolPolicy.INSTANCE;
                str12 = body9;
                if (str12.length() == 0) {
                    z3 = z2;
                } else {
                    z3 = z;
                }
                if (z3) {
                    if (ok) {
                        str14 = "(no output)";
                    } else {
                        str14 = "no details";
                    }
                    str12 = str14;
                }
                output = DshToolPolicy.finish$default(dshToolPolicy9, str11 + ((Object) str12), known18, 0, 4, null);
                DshHostManager dshHostManager17 = DshHostManager.INSTANCE;
                Intrinsics.checkNotNull(app6);
                String pluginFullName15 = tool4.getPluginFullName();
                hostTool2 = tool4.getHostTool();
                if (hostTool2 == null) {
                    hostTool2 = str15 + args6.optString(str5);
                }
                if (ok) {
                    str13 = "完成";
                } else {
                    str13 = "失败";
                }
                dshHostManager17.log(app6, pluginFullName15, str9 + hostTool2 + "：" + str13 + title5 + output.length() + " 字）");
                if (ok) {
                    JSONArray jSONArrayOptJSONArray9 = raw.optJSONArray("images");
                    anonymousClass2.L$0 = title3;
                    anonymousClass2.L$1 = output;
                    bArr = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.L$4 = null;
                    anonymousClass2.L$5 = null;
                    anonymousClass2.L$6 = null;
                    anonymousClass2.L$7 = null;
                    anonymousClass2.L$8 = null;
                    anonymousClass2.L$9 = null;
                    anonymousClass2.L$10 = null;
                    anonymousClass2.Z$0 = ok;
                    anonymousClass2.label = 5;
                    objFirstImage = dshAgentTools4.firstImage(app6, jSONArrayOptJSONArray9, anonymousClass2);
                    if (objFirstImage == $result) {
                        return $result;
                    }
                    pair = (Pair) objFirstImage;
                    output2 = output;
                    title4 = title3;
                } else {
                    bArr = null;
                    pair = null;
                    output2 = output;
                    title4 = title3;
                }
                image = pair;
                Intrinsics.checkNotNull(title4);
                if (image != null) {
                    bArr2 = (byte[]) image.getSecond();
                } else {
                    bArr2 = bArr;
                }
                if (image != null) {
                    strMime = INSTANCE.mime((File) image.getFirst());
                } else {
                    strMime = bArr;
                }
                if (image != null) {
                    absolutePath = bArr;
                } else {
                    absolutePath = bArr;
                }
                if (ok) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                return new ToolExecutionResult(output2, z4, bArr2, strMime, title4, (String) null, absolutePath, (String) null, false, 416, (DefaultConstructorMarker) null);
            case 5:
                boolean ok2 = anonymousClass2.Z$0;
                output = (String) anonymousClass2.L$1;
                title3 = (String) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result2);
                ok = ok2;
                objFirstImage = $result2;
                bArr = null;
                z = false;
                pair = (Pair) objFirstImage;
                output2 = output;
                title4 = title3;
                image = pair;
                Intrinsics.checkNotNull(title4);
                if (image != null) {
                    bArr2 = (byte[]) image.getSecond();
                } else {
                    bArr2 = bArr;
                }
                if (image != null) {
                    strMime = INSTANCE.mime((File) image.getFirst());
                } else {
                    strMime = bArr;
                }
                if (image != null) {
                    absolutePath = bArr;
                } else {
                    absolutePath = bArr;
                }
                if (ok) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                return new ToolExecutionResult(output2, z4, bArr2, strMime, title4, (String) null, absolutePath, (String) null, false, 416, (DefaultConstructorMarker) null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$7(DshCommandSpec c) {
        String str;
        Intrinsics.checkNotNullParameter(c, "c");
        String name = c.getName();
        if (StringsKt.isBlank(c.getDescription())) {
            str = "";
        } else {
            str = ": " + c.getDescription();
        }
        return "- " + name + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstalledPlugin setPolicy$lambda$14(String $key, DshToolRisk $risk, DshToolPolicy.Setting $setting, InstalledPlugin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : null, (7039 & 256) != 0 ? it.perms : null, (7039 & DisplayBitmapLimits.MAX_THUMBNAIL_EDGE_PX) != 0 ? it.conversion : null, (7039 & 1024) != 0 ? it.note : null, (7039 & 2048) != 0 ? it.host : null, (7039 & DisplayBitmapLimits.MAX_DISPLAY_EDGE_PX) != 0 ? it.toolPolicy : DshToolPolicy.INSTANCE.withSetting(it.getToolPolicy(), $key, $risk, $setting));
    }

    public final void setPolicy(Context ctx, String fullName, final String key, final DshToolRisk risk, final DshToolPolicy.Setting setting) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(risk, "risk");
        Intrinsics.checkNotNullParameter(setting, "setting");
        PluginStore.INSTANCE.update(ctx, fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.DshAgentTools$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return DshAgentTools.setPolicy$lambda$14(key, risk, setting, (InstalledPlugin) obj);
            }
        });
        Iterable $this$filter$iv = DshToolRegistry.INSTANCE.snapshot().getTools();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            DshAgentTool it = (DshAgentTool) element$iv$iv;
            if (Intrinsics.areEqual(it.getPluginFullName(), fullName) && Intrinsics.areEqual(DshToolPolicy.INSTANCE.keyOf(it), key)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            runMemory.forget(((DshAgentTool) element$iv).getAgentName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstalledPlugin resetPolicy$lambda$17(InstalledPlugin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : null, (7039 & 256) != 0 ? it.perms : null, (7039 & DisplayBitmapLimits.MAX_THUMBNAIL_EDGE_PX) != 0 ? it.conversion : null, (7039 & 1024) != 0 ? it.note : null, (7039 & 2048) != 0 ? it.host : null, (7039 & DisplayBitmapLimits.MAX_DISPLAY_EDGE_PX) != 0 ? it.toolPolicy : MapsKt.emptyMap());
    }

    public final void resetPolicy(Context ctx, String fullName) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        PluginStore.INSTANCE.update(ctx, fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.DshAgentTools$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return DshAgentTools.resetPolicy$lambda$17((InstalledPlugin) obj);
            }
        });
        Iterable $this$filter$iv = DshToolRegistry.INSTANCE.snapshot().getTools();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            DshAgentTool it = (DshAgentTool) element$iv$iv;
            if (Intrinsics.areEqual(it.getPluginFullName(), fullName)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            DshAgentTool it2 = (DshAgentTool) element$iv;
            runMemory.forget(it2.getAgentName());
        }
    }

    private final String pluginLabel(InstalledPlugin p) {
        return p.getFullName();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String hostDownText(String label, HostResult r) {
        if (r == null) {
            return "Plugin " + label + " could not be started (not installed or not a DSH plugin).";
        }
        String state = r.getState();
        switch (state.hashCode()) {
            case -1847233470:
                if (state.equals("SKILLS")) {
                    return "Plugin " + label + " only provides skills (already imported); it has no running tools.";
                }
                break;
            case 35394935:
                if (state.equals("PENDING")) {
                    String strJoinToString$default = CollectionsKt.joinToString$default(r.getMissing(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = "unknown";
                    }
                    return "Plugin " + label + " cannot run in Omega yet: it needs services Omega does not provide (" + ((Object) strJoinToString$default) + "). Tell the user; do not retry.";
                }
                break;
            case 696544716:
                if (state.equals("BLOCKED")) {
                    String error = r.getError();
                    if (error == null) {
                        error = "blocked";
                    }
                    return "Plugin " + label + " is not supported in Omega: " + error + ". Do not retry.";
                }
                break;
        }
        String error2 = r.getError();
        if (error2 == null) {
            error2 = r.getState();
        }
        return "Plugin " + label + " failed to start: " + error2 + ". The user can see the log on the plugin page.";
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshAgentTools$firstImage$2, reason: invalid class name */
    /* JADX INFO: compiled from: DshAgentTools.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0018\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Ljava/io/File;", "kotlin.jvm.PlatformType", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshAgentTools$firstImage$2", f = "DshAgentTools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends File, ? extends byte[]>>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ JSONArray $images;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(JSONArray jSONArray, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$images = jSONArray;
            this.$ctx = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$images, this.$ctx, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, byte[]>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Pair pair;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (this.$images == null || this.$images.length() == 0) {
                        return null;
                    }
                    Context context = this.$ctx;
                    JSONArray jSONArray = this.$images;
                    try {
                        Result.Companion companion = Result.Companion;
                        File root = RootfsManager.Companion.getInstance(context).getRootfsDir().getCanonicalFile();
                        String strOptString = jSONArray.optString(0);
                        if (StringsKt.isBlank(strOptString)) {
                            pair = null;
                        } else {
                            String path = strOptString;
                            Intrinsics.checkNotNull(path);
                            File f = new File(root, StringsKt.removePrefix(path, "/")).getCanonicalFile();
                            String path2 = f.getPath();
                            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                            if (!StringsKt.startsWith$default(path2, root.getPath() + File.separator, false, 2, (Object) null) || !f.isFile() || f.length() > DshAgentTools.MAX_IMAGE_BYTES) {
                                pair = null;
                            } else {
                                DshAgentTools dshAgentTools = DshAgentTools.INSTANCE;
                                Intrinsics.checkNotNull(f);
                                pair = dshAgentTools.mime(f) == null ? null : TuplesKt.to(f, FilesKt.readBytes(f));
                            }
                        }
                        obj2 = Result.constructor-impl(pair);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj2)) {
                        return null;
                    }
                    return obj2;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object firstImage(Context ctx, JSONArray images, Continuation<? super Pair<? extends File, byte[]>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(images, ctx, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0050 A[ORIG_RETURN, RETURN] */
    public final String mime(File f) {
        String lowerCase = FilesKt.getExtension(f).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "gif":
                return "image/gif";
            case "jpg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "jpeg":
                return "image/jpeg";
            case "webp":
                return "image/webp";
            default:
                return null;
        }
    }
}
