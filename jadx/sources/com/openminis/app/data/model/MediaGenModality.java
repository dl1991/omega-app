package com.openminis.app.data.model;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.mibot.core.verify.Verifier;
import com.openminis.app.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MediaGenModality.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\bJ\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\bJ2\u0010\u0012\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/data/model/MediaGenModality;", "", "<init>", "()V", "SPLIT", "Lkotlin/text/Regex;", "IMAGE_TOKENS", "", "", "IMAGE_SUBSTRINGS", "", "NOT_GENERATOR", "VIDEO_TOKENS", "isImageGenerator", "", "id", "displayName", "isVideoGenerator", "infer", "Lkotlin/Pair;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaGenModality {
    public static final MediaGenModality INSTANCE = new MediaGenModality();
    private static final Regex SPLIT = new Regex("[-_/.: ]+");
    private static final Set<String> IMAGE_TOKENS = SetsKt.setOf((Object[]) new String[]{Verifier.IMAGE, "images", "imagen", "dall", "dalle", "flux", "sdxl", "sd3", "sd", "seedream", "midjourney", "mj", "kolors", "cogview", "wanx", "recraft", "ideogram", "hidream", "jimeng", "txt2img", "t2i", "img2img", BuildConfig.UPDATE_CHANNEL, "playground", "nano", "banana"});
    private static final List<String> IMAGE_SUBSTRINGS = CollectionsKt.listOf((Object[]) new String[]{"gpt-image", "dall-e", "dalle", "imagen", "stable-diffusion", "seedream", "flux", "qwen-image", "hunyuan-image", "-image-", "image-gen", "nano-banana", "cogview", "wanx"});
    private static final List<String> NOT_GENERATOR = CollectionsKt.listOf((Object[]) new String[]{"vision", "-vl", "vl-", OptionalModuleUtils.OCR, "embedding", "embed", "caption", "understand"});
    private static final Set<String> VIDEO_TOKENS = SetsKt.setOf((Object[]) new String[]{"video", "videos", "sora", "veo", "veo2", "veo3", "kling", "seedance", "hailuo", "vidu", "t2v", "i2v", "runway", "pika", "hunyuanvideo", "cogvideox"});
    public static final int $stable = 8;

    private MediaGenModality() {
    }

    public static /* synthetic */ boolean isImageGenerator$default(MediaGenModality mediaGenModality, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return mediaGenModality.isImageGenerator(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0183  */
    public final boolean isImageGenerator(String id, String displayName) {
        boolean z;
        boolean strong;
        boolean z2;
        boolean pair;
        boolean z3;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        String hay = (id + StringUtils.SPACE + displayName).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(hay, "toLowerCase(...)");
        Iterable $this$any$iv = NOT_GENERATOR;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    if (StringsKt.contains$default((CharSequence) hay, (CharSequence) element$iv, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        Iterable $this$filter$iv = SPLIT.split(hay, 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Set tokens = CollectionsKt.toSet((List) destination$iv$iv);
        Set $this$any$iv2 = tokens;
        if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
            Iterator it2 = $this$any$iv2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object element$iv2 = it2.next();
                    String it3 = (String) element$iv2;
                    if (IMAGE_TOKENS.contains(it3) && !SetsKt.setOf((Object[]) new String[]{BuildConfig.UPDATE_CHANNEL, "nano", "banana", "sd", "mj", "playground"}).contains(it3)) {
                        strong = true;
                        break;
                    }
                } else {
                    strong = false;
                    break;
                }
            }
        } else {
            strong = false;
        }
        if ((!tokens.contains(BuildConfig.UPDATE_CHANNEL) || !tokens.contains("diffusion")) && (!tokens.contains("nano") || !tokens.contains("banana"))) {
            if (tokens.contains("sd")) {
                Set $this$any$iv3 = tokens;
                if (!($this$any$iv3 instanceof Collection) || !$this$any$iv3.isEmpty()) {
                    Iterator it4 = $this$any$iv3.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            Object element$iv3 = it4.next();
                            String it5 = (String) element$iv3;
                            if (StringsKt.startsWith$default(it5, "xl", false, 2, (Object) null) || new Regex("\\d+(\\.\\d+)?").matches(it5)) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                pair = z2;
            }
        }
        if (!strong && !pair) {
            Iterable $this$any$iv4 = IMAGE_SUBSTRINGS;
            if (($this$any$iv4 instanceof Collection) && ((Collection) $this$any$iv4).isEmpty()) {
                z3 = false;
            } else {
                for (Object element$iv4 : $this$any$iv4) {
                    if (StringsKt.contains$default((CharSequence) hay, (CharSequence) element$iv4, false, 2, (Object) null)) {
                        z3 = true;
                    }
                }
                z3 = false;
            }
            if (!z3) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean isVideoGenerator$default(MediaGenModality mediaGenModality, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return mediaGenModality.isVideoGenerator(str, str2);
    }

    public final boolean isVideoGenerator(String id, String displayName) {
        boolean z;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        String hay = (id + StringUtils.SPACE + displayName).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(hay, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) hay, (CharSequence) "understand", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) hay, (CharSequence) "-vl", false, 2, (Object) null)) {
            return false;
        }
        Iterable $this$filter$iv = SPLIT.split(hay, 0);
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable tokens = CollectionsKt.toSet((List) destination$iv$iv);
        Iterable $this$any$iv = tokens;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it3 = $this$any$iv.iterator();
            while (true) {
                if (it3.hasNext()) {
                    Object element$iv = it3.next();
                    String it4 = (String) element$iv;
                    if (VIDEO_TOKENS.contains(it4)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        return z || new Regex("wan2\\.?\\d").containsMatchIn(hay);
    }

    public static /* synthetic */ Pair infer$default(MediaGenModality mediaGenModality, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return mediaGenModality.infer(str, str2);
    }

    public final Pair<List<String>, List<String>> infer(String id, String displayName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        if (isVideoGenerator(id, displayName)) {
            return TuplesKt.to(CollectionsKt.listOf("text"), CollectionsKt.listOf("video"));
        }
        if (isImageGenerator(id, displayName)) {
            return TuplesKt.to(CollectionsKt.listOf("text"), CollectionsKt.listOf(Verifier.IMAGE));
        }
        return null;
    }
}
