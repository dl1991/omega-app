package com.openminis.app.ui.preview;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.text.Editable;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;

/* JADX INFO: compiled from: WebViewHolder.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J0\u0010\u000b\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J0\u0010\u0011\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J:\u0010\u0012\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0016¨\u0006\u0015"}, d2 = {"com/openminis/app/ui/preview/WebViewHolder$webView$1$3", "Landroid/webkit/WebChromeClient;", "onReceivedTitle", "", "view", "Landroid/webkit/WebView;", ChatSearchUnits.TITLE, "", "onReceivedIcon", "icon", "Landroid/graphics/Bitmap;", "onJsAlert", "", ImagesContract.URL, "message", "result", "Landroid/webkit/JsResult;", "onJsConfirm", "onJsPrompt", "defaultValue", "Landroid/webkit/JsPromptResult;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewHolder$webView$1$3 extends WebChromeClient {
    final /* synthetic */ WebViewHolder this$0;

    WebViewHolder$webView$1$3(WebViewHolder $receiver) {
        this.this$0 = $receiver;
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView view, String title) {
        String str = title;
        if (!(str == null || str.length() == 0)) {
            this.this$0.setPageTitle(title);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView view, Bitmap icon) {
        if (icon != null) {
            this.this$0.setPageFavicon(icon);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView view, String url, String message, final JsResult result) {
        Context ctx;
        if (view == null || (ctx = view.getContext()) == null) {
            if (result != null) {
                result.cancel();
            }
            return false;
        }
        if (ctx instanceof Activity) {
            new AlertDialog.Builder(ctx).setMessage(message == null ? "" : message).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.openminis.app.ui.preview.WebViewHolder$webView$1$3$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WebViewHolder$webView$1$3.onJsAlert$lambda$1(result, dialogInterface, i);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.openminis.app.ui.preview.WebViewHolder$webView$1$3$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    WebViewHolder$webView$1$3.onJsAlert$lambda$2(result, dialogInterface);
                }
            }).show();
            return true;
        }
        if (result != null) {
            result.cancel();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onJsAlert$lambda$1(JsResult $result, DialogInterface dialogInterface, int i) {
        if ($result != null) {
            $result.confirm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onJsAlert$lambda$2(JsResult $result, DialogInterface it) {
        if ($result != null) {
            $result.cancel();
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView view, String url, String message, final JsResult result) {
        Context ctx;
        if (view == null || (ctx = view.getContext()) == null) {
            if (result != null) {
                result.cancel();
            }
            return false;
        }
        if (ctx instanceof Activity) {
            new AlertDialog.Builder(ctx).setMessage(message == null ? "" : message).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.openminis.app.ui.preview.WebViewHolder$webView$1$3$$ExternalSyntheticLambda5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WebViewHolder$webView$1$3.onJsConfirm$lambda$4(result, dialogInterface, i);
                }
            }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.openminis.app.ui.preview.WebViewHolder$webView$1$3$$ExternalSyntheticLambda6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WebViewHolder$webView$1$3.onJsConfirm$lambda$5(result, dialogInterface, i);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.openminis.app.ui.preview.WebViewHolder$webView$1$3$$ExternalSyntheticLambda7
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    WebViewHolder$webView$1$3.onJsConfirm$lambda$6(result, dialogInterface);
                }
            }).show();
            return true;
        }
        if (result != null) {
            result.cancel();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onJsConfirm$lambda$4(JsResult $result, DialogInterface dialogInterface, int i) {
        if ($result != null) {
            $result.confirm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onJsConfirm$lambda$5(JsResult $result, DialogInterface dialogInterface, int i) {
        if ($result != null) {
            $result.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onJsConfirm$lambda$6(JsResult $result, DialogInterface it) {
        if ($result != null) {
            $result.cancel();
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView view, String url, String message, String defaultValue, final JsPromptResult result) {
        Context ctx;
        if (view == null || (ctx = view.getContext()) == null) {
            if (result != null) {
                result.cancel();
            }
            return false;
        }
        if (!(ctx instanceof Activity)) {
            if (result != null) {
                result.cancel();
            }
            return true;
        }
        final EditText $this$onJsPrompt_u24lambda_u248 = new EditText(ctx);
        $this$onJsPrompt_u24lambda_u248.setText(defaultValue == null ? "" : defaultValue);
        $this$onJsPrompt_u24lambda_u248.setSelection($this$onJsPrompt_u24lambda_u248.getText().length());
        int pad = (int) (16 * ((Activity) ctx).getResources().getDisplayMetrics().density);
        FrameLayout $this$onJsPrompt_u24lambda_u249 = new FrameLayout(ctx);
        $this$onJsPrompt_u24lambda_u249.setPadding(pad, pad / 2, pad, 0);
        $this$onJsPrompt_u24lambda_u249.addView($this$onJsPrompt_u24lambda_u248);
        new AlertDialog.Builder(ctx).setMessage(message != null ? message : "").setView($this$onJsPrompt_u24lambda_u249).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.openminis.app.ui.preview.WebViewHolder$webView$1$3$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WebViewHolder$webView$1$3.onJsPrompt$lambda$10(result, $this$onJsPrompt_u24lambda_u248, dialogInterface, i);
            }
        }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.openminis.app.ui.preview.WebViewHolder$webView$1$3$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WebViewHolder$webView$1$3.onJsPrompt$lambda$11(result, dialogInterface, i);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.openminis.app.ui.preview.WebViewHolder$webView$1$3$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                WebViewHolder$webView$1$3.onJsPrompt$lambda$12(result, dialogInterface);
            }
        }).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onJsPrompt$lambda$10(JsPromptResult $result, EditText $input, DialogInterface dialogInterface, int i) {
        if ($result != null) {
            Editable text = $input.getText();
            String string = text != null ? text.toString() : null;
            if (string == null) {
                string = "";
            }
            $result.confirm(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onJsPrompt$lambda$11(JsPromptResult $result, DialogInterface dialogInterface, int i) {
        if ($result != null) {
            $result.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onJsPrompt$lambda$12(JsPromptResult $result, DialogInterface it) {
        if ($result != null) {
            $result.cancel();
        }
    }
}
