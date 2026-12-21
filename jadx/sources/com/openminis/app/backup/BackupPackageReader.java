package com.openminis.app.backup;

import com.mibot.cap.phone.setup.RootControl;
import com.omegabot.core.OmegaControl;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BackupPackageReader.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u000eJ\b\u0010\u0015\u001a\u00020\u0010H\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u000eJ\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002JR\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\b\b\u0002\u0010\u0014\u001a\u00020\u000e2:\b\u0002\u0010\u001d\u001a4\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001eJ\"\u0010$\u001a\u0004\u0018\u00010\u00032\u0006\u0010%\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010&\u001a\u00020\u0003J\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011¨\u0006("}, d2 = {"Lcom/openminis/app/backup/BackupPackageReader;", "", RootControl.PREFS, "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "TAG", "", "manifestFile", "getManifestFile", "()Ljava/io/File;", "manifestBytes", "", "readManifest", "Lcom/openminis/app/backup/BackupManifest;", "isEncrypted", "", "()Z", "assertNoUndeclaredEncryption", "", "manifest", "hasEncryptedMembers", "unlock", "Lcom/openminis/app/backup/BackupCrypto$Keys;", "passphrase", "verifyManifestAuthenticity", "keys", "verifyIntegrity", "", "onProgress", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "done", "total", "materialize", "logicalPath", "scratch", "memberNames", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class BackupPackageReader {
    public static final int $stable = 8;
    private final String TAG;
    private final File manifestFile;
    private final File root;

    public BackupPackageReader(File root) {
        Intrinsics.checkNotNullParameter(root, RootControl.PREFS);
        this.root = root;
        this.TAG = "Backup";
        this.manifestFile = new File(this.root, "manifest.json");
    }

    public final File getManifestFile() {
        return this.manifestFile;
    }

    public final byte[] manifestBytes() throws BackupException {
        if (!this.manifestFile.exists()) {
            throw new BackupException("Package has no manifest.json", null, 2, null);
        }
        return FilesKt.readBytes(this.manifestFile);
    }

    public final BackupManifest readManifest() throws BackupException {
        byte[] raw = manifestBytes();
        try {
            BackupManifest manifest = (BackupManifest) BackupFormat.INSTANCE.getJson().decodeFromString(BackupManifest.INSTANCE.serializer(), new String(raw, Charsets.UTF_8));
            String major = StringsKt.substringBefore(manifest.getFormat(), '/', "") + "/" + StringsKt.substringBefore$default(StringsKt.substringAfter(manifest.getFormat(), '/', ""), '.', (String) null, 2, (Object) null);
            if (!Intrinsics.areEqual(major, BackupFormat.CURRENT)) {
                throw new BackupException("This backup was created by a newer version of Omega (" + manifest.getFormat() + "). Please update the app.", null, 2, null);
            }
            return manifest;
        } catch (Exception e) {
            throw new BackupException("The backup's manifest could not be read.", e);
        }
    }

    public final boolean isEncrypted() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            BackupPackageReader $this$_get_isEncrypted__u24lambda_u240 = this;
            obj = Result.constructor-impl(Boolean.valueOf($this$_get_isEncrypted__u24lambda_u240.readManifest().getEncryption() != null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public static /* synthetic */ void assertNoUndeclaredEncryption$default(BackupPackageReader backupPackageReader, BackupManifest backupManifest, int i, Object obj) throws BackupException {
        if ((i & 1) != 0) {
            backupManifest = backupPackageReader.readManifest();
        }
        backupPackageReader.assertNoUndeclaredEncryption(backupManifest);
    }

    public final void assertNoUndeclaredEncryption(BackupManifest manifest) throws BackupException {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        if (manifest.getEncryption() == null && hasEncryptedMembers()) {
            throw new BackupException("This package contains encrypted content but its manifest declares none — it may have been modified.", null, 2, null);
        }
    }

    private final boolean hasEncryptedMembers() {
        boolean z;
        Sequence $this$any$iv = FilesKt.walkTopDown(this.root);
        Iterator it = $this$any$iv.iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                return false;
            }
            Object element$iv = it.next();
            File it2 = (File) element$iv;
            if (it2.isFile() && Intrinsics.areEqual(FilesKt.getExtension(it2), "enc")) {
                z = true;
            }
        } while (!z);
        return true;
    }

    public static /* synthetic */ BackupCrypto.Keys unlock$default(BackupPackageReader backupPackageReader, String str, BackupManifest backupManifest, int i, Object obj) throws BackupException {
        if ((i & 2) != 0) {
            backupManifest = backupPackageReader.readManifest();
        }
        return backupPackageReader.unlock(str, backupManifest);
    }

    public final BackupCrypto.Keys unlock(String passphrase, BackupManifest manifest) throws BackupCrypto.WrongPassphraseException, BackupException, BackupCrypto.ManifestTamperedException, BackupCrypto.UnsupportedKDFException, BackupCrypto.CorruptMemberException {
        Intrinsics.checkNotNullParameter(passphrase, "passphrase");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        BackupManifest.Encryption encryption = manifest.getEncryption();
        if (encryption == null) {
            throw new BackupException("This package is not encrypted.", null, 2, null);
        }
        if (!Intrinsics.areEqual(encryption.getScheme(), BackupCrypto.SCHEME)) {
            throw new BackupException("This backup uses an unsupported encryption scheme (" + encryption.getScheme() + "). Please update the app.", null, 2, null);
        }
        BackupCrypto.Keys keys = BackupCrypto.INSTANCE.deriveKeys(passphrase, encryption.getKdf());
        if (!BackupCrypto.INSTANCE.verifierMatches(encryption.getVerifier(), keys)) {
            keys.destroy();
            throw new BackupCrypto.WrongPassphraseException();
        }
        verifyManifestAuthenticity(manifest, keys);
        return keys;
    }

    private final void verifyManifestAuthenticity(BackupManifest manifest, BackupCrypto.Keys keys) throws BackupCrypto.ManifestTamperedException {
        File sidecar = new File(this.root, "manifest.mac");
        if (sidecar.exists()) {
            BackupCrypto.INSTANCE.verifyManifestMac(manifestBytes(), FilesKt.readText$default(sidecar, (Charset) null, 1, (Object) null), keys.getMacKey());
        } else if (manifest.getManifestMac() != null) {
            AppLogger.INSTANCE.info(this.TAG, "[Backup] package carries only the legacy embedded manifest_mac; skipping MAC check (integrity hashes still apply)");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List verifyIntegrity$default(BackupPackageReader backupPackageReader, BackupManifest backupManifest, Function2 function2, int i, Object obj) throws BackupException {
        if ((i & 1) != 0) {
            backupManifest = backupPackageReader.readManifest();
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        return backupPackageReader.verifyIntegrity(backupManifest, function2);
    }

    public final List<String> verifyIntegrity(BackupManifest manifest, Function2<? super Integer, ? super Integer, Unit> onProgress) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        List failures = new ArrayList();
        int total = manifest.getIntegrity().size();
        int done = 0;
        for (Map.Entry<String, String> entry : manifest.getIntegrity().entrySet()) {
            String path = entry.getKey();
            String expected = entry.getValue();
            File file = new File(this.root, path);
            if (!file.exists() || !Intrinsics.areEqual(BackupBlobStore.INSTANCE.sha256OfFile(file), expected)) {
                failures.add(path);
            }
            done++;
            if (onProgress != null) {
                onProgress.invoke(Integer.valueOf(done), Integer.valueOf(total));
            }
        }
        if (!failures.isEmpty()) {
            AppLogger.INSTANCE.error(this.TAG, "[Backup] integrity check failed for " + failures.size() + " member(s)");
        }
        return failures;
    }

    public final File materialize(String logicalPath, BackupCrypto.Keys keys, File scratch) throws BackupException {
        Intrinsics.checkNotNullParameter(logicalPath, "logicalPath");
        Intrinsics.checkNotNullParameter(scratch, "scratch");
        File plain = new File(this.root, logicalPath);
        if (plain.exists()) {
            return plain;
        }
        File encrypted = new File(this.root, logicalPath + ".enc");
        if (!encrypted.exists()) {
            return null;
        }
        if (keys == null) {
            throw new BackupException("This backup is encrypted — a passphrase is required to read " + logicalPath + ".", null, 2, null);
        }
        byte[] key = Intrinsics.areEqual(logicalPath, "secrets.json") ? keys.getSecretsKey() : keys.getDataKey();
        File out = new File(scratch, logicalPath);
        File parentFile = out.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        BackupCrypto.INSTANCE.decryptFile(encrypted, out, key, logicalPath + ".enc");
        return out;
    }

    public final List<String> memberNames() throws IOException {
        final File base = this.root.getCanonicalFile();
        Intrinsics.checkNotNull(base);
        return SequencesKt.toList(SequencesKt.map(SequencesKt.filter(FilesKt.walkTopDown(base), new Function1() { // from class: com.openminis.app.backup.BackupPackageReader$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BackupPackageReader.memberNames$lambda$3((File) obj));
            }
        }), new Function1() { // from class: com.openminis.app.backup.BackupPackageReader$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return BackupPackageReader.memberNames$lambda$4(base, (File) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean memberNames$lambda$3(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String memberNames$lambda$4(File $base, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull($base);
        String path = FilesKt.relativeTo(it, $base).getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return StringsKt.removeSuffix(StringsKt.replace$default(path, File.separatorChar, '/', false, 4, (Object) null), ".enc");
    }
}
