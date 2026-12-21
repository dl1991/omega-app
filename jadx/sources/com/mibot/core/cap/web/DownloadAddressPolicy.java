package com.mibot.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.provider.StopReasons;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.Dns;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: DownloadAddressPolicy.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/cap/web/DownloadAddressPolicy;", "", "<init>", "()V", StopReasons.REFUSAL, "", ImagesContract.URL, "blockedHost", "", "host", "blockedAddress", "a", "Ljava/net/InetAddress;", "blockedV4", "b", "", "guardedDns", "Lokhttp3/Dns;", "delegate", "IPV4", "Lkotlin/text/Regex;", "LOCAL_SUFFIXES", "", "NAT64", "BlockedAddress", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadAddressPolicy {
    public static final DownloadAddressPolicy INSTANCE = new DownloadAddressPolicy();
    private static final Regex IPV4 = new Regex("^\\d{1,3}(\\.\\d{1,3}){3}$");
    private static final List<String> LOCAL_SUFFIXES = CollectionsKt.listOf((Object[]) new String[]{".localhost", ".local", ".lan", ".home.arpa", ".internal", ".intranet"});
    private static final byte[] NAT64 = {0, 100, -1, -101, 0, 0, 0, 0, 0, 0, 0, 0};

    private DownloadAddressPolicy() {
    }

    public final String refusal(String url) {
        String host;
        Intrinsics.checkNotNullParameter(url, "url");
        String it = WebUrlPolicy.INSTANCE.checkNavigable(url);
        if (it != null) {
            return it;
        }
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
        if (httpUrl == null || (host = httpUrl.host()) == null) {
            return "not a web address";
        }
        if (blockedHost(host)) {
            return "local or private network address";
        }
        return null;
    }

    public final boolean blockedHost(String host) {
        boolean z;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(host, "host");
        String lowerCase = StringsKt.trimEnd(StringsKt.trim((CharSequence) host).toString(), '.').toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String h = StringsKt.removeSuffix(StringsKt.removePrefix(lowerCase, (CharSequence) "["), (CharSequence) "]");
        if (!(h.length() == 0) && !Intrinsics.areEqual(h, "localhost")) {
            Iterable $this$any$iv = LOCAL_SUFFIXES;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.endsWith$default(h, it2, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (!z) {
                if (!IPV4.matches(h) && !StringsKt.contains$default((CharSequence) h, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
                    return false;
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    DownloadAddressPolicy downloadAddressPolicy = this;
                    objM13175constructorimpl = Result.m13175constructorimpl(InetAddress.getByName(h));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                InetAddress a = (InetAddress) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                if (a == null) {
                    return true;
                }
                return blockedAddress(a);
            }
        }
        return true;
    }

    public final boolean blockedAddress(InetAddress a) {
        boolean z;
        Intrinsics.checkNotNullParameter(a, "a");
        if (a.isAnyLocalAddress() || a.isLoopbackAddress() || a.isLinkLocalAddress() || a.isSiteLocalAddress() || a.isMulticastAddress()) {
            return true;
        }
        byte[] b = a.getAddress();
        if (a instanceof Inet4Address) {
            Intrinsics.checkNotNull(b);
            return blockedV4(b);
        }
        if (!(a instanceof Inet6Address)) {
            return true;
        }
        int u0 = b[0] & 255;
        if ((u0 & 254) == 252) {
            return true;
        }
        Intrinsics.checkNotNull(b);
        byte[] $this$all$iv = ArraysKt.copyOfRange(b, 0, 10);
        int length = $this$all$iv.length;
        int i = 0;
        while (true) {
            if (i < length) {
                byte element$iv = $this$all$iv[i];
                byte it = element$iv == 0 ? (byte) 1 : (byte) 0;
                if (it == 0) {
                    z = false;
                    break;
                }
                i++;
            } else {
                z = true;
                break;
            }
        }
        if (z && b[10] == -1 && b[11] == -1 && blockedV4(ArraysKt.copyOfRange(b, 12, 16))) {
            return true;
        }
        return Arrays.equals(ArraysKt.copyOfRange(b, 0, 12), NAT64) && blockedV4(ArraysKt.copyOfRange(b, 12, 16));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x0031  */
    /* JADX WARN: Code duplicated, block: B:25:0x0035  */
    /* JADX WARN: Code duplicated, block: B:27:0x0039  */
    /* JADX WARN: Code duplicated, block: B:30:0x003f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0042  */
    /* JADX WARN: Code duplicated, block: B:34:0x0046  */
    /* JADX WARN: Code duplicated, block: B:36:0x004a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x0059  */
    /* JADX WARN: Code duplicated, block: B:44:0x005d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0063  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    private final boolean blockedV4(byte[] b) {
        boolean z;
        boolean z2;
        boolean z3;
        int o0 = b[0] & 255;
        int o1 = b[1] & 255;
        if (o0 != 0 && o0 != 10 && o0 != 127 && o0 < 224) {
            if (o0 == 100) {
                if (64 > o1 || o1 >= 128) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    if (o0 == 169) {
                        if (o0 == 172) {
                            if (16 <= o1) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                if (o0 == 192) {
                                    if (o0 != 198) {
                                        return false;
                                    }
                                    if (18 <= o1) {
                                        z = false;
                                    } else {
                                        z = false;
                                    }
                                    if (!z) {
                                        return false;
                                    }
                                } else {
                                    if (o0 != 198) {
                                        return false;
                                    }
                                    if (18 <= o1) {
                                        z = false;
                                    } else {
                                        z = false;
                                    }
                                    if (!z) {
                                        return false;
                                    }
                                }
                            }
                        } else if (o0 == 192) {
                            if (o0 != 198) {
                                return false;
                            }
                            if (18 <= o1) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                return false;
                            }
                        } else {
                            if (o0 != 198) {
                                return false;
                            }
                            if (18 <= o1) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                return false;
                            }
                        }
                    } else if (o0 == 172) {
                        if (16 <= o1) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            if (o0 == 192) {
                                if (o0 != 198) {
                                    return false;
                                }
                                if (18 <= o1) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    return false;
                                }
                            } else {
                                if (o0 != 198) {
                                    return false;
                                }
                                if (18 <= o1) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    return false;
                                }
                            }
                        }
                    } else if (o0 == 192) {
                        if (o0 != 198) {
                            return false;
                        }
                        if (18 <= o1) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            return false;
                        }
                    } else {
                        if (o0 != 198) {
                            return false;
                        }
                        if (18 <= o1) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            return false;
                        }
                    }
                }
            } else if (o0 == 169 || o1 != 254) {
                if (o0 == 172) {
                    if (16 <= o1 || o1 >= 32) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        if (o0 == 192) {
                            if (o0 != 198) {
                                return false;
                            }
                            if (18 <= o1) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                return false;
                            }
                        } else {
                            if (o0 != 198) {
                                return false;
                            }
                            if (18 <= o1) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                return false;
                            }
                        }
                    }
                } else if ((o0 == 192 || o1 != 168) && (o0 != 192 || o1 != 0 || (b[2] & 255) != 0)) {
                    if (o0 != 198) {
                        return false;
                    }
                    if (18 <= o1 || o1 >= 20) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static /* synthetic */ Dns guardedDns$default(DownloadAddressPolicy downloadAddressPolicy, Dns dns, int i, Object obj) {
        if ((i & 1) != 0) {
            dns = Dns.SYSTEM;
        }
        return downloadAddressPolicy.guardedDns(dns);
    }

    public final Dns guardedDns(final Dns delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new Dns() { // from class: com.mibot.core.cap.web.DownloadAddressPolicy.guardedDns.1
            @Override // okhttp3.Dns
            public List<InetAddress> lookup(String hostname) throws UnknownHostException {
                Intrinsics.checkNotNullParameter(hostname, "hostname");
                if (DownloadAddressPolicy.INSTANCE.blockedHost(hostname)) {
                    throw new BlockedAddress(hostname);
                }
                List<InetAddress> listLookup = delegate.lookup(hostname);
                List<InetAddress> $this$any$iv = listLookup;
                DownloadAddressPolicy downloadAddressPolicy = DownloadAddressPolicy.INSTANCE;
                boolean z = false;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        InetAddress p0 = (InetAddress) element$iv;
                        if (downloadAddressPolicy.blockedAddress(p0)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    throw new BlockedAddress(hostname);
                }
                return listLookup;
            }
        };
    }

    /* JADX INFO: compiled from: DownloadAddressPolicy.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/cap/web/DownloadAddressPolicy$BlockedAddress;", "Ljava/net/UnknownHostException;", "host", "", "<init>", "(Ljava/lang/String;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BlockedAddress extends UnknownHostException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlockedAddress(String host) {
            super(host + " resolves to a local or private network address");
            Intrinsics.checkNotNullParameter(host, "host");
        }
    }
}
