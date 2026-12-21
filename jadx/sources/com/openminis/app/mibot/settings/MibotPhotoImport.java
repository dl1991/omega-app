package com.openminis.app.mibot.settings;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.exifinterface.media.ExifInterface;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.provider.voice.CloudAsrProtocols;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BackgroundThemeScreen.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/mibot/settings/MibotPhotoImport;", "", "<init>", "()V", "import", "Lcom/openminis/app/mibot/settings/MibotPhotoImport$Result;", "ctx", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "decode", "Landroid/graphics/Bitmap;", "target", "", "Result", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MibotPhotoImport {
    public static final int $stable = 0;
    public static final MibotPhotoImport INSTANCE = new MibotPhotoImport();

    /* JADX INFO: compiled from: BackgroundThemeScreen.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/openminis/app/mibot/settings/MibotPhotoImport$Result;", "", "path", "", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getError", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        public static final int $stable = 0;
        private final String error;
        private final String path;

        public Result(String path, String error) {
            this.path = path;
            this.error = error;
        }

        public final String getError() {
            return this.error;
        }

        public final String getPath() {
            return this.path;
        }
    }

    private MibotPhotoImport() {
    }

    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final Result m10011import(Context ctx, Uri uri) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(uri, "uri");
        DisplayMetrics dm = ctx.getResources().getDisplayMetrics();
        int target = RangesKt.coerceIn((int) (Math.max(dm.widthPixels, dm.heightPixels) * 1.15f), 1280, CloudAsrProtocols.XUNFEI_CHUNK_BYTES);
        try {
            Bitmap decoded = decode(ctx, uri, target);
            if (decoded == null) {
                return new Result(null, LangKt.tc(ctx, "不支持的图片格式", "unsupported image format"));
            }
            try {
                File $this$import_u24lambda_u240 = new File(ctx.getFilesDir(), "glass");
                $this$import_u24lambda_u240.mkdirs();
                File out = new File($this$import_u24lambda_u240, "backdrop_" + System.currentTimeMillis() + ".jpg");
                FileOutputStream fileOutputStream = new FileOutputStream(out);
                try {
                    FileOutputStream it = fileOutputStream;
                    decoded.compress(Bitmap.CompressFormat.JPEG, 90, it);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    decoded.recycle();
                    if (out.length() == 0) {
                        return new Result(null, LangKt.tc(ctx, "保存失败", "couldn't save"));
                    }
                    File[] fileArrListFiles = $this$import_u24lambda_u240.listFiles();
                    if (fileArrListFiles != null) {
                        Collection destination$iv$iv = new ArrayList();
                        int length = fileArrListFiles.length;
                        int i = 0;
                        while (i < length) {
                            File it2 = fileArrListFiles[i];
                            File[] fileArr = fileArrListFiles;
                            if (!Intrinsics.areEqual(it2, out)) {
                                destination$iv$iv.add(it2);
                            }
                            i++;
                            fileArrListFiles = fileArr;
                        }
                        Iterable $this$forEach$iv = (List) destination$iv$iv;
                        for (Object element$iv : $this$forEach$iv) {
                            File it3 = (File) element$iv;
                            it3.delete();
                        }
                    }
                    return new Result(out.getAbsolutePath(), null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "save failed";
                }
                return new Result(null, message);
            }
        } catch (OutOfMemoryError e2) {
            return new Result(null, LangKt.tc(ctx, "图片太大（内存不足）", "image too large (out of memory)"));
        } catch (SecurityException e3) {
            return new Result(null, LangKt.tc(ctx, "没有读取权限，请换用相册选择", "no permission to read it — pick from the gallery"));
        } catch (Exception e4) {
            String message2 = e4.getMessage();
            if (message2 == null) {
                message2 = e4.getClass().getSimpleName();
            }
            return new Result(null, message2);
        }
    }

    private final Bitmap decode(Context ctx, Uri uri, final int target) throws FileNotFoundException {
        Object objM13175constructorimpl;
        Float fValueOf;
        float f;
        if (Build.VERSION.SDK_INT >= 28) {
            ImageDecoder.Source src = ImageDecoder.createSource(ctx.getContentResolver(), uri);
            Intrinsics.checkNotNullExpressionValue(src, "createSource(...)");
            return ImageDecoder.decodeBitmap(src, new ImageDecoder.OnHeaderDecodedListener() { // from class: com.openminis.app.mibot.settings.MibotPhotoImport$$ExternalSyntheticLambda0
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    MibotPhotoImport.decode$lambda$4(target, imageDecoder, imageInfo, source);
                }
            });
        }
        ContentResolver resolver = ctx.getContentResolver();
        BitmapFactory.Options $this$decode_u24lambda_u245 = new BitmapFactory.Options();
        $this$decode_u24lambda_u245.inJustDecodeBounds = true;
        InputStream inputStreamOpenInputStream = resolver.openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            InputStream inputStream = inputStreamOpenInputStream;
            try {
                InputStream it = inputStream;
                BitmapFactory.decodeStream(it, null, $this$decode_u24lambda_u245);
                CloseableKt.closeFinally(inputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        }
        if ($this$decode_u24lambda_u245.outWidth <= 0 || $this$decode_u24lambda_u245.outHeight <= 0) {
            return null;
        }
        int sample = 1;
        while (Math.max(sample, $this$decode_u24lambda_u245.outHeight) / (sample * 2) >= target) {
            sample *= 2;
        }
        InputStream inputStreamOpenInputStream2 = resolver.openInputStream(uri);
        if (inputStreamOpenInputStream2 != null) {
            InputStream inputStream2 = inputStreamOpenInputStream2;
            try {
                InputStream it2 = inputStream2;
                BitmapFactory.Options $this$decode_u24lambda_u248_u24lambda_u247 = new BitmapFactory.Options();
                $this$decode_u24lambda_u248_u24lambda_u247.inSampleSize = sample;
                Unit unit = Unit.INSTANCE;
                Bitmap decoded = BitmapFactory.decodeStream(it2, null, $this$decode_u24lambda_u248_u24lambda_u247);
                CloseableKt.closeFinally(inputStream2, null);
                if (decoded != null) {
                    try {
                        kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                        MibotPhotoImport mibotPhotoImport = this;
                        InputStream inputStreamOpenInputStream3 = resolver.openInputStream(uri);
                        if (inputStreamOpenInputStream3 != null) {
                            InputStream inputStream3 = inputStreamOpenInputStream3;
                            try {
                                InputStream it3 = inputStream3;
                                switch (new ExifInterface(it3).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1)) {
                                    case 3:
                                        f = 180.0f;
                                        break;
                                    case 6:
                                        f = 90.0f;
                                        break;
                                    case 8:
                                        f = 270.0f;
                                        break;
                                    default:
                                        f = 0.0f;
                                        break;
                                }
                                fValueOf = Float.valueOf(f);
                                CloseableKt.closeFinally(inputStream3, null);
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(inputStream3, th3);
                                    throw th4;
                                }
                            }
                        } else {
                            fValueOf = null;
                        }
                        objM13175constructorimpl = kotlin.Result.m13175constructorimpl(fValueOf);
                    } catch (Throwable th5) {
                        kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                        objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th5));
                    }
                    Float f2 = (Float) (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                    float rotation = f2 != null ? f2.floatValue() : 0.0f;
                    if (rotation == 0.0f) {
                        return decoded;
                    }
                    int width = decoded.getWidth();
                    int height = decoded.getHeight();
                    Matrix $this$decode_u24lambda_u2411 = new Matrix();
                    $this$decode_u24lambda_u2411.postRotate(rotation);
                    Unit unit2 = Unit.INSTANCE;
                    return Bitmap.createBitmap(decoded, 0, 0, width, height, $this$decode_u24lambda_u2411, true);
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    CloseableKt.closeFinally(inputStream2, th6);
                    throw th7;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void decode$lambda$4(int $target, ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "<unused var>");
        int w = info.getSize().getWidth();
        int h = info.getSize().getHeight();
        float scale = Math.min(1.0f, $target / RangesKt.coerceAtLeast(Math.max(w, h), 1));
        if (scale < 1.0f) {
            decoder.setTargetSize(RangesKt.coerceAtLeast((int) (w * scale), 1), RangesKt.coerceAtLeast((int) (h * scale), 1));
        }
        decoder.setAllocator(1);
        decoder.setMutableRequired(false);
    }
}
