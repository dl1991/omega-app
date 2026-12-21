package com.openminis.app.provider;

import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: ImageBudget.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0001H&J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0001H&J \u0010\u000f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H&J(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0001H&¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/provider/ImageCodec;", "", "bounds", "Lkotlin/Pair;", "", "input", "", "decode", "inSampleSize", "decodeFile", "path", "", "width", "bitmap", "height", "scale", "compress", "", "png", "", "quality", "out", "Ljava/io/OutputStream;", "recycle", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ImageCodec {
    Pair<Integer, Integer> bounds(byte[] input);

    void compress(Object bitmap, boolean png, int quality, OutputStream out);

    Object decode(byte[] input);

    Object decode(byte[] input, int inSampleSize);

    Object decodeFile(String path);

    int height(Object bitmap);

    void recycle(Object bitmap);

    Object scale(Object bitmap, int width, int height);

    int width(Object bitmap);
}
