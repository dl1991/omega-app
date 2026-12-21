package com.mibot.cap.phone.shell;

import androidx.autofill.HintConstants;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AudioMuteLedger.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bJ\u0013\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\bH\u0086\u0002J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\bJ>\u0010\u0014\u001a\u00020\u000b26\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000b0\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mibot/cap/phone/shell/AudioMuteLedger;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "modes", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "contains", "", "packageName", "get", "packages", "", "put", "", "mode", "remove", "restoreAll", "write", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "save", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioMuteLedger {
    private final File file;
    private final LinkedHashMap<String, String> modes = new LinkedHashMap<>();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex LINE = new Regex("([A-Za-z0-9_.]+(?:@[0-9]+)?) ([a-z_]+)");

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    public AudioMuteLedger(File file) {
        Object objM13175constructorimpl;
        String text$default;
        this.file = file;
        try {
            Result.Companion companion = Result.INSTANCE;
            AudioMuteLedger $this$_init__u24lambda_u241 = this;
            File it = $this$_init__u24lambda_u241.file;
            if (it == null) {
                text$default = null;
            } else {
                if (!it.isFile()) {
                    it = null;
                }
                if (it != null) {
                    text$default = FilesKt.readText$default(it, null, 1, null);
                } else {
                    text$default = null;
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(text$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        String text = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        this.modes.putAll(INSTANCE.parse$app_githubDebug(text == null ? "" : text));
    }

    public final boolean contains(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.modes.containsKey(packageName);
    }

    public final String get(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.modes.get(packageName);
    }

    public final List<String> packages() {
        Set<String> setKeySet = this.modes.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return CollectionsKt.toList(setKeySet);
    }

    public final void put(String packageName, String mode) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.modes.put(packageName, mode);
        save();
    }

    public final void remove(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (this.modes.remove(packageName) != null) {
            save();
        }
    }

    public final boolean restoreAll(Function2<? super String, ? super String, Boolean> write) {
        Intrinsics.checkNotNullParameter(write, "write");
        Iterable $this$forEach$iv = packages();
        for (Object element$iv : $this$forEach$iv) {
            String pkg = (String) element$iv;
            if (write.invoke(pkg, INSTANCE.restoreMode((String) MapsKt.getValue(this.modes, pkg))).booleanValue()) {
                remove(pkg);
            }
        }
        return this.modes.isEmpty();
    }

    private final void save() {
        Object objValueOf;
        File f = this.file;
        if (f == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AudioMuteLedger $this$save_u24lambda_u243 = this;
            if ($this$save_u24lambda_u243.modes.isEmpty()) {
                objValueOf = Boolean.valueOf(f.delete());
            } else {
                File tmp = new File(f.getParentFile(), f.getName() + ".tmp");
                FilesKt.writeText$default(tmp, INSTANCE.format$app_githubDebug($this$save_u24lambda_u243.modes), null, 2, null);
                if (!tmp.renameTo(f)) {
                    throw new IllegalStateException("rename failed".toString());
                }
                objValueOf = Unit.INSTANCE;
            }
            Result.m13175constructorimpl(objValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: AudioMuteLedger.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0007J!\u0010\u000b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\rH\u0000¢\u0006\u0002\b\u000eJ!\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/cap/phone/shell/AudioMuteLedger$Companion;", "", "<init>", "()V", "LINE", "Lkotlin/text/Regex;", "restoreMode", "", "prior", "parseSetMode", "output", "format", "modes", "", "format$app_githubDebug", "parse", "text", "parse$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String restoreMode(String prior) {
            String str = prior;
            return ((str == null || str.length() == 0) || Intrinsics.areEqual(prior, "default")) ? "allow" : prior;
        }

        public final String parseSetMode(String output) {
            List<String> groupValues;
            Intrinsics.checkNotNullParameter(output, "output");
            MatchResult matchResultFind$default = Regex.find$default(new Regex("PLAY_AUDIO:\\s*([a-z_]+)"), output, 0, 2, null);
            if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) {
                return null;
            }
            return groupValues.get(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence format$lambda$0(Map.Entry it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getKey() + StringUtils.SPACE + it.getValue() + StringUtils.LF;
        }

        public final String format$app_githubDebug(Map<String, String> modes) {
            Intrinsics.checkNotNullParameter(modes, "modes");
            return CollectionsKt.joinToString$default(modes.entrySet(), "", null, null, 0, null, new Function1() { // from class: com.mibot.cap.phone.shell.AudioMuteLedger$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AudioMuteLedger.Companion.format$lambda$0((Map.Entry) obj);
                }
            }, 30, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MatchResult.Destructured parse$lambda$1(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MatchResult matchResultMatchEntire = AudioMuteLedger.LINE.matchEntire(StringsKt.trim((CharSequence) it).toString());
            if (matchResultMatchEntire != null) {
                return matchResultMatchEntire.getDestructured();
            }
            return null;
        }

        public final Map<String, String> parse$app_githubDebug(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            Sequence $this$associate$iv = SequencesKt.mapNotNull(StringsKt.lineSequence(text), new Function1() { // from class: com.mibot.cap.phone.shell.AudioMuteLedger$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AudioMuteLedger.Companion.parse$lambda$1((String) obj);
                }
            });
            Map destination$iv$iv = new LinkedHashMap();
            for (Object element$iv$iv : $this$associate$iv) {
                MatchResult.Destructured destructured = (MatchResult.Destructured) element$iv$iv;
                String pkg = destructured.getMatch().getGroupValues().get(1);
                String mode = destructured.getMatch().getGroupValues().get(2);
                Pair pair = TuplesKt.to(pkg, mode);
                destination$iv$iv.put(pair.getFirst(), pair.getSecond());
            }
            return destination$iv$iv;
        }
    }
}
