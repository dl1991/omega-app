package com.openminis.app.agent;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import coil.util.Emoji;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.ContextOffload;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: SoulIcon.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0015\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u00039:;B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\u0016\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0002J\u000e\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005J\u000e\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0005J\u0010\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0007H\u0002J\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050!2\u0006\u0010-\u001a\u00020\u0005J\u0010\u00104\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0007H\u0002J\u0018\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050!¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u000e\u00103\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/openminis/app/agent/SoulIcon;", "", "<init>", "()V", "DATA_URI_PREFIX", "", "STORED_PIXELS", "", "MAX_DATA_URI_CHARS", "isDataUri", "", "value", "SIDECAR_NAME", "isSidecarRef", "pngBytes", "", "dataUri", "png", "CORNER_RADIUS_FRACTION", "", "encode", "Lcom/openminis/app/agent/SoulIcon$EncodeResult;", "source", "Landroid/graphics/Bitmap;", "decode", "classifySource", "Lcom/openminis/app/agent/SoulIcon$Source;", "raw", "decodeBase64", "s", "looksLikeBareBase64", "v", "ALLOWED_LINUX_ROOTS", "", "getALLOWED_LINUX_ROOTS", "()Ljava/util/List;", "isContained", "candidate", "Ljava/io/File;", "root", "squareCropped", "bitmap", "SUGGESTED_EMOJI", "getSUGGESTED_EMOJI", "normalizeEmojiInput", "input", "isEmojiGlyph", "cluster", "hasEmojiPresentation", "cp", "graphemeClusters", "ZWJ", "isRegionalIndicator", "absorbModifiers", "cps", "", MainScreenWatch.KEY_FROM, "Rejection", "EncodeResult", "Source", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SoulIcon {
    public static final float CORNER_RADIUS_FRACTION = 0.22f;
    public static final String DATA_URI_PREFIX = "data:image/png;base64,";
    public static final int MAX_DATA_URI_CHARS = 65536;
    public static final String SIDECAR_NAME = "SOUL.icon.png";
    public static final int STORED_PIXELS = 96;
    private static final int ZWJ = 8205;
    public static final SoulIcon INSTANCE = new SoulIcon();
    private static final List<String> ALLOWED_LINUX_ROOTS = CollectionsKt.listOf((Object[]) new String[]{"/var/minis/attachments", "/var/minis/workspace", ContextOffload.LINUX_OFFLOADS_DIR, "/var/minis/shared", "/var/minis/memory", "/var/minis/skills"});
    private static final List<String> SUGGESTED_EMOJI = CollectionsKt.listOf((Object[]) new String[]{SoulMetadata.DISPLAY_EMOJI, "🤖", "🐱", "🦊", "🐧", "🦉", "🌟", "⚡", Emoji.BRAIN, "💡", "🔮", "🚀", "🌊", "🍀", "🎯", "🐳"});
    public static final int $stable = 8;

    private SoulIcon() {
    }

    public final boolean isDataUri(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return StringsKt.startsWith$default(value, DATA_URI_PREFIX, false, 2, (Object) null);
    }

    public final boolean isSidecarRef(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return Intrinsics.areEqual(StringsKt.trim((CharSequence) value).toString(), SIDECAR_NAME);
    }

    public final byte[] pngBytes(String dataUri) {
        Intrinsics.checkNotNullParameter(dataUri, "dataUri");
        if (isDataUri(dataUri)) {
            return decodeBase64(StringsKt.removePrefix(dataUri, (CharSequence) DATA_URI_PREFIX));
        }
        return null;
    }

    public final String dataUri(byte[] png) {
        Intrinsics.checkNotNullParameter(png, "png");
        return DATA_URI_PREFIX + Base64.encodeToString(png, 2);
    }

    /* JADX INFO: compiled from: SoulIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/agent/SoulIcon$Rejection;", "", "<init>", "(Ljava/lang/String;I)V", "UNREADABLE", "TOO_LARGE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Rejection {
        UNREADABLE,
        TOO_LARGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Rejection> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SoulIcon.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/SoulIcon$EncodeResult;", "", "<init>", "()V", "Success", "Failure", "Lcom/openminis/app/agent/SoulIcon$EncodeResult$Failure;", "Lcom/openminis/app/agent/SoulIcon$EncodeResult$Success;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class EncodeResult {
        public static final int $stable = 0;

        public /* synthetic */ EncodeResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: SoulIcon.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/agent/SoulIcon$EncodeResult$Success;", "Lcom/openminis/app/agent/SoulIcon$EncodeResult;", "dataUri", "", "<init>", "(Ljava/lang/String;)V", "getDataUri", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends EncodeResult {
            public static final int $stable = 0;
            private final String dataUri;

            public static /* synthetic */ Success copy$default(Success success, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = success.dataUri;
                }
                return success.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDataUri() {
                return this.dataUri;
            }

            public final Success copy(String dataUri) {
                Intrinsics.checkNotNullParameter(dataUri, "dataUri");
                return new Success(dataUri);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.dataUri, ((Success) other).dataUri);
            }

            public int hashCode() {
                return this.dataUri.hashCode();
            }

            public String toString() {
                return "Success(dataUri=" + this.dataUri + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(String dataUri) {
                super(null);
                Intrinsics.checkNotNullParameter(dataUri, "dataUri");
                this.dataUri = dataUri;
            }

            public final String getDataUri() {
                return this.dataUri;
            }
        }

        private EncodeResult() {
        }

        /* JADX INFO: compiled from: SoulIcon.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/agent/SoulIcon$EncodeResult$Failure;", "Lcom/openminis/app/agent/SoulIcon$EncodeResult;", HelperHandoff.KEY_REASON, "Lcom/openminis/app/agent/SoulIcon$Rejection;", "<init>", "(Lcom/openminis/app/agent/SoulIcon$Rejection;)V", "getReason", "()Lcom/openminis/app/agent/SoulIcon$Rejection;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failure extends EncodeResult {
            public static final int $stable = 0;
            private final Rejection reason;

            public static /* synthetic */ Failure copy$default(Failure failure, Rejection rejection, int i, Object obj) {
                if ((i & 1) != 0) {
                    rejection = failure.reason;
                }
                return failure.copy(rejection);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Rejection getReason() {
                return this.reason;
            }

            public final Failure copy(Rejection reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Failure(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && this.reason == ((Failure) other).reason;
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Failure(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(Rejection reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final Rejection getReason() {
                return this.reason;
            }
        }
    }

    public final EncodeResult encode(Bitmap source) {
        Bitmap scaled;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.getWidth() <= 0 || source.getHeight() <= 0) {
            return new EncodeResult.Failure(Rejection.UNREADABLE);
        }
        Bitmap square = squareCropped(source);
        int side = Math.min(96, Math.min(square.getWidth(), square.getHeight()));
        if (square.getWidth() == side && square.getHeight() == side) {
            scaled = square;
        } else {
            scaled = Bitmap.createScaledBitmap(square, side, side, true);
            Intrinsics.checkNotNull(scaled);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ByteArrayOutputStream out = byteArrayOutputStream;
            if (!scaled.compress(Bitmap.CompressFormat.PNG, 100, out)) {
                EncodeResult.Failure failure = new EncodeResult.Failure(Rejection.UNREADABLE);
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                return failure;
            }
            byte[] png = out.toByteArray();
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            String encoded = DATA_URI_PREFIX + Base64.encodeToString(png, 2);
            if (encoded.length() > 65536) {
                return new EncodeResult.Failure(Rejection.TOO_LARGE);
            }
            return new EncodeResult.Success(encoded);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    public final Bitmap decode(String value) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(value, "value");
        if (!isDataUri(value)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SoulIcon soulIcon = this;
            byte[] bytes = Base64.decode(StringsKt.removePrefix(value, (CharSequence) DATA_URI_PREFIX), 0);
            objM13175constructorimpl = Result.m13175constructorimpl(BitmapFactory.decodeByteArray(bytes, 0, bytes.length));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: compiled from: SoulIcon.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/agent/SoulIcon$Source;", "", "<init>", "()V", "Bytes", "LinuxPath", "Unsupported", "Lcom/openminis/app/agent/SoulIcon$Source$Bytes;", "Lcom/openminis/app/agent/SoulIcon$Source$LinuxPath;", "Lcom/openminis/app/agent/SoulIcon$Source$Unsupported;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Source {
        public static final int $stable = 0;

        public /* synthetic */ Source(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: SoulIcon.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/agent/SoulIcon$Source$Bytes;", "Lcom/openminis/app/agent/SoulIcon$Source;", "data", "", "<init>", "([B)V", "getData", "()[B", "equals", "", "other", "", "hashCode", "", "component1", "copy", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Bytes extends Source {
            public static final int $stable = 8;
            private final byte[] data;

            public static /* synthetic */ Bytes copy$default(Bytes bytes, byte[] bArr, int i, Object obj) {
                if ((i & 1) != 0) {
                    bArr = bytes.data;
                }
                return bytes.copy(bArr);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final byte[] getData() {
                return this.data;
            }

            public final Bytes copy(byte[] data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Bytes(data);
            }

            public String toString() {
                return "Bytes(data=" + Arrays.toString(this.data) + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Bytes(byte[] data) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public final byte[] getData() {
                return this.data;
            }

            public boolean equals(Object other) {
                return this == other || ((other instanceof Bytes) && Arrays.equals(this.data, ((Bytes) other).data));
            }

            public int hashCode() {
                return Arrays.hashCode(this.data);
            }
        }

        private Source() {
        }

        /* JADX INFO: compiled from: SoulIcon.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/agent/SoulIcon$Source$LinuxPath;", "Lcom/openminis/app/agent/SoulIcon$Source;", "path", "", "<init>", "(Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class LinuxPath extends Source {
            public static final int $stable = 0;
            private final String path;

            public static /* synthetic */ LinuxPath copy$default(LinuxPath linuxPath, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = linuxPath.path;
                }
                return linuxPath.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPath() {
                return this.path;
            }

            public final LinuxPath copy(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                return new LinuxPath(path);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LinuxPath) && Intrinsics.areEqual(this.path, ((LinuxPath) other).path);
            }

            public int hashCode() {
                return this.path.hashCode();
            }

            public String toString() {
                return "LinuxPath(path=" + this.path + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LinuxPath(String path) {
                super(null);
                Intrinsics.checkNotNullParameter(path, "path");
                this.path = path;
            }

            public final String getPath() {
                return this.path;
            }
        }

        /* JADX INFO: compiled from: SoulIcon.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/agent/SoulIcon$Source$Unsupported;", "Lcom/openminis/app/agent/SoulIcon$Source;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Unsupported extends Source {
            public static final int $stable = 0;
            private final String reason;

            public static /* synthetic */ Unsupported copy$default(Unsupported unsupported, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = unsupported.reason;
                }
                return unsupported.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Unsupported copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Unsupported(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Unsupported) && Intrinsics.areEqual(this.reason, ((Unsupported) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Unsupported(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unsupported(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    public final Source classifySource(String raw) {
        String meta;
        Intrinsics.checkNotNullParameter(raw, "raw");
        String v = StringsKt.trim((CharSequence) raw).toString();
        if (StringsKt.startsWith(v, "http://", true) || StringsKt.startsWith(v, "https://", true)) {
            return new Source.Unsupported("remote URLs aren't supported on Android — download the file first, then pass a path like /var/minis/attachments/icon.png");
        }
        if (StringsKt.startsWith$default(v, "minis://", false, 2, (Object) null)) {
            String rest = StringsKt.trimStart(StringsKt.removePrefix(v, (CharSequence) "minis://"), IOUtils.DIR_SEPARATOR_UNIX);
            return rest.length() == 0 ? new Source.Unsupported("empty minis:// path") : new Source.LinuxPath("/var/minis/" + rest);
        }
        if (StringsKt.startsWith$default(v, "data:", false, 2, (Object) null)) {
            int comma = StringsKt.indexOf$default((CharSequence) v, AbstractJsonLexerKt.COMMA, 0, false, 6, (Object) null);
            if (comma > 0) {
                meta = v.substring(0, comma);
                Intrinsics.checkNotNullExpressionValue(meta, "substring(...)");
            } else {
                meta = "";
            }
            if (comma < 0 || !StringsKt.contains$default((CharSequence) meta, (CharSequence) ";base64", false, 2, (Object) null)) {
                return new Source.Unsupported("only base64 data URIs are supported");
            }
            String strSubstring = v.substring(comma + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            byte[] it = decodeBase64(strSubstring);
            if (it != null) {
                return new Source.Bytes(it);
            }
            return new Source.Unsupported("the data URI's base64 could not be decoded");
        }
        if (StringsKt.startsWith$default(v, "/", false, 2, (Object) null)) {
            return new Source.LinuxPath(v);
        }
        if (looksLikeBareBase64(v)) {
            byte[] it2 = decodeBase64(v);
            if (it2 != null) {
                return new Source.Bytes(it2);
            }
            return new Source.Unsupported("that base64 could not be decoded");
        }
        return new Source.Unsupported("not an emoji, a data URI, base64, a minis:// resource or a /var/minis path");
    }

    private final byte[] decodeBase64(String s) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            SoulIcon soulIcon = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Base64.decode(StringsKt.trim((CharSequence) s).toString(), 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        byte[] it = (byte[]) objM13175constructorimpl;
        if (it == null) {
            return null;
        }
        if (it.length == 0) {
            return null;
        }
        return it;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    private final boolean looksLikeBareBase64(String v) {
        boolean z;
        if (v.length() < 32) {
            return false;
        }
        String $this$all$iv = v;
        for (int i = 0; i < $this$all$iv.length(); i++) {
            char element$iv = $this$all$iv.charAt(i);
            char it = (Character.isLetterOrDigit(element$iv) || element$iv == '+' || element$iv == '/' || element$iv == '=') ? (char) 1 : (char) 0;
            if (it == 0) {
                z = false;
                if (z) {
                    return true;
                }
                return false;
            }
        }
        z = true;
        if (z) {
            return true;
        }
        return false;
    }

    public final List<String> getALLOWED_LINUX_ROOTS() {
        return ALLOWED_LINUX_ROOTS;
    }

    public final boolean isContained(File candidate, File root) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(root, "root");
        try {
            Result.Companion companion = Result.INSTANCE;
            SoulIcon soulIcon = this;
            objM13175constructorimpl = Result.m13175constructorimpl(candidate.getCanonicalFile());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            return false;
        }
        File c = (File) objM13175constructorimpl;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            SoulIcon soulIcon2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(root.getCanonicalFile());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl2) != null) {
            return false;
        }
        File r = (File) objM13175constructorimpl2;
        if (!Intrinsics.areEqual(c, r)) {
            String path = c.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (!StringsKt.startsWith$default(path, r.getPath() + File.separator, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    private final Bitmap squareCropped(Bitmap bitmap) {
        int w = bitmap.getWidth();
        int h = bitmap.getHeight();
        if (w == h) {
            return bitmap;
        }
        int side = Math.min(w, h);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (w - side) / 2, (h - side) / 2, side, side);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    public final List<String> getSUGGESTED_EMOJI() {
        return SUGGESTED_EMOJI;
    }

    public final String normalizeEmojiInput(String input) {
        Object element$iv;
        String it;
        Intrinsics.checkNotNullParameter(input, "input");
        List<String> listGraphemeClusters = graphemeClusters(input);
        ListIterator<String> listIterator = listGraphemeClusters.listIterator(listGraphemeClusters.size());
        do {
            if (listIterator.hasPrevious()) {
                element$iv = listIterator.previous();
                it = (String) element$iv;
            } else {
                element$iv = null;
                break;
            }
        } while (!INSTANCE.isEmojiGlyph(it));
        String str = (String) element$iv;
        return str == null ? "" : str;
    }

    public final boolean isEmojiGlyph(String cluster) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        if (cluster.length() == 0) {
            return false;
        }
        int[] codePoints = cluster.codePoints().toArray();
        Intrinsics.checkNotNull(codePoints);
        if (codePoints.length == 0) {
            return false;
        }
        if (codePoints.length <= 1) {
            return hasEmojiPresentation(codePoints[0]);
        }
        int length = codePoints.length;
        int i = 0;
        while (true) {
            if (i < length) {
                int element$iv = codePoints[i];
                int it = (element$iv == 65039 || element$iv == 8419 || element$iv == ZWJ) ? 1 : 0;
                if (it != 0) {
                    z = true;
                    break;
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            return true;
        }
        int length2 = codePoints.length;
        int i2 = 0;
        while (true) {
            if (i2 < length2) {
                int element$iv2 = codePoints[i2];
                int it2 = (127462 > element$iv2 || element$iv2 >= 127488) ? 0 : 1;
                if (it2 == 0) {
                    z2 = false;
                    break;
                }
                i2++;
            } else {
                z2 = true;
                break;
            }
        }
        if (z2) {
            return true;
        }
        for (int i3 : codePoints) {
            if (INSTANCE.hasEmojiPresentation(i3)) {
                return true;
            }
        }
        return false;
    }

    private final boolean hasEmojiPresentation(int cp) {
        boolean z;
        switch (cp) {
            case 8986:
            case 8987:
            case 9193:
            case 9194:
            case 9195:
            case 9196:
            case 9200:
            case 9203:
            case 9725:
            case 9726:
            case 9748:
            case 9749:
            case 9800:
            case 9801:
            case 9802:
            case 9803:
            case 9804:
            case 9805:
            case 9806:
            case 9807:
            case 9808:
            case 9809:
            case 9810:
            case 9811:
            case 9855:
            case 9875:
            case 9889:
            case 9898:
            case 9899:
            case 9917:
            case 9918:
            case 9924:
            case 9925:
            case 9934:
            case 9940:
            case 9962:
            case 9970:
            case 9971:
            case 9973:
            case 9978:
            case 9981:
            case 9989:
            case 9994:
            case 9995:
            case 10024:
            case 10060:
            case 10062:
            case 10067:
            case 10068:
            case 10069:
            case 10071:
            case 10133:
            case 10134:
            case 10135:
            case 10160:
            case 10175:
            case 11035:
            case 11036:
            case 11088:
            case 11093:
                return true;
            default:
                if (11013 <= cp && cp < 11016) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return false;
                }
                if (126980 <= cp && cp < 127184) {
                    return true;
                }
                if (127374 <= cp && cp < 127387) {
                    return true;
                }
                if (127462 <= cp && cp < 127488) {
                    return false;
                }
                if (127488 <= cp && cp < 127570) {
                    return true;
                }
                if (127744 <= cp && cp < 127777) {
                    return true;
                }
                if (127789 <= cp && cp < 127798) {
                    return true;
                }
                if (127799 <= cp && cp < 127869) {
                    return true;
                }
                if (127870 <= cp && cp < 127892) {
                    return true;
                }
                if (127904 <= cp && cp < 127947) {
                    return true;
                }
                if (127951 <= cp && cp < 127956) {
                    return true;
                }
                if (127968 <= cp && cp < 127985) {
                    return true;
                }
                if (127988 <= cp && cp < 127989) {
                    return true;
                }
                if (127992 <= cp && cp < 128063) {
                    return true;
                }
                if (128064 <= cp && cp < 128253) {
                    return true;
                }
                if (128255 <= cp && cp < 128318) {
                    return true;
                }
                if (128331 <= cp && cp < 128335) {
                    return true;
                }
                if (128336 <= cp && cp < 128360) {
                    return true;
                }
                if (128378 <= cp && cp < 128379) {
                    return true;
                }
                if (128405 <= cp && cp < 128407) {
                    return true;
                }
                if (128420 <= cp && cp < 128421) {
                    return true;
                }
                if (128507 <= cp && cp < 128592) {
                    return true;
                }
                if (128640 <= cp && cp < 128710) {
                    return true;
                }
                if (128716 <= cp && cp < 128717) {
                    return true;
                }
                if (128720 <= cp && cp < 128723) {
                    return true;
                }
                if (128747 <= cp && cp < 128749) {
                    return true;
                }
                if (128756 <= cp && cp < 128765) {
                    return true;
                }
                if (128992 <= cp && cp < 129004) {
                    return true;
                }
                if (129292 <= cp && cp < 129339) {
                    return true;
                }
                if (129340 <= cp && cp < 129350) {
                    return true;
                }
                if (129351 <= cp && cp < 129401) {
                    return true;
                }
                if (129402 <= cp && cp < 129484) {
                    return true;
                }
                if (129485 <= cp && cp < 129536) {
                    return true;
                }
                return 129648 <= cp && cp < 129792;
        }
    }

    public final List<String> graphemeClusters(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.length() == 0) {
            return CollectionsKt.emptyList();
        }
        List out = new ArrayList();
        int[] cps = input.codePoints().toArray();
        int i = 0;
        while (i < cps.length) {
            int start = i;
            int i2 = i + 1;
            if (isRegionalIndicator(cps[start]) && i2 < cps.length && isRegionalIndicator(cps[i2])) {
                i = i2 + 1;
            } else {
                Intrinsics.checkNotNull(cps);
                i = absorbModifiers(cps, i2);
                while (i < cps.length && cps[i] == ZWJ && i + 1 < cps.length) {
                    i = absorbModifiers(cps, i + 2);
                }
            }
            Intrinsics.checkNotNull(cps);
            out.add(new String(cps, start, i - start));
        }
        return out;
    }

    private final boolean isRegionalIndicator(int cp) {
        return 127462 <= cp && cp < 127488;
    }

    private final int absorbModifiers(int[] cps, int from) {
        int i = from;
        while (i < cps.length) {
            int cp = cps[i];
            boolean z = true;
            if (cp != 65038 && cp != 65039 && cp != 8419) {
                if (!(127995 <= cp && cp < 128000)) {
                    if (!(768 <= cp && cp < 880)) {
                        if (!(917536 <= cp && cp < 917632)) {
                            z = false;
                        }
                    }
                }
            }
            boolean isModifier = z;
            if (!isModifier) {
                break;
            }
            i++;
        }
        return i;
    }
}
