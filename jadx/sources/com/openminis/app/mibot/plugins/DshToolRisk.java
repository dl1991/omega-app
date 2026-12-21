package com.openminis.app.mibot.plugins;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DshToolRegistry.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolRisk;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "READ", "WRITE", "EXTERNAL", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum DshToolRisk {
    READ("read"),
    WRITE("write"),
    EXTERNAL("external");

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    DshToolRisk(String wire) {
        this.wire = wire;
    }

    public final String getWire() {
        return this.wire;
    }

    /* JADX INFO: compiled from: DshToolRegistry.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolRisk$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/mibot/plugins/DshToolRisk;", "s", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DshToolRisk parse(String s) {
            DshToolRisk dshToolRisk;
            DshToolRisk[] dshToolRiskArrValues = DshToolRisk.values();
            int length = dshToolRiskArrValues.length;
            int i = 0;
            while (true) {
                dshToolRisk = null;
                if (i >= length) {
                    break;
                }
                DshToolRisk dshToolRisk2 = dshToolRiskArrValues[i];
                if (StringsKt.equals(dshToolRisk2.getWire(), s != null ? StringsKt.trim((CharSequence) s).toString() : null, true)) {
                    dshToolRisk = dshToolRisk2;
                    break;
                }
                i++;
            }
            return dshToolRisk == null ? DshToolRisk.WRITE : dshToolRisk;
        }
    }

    public static EnumEntries<DshToolRisk> getEntries() {
        return $ENTRIES;
    }
}
