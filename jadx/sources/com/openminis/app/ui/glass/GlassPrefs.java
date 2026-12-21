package com.openminis.app.ui.glass;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: GlassPrefs.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\u0015\u001a\u00020\u0016J\"\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/glass/GlassPrefs;", "", "<init>", "()V", "FILE", "", "K_ENABLED", "K_MODE", "K_PHOTO", "K_DIM", "K_STYLE", "K_SOLID", "K_FOG_PHOTO", "K_MOTION", "state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/ui/glass/GlassSettings;", "loaded", "", "prefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "flow", "Lkotlinx/coroutines/flow/StateFlow;", "update", "", "transform", "Lkotlin/Function1;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlassPrefs {
    private static final String FILE = "glass_ui";
    private static final String K_DIM = "dim";
    private static final String K_ENABLED = "enabled";
    private static final String K_FOG_PHOTO = "fog_over_photo";
    private static final String K_MODE = "backdrop_mode";
    private static final String K_MOTION = "backdrop_motion";
    private static final String K_PHOTO = "photo_path";
    private static final String K_SOLID = "solid_color";
    private static final String K_STYLE = "style";
    private static volatile boolean loaded;
    public static final GlassPrefs INSTANCE = new GlassPrefs();
    private static final MutableStateFlow<GlassSettings> state = StateFlowKt.MutableStateFlow(new GlassSettings(false, null, null, 0.0f, null, 0, false, null, 255, null));
    public static final int $stable = 8;

    private GlassPrefs() {
    }

    private final SharedPreferences prefs(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(FILE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final StateFlow<GlassSettings> flow(Context context) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!loaded) {
            synchronized (this) {
                if (!loaded) {
                    SharedPreferences p = INSTANCE.prefs(context);
                    MutableStateFlow<GlassSettings> mutableStateFlow = state;
                    GlassPrefs glassPrefs = INSTANCE;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        String string = p.getString(K_MODE, null);
                        if (string == null) {
                            string = "";
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(BackdropMode.valueOf(string));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    BackdropMode backdropMode = BackdropMode.AMBIENT;
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = backdropMode;
                    }
                    BackdropMode backdropMode2 = (BackdropMode) objM13175constructorimpl;
                    String it = p.getString(K_PHOTO, null);
                    String str = (it == null || !new File(it).exists()) ? null : it;
                    float fCoerceIn = RangesKt.coerceIn(p.getFloat(K_DIM, 0.55f), 0.0f, 0.9f);
                    GlassPrefs glassPrefs2 = INSTANCE;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        String string2 = p.getString(K_STYLE, null);
                        if (string2 == null) {
                            string2 = "";
                        }
                        objM13175constructorimpl2 = Result.m13175constructorimpl(GlassStyle.valueOf(string2));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    GlassStyle glassStyle = GlassStyle.DUSK;
                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                        objM13175constructorimpl2 = glassStyle;
                    }
                    GlassStyle glassStyle2 = (GlassStyle) objM13175constructorimpl2;
                    int i = p.getInt(K_SOLID, 0);
                    boolean z = p.getBoolean(K_FOG_PHOTO, false);
                    GlassPrefs glassPrefs3 = INSTANCE;
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        String string3 = p.getString(K_MOTION, null);
                        if (string3 == null) {
                            string3 = "";
                        }
                        objM13175constructorimpl3 = Result.m13175constructorimpl(BackdropMotion.valueOf(string3));
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.INSTANCE;
                        objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                    }
                    BackdropMotion backdropMotion = BackdropMotion.FULL;
                    if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                        objM13175constructorimpl3 = backdropMotion;
                    }
                    mutableStateFlow.setValue(new GlassSettings(true, backdropMode2, str, fCoerceIn, glassStyle2, i, z, (BackdropMotion) objM13175constructorimpl3));
                    loaded = true;
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        return FlowKt.asStateFlow(state);
    }

    public final void update(Context context, Function1<? super GlassSettings, GlassSettings> transform) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transform, "transform");
        flow(context);
        GlassSettings glassSettingsInvoke = transform.invoke(state.getValue());
        GlassSettings next = glassSettingsInvoke.copy((254 & 1) != 0 ? glassSettingsInvoke.enabled : true, (254 & 2) != 0 ? glassSettingsInvoke.mode : null, (254 & 4) != 0 ? glassSettingsInvoke.photoPath : null, (254 & 8) != 0 ? glassSettingsInvoke.dim : 0.0f, (254 & 16) != 0 ? glassSettingsInvoke.style : null, (254 & 32) != 0 ? glassSettingsInvoke.solidColor : 0, (254 & 64) != 0 ? glassSettingsInvoke.fogOverPhoto : false, (254 & 128) != 0 ? glassSettingsInvoke.motion : null);
        state.setValue(next);
        prefs(context).edit().putBoolean(K_ENABLED, next.getEnabled()).putString(K_MODE, next.getMode().name()).putString(K_PHOTO, next.getPhotoPath()).putFloat(K_DIM, next.getDim()).putString(K_STYLE, next.getStyle().name()).putInt(K_SOLID, next.getSolidColor()).putBoolean(K_FOG_PHOTO, next.getFogOverPhoto()).putString(K_MOTION, next.getMotion().name()).apply();
    }
}
