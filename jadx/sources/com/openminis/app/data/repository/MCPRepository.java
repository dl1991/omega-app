package com.openminis.app.data.repository;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.mcp.oauth.MCPOAuthConfig;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.ui.chat.ToolTextTail;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MCPRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0007\u0018\u0000 E2\u00020\u0001:\u0003EFGB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0018\u0010\u001e\u001a\u00020\u001b2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0018\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002J\u0017\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020$H\u0002¢\u0006\u0002\u0010'J\u0010\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020\tH\u0002J\u001c\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0+2\u0006\u0010,\u001a\u00020$H\u0002J\u000e\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\tJ\u000e\u0010/\u001a\u0002002\u0006\u0010.\u001a\u00020\tJ\u000e\u00101\u001a\u0002002\u0006\u0010.\u001a\u00020\tJ\u000e\u00102\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\"J\u0016\u00104\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\"2\u0006\u00105\u001a\u000200J\u000e\u00106\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\"J\u0016\u00107\u001a\u0002002\u0006\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020\"J\u001e\u0010:\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\"2\u0006\u00108\u001a\u00020\"2\u0006\u00105\u001a\u000200J\u000e\u0010;\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\"J\u0016\u0010<\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\"2\u0006\u0010>\u001a\u00020\"J\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010@\u001a\u00020\"J\u000e\u0010A\u001a\u00020&2\u0006\u0010@\u001a\u00020\"J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010C\u001a\u00020$H\u0002J\u0010\u0010D\u001a\u0004\u0018\u00010\"2\u0006\u00109\u001a\u00020\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017¨\u0006H"}, d2 = {"Lcom/openminis/app/data/repository/MCPRepository;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "_servers", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/data/repository/MCPRepository$MCPServerConfig;", "servers", "Lkotlinx/coroutines/flow/StateFlow;", "getServers", "()Lkotlinx/coroutines/flow/StateFlow;", "db", "Landroid/database/sqlite/SQLiteDatabase;", "getDb", "()Landroid/database/sqlite/SQLiteDatabase;", "db$delegate", "Lkotlin/Lazy;", "mcpDir", "Ljava/io/File;", "getMcpDir", "()Ljava/io/File;", "serversFile", "getServersFile", "load", "", "reloadFromDisk", "readServersFile", "save", "list", "parseEntry", HintConstants.AUTOFILL_HINT_NAME, "", "entry", "Lorg/json/JSONObject;", "parseStartupTimeout", "", "(Lorg/json/JSONObject;)Ljava/lang/Integer;", "entryToJson", "s", "stringMap", "", "obj", "exportServerJSON", "server", "add", "", "update", "delete", "id", "setEnabled", "enabled", "toggle", "isEnabledForSession", "mcpId", "sessionId", "setSessionOverride", "clearSessionOverrides", "renameSessionOverrides", "fromDraft", "toReal", "importJSON", "text", "previewImport", "parseImportRoot", "root", "mcpPromptFragment", "Companion", "MCPServerConfig", "McpDbHelper", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MCPRepository {
    private static final String DB_NAME = "mcp.db";
    private static final int DB_VERSION = 1;
    private static final int MAX_MCPS_IN_PROMPT = 20;
    private static final int MAX_NOTE_LENGTH = 200;
    private static final String TAG = "MCPRepository";
    private final MutableStateFlow<List<MCPServerConfig>> _servers;
    private final Context context;

    /* JADX INFO: renamed from: db$delegate, reason: from kotlin metadata */
    private final Lazy db;
    private final StateFlow<List<MCPServerConfig>> servers;
    public static final int $stable = 8;

    public MCPRepository(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this._servers = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.servers = FlowKt.asStateFlow(this._servers);
        this.db = LazyKt.lazy(new Function0() { // from class: com.openminis.app.data.repository.MCPRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MCPRepository.db_delegate$lambda$0(this.f$0);
            }
        });
        load();
    }

    /* JADX INFO: compiled from: MCPRepository.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u0015\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u00106\u001a\u00020\u0013HÆ\u0003J¤\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020\u00062\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\u000fHÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b)\u0010\u001aR\u0011\u0010*\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b+\u0010\u0017¨\u0006="}, d2 = {"Lcom/openminis/app/data/repository/MCPRepository$MCPServerConfig;", "", "id", "", AppsAfterTask.KEY_NOTE, "enabled", "", ImagesContract.URL, "headers", "", DshToolRegistry.COMMAND_TOOL, "args", "", "env", "startupTimeoutSeconds", "", "oauth", "Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;", "createdAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Integer;Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;J)V", "getId", "()Ljava/lang/String;", "getNote", "getEnabled", "()Z", "getUrl", "getHeaders", "()Ljava/util/Map;", "getCommand", "getArgs", "()Ljava/util/List;", "getEnv", "getStartupTimeoutSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOauth", "()Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;", "getCreatedAt", "()J", "isStdio", "transportSummary", "getTransportSummary", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Integer;Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;J)Lcom/openminis/app/data/repository/MCPRepository$MCPServerConfig;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MCPServerConfig {
        public static final int $stable = 8;
        private final List<String> args;
        private final String command;
        private final long createdAt;
        private final boolean enabled;
        private final Map<String, String> env;
        private final Map<String, String> headers;
        private final String id;
        private final String note;
        private final MCPOAuthConfig oauth;
        private final Integer startupTimeoutSeconds;
        private final String url;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MCPServerConfig copy$default(MCPServerConfig mCPServerConfig, String str, String str2, boolean z, String str3, Map map, String str4, List list, Map map2, Integer num, MCPOAuthConfig mCPOAuthConfig, long j, int i, Object obj) {
            return mCPServerConfig.copy((i & 1) != 0 ? mCPServerConfig.id : str, (i & 2) != 0 ? mCPServerConfig.note : str2, (i & 4) != 0 ? mCPServerConfig.enabled : z, (i & 8) != 0 ? mCPServerConfig.url : str3, (i & 16) != 0 ? mCPServerConfig.headers : map, (i & 32) != 0 ? mCPServerConfig.command : str4, (i & 64) != 0 ? mCPServerConfig.args : list, (i & 128) != 0 ? mCPServerConfig.env : map2, (i & 256) != 0 ? mCPServerConfig.startupTimeoutSeconds : num, (i & 512) != 0 ? mCPServerConfig.oauth : mCPOAuthConfig, (i & 1024) != 0 ? mCPServerConfig.createdAt : j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final MCPOAuthConfig getOauth() {
            return this.oauth;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final Map<String, String> component5() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCommand() {
            return this.command;
        }

        public final List<String> component7() {
            return this.args;
        }

        public final Map<String, String> component8() {
            return this.env;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Integer getStartupTimeoutSeconds() {
            return this.startupTimeoutSeconds;
        }

        public final MCPServerConfig copy(String id, String note, boolean enabled, String url, Map<String, String> headers, String command, List<String> args, Map<String, String> env, Integer startupTimeoutSeconds, MCPOAuthConfig oauth, long createdAt) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(env, "env");
            return new MCPServerConfig(id, note, enabled, url, headers, command, args, env, startupTimeoutSeconds, oauth, createdAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MCPServerConfig)) {
                return false;
            }
            MCPServerConfig mCPServerConfig = (MCPServerConfig) other;
            return Intrinsics.areEqual(this.id, mCPServerConfig.id) && Intrinsics.areEqual(this.note, mCPServerConfig.note) && this.enabled == mCPServerConfig.enabled && Intrinsics.areEqual(this.url, mCPServerConfig.url) && Intrinsics.areEqual(this.headers, mCPServerConfig.headers) && Intrinsics.areEqual(this.command, mCPServerConfig.command) && Intrinsics.areEqual(this.args, mCPServerConfig.args) && Intrinsics.areEqual(this.env, mCPServerConfig.env) && Intrinsics.areEqual(this.startupTimeoutSeconds, mCPServerConfig.startupTimeoutSeconds) && Intrinsics.areEqual(this.oauth, mCPServerConfig.oauth) && this.createdAt == mCPServerConfig.createdAt;
        }

        public int hashCode() {
            return (((((((((((((((((((this.id.hashCode() * 31) + (this.note == null ? 0 : this.note.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31) + (this.url == null ? 0 : this.url.hashCode())) * 31) + this.headers.hashCode()) * 31) + (this.command == null ? 0 : this.command.hashCode())) * 31) + this.args.hashCode()) * 31) + this.env.hashCode()) * 31) + (this.startupTimeoutSeconds == null ? 0 : this.startupTimeoutSeconds.hashCode())) * 31) + (this.oauth != null ? this.oauth.hashCode() : 0)) * 31) + Long.hashCode(this.createdAt);
        }

        public String toString() {
            return "MCPServerConfig(id=" + this.id + ", note=" + this.note + ", enabled=" + this.enabled + ", url=" + this.url + ", headers=" + this.headers + ", command=" + this.command + ", args=" + this.args + ", env=" + this.env + ", startupTimeoutSeconds=" + this.startupTimeoutSeconds + ", oauth=" + this.oauth + ", createdAt=" + this.createdAt + ")";
        }

        public MCPServerConfig(String id, String note, boolean enabled, String url, Map<String, String> headers, String command, List<String> args, Map<String, String> env, Integer startupTimeoutSeconds, MCPOAuthConfig oauth, long createdAt) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(env, "env");
            this.id = id;
            this.note = note;
            this.enabled = enabled;
            this.url = url;
            this.headers = headers;
            this.command = command;
            this.args = args;
            this.env = env;
            this.startupTimeoutSeconds = startupTimeoutSeconds;
            this.oauth = oauth;
            this.createdAt = createdAt;
        }

        public /* synthetic */ MCPServerConfig(String str, String str2, boolean z, String str3, Map map, String str4, List list, Map map2, Integer num, MCPOAuthConfig mCPOAuthConfig, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? MapsKt.emptyMap() : map, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? CollectionsKt.emptyList() : list, (i & 128) != 0 ? MapsKt.emptyMap() : map2, (i & 256) != 0 ? null : num, (i & 512) == 0 ? mCPOAuthConfig : null, (i & 1024) != 0 ? System.currentTimeMillis() : j);
        }

        public final String getId() {
            return this.id;
        }

        public final String getNote() {
            return this.note;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final String getUrl() {
            return this.url;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final String getCommand() {
            return this.command;
        }

        public final List<String> getArgs() {
            return this.args;
        }

        public final Map<String, String> getEnv() {
            return this.env;
        }

        public final Integer getStartupTimeoutSeconds() {
            return this.startupTimeoutSeconds;
        }

        public final MCPOAuthConfig getOauth() {
            return this.oauth;
        }

        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final boolean isStdio() {
            String str = this.command;
            return !(str == null || StringsKt.isBlank(str));
        }

        public final String getTransportSummary() {
            if (isStdio()) {
                return StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(this.command), (Iterable) this.args), StringUtils.SPACE, null, null, 0, null, null, 62, null)).toString();
            }
            String str = this.url;
            return str == null ? "" : str;
        }
    }

    public final StateFlow<List<MCPServerConfig>> getServers() {
        return this.servers;
    }

    private final SQLiteDatabase getDb() {
        Object value = this.db.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SQLiteDatabase) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SQLiteDatabase db_delegate$lambda$0(MCPRepository this$0) {
        return new McpDbHelper(this$0.context).getWritableDatabase();
    }

    private final File getMcpDir() {
        return new File(this.context.getFilesDir(), "minis-global/mcp-servers");
    }

    private final File getServersFile() {
        return new File(getMcpDir(), "servers.json");
    }

    public final void load() {
        this._servers.setValue(readServersFile());
    }

    public final void reloadFromDisk() {
        load();
    }

    private final List<MCPServerConfig> readServersFile() throws JSONException {
        File file = getServersFile();
        if (!file.exists()) {
            return CollectionsKt.emptyList();
        }
        try {
            String text = FilesKt.readText$default(file, null, 1, null);
            if (StringsKt.isBlank(text)) {
                return CollectionsKt.emptyList();
            }
            try {
                JSONObject root = new JSONObject(text);
                JSONObject obj = root.optJSONObject("mcpServers");
                if (obj == null) {
                    return CollectionsKt.emptyList();
                }
                List out = new ArrayList();
                boolean needsPersist = false;
                long now = System.currentTimeMillis();
                int idx = 0;
                Iterator<String> itKeys = obj.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String name = itKeys.next();
                    JSONObject entry = obj.optJSONObject(name);
                    if (entry != null) {
                        Intrinsics.checkNotNull(name);
                        MCPServerConfig parsed = parseEntry(name, entry);
                        if (!entry.has("createdAt")) {
                            needsPersist = true;
                            out.add(MCPServerConfig.copy$default(parsed, null, null, false, null, null, null, null, null, null, null, now - ((long) (idx + 1)), 1023, null));
                        } else {
                            out.add(parsed);
                        }
                        idx++;
                    }
                }
                List $this$sortedByDescending$iv = out;
                List<MCPServerConfig> listSortedWith = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.data.repository.MCPRepository$readServersFile$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        MCPRepository.MCPServerConfig it = (MCPRepository.MCPServerConfig) t2;
                        MCPRepository.MCPServerConfig it2 = (MCPRepository.MCPServerConfig) t;
                        return ComparisonsKt.compareValues(Long.valueOf(it.getCreatedAt()), Long.valueOf(it2.getCreatedAt()));
                    }
                });
                if (needsPersist) {
                    save(listSortedWith);
                }
                return listSortedWith;
            } catch (Exception e) {
                Log.w(TAG, "servers.json is not valid JSON: " + e.getMessage());
                return CollectionsKt.emptyList();
            }
        } catch (Exception e2) {
            Log.w(TAG, "Failed to read servers.json: " + e2.getMessage());
            return CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void save$default(MCPRepository mCPRepository, List list, int i, Object obj) throws JSONException {
        if ((i & 1) != 0) {
            list = (List) mCPRepository._servers.getValue();
        }
        mCPRepository.save(list);
    }

    private final void save(List<MCPServerConfig> list) throws JSONException {
        getMcpDir().mkdirs();
        JSONObject mcpServers = new JSONObject();
        for (MCPServerConfig s : list) {
            mcpServers.put(s.getId(), entryToJson(s));
        }
        JSONObject root = new JSONObject().put("mcpServers", mcpServers);
        try {
            File serversFile = getServersFile();
            String string = root.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(serversFile, string, null, 2, null);
        } catch (Exception e) {
            Log.e(TAG, "Failed to write servers.json: " + e.getMessage());
        }
    }

    private final MCPServerConfig parseEntry(String name, JSONObject entry) {
        boolean enabled;
        Map<String, String> mapEmptyMap;
        Map<String, String> mapEmptyMap2;
        List args;
        if (entry.has("enabled")) {
            enabled = entry.optBoolean("enabled", true);
        } else {
            enabled = (entry.has(UiStates.DISABLED) && entry.optBoolean(UiStates.DISABLED, false)) ? false : true;
        }
        JSONObject it = entry.optJSONObject("headers");
        if (it == null || (mapEmptyMap = stringMap(it)) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map<String, String> map = mapEmptyMap;
        JSONObject it2 = entry.optJSONObject("env");
        if (it2 == null || (mapEmptyMap2 = stringMap(it2)) == null) {
            mapEmptyMap2 = MapsKt.emptyMap();
        }
        Map<String, String> map2 = mapEmptyMap2;
        JSONArray arr = entry.optJSONArray("args");
        if (arr != null) {
            Iterable $this$map$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it3 = $this$map$iv.iterator();
            while (it3.hasNext()) {
                int item$iv$iv = ((IntIterator) it3).nextInt();
                destination$iv$iv.add(arr.optString(item$iv$iv));
            }
            args = (List) destination$iv$iv;
        } else {
            args = CollectionsKt.emptyList();
        }
        String strOptString = entry.optString(AppsAfterTask.KEY_NOTE, "");
        String str = null;
        if (StringsKt.isBlank(strOptString)) {
            strOptString = null;
        }
        String note = strOptString;
        long createdAt = entry.optLong("createdAt", System.currentTimeMillis());
        String strOptString2 = entry.optString(ImagesContract.URL, "");
        if (StringsKt.isBlank(strOptString2)) {
            strOptString2 = null;
        }
        String str2 = strOptString2;
        String strOptString3 = entry.optString(DshToolRegistry.COMMAND_TOOL, "");
        if (!StringsKt.isBlank(strOptString3)) {
            str = strOptString3;
        }
        return new MCPServerConfig(name, note, enabled, str2, map, str, args, map2, parseStartupTimeout(entry), MCPOAuthConfig.INSTANCE.fromJson(entry.optJSONObject("oauth")), createdAt);
    }

    private final Integer parseStartupTimeout(JSONObject entry) throws JSONException {
        Integer intOrNull;
        List<String> keys = CollectionsKt.listOf((Object[]) new String[]{"startupTimeoutSeconds", "startup_timeout_sec", "startupTimeout", "handshakeTimeout", "initializeTimeout"});
        for (String key : keys) {
            if (entry.has(key) && !entry.isNull(key)) {
                Object raw = entry.get(key);
                if (raw instanceof Number) {
                    return Integer.valueOf(((Number) raw).intValue());
                }
                if ((raw instanceof String) && (intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) raw).toString())) != null) {
                    int it = intOrNull.intValue();
                    return Integer.valueOf(it);
                }
            }
        }
        return null;
    }

    private final JSONObject entryToJson(MCPServerConfig s) throws JSONException {
        JSONObject o = new JSONObject();
        if (s.isStdio()) {
            o.put(DshToolRegistry.COMMAND_TOOL, s.getCommand());
            if (!s.getArgs().isEmpty()) {
                o.put("args", new JSONArray((Collection) s.getArgs()));
            }
            if (!s.getEnv().isEmpty()) {
                o.put("env", new JSONObject(s.getEnv()));
            }
            Integer startupTimeoutSeconds = s.getStartupTimeoutSeconds();
            if (startupTimeoutSeconds != null) {
                o.put("startupTimeoutSeconds", startupTimeoutSeconds.intValue());
            }
        } else {
            String url = s.getUrl();
            if (!(url == null || StringsKt.isBlank(url))) {
                o.put(ImagesContract.URL, s.getUrl());
                if (!s.getHeaders().isEmpty()) {
                    o.put("headers", new JSONObject(s.getHeaders()));
                }
                MCPOAuthConfig it = s.getOauth();
                if (it != null) {
                    if (!(it.isConfigured() || it.isDynamic())) {
                        it = null;
                    }
                    if (it != null) {
                        o.put("oauth", it.toJson());
                    }
                }
            }
        }
        String it2 = s.getNote();
        if (it2 != null) {
            String it3 = StringsKt.isBlank(it2) ? null : it2;
            if (it3 != null) {
                o.put(AppsAfterTask.KEY_NOTE, it3);
            }
        }
        o.put("enabled", s.getEnabled());
        o.put("createdAt", s.getCreatedAt());
        return o;
    }

    private final Map<String, String> stringMap(JSONObject obj) {
        LinkedHashMap out = new LinkedHashMap();
        Iterator<String> itKeys = obj.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String k = itKeys.next();
            out.put(k, obj.optString(k, ""));
        }
        return out;
    }

    public final String exportServerJSON(MCPServerConfig server) throws JSONException {
        Intrinsics.checkNotNullParameter(server, "server");
        JSONObject mcpServers = new JSONObject().put(server.getId(), entryToJson(server));
        String string = new JSONObject().put("mcpServers", mcpServers).toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean add(MCPServerConfig server) throws JSONException {
        Intrinsics.checkNotNullParameter(server, "server");
        if (StringsKt.isBlank(server.getId())) {
            return false;
        }
        MutableStateFlow<List<MCPServerConfig>> mutableStateFlow = this._servers;
        Iterable $this$filter$iv = this._servers.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            MCPServerConfig it = (MCPServerConfig) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), server.getId())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        mutableStateFlow.setValue(CollectionsKt.plus((Collection<? extends MCPServerConfig>) destination$iv$iv, server));
        save$default(this, null, 1, null);
        Log.i(TAG, "Added MCP server: " + server.getId());
        return true;
    }

    public final boolean update(MCPServerConfig server) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(server, "server");
        Iterable $this$none$iv = this._servers.getValue();
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    if (Intrinsics.areEqual(((MCPServerConfig) element$iv).getId(), server.getId())) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            return false;
        }
        MutableStateFlow<List<MCPServerConfig>> mutableStateFlow = this._servers;
        Iterable $this$map$iv = this._servers.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            MCPServerConfig it2 = (MCPServerConfig) item$iv$iv;
            if (Intrinsics.areEqual(it2.getId(), server.getId())) {
                it2 = server;
            }
            destination$iv$iv.add(it2);
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
        save$default(this, null, 1, null);
        return true;
    }

    public final void delete(String id) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        getDb().execSQL("DELETE FROM mcp_session_overrides WHERE mcp_id=?", new String[]{id});
        MutableStateFlow<List<MCPServerConfig>> mutableStateFlow = this._servers;
        Iterable $this$filter$iv = this._servers.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            MCPServerConfig it = (MCPServerConfig) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
        save$default(this, null, 1, null);
        Log.i(TAG, "Deleted MCP server: " + id);
    }

    public final void setEnabled(String id, boolean enabled) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        MutableStateFlow<List<MCPServerConfig>> mutableStateFlow = this._servers;
        Iterable $this$map$iv = this._servers.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            MCPServerConfig it = (MCPServerConfig) item$iv$iv;
            destination$iv$iv.add(Intrinsics.areEqual(it.getId(), id) ? MCPServerConfig.copy$default(it, null, null, enabled, null, null, null, null, null, null, null, 0L, 2043, null) : it);
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
        save$default(this, null, 1, null);
    }

    public final void toggle(String id) throws JSONException {
        Object next;
        MCPServerConfig it;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it2 = this._servers.getValue().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            } else {
                next = it2.next();
                it = (MCPServerConfig) next;
            }
        } while (!Intrinsics.areEqual(it.getId(), id));
        MCPServerConfig current = (MCPServerConfig) next;
        if (current == null) {
            return;
        }
        setEnabled(id, !current.getEnabled());
    }

    public final boolean isEnabledForSession(String mcpId, String sessionId) {
        Intrinsics.checkNotNullParameter(mcpId, "mcpId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Cursor cursor = getDb().rawQuery("SELECT is_enabled FROM mcp_session_overrides WHERE session_id=? AND mcp_id=?", new String[]{sessionId, mcpId});
        Intrinsics.checkNotNullExpressionValue(cursor, "rawQuery(...)");
        Object obj = null;
        Boolean override = cursor.moveToFirst() ? Boolean.valueOf(cursor.getInt(0) == 1) : null;
        cursor.close();
        if (override != null) {
            return override.booleanValue();
        }
        for (Object obj2 : this._servers.getValue()) {
            MCPServerConfig it = (MCPServerConfig) obj2;
            if (Intrinsics.areEqual(it.getId(), mcpId)) {
                obj = obj2;
                break;
            }
        }
        MCPServerConfig mCPServerConfig = (MCPServerConfig) obj;
        if (mCPServerConfig != null) {
            return mCPServerConfig.getEnabled();
        }
        return false;
    }

    public final void setSessionOverride(String sessionId, String mcpId, boolean enabled) {
        Object next;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(mcpId, "mcpId");
        Iterator<T> it = this._servers.getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((MCPServerConfig) next).getId(), mcpId));
        MCPServerConfig mCPServerConfig = (MCPServerConfig) next;
        Boolean boolValueOf = mCPServerConfig != null ? Boolean.valueOf(mCPServerConfig.getEnabled()) : null;
        if (boolValueOf != null && Intrinsics.areEqual(Boolean.valueOf(enabled), boolValueOf)) {
            getDb().execSQL("DELETE FROM mcp_session_overrides WHERE session_id=? AND mcp_id=?", new String[]{sessionId, mcpId});
        } else {
            getDb().execSQL("INSERT OR REPLACE INTO mcp_session_overrides (session_id, mcp_id, is_enabled) VALUES (?, ?, ?)", new Object[]{sessionId, mcpId, Integer.valueOf(enabled ? 1 : 0)});
        }
    }

    public final void clearSessionOverrides(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        getDb().execSQL("DELETE FROM mcp_session_overrides WHERE session_id=?", new String[]{sessionId});
    }

    public final void renameSessionOverrides(String fromDraft, String toReal) {
        Intrinsics.checkNotNullParameter(fromDraft, "fromDraft");
        Intrinsics.checkNotNullParameter(toReal, "toReal");
        if (Intrinsics.areEqual(fromDraft, toReal)) {
            return;
        }
        getDb().execSQL("UPDATE OR REPLACE mcp_session_overrides SET session_id=? WHERE session_id=?", new Object[]{toReal, fromDraft});
    }

    public final List<MCPServerConfig> importJSON(String text) throws JSONException {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            JSONObject root = new JSONObject(StringsKt.trim((CharSequence) text).toString());
            List<MCPServerConfig> importRoot = parseImportRoot(root);
            if (importRoot.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            List<MCPServerConfig> $this$mapTo$iv = importRoot;
            Collection destination$iv = new HashSet();
            for (Object item$iv : $this$mapTo$iv) {
                MCPServerConfig it = (MCPServerConfig) item$iv;
                destination$iv.add(it.getId());
            }
            HashSet incomingIds = (HashSet) destination$iv;
            MutableStateFlow<List<MCPServerConfig>> mutableStateFlow = this._servers;
            Iterable $this$filter$iv = this._servers.getValue();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                MCPServerConfig it2 = (MCPServerConfig) element$iv$iv;
                JSONObject root2 = root;
                if (!incomingIds.contains(it2.getId())) {
                    destination$iv$iv.add(element$iv$iv);
                }
                root = root2;
            }
            mutableStateFlow.setValue(CollectionsKt.plus(destination$iv$iv, (Iterable) importRoot));
            MutableStateFlow<List<MCPServerConfig>> mutableStateFlow2 = this._servers;
            Iterable $this$sortedByDescending$iv = this._servers.getValue();
            mutableStateFlow2.setValue(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.data.repository.MCPRepository$importJSON$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    MCPRepository.MCPServerConfig it3 = (MCPRepository.MCPServerConfig) t2;
                    MCPRepository.MCPServerConfig it4 = (MCPRepository.MCPServerConfig) t;
                    return ComparisonsKt.compareValues(Long.valueOf(it3.getCreatedAt()), Long.valueOf(it4.getCreatedAt()));
                }
            }));
            save$default(this, null, 1, null);
            Log.i(TAG, "Imported " + importRoot.size() + " MCP server(s)");
            return importRoot;
        } catch (Exception e) {
            Log.w(TAG, "importJSON: not valid JSON: " + e.getMessage());
            return CollectionsKt.emptyList();
        }
    }

    public final int previewImport(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            JSONObject root = new JSONObject(StringsKt.trim((CharSequence) text).toString());
            return parseImportRoot(root).size();
        } catch (Exception e) {
            return 0;
        }
    }

    private final List<MCPServerConfig> parseImportRoot(JSONObject root) {
        final JSONObject obj = root.optJSONObject("mcpServers");
        if (obj != null) {
            Iterator<String> itKeys = obj.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            return SequencesKt.toList(SequencesKt.mapNotNull(SequencesKt.asSequence(itKeys), new Function1() { // from class: com.openminis.app.data.repository.MCPRepository$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MCPRepository.parseImportRoot$lambda$28$lambda$27(obj, this, (String) obj2);
                }
            }));
        }
        if (root.has(DshToolRegistry.COMMAND_TOOL) || root.has(ImagesContract.URL)) {
            String strOptString = root.optString(HintConstants.AUTOFILL_HINT_NAME, "");
            if (StringsKt.isBlank(strOptString)) {
                strOptString = "imported-mcp";
            }
            String name = strOptString;
            Intrinsics.checkNotNull(name);
            return CollectionsKt.listOf(parseEntry(name, root));
        }
        List out = new ArrayList();
        Iterator<String> itKeys2 = root.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
        while (itKeys2.hasNext()) {
            String name2 = itKeys2.next();
            JSONObject entry = root.optJSONObject(name2);
            if (entry != null && (entry.has(DshToolRegistry.COMMAND_TOOL) || entry.has(ImagesContract.URL))) {
                Intrinsics.checkNotNull(name2);
                out.add(parseEntry(name2, entry));
            }
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MCPServerConfig parseImportRoot$lambda$28$lambda$27(JSONObject $obj, MCPRepository this$0, String name) {
        JSONObject it = $obj.optJSONObject(name);
        if (it == null) {
            return null;
        }
        Intrinsics.checkNotNull(name);
        return this$0.parseEntry(name, it);
    }

    public final String mcpPromptFragment(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Iterable $this$filter$iv = this._servers.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            MCPServerConfig it = (MCPServerConfig) element$iv$iv;
            if (isEnabledForSession(it.getId(), sessionId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        List enabled = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.data.repository.MCPRepository$mcpPromptFragment$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                MCPRepository.MCPServerConfig it2 = (MCPRepository.MCPServerConfig) t2;
                MCPRepository.MCPServerConfig it3 = (MCPRepository.MCPServerConfig) t;
                return ComparisonsKt.compareValues(Long.valueOf(it2.getCreatedAt()), Long.valueOf(it3.getCreatedAt()));
            }
        });
        if (enabled.isEmpty()) {
            return null;
        }
        List<MCPServerConfig> selected = CollectionsKt.take(enabled, 20);
        StringBuilder $this$mcpPromptFragment_u24lambda_u2432 = new StringBuilder();
        $this$mcpPromptFragment_u24lambda_u2432.append("Available MCP Servers (use omega-mcp-cli to discover and call):\n");
        for (MCPServerConfig s : selected) {
            String note = s.getNote();
            if (note == null) {
                note = "";
            }
            if (note.length() > 200) {
                String strSubstring = note.substring(0, 200);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                note = strSubstring + ToolTextTail.ELLIPSIS;
            }
            $this$mcpPromptFragment_u24lambda_u2432.append("- ").append(s.getId());
            if (!StringsKt.isBlank(note)) {
                $this$mcpPromptFragment_u24lambda_u2432.append(": ").append(note);
            }
            $this$mcpPromptFragment_u24lambda_u2432.append(StringUtils.LF);
        }
        $this$mcpPromptFragment_u24lambda_u2432.append(StringUtils.LF);
        $this$mcpPromptFragment_u24lambda_u2432.append("To use: run `omega-mcp-cli tools <server>` to see available tools,\n");
        $this$mcpPromptFragment_u24lambda_u2432.append("then `omega-mcp-cli call <server> <tool> [args]` to invoke.\n");
        $this$mcpPromptFragment_u24lambda_u2432.append("When adding or modifying an MCP server config (via omega-mcp-cli add / the UI), use $$VARNAME in env/headers/url values as a placeholder resolved at runtime from the system/App environment variables — do not hardcode secrets; reference an existing App environment variable as $$NAME.");
        return $this$mcpPromptFragment_u24lambda_u2432.toString();
    }

    /* JADX INFO: compiled from: MCPRepository.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/data/repository/MCPRepository$McpDbHelper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onCreate", "", "db", "Landroid/database/sqlite/SQLiteDatabase;", "onUpgrade", "oldVersion", "", "newVersion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class McpDbHelper extends SQLiteOpenHelper {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public McpDbHelper(Context context) {
            super(context, MCPRepository.DB_NAME, (SQLiteDatabase.CursorFactory) null, 1);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("\n                CREATE TABLE mcp_session_overrides (\n                    session_id TEXT NOT NULL,\n                    mcp_id TEXT NOT NULL,\n                    is_enabled INTEGER NOT NULL,\n                    PRIMARY KEY (session_id, mcp_id)\n                )\n            ");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db, "db");
        }
    }
}
