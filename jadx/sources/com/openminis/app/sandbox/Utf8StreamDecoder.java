package com.openminis.app.sandbox;

import com.mibot.core.eval.RunFacts;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Utf8StreamDecoder.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000bR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/sandbox/Utf8StreamDecoder;", "", "<init>", "()V", "decoder", "Ljava/nio/charset/CharsetDecoder;", "kotlin.jvm.PlatformType", "Ljava/nio/charset/CharsetDecoder;", "pending", "", "decode", "", "bytes", "offset", "", "length", RunFacts.LEGACY_FINISH, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Utf8StreamDecoder {
    public static final int $stable = 8;
    private final CharsetDecoder decoder = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
    private byte[] pending = new byte[0];

    public final String decode(byte[] bytes, int offset, int length) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ByteBuffer input = ByteBuffer.allocate(this.pending.length + length);
        input.put(this.pending).put(bytes, offset, length).flip();
        CharBuffer out = CharBuffer.allocate(input.remaining());
        this.decoder.decode(input, out, false);
        byte[] it = new byte[input.remaining()];
        input.get(it);
        this.pending = it;
        return out.flip().toString();
    }

    public final String finish() {
        ByteBuffer input = ByteBuffer.wrap(this.pending);
        CharBuffer out = CharBuffer.allocate(this.pending.length + 1);
        this.decoder.decode(input, out, true);
        this.decoder.flush(out);
        this.decoder.reset();
        this.pending = new byte[0];
        return out.flip().toString();
    }
}
