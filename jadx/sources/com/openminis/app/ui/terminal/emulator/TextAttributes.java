package com.openminis.app.ui.terminal.emulator;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TerminalTypes.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0005J\u0010\u0010\u0018\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/TextAttributes;", "", "bits", "", "constructor-impl", "(I)I", "getBits", "()I", "has", "", "flag", "has-impl", "(II)Z", "with", "with-LeUj5AM", "(II)I", "without", "without-LeUj5AM", "equals", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class TextAttributes {
    public static final int BLINK = 16;
    public static final int BOLD = 1;
    public static final int DIM = 2;
    public static final int HIDDEN = 64;
    public static final int INVERSE = 32;
    public static final int ITALIC = 4;
    public static final int STRIKETHROUGH = 128;
    public static final int UNDERLINE = 8;
    private final int bits;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextAttributes m12676boximpl(int i) {
        return new TextAttributes(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m12677constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m12679equalsimpl(int i, Object obj) {
        return (obj instanceof TextAttributes) && i == ((TextAttributes) obj).m12686unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m12680equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m12682hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m12683toStringimpl(int i) {
        return "TextAttributes(bits=" + i + ")";
    }

    public boolean equals(Object obj) {
        return m12679equalsimpl(this.bits, obj);
    }

    public int hashCode() {
        return m12682hashCodeimpl(this.bits);
    }

    public String toString() {
        return m12683toStringimpl(this.bits);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m12686unboximpl() {
        return this.bits;
    }

    private /* synthetic */ TextAttributes(int bits) {
        this.bits = bits;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ int m12678constructorimpl$default(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return m12677constructorimpl(i);
    }

    public final int getBits() {
        return this.bits;
    }

    /* JADX INFO: renamed from: has-impl, reason: not valid java name */
    public static final boolean m12681hasimpl(int arg0, int flag) {
        return (arg0 & flag) != 0;
    }

    /* JADX INFO: renamed from: with-LeUj5AM, reason: not valid java name */
    public static final int m12684withLeUj5AM(int arg0, int flag) {
        return m12677constructorimpl(arg0 | flag);
    }

    /* JADX INFO: renamed from: without-LeUj5AM, reason: not valid java name */
    public static final int m12685withoutLeUj5AM(int arg0, int flag) {
        return m12677constructorimpl((~flag) & arg0);
    }
}
