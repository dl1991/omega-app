package com.openminis.app.sandbox;

import android.content.Context;
import android.content.SharedPreferences;
import com.openminis.app.config.readable.ReadableCore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ContainerDns.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005!\"#$%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u0017\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/openminis/app/sandbox/ContainerDns;", "", "<init>", "()V", "PREFS", "", "KEY_MODE", "KEY_SERVERS", "RESOLVER_MAX_SERVERS", "", "parse", "Lcom/openminis/app/sandbox/ContainerDns$ParseResult;", "raw", "isValidServer", "", "s", "isValidIpv4", "isValidIpv6", "plan", "Lcom/openminis/app/sandbox/ContainerDns$Plan;", "mode", "Lcom/openminis/app/sandbox/ContainerDns$DnsMode;", "rawServers", "customResolvConf", "servers", "", "normalize", "prefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "save", "", "DnsMode", "ParseResult", "Plan", "Store", "PrefsStore", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContainerDns {
    public static final int $stable = 0;
    public static final ContainerDns INSTANCE = new ContainerDns();
    public static final String KEY_MODE = "network.dnsMode";
    public static final String KEY_SERVERS = "network.dnsCustomServers";
    public static final String PREFS = "container_network";
    public static final int RESOLVER_MAX_SERVERS = 3;

    /* JADX INFO: compiled from: ContainerDns.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/openminis/app/sandbox/ContainerDns$Store;", "", "mode", "Lcom/openminis/app/sandbox/ContainerDns$DnsMode;", "rawServers", "", "save", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Store {
        DnsMode mode();

        String rawServers();

        void save(DnsMode mode, String rawServers);
    }

    private ContainerDns() {
    }

    /* JADX INFO: compiled from: ContainerDns.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/sandbox/ContainerDns$DnsMode;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "AUTO", "CUSTOM", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum DnsMode {
        AUTO(DebugKt.DEBUG_PROPERTY_VALUE_AUTO),
        CUSTOM("custom");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        DnsMode(String wire) {
            this.wire = wire;
        }

        public final String getWire() {
            return this.wire;
        }

        /* JADX INFO: compiled from: ContainerDns.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/sandbox/ContainerDns$DnsMode$Companion;", "", "<init>", "()V", "fromWire", "Lcom/openminis/app/sandbox/ContainerDns$DnsMode;", "raw", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final DnsMode fromWire(String raw) {
                DnsMode dnsMode;
                String string;
                DnsMode[] dnsModeArrValues = DnsMode.values();
                int length = dnsModeArrValues.length;
                int i = 0;
                while (true) {
                    dnsMode = null;
                    lowerCase = null;
                    String lowerCase = null;
                    if (i >= length) {
                        break;
                    }
                    DnsMode dnsMode2 = dnsModeArrValues[i];
                    String wire = dnsMode2.getWire();
                    if (raw != null && (string = StringsKt.trim((CharSequence) raw).toString()) != null) {
                        lowerCase = string.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    if (Intrinsics.areEqual(wire, lowerCase)) {
                        dnsMode = dnsMode2;
                        break;
                    }
                    i++;
                }
                return dnsMode == null ? DnsMode.AUTO : dnsMode;
            }
        }

        public static EnumEntries<DnsMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ContainerDns.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/sandbox/ContainerDns$ParseResult;", "", "servers", "", "", "invalid", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getServers", "()Ljava/util/List;", "getInvalid", "isValid", "", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ParseResult {
        public static final int $stable = 8;
        private final List<String> invalid;
        private final List<String> servers;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ParseResult copy$default(ParseResult parseResult, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = parseResult.servers;
            }
            if ((i & 2) != 0) {
                list2 = parseResult.invalid;
            }
            return parseResult.copy(list, list2);
        }

        public final List<String> component1() {
            return this.servers;
        }

        public final List<String> component2() {
            return this.invalid;
        }

        public final ParseResult copy(List<String> servers, List<String> invalid) {
            Intrinsics.checkNotNullParameter(servers, "servers");
            Intrinsics.checkNotNullParameter(invalid, "invalid");
            return new ParseResult(servers, invalid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParseResult)) {
                return false;
            }
            ParseResult parseResult = (ParseResult) other;
            return Intrinsics.areEqual(this.servers, parseResult.servers) && Intrinsics.areEqual(this.invalid, parseResult.invalid);
        }

        public int hashCode() {
            return (this.servers.hashCode() * 31) + this.invalid.hashCode();
        }

        public String toString() {
            return "ParseResult(servers=" + this.servers + ", invalid=" + this.invalid + ")";
        }

        public ParseResult(List<String> servers, List<String> invalid) {
            Intrinsics.checkNotNullParameter(servers, "servers");
            Intrinsics.checkNotNullParameter(invalid, "invalid");
            this.servers = servers;
            this.invalid = invalid;
        }

        public final List<String> getServers() {
            return this.servers;
        }

        public final List<String> getInvalid() {
            return this.invalid;
        }

        public final boolean isValid() {
            return this.invalid.isEmpty();
        }
    }

    public final ParseResult parse(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        LinkedHashSet servers = new LinkedHashSet();
        List invalid = new ArrayList();
        for (String token : new Regex("[\\s,;]+").split(raw, 0)) {
            String t = StringsKt.trim((CharSequence) token).toString();
            if (!(t.length() == 0) && !StringsKt.equals(t, "nameserver", true)) {
                String addr = StringsKt.removeSuffix(StringsKt.removePrefix(t, (CharSequence) "["), (CharSequence) "]");
                if (isValidServer(addr)) {
                    servers.add(addr);
                } else {
                    invalid.add(t);
                }
            }
        }
        return new ParseResult(CollectionsKt.toList(servers), invalid);
    }

    public final boolean isValidServer(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return isValidIpv4(s) || isValidIpv6(s);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    public final boolean isValidIpv4(String s) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(s, "s");
        List parts = StringsKt.split$default((CharSequence) s, new char[]{'.'}, false, 0, 6, (Object) null);
        if (parts.size() != 4) {
            return false;
        }
        List<String> $this$all$iv = parts;
        if (($this$all$iv instanceof Collection) && $this$all$iv.isEmpty()) {
            return true;
        }
        for (String p : $this$all$iv) {
            if (!(p.length() > 0) || p.length() > 3) {
                z = false;
            } else {
                String $this$all$iv2 = p;
                int i = 0;
                while (true) {
                    if (i < $this$all$iv2.length()) {
                        char element$iv = $this$all$iv2.charAt(i);
                        if (!('0' <= element$iv && element$iv < ':')) {
                            z2 = false;
                            break;
                        }
                        i++;
                    } else {
                        z2 = true;
                        break;
                    }
                }
                if (!z2 || ((p.length() != 1 && p.charAt(0) == '0') || Integer.parseInt(p) > 255)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01d8 A[LOOP:3: B:93:0x01a7->B:110:0x01d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final boolean isValidIpv6(String s) {
        String strSubstring;
        int iCount;
        int i;
        boolean z;
        ?? r23;
        boolean z2;
        ?? r24;
        boolean z3;
        Intrinsics.checkNotNullParameter(s, "s");
        int i2 = 1;
        boolean z4 = false;
        if (s.length() == 0) {
            return false;
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) s, '%', 0, false, 6, (Object) null);
        int i3 = 2;
        if (iIndexOf$default >= 0) {
            String strSubstring2 = s.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (!(strSubstring2.length() == 0)) {
                String str = strSubstring2;
                int i4 = 0;
                while (true) {
                    if (i4 >= str.length()) {
                        z3 = true;
                        break;
                    }
                    char cCharAt = str.charAt(i4);
                    if (((Character.isLetterOrDigit(cCharAt) || StringsKt.contains$default((CharSequence) "._-", cCharAt, false, 2, (Object) null)) ? (char) 1 : (char) 0) == 0) {
                        z3 = false;
                        break;
                    }
                    i4++;
                }
                if (z3) {
                    strSubstring = s.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
            }
            return false;
        }
        strSubstring = s;
        String str2 = strSubstring;
        if (StringsKt.contains$default((CharSequence) str2, AbstractJsonLexerKt.COLON, false, 2, (Object) null) && (iCount = SequencesKt.count(Regex.findAll$default(new Regex("::"), str2, 0, 2, null))) <= 1 && !StringsKt.contains$default((CharSequence) str2, (CharSequence) ":::", false, 2, (Object) null)) {
            boolean z5 = iCount == 1;
            if (StringsKt.startsWith$default(str2, ":", false, 2, (Object) null) && !StringsKt.startsWith$default(str2, "::", false, 2, (Object) null)) {
                return false;
            }
            if (StringsKt.endsWith$default(str2, ":", false, 2, (Object) null) && !StringsKt.endsWith$default(str2, "::", false, 2, (Object) null)) {
                return false;
            }
            List<String> listSplit$default = z5 ? StringsKt.split$default((CharSequence) str2, new String[]{"::"}, false, 0, 6, (Object) null) : CollectionsKt.listOf(str2);
            ArrayList arrayList = new ArrayList();
            for (String str3 : listSplit$default) {
                CollectionsKt.addAll(arrayList, str3.length() == 0 ? CollectionsKt.emptyList() : StringsKt.split$default((CharSequence) str3, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null));
            }
            ArrayList<String> arrayList2 = arrayList;
            int i5 = 0;
            int i6 = 0;
            for (String str4 : arrayList2) {
                int i7 = i6;
                i6 += i2;
                if ((i7 == CollectionsKt.getLastIndex(arrayList2) ? i2 : z4) != 0) {
                    i = iIndexOf$default;
                    if (StringsKt.contains$default((CharSequence) str4, '.', z4, i3, (Object) null)) {
                        if (!isValidIpv4(str4)) {
                            return z4;
                        }
                        i5 += 2;
                        iIndexOf$default = i;
                        i2 = 1;
                    }
                } else {
                    i = iIndexOf$default;
                }
                if ((str4.length() == 0 ? true : z4) || str4.length() > 4) {
                    return false;
                }
                ?? r5 = z4;
                ?? r1 = str4;
                while (true) {
                    if (r5 >= r1.length()) {
                        z = true;
                        break;
                    }
                    char cCharAt2 = r1.charAt(r5);
                    if (Character.isDigit(cCharAt2)) {
                        r23 = r1;
                    } else {
                        char lowerCase = Character.toLowerCase(cCharAt2);
                        r23 = r1;
                        if (!('a' <= lowerCase && lowerCase < 'g')) {
                            z2 = false;
                        }
                        if (!z2) {
                            r24 = r23;
                            z = false;
                            break;
                        }
                        r24 = r23;
                        r1 = r24;
                        r5++;
                    }
                    z2 = true;
                    r24 = r23;
                    if (!z2) {
                        r24 = r23;
                        z = false;
                        break;
                    }
                    r24 = r23;
                    r1 = r24;
                    r5++;
                }
                if (!z) {
                    return false;
                }
                i5++;
                iIndexOf$default = i;
                i2 = 1;
                z4 = false;
                i3 = 2;
            }
            return !z5 ? i5 != 8 : i5 > 7;
        }
        return false;
    }

    /* JADX INFO: compiled from: ContainerDns.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/sandbox/ContainerDns$Plan;", "", "<init>", "()V", "System", "Custom", "Lcom/openminis/app/sandbox/ContainerDns$Plan$Custom;", "Lcom/openminis/app/sandbox/ContainerDns$Plan$System;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Plan {
        public static final int $stable = 0;

        public /* synthetic */ Plan(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Plan() {
        }

        /* JADX INFO: compiled from: ContainerDns.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/sandbox/ContainerDns$Plan$System;", "Lcom/openminis/app/sandbox/ContainerDns$Plan;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class System extends Plan {
            public static final int $stable = 0;
            public static final System INSTANCE = new System();

            private System() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: ContainerDns.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/sandbox/ContainerDns$Plan$Custom;", "Lcom/openminis/app/sandbox/ContainerDns$Plan;", "servers", "", "", "<init>", "(Ljava/util/List;)V", "getServers", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Custom extends Plan {
            public static final int $stable = 8;
            private final List<String> servers;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Custom copy$default(Custom custom, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = custom.servers;
                }
                return custom.copy(list);
            }

            public final List<String> component1() {
                return this.servers;
            }

            public final Custom copy(List<String> servers) {
                Intrinsics.checkNotNullParameter(servers, "servers");
                return new Custom(servers);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Custom) && Intrinsics.areEqual(this.servers, ((Custom) other).servers);
            }

            public int hashCode() {
                return this.servers.hashCode();
            }

            public String toString() {
                return "Custom(servers=" + this.servers + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Custom(List<String> servers) {
                super(null);
                Intrinsics.checkNotNullParameter(servers, "servers");
                this.servers = servers;
            }

            public final List<String> getServers() {
                return this.servers;
            }
        }
    }

    public final Plan plan(DnsMode mode, String rawServers) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode != DnsMode.CUSTOM) {
            return Plan.System.INSTANCE;
        }
        List<String> servers = parse(rawServers == null ? "" : rawServers).getServers();
        return servers.isEmpty() ? Plan.System.INSTANCE : new Plan.Custom(servers);
    }

    public final String customResolvConf(List<String> servers) {
        Intrinsics.checkNotNullParameter(servers, "servers");
        StringBuilder $this$customResolvConf_u24lambda_u245 = new StringBuilder();
        $this$customResolvConf_u24lambda_u245.append("# Written by Omega: Container Network DNS is set to Custom (Settings > Rootfs).\n");
        for (String s : servers) {
            $this$customResolvConf_u24lambda_u245.append("nameserver ").append(s).append('\n');
        }
        return $this$customResolvConf_u24lambda_u245.toString();
    }

    /* JADX INFO: compiled from: ContainerDns.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/sandbox/ContainerDns$PrefsStore;", "Lcom/openminis/app/sandbox/ContainerDns$Store;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mode", "Lcom/openminis/app/sandbox/ContainerDns$DnsMode;", "rawServers", "", "save", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PrefsStore implements Store {
        public static final int $stable = 8;
        private final Context context;

        public PrefsStore(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }

        @Override // com.openminis.app.sandbox.ContainerDns.Store
        public DnsMode mode() {
            return ContainerDns.INSTANCE.mode(this.context);
        }

        @Override // com.openminis.app.sandbox.ContainerDns.Store
        public String rawServers() {
            return ContainerDns.INSTANCE.rawServers(this.context);
        }

        @Override // com.openminis.app.sandbox.ContainerDns.Store
        public void save(DnsMode mode, String rawServers) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(rawServers, "rawServers");
            ContainerDns.INSTANCE.save(this.context, mode, rawServers);
        }
    }

    public final String normalize(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        return CollectionsKt.joinToString$default(parse(raw).getServers(), StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    public final SharedPreferences prefs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final DnsMode mode(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return DnsMode.INSTANCE.fromWire(prefs(context).getString("network.dnsMode", null));
    }

    public final String rawServers(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = prefs(context).getString("network.dnsCustomServers", null);
        return string == null ? "" : string;
    }

    public final Plan plan(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return plan(mode(context), rawServers(context));
    }

    public final void save(Context context, DnsMode mode, String rawServers) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(rawServers, "rawServers");
        ParseResult parsed = parse(rawServers);
        if (!parsed.isValid()) {
            throw new IllegalArgumentException(("Invalid DNS server(s): " + CollectionsKt.joinToString$default(parsed.getInvalid(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null)).toString());
        }
        prefs(context).edit().putString("network.dnsMode", mode.getWire()).putString("network.dnsCustomServers", normalize(rawServers)).apply();
    }
}
