package com.mibot.core.gate;

import androidx.autofill.HintConstants;
import androidx.navigation.compose.DialogNavigator;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.risk.IrrevAction;
import com.mibot.core.tool.ArgsKt;
import com.mibot.core.uistate.CdpKeys;
import com.mibot.core.uistate.ElementContext;
import com.mibot.core.uistate.Hant;
import com.mibot.core.uistate.KeyCombo;
import com.mibot.core.uistate.KeyModifier;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.uistate.PressKeys;
import com.mibot.core.uistate.ScreenDiagnosis;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import com.mibot.core.uistate.WebInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: IrreversibleDetector.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\f\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010R\u001a\u00020SJ0\u0010T\u001a\u0004\u0018\u00010U2\b\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010R\u001a\u00020S2\b\u0010V\u001a\u0004\u0018\u00010W2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010WJ\u0012\u0010Y\u001a\u0004\u0018\u00010Z2\u0006\u0010R\u001a\u00020SH\u0002J\u0010\u0010[\u001a\u00020O2\u0006\u0010R\u001a\u00020SH\u0002J&\u0010\\\u001a\u0004\u0018\u00010U2\u0006\u0010R\u001a\u00020S2\b\u0010V\u001a\u0004\u0018\u00010W2\b\u0010]\u001a\u0004\u0018\u00010WH\u0002J\u001a\u0010^\u001a\u0004\u0018\u00010U2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010]\u001a\u00020WH\u0002J\u001a\u0010_\u001a\u00020O2\b\u0010`\u001a\u0004\u0018\u00010Z2\u0006\u0010a\u001a\u00020ZH\u0002J\u001e\u0010b\u001a\b\u0012\u0004\u0012\u00020c0\r2\u0006\u0010d\u001a\u00020c2\u0006\u0010]\u001a\u00020WH\u0002J\u0014\u0010e\u001a\u0004\u0018\u00010U2\b\u0010]\u001a\u0004\u0018\u00010WH\u0002J&\u0010f\u001a\u0004\u0018\u00010U2\u0006\u0010R\u001a\u00020S2\b\u0010V\u001a\u0004\u0018\u00010W2\b\u0010X\u001a\u0004\u0018\u00010WH\u0002J&\u0010g\u001a\u0004\u0018\u00010U2\u0006\u0010R\u001a\u00020S2\b\u0010V\u001a\u0004\u0018\u00010W2\b\u0010X\u001a\u0004\u0018\u00010WH\u0002J\u0010\u0010h\u001a\u0004\u0018\u00010\u00062\u0006\u0010]\u001a\u00020WJ\u000e\u0010i\u001a\u00020O2\u0006\u0010]\u001a\u00020WJ.\u0010j\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010R\u001a\u00020S2\b\u0010V\u001a\u0004\u0018\u00010W2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010WJ(\u0010k\u001a\u0004\u0018\u00010\u00072\u0006\u0010l\u001a\u00020\u00062\n\b\u0002\u0010m\u001a\u0004\u0018\u00010W2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010cJ\u0010\u0010o\u001a\u00020O2\u0006\u0010p\u001a\u00020\u0006H\u0002J\u0012\u0010q\u001a\u0004\u0018\u00010\u00072\u0006\u0010r\u001a\u00020\u0006H\u0002J\u001e\u0010s\u001a\b\u0012\u0004\u0012\u00020\u000b0t2\u0006\u0010u\u001a\u00020\u00062\u0006\u0010v\u001a\u00020\u0006H\u0002J \u0010w\u001a\u00020O2\u0006\u0010u\u001a\u00020\u00062\u0006\u0010v\u001a\u00020\u00062\u0006\u0010x\u001a\u00020\u000bH\u0002J\u001c\u0010y\u001a\u0004\u0018\u00010\u00072\u0006\u0010m\u001a\u00020W2\b\u0010n\u001a\u0004\u0018\u00010cH\u0002J\u0016\u0010z\u001a\u00020O2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020c0\rH\u0002J#\u0010|\u001a\u00020\u00062\u0006\u0010}\u001a\u00020c2\f\u0010~\u001a\b\u0012\u0004\u0012\u00020c0\rH\u0000¢\u0006\u0002\b\u007fJ\u0012\u0010\u0080\u0001\u001a\u00020\u000b2\u0007\u0010\u0081\u0001\u001a\u00020cH\u0002J\u0014\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00072\u0007\u0010\u0083\u0001\u001a\u00020\u0006H\u0002J\u0018\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0007\u0010\u0083\u0001\u001a\u00020\u0006H\u0002J \u0010\u0085\u0001\u001a\u00020O2\u0007\u0010\u0081\u0001\u001a\u00020c2\u0006\u0010]\u001a\u00020WH\u0000¢\u0006\u0003\b\u0086\u0001J\u001c\u0010\u0087\u0001\u001a\u0004\u0018\u00010U2\u0007\u0010\u0081\u0001\u001a\u00020c2\u0006\u0010]\u001a\u00020WH\u0002J'\u0010\u0088\u0001\u001a\u0004\u0018\u00010U2\u0006\u0010R\u001a\u00020S2\b\u0010V\u001a\u0004\u0018\u00010W2\b\u0010X\u001a\u0004\u0018\u00010WH\u0002J8\u0010\u0089\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020W0\u008a\u00010\r2\u0006\u0010R\u001a\u00020S2\b\u0010V\u001a\u0004\u0018\u00010W2\b\u0010X\u001a\u0004\u0018\u00010WH\u0002J\u001c\u0010\u008b\u0001\u001a\u0004\u0018\u00010U2\u0006\u0010]\u001a\u00020W2\u0007\u0010\u008c\u0001\u001a\u00020\u000bH\u0002J \u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020c0\r2\u0006\u0010]\u001a\u00020W2\u0007\u0010\u008c\u0001\u001a\u00020\u000bH\u0002J%\u0010\u008e\u0001\u001a\u0004\u0018\u00010c2\u0006\u0010]\u001a\u00020W2\u0007\u0010\u008f\u0001\u001a\u00020\u000b2\u0007\u0010\u008c\u0001\u001a\u00020\u000bH\u0002J \u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020c0\r2\u0007\u0010\u0081\u0001\u001a\u00020c2\u0006\u0010]\u001a\u00020WH\u0002J0\u0010\u0091\u0001\u001a\u0004\u0018\u00010U2\u0006\u0010R\u001a\u00020S2\b\u0010V\u001a\u0004\u0018\u00010W2\b\u0010]\u001a\u0004\u0018\u00010W2\u0007\u0010\u0092\u0001\u001a\u00020\u000bH\u0002J\u001c\u0010\u0093\u0001\u001a\u00020O2\u0007\u0010\u0081\u0001\u001a\u00020c2\b\u0010]\u001a\u0004\u0018\u00010WH\u0002J\u0011\u0010\u0094\u0001\u001a\u00020O2\u0006\u0010l\u001a\u00020\u0006H\u0002J\u001d\u0010\u0095\u0001\u001a\u0004\u0018\u00010U2\u0006\u0010R\u001a\u00020S2\b\u0010]\u001a\u0004\u0018\u00010WH\u0002J \u0010\u0096\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u008a\u00012\u0006\u0010R\u001a\u00020SH\u0002J\u0019\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000b2\u0006\u0010R\u001a\u00020SH\u0002¢\u0006\u0003\u0010\u0097\u0001J\u0011\u0010r\u001a\u00020\u00062\u0007\u0010\u0081\u0001\u001a\u00020cH\u0002J!\u0010\u0098\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u008a\u00012\u0007\u0010\u0081\u0001\u001a\u00020cH\u0002J$\u0010\u0099\u0001\u001a\u00020O2\u0007\u0010\u0081\u0001\u001a\u00020c2\u0007\u0010\u008f\u0001\u001a\u00020\u000b2\u0007\u0010\u008c\u0001\u001a\u00020\u000bH\u0002J\u001b\u0010\u009a\u0001\u001a\u00020O2\u0007\u0010\u009b\u0001\u001a\u00020c2\u0007\u0010\u009c\u0001\u001a\u00020cH\u0002J\u0012\u0010\u009d\u0001\u001a\u00020\u000b2\u0007\u0010\u0081\u0001\u001a\u00020cH\u0002J\u0012\u0010\u009e\u0001\u001a\u00020\u000b2\u0007\u0010\u0081\u0001\u001a\u00020cH\u0002J\u0013\u0010\u009f\u0001\u001a\u00030 \u00012\u0007\u0010\u0081\u0001\u001a\u00020cH\u0002J\u001d\u0010¡\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010¢\u0001\u001a\u00020S2\u0007\u0010£\u0001\u001a\u00020\u0006H\u0002J#\u0010¤\u0001\u001a\u0004\u0018\u00010\u000b2\u0007\u0010¢\u0001\u001a\u00020S2\u0007\u0010£\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0003\u0010¥\u0001J\u001b\u0010¦\u0001\u001a\u00020O2\u0007\u0010¢\u0001\u001a\u00020S2\u0007\u0010£\u0001\u001a\u00020\u0006H\u0002R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R#\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\tR\u000e\u0010\u0019\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R#\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0011R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0011R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0011R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0011R\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\tR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0011R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0011R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0011R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0011R\u000e\u00104\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0011R\u001a\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000b0=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00060=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000b0=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00060=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00060=X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006§\u0001"}, d2 = {"Lcom/mibot/core/gate/IrreversibleDetector;", "", "<init>", "()V", "STRONG", "", "", "Lcom/mibot/core/risk/IrrevAction;", "getSTRONG", "()Ljava/util/Map;", "STRONG_MAX_LEN", "", "STATUS_PREFIXES", "", "", "STATUS_SUFFIXES", "getSTATUS_SUFFIXES", "()Ljava/util/List;", "EXACT_PAY", "getEXACT_PAY", "EXACT_PAY_PREFIXES", "RED_PACKET", "getRED_PACKET", "PREFIX_WORDS", "getPREFIX_WORDS", "PREFIX_SLACK", "PUNCT_WORDS", "getPUNCT_WORDS", "BOOKING_WORDS", "getBOOKING_WORDS", "BOOKING_PREFIXES", "SUBMIT_WORDS", "getSUBMIT_WORDS", "CONTACT_WORDS", "getCONTACT_WORDS", "CONTACT_PREFIXES", "APPLY_WORDS", "getAPPLY_WORDS", "CONTACT_ENGLISH", "getCONTACT_ENGLISH", "ENGLISH", "getENGLISH", "GENERIC", "getGENERIC", "AMOUNT", "Lkotlin/text/Regex;", "TOTAL_LABELS", "getTOTAL_LABELS", "PAY_SHEET_WORDS", "getPAY_SHEET_WORDS", "WEAK_PAY_SHEET_WORDS", "getWEAK_PAY_SHEET_WORDS", "PAYMENT_ADS", "ORDER_CONTEXT", "BOTTOM_REGION", "PAY_SHEET_ENGLISH", "EXCLUDED", "getEXCLUDED", "RESOURCE_WORDS", "SEARCH_FIELD", "SEARCH_BUTTONS", "", "KEY_ENTER", "KEY_NUMPAD_ENTER", "KEY_DPAD_CENTER", "KEY_SPACE", "KEY_DEL", "KEY_FORWARD_DEL", "ACTIVATING_KEYS", "SWIPE_DELETE_MIN", "ROW_MIN_WIDTH", "ROW_MAX_HEIGHT", "CAROUSEL_MAX_HEIGHT", "FIELD_CLEAR_WORDS", "FIELD_NEAR", "SELECTION_KEYS", "SELECTION_ROLES", "OPTION_ROLES", "needsCheck", "", "target", "Lcom/mibot/core/risk/GateTarget;", "args", "Lkotlinx/serialization/json/JsonObject;", "classify", "Lcom/mibot/core/gate/Irreversible;", "snapshot", "Lcom/mibot/core/uistate/ScreenSnapshot;", "fresh", "combo", "Lcom/mibot/core/uistate/KeyCombo;", "atPoint", "comboHit", "s", "declaredHit", "sameCombo", "a", "b", "selectionTargets", "Lcom/mibot/core/uistate/UiElement;", "focused", "dialogHit", "selectHit", "dragHit", "paymentPage", "hasPayableAmount", "unresolved", "matchName", HintConstants.AUTOFILL_HINT_NAME, "screen", "hit", "contacts", "raw", "strong", "label", "occurrences", "Lkotlin/sequences/Sequence;", "t", "w", "actionAt", "i", "contextAction", "paySheet", "shown", "rowText", RootControl.KEY_START, "elements", "rowText$core", "top", "e", "matchResource", "id", "resourceWords", "editsField", "editsField$core", "elementHit", "tapHit", "tapTargets", "Lkotlin/Pair;", "rowHit", "y", "rowElements", MainScreenWatch.KEY_AT, "x", "withChildren", "enterHit", "key", "isSearch", "sendLike", "swipeHit", "horizontal", "(Lkotlinx/serialization/json/JsonObject;)Ljava/lang/Integer;", "center", "contains", "inside", "child", "parent", "height", "width", "area", "", "str", "o", "k", "num", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "bool", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IrreversibleDetector {
    private static final int BOTTOM_REGION = 500;
    private static final int CAROUSEL_MAX_HEIGHT = 400;
    private static final int FIELD_NEAR = 80;
    private static final int KEY_DEL = 67;
    private static final int KEY_DPAD_CENTER = 23;
    private static final int KEY_FORWARD_DEL = 112;
    private static final int KEY_NUMPAD_ENTER = 160;
    private static final int PREFIX_SLACK = 4;
    private static final int ROW_MAX_HEIGHT = 150;
    private static final int ROW_MIN_WIDTH = 600;
    private static final int STRONG_MAX_LEN = 12;
    private static final int SWIPE_DELETE_MIN = 400;
    public static final IrreversibleDetector INSTANCE = new IrreversibleDetector();
    private static final Map<String, IrrevAction> STRONG = MapsKt.linkedMapOf(TuplesKt.to("支付", IrrevAction.pay), TuplesKt.to("付款", IrrevAction.pay), TuplesKt.to("转账", IrrevAction.pay), TuplesKt.to("删除", IrrevAction.delete), TuplesKt.to("撤回", IrrevAction.delete), TuplesKt.to("下单", IrrevAction.order), TuplesKt.to("购买", IrrevAction.order), TuplesKt.to("结算", IrrevAction.order), TuplesKt.to("结账", IrrevAction.order), TuplesKt.to("取消订单", IrrevAction.order), TuplesKt.to("确认收货", IrrevAction.order), TuplesKt.to("退款", IrrevAction.order), TuplesKt.to("转发", IrrevAction.send));
    private static final List<Character> STATUS_PREFIXES = CollectionsKt.listOf((Object[]) new Character[]{(char) 24453, (char) 24050});
    private static final List<String> STATUS_SUFFIXES = CollectionsKt.listOf((Object[]) new String[]{"成功", "记录", "售后", "明细", "方式", "列表", "中心", "入口", "码"});
    private static final List<String> EXACT_PAY = CollectionsKt.listOf((Object[]) new String[]{"收银台", "买单", "充值", "储值", "提现", "转出", "打赏", "缴费", "捐赠", "捐款"});
    private static final List<String> EXACT_PAY_PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"", "立即", "确认", "去"});
    private static final List<String> RED_PACKET = CollectionsKt.listOf((Object[]) new String[]{"红包", "发红包", "塞钱进红包"});
    private static final Map<IrrevAction, List<String>> PREFIX_WORDS = MapsKt.linkedMapOf(TuplesKt.to(IrrevAction.send, CollectionsKt.listOf((Object[]) new String[]{"发送", "传送", "发布", "发表"})), TuplesKt.to(IrrevAction.delete, CollectionsKt.listOf((Object[]) new String[]{"清空", "移除", "注销", "退出群聊"})), TuplesKt.to(IrrevAction.order, CollectionsKt.listOf("提交订单")));
    private static final Map<IrrevAction, List<String>> PUNCT_WORDS = MapsKt.linkedMapOf(TuplesKt.to(IrrevAction.send, CollectionsKt.listOf((Object[]) new String[]{"评论", "回复"})));
    private static final List<String> BOOKING_WORDS = CollectionsKt.listOf((Object[]) new String[]{"预约", "报名"});
    private static final List<String> BOOKING_PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"", "立即", "确认"});
    private static final List<String> SUBMIT_WORDS = CollectionsKt.listOf((Object[]) new String[]{"提交", "确认提交", "送出", "submit"});
    private static final List<String> CONTACT_WORDS = CollectionsKt.listOf((Object[]) new String[]{"沟通", "打招呼", "打个招呼", "发起聊天", "发起沟通", "联系ta", "联系他", "联系她", "联系对方", "投递", "投简历", "投递简历", "应聘"});
    private static final List<String> CONTACT_PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"", "立即", "马上", "一键", "去"});
    private static final List<String> APPLY_WORDS = CollectionsKt.listOf((Object[]) new String[]{"立即申请", "一键申请", "申请职位", "申请岗位", "申请该职位"});
    private static final List<String> CONTACT_ENGLISH = CollectionsKt.listOf((Object[]) new String[]{"say hi", "say hello", "send greeting", "apply now", "easy apply", "quick apply", "apply for this job", "apply to this job", "submit application", "contact now", "contact recruiter", "contact employer", "contact seller", "contact host", "contact owner", "contact landlord", "contact agent"});
    private static final Map<String, IrrevAction> ENGLISH = MapsKt.linkedMapOf(TuplesKt.to("send", IrrevAction.send), TuplesKt.to("post", IrrevAction.send), TuplesKt.to("reply", IrrevAction.send), TuplesKt.to("pay", IrrevAction.pay), TuplesKt.to("donate", IrrevAction.pay), TuplesKt.to("delete", IrrevAction.delete), TuplesKt.to("remove", IrrevAction.delete), TuplesKt.to("clear all", IrrevAction.delete), TuplesKt.to("place order", IrrevAction.order), TuplesKt.to("buy now", IrrevAction.order), TuplesKt.to("checkout", IrrevAction.order));
    private static final List<String> GENERIC = CollectionsKt.listOf((Object[]) new String[]{"确认", "确定", "ok", "完成", PageDialog.CONFIRM});
    private static final Regex AMOUNT = new Regex("[¥￥$＄]\\s*\\d|\\d+(\\.\\d+)?\\s*元");
    private static final List<String> TOTAL_LABELS = CollectionsKt.listOf((Object[]) new String[]{"合计", "实付", "应付", "总计"});
    private static final List<String> PAY_SHEET_WORDS = CollectionsKt.listOf((Object[]) new String[]{"支付方式", "付款方式", "支付宝", "银行卡", "收银台", "免密"});
    private static final List<String> WEAK_PAY_SHEET_WORDS = CollectionsKt.listOf((Object[]) new String[]{"余额", "密码", "指纹", "零钱"});
    private static final Regex PAYMENT_ADS = new Regex("支持[^\\s，,。]{0,8}?(?:付款|支付)|货到付款|先用后付|花呗|分期|付款方式说明");
    private static final List<String> ORDER_CONTEXT = CollectionsKt.listOf((Object[]) new String[]{"立即购买", "加入购物车", "立即下单"});
    private static final Regex PAY_SHEET_ENGLISH = new Regex("(?<![A-Za-z0-9_])(pay|payment|checkout total)(?![A-Za-z0-9_])", RegexOption.IGNORE_CASE);
    private static final List<String> EXCLUDED = CollectionsKt.listOf((Object[]) new String[]{"支付宝", "支付方式", "支付设置"});
    private static final Map<String, IrrevAction> RESOURCE_WORDS = MapsKt.mapOf(TuplesKt.to("send", IrrevAction.send), TuplesKt.to("reply", IrrevAction.send), TuplesKt.to("pay", IrrevAction.pay), TuplesKt.to("delete", IrrevAction.delete), TuplesKt.to("remove", IrrevAction.delete), TuplesKt.to("checkout", IrrevAction.order));
    private static final List<String> SEARCH_FIELD = CollectionsKt.listOf((Object[]) new String[]{"search", "搜索", "搜寻"});
    private static final Set<String> SEARCH_BUTTONS = SetsKt.setOf((Object[]) new String[]{"搜索", "搜寻", "search"});
    private static final int KEY_ENTER = 66;
    private static final int KEY_SPACE = 62;
    private static final Set<Integer> ACTIVATING_KEYS = SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(KEY_ENTER), 160, 23, Integer.valueOf(KEY_SPACE)});
    private static final Set<String> FIELD_CLEAR_WORDS = SetsKt.setOf((Object[]) new String[]{"清空", "清除", "清空输入", "清除输入", "清空搜索", "清除搜索", "清空内容", "清除内容", "clear", "cleartext", "clearsearch", "clearquery", "×", "✕", "x"});
    private static final Set<Integer> SELECTION_KEYS = SetsKt.setOf((Object[]) new Integer[]{19, 20, 21, 22, 122, 123, 92, 93});
    private static final Set<String> SELECTION_ROLES = SetsKt.setOf((Object[]) new String[]{"combobox", "listbox", "option", "radio", "radiogroup", "menu", "menubar", "menuitem", "menuitemradio", "menuitemcheckbox", "tree", "treeitem"});
    private static final Set<String> OPTION_ROLES = SetsKt.setOf((Object[]) new String[]{"option", "radio", "menuitem", "menuitemradio", "menuitemcheckbox", "treeitem"});

    /* JADX INFO: compiled from: IrreversibleDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GateTarget.values().length];
            try {
                iArr[GateTarget.Tap.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[GateTarget.FileControl.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[GateTarget.Enter.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[GateTarget.Key.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[GateTarget.Swipe.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[GateTarget.Interact.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private IrreversibleDetector() {
    }

    public final Map<String, IrrevAction> getSTRONG() {
        return STRONG;
    }

    public final List<String> getSTATUS_SUFFIXES() {
        return STATUS_SUFFIXES;
    }

    public final List<String> getEXACT_PAY() {
        return EXACT_PAY;
    }

    public final List<String> getRED_PACKET() {
        return RED_PACKET;
    }

    public final Map<IrrevAction, List<String>> getPREFIX_WORDS() {
        return PREFIX_WORDS;
    }

    public final Map<IrrevAction, List<String>> getPUNCT_WORDS() {
        return PUNCT_WORDS;
    }

    public final List<String> getBOOKING_WORDS() {
        return BOOKING_WORDS;
    }

    public final List<String> getSUBMIT_WORDS() {
        return SUBMIT_WORDS;
    }

    public final List<String> getCONTACT_WORDS() {
        return CONTACT_WORDS;
    }

    public final List<String> getAPPLY_WORDS() {
        return APPLY_WORDS;
    }

    public final List<String> getCONTACT_ENGLISH() {
        return CONTACT_ENGLISH;
    }

    public final Map<String, IrrevAction> getENGLISH() {
        return ENGLISH;
    }

    public final List<String> getGENERIC() {
        return GENERIC;
    }

    public final List<String> getTOTAL_LABELS() {
        return TOTAL_LABELS;
    }

    public final List<String> getPAY_SHEET_WORDS() {
        return PAY_SHEET_WORDS;
    }

    public final List<String> getWEAK_PAY_SHEET_WORDS() {
        return WEAK_PAY_SHEET_WORDS;
    }

    public final List<String> getEXCLUDED() {
        return EXCLUDED;
    }

    public final boolean needsCheck(GateTarget target, JsonObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        switch (target == null ? -1 : WhenMappings.$EnumSwitchMapping$0[target.ordinal()]) {
            case -1:
                return false;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
                return true;
            case 3:
                return bool(args, "pressEnter") || atPoint(args);
            case 4:
                return CollectionsKt.contains(ACTIVATING_KEYS, key(args));
            case 5:
                return horizontal(args) != null;
            case 6:
                String str = str(args, "action");
                if (str == null) {
                    return false;
                }
                switch (str.hashCode()) {
                    case -1332085432:
                        if (str.equals(DialogNavigator.NAME)) {
                            return Intrinsics.areEqual(str(args, "answer"), "accept");
                        }
                        return false;
                    case -906021636:
                        return str.equals("select");
                    case 106079:
                        return str.equals("key") && combo(args) != null;
                    case 3091764:
                        return str.equals("drag");
                    default:
                        return false;
                }
        }
    }

    public static /* synthetic */ Irreversible classify$default(IrreversibleDetector irreversibleDetector, GateTarget gateTarget, JsonObject jsonObject, ScreenSnapshot screenSnapshot, ScreenSnapshot screenSnapshot2, int i, Object obj) {
        if ((i & 8) != 0) {
            screenSnapshot2 = null;
        }
        return irreversibleDetector.classify(gateTarget, jsonObject, screenSnapshot, screenSnapshot2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Irreversible classify(GateTarget target, JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (!needsCheck(target, args)) {
            return null;
        }
        switch (target == null ? -1 : WhenMappings.$EnumSwitchMapping$0[target.ordinal()]) {
            case -1:
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
                return tapHit(args, snapshot, fresh);
            case 3:
                Irreversible irreversibleTapHit = atPoint(args) ? tapHit(args, snapshot, fresh) : null;
                if (irreversibleTapHit != null) {
                    return irreversibleTapHit;
                }
                if (bool(args, "pressEnter")) {
                    return enterHit(args, snapshot, fresh == null ? snapshot : fresh, KEY_ENTER);
                }
                return null;
            case 4:
                ScreenSnapshot screenSnapshot = fresh == null ? snapshot : fresh;
                Integer numKey = key(args);
                Intrinsics.checkNotNull(numKey);
                return enterHit(args, snapshot, screenSnapshot, numKey.intValue());
            case 5:
                return swipeHit(args, fresh == null ? snapshot : fresh);
            case 6:
                String str = str(args, "action");
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1332085432:
                            if (str.equals(DialogNavigator.NAME)) {
                                return dialogHit(fresh == null ? snapshot : fresh);
                            }
                            break;
                        case -906021636:
                            if (str.equals("select")) {
                                return selectHit(args, snapshot, fresh);
                            }
                            break;
                        case 106079:
                            if (str.equals("key")) {
                                return comboHit(args, snapshot, fresh == null ? snapshot : fresh);
                            }
                            break;
                    }
                }
                return dragHit(args, snapshot, fresh);
        }
    }

    private final KeyCombo combo(JsonObject args) {
        String p0 = str(args, "key");
        if (p0 != null) {
            return CdpKeys.INSTANCE.parseCombo(p0);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    private final boolean atPoint(JsonObject args) {
        boolean z;
        if (args.get("x") != null) {
            return true;
        }
        CharSequence charSequenceStr = str(args, "ref");
        if (charSequenceStr != null) {
            CharSequence p0 = charSequenceStr;
            if (ArgsKt.getLOCATED_REF().matches(p0)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e8 A[LOOP:1: B:60:0x00ce->B:68:0x00e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:79:0x0106  */
    /* JADX WARN: Code duplicated, block: B:81:0x010c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0111  */
    /* JADX WARN: Code duplicated, block: B:84:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0115  */
    /* JADX WARN: Code duplicated, block: B:87:0x0138  */
    /* JADX WARN: Code duplicated, block: B:92:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    private final Irreversible comboHit(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot s) throws IOException {
        ScreenSnapshot screen;
        Object element$iv;
        UiElement focused;
        boolean z;
        boolean z2;
        boolean deleting;
        boolean printable;
        boolean z3;
        boolean typeAhead;
        Irreversible own;
        Iterable $this$all$iv;
        Iterator it;
        KeyModifier it2;
        boolean z4;
        UiElement uiElement;
        UiElement it3;
        KeyCombo combo = combo(args);
        Intrinsics.checkNotNull(combo);
        int code = combo.getKey().getAndroidKeyCode();
        switch (code) {
            case KEY_SPACE /* 62 */:
            case KEY_ENTER /* 66 */:
                return enterHit(args, snapshot, s, code);
            default:
                if (s != null) {
                    screen = s;
                } else {
                    if (snapshot == null) {
                        return null;
                    }
                    screen = snapshot;
                }
                Iterable $this$firstOrNull$iv = screen.getElements();
                Iterator it4 = $this$firstOrNull$iv.iterator();
                do {
                    if (it4.hasNext()) {
                        element$iv = it4.next();
                        it3 = (UiElement) element$iv;
                    } else {
                        element$iv = null;
                    }
                    focused = (UiElement) element$iv;
                    z = true;
                    if (focused == null && focused.getEditable()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        return null;
                    }
                    if (SELECTION_KEYS.contains(Integer.valueOf(code))) {
                        if (focused != null) {
                            return null;
                        }
                        if (SELECTION_ROLES.contains(focused.getRole())) {
                            uiElement = focused;
                        } else {
                            uiElement = null;
                        }
                        if (uiElement != null) {
                            return null;
                        }
                        UiElement p0 = uiElement;
                        return comboHit$selection(screen, p0);
                    }
                    if (code != KEY_DEL || code == KEY_FORWARD_DEL) {
                        deleting = true;
                    } else {
                        deleting = false;
                    }
                    if (combo.getKey().getText() != null || Intrinsics.areEqual(combo.getKey().getText(), StringUtils.SPACE)) {
                        printable = false;
                    } else {
                        printable = true;
                    }
                    if (deleting && !printable) {
                        return null;
                    }
                    if (printable) {
                        $this$all$iv = combo.getModifiers();
                        if (($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                            it = $this$all$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object element$iv2 = it.next();
                                    it2 = (KeyModifier) element$iv2;
                                    if (it2 == KeyModifier.Shift) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        z = false;
                                    }
                                } else {
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                    typeAhead = z3;
                    if (focused != null) {
                        if (typeAhead || !SELECTION_ROLES.contains(focused.getRole())) {
                            own = elementHit(focused, screen);
                        } else {
                            own = comboHit$selection(screen, focused);
                        }
                        return own == null ? declaredHit(combo, screen) : own;
                    }
                    if (deleting) {
                        return new Irreversible(IrrevAction.delete, combo.getKey().getKey() + ":焦点不明");
                    }
                    return declaredHit(combo, screen);
                } while (!it3.getFocused());
                focused = (UiElement) element$iv;
                z = true;
                if (focused == null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return null;
                }
                if (SELECTION_KEYS.contains(Integer.valueOf(code))) {
                    if (focused != null) {
                        return null;
                    }
                    if (SELECTION_ROLES.contains(focused.getRole())) {
                        uiElement = focused;
                    } else {
                        uiElement = null;
                    }
                    if (uiElement != null) {
                        return null;
                    }
                    UiElement p1 = uiElement;
                    return comboHit$selection(screen, p1);
                }
                if (code != KEY_DEL) {
                    deleting = true;
                } else {
                    deleting = true;
                }
                if (combo.getKey().getText() != null) {
                    printable = false;
                } else {
                    printable = false;
                }
                if (deleting) {
                }
                if (printable) {
                    $this$all$iv = combo.getModifiers();
                    if ($this$all$iv instanceof Collection) {
                        it = $this$all$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv3 = it.next();
                                it2 = (KeyModifier) element$iv3;
                                if (it2 == KeyModifier.Shift) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (!z4) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    } else {
                        it = $this$all$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv4 = it.next();
                                it2 = (KeyModifier) element$iv4;
                                if (it2 == KeyModifier.Shift) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (!z4) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                typeAhead = z3;
                if (focused != null) {
                    if (typeAhead) {
                        own = elementHit(focused, screen);
                    } else {
                        own = elementHit(focused, screen);
                    }
                    if (own == null) {
                    }
                }
                if (deleting) {
                    return new Irreversible(IrrevAction.delete, combo.getKey().getKey() + ":焦点不明");
                }
                return declaredHit(combo, screen);
        }
    }

    private static final Irreversible comboHit$selection(ScreenSnapshot screen, UiElement e) throws IOException {
        for (UiElement it : INSTANCE.selectionTargets(e, screen)) {
            Irreversible irreversibleElementHit = INSTANCE.elementHit(it, screen);
            if (irreversibleElementHit != null) {
                return irreversibleElementHit;
            }
        }
        return null;
    }

    private final Irreversible declaredHit(KeyCombo combo, ScreenSnapshot s) throws IOException {
        Iterable $this$filter$iv;
        int $i$f$filter;
        boolean z;
        Iterable $this$filter$iv2 = s.getElements();
        int $i$f$filter2 = 0;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv2) {
            UiElement e = (UiElement) element$iv$iv;
            Iterable $this$any$iv = e.getKeyShortcuts();
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                $this$filter$iv = $this$filter$iv2;
                $i$f$filter = $i$f$filter2;
                z = false;
            } else {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        $this$filter$iv = $this$filter$iv2;
                        $i$f$filter = $i$f$filter2;
                        z = false;
                        break;
                    }
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    $this$filter$iv = $this$filter$iv2;
                    $i$f$filter = $i$f$filter2;
                    if (INSTANCE.sameCombo(CdpKeys.INSTANCE.parseCombo(it2), combo)) {
                        z = true;
                        break;
                    }
                    $this$filter$iv2 = $this$filter$iv;
                    $i$f$filter2 = $i$f$filter;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
            $this$filter$iv2 = $this$filter$iv;
            $i$f$filter2 = $i$f$filter;
        }
        for (UiElement it3 : (List) destination$iv$iv) {
            Irreversible irreversibleElementHit = INSTANCE.elementHit(it3, s);
            if (irreversibleElementHit != null) {
                return irreversibleElementHit;
            }
        }
        return null;
    }

    private final boolean sameCombo(KeyCombo a, KeyCombo b) {
        return a != null && Intrinsics.areEqual(a.getKey().getCode(), b.getKey().getCode()) && Intrinsics.areEqual(CollectionsKt.toSet(a.getModifiers()), CollectionsKt.toSet(b.getModifiers()));
    }

    private final List<UiElement> selectionTargets(UiElement focused, ScreenSnapshot s) {
        Collection destination$iv$iv;
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            UiElement it2 = (UiElement) element$iv$iv;
            if (it2 != focused && OPTION_ROLES.contains(it2.getRole()) && INSTANCE.inside(it2, focused)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List inside = (List) destination$iv$iv2;
        if (!OPTION_ROLES.contains(focused.getRole())) {
            destination$iv$iv = CollectionsKt.emptyList();
        } else {
            Iterable $this$filter$iv2 = s.getElements();
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                UiElement it3 = (UiElement) element$iv$iv2;
                if (it3 != focused && Intrinsics.areEqual(it3.getRole(), focused.getRole())) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            }
            destination$iv$iv = (List) destination$iv$iv3;
        }
        Collection peers = destination$iv$iv;
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(focused), (Iterable) inside), (Iterable) peers);
    }

    private final Irreversible dialogHit(ScreenSnapshot s) throws IOException {
        WebInfo web;
        PageDialog dialog;
        String message;
        String message2;
        if (s != null && (web = s.getWeb()) != null && (dialog = web.getDialog()) != null && (message = dialog.getMessage()) != null && (message2 = StringsKt.trim((CharSequence) message).toString()) != null) {
            if (!(message2.length() > 0)) {
                message2 = null;
            }
            if (message2 != null) {
                IrrevAction irrevActionMatchName$default = matchName$default(this, message2, s, null, 4, null);
                if (irrevActionMatchName$default == null) {
                    Iterator<T> it = new Regex("[\\s，,。.！!？?：:；;]+").split(message2, 0).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            irrevActionMatchName$default = null;
                            break;
                        }
                        String it2 = (String) it.next();
                        IrrevAction irrevActionStrong = INSTANCE.strong(it2);
                        if (irrevActionStrong != null) {
                            irrevActionMatchName$default = irrevActionStrong;
                            break;
                        }
                    }
                    if (irrevActionMatchName$default == null) {
                        return null;
                    }
                }
                IrrevAction action = irrevActionMatchName$default;
                return new Irreversible(action, "dialog:" + StringsKt.take(message2, 40));
            }
        }
        return null;
    }

    private final Irreversible selectHit(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) throws IOException {
        Irreversible it = tapHit(args, snapshot, fresh);
        if (it != null) {
            return it;
        }
        String option = str(args, "option");
        if (option == null) {
            return null;
        }
        IrrevAction it2 = matchName$default(this, option, fresh == null ? snapshot : fresh, null, 4, null);
        if (it2 != null) {
            return new Irreversible(it2, "option:" + StringsKt.trim((CharSequence) option).toString());
        }
        return null;
    }

    private static final JsonObject dragHit$end(JsonObject $args, String ref, String x, String y) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        String r = INSTANCE.str($args, ref);
        if (r == null) {
            JsonElement it = (JsonElement) $args.get((Object) x);
            if (it != null) {
                builder$iv.put("x", it);
            }
            JsonElement it2 = (JsonElement) $args.get((Object) y);
            if (it2 != null) {
                builder$iv.put("y", it2);
            }
        } else {
            JsonElementBuildersKt.put(builder$iv, "ref", r);
            String it3 = INSTANCE.str($args, "snapshotId");
            if (it3 != null) {
                JsonElementBuildersKt.put(builder$iv, "snapshotId", it3);
            }
        }
        return builder$iv.build();
    }

    private final Irreversible dragHit(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) throws IOException {
        Irreversible irreversibleTapHit;
        Iterator it = CollectionsKt.listOf((Object[]) new JsonObject[]{dragHit$end(args, "ref", "x", "y"), dragHit$end(args, "toRef", "toX", "toY")}).iterator();
        do {
            if (!it.hasNext()) {
                irreversibleTapHit = null;
                break;
            }
            irreversibleTapHit = INSTANCE.tapHit((JsonObject) it.next(), snapshot, fresh);
        } while (irreversibleTapHit == null);
        if (irreversibleTapHit == null) {
            return null;
        }
        Irreversible it2 = irreversibleTapHit;
        return Irreversible.copy$default(it2, null, "drag:" + it2.getMatched(), 1, null);
    }

    public final String paymentPage(ScreenSnapshot s) {
        String str;
        boolean z;
        Iterable $this$any$iv;
        boolean z2;
        Intrinsics.checkNotNullParameter(s, "s");
        ScreenDiagnosis screenDiagnosis = ScreenDiagnosis.INSTANCE;
        Iterable $this$map$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(((UiElement) item$iv$iv).getName());
        }
        String it = screenDiagnosis.paymentText((List) destination$iv$iv);
        if (it != null) {
            return it;
        }
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it2 = (UiElement) element$iv$iv;
            if ((it2.getEditable() || it2.getHint()) ? false : true) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List shown = (List) destination$iv$iv2;
        List $this$any$iv2 = shown;
        if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
            z = false;
            str = null;
        } else {
            Iterator it3 = $this$any$iv2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    str = null;
                    z = false;
                    break;
                }
                Object element$iv = it3.next();
                UiElement e = (UiElement) element$iv;
                Iterable $this$any$iv3 = TOTAL_LABELS;
                if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                    $this$any$iv = $this$any$iv2;
                    z2 = false;
                    str = null;
                } else {
                    Iterator it4 = $this$any$iv3.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            $this$any$iv = $this$any$iv2;
                            str = null;
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it4.next();
                        $this$any$iv = $this$any$iv2;
                        str = null;
                        if (StringsKt.contains$default((CharSequence) Hant.INSTANCE.fold(e.getName()), (CharSequence) element$iv2, false, 2, (Object) null)) {
                            z2 = true;
                            break;
                        }
                        $this$any$iv2 = $this$any$iv;
                    }
                }
                if (z2 || AMOUNT.containsMatchIn(INSTANCE.rowText$core(e, shown))) {
                    z = true;
                    break;
                }
                $this$any$iv2 = $this$any$iv;
            }
        }
        boolean amount = z;
        if (amount && paySheet(shown)) {
            return "payment sheet with an amount";
        }
        return str;
    }

    public final boolean hasPayableAmount(ScreenSnapshot s) {
        boolean z;
        boolean amount;
        boolean z2;
        boolean amount2;
        Iterable $this$any$iv;
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            UiElement it2 = (UiElement) element$iv$iv;
            if ((it2.getEditable() || it2.getHint()) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List shown = (List) destination$iv$iv;
        List $this$any$iv2 = shown;
        if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
            Iterator it3 = $this$any$iv2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    amount = false;
                    break;
                }
                Object element$iv = it3.next();
                UiElement it4 = (UiElement) element$iv;
                if (AMOUNT.containsMatchIn(INSTANCE.rowText$core(it4, shown))) {
                    amount = true;
                    break;
                }
            }
        } else {
            amount = false;
        }
        if (!amount) {
            return false;
        }
        List $this$any$iv3 = shown;
        if (($this$any$iv3 instanceof Collection) && $this$any$iv3.isEmpty()) {
            z2 = false;
        } else {
            Iterator it5 = $this$any$iv3.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z2 = z;
                    break;
                }
                Object element$iv2 = it5.next();
                UiElement e = (UiElement) element$iv2;
                Iterable $this$any$iv4 = TOTAL_LABELS;
                if (($this$any$iv4 instanceof Collection) && ((Collection) $this$any$iv4).isEmpty()) {
                    amount2 = amount;
                    $this$any$iv = $this$any$iv3;
                    z2 = z;
                } else {
                    Iterator it6 = $this$any$iv4.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            amount2 = amount;
                            $this$any$iv = $this$any$iv3;
                            z2 = z;
                            break;
                        }
                        Object element$iv3 = it6.next();
                        String it7 = (String) element$iv3;
                        amount2 = amount;
                        $this$any$iv = $this$any$iv3;
                        z2 = false;
                        if (StringsKt.contains$default((CharSequence) Hant.INSTANCE.fold(e.getName()), (CharSequence) it7, false, 2, (Object) null)) {
                            z = true;
                            break;
                        }
                        z = false;
                        amount = amount2;
                        $this$any$iv3 = $this$any$iv;
                    }
                }
                if (z) {
                    z = true;
                    break;
                }
                z = z2;
                amount = amount2;
                $this$any$iv3 = $this$any$iv;
            }
        }
        if (!z) {
            ScreenDiagnosis screenDiagnosis = ScreenDiagnosis.INSTANCE;
            List $this$map$iv = shown;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                UiElement it8 = (UiElement) item$iv$iv;
                destination$iv$iv2.add(it8.getName());
            }
            if (screenDiagnosis.paymentText((List) destination$iv$iv2) == null && !paySheet(shown)) {
                return z2;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean unresolved$default(IrreversibleDetector irreversibleDetector, GateTarget gateTarget, JsonObject jsonObject, ScreenSnapshot screenSnapshot, ScreenSnapshot screenSnapshot2, int i, Object obj) {
        if ((i & 8) != 0) {
            screenSnapshot2 = null;
        }
        return irreversibleDetector.unresolved(gateTarget, jsonObject, screenSnapshot, screenSnapshot2);
    }

    public final boolean unresolved(GateTarget target, JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) {
        Intrinsics.checkNotNullParameter(args, "args");
        return target == GateTarget.Tap && tapTargets(args, snapshot, fresh).isEmpty();
    }

    public static /* synthetic */ IrrevAction matchName$default(IrreversibleDetector irreversibleDetector, String str, ScreenSnapshot screenSnapshot, UiElement uiElement, int i, Object obj) {
        if ((i & 2) != 0) {
            screenSnapshot = null;
        }
        if ((i & 4) != 0) {
            uiElement = null;
        }
        return irreversibleDetector.matchName(str, screenSnapshot, uiElement);
    }

    public final IrrevAction matchName(String name, ScreenSnapshot screen, UiElement hit) throws IOException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String strSubSequence;
        boolean z5;
        Intrinsics.checkNotNullParameter(name, "name");
        String raw = StringsKt.trim((CharSequence) Hant.INSTANCE.fold(name)).toString();
        if (raw.length() == 0) {
            return null;
        }
        String $this$filterNotTo$iv$iv = raw;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        String n = $this$filterNot$iv.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(n, "toLowerCase(...)");
        if (!SUBMIT_WORDS.contains(n) && !contacts(raw)) {
            if (RED_PACKET.contains(n)) {
                return IrrevAction.pay;
            }
            Iterable $this$any$iv = EXACT_PAY;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it.next();
                    String w = (String) element$iv;
                    Iterable $this$any$iv2 = EXACT_PAY_PREFIXES;
                    if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                        Iterator it2 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z2 = false;
                                break;
                            }
                            Object element$iv2 = it2.next();
                            if (Intrinsics.areEqual(n, ((String) element$iv2) + w)) {
                                z2 = true;
                                break;
                            }
                        }
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return IrrevAction.pay;
            }
            IrrevAction it3 = strong(raw);
            if (it3 != null) {
                return it3;
            }
            for (Map.Entry<IrrevAction, List<String>> entry : PREFIX_WORDS.entrySet()) {
                IrrevAction action = entry.getKey();
                for (String w2 : entry.getValue()) {
                    if (StringsKt.startsWith$default(n, w2, false, 2, (Object) null) && n.length() <= w2.length() + 4) {
                        return action;
                    }
                }
            }
            for (Map.Entry<IrrevAction, List<String>> entry2 : PUNCT_WORDS.entrySet()) {
                IrrevAction action2 = entry2.getKey();
                for (String w3 : entry2.getValue()) {
                    if (StringsKt.startsWith$default(n, w3, false, 2, (Object) null)) {
                        CharSequence $this$none$iv = StringsKt.drop(n, w3.length());
                        int i2 = 0;
                        while (true) {
                            if (i2 >= $this$none$iv.length()) {
                                z5 = true;
                                break;
                            }
                            char element$iv3 = $this$none$iv.charAt(i2);
                            if (Character.isLetterOrDigit(element$iv3)) {
                                z5 = false;
                                break;
                            }
                            i2++;
                        }
                        if (z5) {
                            return action2;
                        }
                    }
                }
            }
            Iterable $this$any$iv3 = BOOKING_WORDS;
            if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
                Iterator it4 = $this$any$iv3.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z3 = false;
                        break;
                    }
                    Object element$iv4 = it4.next();
                    String w4 = (String) element$iv4;
                    Iterable $this$any$iv4 = BOOKING_PREFIXES;
                    if (!($this$any$iv4 instanceof Collection) || !((Collection) $this$any$iv4).isEmpty()) {
                        Iterator it5 = $this$any$iv4.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                z4 = false;
                                break;
                            }
                            Object element$iv5 = it5.next();
                            if (Intrinsics.areEqual(n, ((String) element$iv5) + w4)) {
                                z4 = true;
                                break;
                            }
                        }
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        z3 = true;
                        break;
                    }
                }
            } else {
                z3 = false;
            }
            if (z3) {
                return IrrevAction.order;
            }
            String lower = raw.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
            for (Map.Entry<String, IrrevAction> entry3 : ENGLISH.entrySet()) {
                String w5 = entry3.getKey();
                IrrevAction action3 = entry3.getValue();
                if (StringsKt.startsWith$default(lower, w5, false, 2, (Object) null)) {
                    Character orNull = StringsKt.getOrNull(lower, w5.length());
                    if (!(orNull != null && Character.isLetter(orNull.charValue()))) {
                        return action3;
                    }
                }
            }
            if (screen != null) {
                List<String> list = GENERIC;
                String $this$trimEnd$iv$iv = n;
                int length = $this$trimEnd$iv$iv.length() - 1;
                if (length < 0) {
                    break;
                }
                while (true) {
                    int index$iv$iv = length;
                    length--;
                    if (Character.isLetterOrDigit($this$trimEnd$iv$iv.charAt(index$iv$iv))) {
                        strSubSequence = $this$trimEnd$iv$iv.subSequence(0, index$iv$iv + 1);
                        break;
                    }
                    if (length < 0) {
                        break;
                    }
                }
                String $this$trimEnd$iv = strSubSequence.toString();
                if (list.contains($this$trimEnd$iv)) {
                    return contextAction(screen, hit);
                }
            }
            return null;
        }
        return IrrevAction.submit;
    }

    private final boolean contacts(String raw) throws IOException {
        String strSubSequence;
        boolean z;
        boolean z2;
        String strSubSequence2;
        String $this$filterNotTo$iv$iv = raw;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        CharSequence $this$trimEnd$iv = $this$filterNot$iv.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue($this$trimEnd$iv, "toLowerCase(...)");
        CharSequence $this$trimEnd$iv$iv = $this$trimEnd$iv;
        int length = $this$trimEnd$iv$iv.length() - 1;
        if (length < 0) {
            break;
        }
        while (true) {
            int index$iv$iv = length;
            length--;
            char it = $this$trimEnd$iv$iv.charAt(index$iv$iv);
            if (Character.isLetterOrDigit(it)) {
                strSubSequence = $this$trimEnd$iv$iv.subSequence(0, index$iv$iv + 1);
                break;
            }
            if (length < 0) {
                break;
            }
        }
        String $this$trimEnd$iv2 = strSubSequence.toString();
        if (APPLY_WORDS.contains($this$trimEnd$iv2)) {
            return true;
        }
        Iterable $this$any$iv = CONTACT_WORDS;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it2 = $this$any$iv.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it2.next();
                String w = (String) element$iv;
                Iterable $this$any$iv2 = CONTACT_PREFIXES;
                if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                    Iterator it3 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it3.next();
                        String it4 = (String) element$iv2;
                        if (Intrinsics.areEqual($this$trimEnd$iv2, it4 + w)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        String lowerCase = raw.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        CharSequence $this$trimEnd$iv$iv2 = StringsKt.trim((CharSequence) lowerCase).toString();
        int length2 = $this$trimEnd$iv$iv2.length() - 1;
        if (length2 >= 0) {
            do {
                int index$iv$iv2 = length2;
                length2--;
                char it5 = $this$trimEnd$iv$iv2.charAt(index$iv$iv2);
                if (Character.isLetterOrDigit(it5)) {
                    strSubSequence2 = $this$trimEnd$iv$iv2.subSequence(0, index$iv$iv2 + 1);
                }
            } while (length2 >= 0);
        }
        String e = new Regex("\\s+").replace(strSubSequence2.toString(), StringUtils.SPACE);
        return CONTACT_ENGLISH.contains(e);
    }

    private final IrrevAction strong(String label) throws IOException {
        boolean z;
        String folded = Hant.INSTANCE.fold(label);
        int i = 0;
        Iterator it = CollectionsKt.plus((Collection) CollectionsKt.listOf(folded), (Iterable) new Regex("\\s+").split(folded, 0)).iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                return null;
            }
            CharSequence p = (String) it.next();
            CharSequence $this$filterNotTo$iv$iv = p;
            Appendable destination$iv$iv = new StringBuilder();
            for (int i2 = i; i2 < $this$filterNotTo$iv$iv.length(); i2++) {
                char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i2);
                if (!CharsKt.isWhitespace(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
            String strReplace = PAYMENT_ADS.replace($this$filterNot$iv, "");
            Iterable $this$forEach$iv = EXCLUDED;
            Iterator it2 = $this$forEach$iv.iterator();
            while (it2.hasNext()) {
                strReplace = StringsKt.replace$default(strReplace, (String) it2.next(), "", false, 4, (Object) null);
            }
            if ((strReplace.length() == 0 ? 1 : i) != 0) {
                i = 0;
            } else if (strReplace.length() > 12) {
                continue;
            } else {
                Iterable $this$firstOrNull$iv = STRONG.entrySet();
                for (Object element$iv : $this$firstOrNull$iv) {
                    String w = (String) ((Map.Entry) element$iv).getKey();
                    Iterator<Integer> it3 = INSTANCE.occurrences(strReplace, w).iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z = false;
                            break;
                        }
                        if (INSTANCE.actionAt(strReplace, w, ((Number) it3.next()).intValue())) {
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        obj = element$iv;
                        break;
                    }
                }
                Map.Entry it4 = (Map.Entry) obj;
                if (it4 != null) {
                    return (IrrevAction) it4.getValue();
                }
                i = 0;
            }
        }
    }

    private final Sequence<Integer> occurrences(final String t, final String w) {
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) t, w, 0, false, 6, (Object) null));
        int it = numValueOf.intValue();
        if (!(it >= 0)) {
            numValueOf = null;
        }
        return SequencesKt.generateSequence(numValueOf, (Function1<? super Integer, ? extends Integer>) new Function1() { // from class: com.mibot.core.gate.IrreversibleDetector$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IrreversibleDetector.occurrences$lambda$51(t, w, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer occurrences$lambda$51(String $t, String $w, int i) {
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) $t, $w, i + 1, false, 4, (Object) null));
        int it = numValueOf.intValue();
        if (it >= 0) {
            return numValueOf;
        }
        return null;
    }

    private final boolean actionAt(String t, String w, int i) {
        String strSubstring;
        if (i > 0 && STATUS_PREFIXES.contains(Character.valueOf(t.charAt(i - 1)))) {
            return false;
        }
        String $this$dropWhile$iv = t.substring(w.length() + i);
        Intrinsics.checkNotNullExpressionValue($this$dropWhile$iv, "substring(...)");
        int index$iv = 0;
        int length = $this$dropWhile$iv.length();
        while (true) {
            if (index$iv < length) {
                char it = $this$dropWhile$iv.charAt(index$iv);
                if (!Character.isLetterOrDigit(it)) {
                    index$iv++;
                } else {
                    strSubstring = $this$dropWhile$iv.substring(index$iv);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    break;
                }
            } else {
                strSubstring = "";
                break;
            }
        }
        String $this$dropWhile$iv2 = strSubstring;
        Iterable $this$none$iv = STATUS_SUFFIXES;
        if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$none$iv) {
            String it2 = (String) element$iv;
            if (StringsKt.startsWith$default($this$dropWhile$iv2, it2, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x01b5  */
    private final IrrevAction contextAction(ScreenSnapshot screen, UiElement hit) throws IOException {
        Object element$iv;
        boolean z;
        Iterable $this$any$iv;
        int $i$f$any;
        boolean z2;
        boolean z3;
        boolean z4;
        Iterable $this$mapNotNull$iv = screen.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            IrrevAction irrevActionStrong = INSTANCE.strong(((UiElement) element$iv$iv$iv).getName());
            if (irrevActionStrong != null) {
                destination$iv$iv.add(irrevActionStrong);
            }
        }
        List found = (List) destination$iv$iv;
        if (found.contains(IrrevAction.pay)) {
            return IrrevAction.pay;
        }
        List $this$firstOrNull$iv = found;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!(((IrrevAction) element$iv) != IrrevAction.order));
        IrrevAction it2 = (IrrevAction) element$iv;
        if (it2 != null) {
            return it2;
        }
        Iterable $this$filter$iv = screen.getElements();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it3 = (UiElement) element$iv$iv;
            if ((it3.getEditable() || it3.getHint()) ? false : true) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List shown = (List) destination$iv$iv2;
        Iterable $this$filter$iv2 = screen.getElements();
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            if (((UiElement) element$iv$iv2).getScrollable()) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        Iterable scrollables = (List) destination$iv$iv3;
        List $this$any$iv2 = shown;
        int $i$f$any2 = 0;
        if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
            z = false;
        } else {
            Iterator it4 = $this$any$iv2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv2 = it4.next();
                UiElement e = (UiElement) element$iv2;
                Iterable $this$any$iv3 = TOTAL_LABELS;
                if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                    $this$any$iv = $this$any$iv2;
                    $i$f$any = $i$f$any2;
                    z2 = false;
                } else {
                    Iterator it5 = $this$any$iv3.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            $this$any$iv = $this$any$iv2;
                            $i$f$any = $i$f$any2;
                            z2 = false;
                            break;
                        }
                        Object element$iv3 = it5.next();
                        $this$any$iv = $this$any$iv2;
                        $i$f$any = $i$f$any2;
                        if (StringsKt.contains$default((CharSequence) Hant.INSTANCE.fold(e.getName()), (CharSequence) element$iv3, false, 2, (Object) null)) {
                            z2 = true;
                            break;
                        }
                        $this$any$iv2 = $this$any$iv;
                        $i$f$any2 = $i$f$any;
                    }
                }
                if (!z2) {
                    if (AMOUNT.containsMatchIn(INSTANCE.rowText$core(e, shown))) {
                        Iterable $this$none$iv = scrollables;
                        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                            Iterator it6 = $this$none$iv.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    z4 = true;
                                    break;
                                }
                                Object element$iv4 = it6.next();
                                UiElement s = (UiElement) element$iv4;
                                if ((!INSTANCE.inside(e, s) || hit == null || INSTANCE.inside(hit, s)) ? false : true) {
                                    z4 = false;
                                    break;
                                }
                            }
                        } else {
                            z4 = true;
                        }
                        z3 = z4;
                    }
                }
                if (z3) {
                    z = true;
                    break;
                }
                $this$any$iv2 = $this$any$iv;
                $i$f$any2 = $i$f$any;
            }
        }
        boolean amount = z;
        if (amount && paySheet(shown)) {
            return IrrevAction.pay;
        }
        if (found.contains(IrrevAction.order) || amount) {
            return IrrevAction.order;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0392 A[LOOP:0: B:93:0x01f5->B:165:0x0392, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:168:0x0390 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ce A[LOOP:6: B:45:0x00f1->B:85:0x01ce, LOOP_END] */
    private final boolean paySheet(List<UiElement> shown) throws IOException {
        boolean z;
        Iterable $this$any$iv;
        int $i$f$any;
        boolean z2;
        Appendable destination$iv$iv;
        boolean bottomButton;
        Iterable $this$any$iv2;
        int $i$f$any2;
        boolean z3;
        String strSubSequence;
        boolean z4;
        Iterable $this$any$iv3;
        int $i$f$any3;
        String str;
        Iterator it;
        int $i$f$any4;
        String str2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int $i$f$any5;
        List<UiElement> $this$any$iv4 = shown;
        int $i$f$any6 = 0;
        if (($this$any$iv4 instanceof Collection) && $this$any$iv4.isEmpty()) {
            z = false;
        } else {
            Iterator it2 = $this$any$iv4.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it2.next();
                UiElement e = (UiElement) element$iv;
                Iterable $this$any$iv5 = ORDER_CONTEXT;
                if (($this$any$iv5 instanceof Collection) && ((Collection) $this$any$iv5).isEmpty()) {
                    $this$any$iv = $this$any$iv4;
                    $i$f$any = $i$f$any6;
                    z2 = false;
                } else {
                    Iterator it3 = $this$any$iv5.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            $this$any$iv = $this$any$iv4;
                            $i$f$any = $i$f$any6;
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it3.next();
                        String it4 = (String) element$iv2;
                        CharSequence $this$filterNot$iv = Hant.INSTANCE.fold(e.getName());
                        CharSequence $this$filterNotTo$iv$iv = $this$filterNot$iv;
                        Appendable destination$iv$iv2 = new StringBuilder();
                        Appendable destination$iv$iv3 = destination$iv$iv2;
                        int i = 0;
                        while (true) {
                            $this$any$iv = $this$any$iv4;
                            if (i >= $this$filterNotTo$iv$iv.length()) {
                                break;
                            }
                            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
                            if (CharsKt.isWhitespace(element$iv$iv)) {
                                destination$iv$iv = destination$iv$iv3;
                            } else {
                                destination$iv$iv = destination$iv$iv3;
                                destination$iv$iv.append(element$iv$iv);
                            }
                            i++;
                            destination$iv$iv3 = destination$iv$iv;
                            $this$any$iv4 = $this$any$iv;
                            $i$f$any6 = $i$f$any6;
                        }
                        $i$f$any = $i$f$any6;
                        if (StringsKt.contains$default((CharSequence) ((StringBuilder) destination$iv$iv3).toString(), (CharSequence) it4, false, 2, (Object) null)) {
                            z2 = true;
                            break;
                        }
                        $this$any$iv4 = $this$any$iv;
                        $i$f$any6 = $i$f$any;
                    }
                }
                if (z2) {
                    z = true;
                    break;
                }
                $this$any$iv4 = $this$any$iv;
                $i$f$any6 = $i$f$any;
            }
        }
        if (z) {
            return false;
        }
        List<UiElement> $this$any$iv6 = shown;
        int $i$f$any7 = 0;
        String str3 = "付款";
        String str4 = "";
        int i2 = 500;
        if (($this$any$iv6 instanceof Collection) && $this$any$iv6.isEmpty()) {
            bottomButton = false;
        } else {
            Iterator it5 = $this$any$iv6.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    bottomButton = false;
                    break;
                }
                Object element$iv3 = it5.next();
                UiElement b = (UiElement) element$iv3;
                if (!b.getClickable() || INSTANCE.top(b) < i2) {
                    $this$any$iv2 = $this$any$iv6;
                    $i$f$any2 = $i$f$any7;
                } else {
                    CharSequence $this$filterNot$iv2 = Hant.INSTANCE.fold(b.getName());
                    CharSequence $this$filterNotTo$iv$iv2 = $this$filterNot$iv2;
                    Appendable destination$iv$iv4 = new StringBuilder();
                    for (int i3 = 0; i3 < $this$filterNotTo$iv$iv2.length(); i3++) {
                        char element$iv$iv2 = $this$filterNotTo$iv$iv2.charAt(i3);
                        if (!CharsKt.isWhitespace(element$iv$iv2)) {
                            destination$iv$iv4.append(element$iv$iv2);
                        }
                    }
                    CharSequence n = ((StringBuilder) destination$iv$iv4).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(n, "toLowerCase(...)");
                    List<String> list = GENERIC;
                    CharSequence $this$trimEnd$iv$iv = n;
                    int length = $this$trimEnd$iv$iv.length() - 1;
                    if (length >= 0) {
                        while (true) {
                            int index$iv$iv = length;
                            length--;
                            $this$any$iv2 = $this$any$iv6;
                            char it6 = $this$trimEnd$iv$iv.charAt(index$iv$iv);
                            if (Character.isLetterOrDigit(it6)) {
                                $i$f$any2 = $i$f$any7;
                                int $i$f$any8 = index$iv$iv + 1;
                                strSubSequence = $this$trimEnd$iv$iv.subSequence(0, $i$f$any8);
                                break;
                            }
                            $i$f$any2 = $i$f$any7;
                            if (length >= 0) {
                                $i$f$any7 = $i$f$any2;
                                $this$any$iv6 = $this$any$iv2;
                            }
                        }
                        if (!list.contains(strSubSequence.toString()) || StringsKt.contains$default(n, (CharSequence) "支付", false, 2, (Object) null) || StringsKt.contains$default(n, (CharSequence) "付款", false, 2, (Object) null)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z3 = z4;
                        if (z3) {
                            bottomButton = true;
                            break;
                        }
                        $i$f$any7 = $i$f$any2;
                        $this$any$iv6 = $this$any$iv2;
                        i2 = 500;
                    } else {
                        $this$any$iv2 = $this$any$iv6;
                        $i$f$any2 = $i$f$any7;
                    }
                    if (list.contains(strSubSequence.toString())) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                    }
                    if (z3) {
                        bottomButton = true;
                        break;
                    }
                    $i$f$any7 = $i$f$any2;
                    $this$any$iv6 = $this$any$iv2;
                    i2 = 500;
                }
                if (z3) {
                    bottomButton = true;
                    break;
                }
                $i$f$any7 = $i$f$any2;
                $this$any$iv6 = $this$any$iv2;
                i2 = 500;
            }
        }
        List<UiElement> $this$any$iv7 = shown;
        int $i$f$any9 = 0;
        if (($this$any$iv7 instanceof Collection) && $this$any$iv7.isEmpty()) {
            return false;
        }
        Iterator it7 = $this$any$iv7.iterator();
        while (it7.hasNext()) {
            Object element$iv4 = it7.next();
            UiElement e2 = (UiElement) element$iv4;
            int i4 = 0;
            CharSequence $this$filterNot$iv3 = Hant.INSTANCE.fold(e2.getName());
            CharSequence $this$filterNotTo$iv$iv3 = $this$filterNot$iv3;
            Appendable destination$iv$iv5 = new StringBuilder();
            int i5 = 0;
            while (true) {
                $this$any$iv3 = $this$any$iv7;
                if (i5 >= $this$filterNotTo$iv$iv3.length()) {
                    break;
                }
                char element$iv$iv3 = $this$filterNotTo$iv$iv3.charAt(i5);
                if (!CharsKt.isWhitespace(element$iv$iv3)) {
                    destination$iv$iv5.append(element$iv$iv3);
                }
                i5++;
                $this$any$iv7 = $this$any$iv3;
            }
            String t = PAYMENT_ADS.replace(((StringBuilder) destination$iv$iv5).toString(), str4);
            Iterable $this$any$iv8 = PAY_SHEET_WORDS;
            if (($this$any$iv8 instanceof Collection) && ((Collection) $this$any$iv8).isEmpty()) {
                $i$f$any3 = $i$f$any9;
                str = str4;
                it = it7;
                $i$f$any4 = 0;
            } else {
                Iterator it8 = $this$any$iv8.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        $i$f$any3 = $i$f$any9;
                        str = str4;
                        it = it7;
                        $i$f$any4 = 0;
                        break;
                    }
                    Object element$iv5 = it8.next();
                    String it9 = (String) element$iv5;
                    $i$f$any3 = $i$f$any9;
                    str = str4;
                    it = it7;
                    Object element$iv6 = element$iv4;
                    int i6 = i4;
                    if (StringsKt.contains$default((CharSequence) t, (CharSequence) it9, false, 2, (Object) null)) {
                        $i$f$any4 = 1;
                        break;
                    }
                    $i$f$any9 = $i$f$any3;
                    str4 = str;
                    it7 = it;
                    element$iv4 = element$iv6;
                    i4 = i6;
                }
            }
            if ($i$f$any4 != 0 || PAY_SHEET_ENGLISH.containsMatchIn(e2.getName())) {
                str2 = str3;
            } else {
                Iterable $this$any$iv9 = CollectionsKt.listOf((Object[]) new String[]{"支付", str3});
                if (($this$any$iv9 instanceof Collection) && ((Collection) $this$any$iv9).isEmpty()) {
                    str2 = str3;
                    z6 = false;
                } else {
                    Iterator it10 = $this$any$iv9.iterator();
                    while (true) {
                        if (!it10.hasNext()) {
                            str2 = str3;
                            z6 = false;
                            break;
                        }
                        Object element$iv7 = it10.next();
                        String w = (String) element$iv7;
                        Iterator<Integer> it11 = INSTANCE.occurrences(t, w).iterator();
                        while (true) {
                            if (!it11.hasNext()) {
                                str2 = str3;
                                z7 = false;
                                break;
                            }
                            Object element$iv8 = it11.next();
                            int it12 = ((Number) element$iv8).intValue();
                            str2 = str3;
                            if (INSTANCE.actionAt(t, w, it12)) {
                                z7 = true;
                                break;
                            }
                            str3 = str2;
                        }
                        if (z7) {
                            z6 = true;
                            break;
                        }
                        str3 = str2;
                    }
                }
                if (!z6) {
                    if (!bottomButton || INSTANCE.top(e2) < 500) {
                        z8 = false;
                    } else {
                        Iterable $this$any$iv10 = WEAK_PAY_SHEET_WORDS;
                        if (!($this$any$iv10 instanceof Collection) || !((Collection) $this$any$iv10).isEmpty()) {
                            Iterator it13 = $this$any$iv10.iterator();
                            while (true) {
                                if (!it13.hasNext()) {
                                    z8 = false;
                                    $i$f$any5 = 0;
                                    break;
                                }
                                Object element$iv9 = it13.next();
                                String it14 = (String) element$iv9;
                                z8 = false;
                                if (StringsKt.contains$default((CharSequence) t, (CharSequence) it14, false, 2, (Object) null)) {
                                    $i$f$any5 = 1;
                                    break;
                                }
                            }
                        } else {
                            $i$f$any5 = 0;
                            z8 = false;
                        }
                        if ($i$f$any5 != 0) {
                        }
                        if (z5) {
                            return true;
                        }
                        $this$any$iv7 = $this$any$iv3;
                        $i$f$any9 = $i$f$any3;
                        str4 = str;
                        it7 = it;
                        str3 = str2;
                    }
                    z5 = z8;
                    if (z5) {
                        return true;
                    }
                    $this$any$iv7 = $this$any$iv3;
                    $i$f$any9 = $i$f$any3;
                    str4 = str;
                    it7 = it;
                    str3 = str2;
                }
            }
            z5 = true;
            if (z5) {
                return true;
            }
            $this$any$iv7 = $this$any$iv3;
            $i$f$any9 = $i$f$any3;
            str4 = str;
            it7 = it;
            str3 = str2;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00be  */
    public final String rowText$core(UiElement start, List<UiElement> elements) {
        boolean z;
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i = 4;
        if (start.getBounds().size() != 4) {
            return start.getName();
        }
        List<UiElement> $this$filter$iv = elements;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement e = (UiElement) element$iv$iv;
            if (e == start || e.getBounds().size() != i || e.getBounds().get(0).intValue() < start.getBounds().get(0).intValue()) {
                z = false;
            } else {
                int iIntValue = start.getBounds().get(1).intValue();
                int iIntValue2 = start.getBounds().get(3).intValue();
                int iRowText$cy = rowText$cy(e);
                if (iIntValue <= iRowText$cy && iRowText$cy <= iIntValue2) {
                    int iIntValue3 = e.getBounds().get(1).intValue();
                    int iIntValue4 = e.getBounds().get(3).intValue();
                    int iRowText$cy2 = rowText$cy(start);
                    if (iIntValue3 <= iRowText$cy2 && iRowText$cy2 <= iIntValue4) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
            i = 4;
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        return start.getName() + CollectionsKt.joinToString$default(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.core.gate.IrreversibleDetector$rowText$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                UiElement it = (UiElement) t;
                Integer num = it.getBounds().get(0);
                UiElement it2 = (UiElement) t2;
                return ComparisonsKt.compareValues(num, it2.getBounds().get(0));
            }
        }), "", null, null, 0, null, new Function1() { // from class: com.mibot.core.gate.IrreversibleDetector$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IrreversibleDetector.rowText$lambda$78((UiElement) obj);
            }
        }, 30, null);
    }

    private static final int rowText$cy(UiElement e) {
        return (e.getBounds().get(1).intValue() + e.getBounds().get(3).intValue()) / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence rowText$lambda$78(UiElement it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        CharSequence $this$filterNot$iv = it.getName();
        CharSequence $this$filterNotTo$iv$iv = $this$filterNot$iv;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv2 = ((StringBuilder) destination$iv$iv).toString();
        return $this$filterNot$iv2;
    }

    private final int top(UiElement e) {
        if (e.getBounds().size() == 4) {
            return e.getBounds().get(1).intValue();
        }
        return 0;
    }

    private final IrrevAction matchResource(String id) {
        for (String it : resourceWords(id)) {
            IrrevAction irrevAction = RESOURCE_WORDS.get(it);
            if (irrevAction != null) {
                return irrevAction;
            }
        }
        return null;
    }

    private final List<String> resourceWords(String id) {
        String lowerCase = new Regex("([a-z0-9])([A-Z])").replace(StringsKt.substringAfterLast$default(id, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), "$1_$2").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.split$default((CharSequence) lowerCase, new char[]{'_', Soundex.SILENT_MARKER, '.'}, false, 0, 6, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[LOOP:3: B:60:0x010f->B:108:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0100  */
    /* JADX WARN: Code duplicated, block: B:59:0x010b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0115  */
    /* JADX WARN: Code duplicated, block: B:67:0x012a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x012d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x012e  */
    /* JADX WARN: Code duplicated, block: B:78:0x016c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0198  */
    /* JADX WARN: Code duplicated, block: B:89:0x01de  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e4 A[LOOP:2: B:76:0x0166->B:93:0x01e4, LOOP_END] */
    public final boolean editsField$core(UiElement e, ScreenSnapshot s) throws IOException {
        boolean clears;
        Iterable $this$any$iv;
        Iterator it;
        boolean z;
        Object element$iv;
        int cy;
        Iterable $this$any$iv2;
        UiElement f;
        int i;
        char c;
        boolean z2;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(s, "s");
        int i2 = 1;
        if (e.getEditable()) {
            return true;
        }
        int i3 = 0;
        if (e.getBounds().size() != 4) {
            return false;
        }
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it2 = (UiElement) element$iv$iv;
            if (it2.getEditable() && it2.getBounds().size() == 4 && it2 != e) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable fields = (List) destination$iv$iv;
        CharSequence $this$filterNot$iv = Hant.INSTANCE.fold(e.getName());
        CharSequence $this$filterNotTo$iv$iv = $this$filterNot$iv;
        Appendable destination$iv$iv2 = new StringBuilder();
        for (int i4 = 0; i4 < $this$filterNotTo$iv$iv.length(); i4++) {
            char element$iv$iv2 = $this$filterNotTo$iv$iv.charAt(i4);
            if (!CharsKt.isWhitespace(element$iv$iv2)) {
                destination$iv$iv2.append(element$iv$iv2);
            }
        }
        String $this$filterNot$iv2 = ((StringBuilder) destination$iv$iv2).toString();
        String n = $this$filterNot$iv2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(n, "toLowerCase(...)");
        if (FIELD_CLEAR_WORDS.contains(n)) {
            clears = true;
        } else {
            String r = e.getResourceId();
            if (r != null && INSTANCE.resourceWords(r).contains("clear")) {
                clears = true;
            } else {
                clears = false;
            }
        }
        if (n.length() == 0) {
            String p0 = e.getResourceId();
            boolean bareIcon = (p0 != null ? matchResource(p0) : null) == null;
            if (!clears || bareIcon) {
                $this$any$iv = fields;
                if (($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            if (INSTANCE.inside(e, (UiElement) element$iv)) {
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
                    return true;
                }
            }
            if (!clears) {
                return false;
            }
            cy = (e.getBounds().get(1).intValue() + e.getBounds().get(3).intValue()) / 2;
            $this$any$iv2 = fields;
            if (!($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                return false;
            }
            for (Object element$iv2 : $this$any$iv2) {
                f = (UiElement) element$iv2;
                int iIntValue = f.getBounds().get(i2).intValue();
                if (cy <= f.getBounds().get(3).intValue() || iIntValue > cy) {
                    i = i3;
                } else {
                    i = 1;
                }
                if (i != 0 || e.getBounds().get(i3).intValue() < f.getBounds().get(i3).intValue() - 80) {
                    c = 2;
                } else {
                    int iIntValue2 = e.getBounds().get(i3).intValue();
                    c = 2;
                    z2 = iIntValue2 <= f.getBounds().get(2).intValue() + 80;
                    if (z2) {
                        return true;
                    }
                    i2 = 1;
                    i3 = 0;
                }
                if (z2) {
                    return true;
                }
                i2 = 1;
                i3 = 0;
            }
            return false;
        }
        if (!clears) {
            $this$any$iv = fields;
            if ($this$any$iv instanceof Collection) {
                it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        if (INSTANCE.inside(e, (UiElement) element$iv)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        if (INSTANCE.inside(e, (UiElement) element$iv)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                return true;
            }
        } else {
            $this$any$iv = fields;
            if ($this$any$iv instanceof Collection) {
                it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        if (INSTANCE.inside(e, (UiElement) element$iv)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        if (INSTANCE.inside(e, (UiElement) element$iv)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                return true;
            }
        }
        if (!clears) {
            return false;
        }
        cy = (e.getBounds().get(1).intValue() + e.getBounds().get(3).intValue()) / 2;
        $this$any$iv2 = fields;
        if (!($this$any$iv2 instanceof Collection)) {
        }
        while (r14.hasNext()) {
            f = (UiElement) element$iv2;
            int iIntValue3 = f.getBounds().get(i2).intValue();
            if (cy <= f.getBounds().get(3).intValue()) {
                i = i3;
            } else {
                i = i3;
            }
            if (i != 0) {
                c = 2;
            } else {
                c = 2;
            }
            if (z2) {
                return true;
            }
            i2 = 1;
            i3 = 0;
        }
        return false;
    }

    private final Irreversible elementHit(UiElement e, ScreenSnapshot s) throws IOException {
        IrrevAction it;
        for (UiElement x : withChildren(e, s)) {
            if (!editsField$core(x, s)) {
                IrrevAction it2 = matchName(x.getName(), s, x);
                if (it2 != null) {
                    return new Irreversible(it2, StringsKt.trim((CharSequence) x.getName()).toString());
                }
                String r = x.getResourceId();
                if (r != null && (it = INSTANCE.matchResource(r)) != null) {
                    return new Irreversible(it, r);
                }
            }
        }
        return null;
    }

    private final Irreversible tapHit(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) throws IOException {
        Irreversible irreversible;
        boolean z;
        boolean z2;
        Irreversible it;
        boolean z3;
        List<Pair<UiElement, ScreenSnapshot>> listTapTargets = tapTargets(args, snapshot, fresh);
        if (!listTapTargets.isEmpty()) {
            List<Pair<UiElement, ScreenSnapshot>> $this$all$iv = listTapTargets;
            if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                Iterator it2 = $this$all$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z3 = true;
                        break;
                    }
                    Object element$iv = it2.next();
                    Pair pair = (Pair) element$iv;
                    UiElement e = (UiElement) pair.component1();
                    if (!INSTANCE.editsField$core(e, (ScreenSnapshot) pair.component2())) {
                        z3 = false;
                        break;
                    }
                }
            } else {
                z3 = true;
            }
            if (z3) {
                return null;
            }
        }
        for (Pair<UiElement, ScreenSnapshot> pair2 : listTapTargets) {
            UiElement e2 = pair2.component1();
            Irreversible it3 = elementHit(e2, pair2.component2());
            if (it3 != null) {
                return it3;
            }
        }
        if (str(args, "ref") == null) {
            List<Pair<UiElement, ScreenSnapshot>> $this$all$iv2 = listTapTargets;
            if (!($this$all$iv2 instanceof Collection) || !$this$all$iv2.isEmpty()) {
                Iterator it4 = $this$all$iv2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv2 = it4.next();
                    Pair pair3 = (Pair) element$iv2;
                    UiElement e3 = (UiElement) pair3.component1();
                    Iterable $this$all$iv3 = INSTANCE.withChildren(e3, (ScreenSnapshot) pair3.component2());
                    if (!($this$all$iv3 instanceof Collection) || !((Collection) $this$all$iv3).isEmpty()) {
                        Iterator it5 = $this$all$iv3.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                z2 = true;
                                break;
                            }
                            Object element$iv3 = it5.next();
                            if (!StringsKt.isBlank(((UiElement) element$iv3).getName())) {
                                z2 = false;
                                break;
                            }
                        }
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                ScreenSnapshot s = fresh == null ? snapshot : fresh;
                Integer y = num(args, "y");
                if (s != null && y != null && (it = rowHit(s, y.intValue())) != null) {
                    return it;
                }
            }
        }
        for (String k : CollectionsKt.listOf((Object[]) new String[]{"target", "text", "seen"})) {
            String t = INSTANCE.str(args, k);
            if (t != null) {
                IrrevAction it6 = matchName$default(INSTANCE, t, fresh == null ? snapshot : fresh, null, 4, null);
                irreversible = it6 != null ? new Irreversible(it6, StringsKt.trim((CharSequence) t).toString()) : null;
            } else {
                irreversible = null;
            }
            if (irreversible != null) {
                return irreversible;
            }
        }
        return null;
    }

    private final List<Pair<UiElement, ScreenSnapshot>> tapTargets(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) {
        ScreenSnapshot s;
        Object element$iv;
        Pair<Integer, Integer> pairCenter;
        String ref = str(args, "ref");
        Pair now = null;
        if (ref == null) {
            if (fresh != null) {
                s = fresh;
            } else {
                if (snapshot == null) {
                    return CollectionsKt.emptyList();
                }
                s = snapshot;
            }
            Integer num = num(args, "x");
            if (num == null) {
                return CollectionsKt.emptyList();
            }
            int x = num.intValue();
            Integer num2 = num(args, "y");
            if (num2 == null) {
                return CollectionsKt.emptyList();
            }
            int y = num2.intValue();
            UiElement it = at(s, x, y);
            now = it != null ? TuplesKt.to(it, s) : null;
            return CollectionsKt.listOfNotNull(now);
        }
        if (snapshot != null) {
            ScreenSnapshot s2 = Intrinsics.areEqual(snapshot.getSnapshotId(), INSTANCE.str(args, "snapshotId")) ? snapshot : null;
            if (s2 != null) {
                Iterable $this$firstOrNull$iv = s2.getElements();
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it2.next();
                } while (!Intrinsics.areEqual(((UiElement) element$iv).getRef(), ref));
                UiElement e = (UiElement) element$iv;
                if (e == null) {
                    return CollectionsKt.emptyList();
                }
                if (fresh != null && (pairCenter = INSTANCE.center(e)) != null) {
                    int x2 = pairCenter.component1().intValue();
                    int y2 = pairCenter.component2().intValue();
                    UiElement it3 = INSTANCE.at(fresh, x2, y2);
                    if (it3 != null) {
                        now = TuplesKt.to(it3, fresh);
                    }
                }
                return CollectionsKt.listOfNotNull((Object[]) new Pair[]{TuplesKt.to(e, s2), now});
            }
        }
        return CollectionsKt.emptyList();
    }

    private final Irreversible rowHit(ScreenSnapshot s, int y) throws IOException {
        Irreversible irreversible;
        Iterable $this$filterNot$iv = rowElements(s, y);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            if (!INSTANCE.editsField$core((UiElement) element$iv$iv, s)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterator it = ((List) destination$iv$iv).iterator();
        do {
            irreversible = null;
            if (!it.hasNext()) {
                break;
            }
            UiElement e = (UiElement) it.next();
            IrrevAction it2 = INSTANCE.matchName(e.getName(), s, e);
            if (it2 != null) {
                irreversible = new Irreversible(it2, StringsKt.trim((CharSequence) e.getName()).toString());
            }
        } while (irreversible == null);
        return irreversible;
    }

    private final List<UiElement> rowElements(ScreenSnapshot s, int y) {
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it = (UiElement) element$iv$iv;
            boolean z = false;
            if (!StringsKt.isBlank(it.getName()) && !it.getEditable() && it.getBounds().size() == 4) {
                if ((y <= it.getBounds().get(3).intValue() && it.getBounds().get(1).intValue() <= y) && INSTANCE.height(it) <= 150) {
                    z = true;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    private final UiElement at(ScreenSnapshot s, int x, int y) {
        Object minElem$iv;
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it = (UiElement) element$iv$iv;
            if (INSTANCE.contains(it, x, y)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable under = (List) destination$iv$iv;
        Iterable $this$filter$iv2 = under;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            UiElement it2 = (UiElement) element$iv$iv2;
            if (it2.getClickable()) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv2;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        Object minElem$iv2 = null;
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                UiElement p0 = (UiElement) minElem$iv;
                long minValue$iv = area(p0);
                do {
                    Object e$iv = iterator$iv.next();
                    UiElement p1 = (UiElement) e$iv;
                    long v$iv = area(p1);
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        UiElement uiElement = (UiElement) minElem$iv;
        if (uiElement != null) {
            return uiElement;
        }
        Iterable $this$minByOrNull$iv2 = under;
        Iterator iterator$iv2 = $this$minByOrNull$iv2.iterator();
        if (iterator$iv2.hasNext()) {
            minElem$iv2 = iterator$iv2.next();
            if (iterator$iv2.hasNext()) {
                UiElement p2 = (UiElement) minElem$iv2;
                long minValue$iv2 = area(p2);
                do {
                    Object e$iv2 = iterator$iv2.next();
                    UiElement p3 = (UiElement) e$iv2;
                    long v$iv2 = area(p3);
                    if (minValue$iv2 > v$iv2) {
                        minElem$iv2 = e$iv2;
                        minValue$iv2 = v$iv2;
                    }
                } while (iterator$iv2.hasNext());
            }
        }
        return (UiElement) minElem$iv2;
    }

    private final List<UiElement> withChildren(UiElement e, ScreenSnapshot s) {
        if (!StringsKt.isBlank(e.getName()) || !e.getClickable()) {
            return CollectionsKt.listOf(e);
        }
        List listListOf = CollectionsKt.listOf(e);
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it = (UiElement) element$iv$iv;
            if ((it == e || it.getClickable() || StringsKt.isBlank(it.getName()) || !INSTANCE.inside(it, e)) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.plus((Collection) listListOf, destination$iv$iv);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    private final Irreversible enterHit(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot s, int key) {
        UiElement uiElement;
        Iterable elements;
        Object element$iv;
        UiElement it;
        UiElement uiElement2;
        Collection destination$iv$iv;
        boolean z;
        Iterable elements2;
        Iterable elements3;
        Object element$iv2;
        UiElement it2;
        String keyName = key == KEY_SPACE ? "空格" : "回车";
        String ref = str(args, "ref");
        if (ref == null || snapshot == null) {
            uiElement = null;
        } else {
            ScreenSnapshot screenSnapshot = Intrinsics.areEqual(snapshot.getSnapshotId(), INSTANCE.str(args, "snapshotId")) ? snapshot : null;
            if (screenSnapshot == null || (elements = screenSnapshot.getElements()) == null) {
                uiElement = null;
            } else {
                Iterable $this$firstOrNull$iv = elements;
                Iterator it3 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it3.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it3.next();
                    it = (UiElement) element$iv;
                } while (!Intrinsics.areEqual(it.getRef(), ref));
                uiElement = (UiElement) element$iv;
            }
        }
        UiElement field = uiElement;
        if (field != null) {
            uiElement2 = field;
        } else if (s == null || (elements3 = s.getElements()) == null) {
            uiElement2 = null;
        } else {
            Iterable $this$firstOrNull$iv2 = elements3;
            Iterator it4 = $this$firstOrNull$iv2.iterator();
            do {
                if (!it4.hasNext()) {
                    element$iv2 = null;
                    break;
                }
                element$iv2 = it4.next();
                it2 = (UiElement) element$iv2;
            } while (!it2.getFocused());
            uiElement2 = (UiElement) element$iv2;
        }
        UiElement focused = uiElement2;
        if (focused != null) {
            if (focused.getEditable()) {
                if (key != KEY_SPACE) {
                    if (!isSearch(focused, s == null ? snapshot : s)) {
                        return new Irreversible(IrrevAction.send, keyName + ":" + label(focused));
                    }
                }
                return null;
            }
            ScreenSnapshot it5 = s == null ? snapshot : s;
            if (it5 != null) {
                return INSTANCE.elementHit(focused, it5);
            }
            return null;
        }
        if (s == null || (elements2 = s.getElements()) == null) {
            destination$iv$iv = null;
        } else {
            Iterable $this$filter$iv = elements2;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                UiElement it6 = (UiElement) element$iv$iv;
                if (it6.getEditable()) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            destination$iv$iv = (List) destination$iv$iv2;
        }
        if (destination$iv$iv == null) {
            destination$iv$iv = CollectionsKt.emptyList();
        }
        Collection fields = destination$iv$iv;
        if (!fields.isEmpty()) {
            Collection $this$all$iv = fields;
            if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                Iterator it7 = $this$all$iv.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv3 = it7.next();
                    UiElement it8 = (UiElement) element$iv3;
                    if (!INSTANCE.isSearch(it8, s)) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                return null;
            }
        }
        return new Irreversible(IrrevAction.send, keyName + ":焦点不明");
    }

    private final boolean isSearch(UiElement e, ScreenSnapshot s) throws IOException {
        boolean z;
        boolean z2;
        boolean z3;
        UiElement uiElement = e;
        if (s != null) {
            Iterable $this$any$iv = ElementContext.INSTANCE.row(uiElement, s);
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z3 = false;
                        break;
                    }
                    Object element$iv = it.next();
                    UiElement b = (UiElement) element$iv;
                    if (b.getClickable() && !b.getEditable() && INSTANCE.sendLike(b.getName())) {
                        z3 = true;
                        break;
                    }
                }
            } else {
                z3 = false;
            }
            if (z3) {
                return false;
            }
        }
        if (e.getSearchField()) {
            return true;
        }
        String lowerCase = e.getRole().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "search", false, 2, (Object) null)) {
            return true;
        }
        Hant hant = Hant.INSTANCE;
        String[] strArr = new String[2];
        String name = e.getName();
        if (!e.getHint()) {
            name = null;
        }
        strArr[0] = name;
        strArr[1] = e.getPlaceholder();
        String hint = hant.fold(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, KEY_SPACE, null)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(hint, "toLowerCase(...)");
        Iterable $this$any$iv2 = SEARCH_FIELD;
        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
            Iterator it2 = $this$any$iv2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv2 = it2.next();
                if (StringsKt.contains$default((CharSequence) hint, (CharSequence) element$iv2, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        String it3 = e.getResourceId();
        if (it3 != null && INSTANCE.resourceWords(it3).contains("search")) {
            return true;
        }
        if (s == null) {
            return false;
        }
        int i = 4;
        if (e.getBounds().size() != 4) {
            return false;
        }
        Iterable $this$any$iv3 = s.getElements();
        if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
            return false;
        }
        for (Object element$iv3 : $this$any$iv3) {
            UiElement b2 = (UiElement) element$iv3;
            if (b2 != uiElement && b2.getClickable() && !b2.getEditable() && b2.getBounds().size() == i) {
                Set<String> set = SEARCH_BUTTONS;
                CharSequence $this$filterNot$iv = Hant.INSTANCE.fold(b2.getName());
                CharSequence $this$filterNotTo$iv$iv = $this$filterNot$iv;
                Appendable destination$iv$iv = new StringBuilder();
                for (int i2 = 0; i2 < $this$filterNotTo$iv$iv.length(); i2++) {
                    char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i2);
                    if (!CharsKt.isWhitespace(element$iv$iv)) {
                        destination$iv$iv.append(element$iv$iv);
                    }
                }
                String lowerCase2 = ((StringBuilder) destination$iv$iv).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (set.contains(lowerCase2)) {
                    int iIntValue = e.getBounds().get(1).intValue();
                    int iIntValue2 = e.getBounds().get(3).intValue();
                    int iIntValue3 = (b2.getBounds().get(1).intValue() + b2.getBounds().get(3).intValue()) / 2;
                    z2 = iIntValue <= iIntValue3 && iIntValue3 <= iIntValue2;
                }
            }
            if (z2) {
                return true;
            }
            uiElement = e;
            i = 4;
        }
        return false;
    }

    private final boolean sendLike(String name) throws IOException {
        boolean z;
        CharSequence $this$filterNot$iv = Hant.INSTANCE.fold(name);
        CharSequence $this$filterNotTo$iv$iv = $this$filterNot$iv;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv2 = ((StringBuilder) destination$iv$iv).toString();
        String n = $this$filterNot$iv2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(n, "toLowerCase(...)");
        if (!(n.length() == 0)) {
            Iterable $this$any$iv = (Iterable) MapsKt.getValue(PREFIX_WORDS, IrrevAction.send);
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                z = false;
            } else {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        String it2 = (String) element$iv;
                        if (StringsKt.startsWith$default(n, it2, false, 2, (Object) null) && n.length() <= it2.length() + 4) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            }
            return z || Intrinsics.areEqual(n, "send") || Intrinsics.areEqual(n, "post");
        }
        return false;
    }

    private final Irreversible swipeHit(JsonObject args, ScreenSnapshot s) {
        boolean z;
        Object minElem$iv;
        Pair<Integer, Integer> pairHorizontal = horizontal(args);
        if (pairHorizontal == null) {
            return null;
        }
        int sx = pairHorizontal.component1().intValue();
        int sy = pairHorizontal.component2().intValue();
        if (s == null) {
            return null;
        }
        Iterable $this$any$iv = s.getElements();
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                UiElement it2 = (UiElement) element$iv;
                if (it2.getScrollable() && INSTANCE.contains(it2, sx, sy) && INSTANCE.height(it2) < 400) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it3 = (UiElement) element$iv$iv;
            if (INSTANCE.contains(it3, sx, sy) && it3.getClickable() && !it3.getScrollable() && INSTANCE.width(it3) >= 600) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                UiElement p0 = (UiElement) minElem$iv;
                long minValue$iv = area(p0);
                do {
                    Object e$iv = iterator$iv.next();
                    UiElement p1 = (UiElement) e$iv;
                    long v$iv = area(p1);
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        UiElement row = (UiElement) minElem$iv;
        if (row == null) {
            return null;
        }
        return new Irreversible(IrrevAction.delete, "swipe on " + label(row));
    }

    private final Pair<Integer, Integer> horizontal(JsonObject args) {
        if (args.containsKey("startX")) {
            Integer num = num(args, "startX");
            if (num != null) {
                int x1 = num.intValue();
                Integer num2 = num(args, "startY");
                if (num2 != null) {
                    int y1 = num2.intValue();
                    Integer num3 = num(args, "endX");
                    if (num3 != null) {
                        int x2 = num3.intValue();
                        Integer num4 = num(args, "endY");
                        if (num4 != null) {
                            int y2 = num4.intValue();
                            int dx = Math.abs(x2 - x1);
                            if (dx < 400 || dx <= Math.abs(y2 - y1)) {
                                return null;
                            }
                            return TuplesKt.to(Integer.valueOf(x1), Integer.valueOf(y1));
                        }
                    }
                    return null;
                }
            }
            return null;
        }
        String dir = str(args, "direction");
        if (dir == null) {
            return null;
        }
        if (!Intrinsics.areEqual(dir, "left") && !Intrinsics.areEqual(dir, "right")) {
            return null;
        }
        Integer num5 = num(args, "amount");
        int dist = Math.min(650, (num5 != null ? num5.intValue() : 3) * 100);
        if (dist < 400) {
            return null;
        }
        Integer num6 = num(args, "x");
        int cx = num6 != null ? num6.intValue() : 500;
        Integer num7 = num(args, "y");
        int cy = num7 != null ? num7.intValue() : 500;
        return TuplesKt.to(Integer.valueOf(Math.max(50, Math.min(949, MathKt.roundToInt(((double) cx) - (((double) (Intrinsics.areEqual(dir, "left") ? dist : -dist)) / 2.0d))))), Integer.valueOf(cy));
    }

    private final Integer key(JsonObject args) {
        String p0 = str(args, "key");
        if (p0 != null) {
            return PressKeys.INSTANCE.resolve(p0);
        }
        return null;
    }

    private final String label(UiElement e) {
        String string = StringsKt.trim((CharSequence) e.getName()).toString();
        if (string.length() == 0) {
            String resourceId = e.getResourceId();
            if (resourceId == null) {
                resourceId = e.getRef();
            }
            string = resourceId;
        }
        return string;
    }

    private final Pair<Integer, Integer> center(UiElement e) {
        if (e.getBounds().size() != 4) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf((e.getBounds().get(0).intValue() + e.getBounds().get(2).intValue()) / 2), Integer.valueOf((e.getBounds().get(1).intValue() + e.getBounds().get(3).intValue()) / 2));
    }

    private final boolean contains(UiElement e, int x, int y) {
        if (e.getBounds().size() != 4) {
            return false;
        }
        if (x <= e.getBounds().get(2).intValue() && e.getBounds().get(0).intValue() <= x) {
            return y <= e.getBounds().get(3).intValue() && e.getBounds().get(1).intValue() <= y;
        }
        return false;
    }

    private final boolean inside(UiElement child, UiElement parent) {
        List<Integer> bounds = child.getBounds();
        List<Integer> bounds2 = parent.getBounds();
        return bounds.size() == 4 && bounds2.size() == 4 && bounds.get(0).intValue() >= bounds2.get(0).intValue() && bounds.get(1).intValue() >= bounds2.get(1).intValue() && bounds.get(2).intValue() <= bounds2.get(2).intValue() && bounds.get(3).intValue() <= bounds2.get(3).intValue();
    }

    private final int height(UiElement e) {
        if (e.getBounds().size() != 4) {
            return 0;
        }
        return e.getBounds().get(3).intValue() - e.getBounds().get(1).intValue();
    }

    private final int width(UiElement e) {
        if (e.getBounds().size() != 4) {
            return 0;
        }
        return e.getBounds().get(2).intValue() - e.getBounds().get(0).intValue();
    }

    private final long area(UiElement e) {
        if (e.getBounds().size() != 4) {
            return Long.MAX_VALUE;
        }
        return ((long) (e.getBounds().get(2).intValue() - e.getBounds().get(0).intValue())) * ((long) (e.getBounds().get(3).intValue() - e.getBounds().get(1).intValue()));
    }

    private final String str(JsonObject o, String k) {
        Object obj = o.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    private static final Double num$d(JsonElement e) {
        String contentOrNull;
        JsonPrimitive jsonPrimitive = e instanceof JsonPrimitive ? (JsonPrimitive) e : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return null;
        }
        return StringsKt.toDoubleOrNull(contentOrNull);
    }

    private final Integer num(JsonObject o, String k) {
        JsonElement v = (JsonElement) o.get((Object) k);
        if ((v instanceof JsonArray) && ((JsonArray) v).size() == 2) {
            Double a = num$d(((JsonArray) v).get(0));
            Double b = num$d(((JsonArray) v).get(1));
            if (a != null && b != null) {
                return Integer.valueOf(MathKt.roundToInt((a.doubleValue() + b.doubleValue()) / ((double) 2)));
            }
        }
        Double a2 = num$d(v);
        if (a2 != null) {
            return Integer.valueOf(MathKt.roundToInt(a2.doubleValue()));
        }
        return null;
    }

    private final boolean bool(JsonObject o, String k) {
        String contentOrNull;
        String string;
        Object obj = o.get((Object) k);
        String lowerCase = null;
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && (string = StringsKt.trim((CharSequence) contentOrNull).toString()) != null) {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return Intrinsics.areEqual(lowerCase, "true");
    }
}
