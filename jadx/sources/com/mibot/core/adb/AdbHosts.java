package com.mibot.core.adb;

import androidx.autofill.HintConstants;
import androidx.collection.SieveCacheKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AdbHosts.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ \u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J \u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\u0018\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\tH\u0002J \u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mibot/core/adb/AdbHosts;", "", "<init>", "()V", "LOOPBACK4", "", "ownAddress", "Ljava/net/InetAddress;", "host", "", "ownSocketAddress", "Ljava/net/InetSocketAddress;", "port", "", "interfaces", "", "Lcom/mibot/core/adb/AdbHosts$LocalInterface;", "sameAddress", "", "target", ImagesContract.LOCAL, "parseLiteral", "raw", "parseIpv4", "parseIpv6", "isIpv4Mapped", "bytes", "ipv6Bytes", "address", "ipv6Groups", "text", "allowIpv4", "LocalInterface", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbHosts {
    public static final AdbHosts INSTANCE = new AdbHosts();
    private static final byte[] LOOPBACK4 = {127, 0, 0, 1};

    private AdbHosts() {
    }

    /* JADX INFO: compiled from: AdbHosts.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/adb/AdbHosts$LocalInterface;", "", HintConstants.AUTOFILL_HINT_NAME, "", "index", "", "addresses", "", "Ljava/net/InetAddress;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getName", "()Ljava/lang/String;", "getIndex", "()I", "getAddresses", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class LocalInterface {
        private final List<InetAddress> addresses;
        private final int index;
        private final String name;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LocalInterface copy$default(LocalInterface localInterface, String str, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = localInterface.name;
            }
            if ((i2 & 2) != 0) {
                i = localInterface.index;
            }
            if ((i2 & 4) != 0) {
                list = localInterface.addresses;
            }
            return localInterface.copy(str, i, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final List<InetAddress> component3() {
            return this.addresses;
        }

        public final LocalInterface copy(String name, int index, List<? extends InetAddress> addresses) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(addresses, "addresses");
            return new LocalInterface(name, index, addresses);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalInterface)) {
                return false;
            }
            LocalInterface localInterface = (LocalInterface) other;
            return Intrinsics.areEqual(this.name, localInterface.name) && this.index == localInterface.index && Intrinsics.areEqual(this.addresses, localInterface.addresses);
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + Integer.hashCode(this.index)) * 31) + this.addresses.hashCode();
        }

        public String toString() {
            return "LocalInterface(name=" + this.name + ", index=" + this.index + ", addresses=" + this.addresses + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LocalInterface(String name, int index, List<? extends InetAddress> addresses) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(addresses, "addresses");
            this.name = name;
            this.index = index;
            this.addresses = addresses;
        }

        public final String getName() {
            return this.name;
        }

        public final int getIndex() {
            return this.index;
        }

        public final List<InetAddress> getAddresses() {
            return this.addresses;
        }
    }

    public final InetAddress ownAddress(String host) {
        Object objM13175constructorimpl;
        Iterable iterableEmptyList;
        Intrinsics.checkNotNullParameter(host, "host");
        try {
            Result.Companion companion = Result.INSTANCE;
            AdbHosts $this$ownAddress_u24lambda_u241 = this;
            int i = 0;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                Iterable list = Collections.list(networkInterfaces);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                iterableEmptyList = (List) list;
            } else {
                iterableEmptyList = null;
            }
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt.emptyList();
            }
            Iterable $this$map$iv = iterableEmptyList;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                NetworkInterface it = (NetworkInterface) item$iv$iv;
                String name = it.getName();
                AdbHosts $this$ownAddress_u24lambda_u242 = $this$ownAddress_u24lambda_u241;
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                int index = it.getIndex();
                int i2 = i;
                Enumeration<InetAddress> inetAddresses = it.getInetAddresses();
                Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                ArrayList list2 = Collections.list(inetAddresses);
                Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
                destination$iv$iv.add(new LocalInterface(name, index, list2));
                $this$ownAddress_u24lambda_u241 = $this$ownAddress_u24lambda_u242;
                i = i2;
                $this$map$iv = $this$map$iv;
            }
            objM13175constructorimpl = Result.m13175constructorimpl((List) destination$iv$iv);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        return ownAddress(host, (List) objM13175constructorimpl);
    }

    public final InetSocketAddress ownSocketAddress(String host, int port) {
        Intrinsics.checkNotNullParameter(host, "host");
        InetAddress it = ownAddress(host);
        if (it != null) {
            return new InetSocketAddress(it, port);
        }
        return null;
    }

    private final InetAddress ownAddress(String host, List<LocalInterface> interfaces) {
        InetAddress address = parseLiteral(host, interfaces);
        if (address == null) {
            return null;
        }
        if (!address.isLoopbackAddress()) {
            boolean z = false;
            if (address.getAddress().length != 4 || address.getAddress()[0] != 127) {
                List<LocalInterface> $this$any$iv = interfaces;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        LocalInterface nic = (LocalInterface) element$iv;
                        Iterable $this$any$iv2 = nic.getAddresses();
                        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                            Iterator it = $this$any$iv2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                Object element$iv2 = it.next();
                                InetAddress local = (InetAddress) element$iv2;
                                if (INSTANCE.sameAddress(address, local)) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        if (z) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    z = false;
                }
                if (z) {
                    return address;
                }
                return null;
            }
        }
        return address;
    }

    private final boolean sameAddress(InetAddress target, InetAddress local) {
        if (Arrays.equals(target.getAddress(), local.getAddress())) {
            return !(target instanceof Inet6Address) || !(local instanceof Inet6Address) || ((Inet6Address) target).getScopeId() == 0 || ((Inet6Address) target).getScopeId() == ((Inet6Address) local).getScopeId();
        }
        return false;
    }

    private final InetAddress parseLiteral(String raw, List<LocalInterface> interfaces) {
        boolean z;
        String host = StringsKt.trim((CharSequence) raw).toString();
        if (StringsKt.equals(host, "localhost", true) || StringsKt.equals(host, "localhost.", true)) {
            return InetAddress.getByAddress(null, LOOPBACK4);
        }
        if (!(host.length() == 0)) {
            String $this$any$iv = host;
            int i = 0;
            while (true) {
                if (i >= $this$any$iv.length()) {
                    z = false;
                    break;
                }
                char element$iv = $this$any$iv.charAt(i);
                if (CharsKt.isWhitespace(element$iv)) {
                    z = true;
                    break;
                }
                i++;
            }
            if (!z) {
                if (StringsKt.startsWith$default((CharSequence) host, AbstractJsonLexerKt.BEGIN_LIST, false, 2, (Object) null) || StringsKt.endsWith$default((CharSequence) host, AbstractJsonLexerKt.END_LIST, false, 2, (Object) null)) {
                    if (!StringsKt.startsWith$default((CharSequence) host, AbstractJsonLexerKt.BEGIN_LIST, false, 2, (Object) null) || !StringsKt.endsWith$default((CharSequence) host, AbstractJsonLexerKt.END_LIST, false, 2, (Object) null) || host.length() < 3) {
                        return null;
                    }
                    String strSubstring = host.substring(1, host.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    host = strSubstring;
                    if (!StringsKt.contains$default((CharSequence) host, AbstractJsonLexerKt.COLON, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) host, AbstractJsonLexerKt.BEGIN_LIST, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) host, AbstractJsonLexerKt.END_LIST, false, 2, (Object) null)) {
                        return null;
                    }
                }
                if (StringsKt.contains$default((CharSequence) host, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
                    return parseIpv6(host, interfaces);
                }
                byte[] it = parseIpv4(host);
                if (it != null) {
                    return InetAddress.getByAddress(null, it);
                }
                return null;
            }
        }
        return null;
    }

    private final byte[] parseIpv4(String host) {
        boolean z;
        List<String> parts = StringsKt.split$default((CharSequence) host, new char[]{'.'}, false, 0, 6, (Object) null);
        if (parts.size() != 4) {
            return null;
        }
        byte[] out = new byte[4];
        int i = 0;
        for (String part : parts) {
            int i2 = i;
            i++;
            if (!(part.length() == 0) && part.length() <= 3) {
                String $this$any$iv = part;
                int i3 = 0;
                while (true) {
                    if (i3 >= $this$any$iv.length()) {
                        z = false;
                        break;
                    }
                    char element$iv = $this$any$iv.charAt(i3);
                    if (!('0' <= element$iv && element$iv < ':')) {
                        z = true;
                        break;
                    }
                    i3++;
                }
                if (!z) {
                    String $this$fold$iv = part;
                    int accumulator$iv = 0;
                    for (int i4 = 0; i4 < $this$fold$iv.length(); i4++) {
                        int n = accumulator$iv;
                        accumulator$iv = (n * 10) + ($this$fold$iv.charAt(i4) - '0');
                    }
                    int value = accumulator$iv;
                    if (value > 255) {
                        return null;
                    }
                    out[i2] = (byte) value;
                }
            }
            return null;
        }
        return out;
    }

    private final InetAddress parseIpv6(String host, List<LocalInterface> interfaces) {
        String address;
        String strSubstring;
        boolean z;
        Object element$iv;
        LocalInterface it;
        int percent = StringsKt.indexOf$default((CharSequence) host, '%', 0, false, 6, (Object) null);
        if (percent >= 0 && StringsKt.indexOf$default((CharSequence) host, '%', percent + 1, false, 4, (Object) null) >= 0) {
            return null;
        }
        int scope = 0;
        if (percent >= 0) {
            address = host.substring(0, percent);
            Intrinsics.checkNotNullExpressionValue(address, "substring(...)");
        } else {
            address = host;
        }
        if (percent >= 0) {
            strSubstring = host.substring(percent + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        String zone = strSubstring;
        if (percent >= 0) {
            if (zone.length() == 0) {
                return null;
            }
        }
        if (percent >= 0) {
            String $this$all$iv = zone;
            int i = 0;
            while (true) {
                if (i >= $this$all$iv.length()) {
                    z = true;
                    break;
                }
                char element$iv2 = $this$all$iv.charAt(i);
                char it2 = ('0' > element$iv2 || element$iv2 >= ':') ? (char) 0 : (char) 1;
                if (it2 == 0) {
                    z = false;
                    break;
                }
                i++;
            }
            if (z) {
                Long longOrNull = StringsKt.toLongOrNull(zone);
                if (longOrNull != null) {
                    long it3 = longOrNull.longValue();
                    scope = it3 <= SieveCacheKt.NodeLinkMask ? 1 : 0;
                    if (scope == 0) {
                        longOrNull = null;
                    }
                    if (longOrNull != null) {
                        scope = (int) longOrNull.longValue();
                    }
                }
                return null;
            }
            List<LocalInterface> $this$firstOrNull$iv = interfaces;
            Iterator it4 = $this$firstOrNull$iv.iterator();
            do {
                if (!it4.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it4.next();
                it = (LocalInterface) element$iv;
            } while (!Intrinsics.areEqual(it.getName(), zone));
            LocalInterface localInterface = (LocalInterface) element$iv;
            if (localInterface == null) {
                return null;
            }
            scope = localInterface.getIndex();
        }
        byte[] bytes = ipv6Bytes(address);
        if (bytes == null) {
            return null;
        }
        if (!isIpv4Mapped(bytes)) {
            return Inet6Address.getByAddress((String) null, bytes, scope);
        }
        if (scope != 0) {
            return null;
        }
        return InetAddress.getByAddress(null, ArraysKt.copyOfRange(bytes, 12, 16));
    }

    private final boolean isIpv4Mapped(byte[] bytes) {
        boolean z;
        Iterable $this$all$iv = RangesKt.until(0, 10);
        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
            Iterator it = $this$all$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    int element$iv = ((IntIterator) it).nextInt();
                    int it2 = bytes[element$iv] == 0 ? 1 : 0;
                    if (it2 == 0) {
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
        return z && bytes[10] == -1 && bytes[11] == -1;
    }

    private final byte[] ipv6Bytes(String address) {
        List<Integer> list;
        List<Integer> listPlus;
        List<Integer> listEmptyList;
        if (address.length() == 0) {
            return null;
        }
        List halves = StringsKt.split$default((CharSequence) address, new String[]{"::"}, false, 0, 6, (Object) null);
        if (halves.size() > 2) {
            return null;
        }
        boolean compressed = halves.size() == 2;
        if (compressed) {
            List<Integer> listIpv6Groups = ipv6Groups((String) halves.get(0), false);
            if (listIpv6Groups == null) {
                return null;
            }
            list = listIpv6Groups;
            listEmptyList = ipv6Groups((String) halves.get(1), true);
            if (listEmptyList == null) {
                return null;
            }
            listPlus = CollectionsKt.plus((Collection) list, (Iterable) listEmptyList);
            if (listPlus.size() >= 8) {
                return null;
            }
        } else {
            List<Integer> listIpv6Groups2 = ipv6Groups(address, true);
            if (listIpv6Groups2 == null || listIpv6Groups2.size() != 8) {
                return null;
            }
            list = listIpv6Groups2;
            listPlus = listIpv6Groups2;
            listEmptyList = CollectionsKt.emptyList();
        }
        byte[] out = new byte[16];
        if (compressed) {
            ipv6Bytes$write(out, list, 0);
            ipv6Bytes$write(out, listEmptyList, 8 - listEmptyList.size());
        } else {
            ipv6Bytes$write(out, listPlus, 0);
        }
        return out;
    }

    private static final void ipv6Bytes$write(byte[] out, List<Integer> list, int startGroup) {
        Iterator<T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i;
            i++;
            int group = ((Number) it.next()).intValue();
            out[(startGroup + i2) * 2] = (byte) (group >>> 8);
            out[((startGroup + i2) * 2) + 1] = (byte) group;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x010f  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v10 */
    private final List<Integer> ipv6Groups(String text, boolean allowIpv4) {
        boolean z;
        boolean z2;
        boolean z3;
        byte[] ipv4;
        int i = 1;
        ?? r2 = 0;
        if (text.length() == 0) {
            return CollectionsKt.emptyList();
        }
        List<String> parts = StringsKt.split$default((CharSequence) text, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        List $this$any$iv = parts;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                String it2 = (String) it.next();
                if (it2.length() == 0) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        ArrayList groups = new ArrayList(8);
        int i2 = 0;
        for (String part : parts) {
            int i3 = i2;
            i2 += i;
            if (!StringsKt.contains$default((CharSequence) part, '.', (boolean) r2, 2, (Object) null)) {
                if (part.length() <= 4) {
                    String $this$any$iv2 = part;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= $this$any$iv2.length()) {
                            z2 = false;
                            break;
                        }
                        char element$iv = $this$any$iv2.charAt(i4);
                        if ('0' <= element$iv && element$iv < ':') {
                            z3 = false;
                        } else if ('a' <= element$iv && element$iv < 'g') {
                            z3 = false;
                        } else if ('A' <= element$iv && element$iv < 'G') {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            z2 = true;
                            break;
                        }
                        i4++;
                    }
                    if (!z2) {
                        groups.add(Integer.valueOf(Integer.parseInt(part, CharsKt.checkRadix(16))));
                    }
                }
                return null;
            }
            if (!allowIpv4 || i3 != CollectionsKt.getLastIndex(parts) || (ipv4 = parseIpv4(part)) == null) {
                return null;
            }
            groups.add(Integer.valueOf((ipv4[i] & 255) | ((ipv4[r2] & 255) << 8)));
            groups.add(Integer.valueOf(((ipv4[2] & 255) << 8) | (ipv4[3] & 255)));
            i = 1;
            r2 = 0;
        }
        return (groups.size() <= 8 ? 1 : 0) != 0 ? groups : null;
    }
}
