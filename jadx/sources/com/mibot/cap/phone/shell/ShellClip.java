package com.mibot.cap.phone.shell;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellClip.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0003\u000f\u0010\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u0012"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellClip;", "", "<init>", "()V", "read", "Lcom/mibot/cap/phone/shell/ShellClip$Read;", "clipPresent", "", "hasPrimaryClip", "descriptionPresent", "restore", "Lcom/mibot/cap/phone/shell/ShellClip$Restore;", "priorEmpty", MainScreenWatch.KEY_NOW, "Lcom/mibot/cap/phone/shell/ShellClip$Now;", "Read", "Now", "Restore", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellClip {
    public static final int $stable = 0;
    public static final ShellClip INSTANCE = new ShellClip();

    /* JADX INFO: compiled from: ShellClip.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Now.values().length];
            try {
                iArr[Now.Ours.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Now.Empty.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Now.Other.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Now.Unreadable.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ShellClip() {
    }

    /* JADX INFO: compiled from: ShellClip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellClip$Read;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "Has", "Unreadable", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Read {
        Empty,
        Has,
        Unreadable;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Read> getEntries() {
            return $ENTRIES;
        }
    }

    public final Read read(boolean clipPresent, boolean hasPrimaryClip, boolean descriptionPresent) {
        if (clipPresent) {
            return Read.Has;
        }
        if (hasPrimaryClip || descriptionPresent) {
            return Read.Unreadable;
        }
        return Read.Empty;
    }

    /* JADX INFO: compiled from: ShellClip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellClip$Now;", "", "<init>", "(Ljava/lang/String;I)V", "Ours", "Empty", "Other", "Unreadable", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Now {
        Ours,
        Empty,
        Other,
        Unreadable;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Now> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ShellClip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellClip$Restore;", "", "<init>", "(Ljava/lang/String;I)V", "PutBack", "Clear", "Leave", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Restore {
        PutBack,
        Clear,
        Leave;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Restore> getEntries() {
            return $ENTRIES;
        }
    }

    public final Restore restore(boolean priorEmpty, Now now) {
        Intrinsics.checkNotNullParameter(now, "now");
        switch (WhenMappings.$EnumSwitchMapping$0[now.ordinal()]) {
            case 1:
                return priorEmpty ? Restore.Clear : Restore.PutBack;
            case 2:
                return priorEmpty ? Restore.Leave : Restore.PutBack;
            case 3:
            case 4:
                return Restore.Leave;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
