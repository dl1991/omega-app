package com.openminis.app.crash;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.diagnostics.ResourceWatermark;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TombstoneSummary.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/crash/TombstoneSummary;", "", "<init>", "()V", "MAX_TOTAL_BYTES", "", "MAX_THREAD_ENTRY_BYTES", "", "read", "Lcom/openminis/app/crash/TombstoneSummary$Result;", "input", "Ljava/io/InputStream;", "headBytes", "Result", "Malformed", "ProtoParser", "TextParser", "HeadTee", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TombstoneSummary {
    public static final int $stable = 0;
    public static final TombstoneSummary INSTANCE = new TombstoneSummary();
    private static final int MAX_THREAD_ENTRY_BYTES = 1048576;
    public static final long MAX_TOTAL_BYTES = 67108864;

    private TombstoneSummary() {
    }

    /* JADX INFO: compiled from: TombstoneSummary.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/crash/TombstoneSummary$Result;", "", ShellService.KEY_COPY_SUMMARY, "", "head", "", "<init>", "(Ljava/lang/String;[B)V", "getSummary", "()Ljava/lang/String;", "getHead", "()[B", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        public static final int $stable = 8;
        private final byte[] head;
        private final String summary;

        public Result(String summary, byte[] head) {
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(head, "head");
            this.summary = summary;
            this.head = head;
        }

        public final byte[] getHead() {
            return this.head;
        }

        public final String getSummary() {
            return this.summary;
        }
    }

    public final Result read(InputStream input, int headBytes) {
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        HeadTee tee = new HeadTee(input, headBytes);
        try {
            int first = tee.read();
            if (first < 0) {
                str = "(empty trace)";
            } else {
                str = first == 42 ? new TextParser(tee).parse() : new ProtoParser(tee, first).parse();
            }
        } catch (Throwable t) {
            str = "(not summarised: " + t.getClass().getSimpleName() + ": " + t.getMessage() + ")";
        }
        String summary = str;
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            TombstoneSummary tombstoneSummary = this;
            tee.fillHead();
            kotlin.Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return new Result(summary, tee.head());
    }

    /* JADX INFO: compiled from: TombstoneSummary.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/crash/TombstoneSummary$Malformed;", "Ljava/lang/Exception;", "Lkotlin/Exception;", NotificationCompat.CATEGORY_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Malformed extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Malformed(String msg) {
            super(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    /* JADX INFO: compiled from: TombstoneSummary.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0013\u001a\u00020\nJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J6\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u0010H\u0002J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0005H\u0002J\b\u0010\"\u001a\u00020\u0005H\u0002J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0005H\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010$\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/openminis/app/crash/TombstoneSummary$ProtoParser;", "", "s", "Lcom/openminis/app/crash/TombstoneSummary$HeadTee;", "pending", "", "<init>", "(Lcom/openminis/app/crash/TombstoneSummary$HeadTee;I)V", "names", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "threads", "maps", "fds", HelperHandoff.KEY_PID, "", "tid", "abort", "parse", "threadName", "entry", "", "field", "Lkotlin/Pair;", "b", MainScreenWatch.KEY_FROM, "to", "want", "readVarintOrEof", "()Ljava/lang/Long;", "readVarint", "varintFrom", "firstByte", "readLength", "readBytes", "n", "skip", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ProtoParser {
        private String abort;
        private int fds;
        private int maps;
        private final ArrayList<String> names;
        private int pending;
        private long pid;
        private final HeadTee s;
        private int threads;
        private long tid;

        public ProtoParser(HeadTee s, int pending) {
            Intrinsics.checkNotNullParameter(s, "s");
            this.s = s;
            this.pending = pending;
            this.names = new ArrayList<>();
            this.pid = -1L;
            this.tid = -1L;
        }

        public final String parse() throws Malformed, IOException {
            long tag;
            while (true) {
                if (this.pending >= 0) {
                    tag = varintFrom(this.pending);
                    this.pending = -1;
                } else {
                    Long varintOrEof = readVarintOrEof();
                    if (varintOrEof == null) {
                        if (this.threads == 0 && this.maps == 0) {
                            throw new Malformed("no threads or mappings in " + this.s.getCount() + " bytes");
                        }
                        StringBuilder $this$parse_u24lambda_u243 = new StringBuilder();
                        $this$parse_u24lambda_u243.append("format=proto bytes=" + this.s.getCount() + " pid=" + this.pid + " crashTid=" + this.tid + " threads=" + this.threads + " maps=" + this.maps + " openFds=" + this.fds + StringUtils.LF);
                        String it = this.abort;
                        if (it != null) {
                            $this$parse_u24lambda_u243.append("abortMessage=" + StringsKt.trim((CharSequence) it).toString() + StringUtils.LF);
                        }
                        $this$parse_u24lambda_u243.append("threadsByName=" + ResourceWatermark.breakdown$default(ResourceWatermark.INSTANCE, this.names, 0, 2, null));
                        return $this$parse_u24lambda_u243.toString();
                    }
                    tag = varintOrEof.longValue();
                }
                int field = (int) (tag >>> 3);
                int wire = (int) (7 & tag);
                switch (wire) {
                    case 0:
                        long v = readVarint();
                        if (field == 5) {
                            this.pid = v;
                        }
                        if (field == 6) {
                            this.tid = v;
                        }
                        break;
                    case 1:
                        skip(8);
                        break;
                    case 2:
                        int len = readLength();
                        switch (field) {
                            case 14:
                                String str = new String(readBytes(Math.min(len, 4096)), Charsets.UTF_8);
                                skip(len - Math.min(len, 4096));
                                this.abort = str;
                                break;
                            case 15:
                            case 18:
                            default:
                                skip(len);
                                break;
                            case 16:
                                this.threads++;
                                if (len > 1048576) {
                                    skip(len);
                                } else {
                                    String p0 = threadName(readBytes(len));
                                    if (p0 != null) {
                                        this.names.add(p0);
                                    }
                                }
                                break;
                            case 17:
                                this.maps++;
                                skip(len);
                                break;
                            case 19:
                                this.fds++;
                                skip(len);
                                break;
                        }
                        break;
                    case 3:
                    case 4:
                    default:
                        throw new Malformed("wire type " + wire + " at byte " + this.s.getCount());
                    case 5:
                        skip(4);
                        break;
                }
            }
        }

        private final String threadName(byte[] entry) throws Malformed {
            Pair<Integer, Integer> pairField;
            Pair<Integer, Integer> pairField2 = field(entry, 0, entry.length, 2);
            if (pairField2 == null || (pairField = field(entry, pairField2.getFirst().intValue(), pairField2.getSecond().intValue(), 2)) == null) {
                return null;
            }
            return new String(entry, pairField.getFirst().intValue(), pairField.getSecond().intValue() - pairField.getFirst().intValue(), Charsets.UTF_8);
        }

        private final Pair<Integer, Integer> field(byte[] b, int from, int to, int want) throws Malformed {
            Ref.IntRef i = new Ref.IntRef();
            i.element = from;
            while (i.element < to) {
                long tag = field$varint(i, to, b);
                switch ((int) (7 & tag)) {
                    case 0:
                        field$varint(i, to, b);
                        break;
                    case 1:
                        i.element += 8;
                        break;
                    case 2:
                        long len = field$varint(i, to, b);
                        if (len < 0 || ((long) i.element) + len > to) {
                            throw new Malformed("length in thread entry");
                        }
                        if (((int) (tag >>> 3)) == want) {
                            return TuplesKt.to(Integer.valueOf(i.element), Integer.valueOf(i.element + ((int) len)));
                        }
                        i.element += (int) len;
                        break;
                        break;
                    case 3:
                    case 4:
                    default:
                        throw new Malformed("wire type in thread entry");
                    case 5:
                        i.element += 4;
                        break;
                }
            }
            return null;
        }

        private static final long field$varint(Ref.IntRef i, int $to, byte[] $b) throws Malformed {
            long r = 0;
            int shift = 0;
            while (i.element < $to) {
                int i2 = i.element;
                i.element = i2 + 1;
                int x = $b[i2] & 255;
                r |= ((long) (x & 127)) << shift;
                if ((x & 128) != 0) {
                    shift += 7;
                    if (shift > 63) {
                        break;
                    }
                } else {
                    return r;
                }
            }
            throw new Malformed("varint in thread entry");
        }

        private final Long readVarintOrEof() throws IOException {
            int b = this.s.read();
            if (b < 0) {
                return null;
            }
            return Long.valueOf(varintFrom(b));
        }

        private final long readVarint() throws Malformed, IOException {
            int it = this.s.read();
            if (it >= 0) {
                return varintFrom(it);
            }
            throw new Malformed("eof in varint");
        }

        private final long varintFrom(int firstByte) throws Malformed, IOException {
            int b = firstByte;
            long r = 0;
            int shift = 0;
            do {
                r |= ((long) (b & 127)) << shift;
                if ((b & 128) == 0) {
                    return r;
                }
                shift += 7;
                if (shift > 63) {
                    throw new Malformed("varint too long");
                }
                b = this.s.read();
            } while (b >= 0);
            throw new Malformed("eof in varint");
        }

        private final int readLength() throws Malformed, IOException {
            long len = readVarint();
            if (len < 0 || len > TombstoneSummary.MAX_TOTAL_BYTES) {
                throw new Malformed("length " + len);
            }
            return (int) len;
        }

        private final byte[] readBytes(int n) throws Malformed, IOException {
            byte[] out = new byte[n];
            int got = 0;
            while (got < n) {
                int r = this.s.read(out, got, n - got);
                if (r < 0) {
                    throw new Malformed("eof in field");
                }
                got += r;
            }
            return out;
        }

        private final void skip(int n) throws Malformed, IOException {
            int left = n;
            byte[] scratch = new byte[RangesKt.coerceAtLeast(Math.min(n, 8192), 1)];
            while (left > 0) {
                int r = this.s.read(scratch, 0, Math.min(left, scratch.length));
                if (r < 0) {
                    throw new Malformed("eof while skipping");
                }
                left -= r;
            }
        }
    }

    /* JADX INFO: compiled from: TombstoneSummary.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/crash/TombstoneSummary$TextParser;", "", "s", "Lcom/openminis/app/crash/TombstoneSummary$HeadTee;", "<init>", "(Lcom/openminis/app/crash/TombstoneSummary$HeadTee;)V", "header", "Lkotlin/text/Regex;", "mapLine", "parse", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class TextParser {
        private final Regex header;
        private final Regex mapLine;
        private final HeadTee s;

        public TextParser(HeadTee s) {
            Intrinsics.checkNotNullParameter(s, "s");
            this.s = s;
            this.header = new Regex("^pid: \\d+, tid: \\d+, name: (.*?)\\s+>>>");
            this.mapLine = new Regex("^(\\s+|--->)[0-9a-f']+-[0-9a-f']+\\s");
        }

        public final String parse() {
            ArrayList names = new ArrayList();
            int maps = 0;
            boolean inMaps = false;
            String it = null;
            Reader inputStreamReader = new InputStreamReader(this.s, Charsets.UTF_8);
            BufferedReader reader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            for (Object element$iv : TextStreamsKt.lineSequence(reader)) {
                String line = (String) element$iv;
                BufferedReader reader2 = reader;
                MatchResult it2 = Regex.find$default(this.header, line, 0, 2, null);
                if (it2 != null) {
                    names.add(it2.getGroupValues().get(1));
                    inMaps = false;
                } else if (StringsKt.startsWith$default(line, "memory map", false, 2, (Object) null)) {
                    inMaps = true;
                } else if (inMaps && this.mapLine.containsMatchIn(line)) {
                    maps++;
                } else if (inMaps && StringsKt.isBlank(line)) {
                    inMaps = false;
                } else if (it == null && StringsKt.startsWith$default(line, "Abort message:", false, 2, (Object) null)) {
                    it = StringsKt.trim((CharSequence) StringsKt.substringAfter$default(line, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null)).toString();
                }
                reader = reader2;
            }
            StringBuilder $this$parse_u24lambda_u243 = new StringBuilder();
            $this$parse_u24lambda_u243.append("format=text bytes=" + this.s.getCount() + " threads=" + names.size() + " maps=" + maps + StringUtils.LF);
            if (it != null) {
                $this$parse_u24lambda_u243.append("abortMessage=" + it + StringUtils.LF);
            }
            $this$parse_u24lambda_u243.append("threadsByName=" + ResourceWatermark.breakdown$default(ResourceWatermark.INSTANCE, names, 0, 2, null));
            return $this$parse_u24lambda_u243.toString();
        }
    }

    /* JADX INFO: compiled from: TombstoneSummary.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000f\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0004H\u0016J \u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/crash/TombstoneSummary$HeadTee;", "Ljava/io/InputStream;", "input", "cap", "", "<init>", "(Ljava/io/InputStream;I)V", "buf", "", "held", "value", "", "count", "getCount", "()J", "head", "fillHead", "", "read", "b", "off", "len", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class HeadTee extends InputStream {
        private final byte[] buf;
        private long count;
        private int held;
        private final InputStream input;

        public HeadTee(InputStream input, int cap) {
            Intrinsics.checkNotNullParameter(input, "input");
            this.input = input;
            this.buf = new byte[cap];
        }

        public final long getCount() {
            return this.count;
        }

        public final byte[] head() {
            byte[] bArrCopyOf = Arrays.copyOf(this.buf, this.held);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            return bArrCopyOf;
        }

        public final void fillHead() {
            int n;
            while (this.held < this.buf.length && (n = this.input.read(this.buf, this.held, this.buf.length - this.held)) > 0) {
                this.held += n;
                this.count += (long) n;
            }
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.count >= TombstoneSummary.MAX_TOTAL_BYTES) {
                return -1;
            }
            int b = this.input.read();
            if (b >= 0) {
                if (this.held < this.buf.length) {
                    byte[] bArr = this.buf;
                    int i = this.held;
                    this.held = i + 1;
                    bArr[i] = (byte) b;
                }
                this.count++;
            }
            return b;
        }

        @Override // java.io.InputStream
        public int read(byte[] b, int off, int len) throws IOException {
            Intrinsics.checkNotNullParameter(b, "b");
            if (this.count >= TombstoneSummary.MAX_TOTAL_BYTES) {
                return -1;
            }
            int n = this.input.read(b, off, (int) Math.min(len, TombstoneSummary.MAX_TOTAL_BYTES - this.count));
            if (n > 0) {
                int copy = Math.min(n, this.buf.length - this.held);
                if (copy > 0) {
                    System.arraycopy(b, off, this.buf, this.held, copy);
                    this.held += copy;
                }
                this.count += (long) n;
            }
            return n;
        }
    }
}
