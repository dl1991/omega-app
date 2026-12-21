package com.openminis.app.share;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import com.openminis.app.MinisApp;
import com.openminis.app.R;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.i18n.LocaleWrap;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ShareReceiverActivity.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u0016\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u001e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J\u001e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J\u001e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00102\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0010H\u0002J\u0018\u0010#\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010$\u001a\u00020\u0010H\u0002J\b\u0010%\u001a\u00020\u0005H\u0002J\u0010\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020(H\u0002J,\u0010)\u001a\u0004\u0018\u0001H*\"\n\b\u0000\u0010*\u0018\u0001*\u00020+2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u0010H\u0082\b¢\u0006\u0002\u0010-J9\u0010.\u001a\u0016\u0012\u0004\u0012\u0002H*\u0018\u00010/j\n\u0012\u0004\u0012\u0002H*\u0018\u0001`0\"\n\b\u0000\u0010*\u0018\u0001*\u00020+2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u0010H\u0082\b¨\u00062"}, d2 = {"Lcom/openminis/app/share/ShareReceiverActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "finishWithAttachmentFlow", "items", "", "Lcom/openminis/app/share/PendingShare$Item;", "providerExportJsonOrNull", "", "item", "promptProviderImportOrAttach", "", "json", "importProviderJson", "toast", "msg", "handleSingleSend", "intent", "Landroid/content/Intent;", "out", "", "handleMultipleSend", "handleView", "copyUriToStaging", "uri", "Landroid/net/Uri;", "mimeType", "guessExtension", "shortId", "launchMainActivity", "mainActivityIntent", "flags", "", "getParcelableExtra", "T", "Landroid/os/Parcelable;", "key", "(Landroid/content/Intent;Ljava/lang/String;)Landroid/os/Parcelable;", "getParcelableArrayListExtra", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareReceiverActivity extends ComponentActivity {
    public static final int $stable = 0;
    private static final int INLINE_TEXT_LIMIT = 1000;
    private static final String TAG = "ShareReceiver";

    /* JADX INFO: compiled from: ShareReceiverActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SingleSendSource.values().length];
            try {
                iArr[SingleSendSource.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SingleSendSource.STREAM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ShareHandoffPolicy.Outcome.values().length];
            try {
                iArr2[ShareHandoffPolicy.Outcome.LAUNCHED.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[ShareHandoffPolicy.Outcome.LAUNCHED_VIA_FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[ShareHandoffPolicy.Outcome.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    protected void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(LocaleWrap.INSTANCE.wrap(newBase));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0061 A[Catch: all -> 0x0086, TryCatch #1 {all -> 0x0086, blocks: (B:3:0x000e, B:5:0x0014, B:8:0x001c, B:12:0x0026, B:15:0x002f, B:16:0x003a, B:19:0x0043, B:20:0x004e, B:22:0x0056, B:23:0x0061, B:25:0x0069, B:27:0x006f), top: B:47:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 A[Catch: all -> 0x0086, TryCatch #1 {all -> 0x0086, blocks: (B:3:0x000e, B:5:0x0014, B:8:0x001c, B:12:0x0026, B:15:0x002f, B:16:0x003a, B:19:0x0043, B:20:0x004e, B:22:0x0056, B:23:0x0061, B:25:0x0069, B:27:0x006f), top: B:47:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    protected void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intent intent;
        String action;
        super.onCreate(savedInstanceState);
        List items = new ArrayList();
        String strProviderExportJsonOrNull = null;
        try {
            Intent intent2 = getIntent();
            String action2 = intent2 != null ? intent2.getAction() : null;
            if (action2 != null) {
                switch (action2) {
                    case "android.intent.action.SEND":
                        Intent intent3 = getIntent();
                        Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
                        handleSingleSend(intent3, items);
                        break;
                    case "android.intent.action.VIEW":
                        Intent intent4 = getIntent();
                        Intrinsics.checkNotNullExpressionValue(intent4, "getIntent(...)");
                        handleView(intent4, items);
                        break;
                    case "android.intent.action.SEND_MULTIPLE":
                        Intent intent5 = getIntent();
                        Intrinsics.checkNotNullExpressionValue(intent5, "getIntent(...)");
                        handleMultipleSend(intent5, items);
                        break;
                    default:
                        AppLogger appLogger = AppLogger.INSTANCE;
                        intent = getIntent();
                        if (intent != null) {
                            action = intent.getAction();
                        } else {
                            action = null;
                        }
                        appLogger.warning(TAG, "unhandled action: " + action);
                        break;
                }
            } else {
                AppLogger appLogger2 = AppLogger.INSTANCE;
                intent = getIntent();
                if (intent != null) {
                    action = intent.getAction();
                } else {
                    action = null;
                }
                appLogger2.warning(TAG, "unhandled action: " + action);
            }
        } catch (Throwable e) {
            AppLogger.INSTANCE.error(TAG, "extraction failed: " + e.getMessage());
        }
        try {
            PendingShare.Item it = (PendingShare.Item) CollectionsKt.singleOrNull(items);
            if (it != null) {
                strProviderExportJsonOrNull = providerExportJsonOrNull(it);
            }
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "provider-JSON detection failed: " + t.getMessage());
        }
        String providerJson = strProviderExportJsonOrNull;
        if (providerJson == null || !promptProviderImportOrAttach(providerJson, items)) {
            finishWithAttachmentFlow(items);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void finishWithAttachmentFlow(List<PendingShare.Item> items) throws NoWhenBranchMatchedException {
        try {
            if (items.isEmpty()) {
                AppLogger.INSTANCE.info(TAG, "no shareable items extracted");
            } else {
                SharedShareStore.INSTANCE.savePendingShare((Context) this, new PendingShare(items, System.currentTimeMillis()));
            }
        } catch (Throwable e) {
            AppLogger.INSTANCE.error(TAG, "savePendingShare failed: " + e.getMessage());
        }
        launchMainActivity();
        try {
            finish();
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "finish() failed: " + t.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Multi-variable type inference failed */
    private final String providerExportJsonOrNull(PendingShare.Item item) {
        boolean looksLikeProvider;
        if (item.getKind() != PendingShare.Item.Kind.ATTACHMENT) {
            return null;
        }
        String name = item.getValue();
        if (!StringsKt.endsWith(name, ".json", true)) {
            return null;
        }
        File file = new File(SharedShareStore.INSTANCE.sharedFileDirectory((Context) this), name);
        if (!file.isFile() || file.length() > 1000000) {
            return null;
        }
        try {
            String text = FilesKt.readText(file, Charsets.UTF_8);
            try {
                JSONObject obj = new JSONObject(text);
                String strOptString = obj.optString("providerType");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (strOptString.length() > 0) {
                    String strOptString2 = obj.optString("credentialType");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    looksLikeProvider = (strOptString2.length() > 0) && obj.optJSONArray("models") != null;
                }
                if (looksLikeProvider) {
                    return text;
                }
                return null;
            } catch (Exception e) {
                return null;
            }
        } catch (Exception e2) {
            AppLogger.INSTANCE.warning(TAG, "providerExportJsonOrNull read failed: " + e2.getMessage());
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean promptProviderImportOrAttach(final String json, final List<PendingShare.Item> items) {
        try {
            new AlertDialog.Builder((Context) this).setTitle(getString(R.string.share_provider_json_title)).setMessage(getString(R.string.share_provider_json_message)).setPositiveButton(getString(R.string.share_provider_json_import), new DialogInterface.OnClickListener() { // from class: com.openminis.app.share.ShareReceiverActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ShareReceiverActivity.promptProviderImportOrAttach$lambda$1(this.f$0, json, dialogInterface, i);
                }
            }).setNegativeButton(getString(R.string.share_provider_json_attach), new DialogInterface.OnClickListener() { // from class: com.openminis.app.share.ShareReceiverActivity$$ExternalSyntheticLambda1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) throws NoWhenBranchMatchedException {
                    this.f$0.finishWithAttachmentFlow(items);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.openminis.app.share.ShareReceiverActivity$$ExternalSyntheticLambda2
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) throws NoWhenBranchMatchedException {
                    this.f$0.finishWithAttachmentFlow(items);
                }
            }).show();
            return true;
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "provider-import dialog could not be shown: " + t.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void promptProviderImportOrAttach$lambda$1(ShareReceiverActivity this$0, String $json, DialogInterface dialogInterface, int i) {
        try {
            this$0.importProviderJson($json);
        } catch (Throwable t) {
            AppLogger.INSTANCE.error(TAG, "provider import failed: " + t.getMessage());
        }
        this$0.finish();
    }

    private final void importProviderJson(String json) {
        MinisApp applicationContext = getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
        ProviderRepository repo = minisApp != null ? minisApp.getProviderRepositoryOrNull() : null;
        if (repo == null) {
            AppLogger.INSTANCE.warning(TAG, "providerRepository unavailable; cannot import");
            String string = getString(R.string.share_provider_json_import_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            toast(string);
            return;
        }
        String label = repo.importInstanceJSON(json);
        if (label != null) {
            AppLogger.INSTANCE.info(TAG, "imported provider \"" + label + "\" from shared JSON");
            String string2 = getString(R.string.share_provider_json_imported, new Object[]{label});
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            toast(string2);
            return;
        }
        AppLogger.INSTANCE.warning(TAG, "importInstanceJSON returned null");
        String string3 = getString(R.string.share_provider_json_import_failed);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        toast(string3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void toast(String msg) {
        Toast.makeText((Context) this, msg, 0).show();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void handleSingleSend(Intent intent, List<PendingShare.Item> out) throws NoWhenBranchMatchedException {
        Parcelable parcelableExtra;
        String it;
        String type = intent.getType();
        if (type == null) {
            type = "";
        }
        String text = intent.getStringExtra("android.intent.extra.TEXT");
        if (text == null || StringsKt.isBlank(text)) {
            text = null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[ShareReceiverActivityKt.singleSendSource(type, text != null).ordinal()]) {
            case 1:
                if (text == null) {
                    return;
                }
                if (text.length() <= INLINE_TEXT_LIMIT) {
                    out.add(new PendingShare.Item(PendingShare.Item.Kind.INLINE_TEXT, text));
                    return;
                }
                String name = "shared-text-" + shortId() + ".txt";
                FilesKt.writeText(new File(SharedShareStore.INSTANCE.sharedFileDirectory((Context) this), name), text, Charsets.UTF_8);
                out.add(new PendingShare.Item(PendingShare.Item.Kind.ATTACHMENT, name));
                return;
            case 2:
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelableExtra = (Parcelable) intent.getParcelableExtra("android.intent.extra.STREAM", Uri.class);
                } else {
                    parcelableExtra = intent.getParcelableExtra("android.intent.extra.STREAM");
                }
                Uri uri = (Uri) parcelableExtra;
                if (uri != null && (it = copyUriToStaging(uri, type)) != null) {
                    out.add(new PendingShare.Item(PendingShare.Item.Kind.ATTACHMENT, it));
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void handleMultipleSend(Intent intent, List<PendingShare.Item> out) {
        ArrayList parcelableArrayListExtra;
        String type = intent.getType();
        if (type == null) {
            type = "";
        }
        if (Build.VERSION.SDK_INT >= 33) {
            parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM", Uri.class);
        } else {
            parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
        }
        if (parcelableArrayListExtra == null) {
            return;
        }
        ArrayList uris = parcelableArrayListExtra;
        Iterator it = uris.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Uri uri = (Uri) next;
            String it2 = copyUriToStaging(uri, type);
            if (it2 != null) {
                out.add(new PendingShare.Item(PendingShare.Item.Kind.ATTACHMENT, it2));
            }
        }
    }

    private final void handleView(Intent intent, List<PendingShare.Item> out) {
        Uri uri = intent.getData();
        if (uri == null) {
            AppLogger.INSTANCE.warning(TAG, "ACTION_VIEW with no data uri");
            return;
        }
        String type = intent.getType();
        if (type == null && (type = getContentResolver().getType(uri)) == null) {
            type = "";
        }
        AppLogger.INSTANCE.info(TAG, "ACTION_VIEW uri=" + uri + " type=" + type);
        String it = copyUriToStaging(uri, type);
        if (it != null) {
            out.add(new PendingShare.Item(PendingShare.Item.Kind.ATTACHMENT, it));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String copyUriToStaging(Uri uri, String mimeType) {
        String str;
        String ext = guessExtension(mimeType, uri);
        if (StringsKt.startsWith$default(mimeType, "image/", false, 2, (Object) null)) {
            str = "shared-image";
        } else {
            str = StringsKt.startsWith$default(mimeType, "video/", false, 2, (Object) null) ? "shared-video" : "shared";
        }
        String prefix = str;
        String name = prefix + "-" + shortId() + (ext.length() > 0 ? "." + ext : "");
        File dest = new File(SharedShareStore.INSTANCE.sharedFileDirectory((Context) this), name);
        try {
            InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    InputStream input = inputStream;
                    FileOutputStream fileOutputStream = new FileOutputStream(dest);
                    try {
                        FileOutputStream it = fileOutputStream;
                        long jCopyTo$default = ByteStreamsKt.copyTo$default(input, it, 0, 2, (Object) null);
                        CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                        Long.valueOf(jCopyTo$default);
                        CloseableKt.closeFinally(inputStream, (Throwable) null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStream, th3);
                        throw th4;
                    }
                }
            }
            return name;
        } catch (Exception e) {
            AppLogger.INSTANCE.warning(TAG, "copyUriToStaging(" + uri + "): " + e.getMessage());
            return null;
        }
    }

    private final String guessExtension(String mimeType, Uri uri) {
        String it;
        MimeTypeMap mm = MimeTypeMap.getSingleton();
        String fromMime = mm.getExtensionFromMimeType(StringsKt.substringBefore$default(mimeType, ';', (String) null, 2, (Object) null));
        String str = fromMime;
        boolean z = false;
        if (!(str == null || StringsKt.isBlank(str))) {
            return fromMime;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null || (it = StringsKt.substringAfterLast(lastPathSegment, '.', "")) == null) {
            return "";
        }
        int length = it.length();
        if (1 <= length && length < 7) {
            z = true;
        }
        String str2 = z ? it : null;
        return str2 == null ? "" : str2;
    }

    private final String shortId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.take(string, 8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void launchMainActivity() throws NoWhenBranchMatchedException {
        ShareHandoffPolicy.Outcome outcome = ShareHandoffPolicy.INSTANCE.handOff(new Function0() { // from class: com.openminis.app.share.ShareReceiverActivity$$ExternalSyntheticLambda3
            public final Object invoke() {
                return ShareReceiverActivity.launchMainActivity$lambda$11(this.f$0);
            }
        }, new Function0() { // from class: com.openminis.app.share.ShareReceiverActivity$$ExternalSyntheticLambda4
            public final Object invoke() {
                return ShareReceiverActivity.launchMainActivity$lambda$12(this.f$0);
            }
        }, new Function2() { // from class: com.openminis.app.share.ShareReceiverActivity$$ExternalSyntheticLambda5
            public final Object invoke(Object obj, Object obj2) {
                return ShareReceiverActivity.launchMainActivity$lambda$13((String) obj, (Throwable) obj2);
            }
        });
        switch (WhenMappings.$EnumSwitchMapping$1[outcome.ordinal()]) {
            case 1:
                return;
            case 2:
                AppLogger.INSTANCE.info(TAG, "MainActivity launched via NEW_TASK-only fallback");
                return;
            case 3:
                try {
                    String string = getString(R.string.share_open_app_failed);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    toast(string);
                    return;
                } catch (Throwable t) {
                    AppLogger.INSTANCE.warning(TAG, "failure toast failed: " + t.getMessage());
                    return;
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchMainActivity$lambda$11(ShareReceiverActivity this$0) {
        this$0.startActivity(this$0.mainActivityIntent(335544320));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchMainActivity$lambda$12(ShareReceiverActivity this$0) {
        this$0.startActivity(this$0.mainActivityIntent(268435456));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchMainActivity$lambda$13(String stage, Throwable t) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(t, "t");
        AppLogger.INSTANCE.error(TAG, stage + " startActivity(MainActivity) failed: " + t.getClass().getSimpleName() + ": " + t.getMessage());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Intent mainActivityIntent(int flags) {
        Intent $this$mainActivityIntent_u24lambda_u2414 = new Intent((Context) this, Class.forName("com.openminis.app.MainActivity"));
        $this$mainActivityIntent_u24lambda_u2414.addFlags(flags);
        $this$mainActivityIntent_u24lambda_u2414.putExtra("shared_content", true);
        return $this$mainActivityIntent_u24lambda_u2414;
    }

    private final /* synthetic */ <T extends Parcelable> T getParcelableExtra(Intent intent, String key) {
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return (T) intent.getParcelableExtra(key, Parcelable.class);
        }
        return (T) intent.getParcelableExtra(key);
    }

    private final /* synthetic */ <T extends Parcelable> ArrayList<T> getParcelableArrayListExtra(Intent intent, String key) {
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return intent.getParcelableArrayListExtra(key, Parcelable.class);
        }
        return intent.getParcelableArrayListExtra(key);
    }
}
