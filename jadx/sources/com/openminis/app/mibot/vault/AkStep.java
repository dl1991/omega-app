package com.openminis.app.mibot.vault;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: AutoKeyCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mibot/vault/AkStep;", "", "zh", "", "en", "budgetMs", "", "checklist", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JI)V", "getZh", "()Ljava/lang/String;", "getEn", "getBudgetMs", "()J", "getChecklist", "()I", "OPEN", "CHALLENGE", "LOGIN", "NAV", "CREATE", "FILL", "CONFIRM", "READ", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum AkStep {
    OPEN("打开页面", "Open page", 20000, 0),
    CHALLENGE("页面安全检查", "Security check", 20000, 0),
    LOGIN("登录", "Sign in", 30000, 1),
    NAV("打开 Key 页", "Open key page", 20000, 2),
    CREATE("新建 Key", "Create key", 15000, 3),
    FILL("填写名称", "Name the key", 8000, 3),
    CONFIRM("确认创建", "Confirm", 15000, 3),
    READ("读取 Key", "Read key", 20000, 4);

    private final long budgetMs;
    private final int checklist;
    private final String en;
    private final String zh;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> CHECKLIST = CollectionsKt.listOf((Object[]) new String[]{"打开页面", "登录", "打开 Key 页", "新建 Key", "读取 Key"});

    AkStep(String zh, String en, long budgetMs, int checklist) {
        this.zh = zh;
        this.en = en;
        this.budgetMs = budgetMs;
        this.checklist = checklist;
    }

    public final long getBudgetMs() {
        return this.budgetMs;
    }

    public final int getChecklist() {
        return this.checklist;
    }

    public final String getEn() {
        return this.en;
    }

    public final String getZh() {
        return this.zh;
    }

    /* JADX INFO: compiled from: AutoKeyCore.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/mibot/vault/AkStep$Companion;", "", "<init>", "()V", "CHECKLIST", "", "", "getCHECKLIST", "()Ljava/util/List;", "budgets", "", "Lcom/openminis/app/mibot/vault/AkStep;", "", "recipe", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getCHECKLIST() {
            return AkStep.CHECKLIST;
        }

        public final Map<AkStep, Long> budgets(JSONObject recipe) {
            int i;
            long budgetMs;
            JSONObject o = recipe != null ? recipe.optJSONObject("budgets") : null;
            AkStep[] akStepArrValues = AkStep.values();
            LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(akStepArrValues.length), 16));
            int length = akStepArrValues.length;
            int i2 = 0;
            while (i2 < length) {
                AkStep akStep = akStepArrValues[i2];
                LinkedHashMap linkedHashMap = result$iv;
                if (o != null) {
                    String lowerCase = akStep.name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i = i2;
                    Long lValueOf = Long.valueOf(o.optLong(lowerCase, 0L));
                    long it = lValueOf.longValue();
                    if (!(it > 0)) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        budgetMs = lValueOf.longValue();
                    }
                    linkedHashMap.put(akStep, Long.valueOf(budgetMs));
                    i2 = i + 1;
                } else {
                    i = i2;
                }
                budgetMs = akStep.getBudgetMs();
                linkedHashMap.put(akStep, Long.valueOf(budgetMs));
                i2 = i + 1;
            }
            return result$iv;
        }
    }

    public static EnumEntries<AkStep> getEntries() {
        return $ENTRIES;
    }
}
