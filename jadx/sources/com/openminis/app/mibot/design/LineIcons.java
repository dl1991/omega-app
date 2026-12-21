package com.openminis.app.mibot.design;

import androidx.core.text.util.LocalePreferences;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.verify.Verifier;
import com.openminis.app.mibot.groups.GroupMessage;
import com.openminis.app.mibot.module.ModuleCapability;
import com.openminis.app.network.TailscaleLoginFlow;
import com.openminis.app.ui.navigation.Routes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;

/* JADX INFO: compiled from: MibotIcons.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0003\bü\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001d\u0010\u0007R\u001b\u0010\u001f\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u001b\u0010\"\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u0007R\u001b\u0010%\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u001b\u0010(\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b)\u0010\u0007R\u001b\u0010+\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b,\u0010\u0007R\u001b\u0010.\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\t\u001a\u0004\b/\u0010\u0007R\u001b\u00101\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b2\u0010\u0007R\u001b\u00104\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\t\u001a\u0004\b5\u0010\u0007R\u001b\u00107\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\t\u001a\u0004\b8\u0010\u0007R\u001b\u0010:\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\t\u001a\u0004\b;\u0010\u0007R\u001b\u0010=\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\t\u001a\u0004\b>\u0010\u0007R\u001b\u0010@\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\t\u001a\u0004\bA\u0010\u0007R\u001b\u0010C\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\t\u001a\u0004\bD\u0010\u0007R\u001b\u0010F\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\t\u001a\u0004\bG\u0010\u0007R\u001b\u0010I\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010\t\u001a\u0004\bJ\u0010\u0007R\u001b\u0010L\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010\t\u001a\u0004\bM\u0010\u0007R\u001b\u0010O\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010\t\u001a\u0004\bP\u0010\u0007R\u001b\u0010R\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010\t\u001a\u0004\bS\u0010\u0007R\u001b\u0010U\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010\t\u001a\u0004\bV\u0010\u0007R\u001b\u0010X\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010\t\u001a\u0004\bY\u0010\u0007R\u001b\u0010[\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b]\u0010\t\u001a\u0004\b\\\u0010\u0007R\u001b\u0010^\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b`\u0010\t\u001a\u0004\b_\u0010\u0007R\u001b\u0010a\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bc\u0010\t\u001a\u0004\bb\u0010\u0007R\u001b\u0010d\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bf\u0010\t\u001a\u0004\be\u0010\u0007R\u001b\u0010g\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bi\u0010\t\u001a\u0004\bh\u0010\u0007R\u001b\u0010j\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bl\u0010\t\u001a\u0004\bk\u0010\u0007R\u001b\u0010m\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bo\u0010\t\u001a\u0004\bn\u0010\u0007R\u001b\u0010p\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\br\u0010\t\u001a\u0004\bq\u0010\u0007R\u001b\u0010s\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bu\u0010\t\u001a\u0004\bt\u0010\u0007R\u001b\u0010v\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bx\u0010\t\u001a\u0004\bw\u0010\u0007R\u001b\u0010y\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b{\u0010\t\u001a\u0004\bz\u0010\u0007R\u001b\u0010|\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b~\u0010\t\u001a\u0004\b}\u0010\u0007R\u001d\u0010\u007f\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\t\u001a\u0005\b\u0080\u0001\u0010\u0007R\u001e\u0010\u0082\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\t\u001a\u0005\b\u0083\u0001\u0010\u0007R\u001e\u0010\u0085\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\t\u001a\u0005\b\u0086\u0001\u0010\u0007R\u001e\u0010\u0088\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010\t\u001a\u0005\b\u0089\u0001\u0010\u0007R\u001e\u0010\u008b\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010\t\u001a\u0005\b\u008c\u0001\u0010\u0007R\u001e\u0010\u008e\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010\t\u001a\u0005\b\u008f\u0001\u0010\u0007R\u001e\u0010\u0091\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010\t\u001a\u0005\b\u0092\u0001\u0010\u0007R\u001e\u0010\u0094\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010\t\u001a\u0005\b\u0095\u0001\u0010\u0007R\u001e\u0010\u0097\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010\t\u001a\u0005\b\u0098\u0001\u0010\u0007R\u001e\u0010\u009a\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010\t\u001a\u0005\b\u009b\u0001\u0010\u0007R\u001e\u0010\u009d\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010\t\u001a\u0005\b\u009e\u0001\u0010\u0007R\u001e\u0010 \u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¢\u0001\u0010\t\u001a\u0005\b¡\u0001\u0010\u0007R\u001e\u0010£\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¥\u0001\u0010\t\u001a\u0005\b¤\u0001\u0010\u0007R\u001e\u0010¦\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¨\u0001\u0010\t\u001a\u0005\b§\u0001\u0010\u0007R\u001e\u0010©\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b«\u0001\u0010\t\u001a\u0005\bª\u0001\u0010\u0007R\u001e\u0010¬\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b®\u0001\u0010\t\u001a\u0005\b\u00ad\u0001\u0010\u0007R\u001e\u0010¯\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b±\u0001\u0010\t\u001a\u0005\b°\u0001\u0010\u0007R\u001e\u0010²\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b´\u0001\u0010\t\u001a\u0005\b³\u0001\u0010\u0007R\u001e\u0010µ\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b·\u0001\u0010\t\u001a\u0005\b¶\u0001\u0010\u0007R\u001e\u0010¸\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bº\u0001\u0010\t\u001a\u0005\b¹\u0001\u0010\u0007R\u001e\u0010»\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b½\u0001\u0010\t\u001a\u0005\b¼\u0001\u0010\u0007R\u001e\u0010¾\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÀ\u0001\u0010\t\u001a\u0005\b¿\u0001\u0010\u0007R\u001e\u0010Á\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÃ\u0001\u0010\t\u001a\u0005\bÂ\u0001\u0010\u0007R\u001e\u0010Ä\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÆ\u0001\u0010\t\u001a\u0005\bÅ\u0001\u0010\u0007R\u001e\u0010Ç\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÉ\u0001\u0010\t\u001a\u0005\bÈ\u0001\u0010\u0007R\u001e\u0010Ê\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÌ\u0001\u0010\t\u001a\u0005\bË\u0001\u0010\u0007R\u001e\u0010Í\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÏ\u0001\u0010\t\u001a\u0005\bÎ\u0001\u0010\u0007R\u001e\u0010Ð\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÒ\u0001\u0010\t\u001a\u0005\bÑ\u0001\u0010\u0007R\u001e\u0010Ó\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÕ\u0001\u0010\t\u001a\u0005\bÔ\u0001\u0010\u0007R\u001e\u0010Ö\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bØ\u0001\u0010\t\u001a\u0005\b×\u0001\u0010\u0007R\u001e\u0010Ù\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÛ\u0001\u0010\t\u001a\u0005\bÚ\u0001\u0010\u0007R\u001e\u0010Ü\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÞ\u0001\u0010\t\u001a\u0005\bÝ\u0001\u0010\u0007R\u001e\u0010ß\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bá\u0001\u0010\t\u001a\u0005\bà\u0001\u0010\u0007R\u001e\u0010â\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bä\u0001\u0010\t\u001a\u0005\bã\u0001\u0010\u0007R\u001e\u0010å\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bç\u0001\u0010\t\u001a\u0005\bæ\u0001\u0010\u0007R\u001e\u0010è\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bê\u0001\u0010\t\u001a\u0005\bé\u0001\u0010\u0007R\u001e\u0010ë\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bí\u0001\u0010\t\u001a\u0005\bì\u0001\u0010\u0007R\u001e\u0010î\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bð\u0001\u0010\t\u001a\u0005\bï\u0001\u0010\u0007R\u001e\u0010ñ\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bó\u0001\u0010\t\u001a\u0005\bò\u0001\u0010\u0007R\u001e\u0010ô\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bö\u0001\u0010\t\u001a\u0005\bõ\u0001\u0010\u0007R\u001e\u0010÷\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bù\u0001\u0010\t\u001a\u0005\bø\u0001\u0010\u0007R\u001e\u0010ú\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bü\u0001\u0010\t\u001a\u0005\bû\u0001\u0010\u0007R\u001e\u0010ý\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÿ\u0001\u0010\t\u001a\u0005\bþ\u0001\u0010\u0007R\u001e\u0010\u0080\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0082\u0002\u0010\t\u001a\u0005\b\u0081\u0002\u0010\u0007R\u001e\u0010\u0083\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0085\u0002\u0010\t\u001a\u0005\b\u0084\u0002\u0010\u0007R\u001e\u0010\u0086\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0088\u0002\u0010\t\u001a\u0005\b\u0087\u0002\u0010\u0007R\u001e\u0010\u0089\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008b\u0002\u0010\t\u001a\u0005\b\u008a\u0002\u0010\u0007R\u001e\u0010\u008c\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008e\u0002\u0010\t\u001a\u0005\b\u008d\u0002\u0010\u0007R\u001e\u0010\u008f\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0091\u0002\u0010\t\u001a\u0005\b\u0090\u0002\u0010\u0007R\u001e\u0010\u0092\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0094\u0002\u0010\t\u001a\u0005\b\u0093\u0002\u0010\u0007R\u001e\u0010\u0095\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0097\u0002\u0010\t\u001a\u0005\b\u0096\u0002\u0010\u0007R\u001e\u0010\u0098\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009a\u0002\u0010\t\u001a\u0005\b\u0099\u0002\u0010\u0007R\u001e\u0010\u009b\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009d\u0002\u0010\t\u001a\u0005\b\u009c\u0002\u0010\u0007R\u001e\u0010\u009e\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b \u0002\u0010\t\u001a\u0005\b\u009f\u0002\u0010\u0007R\u001e\u0010¡\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b£\u0002\u0010\t\u001a\u0005\b¢\u0002\u0010\u0007R\u001e\u0010¤\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¦\u0002\u0010\t\u001a\u0005\b¥\u0002\u0010\u0007R\u001e\u0010§\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b©\u0002\u0010\t\u001a\u0005\b¨\u0002\u0010\u0007R\u001e\u0010ª\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¬\u0002\u0010\t\u001a\u0005\b«\u0002\u0010\u0007R\u001e\u0010\u00ad\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¯\u0002\u0010\t\u001a\u0005\b®\u0002\u0010\u0007R\u001e\u0010°\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b²\u0002\u0010\t\u001a\u0005\b±\u0002\u0010\u0007R\u001e\u0010³\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bµ\u0002\u0010\t\u001a\u0005\b´\u0002\u0010\u0007R\u001e\u0010¶\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¸\u0002\u0010\t\u001a\u0005\b·\u0002\u0010\u0007R\u001e\u0010¹\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b»\u0002\u0010\t\u001a\u0005\bº\u0002\u0010\u0007R\u001e\u0010¼\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¾\u0002\u0010\t\u001a\u0005\b½\u0002\u0010\u0007R\u001e\u0010¿\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÁ\u0002\u0010\t\u001a\u0005\bÀ\u0002\u0010\u0007R\u001e\u0010Â\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÄ\u0002\u0010\t\u001a\u0005\bÃ\u0002\u0010\u0007R\u001e\u0010Å\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÇ\u0002\u0010\t\u001a\u0005\bÆ\u0002\u0010\u0007R\u001e\u0010È\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÊ\u0002\u0010\t\u001a\u0005\bÉ\u0002\u0010\u0007R\u001e\u0010Ë\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÍ\u0002\u0010\t\u001a\u0005\bÌ\u0002\u0010\u0007R\u001e\u0010Î\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÐ\u0002\u0010\t\u001a\u0005\bÏ\u0002\u0010\u0007R\u001e\u0010Ñ\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÓ\u0002\u0010\t\u001a\u0005\bÒ\u0002\u0010\u0007R\u001e\u0010Ô\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÖ\u0002\u0010\t\u001a\u0005\bÕ\u0002\u0010\u0007R\u001e\u0010×\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÙ\u0002\u0010\t\u001a\u0005\bØ\u0002\u0010\u0007R\u001e\u0010Ú\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÜ\u0002\u0010\t\u001a\u0005\bÛ\u0002\u0010\u0007R\u001e\u0010Ý\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bß\u0002\u0010\t\u001a\u0005\bÞ\u0002\u0010\u0007R\u001e\u0010à\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bâ\u0002\u0010\t\u001a\u0005\bá\u0002\u0010\u0007R\u001e\u0010ã\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bå\u0002\u0010\t\u001a\u0005\bä\u0002\u0010\u0007R\u001e\u0010æ\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bè\u0002\u0010\t\u001a\u0005\bç\u0002\u0010\u0007R\u001e\u0010é\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bë\u0002\u0010\t\u001a\u0005\bê\u0002\u0010\u0007R\u001e\u0010ì\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bî\u0002\u0010\t\u001a\u0005\bí\u0002\u0010\u0007R\u001e\u0010ï\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bñ\u0002\u0010\t\u001a\u0005\bð\u0002\u0010\u0007R\u001e\u0010ò\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bô\u0002\u0010\t\u001a\u0005\bó\u0002\u0010\u0007R\u001e\u0010õ\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b÷\u0002\u0010\t\u001a\u0005\bö\u0002\u0010\u0007R\u001e\u0010ø\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bú\u0002\u0010\t\u001a\u0005\bù\u0002\u0010\u0007R\u001e\u0010û\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bý\u0002\u0010\t\u001a\u0005\bü\u0002\u0010\u0007R\u001e\u0010þ\u0002\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0080\u0003\u0010\t\u001a\u0005\bÿ\u0002\u0010\u0007¨\u0006\u0081\u0003"}, d2 = {"Lcom/openminis/app/mibot/design/LineIcons;", "", "<init>", "()V", "MessageCircle", "Lcom/openminis/app/mibot/design/LineGlyph;", "getMessageCircle", "()Lcom/openminis/app/mibot/design/LineGlyph;", "MessageCircle$delegate", "Lkotlin/Lazy;", "MessagesSquare", "getMessagesSquare", "MessagesSquare$delegate", "Newspaper", "getNewspaper", "Newspaper$delegate", "Lightbulb", "getLightbulb", "Lightbulb$delegate", "Bot", "getBot", "Bot$delegate", "Settings", "getSettings", "Settings$delegate", "Palette", "getPalette", "Palette$delegate", "Image", "getImage", "Image$delegate", "Sun", "getSun", "Sun$delegate", "Moon", "getMoon", "Moon$delegate", "SunMoon", "getSunMoon", "SunMoon$delegate", "Zap", "getZap", "Zap$delegate", "History", "getHistory", "History$delegate", "House", "getHouse", "House$delegate", "CornerDownLeft", "getCornerDownLeft", "CornerDownLeft$delegate", "Keyboard", "getKeyboard", "Keyboard$delegate", "Type", "getType", "Type$delegate", "Globe", "getGlobe", "Globe$delegate", TailscaleLoginFlow.TAG, "getNetwork", "Network$delegate", HttpHeaders.SERVER, "getServer", "Server$delegate", "Database", "getDatabase", "Database$delegate", "Folder", "getFolder", "Folder$delegate", "FolderOpen", "getFolderOpen", "FolderOpen$delegate", "FolderArchive", "getFolderArchive", "FolderArchive$delegate", "FolderPlus", "getFolderPlus", "FolderPlus$delegate", "FileText", "getFileText", "FileText$delegate", "Cloud", "getCloud", "Cloud$delegate", "CloudUpload", "getCloudUpload", "CloudUpload$delegate", "CloudDownload", "getCloudDownload", "CloudDownload$delegate", "Archive", "getArchive", "Archive$delegate", "Terminal", "getTerminal", "Terminal$delegate", "Brain", "getBrain", "Brain$delegate", "Puzzle", "getPuzzle", "Puzzle$delegate", "Info", "getInfo", "Info$delegate", "CircleAlert", "getCircleAlert", "CircleAlert$delegate", "TriangleAlert", "getTriangleAlert", "TriangleAlert$delegate", "CircleCheck", "getCircleCheck", "CircleCheck$delegate", "Check", "getCheck", "Check$delegate", "Layers", "getLayers", "Layers$delegate", "Waypoints", "getWaypoints", "Waypoints$delegate", "KeyRound", "getKeyRound", "KeyRound$delegate", "Lock", "getLock", "Lock$delegate", "LockOpen", "getLockOpen", "LockOpen$delegate", "Shield", "getShield", "Shield$delegate", "ShieldCheck", "getShieldCheck", "ShieldCheck$delegate", "Bug", "getBug", "Bug$delegate", "Accessibility", "getAccessibility", "Accessibility$delegate", "SlidersHorizontal", "getSlidersHorizontal", "SlidersHorizontal$delegate", "RefreshCw", "getRefreshCw", "RefreshCw$delegate", "Smartphone", "getSmartphone", "Smartphone$delegate", "ChartColumn", "getChartColumn", "ChartColumn$delegate", "Bell", "getBell", "Bell$delegate", "Activity", "getActivity", "Activity$delegate", "Package", "getPackage", "Package$delegate", "AudioLines", "getAudioLines", "AudioLines$delegate", "Mic", "getMic", "Mic$delegate", "Smile", "getSmile", "Smile$delegate", "Mail", "getMail", "Mail$delegate", "Copy", "getCopy", "Copy$delegate", "Cable", "getCable", "Cable$delegate", "Wrench", "getWrench", "Wrench$delegate", "BatteryCharging", "getBatteryCharging", "BatteryCharging$delegate", "Users", "getUsers", "Users$delegate", "User", "getUser", "User$delegate", "Wifi", "getWifi", "Wifi$delegate", "Timer", "getTimer", "Timer$delegate", "Clock", "getClock", "Clock$delegate", "Router", "getRouter", "Router$delegate", "Search", "getSearch", "Search$delegate", "FlaskConical", "getFlaskConical", "FlaskConical$delegate", "PictureInPicture2", "getPictureInPicture2", "PictureInPicture2$delegate", HttpHeaders.LINK, "getLink", "Link$delegate", AttributeLayout.ATTRIBUTE_CODE, "getCode", "Code$delegate", "Hand", "getHand", "Hand$delegate", "MessageSquareWarning", "getMessageSquareWarning", "MessageSquareWarning$delegate", "Heart", "getHeart", "Heart$delegate", "Pencil", "getPencil", "Pencil$delegate", "Download", "getDownload", "Download$delegate", "Trash2", "getTrash2", "Trash2$delegate", "LayoutDashboard", "getLayoutDashboard", "LayoutDashboard$delegate", "Ban", "getBan", "Ban$delegate", "Sparkles", "getSparkles", "Sparkles$delegate", "Box", "getBox", "Box$delegate", "Share2", "getShare2", "Share2$delegate", "ExternalLink", "getExternalLink", "ExternalLink$delegate", "LayoutGrid", "getLayoutGrid", "LayoutGrid$delegate", "Cpu", "getCpu", "Cpu$delegate", "Gem", "getGem", "Gem$delegate", "Route", "getRoute", "Route$delegate", "Stethoscope", "getStethoscope", "Stethoscope$delegate", "CircleStop", "getCircleStop", "CircleStop$delegate", "ArrowUpDown", "getArrowUpDown", "ArrowUpDown$delegate", "Volume2", "getVolume2", "Volume2$delegate", "Send", "getSend", "Send$delegate", "Video", "getVideo", "Video$delegate", "Printer", "getPrinter", "Printer$delegate", "Pointer", "getPointer", "Pointer$delegate", "Eye", "getEye", "Eye$delegate", "EyeOff", "getEyeOff", "EyeOff$delegate", "Plus", "getPlus", "Plus$delegate", "ArrowLeft", "getArrowLeft", "ArrowLeft$delegate", "ChevronRight", "getChevronRight", "ChevronRight$delegate", "ChevronDown", "getChevronDown", "ChevronDown$delegate", "EllipsisVertical", "getEllipsisVertical", "EllipsisVertical$delegate", "X", "getX", "X$delegate", "Menu", "getMenu", "Menu$delegate", "Monitor", "getMonitor", "Monitor$delegate", "Laptop", "getLaptop", "Laptop$delegate", "ArrowLeftRight", "getArrowLeftRight", "ArrowLeftRight$delegate", "HardDrive", "getHardDrive", "HardDrive$delegate", "ScanSearch", "getScanSearch", "ScanSearch$delegate", "UserRoundCheck", "getUserRoundCheck", "UserRoundCheck$delegate", "LoaderCircle", "getLoaderCircle", "LoaderCircle$delegate", "WandSparkles", "getWandSparkles", "WandSparkles$delegate", "Plug", "getPlug", "Plug$delegate", "QrCode", "getQrCode", "QrCode$delegate", "RotateCcw", "getRotateCcw", "RotateCcw$delegate", "CirclePlay", "getCirclePlay", "CirclePlay$delegate", "Power", "getPower", "Power$delegate", "Gift", "getGift", "Gift$delegate", "Key", "getKey", "Key$delegate", "MonitorSmartphone", "getMonitorSmartphone", "MonitorSmartphone$delegate", "SquareTerminal", "getSquareTerminal", "SquareTerminal$delegate", "Radar", "getRadar", "Radar$delegate", "Fingerprint", "getFingerprint", "Fingerprint$delegate", "CalendarCheck", "getCalendarCheck", "CalendarCheck$delegate", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LineIcons {
    public static final LineIcons INSTANCE = new LineIcons();

    /* JADX INFO: renamed from: MessageCircle$delegate, reason: from kotlin metadata */
    private static final Lazy MessageCircle = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.MessageCircle_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: MessagesSquare$delegate, reason: from kotlin metadata */
    private static final Lazy MessagesSquare = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda56
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.MessagesSquare_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: Newspaper$delegate, reason: from kotlin metadata */
    private static final Lazy Newspaper = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda68
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Newspaper_delegate$lambda$2();
        }
    });

    /* JADX INFO: renamed from: Lightbulb$delegate, reason: from kotlin metadata */
    private static final Lazy Lightbulb = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda80
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Lightbulb_delegate$lambda$3();
        }
    });

    /* JADX INFO: renamed from: Bot$delegate, reason: from kotlin metadata */
    private static final Lazy Bot = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda93
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Bot_delegate$lambda$4();
        }
    });

    /* JADX INFO: renamed from: Settings$delegate, reason: from kotlin metadata */
    private static final Lazy Settings = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda105
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Settings_delegate$lambda$5();
        }
    });

    /* JADX INFO: renamed from: Palette$delegate, reason: from kotlin metadata */
    private static final Lazy Palette = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda117
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Palette_delegate$lambda$6();
        }
    });

    /* JADX INFO: renamed from: Image$delegate, reason: from kotlin metadata */
    private static final Lazy Image = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Image_delegate$lambda$7();
        }
    });

    /* JADX INFO: renamed from: Sun$delegate, reason: from kotlin metadata */
    private static final Lazy Sun = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda16
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Sun_delegate$lambda$8();
        }
    });

    /* JADX INFO: renamed from: Moon$delegate, reason: from kotlin metadata */
    private static final Lazy Moon = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda28
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Moon_delegate$lambda$9();
        }
    });

    /* JADX INFO: renamed from: SunMoon$delegate, reason: from kotlin metadata */
    private static final Lazy SunMoon = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda22
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.SunMoon_delegate$lambda$10();
        }
    });

    /* JADX INFO: renamed from: Zap$delegate, reason: from kotlin metadata */
    private static final Lazy Zap = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda40
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Zap_delegate$lambda$11();
        }
    });

    /* JADX INFO: renamed from: History$delegate, reason: from kotlin metadata */
    private static final Lazy History = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda47
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.History_delegate$lambda$12();
        }
    });

    /* JADX INFO: renamed from: House$delegate, reason: from kotlin metadata */
    private static final Lazy House = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda49
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.House_delegate$lambda$13();
        }
    });

    /* JADX INFO: renamed from: CornerDownLeft$delegate, reason: from kotlin metadata */
    private static final Lazy CornerDownLeft = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda50
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.CornerDownLeft_delegate$lambda$14();
        }
    });

    /* JADX INFO: renamed from: Keyboard$delegate, reason: from kotlin metadata */
    private static final Lazy Keyboard = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda51
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Keyboard_delegate$lambda$15();
        }
    });

    /* JADX INFO: renamed from: Type$delegate, reason: from kotlin metadata */
    private static final Lazy Type = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda52
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Type_delegate$lambda$16();
        }
    });

    /* JADX INFO: renamed from: Globe$delegate, reason: from kotlin metadata */
    private static final Lazy Globe = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda53
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Globe_delegate$lambda$17();
        }
    });

    /* JADX INFO: renamed from: Network$delegate, reason: from kotlin metadata */
    private static final Lazy Network = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda54
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Network_delegate$lambda$18();
        }
    });

    /* JADX INFO: renamed from: Server$delegate, reason: from kotlin metadata */
    private static final Lazy Server = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda55
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Server_delegate$lambda$19();
        }
    });

    /* JADX INFO: renamed from: Database$delegate, reason: from kotlin metadata */
    private static final Lazy Database = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda57
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Database_delegate$lambda$20();
        }
    });

    /* JADX INFO: renamed from: Folder$delegate, reason: from kotlin metadata */
    private static final Lazy Folder = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda58
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Folder_delegate$lambda$21();
        }
    });

    /* JADX INFO: renamed from: FolderOpen$delegate, reason: from kotlin metadata */
    private static final Lazy FolderOpen = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda60
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.FolderOpen_delegate$lambda$22();
        }
    });

    /* JADX INFO: renamed from: FolderArchive$delegate, reason: from kotlin metadata */
    private static final Lazy FolderArchive = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda61
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.FolderArchive_delegate$lambda$23();
        }
    });

    /* JADX INFO: renamed from: FolderPlus$delegate, reason: from kotlin metadata */
    private static final Lazy FolderPlus = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda62
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.FolderPlus_delegate$lambda$24();
        }
    });

    /* JADX INFO: renamed from: FileText$delegate, reason: from kotlin metadata */
    private static final Lazy FileText = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda63
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.FileText_delegate$lambda$25();
        }
    });

    /* JADX INFO: renamed from: Cloud$delegate, reason: from kotlin metadata */
    private static final Lazy Cloud = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda64
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Cloud_delegate$lambda$26();
        }
    });

    /* JADX INFO: renamed from: CloudUpload$delegate, reason: from kotlin metadata */
    private static final Lazy CloudUpload = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda65
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.CloudUpload_delegate$lambda$27();
        }
    });

    /* JADX INFO: renamed from: CloudDownload$delegate, reason: from kotlin metadata */
    private static final Lazy CloudDownload = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda66
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.CloudDownload_delegate$lambda$28();
        }
    });

    /* JADX INFO: renamed from: Archive$delegate, reason: from kotlin metadata */
    private static final Lazy Archive = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda67
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Archive_delegate$lambda$29();
        }
    });

    /* JADX INFO: renamed from: Terminal$delegate, reason: from kotlin metadata */
    private static final Lazy Terminal = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda69
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Terminal_delegate$lambda$30();
        }
    });

    /* JADX INFO: renamed from: Brain$delegate, reason: from kotlin metadata */
    private static final Lazy Brain = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda71
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Brain_delegate$lambda$31();
        }
    });

    /* JADX INFO: renamed from: Puzzle$delegate, reason: from kotlin metadata */
    private static final Lazy Puzzle = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda72
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Puzzle_delegate$lambda$32();
        }
    });

    /* JADX INFO: renamed from: Info$delegate, reason: from kotlin metadata */
    private static final Lazy Info = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda73
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Info_delegate$lambda$33();
        }
    });

    /* JADX INFO: renamed from: CircleAlert$delegate, reason: from kotlin metadata */
    private static final Lazy CircleAlert = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda74
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.CircleAlert_delegate$lambda$34();
        }
    });

    /* JADX INFO: renamed from: TriangleAlert$delegate, reason: from kotlin metadata */
    private static final Lazy TriangleAlert = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda75
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.TriangleAlert_delegate$lambda$35();
        }
    });

    /* JADX INFO: renamed from: CircleCheck$delegate, reason: from kotlin metadata */
    private static final Lazy CircleCheck = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda76
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.CircleCheck_delegate$lambda$36();
        }
    });

    /* JADX INFO: renamed from: Check$delegate, reason: from kotlin metadata */
    private static final Lazy Check = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda77
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Check_delegate$lambda$37();
        }
    });

    /* JADX INFO: renamed from: Layers$delegate, reason: from kotlin metadata */
    private static final Lazy Layers = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda78
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Layers_delegate$lambda$38();
        }
    });

    /* JADX INFO: renamed from: Waypoints$delegate, reason: from kotlin metadata */
    private static final Lazy Waypoints = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda79
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Waypoints_delegate$lambda$39();
        }
    });

    /* JADX INFO: renamed from: KeyRound$delegate, reason: from kotlin metadata */
    private static final Lazy KeyRound = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda82
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.KeyRound_delegate$lambda$40();
        }
    });

    /* JADX INFO: renamed from: Lock$delegate, reason: from kotlin metadata */
    private static final Lazy Lock = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda83
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Lock_delegate$lambda$41();
        }
    });

    /* JADX INFO: renamed from: LockOpen$delegate, reason: from kotlin metadata */
    private static final Lazy LockOpen = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda84
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.LockOpen_delegate$lambda$42();
        }
    });

    /* JADX INFO: renamed from: Shield$delegate, reason: from kotlin metadata */
    private static final Lazy Shield = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda85
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Shield_delegate$lambda$43();
        }
    });

    /* JADX INFO: renamed from: ShieldCheck$delegate, reason: from kotlin metadata */
    private static final Lazy ShieldCheck = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda86
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.ShieldCheck_delegate$lambda$44();
        }
    });

    /* JADX INFO: renamed from: Bug$delegate, reason: from kotlin metadata */
    private static final Lazy Bug = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda87
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Bug_delegate$lambda$45();
        }
    });

    /* JADX INFO: renamed from: Accessibility$delegate, reason: from kotlin metadata */
    private static final Lazy Accessibility = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda88
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Accessibility_delegate$lambda$46();
        }
    });

    /* JADX INFO: renamed from: SlidersHorizontal$delegate, reason: from kotlin metadata */
    private static final Lazy SlidersHorizontal = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda89
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.SlidersHorizontal_delegate$lambda$47();
        }
    });

    /* JADX INFO: renamed from: RefreshCw$delegate, reason: from kotlin metadata */
    private static final Lazy RefreshCw = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda90
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.RefreshCw_delegate$lambda$48();
        }
    });

    /* JADX INFO: renamed from: Smartphone$delegate, reason: from kotlin metadata */
    private static final Lazy Smartphone = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda91
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Smartphone_delegate$lambda$49();
        }
    });

    /* JADX INFO: renamed from: ChartColumn$delegate, reason: from kotlin metadata */
    private static final Lazy ChartColumn = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda94
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.ChartColumn_delegate$lambda$50();
        }
    });

    /* JADX INFO: renamed from: Bell$delegate, reason: from kotlin metadata */
    private static final Lazy Bell = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda95
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Bell_delegate$lambda$51();
        }
    });

    /* JADX INFO: renamed from: Activity$delegate, reason: from kotlin metadata */
    private static final Lazy Activity = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda96
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Activity_delegate$lambda$52();
        }
    });

    /* JADX INFO: renamed from: Package$delegate, reason: from kotlin metadata */
    private static final Lazy Package = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda97
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Package_delegate$lambda$53();
        }
    });

    /* JADX INFO: renamed from: AudioLines$delegate, reason: from kotlin metadata */
    private static final Lazy AudioLines = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda98
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.AudioLines_delegate$lambda$54();
        }
    });

    /* JADX INFO: renamed from: Mic$delegate, reason: from kotlin metadata */
    private static final Lazy Mic = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda99
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Mic_delegate$lambda$55();
        }
    });

    /* JADX INFO: renamed from: Smile$delegate, reason: from kotlin metadata */
    private static final Lazy Smile = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda100
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Smile_delegate$lambda$56();
        }
    });

    /* JADX INFO: renamed from: Mail$delegate, reason: from kotlin metadata */
    private static final Lazy Mail = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda101
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Mail_delegate$lambda$57();
        }
    });

    /* JADX INFO: renamed from: Copy$delegate, reason: from kotlin metadata */
    private static final Lazy Copy = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda102
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Copy_delegate$lambda$58();
        }
    });

    /* JADX INFO: renamed from: Cable$delegate, reason: from kotlin metadata */
    private static final Lazy Cable = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda104
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Cable_delegate$lambda$59();
        }
    });

    /* JADX INFO: renamed from: Wrench$delegate, reason: from kotlin metadata */
    private static final Lazy Wrench = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda106
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Wrench_delegate$lambda$60();
        }
    });

    /* JADX INFO: renamed from: BatteryCharging$delegate, reason: from kotlin metadata */
    private static final Lazy BatteryCharging = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda107
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.BatteryCharging_delegate$lambda$61();
        }
    });

    /* JADX INFO: renamed from: Users$delegate, reason: from kotlin metadata */
    private static final Lazy Users = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda108
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Users_delegate$lambda$62();
        }
    });

    /* JADX INFO: renamed from: User$delegate, reason: from kotlin metadata */
    private static final Lazy User = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda109
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.User_delegate$lambda$63();
        }
    });

    /* JADX INFO: renamed from: Wifi$delegate, reason: from kotlin metadata */
    private static final Lazy Wifi = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda110
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Wifi_delegate$lambda$64();
        }
    });

    /* JADX INFO: renamed from: Timer$delegate, reason: from kotlin metadata */
    private static final Lazy Timer = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda111
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Timer_delegate$lambda$65();
        }
    });

    /* JADX INFO: renamed from: Clock$delegate, reason: from kotlin metadata */
    private static final Lazy Clock = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda112
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Clock_delegate$lambda$66();
        }
    });

    /* JADX INFO: renamed from: Router$delegate, reason: from kotlin metadata */
    private static final Lazy Router = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda113
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Router_delegate$lambda$67();
        }
    });

    /* JADX INFO: renamed from: Search$delegate, reason: from kotlin metadata */
    private static final Lazy Search = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda115
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Search_delegate$lambda$68();
        }
    });

    /* JADX INFO: renamed from: FlaskConical$delegate, reason: from kotlin metadata */
    private static final Lazy FlaskConical = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda116
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.FlaskConical_delegate$lambda$69();
        }
    });

    /* JADX INFO: renamed from: PictureInPicture2$delegate, reason: from kotlin metadata */
    private static final Lazy PictureInPicture2 = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda118
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.PictureInPicture2_delegate$lambda$70();
        }
    });

    /* JADX INFO: renamed from: Link$delegate, reason: from kotlin metadata */
    private static final Lazy Link = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda119
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Link_delegate$lambda$71();
        }
    });

    /* JADX INFO: renamed from: Code$delegate, reason: from kotlin metadata */
    private static final Lazy Code = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda120
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Code_delegate$lambda$72();
        }
    });

    /* JADX INFO: renamed from: Hand$delegate, reason: from kotlin metadata */
    private static final Lazy Hand = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda121
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Hand_delegate$lambda$73();
        }
    });

    /* JADX INFO: renamed from: MessageSquareWarning$delegate, reason: from kotlin metadata */
    private static final Lazy MessageSquareWarning = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda122
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.MessageSquareWarning_delegate$lambda$74();
        }
    });

    /* JADX INFO: renamed from: Heart$delegate, reason: from kotlin metadata */
    private static final Lazy Heart = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda123
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Heart_delegate$lambda$75();
        }
    });

    /* JADX INFO: renamed from: Pencil$delegate, reason: from kotlin metadata */
    private static final Lazy Pencil = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda124
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Pencil_delegate$lambda$76();
        }
    });

    /* JADX INFO: renamed from: Download$delegate, reason: from kotlin metadata */
    private static final Lazy Download = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Download_delegate$lambda$77();
        }
    });

    /* JADX INFO: renamed from: Trash2$delegate, reason: from kotlin metadata */
    private static final Lazy Trash2 = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Trash2_delegate$lambda$78();
        }
    });

    /* JADX INFO: renamed from: LayoutDashboard$delegate, reason: from kotlin metadata */
    private static final Lazy LayoutDashboard = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.LayoutDashboard_delegate$lambda$79();
        }
    });

    /* JADX INFO: renamed from: Ban$delegate, reason: from kotlin metadata */
    private static final Lazy Ban = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Ban_delegate$lambda$80();
        }
    });

    /* JADX INFO: renamed from: Sparkles$delegate, reason: from kotlin metadata */
    private static final Lazy Sparkles = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Sparkles_delegate$lambda$81();
        }
    });

    /* JADX INFO: renamed from: Box$delegate, reason: from kotlin metadata */
    private static final Lazy Box = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Box_delegate$lambda$82();
        }
    });

    /* JADX INFO: renamed from: Share2$delegate, reason: from kotlin metadata */
    private static final Lazy Share2 = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Share2_delegate$lambda$83();
        }
    });

    /* JADX INFO: renamed from: ExternalLink$delegate, reason: from kotlin metadata */
    private static final Lazy ExternalLink = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.ExternalLink_delegate$lambda$84();
        }
    });

    /* JADX INFO: renamed from: LayoutGrid$delegate, reason: from kotlin metadata */
    private static final Lazy LayoutGrid = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.LayoutGrid_delegate$lambda$85();
        }
    });

    /* JADX INFO: renamed from: Cpu$delegate, reason: from kotlin metadata */
    private static final Lazy Cpu = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Cpu_delegate$lambda$86();
        }
    });

    /* JADX INFO: renamed from: Gem$delegate, reason: from kotlin metadata */
    private static final Lazy Gem = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Gem_delegate$lambda$87();
        }
    });

    /* JADX INFO: renamed from: Route$delegate, reason: from kotlin metadata */
    private static final Lazy Route = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda14
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Route_delegate$lambda$88();
        }
    });

    /* JADX INFO: renamed from: Stethoscope$delegate, reason: from kotlin metadata */
    private static final Lazy Stethoscope = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda15
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Stethoscope_delegate$lambda$89();
        }
    });

    /* JADX INFO: renamed from: CircleStop$delegate, reason: from kotlin metadata */
    private static final Lazy CircleStop = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda17
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.CircleStop_delegate$lambda$90();
        }
    });

    /* JADX INFO: renamed from: ArrowUpDown$delegate, reason: from kotlin metadata */
    private static final Lazy ArrowUpDown = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda18
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.ArrowUpDown_delegate$lambda$91();
        }
    });

    /* JADX INFO: renamed from: Volume2$delegate, reason: from kotlin metadata */
    private static final Lazy Volume2 = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda19
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Volume2_delegate$lambda$92();
        }
    });

    /* JADX INFO: renamed from: Send$delegate, reason: from kotlin metadata */
    private static final Lazy Send = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda20
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Send_delegate$lambda$93();
        }
    });

    /* JADX INFO: renamed from: Video$delegate, reason: from kotlin metadata */
    private static final Lazy Video = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda21
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Video_delegate$lambda$94();
        }
    });

    /* JADX INFO: renamed from: Printer$delegate, reason: from kotlin metadata */
    private static final Lazy Printer = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda23
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Printer_delegate$lambda$95();
        }
    });

    /* JADX INFO: renamed from: Pointer$delegate, reason: from kotlin metadata */
    private static final Lazy Pointer = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda24
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Pointer_delegate$lambda$96();
        }
    });

    /* JADX INFO: renamed from: Eye$delegate, reason: from kotlin metadata */
    private static final Lazy Eye = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda25
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Eye_delegate$lambda$97();
        }
    });

    /* JADX INFO: renamed from: EyeOff$delegate, reason: from kotlin metadata */
    private static final Lazy EyeOff = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda26
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.EyeOff_delegate$lambda$98();
        }
    });

    /* JADX INFO: renamed from: Plus$delegate, reason: from kotlin metadata */
    private static final Lazy Plus = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda27
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Plus_delegate$lambda$99();
        }
    });

    /* JADX INFO: renamed from: ArrowLeft$delegate, reason: from kotlin metadata */
    private static final Lazy ArrowLeft = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda37
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.ArrowLeft_delegate$lambda$100();
        }
    });

    /* JADX INFO: renamed from: ChevronRight$delegate, reason: from kotlin metadata */
    private static final Lazy ChevronRight = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda48
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.ChevronRight_delegate$lambda$101();
        }
    });

    /* JADX INFO: renamed from: ChevronDown$delegate, reason: from kotlin metadata */
    private static final Lazy ChevronDown = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda59
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.ChevronDown_delegate$lambda$102();
        }
    });

    /* JADX INFO: renamed from: EllipsisVertical$delegate, reason: from kotlin metadata */
    private static final Lazy EllipsisVertical = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda70
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.EllipsisVertical_delegate$lambda$103();
        }
    });

    /* JADX INFO: renamed from: X$delegate, reason: from kotlin metadata */
    private static final Lazy X = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda81
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.X_delegate$lambda$104();
        }
    });

    /* JADX INFO: renamed from: Menu$delegate, reason: from kotlin metadata */
    private static final Lazy Menu = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda92
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Menu_delegate$lambda$105();
        }
    });

    /* JADX INFO: renamed from: Monitor$delegate, reason: from kotlin metadata */
    private static final Lazy Monitor = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda103
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Monitor_delegate$lambda$106();
        }
    });

    /* JADX INFO: renamed from: Laptop$delegate, reason: from kotlin metadata */
    private static final Lazy Laptop = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda114
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Laptop_delegate$lambda$107();
        }
    });

    /* JADX INFO: renamed from: ArrowLeftRight$delegate, reason: from kotlin metadata */
    private static final Lazy ArrowLeftRight = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda125
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.ArrowLeftRight_delegate$lambda$108();
        }
    });

    /* JADX INFO: renamed from: HardDrive$delegate, reason: from kotlin metadata */
    private static final Lazy HardDrive = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.HardDrive_delegate$lambda$109();
        }
    });

    /* JADX INFO: renamed from: ScanSearch$delegate, reason: from kotlin metadata */
    private static final Lazy ScanSearch = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda29
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.ScanSearch_delegate$lambda$110();
        }
    });

    /* JADX INFO: renamed from: UserRoundCheck$delegate, reason: from kotlin metadata */
    private static final Lazy UserRoundCheck = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda30
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.UserRoundCheck_delegate$lambda$111();
        }
    });

    /* JADX INFO: renamed from: LoaderCircle$delegate, reason: from kotlin metadata */
    private static final Lazy LoaderCircle = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda31
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.LoaderCircle_delegate$lambda$112();
        }
    });

    /* JADX INFO: renamed from: WandSparkles$delegate, reason: from kotlin metadata */
    private static final Lazy WandSparkles = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda32
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.WandSparkles_delegate$lambda$113();
        }
    });

    /* JADX INFO: renamed from: Plug$delegate, reason: from kotlin metadata */
    private static final Lazy Plug = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda33
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Plug_delegate$lambda$114();
        }
    });

    /* JADX INFO: renamed from: QrCode$delegate, reason: from kotlin metadata */
    private static final Lazy QrCode = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda34
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.QrCode_delegate$lambda$115();
        }
    });

    /* JADX INFO: renamed from: RotateCcw$delegate, reason: from kotlin metadata */
    private static final Lazy RotateCcw = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda35
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.RotateCcw_delegate$lambda$116();
        }
    });

    /* JADX INFO: renamed from: CirclePlay$delegate, reason: from kotlin metadata */
    private static final Lazy CirclePlay = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda36
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.CirclePlay_delegate$lambda$117();
        }
    });

    /* JADX INFO: renamed from: Power$delegate, reason: from kotlin metadata */
    private static final Lazy Power = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda38
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Power_delegate$lambda$118();
        }
    });

    /* JADX INFO: renamed from: Gift$delegate, reason: from kotlin metadata */
    private static final Lazy Gift = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda39
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Gift_delegate$lambda$119();
        }
    });

    /* JADX INFO: renamed from: Key$delegate, reason: from kotlin metadata */
    private static final Lazy Key = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda41
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Key_delegate$lambda$120();
        }
    });

    /* JADX INFO: renamed from: MonitorSmartphone$delegate, reason: from kotlin metadata */
    private static final Lazy MonitorSmartphone = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda42
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.MonitorSmartphone_delegate$lambda$121();
        }
    });

    /* JADX INFO: renamed from: SquareTerminal$delegate, reason: from kotlin metadata */
    private static final Lazy SquareTerminal = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda43
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.SquareTerminal_delegate$lambda$122();
        }
    });

    /* JADX INFO: renamed from: Radar$delegate, reason: from kotlin metadata */
    private static final Lazy Radar = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda44
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Radar_delegate$lambda$123();
        }
    });

    /* JADX INFO: renamed from: Fingerprint$delegate, reason: from kotlin metadata */
    private static final Lazy Fingerprint = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda45
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.Fingerprint_delegate$lambda$124();
        }
    });

    /* JADX INFO: renamed from: CalendarCheck$delegate, reason: from kotlin metadata */
    private static final Lazy CalendarCheck = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.design.LineIcons$$ExternalSyntheticLambda46
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LineIcons.CalendarCheck_delegate$lambda$125();
        }
    });
    public static final int $stable = 8;

    private LineIcons() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph MessageCircle_delegate$lambda$0() {
        return new LineGlyph("message-circle", CollectionsKt.listOf("M2.992 16.342a2 2 0 0 1 .094 1.167l-1.065 3.29a1 1 0 0 0 1.236 1.168l3.413-.998a2 2 0 0 1 1.099.092 10 10 0 1 0-4.777-4.719"));
    }

    public final LineGlyph getMessageCircle() {
        return (LineGlyph) MessageCircle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph MessagesSquare_delegate$lambda$1() {
        return new LineGlyph("messages-square", CollectionsKt.listOf((Object[]) new String[]{"M16 10a2 2 0 0 1-2 2H6.828a2 2 0 0 0-1.414.586l-2.202 2.202A.71.71 0 0 1 2 14.286V4a2 2 0 0 1 2-2h10a2 2 0 0 1 2 2z", "M20 9a2 2 0 0 1 2 2v10.286a.71.71 0 0 1-1.212.502l-2.202-2.202A2 2 0 0 0 17.172 19H10a2 2 0 0 1-2-2v-1"}));
    }

    public final LineGlyph getMessagesSquare() {
        return (LineGlyph) MessagesSquare.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Newspaper_delegate$lambda$2() {
        return new LineGlyph("newspaper", CollectionsKt.listOf((Object[]) new String[]{"M15 18h-5", "M18 14h-8", "M4 22h16a2 2 0 0 0 2-2V4a2 2 0 0 0-2-2H8a2 2 0 0 0-2 2v16a2 2 0 0 1-4 0v-9a2 2 0 0 1 2-2h2", "M11 6h6a1 1 0 0 1 1 1v2a1 1 0 0 1 -1 1h-6a1 1 0 0 1 -1 -1v-2a1 1 0 0 1 1 -1Z"}));
    }

    public final LineGlyph getNewspaper() {
        return (LineGlyph) Newspaper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Lightbulb_delegate$lambda$3() {
        return new LineGlyph("lightbulb", CollectionsKt.listOf((Object[]) new String[]{"M15 14c.2-1 .7-1.7 1.5-2.5 1-.9 1.5-2.2 1.5-3.5A6 6 0 0 0 6 8c0 1 .2 2.2 1.5 3.5.7.7 1.3 1.5 1.5 2.5", "M9 18h6", "M10 22h4"}));
    }

    public final LineGlyph getLightbulb() {
        return (LineGlyph) Lightbulb.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Bot_delegate$lambda$4() {
        return new LineGlyph(GroupMessage.ROLE_BOT, CollectionsKt.listOf((Object[]) new String[]{"M12 8V4H8", "M6 8h12a2 2 0 0 1 2 2v8a2 2 0 0 1 -2 2h-12a2 2 0 0 1 -2 -2v-8a2 2 0 0 1 2 -2Z", "M2 14h2", "M20 14h2", "M15 13v2", "M9 13v2"}));
    }

    public final LineGlyph getBot() {
        return (LineGlyph) Bot.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Settings_delegate$lambda$5() {
        return new LineGlyph(Routes.SETTINGS, CollectionsKt.listOf((Object[]) new String[]{"M9.671 4.136a2.34 2.34 0 0 1 4.659 0 2.34 2.34 0 0 0 3.319 1.915 2.34 2.34 0 0 1 2.33 4.033 2.34 2.34 0 0 0 0 3.831 2.34 2.34 0 0 1-2.33 4.033 2.34 2.34 0 0 0-3.319 1.915 2.34 2.34 0 0 1-4.659 0 2.34 2.34 0 0 0-3.32-1.915 2.34 2.34 0 0 1-2.33-4.033 2.34 2.34 0 0 0 0-3.831A2.34 2.34 0 0 1 6.35 6.051a2.34 2.34 0 0 0 3.319-1.915", "M9 12a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z"}));
    }

    public final LineGlyph getSettings() {
        return (LineGlyph) Settings.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Palette_delegate$lambda$6() {
        return new LineGlyph("palette", CollectionsKt.listOf((Object[]) new String[]{"M12 22a1 1 0 0 1 0-20 10 9 0 0 1 10 9 5 5 0 0 1-5 5h-2.25a1.75 1.75 0 0 0-1.4 2.8l.3.4a1.75 1.75 0 0 1-1.4 2.8z", "M13 6.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z", "M17 10.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z", "M6 12.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z", "M8 7.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z"}));
    }

    public final LineGlyph getPalette() {
        return (LineGlyph) Palette.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Image_delegate$lambda$7() {
        return new LineGlyph(Verifier.IMAGE, CollectionsKt.listOf((Object[]) new String[]{"M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z", "M7 9a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z", "m21 15-3.086-3.086a2 2 0 0 0-2.828 0L6 21"}));
    }

    public final LineGlyph getImage() {
        return (LineGlyph) Image.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Sun_delegate$lambda$8() {
        return new LineGlyph(LocalePreferences.FirstDayOfWeek.SUNDAY, CollectionsKt.listOf((Object[]) new String[]{"M8 12a4 4 0 1 0 8 0a4 4 0 1 0 -8 0Z", "M12 2v2", "M12 20v2", "m4.93 4.93 1.41 1.41", "m17.66 17.66 1.41 1.41", "M2 12h2", "M20 12h2", "m6.34 17.66-1.41 1.41", "m19.07 4.93-1.41 1.41"}));
    }

    public final LineGlyph getSun() {
        return (LineGlyph) Sun.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Moon_delegate$lambda$9() {
        return new LineGlyph("moon", CollectionsKt.listOf("M20.985 12.486a9 9 0 1 1-9.473-9.472c.405-.022.617.46.402.803a6 6 0 0 0 8.268 8.268c.344-.215.825-.004.803.401"));
    }

    public final LineGlyph getMoon() {
        return (LineGlyph) Moon.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph SunMoon_delegate$lambda$10() {
        return new LineGlyph("sun-moon", CollectionsKt.listOf((Object[]) new String[]{"M12 2v2", "M14.837 16.385a6 6 0 1 1-7.223-7.222c.624-.147.97.66.715 1.248a4 4 0 0 0 5.26 5.259c.589-.255 1.396.09 1.248.715", "M16 12a4 4 0 0 0-4-4", "m19 5-1.256 1.256", "M20 12h2"}));
    }

    public final LineGlyph getSunMoon() {
        return (LineGlyph) SunMoon.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Zap_delegate$lambda$11() {
        return new LineGlyph("zap", CollectionsKt.listOf("M15.914 4a1.5 1.5 0 00-2.474-1.561l-9 9A1.5 1.5 0 005.5 14h4.002a.5.5 0 01.471.666L8.086 20a1.5 1.5 0 002.475 1.56l9-9A1.5 1.5 0 0018.5 10h-3.997a.5.5 0 01-.472-.667z"));
    }

    public final LineGlyph getZap() {
        return (LineGlyph) Zap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph History_delegate$lambda$12() {
        return new LineGlyph("history", CollectionsKt.listOf((Object[]) new String[]{"M3 12a9 9 0 1 0 9-9 9.75 9.75 0 0 0-6.74 2.74L3 8", "M3 3v5h5", "M12 7v5l4 2"}));
    }

    public final LineGlyph getHistory() {
        return (LineGlyph) History.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph House_delegate$lambda$13() {
        return new LineGlyph("house", CollectionsKt.listOf((Object[]) new String[]{"M15 21v-8a1 1 0 0 0-1-1h-4a1 1 0 0 0-1 1v8", "M3 10a2 2 0 0 1 .709-1.528l7-6a2 2 0 0 1 2.582 0l7 6A2 2 0 0 1 21 10v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"}));
    }

    public final LineGlyph getHouse() {
        return (LineGlyph) House.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph CornerDownLeft_delegate$lambda$14() {
        return new LineGlyph("corner-down-left", CollectionsKt.listOf((Object[]) new String[]{"M20 4v7a4 4 0 0 1-4 4H4", "m9 10-5 5 5 5"}));
    }

    public final LineGlyph getCornerDownLeft() {
        return (LineGlyph) CornerDownLeft.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Keyboard_delegate$lambda$15() {
        return new LineGlyph("keyboard", CollectionsKt.listOf((Object[]) new String[]{"M10 8h.01", "M12 12h.01", "M14 8h.01", "M16 12h.01", "M18 8h.01", "M6 8h.01", "M7 16h10", "M8 12h.01", "M4 4h16a2 2 0 0 1 2 2v12a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-12a2 2 0 0 1 2 -2Z"}));
    }

    public final LineGlyph getKeyboard() {
        return (LineGlyph) Keyboard.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Type_delegate$lambda$16() {
        return new LineGlyph(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, CollectionsKt.listOf((Object[]) new String[]{"M12 4v16", "M4 7V5a1 1 0 0 1 1-1h14a1 1 0 0 1 1 1v2", "M9 20h6"}));
    }

    public final LineGlyph getType() {
        return (LineGlyph) Type.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Globe_delegate$lambda$17() {
        return new LineGlyph("globe", CollectionsKt.listOf((Object[]) new String[]{"M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z", "M12 2a14.5 14.5 0 0 0 0 20 14.5 14.5 0 0 0 0-20", "M2 12h20"}));
    }

    public final LineGlyph getGlobe() {
        return (LineGlyph) Globe.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Network_delegate$lambda$18() {
        return new LineGlyph(Routes.NETWORK, CollectionsKt.listOf((Object[]) new String[]{"M17 16h4a1 1 0 0 1 1 1v4a1 1 0 0 1 -1 1h-4a1 1 0 0 1 -1 -1v-4a1 1 0 0 1 1 -1Z", "M3 16h4a1 1 0 0 1 1 1v4a1 1 0 0 1 -1 1h-4a1 1 0 0 1 -1 -1v-4a1 1 0 0 1 1 -1Z", "M10 2h4a1 1 0 0 1 1 1v4a1 1 0 0 1 -1 1h-4a1 1 0 0 1 -1 -1v-4a1 1 0 0 1 1 -1Z", "M5 16v-3a1 1 0 0 1 1-1h12a1 1 0 0 1 1 1v3", "M12 12V8"}));
    }

    public final LineGlyph getNetwork() {
        return (LineGlyph) Network.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Server_delegate$lambda$19() {
        return new LineGlyph("server", CollectionsKt.listOf((Object[]) new String[]{"M4 2h16a2 2 0 0 1 2 2v4a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-4a2 2 0 0 1 2 -2Z", "M4 14h16a2 2 0 0 1 2 2v4a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-4a2 2 0 0 1 2 -2Z", "M6 6L6.01 6", "M6 18L6.01 18"}));
    }

    public final LineGlyph getServer() {
        return (LineGlyph) Server.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Database_delegate$lambda$20() {
        return new LineGlyph("database", CollectionsKt.listOf((Object[]) new String[]{"M3 5a9 3 0 1 0 18 0a9 3 0 1 0 -18 0Z", "M3 5V19A9 3 0 0 0 21 19V5", "M3 12A9 3 0 0 0 21 12"}));
    }

    public final LineGlyph getDatabase() {
        return (LineGlyph) Database.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Folder_delegate$lambda$21() {
        return new LineGlyph("folder", CollectionsKt.listOf("M20 20a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2h-7.9a2 2 0 0 1-1.69-.9L9.6 3.9A2 2 0 0 0 7.93 3H4a2 2 0 0 0-2 2v13a2 2 0 0 0 2 2Z"));
    }

    public final LineGlyph getFolder() {
        return (LineGlyph) Folder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph FolderOpen_delegate$lambda$22() {
        return new LineGlyph("folder-open", CollectionsKt.listOf("m6 14 1.5-2.9A2 2 0 0 1 9.24 10H20a2 2 0 0 1 1.94 2.5l-1.54 6a2 2 0 0 1-1.95 1.5H4a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h3.9a2 2 0 0 1 1.69.9l.81 1.2a2 2 0 0 0 1.67.9H18a2 2 0 0 1 2 2v2"));
    }

    public final LineGlyph getFolderOpen() {
        return (LineGlyph) FolderOpen.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph FolderArchive_delegate$lambda$23() {
        return new LineGlyph("folder-archive", CollectionsKt.listOf((Object[]) new String[]{"M13 19a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z", "M20.9 19.8A2 2 0 0 0 22 18V8a2 2 0 0 0-2-2h-7.9a2 2 0 0 1-1.69-.9L9.6 3.9A2 2 0 0 0 7.93 3H4a2 2 0 0 0-2 2v13a2 2 0 0 0 2 2h5.1", "M15 11v-1", "M15 17v-2"}));
    }

    public final LineGlyph getFolderArchive() {
        return (LineGlyph) FolderArchive.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph FolderPlus_delegate$lambda$24() {
        return new LineGlyph("folder-plus", CollectionsKt.listOf((Object[]) new String[]{"M12 10v6", "M9 13h6", "M20 20a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2h-7.9a2 2 0 0 1-1.69-.9L9.6 3.9A2 2 0 0 0 7.93 3H4a2 2 0 0 0-2 2v13a2 2 0 0 0 2 2Z"}));
    }

    public final LineGlyph getFolderPlus() {
        return (LineGlyph) FolderPlus.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph FileText_delegate$lambda$25() {
        return new LineGlyph("file-text", CollectionsKt.listOf((Object[]) new String[]{"M6 22a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h8a2.4 2.4 0 0 1 1.704.706l3.588 3.588A2.4 2.4 0 0 1 20 8v12a2 2 0 0 1-2 2z", "M14 2v5a1 1 0 0 0 1 1h5", "M10 9H8", "M16 13H8", "M16 17H8"}));
    }

    public final LineGlyph getFileText() {
        return (LineGlyph) FileText.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Cloud_delegate$lambda$26() {
        return new LineGlyph("cloud", CollectionsKt.listOf("M17.5 19H9a7 7 0 1 1 6.71-9h1.79a4.5 4.5 0 1 1 0 9Z"));
    }

    public final LineGlyph getCloud() {
        return (LineGlyph) Cloud.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph CloudUpload_delegate$lambda$27() {
        return new LineGlyph("cloud-upload", CollectionsKt.listOf((Object[]) new String[]{"M12 13v8", "M4 14.899A7 7 0 1 1 15.71 8h1.79a4.5 4.5 0 0 1 2.5 8.242", "m8 17 4-4 4 4"}));
    }

    public final LineGlyph getCloudUpload() {
        return (LineGlyph) CloudUpload.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph CloudDownload_delegate$lambda$28() {
        return new LineGlyph("cloud-download", CollectionsKt.listOf((Object[]) new String[]{"M12 13v8l-4-4", "m12 21 4-4", "M4.393 15.269A7 7 0 1 1 15.71 8h1.79a4.5 4.5 0 0 1 2.436 8.284"}));
    }

    public final LineGlyph getCloudDownload() {
        return (LineGlyph) CloudDownload.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Archive_delegate$lambda$29() {
        return new LineGlyph("archive", CollectionsKt.listOf((Object[]) new String[]{"M3 3h18a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-18a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z", "M4 8v11a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8", "M10 12h4"}));
    }

    public final LineGlyph getArchive() {
        return (LineGlyph) Archive.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Terminal_delegate$lambda$30() {
        return new LineGlyph("terminal", CollectionsKt.listOf((Object[]) new String[]{"M12 19h8", "m4 17 6-6-6-6"}));
    }

    public final LineGlyph getTerminal() {
        return (LineGlyph) Terminal.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Brain_delegate$lambda$31() {
        return new LineGlyph("brain", CollectionsKt.listOf((Object[]) new String[]{"M12 18V5", "M15 13a4.17 4.17 0 01-3-4 4.17 4.17 0 01-3 4", "M17.707 6.294A3 3 0 1012 5a3 3 0 10-5.707 1.294", "M17.996 5.125a4 4 0 012.526 5.77", "M18 18a4 4 0 002-7.465", "M19.967 17.482a4 4 0 11-7.967.517 4 4 0 11-7.967-.517", "M6 18a4 4 0 01-2-7.465", "M6.004 5.125a4 4 0 00-2.526 5.77"}));
    }

    public final LineGlyph getBrain() {
        return (LineGlyph) Brain.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Puzzle_delegate$lambda$32() {
        return new LineGlyph("puzzle", CollectionsKt.listOf("M15.39 4.39a1 1 0 0 0 1.68-.474 2.5 2.5 0 1 1 3.014 3.015 1 1 0 0 0-.474 1.68l1.683 1.682a2.414 2.414 0 0 1 0 3.414L19.61 15.39a1 1 0 0 1-1.68-.474 2.5 2.5 0 1 0-3.014 3.015 1 1 0 0 1 .474 1.68l-1.683 1.682a2.414 2.414 0 0 1-3.414 0L8.61 19.61a1 1 0 0 0-1.68.474 2.5 2.5 0 1 1-3.014-3.015 1 1 0 0 0 .474-1.68l-1.683-1.682a2.414 2.414 0 0 1 0-3.414L4.39 8.61a1 1 0 0 1 1.68.474 2.5 2.5 0 1 0 3.014-3.015 1 1 0 0 1-.474-1.68l1.683-1.682a2.414 2.414 0 0 1 3.414 0z"));
    }

    public final LineGlyph getPuzzle() {
        return (LineGlyph) Puzzle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Info_delegate$lambda$33() {
        return new LineGlyph("info", CollectionsKt.listOf((Object[]) new String[]{"M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z", "M12 16v-4", "M12 8h.01"}));
    }

    public final LineGlyph getInfo() {
        return (LineGlyph) Info.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph CircleAlert_delegate$lambda$34() {
        return new LineGlyph("circle-alert", CollectionsKt.listOf((Object[]) new String[]{"M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z", "M12 8L12 12", "M12 16L12.01 16"}));
    }

    public final LineGlyph getCircleAlert() {
        return (LineGlyph) CircleAlert.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph TriangleAlert_delegate$lambda$35() {
        return new LineGlyph("triangle-alert", CollectionsKt.listOf((Object[]) new String[]{"m21.73 18-8-14a2 2 0 0 0-3.48 0l-8 14A2 2 0 0 0 4 21h16a2 2 0 0 0 1.73-3", "M12 9v4", "M12 17h.01"}));
    }

    public final LineGlyph getTriangleAlert() {
        return (LineGlyph) TriangleAlert.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph CircleCheck_delegate$lambda$36() {
        return new LineGlyph("circle-check", CollectionsKt.listOf((Object[]) new String[]{"M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z", "m16 9-5.5 5.5L8 12"}));
    }

    public final LineGlyph getCircleCheck() {
        return (LineGlyph) CircleCheck.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Check_delegate$lambda$37() {
        return new LineGlyph("check", CollectionsKt.listOf("M20 6 9 17l-5-5"));
    }

    public final LineGlyph getCheck() {
        return (LineGlyph) Check.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Layers_delegate$lambda$38() {
        return new LineGlyph("layers", CollectionsKt.listOf((Object[]) new String[]{"M12.83 2.18a2 2 0 0 0-1.66 0L2.6 6.08a1 1 0 0 0 0 1.83l8.58 3.91a2 2 0 0 0 1.66 0l8.58-3.9a1 1 0 0 0 0-1.83z", "M2 12a1 1 0 0 0 .58.91l8.6 3.91a2 2 0 0 0 1.65 0l8.58-3.9A1 1 0 0 0 22 12", "M2 17a1 1 0 0 0 .58.91l8.6 3.91a2 2 0 0 0 1.65 0l8.58-3.9A1 1 0 0 0 22 17"}));
    }

    public final LineGlyph getLayers() {
        return (LineGlyph) Layers.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Waypoints_delegate$lambda$39() {
        return new LineGlyph("waypoints", CollectionsKt.listOf((Object[]) new String[]{"m10.586 5.414-5.172 5.172", "m18.586 13.414-5.172 5.172", "M6 12h12", "M10 20a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z", "M10 4a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z", "M18 12a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z", "M2 12a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z"}));
    }

    public final LineGlyph getWaypoints() {
        return (LineGlyph) Waypoints.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph KeyRound_delegate$lambda$40() {
        return new LineGlyph("key-round", CollectionsKt.listOf((Object[]) new String[]{"M2.586 17.414A2 2 0 0 0 2 18.828V21a1 1 0 0 0 1 1h3a1 1 0 0 0 1-1v-1a1 1 0 0 1 1-1h1a1 1 0 0 0 1-1v-1a1 1 0 0 1 1-1h.172a2 2 0 0 0 1.414-.586l.814-.814a6.5 6.5 0 1 0-4-4z", "M16 7.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z"}));
    }

    public final LineGlyph getKeyRound() {
        return (LineGlyph) KeyRound.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Lock_delegate$lambda$41() {
        return new LineGlyph("lock", CollectionsKt.listOf((Object[]) new String[]{"M5 11h14a2 2 0 0 1 2 2v7a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-7a2 2 0 0 1 2 -2Z", "M7 11V7a5 5 0 0 1 10 0v4"}));
    }

    public final LineGlyph getLock() {
        return (LineGlyph) Lock.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph LockOpen_delegate$lambda$42() {
        return new LineGlyph("lock-open", CollectionsKt.listOf((Object[]) new String[]{"M5 11h14a2 2 0 0 1 2 2v7a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-7a2 2 0 0 1 2 -2Z", "M7 11V7a5 5 0 0 1 9.9-1"}));
    }

    public final LineGlyph getLockOpen() {
        return (LineGlyph) LockOpen.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Shield_delegate$lambda$43() {
        return new LineGlyph("shield", CollectionsKt.listOf("M20 13c0 5-3.5 7.5-7.66 8.95a1 1 0 0 1-.67-.01C7.5 20.5 4 18 4 13V6a1 1 0 0 1 1-1c2 0 4.5-1.2 6.24-2.72a1.17 1.17 0 0 1 1.52 0C14.51 3.81 17 5 19 5a1 1 0 0 1 1 1z"));
    }

    public final LineGlyph getShield() {
        return (LineGlyph) Shield.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph ShieldCheck_delegate$lambda$44() {
        return new LineGlyph("shield-check", CollectionsKt.listOf((Object[]) new String[]{"M20 13c0 5-3.5 7.5-7.66 8.95a1 1 0 0 1-.67-.01C7.5 20.5 4 18 4 13V6a1 1 0 0 1 1-1c2 0 4.5-1.2 6.24-2.72a1.17 1.17 0 0 1 1.52 0C14.51 3.81 17 5 19 5a1 1 0 0 1 1 1z", "m9 12 2 2 4-4"}));
    }

    public final LineGlyph getShieldCheck() {
        return (LineGlyph) ShieldCheck.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Bug_delegate$lambda$45() {
        return new LineGlyph("bug", CollectionsKt.listOf((Object[]) new String[]{"M12 20v-9", "M14 7a4 4 0 0 1 4 4v3a6 6 0 0 1-12 0v-3a4 4 0 0 1 4-4z", "M14.12 3.88 16 2", "M21 21a4 4 0 0 0-3.81-4", "M21 5a4 4 0 0 1-3.55 3.97", "M22 13h-4", "M3 21a4 4 0 0 1 3.81-4", "M3 5a4 4 0 0 0 3.55 3.97", "M6 13H2", "m8 2 1.88 1.88", "M9 7.13V6a3 3 0 1 1 6 0v1.13"}));
    }

    public final LineGlyph getBug() {
        return (LineGlyph) Bug.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Accessibility_delegate$lambda$46() {
        return new LineGlyph("accessibility", CollectionsKt.listOf((Object[]) new String[]{"M15 4a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z", "m18 19 1-7-6 1", "m5 8 3-3 5.5 3-2.36 3.5", "M4.24 14.5a5 5 0 0 0 6.88 6", "M13.76 17.5a5 5 0 0 0-6.88-6"}));
    }

    public final LineGlyph getAccessibility() {
        return (LineGlyph) Accessibility.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph SlidersHorizontal_delegate$lambda$47() {
        return new LineGlyph("sliders-horizontal", CollectionsKt.listOf((Object[]) new String[]{"M10 5H3", "M12 19H3", "M14 3v4", "M16 17v4", "M21 12h-9", "M21 19h-5", "M21 5h-7", "M8 10v4", "M8 12H3"}));
    }

    public final LineGlyph getSlidersHorizontal() {
        return (LineGlyph) SlidersHorizontal.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph RefreshCw_delegate$lambda$48() {
        return new LineGlyph("refresh-cw", CollectionsKt.listOf((Object[]) new String[]{"M3 12a9 9 0 0 1 9-9 9.75 9.75 0 0 1 6.74 2.74L21 8", "M21 3v5h-5", "M21 12a9 9 0 0 1-9 9 9.75 9.75 0 0 1-6.74-2.74L3 16", "M8 16H3v5"}));
    }

    public final LineGlyph getRefreshCw() {
        return (LineGlyph) RefreshCw.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Smartphone_delegate$lambda$49() {
        return new LineGlyph("smartphone", CollectionsKt.listOf((Object[]) new String[]{"M7 2h10a2 2 0 0 1 2 2v16a2 2 0 0 1 -2 2h-10a2 2 0 0 1 -2 -2v-16a2 2 0 0 1 2 -2Z", "M12 18h.01"}));
    }

    public final LineGlyph getSmartphone() {
        return (LineGlyph) Smartphone.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph ChartColumn_delegate$lambda$50() {
        return new LineGlyph("chart-column", CollectionsKt.listOf((Object[]) new String[]{"M3 3v16a2 2 0 0 0 2 2h16", "M18 17V9", "M13 17V5", "M8 17v-3"}));
    }

    public final LineGlyph getChartColumn() {
        return (LineGlyph) ChartColumn.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Bell_delegate$lambda$51() {
        return new LineGlyph("bell", CollectionsKt.listOf((Object[]) new String[]{"M10.268 21a2 2 0 0 0 3.464 0", "M3.262 15.326A1 1 0 0 0 4 17h16a1 1 0 0 0 .74-1.673C19.41 13.956 18 12.499 18 8A6 6 0 0 0 6 8c0 4.499-1.411 5.956-2.738 7.326"}));
    }

    public final LineGlyph getBell() {
        return (LineGlyph) Bell.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Activity_delegate$lambda$52() {
        return new LineGlyph(MainScreenWatch.KEY_ACTIVITY, CollectionsKt.listOf("M22 12h-2.48a2 2 0 0 0-1.93 1.46l-2.35 8.36a.25.25 0 0 1-.48 0L9.24 2.18a.25.25 0 0 0-.48 0l-2.35 8.36A2 2 0 0 1 4.49 12H2"));
    }

    public final LineGlyph getActivity() {
        return (LineGlyph) Activity.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Package_delegate$lambda$53() {
        return new LineGlyph(MainScreenWatch.KEY_PACKAGE, CollectionsKt.listOf((Object[]) new String[]{"M11 21.73a2 2 0 0 0 2 0l7-4A2 2 0 0 0 21 16V8a2 2 0 0 0-1-1.73l-7-4a2 2 0 0 0-2 0l-7 4A2 2 0 0 0 3 8v8a2 2 0 0 0 1 1.73z", "M12 22V12", "M3.29 7L12 12L20.71 7", "m7.5 4.27 9 5.15"}));
    }

    public final LineGlyph getPackage() {
        return (LineGlyph) Package.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph AudioLines_delegate$lambda$54() {
        return new LineGlyph("audio-lines", CollectionsKt.listOf((Object[]) new String[]{"M2 10v3", "M6 6v11", "M10 3v18", "M14 8v7", "M18 5v13", "M22 10v3"}));
    }

    public final LineGlyph getAudioLines() {
        return (LineGlyph) AudioLines.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Mic_delegate$lambda$55() {
        return new LineGlyph("mic", CollectionsKt.listOf((Object[]) new String[]{"M12 19v3", "M19 10v2a7 7 0 0 1-14 0v-2", "M12 2h0a3 3 0 0 1 3 3v7a3 3 0 0 1 -3 3h0a3 3 0 0 1 -3 -3v-7a3 3 0 0 1 3 -3Z"}));
    }

    public final LineGlyph getMic() {
        return (LineGlyph) Mic.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Smile_delegate$lambda$56() {
        return new LineGlyph("smile", CollectionsKt.listOf((Object[]) new String[]{"M15 10V9", "M16.472 15a6 6 0 01-8.943 0", "M9 10V9", "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z"}));
    }

    public final LineGlyph getSmile() {
        return (LineGlyph) Smile.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Mail_delegate$lambda$57() {
        return new LineGlyph(ModuleCapability.MAIL, CollectionsKt.listOf((Object[]) new String[]{"m22 7-8.991 5.727a2 2 0 0 1-2.009 0L2 7", "M4 4h16a2 2 0 0 1 2 2v12a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-12a2 2 0 0 1 2 -2Z"}));
    }

    public final LineGlyph getMail() {
        return (LineGlyph) Mail.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Copy_delegate$lambda$58() {
        return new LineGlyph("copy", CollectionsKt.listOf((Object[]) new String[]{"M10 8h10a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-10a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2Z", "M4 16c-1.1 0-2-.9-2-2V4c0-1.1.9-2 2-2h10c1.1 0 2 .9 2 2"}));
    }

    public final LineGlyph getCopy() {
        return (LineGlyph) Copy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Cable_delegate$lambda$59() {
        return new LineGlyph("cable", CollectionsKt.listOf((Object[]) new String[]{"M17 19a1 1 0 0 1-1-1v-2a2 2 0 0 1 2-2h2a2 2 0 0 1 2 2v2a1 1 0 0 1-1 1z", "M17 21v-2", "M19 14V6.5a1 1 0 0 0-7 0v11a1 1 0 0 1-7 0V10", "M21 21v-2", "M3 5V3", "M4 10a2 2 0 0 1-2-2V6a1 1 0 0 1 1-1h4a1 1 0 0 1 1 1v2a2 2 0 0 1-2 2z", "M7 5V3"}));
    }

    public final LineGlyph getCable() {
        return (LineGlyph) Cable.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Wrench_delegate$lambda$60() {
        return new LineGlyph("wrench", CollectionsKt.listOf("M14.7 6.3a1 1 0 0 0 0 1.4l1.6 1.6a1 1 0 0 0 1.4 0l3.106-3.105c.32-.322.863-.22.983.218a6 6 0 0 1-8.259 7.057l-7.91 7.91a1 1 0 0 1-2.999-3l7.91-7.91a6 6 0 0 1 7.057-8.259c.438.12.54.662.219.984z"));
    }

    public final LineGlyph getWrench() {
        return (LineGlyph) Wrench.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph BatteryCharging_delegate$lambda$61() {
        return new LineGlyph("battery-charging", CollectionsKt.listOf((Object[]) new String[]{"m11 7-3 5h4l-3 5", "M14.856 6H16a2 2 0 0 1 2 2v8a2 2 0 0 1-2 2h-2.935", "M22 14v-4", "M5.14 18H4a2 2 0 0 1-2-2V8a2 2 0 0 1 2-2h2.936"}));
    }

    public final LineGlyph getBatteryCharging() {
        return (LineGlyph) BatteryCharging.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Users_delegate$lambda$62() {
        return new LineGlyph(ShellService.KEY_COPY_USERS, CollectionsKt.listOf((Object[]) new String[]{"M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2", "M16 3.128a4 4 0 0 1 0 7.744", "M22 21v-2a4 4 0 0 0-3-3.87", "M5 7a4 4 0 1 0 8 0a4 4 0 1 0 -8 0Z"}));
    }

    public final LineGlyph getUsers() {
        return (LineGlyph) Users.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph User_delegate$lambda$63() {
        return new LineGlyph("user", CollectionsKt.listOf((Object[]) new String[]{"M19 21v-2a4 4 0 0 0-4-4H9a4 4 0 0 0-4 4v2", "M8 7a4 4 0 1 0 8 0a4 4 0 1 0 -8 0Z"}));
    }

    public final LineGlyph getUser() {
        return (LineGlyph) User.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Wifi_delegate$lambda$64() {
        return new LineGlyph("wifi", CollectionsKt.listOf((Object[]) new String[]{"M12 20h.01", "M2 8.82a15 15 0 0 1 20 0", "M5 12.859a10 10 0 0 1 14 0", "M8.5 16.429a5 5 0 0 1 7 0"}));
    }

    public final LineGlyph getWifi() {
        return (LineGlyph) Wifi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Timer_delegate$lambda$65() {
        return new LineGlyph("timer", CollectionsKt.listOf((Object[]) new String[]{"M10 2L14 2", "M12 14L15 11", "M4 14a8 8 0 1 0 16 0a8 8 0 1 0 -16 0Z"}));
    }

    public final LineGlyph getTimer() {
        return (LineGlyph) Timer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Clock_delegate$lambda$66() {
        return new LineGlyph("clock", CollectionsKt.listOf((Object[]) new String[]{"M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z", "M12 6v6l4 2"}));
    }

    public final LineGlyph getClock() {
        return (LineGlyph) Clock.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Router_delegate$lambda$67() {
        return new LineGlyph("router", CollectionsKt.listOf((Object[]) new String[]{"M4 14h16a2 2 0 0 1 2 2v4a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-4a2 2 0 0 1 2 -2Z", "M6.01 18H6", "M10.01 18H10", "M15 10v4", "M17.84 7.17a4 4 0 0 0-5.66 0", "M20.66 4.34a8 8 0 0 0-11.31 0"}));
    }

    public final LineGlyph getRouter() {
        return (LineGlyph) Router.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Search_delegate$lambda$68() {
        return new LineGlyph("search", CollectionsKt.listOf((Object[]) new String[]{"m21 21-4.34-4.34", "M3 11a8 8 0 1 0 16 0a8 8 0 1 0 -16 0Z"}));
    }

    public final LineGlyph getSearch() {
        return (LineGlyph) Search.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph FlaskConical_delegate$lambda$69() {
        return new LineGlyph("flask-conical", CollectionsKt.listOf((Object[]) new String[]{"M14 2v6a2 2 0 0 0 .245.96l5.51 10.08A2 2 0 0 1 18 22H6a2 2 0 0 1-1.755-2.96l5.51-10.08A2 2 0 0 0 10 8V2", "M6.453 15h11.094", "M8.5 2h7"}));
    }

    public final LineGlyph getFlaskConical() {
        return (LineGlyph) FlaskConical.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph PictureInPicture2_delegate$lambda$70() {
        return new LineGlyph("picture-in-picture-2", CollectionsKt.listOf((Object[]) new String[]{"M21 9V6a2 2 0 0 0-2-2H4a2 2 0 0 0-2 2v10c0 1.1.9 2 2 2h4", "M14 13h6a2 2 0 0 1 2 2v3a2 2 0 0 1 -2 2h-6a2 2 0 0 1 -2 -2v-3a2 2 0 0 1 2 -2Z"}));
    }

    public final LineGlyph getPictureInPicture2() {
        return (LineGlyph) PictureInPicture2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Link_delegate$lambda$71() {
        return new LineGlyph("link", CollectionsKt.listOf((Object[]) new String[]{"M10 13a5 5 0 0 0 7.54.54l3-3a5 5 0 0 0-7.07-7.07l-1.72 1.71", "M14 11a5 5 0 0 0-7.54-.54l-3 3a5 5 0 0 0 7.07 7.07l1.71-1.71"}));
    }

    public final LineGlyph getLink() {
        return (LineGlyph) Link.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Code_delegate$lambda$72() {
        return new LineGlyph("code", CollectionsKt.listOf((Object[]) new String[]{"m16 18 6-6-6-6", "m8 6-6 6 6 6"}));
    }

    public final LineGlyph getCode() {
        return (LineGlyph) Code.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Hand_delegate$lambda$73() {
        return new LineGlyph("hand", CollectionsKt.listOf((Object[]) new String[]{"M18 11V6a2 2 0 0 0-2-2a2 2 0 0 0-2 2", "M14 10V4a2 2 0 0 0-2-2a2 2 0 0 0-2 2v2", "M10 10.5V6a2 2 0 0 0-2-2a2 2 0 0 0-2 2v8", "M18 8a2 2 0 1 1 4 0v6a8 8 0 0 1-8 8h-2c-2.8 0-4.5-.86-5.99-2.34l-3.6-3.6a2 2 0 0 1 2.83-2.82L7 15"}));
    }

    public final LineGlyph getHand() {
        return (LineGlyph) Hand.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph MessageSquareWarning_delegate$lambda$74() {
        return new LineGlyph("message-square-warning", CollectionsKt.listOf((Object[]) new String[]{"M22 17a2 2 0 0 1-2 2H6.828a2 2 0 0 0-1.414.586l-2.202 2.202A.71.71 0 0 1 2 21.286V5a2 2 0 0 1 2-2h16a2 2 0 0 1 2 2z", "M12 15h.01", "M12 7v4"}));
    }

    public final LineGlyph getMessageSquareWarning() {
        return (LineGlyph) MessageSquareWarning.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Heart_delegate$lambda$75() {
        return new LineGlyph("heart", CollectionsKt.listOf("M2 9.5a5.5 5.5 0 0 1 9.591-3.676.56.56 0 0 0 .818 0A5.49 5.49 0 0 1 22 9.5c0 2.29-1.5 4-3 5.5l-5.492 5.313a2 2 0 0 1-3 .019L5 15c-1.5-1.5-3-3.2-3-5.5"));
    }

    public final LineGlyph getHeart() {
        return (LineGlyph) Heart.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Pencil_delegate$lambda$76() {
        return new LineGlyph("pencil", CollectionsKt.listOf((Object[]) new String[]{"M21.174 6.812a1 1 0 0 0-3.986-3.987L3.842 16.174a2 2 0 0 0-.5.83l-1.321 4.352a.5.5 0 0 0 .623.622l4.353-1.32a2 2 0 0 0 .83-.497z", "m15 5 4 4"}));
    }

    public final LineGlyph getPencil() {
        return (LineGlyph) Pencil.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Download_delegate$lambda$77() {
        return new LineGlyph("download", CollectionsKt.listOf((Object[]) new String[]{"M12 15V3", "M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4", "m7 10 5 5 5-5"}));
    }

    public final LineGlyph getDownload() {
        return (LineGlyph) Download.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Trash2_delegate$lambda$78() {
        return new LineGlyph("trash-2", CollectionsKt.listOf((Object[]) new String[]{"M10 11v6", "M14 11v6", "M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6", "M3 6h18", "M8 6V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"}));
    }

    public final LineGlyph getTrash2() {
        return (LineGlyph) Trash2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph LayoutDashboard_delegate$lambda$79() {
        return new LineGlyph("layout-dashboard", CollectionsKt.listOf((Object[]) new String[]{"M4 3h5a1 1 0 0 1 1 1v7a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-7a1 1 0 0 1 1 -1Z", "M15 3h5a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z", "M15 12h5a1 1 0 0 1 1 1v7a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-7a1 1 0 0 1 1 -1Z", "M4 16h5a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z"}));
    }

    public final LineGlyph getLayoutDashboard() {
        return (LineGlyph) LayoutDashboard.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Ban_delegate$lambda$80() {
        return new LineGlyph("ban", CollectionsKt.listOf((Object[]) new String[]{"M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z", "M4.929 4.929 19.07 19.071"}));
    }

    public final LineGlyph getBan() {
        return (LineGlyph) Ban.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Sparkles_delegate$lambda$81() {
        return new LineGlyph("sparkles", CollectionsKt.listOf((Object[]) new String[]{"M11.017 2.814a1 1 0 0 1 1.966 0l1.051 5.558a2 2 0 0 0 1.594 1.594l5.558 1.051a1 1 0 0 1 0 1.966l-5.558 1.051a2 2 0 0 0-1.594 1.594l-1.051 5.558a1 1 0 0 1-1.966 0l-1.051-5.558a2 2 0 0 0-1.594-1.594l-5.558-1.051a1 1 0 0 1 0-1.966l5.558-1.051a2 2 0 0 0 1.594-1.594z", "M20 2v4", "M22 4h-4", "M2 20a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z"}));
    }

    public final LineGlyph getSparkles() {
        return (LineGlyph) Sparkles.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Box_delegate$lambda$82() {
        return new LineGlyph("box", CollectionsKt.listOf((Object[]) new String[]{"M21 8a2 2 0 0 0-1-1.73l-7-4a2 2 0 0 0-2 0l-7 4A2 2 0 0 0 3 8v8a2 2 0 0 0 1 1.73l7 4a2 2 0 0 0 2 0l7-4A2 2 0 0 0 21 16Z", "m3.3 7 8.7 5 8.7-5", "M12 22V12"}));
    }

    public final LineGlyph getBox() {
        return (LineGlyph) Box.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Share2_delegate$lambda$83() {
        return new LineGlyph("share-2", CollectionsKt.listOf((Object[]) new String[]{"M15 5a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z", "M3 12a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z", "M15 19a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z", "M8.59 13.51L15.42 17.49", "M15.41 6.51L8.59 10.49"}));
    }

    public final LineGlyph getShare2() {
        return (LineGlyph) Share2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph ExternalLink_delegate$lambda$84() {
        return new LineGlyph("external-link", CollectionsKt.listOf((Object[]) new String[]{"M15 3h6v6", "M10 14 21 3", "M18 13v6a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V8a2 2 0 0 1 2-2h6"}));
    }

    public final LineGlyph getExternalLink() {
        return (LineGlyph) ExternalLink.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph LayoutGrid_delegate$lambda$85() {
        return new LineGlyph("layout-grid", CollectionsKt.listOf((Object[]) new String[]{"M4 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z", "M15 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z", "M15 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z", "M4 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z"}));
    }

    public final LineGlyph getLayoutGrid() {
        return (LineGlyph) LayoutGrid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Cpu_delegate$lambda$86() {
        return new LineGlyph("cpu", CollectionsKt.listOf((Object[]) new String[]{"M12 20v2", "M12 2v2", "M17 20v2", "M17 2v2", "M2 12h2", "M2 17h2", "M2 7h2", "M20 12h2", "M20 17h2", "M20 7h2", "M7 20v2", "M7 2v2", "M6 4h12a2 2 0 0 1 2 2v12a2 2 0 0 1 -2 2h-12a2 2 0 0 1 -2 -2v-12a2 2 0 0 1 2 -2Z", "M9 8h6a1 1 0 0 1 1 1v6a1 1 0 0 1 -1 1h-6a1 1 0 0 1 -1 -1v-6a1 1 0 0 1 1 -1Z"}));
    }

    public final LineGlyph getCpu() {
        return (LineGlyph) Cpu.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Gem_delegate$lambda$87() {
        return new LineGlyph("gem", CollectionsKt.listOf((Object[]) new String[]{"M10.5 3 8 9l4 13 4-13-2.5-6", "M17 3a2 2 0 0 1 1.6.8l3 4a2 2 0 0 1 .013 2.382l-7.99 10.986a2 2 0 0 1-3.247 0l-7.99-10.986A2 2 0 0 1 2.4 7.8l2.998-3.997A2 2 0 0 1 7 3z", "M2 9h20"}));
    }

    public final LineGlyph getGem() {
        return (LineGlyph) Gem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Route_delegate$lambda$88() {
        return new LineGlyph("route", CollectionsKt.listOf((Object[]) new String[]{"M3 19a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z", "M9 19h8.5a3.5 3.5 0 0 0 0-7h-11a3.5 3.5 0 0 1 0-7H15", "M15 5a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z"}));
    }

    public final LineGlyph getRoute() {
        return (LineGlyph) Route.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Stethoscope_delegate$lambda$89() {
        return new LineGlyph("stethoscope", CollectionsKt.listOf((Object[]) new String[]{"M11 2v2", "M5 2v2", "M5 3H4a2 2 0 0 0-2 2v4a6 6 0 0 0 12 0V5a2 2 0 0 0-2-2h-1", "M8 15a6 6 0 0 0 12 0v-3", "M18 10a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z"}));
    }

    public final LineGlyph getStethoscope() {
        return (LineGlyph) Stethoscope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph CircleStop_delegate$lambda$90() {
        return new LineGlyph("circle-stop", CollectionsKt.listOf((Object[]) new String[]{"M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z", "M10 9h4a1 1 0 0 1 1 1v4a1 1 0 0 1 -1 1h-4a1 1 0 0 1 -1 -1v-4a1 1 0 0 1 1 -1Z"}));
    }

    public final LineGlyph getCircleStop() {
        return (LineGlyph) CircleStop.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph ArrowUpDown_delegate$lambda$91() {
        return new LineGlyph("arrow-up-down", CollectionsKt.listOf((Object[]) new String[]{"m21 16-4 4-4-4", "M17 20V4", "m3 8 4-4 4 4", "M7 4v16"}));
    }

    public final LineGlyph getArrowUpDown() {
        return (LineGlyph) ArrowUpDown.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Volume2_delegate$lambda$92() {
        return new LineGlyph("volume-2", CollectionsKt.listOf((Object[]) new String[]{"M11 4.702a.705.705 0 0 0-1.203-.498L6.413 7.587A1.4 1.4 0 0 1 5.416 8H3a1 1 0 0 0-1 1v6a1 1 0 0 0 1 1h2.416a1.4 1.4 0 0 1 .997.413l3.383 3.384A.705.705 0 0 0 11 19.298z", "M16 9a5 5 0 0 1 0 6", "M19.364 18.364a9 9 0 0 0 0-12.728"}));
    }

    public final LineGlyph getVolume2() {
        return (LineGlyph) Volume2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Send_delegate$lambda$93() {
        return new LineGlyph("send", CollectionsKt.listOf((Object[]) new String[]{"M14.536 21.686a.5.5 0 0 0 .937-.024l6.5-19a.496.496 0 0 0-.635-.635l-19 6.5a.5.5 0 0 0-.024.937l7.93 3.18a2 2 0 0 1 1.112 1.11z", "m21.854 2.147-10.94 10.939"}));
    }

    public final LineGlyph getSend() {
        return (LineGlyph) Send.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Video_delegate$lambda$94() {
        return new LineGlyph("video", CollectionsKt.listOf((Object[]) new String[]{"m16 13 5.223 3.482a.5.5 0 0 0 .777-.416V7.87a.5.5 0 0 0-.752-.432L16 10.5", "M4 6h10a2 2 0 0 1 2 2v8a2 2 0 0 1 -2 2h-10a2 2 0 0 1 -2 -2v-8a2 2 0 0 1 2 -2Z"}));
    }

    public final LineGlyph getVideo() {
        return (LineGlyph) Video.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Printer_delegate$lambda$95() {
        return new LineGlyph("printer", CollectionsKt.listOf((Object[]) new String[]{"M6 18H4a2 2 0 0 1-2-2v-5a2 2 0 0 1 2-2h16a2 2 0 0 1 2 2v5a2 2 0 0 1-2 2h-2", "M6 9V3a1 1 0 0 1 1-1h10a1 1 0 0 1 1 1v6", "M7 14h10a1 1 0 0 1 1 1v6a1 1 0 0 1 -1 1h-10a1 1 0 0 1 -1 -1v-6a1 1 0 0 1 1 -1Z"}));
    }

    public final LineGlyph getPrinter() {
        return (LineGlyph) Printer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Pointer_delegate$lambda$96() {
        return new LineGlyph("pointer", CollectionsKt.listOf((Object[]) new String[]{"M22 14a8 8 0 0 1-8 8", "M18 11v-1a2 2 0 0 0-2-2a2 2 0 0 0-2 2", "M14 10V9a2 2 0 0 0-2-2a2 2 0 0 0-2 2v1", "M10 9.5V4a2 2 0 0 0-2-2a2 2 0 0 0-2 2v10", "M18 11a2 2 0 1 1 4 0v3a8 8 0 0 1-8 8h-2c-2.8 0-4.5-.86-5.99-2.34l-3.6-3.6a2 2 0 0 1 2.83-2.82L7 15"}));
    }

    public final LineGlyph getPointer() {
        return (LineGlyph) Pointer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Eye_delegate$lambda$97() {
        return new LineGlyph("eye", CollectionsKt.listOf((Object[]) new String[]{"M2.062 12.348a1 1 0 0 1 0-.696 10.75 10.75 0 0 1 19.876 0 1 1 0 0 1 0 .696 10.75 10.75 0 0 1-19.876 0", "M9 12a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z"}));
    }

    public final LineGlyph getEye() {
        return (LineGlyph) Eye.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph EyeOff_delegate$lambda$98() {
        return new LineGlyph("eye-off", CollectionsKt.listOf((Object[]) new String[]{"M10.733 5.076a10.744 10.744 0 0 1 11.205 6.575 1 1 0 0 1 0 .696 10.747 10.747 0 0 1-1.444 2.49", "M14.084 14.158a3 3 0 0 1-4.242-4.242", "M17.479 17.499a10.75 10.75 0 0 1-15.417-5.151 1 1 0 0 1 0-.696 10.75 10.75 0 0 1 4.446-5.143", "m2 2 20 20"}));
    }

    public final LineGlyph getEyeOff() {
        return (LineGlyph) EyeOff.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Plus_delegate$lambda$99() {
        return new LineGlyph("plus", CollectionsKt.listOf((Object[]) new String[]{"M5 12h14", "M12 5v14"}));
    }

    public final LineGlyph getPlus() {
        return (LineGlyph) Plus.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph ArrowLeft_delegate$lambda$100() {
        return new LineGlyph("arrow-left", CollectionsKt.listOf((Object[]) new String[]{"m12 19-7-7 7-7", "M19 12H5"}));
    }

    public final LineGlyph getArrowLeft() {
        return (LineGlyph) ArrowLeft.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph ChevronRight_delegate$lambda$101() {
        return new LineGlyph("chevron-right", CollectionsKt.listOf("m9 18 6-6-6-6"));
    }

    public final LineGlyph getChevronRight() {
        return (LineGlyph) ChevronRight.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph ChevronDown_delegate$lambda$102() {
        return new LineGlyph("chevron-down", CollectionsKt.listOf("m6 9 6 6 6-6"));
    }

    public final LineGlyph getChevronDown() {
        return (LineGlyph) ChevronDown.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph EllipsisVertical_delegate$lambda$103() {
        return new LineGlyph("ellipsis-vertical", CollectionsKt.listOf((Object[]) new String[]{"M11 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z", "M11 5a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z", "M11 19a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z"}));
    }

    public final LineGlyph getEllipsisVertical() {
        return (LineGlyph) EllipsisVertical.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph X_delegate$lambda$104() {
        return new LineGlyph("x", CollectionsKt.listOf((Object[]) new String[]{"M18 6 6 18", "m6 6 12 12"}));
    }

    public final LineGlyph getX() {
        return (LineGlyph) X.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Menu_delegate$lambda$105() {
        return new LineGlyph("menu", CollectionsKt.listOf((Object[]) new String[]{"M4 5h16", "M4 12h16", "M4 19h16"}));
    }

    public final LineGlyph getMenu() {
        return (LineGlyph) Menu.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Monitor_delegate$lambda$106() {
        return new LineGlyph("monitor", CollectionsKt.listOf((Object[]) new String[]{"M4 3h16a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2Z", "M8 21L16 21", "M12 17L12 21"}));
    }

    public final LineGlyph getMonitor() {
        return (LineGlyph) Monitor.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Laptop_delegate$lambda$107() {
        return new LineGlyph("laptop", CollectionsKt.listOf((Object[]) new String[]{"M18 5a2 2 0 0 1 2 2v8.526a2 2 0 0 0 .212.897l1.068 2.127a1 1 0 0 1-.9 1.45H3.62a1 1 0 0 1-.9-1.45l1.068-2.127A2 2 0 0 0 4 15.526V7a2 2 0 0 1 2-2z", "M20.054 15.987H3.946"}));
    }

    public final LineGlyph getLaptop() {
        return (LineGlyph) Laptop.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph ArrowLeftRight_delegate$lambda$108() {
        return new LineGlyph("arrow-left-right", CollectionsKt.listOf((Object[]) new String[]{"M8 3 4 7l4 4", "M4 7h16", "m16 21 4-4-4-4", "M20 17H4"}));
    }

    public final LineGlyph getArrowLeftRight() {
        return (LineGlyph) ArrowLeftRight.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph HardDrive_delegate$lambda$109() {
        return new LineGlyph("hard-drive", CollectionsKt.listOf((Object[]) new String[]{"M10 16h.01", "M2.212 11.577a2 2 0 0 0-.212.896V18a2 2 0 0 0 2 2h16a2 2 0 0 0 2-2v-5.527a2 2 0 0 0-.212-.896L18.55 5.11A2 2 0 0 0 16.76 4H7.24a2 2 0 0 0-1.79 1.11z", "M21.946 12.013H2.054", "M6 16h.01"}));
    }

    public final LineGlyph getHardDrive() {
        return (LineGlyph) HardDrive.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph ScanSearch_delegate$lambda$110() {
        return new LineGlyph("scan-search", CollectionsKt.listOf((Object[]) new String[]{"M3 7V5a2 2 0 0 1 2-2h2", "M17 3h2a2 2 0 0 1 2 2v2", "M21 17v2a2 2 0 0 1-2 2h-2", "M7 21H5a2 2 0 0 1-2-2v-2", "M9 12a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z", "m16 16-1.9-1.9"}));
    }

    public final LineGlyph getScanSearch() {
        return (LineGlyph) ScanSearch.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph UserRoundCheck_delegate$lambda$111() {
        return new LineGlyph("user-round-check", CollectionsKt.listOf((Object[]) new String[]{"M2 21a8 8 0 0 1 13.292-6", "M5 8a5 5 0 1 0 10 0a5 5 0 1 0 -10 0Z", "m16 19 2 2 4-4"}));
    }

    public final LineGlyph getUserRoundCheck() {
        return (LineGlyph) UserRoundCheck.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph LoaderCircle_delegate$lambda$112() {
        return new LineGlyph("loader-circle", CollectionsKt.listOf("M21 12a9 9 0 1 1-6.219-8.56"));
    }

    public final LineGlyph getLoaderCircle() {
        return (LineGlyph) LoaderCircle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph WandSparkles_delegate$lambda$113() {
        return new LineGlyph("wand-sparkles", CollectionsKt.listOf((Object[]) new String[]{"m21.64 3.64-1.28-1.28a1.21 1.21 0 0 0-1.72 0L2.36 18.64a1.21 1.21 0 0 0 0 1.72l1.28 1.28a1.2 1.2 0 0 0 1.72 0L21.64 5.36a1.2 1.2 0 0 0 0-1.72", "m14 7 3 3", "M5 6v4", "M19 14v4", "M10 2v2", "M7 8H3", "M21 16h-4", "M11 3H9"}));
    }

    public final LineGlyph getWandSparkles() {
        return (LineGlyph) WandSparkles.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Plug_delegate$lambda$114() {
        return new LineGlyph("plug", CollectionsKt.listOf((Object[]) new String[]{"M12 22v-5", "M15 8V2", "M17 8a1 1 0 0 1 1 1v4a4 4 0 0 1-4 4h-4a4 4 0 0 1-4-4V9a1 1 0 0 1 1-1z", "M9 8V2"}));
    }

    public final LineGlyph getPlug() {
        return (LineGlyph) Plug.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph QrCode_delegate$lambda$115() {
        return new LineGlyph("qr-code", CollectionsKt.listOf((Object[]) new String[]{"M4 3h3a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-3a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z", "M17 3h3a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-3a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z", "M4 16h3a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-3a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z", "M21 16h-3a2 2 0 0 0-2 2v3", "M21 21v.01", "M12 7v3a2 2 0 0 1-2 2H7", "M3 12h.01", "M12 3h.01", "M12 16v.01", "M16 12h1", "M21 12v.01", "M12 21v-1"}));
    }

    public final LineGlyph getQrCode() {
        return (LineGlyph) QrCode.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph RotateCcw_delegate$lambda$116() {
        return new LineGlyph("rotate-ccw", CollectionsKt.listOf((Object[]) new String[]{"M3 12a9 9 0 1 0 9-9 9.75 9.75 0 0 0-6.74 2.74L3 8", "M3 3v5h5"}));
    }

    public final LineGlyph getRotateCcw() {
        return (LineGlyph) RotateCcw.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph CirclePlay_delegate$lambda$117() {
        return new LineGlyph("circle-play", CollectionsKt.listOf((Object[]) new String[]{"M9 9.003a1 1 0 0 1 1.517-.859l4.997 2.997a1 1 0 0 1 0 1.718l-4.997 2.997A1 1 0 0 1 9 14.996z", "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z"}));
    }

    public final LineGlyph getCirclePlay() {
        return (LineGlyph) CirclePlay.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Power_delegate$lambda$118() {
        return new LineGlyph("power", CollectionsKt.listOf((Object[]) new String[]{"M12 2v10", "M18.4 6.6a9 9 0 1 1-12.77.04"}));
    }

    public final LineGlyph getPower() {
        return (LineGlyph) Power.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Gift_delegate$lambda$119() {
        return new LineGlyph("gift", CollectionsKt.listOf((Object[]) new String[]{"M12 7v14", "M20 11v8a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2v-8", "M7.5 7a1 1 0 0 1 0-5A4.8 8 0 0 1 12 7a4.8 8 0 0 1 4.5-5 1 1 0 0 1 0 5", "M4 7h16a1 1 0 0 1 1 1v2a1 1 0 0 1 -1 1h-16a1 1 0 0 1 -1 -1v-2a1 1 0 0 1 1 -1Z"}));
    }

    public final LineGlyph getGift() {
        return (LineGlyph) Gift.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Key_delegate$lambda$120() {
        return new LineGlyph("key", CollectionsKt.listOf((Object[]) new String[]{"m2 21 9.6-9.6", "m7.5 15.5 2.3 2.3a1 1 0 0 1 0 1.4l-2.1 2.1a1 1 0 0 1-1.4 0L4 19", "M10 7.5a5.5 5.5 0 1 0 11 0a5.5 5.5 0 1 0 -11 0Z"}));
    }

    public final LineGlyph getKey() {
        return (LineGlyph) Key.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph MonitorSmartphone_delegate$lambda$121() {
        return new LineGlyph("monitor-smartphone", CollectionsKt.listOf((Object[]) new String[]{"M18 8V6a2 2 0 0 0-2-2H4a2 2 0 0 0-2 2v7a2 2 0 0 0 2 2h8", "M10 19v-3.96 3.15", "M7 19h5", "M18 12h2a2 2 0 0 1 2 2v6a2 2 0 0 1 -2 2h-2a2 2 0 0 1 -2 -2v-6a2 2 0 0 1 2 -2Z"}));
    }

    public final LineGlyph getMonitorSmartphone() {
        return (LineGlyph) MonitorSmartphone.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph SquareTerminal_delegate$lambda$122() {
        return new LineGlyph("square-terminal", CollectionsKt.listOf((Object[]) new String[]{"m7 11 2-2-2-2", "M11 13h4", "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z"}));
    }

    public final LineGlyph getSquareTerminal() {
        return (LineGlyph) SquareTerminal.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Radar_delegate$lambda$123() {
        return new LineGlyph("radar", CollectionsKt.listOf((Object[]) new String[]{"M19.07 4.93A10 10 0 0 0 6.99 3.34", "M4 6h.01", "M2.29 9.62A10 10 0 1 0 21.31 8.35", "M16.24 7.76A6 6 0 1 0 8.23 16.67", "M12 18h.01", "M17.99 11.66A6 6 0 0 1 15.77 16.67", "M10 12a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z", "m13.41 10.59 5.66-5.66"}));
    }

    public final LineGlyph getRadar() {
        return (LineGlyph) Radar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph Fingerprint_delegate$lambda$124() {
        return new LineGlyph("fingerprint", CollectionsKt.listOf((Object[]) new String[]{"M12 10a2 2 0 0 0-2 2c0 1.02-.1 2.51-.26 4", "M14 13.12c0 2.38 0 6.38-1 8.88", "M17.29 21.02c.12-.6.43-2.3.5-3.02", "M2 12a10 10 0 0 1 18-6", "M2 16h.01", "M21.8 16c.2-2 .131-5.354 0-6", "M5 19.5C5.5 18 6 15 6 12a6 6 0 0 1 .34-2", "M8.65 22c.21-.66.45-1.32.57-2", "M9 6.8a6 6 0 0 1 9 5.2v2"}));
    }

    public final LineGlyph getFingerprint() {
        return (LineGlyph) Fingerprint.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineGlyph CalendarCheck_delegate$lambda$125() {
        return new LineGlyph("calendar-check", CollectionsKt.listOf((Object[]) new String[]{"M8 2v3", "M16 2v3", "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z", "M3 9h18", "m9 15 2 2 4-4"}));
    }

    public final LineGlyph getCalendarCheck() {
        return (LineGlyph) CalendarCheck.getValue();
    }
}
