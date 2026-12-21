package com.mibot.cap.phone.shell;

import android.app.ActivityOptions;
import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import android.view.Display;
import android.view.InputEvent;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.shell.DevtoolsSocket;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.AppCopies;
import com.mibot.core.uistate.PressKeys;
import com.mibot.shell.IMikaShell;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ShellService.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000ä\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\b\u0007\u0018\u0000 £\u00022\u00020\u0001:\u0006¡\u0002¢\u0002£\u0002B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0003H\u0016J0\u0010-\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u001fH\u0002J\u0010\u0010:\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u0003H\u0002J\u0017\u0010<\u001a\u0004\u0018\u00010\u00032\u0006\u0010;\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010=J\u0010\u0010>\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u0003H\u0002J\u0010\u0010?\u001a\u00020@2\u0006\u0010;\u001a\u00020\u0003H\u0016J\b\u0010A\u001a\u00020@H\u0002J\b\u0010B\u001a\u00020@H\u0003J\u0018\u0010C\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!H\u0016J \u0010E\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u0003H\u0002J \u0010J\u001a\u00020\u001f2\u0006\u0010K\u001a\u00020L2\u0006\u0010F\u001a\u00020\u00032\u0006\u0010M\u001a\u00020NH\u0002J\u001a\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u0003H\u0003J/\u0010Q\u001a\u00020\u001f2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020!0S2\u0006\u0010;\u001a\u00020\u00032\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010TJ'\u0010U\u001a\u00020\u001f2\u0006\u0010V\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020!2\b\u0010F\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010WJ\u0018\u0010X\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!H\u0016J \u0010Y\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u0003H\u0002J(\u0010Z\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u001fH\u0016J\n\u0010\\\u001a\u0004\u0018\u00010NH\u0016J\u0010\u0010]\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010^H\u0003J\u0016\u0010`\u001a\b\u0012\u0004\u0012\u00020!0^2\u0006\u0010a\u001a\u00020!H\u0002J.\u0010b\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\b\u0010c\u001a\u0004\u0018\u00010!2\b\u0010d\u001a\u0004\u0018\u00010!2\b\u0010D\u001a\u0004\u0018\u00010!H\u0016J \u0010e\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!2\u0006\u0010f\u001a\u00020!H\u0016J\"\u0010g\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\u0006\u0010h\u001a\u00020P2\b\u0010i\u001a\u0004\u0018\u00010jH\u0016J\u0018\u0010k\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\u0006\u0010h\u001a\u00020PH\u0002J.\u0010l\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!05\u0018\u00010^2\u0006\u0010h\u001a\u00020P2\b\u0010m\u001a\u0004\u0018\u00010!H\u0002J\u0016\u0010n\u001a\b\u0012\u0004\u0012\u00020!0^2\u0006\u0010V\u001a\u00020\u001aH\u0002J!\u0010o\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020!2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010pJ\u0016\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001a0^2\u0006\u0010;\u001a\u00020\u0003H\u0002J\u000e\u0010r\u001a\b\u0012\u0004\u0012\u00020\u001a0^H\u0002J\u0012\u0010V\u001a\u0004\u0018\u00010\u001a2\u0006\u0010s\u001a\u00020\u0003H\u0002J\u0010\u0010t\u001a\u00020\u00032\u0006\u0010s\u001a\u00020\u0003H\u0016J\u0010\u0010u\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!H\u0016J\u0018\u0010v\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u0003H\u0016J\u0012\u0010w\u001a\u0004\u0018\u00010!2\u0006\u0010s\u001a\u00020\u0003H\u0016J\u0010\u0010x\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u0003H\u0016J\u0012\u0010y\u001a\u0004\u0018\u00010!2\u0006\u0010;\u001a\u00020\u0003H\u0016J\u0018\u0010z\u001a\u00020\u001f2\u0006\u0010s\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u0003H\u0016J8\u0010|\u001a\u0004\u0018\u00010N2\u0006\u0010;\u001a\u00020\u00032\u000e\u0010}\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010~2\u000e\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010~H\u0016¢\u0006\u0003\u0010\u0080\u0001J8\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0006\u0010;\u001a\u00020\u00032\u000e\u0010}\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010~2\u000e\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010~H\u0002¢\u0006\u0003\u0010\u0083\u0001J'\u0010\u0084\u0001\u001a\u00020N2\u0006\u0010;\u001a\u00020\u00032\b\u0010\u0085\u0001\u001a\u00030\u0082\u00012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0002J\u0019\u0010\u0088\u0001\u001a\u00020@2\u0006\u0010s\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u0003H\u0002J2\u0010\u0089\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008b\u0001\u001a\u00020\u001a2\u001d\u0010\u008c\u0001\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020!0\u008e\u0001\u0018\u00010\u008d\u0001H\u0002J8\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u001f2\u0006\u0010V\u001a\u00020\u001a2\u001d\u0010\u008c\u0001\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020!0\u008e\u0001\u0018\u00010\u008d\u0001H\u0002¢\u0006\u0003\u0010\u0094\u0001J\u001f\u0010\u0095\u0001\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020!0\u008e\u0001\u0018\u00010\u008d\u0001H\u0002J\u0013\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u0098\u0001\u001a\u00020\u001aH\u0002J \u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u009a\u00010^2\u000e\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00030\u008e\u0001H\u0002J\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0087\u00012\u000e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00030\u008e\u0001H\u0002J\u0019\u0010\u009e\u0001\u001a\u00020@2\u000e\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00030\u008e\u0001H\u0002J\u0019\u0010\u009f\u0001\u001a\u00020\u001f2\u0006\u0010s\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u0003H\u0002J\u0011\u0010 \u0001\u001a\u00020\u001f2\u0006\u0010s\u001a\u00020\u0003H\u0002J\u001f\u0010¡\u0001\u001a\u00020\u001f2\u0014\u0010¢\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020@0£\u0001H\u0003J-\u0010¤\u0001\u001a\u00020@2\u0007\u0010¥\u0001\u001a\u00020\u001a2\u0007\u0010¦\u0001\u001a\u00020!2\u0007\u0010§\u0001\u001a\u00020\u001a2\u0007\u0010¨\u0001\u001a\u00020\u001fH\u0003J\u001f\u0010©\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0^2\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u0003H\u0002J!\u0010ª\u0001\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u0003H\u0002J\u0019\u0010«\u0001\u001a\u00020@2\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u0003H\u0002J\u0012\u0010±\u0001\u001a\u00020\u00032\u0007\u0010²\u0001\u001a\u00020\u0003H\u0016J\u0015\u0010³\u0001\u001a\u0004\u0018\u00010N2\b\u0010´\u0001\u001a\u00030µ\u0001H\u0016J\u0011\u0010¶\u0001\u001a\u00020\u00032\u0006\u0010s\u001a\u00020\u0003H\u0016J\u0010\u0010·\u0001\u001a\t\u0012\u0005\u0012\u00030¸\u00010^H\u0002J\u001a\u0010¹\u0001\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u00032\u0007\u0010º\u0001\u001a\u00020\u0003H\u0016J\u001a\u0010»\u0001\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\u0007\u0010º\u0001\u001a\u00020\u0003H\u0016J)\u0010¼\u0001\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\u0006\u0010s\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!2\u0006\u0010f\u001a\u00020!H\u0017J\u000b\u0010½\u0001\u001a\u0004\u0018\u00010!H\u0016J\u0013\u0010¾\u0001\u001a\u0004\u0018\u00010!2\u0006\u0010F\u001a\u00020\u0003H\u0016J\u0011\u0010¿\u0001\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020!H\u0016J#\u0010À\u0001\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u00032\u0007\u0010Á\u0001\u001a\u00020\u00032\u0007\u0010Â\u0001\u001a\u00020\u0003H\u0016J/\u0010Ã\u0001\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u00032\b\u0010Ä\u0001\u001a\u00030Å\u00012\b\u0010Æ\u0001\u001a\u00030Å\u00012\b\u0010Ç\u0001\u001a\u00030È\u0001H\u0016J6\u0010É\u0001\u001a\u00020\u001f2\b\u0010Ê\u0001\u001a\u00030Ë\u00012\b\u0010Ì\u0001\u001a\u00030Ë\u00012\u0006\u0010;\u001a\u00020\u00032\u000e\u0010Í\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0Î\u0001H\u0082\bJ\u0019\u0010Ï\u0001\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020!2\u0006\u0010\u0012\u001a\u00020\u001fH\u0016J!\u0010Ð\u0001\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u001fH\u0016J*\u0010Ñ\u0001\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020!2\t\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u001fH\u0002¢\u0006\u0003\u0010Ó\u0001J\u0007\u0010Ô\u0001\u001a\u00020@J\u001b\u0010Õ\u0001\u001a\u00020\u001f2\u0007\u0010Ö\u0001\u001a\u00020!2\u0007\u0010×\u0001\u001a\u00020!H\u0002JD\u0010Ø\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!052\u0007\u0010Ù\u0001\u001a\u00020!2\u0006\u0010D\u001a\u00020!2\t\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00032\u000b\b\u0002\u0010×\u0001\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0003\u0010Ú\u0001J\u0018\u0010Û\u0001\u001a\u0004\u0018\u00010\u00032\u0006\u0010F\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010=J\u0013\u0010Ü\u0001\u001a\u0004\u0018\u00010!2\u0006\u0010D\u001a\u00020!H\u0016J\u001b\u0010Ý\u0001\u001a\u0004\u0018\u00010!2\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u0003H\u0016J$\u0010Þ\u0001\u001a\u0004\u0018\u00010!2\u0006\u0010D\u001a\u00020!2\t\u0010Ò\u0001\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0003\u0010ß\u0001J\u001a\u0010à\u0001\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020!2\u0007\u0010×\u0001\u001a\u00020!H\u0016J\"\u0010á\u0001\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u00032\u0007\u0010×\u0001\u001a\u00020!H\u0016J+\u0010Þ\u0001\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020!2\t\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00032\u0007\u0010×\u0001\u001a\u00020!H\u0002¢\u0006\u0003\u0010â\u0001J\u0019\u0010ã\u0001\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020!2\u0006\u0010F\u001a\u00020\u0003H\u0016J\u0011\u0010ä\u0001\u001a\u00020\u00032\u0006\u0010f\u001a\u00020!H\u0016J\t\u0010å\u0001\u001a\u00020\u001fH\u0016J\u000b\u0010æ\u0001\u001a\u0004\u0018\u00010!H\u0016J\u001b\u0010ç\u0001\u001a\u00020\u001f2\u0007\u0010è\u0001\u001a\u00020!2\u0007\u0010é\u0001\u001a\u00020!H\u0016J\u0015\u0010ê\u0001\u001a\u00030ë\u00012\t\u0010é\u0001\u001a\u0004\u0018\u00010!H\u0002J\t\u0010ì\u0001\u001a\u00020\u001fH\u0002J\u0012\u0010í\u0001\u001a\u00020\u001d2\u0007\u0010î\u0001\u001a\u00020\u001dH\u0002J\u0012\u0010ï\u0001\u001a\u00020\u001d2\u0007\u0010î\u0001\u001a\u00020\u001dH\u0002J1\u0010ð\u0001\u001a\u00020\u001f2\u0007\u0010ñ\u0001\u001a\u00020\u00032\b\u0010ò\u0001\u001a\u00030ó\u00012\n\u0010ô\u0001\u001a\u0005\u0018\u00010ó\u00012\u0007\u0010õ\u0001\u001a\u00020\u0003H\u0016J\n\u0010ö\u0001\u001a\u00030Å\u0001H\u0016J\u001a\u0010÷\u0001\u001a\u00020N2\u0006\u0010;\u001a\u00020\u00032\u0007\u0010ø\u0001\u001a\u00020!H\u0016J\u0012\u0010ù\u0001\u001a\u00020N2\u0007\u0010ø\u0001\u001a\u00020!H\u0016J\u0012\u0010ÿ\u0001\u001a\u00020@2\u0007\u0010õ\u0001\u001a\u00020\u0003H\u0016J\t\u0010\u0085\u0002\u001a\u00020\u001fH\u0016J\t\u0010\u0086\u0002\u001a\u00020\u001fH\u0016J\t\u0010\u0087\u0002\u001a\u00020\u001fH\u0016J\u001c\u0010\u0088\u0002\u001a\u00020\u001f2\u0007\u0010\u0089\u0002\u001a\u00020\u00032\b\u0010\u008a\u0002\u001a\u00030\u008b\u0002H\u0016J\u001b\u0010\u008c\u0002\u001a\u00020N2\u0007\u0010ñ\u0001\u001a\u00020\u00032\u0007\u0010\u008d\u0002\u001a\u00020!H\u0002J\"\u0010\u008e\u0002\u001a\u00020N2\u0007\u0010ø\u0001\u001a\u00020!2\b\u0010;\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0003\u0010\u008f\u0002J\u0015\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u0091\u00022\u0007\u0010\u0092\u0002\u001a\u00020!H\u0016J\t\u0010\u0093\u0002\u001a\u00020@H\u0016J\t\u0010\u0094\u0002\u001a\u00020@H\u0016J\u0011\u0010\u0095\u0002\u001a\u00020@2\u0006\u0010;\u001a\u00020\u0003H\u0003J\u0011\u0010\u0096\u0002\u001a\u00020@2\u0006\u0010;\u001a\u00020\u0003H\u0003J&\u0010\u0097\u0002\u001a\u00020\u001f2\b\u0010\u0098\u0002\u001a\u00030Ë\u00012\u0006\u0010;\u001a\u00020\u00032\t\b\u0002\u0010\u0099\u0002\u001a\u00020\u001fH\u0003J$\u0010\u009a\u0002\u001a\u00020\u001f2\b\u0010\u0098\u0002\u001a\u00030Ë\u00012\u0006\u0010;\u001a\u00020\u00032\u0007\u0010\u009b\u0002\u001a\u00020\u0003H\u0003J\t\u0010\u009c\u0002\u001a\u00020\u001aH\u0003J$\u0010\u008e\u0002\u001a\u00020\u00032\u0013\u0010\u009d\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020!0~\"\u00020!H\u0002¢\u0006\u0003\u0010\u009e\u0002J0\u0010\u009f\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!052\u0013\u0010\u009d\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020!0~\"\u00020!H\u0002¢\u0006\u0003\u0010 \u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u001b\u0010/\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010&\u001a\u0004\b1\u00102R)\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u000206\u0018\u0001058CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010&\u001a\u0004\b7\u00108R\u001d\u0010G\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010&\u001a\u0004\bH\u0010$R*\u0010{\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!0\u000bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!`\rX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020!0\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0092\u0001\u0010&\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010¬\u0001\u001a\u00030\u00ad\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b°\u0001\u0010&\u001a\u0006\b®\u0001\u0010¯\u0001R.\u0010ú\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020@\u0018\u00010£\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bû\u0001\u0010ü\u0001\"\u0006\bý\u0001\u0010þ\u0001R \u0010\u0080\u0002\u001a\u00030\u0081\u00028BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0002\u0010&\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002¨\u0006¤\u0002²\u0006\u0019\u0010¥\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0005\u0012\u00030¦\u00020\u008d\u0001X\u008a\u0084\u0002"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellService;", "Lcom/mibot/shell/IMikaShell$Stub;", "allowedUid", "", "stateDir", "Ljava/io/File;", "<init>", "(ILjava/io/File;)V", "context", "Landroid/content/Context;", "displays", "Ljava/util/HashMap;", "Landroid/hardware/display/VirtualDisplay;", "Lkotlin/collections/HashMap;", "orientationWatch", "Lcom/mibot/cap/phone/shell/DisplayOrientationWatch;", "requestedOrientations", "Ljava/util/concurrent/ConcurrentHashMap;", "muted", "Lcom/mibot/cap/phone/shell/AudioMuteLedger;", "myUser", "displayManager", "Landroid/hardware/display/DisplayManager;", "clipboard", "Lcom/mibot/cap/phone/shell/ShellClipboard;", "clipLock", "", "launchLock", "savedClip", "Landroid/content/ClipData;", "clipSaved", "", "ourText", "", "taskManager", "getTaskManager", "()Ljava/lang/Object;", "taskManager$delegate", "Lkotlin/Lazy;", "createDisplay", "surface", "Landroid/view/Surface;", "width", "height", "dpi", "createVirtualDisplay", "trusted", "awake", "Lcom/mibot/cap/phone/shell/DisplayAwake;", "getAwake", "()Lcom/mibot/cap/phone/shell/DisplayAwake;", "awake$delegate", "userActivity", "Lkotlin/Pair;", "Ljava/lang/reflect/Method;", "getUserActivity", "()Lkotlin/Pair;", "userActivity$delegate", "pokeDisplay", "displayId", "displayGroup", "(I)Ljava/lang/Integer;", "ownDisplay", "releaseDisplay", "", "ensureOrientationWatch", "syncDisplayOrientations", "startApp", "packageName", RootControl.KEY_START, "userId", "launcherApps", "getLauncherApps", "launcherApps$delegate", "startAsLauncher", "component", "Landroid/content/ComponentName;", "options", "Landroid/os/Bundle;", "launchIntent", "Landroid/content/Intent;", "onOtherOwnDisplay", "packages", "", "(Ljava/util/Collection;ILjava/lang/Integer;)Z", "isCopy", MainScreenWatch.KEY_TASK, "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Integer;)Z", "restartApp", "restart", "startAppInUser", "cold", "appCopyUsers", ShellService.KEY_COPY_USERS, "", "Lcom/mibot/core/uistate/AppCopies$User;", "flagNames", "s", "startView", "action", "uri", "startShare", "text", "startSystemAction", "intent", "asMika", "Landroid/app/PendingIntent;", "startOwnPage", "activitiesFor", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "packagesOf", "inUseOnMainScreen", "(Ljava/lang/String;Ljava/lang/Integer;)Z", "tasksOn", "allTasks", "taskId", "displayOfTask", "displayOfPackage", "displayOfPackageInUser", "packageOfTask", "topTaskId", "topActivity", "moveTask", AppsAfterTask.KEY_KEPT, "finishDisplay", "keep", "", AppAfterTask.CLOSE, "(I[Ljava/lang/String;[Ljava/lang/String;)Landroid/os/Bundle;", "sortAndMove", "Lcom/mibot/cap/phone/shell/ShellService$Sorting;", "(I[Ljava/lang/String;[Ljava/lang/String;)Lcom/mibot/cap/phone/shell/ShellService$Sorting;", "closeOut", "sorting", "settled", "Lcom/mibot/cap/phone/shell/SettleBehind$Plan$Done;", "sendBackToClose", "afterTaskRow", "Lcom/mibot/cap/phone/shell/AppsAfterTask$Task;", "t", "playing", "", "", "ownPackages", "getOwnPackages", "()Ljava/util/Set;", "ownPackages$delegate", "playingIn", "(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Boolean;", "playingUids", "keepBehind", "Lcom/mibot/cap/phone/shell/ShellService$Behind;", "row", "seenOnMain", "Lcom/mibot/cap/phone/shell/SettleBehind$Seen;", "ids", "settleBehind", "moved", "sendToBack", "moveRoot", "removeTask", "transact", "build", "Lkotlin/Function1;", "wctCall", "wct", "method", HelperHandoff.KEY_TOKEN, "flag", "keptOnMain", "resumeKept", "dropKept", "mainWatch", "Lcom/mibot/cap/phone/shell/MainScreenWatch;", "getMainWatch", "()Lcom/mibot/cap/phone/shell/MainScreenWatch;", "mainWatch$delegate", "watchMainScreen", "windowMs", "mainArrivals", "sinceUptimeMs", "", "userOfTask", "taskRows", "Lcom/mibot/cap/phone/shell/MainScreenLog$Task;", "injectKey", "keyCode", "injectCtrlKey", "injectAsciiText", "listUsers", "listPackages", "isSystemPackage", "injectTap", "x", "y", "injectStroke", "xs", "", "ys", "times", "", "injectPair", "down", "Landroid/view/InputEvent;", "up", "fallback", "Lkotlin/Function0;", "setAudioMuted", "setAudioMutedInUser", "audioMuted", "user", "(Ljava/lang/String;Ljava/lang/Integer;Z)Z", "recoverMuted", "writeRecorded", "key", "mode", "appops", "verb", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lkotlin/Pair;", "otherUser", "getAudioMode", "getAudioModeInUser", "audioMode", "(Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "setAudioMode", "setAudioModeInUser", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Z", "visibleOnMainScreen", "setClipText", "restoreClip", "savedClipText", "restoreClipText", "original", "ours", "nowState", "Lcom/mibot/cap/phone/shell/ShellClip$Now;", "canReadClipboard", "suppressOverlay", "clip", "markSensitive", "onTransact", "code", "data", "Landroid/os/Parcel;", "reply", "flags", "identity", "runSystemCommand", DshToolRegistry.COMMAND_TOOL, "runCommand", "onRestoreWish", "getOnRestoreWish", "()Lkotlin/jvm/functions/Function1;", "setOnRestoreWish", "(Lkotlin/jvm/functions/Function1;)V", "setRestoreWish", "deviceUnlock", "Lcom/mibot/cap/phone/shell/DeviceUnlockInput;", "getDeviceUnlock", "()Lcom/mibot/cap/phone/shell/DeviceUnlockInput;", "deviceUnlock$delegate", "wakeDevice", "dismissDeviceKeyguard", "revealDeviceCredential", "enterDeviceCredential", "kind", "credential", "", "commandResult", "output", "exec", "(Ljava/lang/String;Ljava/lang/Integer;)Landroid/os/Bundle;", "openDevtoolsSocket", "Landroid/os/ParcelFileDescriptor;", HintConstants.AUTOFILL_HINT_NAME, "releaseAll", "destroy", "setFullscreenWindowingMode", "setImePolicy", "inject", NotificationCompat.CATEGORY_EVENT, "waitForFinish", "injectTo", "targetUid", "inputManager", "cmd", "([Ljava/lang/String;)I", "sh", "([Ljava/lang/String;)Lkotlin/Pair;", "Sorting", "Behind", "Companion", "app_githubDebug", "dumped", "Lcom/mibot/core/uistate/AppCopies$Dumped;"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellService extends IMikaShell.Stub {
    private static final int ACTIVITY_TYPE_STANDARD = 1;
    private static final int ACTIVITY_TYPE_UNDEFINED = 0;
    public static final int CLIP_FAILED = 2;
    private static final String CLIP_LABEL = "Omega";
    public static final int CLIP_SET = 0;
    public static final int CLIP_UNREADABLE = 1;
    private static final long CMD_TIMEOUT_S = 10;
    private static final int COMMAND_OUTPUT_MAX = 65536;
    private static final String EXTRA_IS_SENSITIVE = "android.content.extra.IS_SENSITIVE";
    private static final String EXTRA_SUPPRESS_CLIPBOARD_OVERLAY = "com.android.systemui.SUPPRESS_CLIPBOARD_OVERLAY";
    private static final int FLAG_ALWAYS_UNLOCKED = 4096;
    private static final int FLAG_DESTROY_CONTENT_ON_REMOVAL = 256;
    private static final int FLAG_OWN_CONTENT_ONLY = 8;
    private static final int FLAG_OWN_DISPLAY_GROUP = 2048;
    private static final int FLAG_OWN_FOCUS = 16384;
    private static final int FLAG_PUBLIC = 1;
    private static final int FLAG_ROTATES_WITH_CONTENT = 128;
    private static final int FLAG_STEAL_TOP_FOCUS_DISABLED = 65536;
    private static final int FLAG_SUPPORTS_TOUCH = 64;
    private static final int FLAG_TOUCH_FEEDBACK_DISABLED = 8192;
    private static final int FLAG_TRUSTED = 1024;
    private static final int IME_POLICY = 0;
    private static final int INJECT_MODE_ASYNC = 0;
    private static final int INJECT_MODE_WAIT_FOR_FINISH = 2;
    private static final int INJECT_MODE_WAIT_FOR_RESULT = 1;
    public static final String KEY_COPY_SUMMARY = "summary";
    public static final String KEY_COPY_USERS = "users";
    private static final int MAX_TASKS = 100;
    private static final String OPSTR_READ_CLIPBOARD = "android:read_clipboard";
    private static final int PER_USER_RANGE = 100000;
    private static final int PROFILE_API_VISIBILITY_HIDDEN = 1;
    private static final long READER_JOIN_MS = 1000;
    private static final String READ_CLIPBOARD_IN_BACKGROUND = "android.permission.READ_CLIPBOARD_IN_BACKGROUND";
    public static final int START_ERROR = 3;
    public static final int START_INVALID_LINK = 6;
    public static final int START_IN_USE_BY_OTHER = 7;
    public static final int START_IN_USE_ON_MAIN = 1;
    public static final int START_NOT_FOUND = 2;
    public static final int START_OK = 0;
    public static final int START_OK_COLD_IGNORED = 4;
    public static final int START_UNRESOLVED = 5;
    public static final int START_USER_NOT_ALLOWED = 8;
    private static final long STROKE_MAX_MS = 10000;
    private static final int STROKE_MAX_POINTS = 1024;
    private static final String TAG = "MikaShell";
    private static final long TAP_MS = 50;
    private static final int USER_CURRENT = -2;
    private static final int VIRTUAL_KEYBOARD = -1;
    private final int allowedUid;

    /* JADX INFO: renamed from: awake$delegate, reason: from kotlin metadata */
    private final Lazy awake;
    private final Object clipLock;
    private boolean clipSaved;
    private final ShellClipboard clipboard;
    private final Context context;

    /* JADX INFO: renamed from: deviceUnlock$delegate, reason: from kotlin metadata */
    private final Lazy deviceUnlock;
    private final DisplayManager displayManager;
    private final HashMap<Integer, VirtualDisplay> displays;
    private final HashMap<Integer, String> kept;
    private final Object launchLock;

    /* JADX INFO: renamed from: launcherApps$delegate, reason: from kotlin metadata */
    private final Lazy launcherApps;

    /* JADX INFO: renamed from: mainWatch$delegate, reason: from kotlin metadata */
    private final Lazy mainWatch;
    private final AudioMuteLedger muted;
    private final int myUser;
    private volatile Function1<? super Integer, Unit> onRestoreWish;
    private DisplayOrientationWatch orientationWatch;
    private String ourText;

    /* JADX INFO: renamed from: ownPackages$delegate, reason: from kotlin metadata */
    private final Lazy ownPackages;
    private final ConcurrentHashMap<Integer, Integer> requestedOrientations;
    private ClipData savedClip;

    /* JADX INFO: renamed from: taskManager$delegate, reason: from kotlin metadata */
    private final Lazy taskManager;

    /* JADX INFO: renamed from: userActivity$delegate, reason: from kotlin metadata */
    private final Lazy userActivity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex MODE_RE = new Regex("[a-z_]+");
    private static final Lazy<Class<?>> TASK_INFO$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda26
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ShellService.TASK_INFO_delegate$lambda$254();
        }
    });
    private static final Lazy<Class<?>> WCT$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda27
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ShellService.WCT_delegate$lambda$255();
        }
    });

    /* JADX INFO: compiled from: ShellService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[ColdStart.values().length];
            try {
                iArr[ColdStart.IN_USE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ColdStart.WARM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ColdStart.RESTART.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Behind.values().length];
            try {
                iArr2[Behind.OK.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[Behind.HIDDEN.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[Behind.UNSUPPORTED.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ShellClip.Read.values().length];
            try {
                iArr3[ShellClip.Read.Unreadable.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr3[ShellClip.Read.Empty.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr3[ShellClip.Read.Has.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[ShellClip.Restore.values().length];
            try {
                iArr4[ShellClip.Restore.PutBack.ordinal()] = 1;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr4[ShellClip.Restore.Clear.ordinal()] = 2;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr4[ShellClip.Restore.Leave.ordinal()] = 3;
            } catch (NoSuchFieldError e12) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public /* synthetic */ ShellService(int i, File file, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? new File("/data/local/tmp") : file);
    }

    public ShellService(int allowedUid, File stateDir) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(stateDir, "stateDir");
        this.allowedUid = allowedUid;
        this.context = ShellContext.INSTANCE.create();
        this.displays = new HashMap<>();
        this.requestedOrientations = new ConcurrentHashMap<>();
        this.muted = new AudioMuteLedger(new File(stateDir, "mika_audio_mute_" + this.allowedUid));
        this.myUser = this.allowedUid / 100000;
        Constructor $this$displayManager_u24lambda_u240 = DisplayManager.class.getDeclaredConstructor(Context.class);
        $this$displayManager_u24lambda_u240.setAccessible(true);
        Object objNewInstance = $this$displayManager_u24lambda_u240.newInstance(this.context);
        Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
        this.displayManager = (DisplayManager) objNewInstance;
        this.clipboard = new ShellClipboard(this.context);
        this.clipLock = new Object();
        this.launchLock = new Object();
        this.taskManager = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.taskManager_delegate$lambda$1();
            }
        });
        this.awake = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.awake_delegate$lambda$7(this.f$0);
            }
        });
        this.userActivity = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.userActivity_delegate$lambda$10(this.f$0);
            }
        });
        this.launcherApps = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.launcherApps_delegate$lambda$37(this.f$0);
            }
        });
        this.kept = new HashMap<>();
        this.ownPackages = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.ownPackages_delegate$lambda$152(this.f$0);
            }
        });
        this.mainWatch = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.mainWatch_delegate$lambda$189(this.f$0);
            }
        });
        this.deviceUnlock = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.deviceUnlock_delegate$lambda$229(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getTaskManager() {
        return this.taskManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object taskManager_delegate$lambda$1() throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Class.forName("android.app.ActivityTaskManager").getMethod("getService", new Class[0]).invoke(null, new Object[0]);
        Intrinsics.checkNotNull(objInvoke);
        return objInvoke;
    }

    @Override // com.mibot.shell.IMikaShell
    public int createDisplay(Surface surface, int width, int height, int dpi) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        try {
            return createVirtualDisplay(surface, width, height, dpi, true);
        } catch (Throwable t) {
            int iCreateVirtualDisplay = -1;
            if (!INSTANCE.retryWithoutTrust$app_githubDebug(t)) {
                Log.e(TAG, "createDisplay failed", t);
            } else {
                Log.w(TAG, "createDisplay without trusted display flags, retrying", t);
                try {
                    iCreateVirtualDisplay = createVirtualDisplay(surface, width, height, dpi, false);
                } catch (Throwable t2) {
                    Log.e(TAG, "createDisplay failed", t2);
                }
            }
            return iCreateVirtualDisplay;
        }
    }

    private final int createVirtualDisplay(Surface surface, int width, int height, int dpi, boolean trusted) {
        int flags = INSTANCE.displayFlags$app_githubDebug(Build.VERSION.SDK_INT, trusted);
        VirtualDisplay vd = this.displayManager.createVirtualDisplay("mika-agent", width, height, dpi, surface, flags);
        int id = vd.getDisplay().getDisplayId();
        synchronized (this.displays) {
            this.displays.put(Integer.valueOf(id), vd);
            Unit unit = Unit.INSTANCE;
        }
        setFullscreenWindowingMode(id);
        ensureOrientationWatch();
        setImePolicy(id);
        if (DisplayAwake.INSTANCE.needed(flags, 2048, displayGroup(id))) {
            getAwake().start(id);
        }
        return id;
    }

    private final DisplayAwake getAwake() {
        return (DisplayAwake) this.awake.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayAwake awake_delegate$lambda$7(ShellService this$0) {
        final ScheduledExecutorService timer = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ShellService.awake_delegate$lambda$7$lambda$4(runnable);
            }
        });
        return new DisplayAwake(new ShellService$awake$2$1(this$0), new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShellService.awake_delegate$lambda$7$lambda$6(timer, (Runnable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread awake_delegate$lambda$7$lambda$4(Runnable it) {
        Thread $this$awake_delegate_u24lambda_u247_u24lambda_u244_u24lambda_u243 = new Thread(it, "mika-display-awake");
        $this$awake_delegate_u24lambda_u247_u24lambda_u244_u24lambda_u243.setDaemon(true);
        return $this$awake_delegate_u24lambda_u247_u24lambda_u244_u24lambda_u243;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0 awake_delegate$lambda$7$lambda$6(ScheduledExecutorService $timer, Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        final ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = $timer.scheduleWithFixedDelay(r, 0L, 4000L, TimeUnit.MILLISECONDS);
        return new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.awake_delegate$lambda$7$lambda$6$lambda$5(scheduledFutureScheduleWithFixedDelay);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit awake_delegate$lambda$7$lambda$6$lambda$5(ScheduledFuture $f) {
        $f.cancel(false);
        return Unit.INSTANCE;
    }

    private final Pair<Object, Method> getUserActivity() {
        return (Pair) this.userActivity.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair userActivity_delegate$lambda$10(ShellService this$0) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object binder = Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "power");
            Object power = Class.forName("android.os.IPowerManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, binder);
            Intrinsics.checkNotNull(power);
            Method methodUserActivityMethod = DisplayAwake.INSTANCE.userActivityMethod(power.getClass());
            if (methodUserActivityMethod != null) {
                objM13175constructorimpl = Result.m13175constructorimpl(TuplesKt.to(power, methodUserActivityMethod));
                Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it != null) {
                    Log.w(TAG, "display keep-awake unavailable: " + it.getMessage());
                }
                return (Pair) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
            }
            throw new IllegalStateException("no per-display userActivity".toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean pokeDisplay(int displayId) {
        Pair<Object, Method> userActivity = getUserActivity();
        if (userActivity == null) {
            return false;
        }
        Object power = userActivity.component1();
        Method method = userActivity.component2();
        try {
            method.invoke(power, Integer.valueOf(displayId), Long.valueOf(SystemClock.uptimeMillis()), 2, 0);
            return true;
        } catch (Throwable t) {
            Log.w(TAG, "userActivity failed, display keep-awake off", t);
            return false;
        }
    }

    private final Integer displayGroup(int displayId) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            Object global = Class.forName("android.hardware.display.DisplayManagerGlobal").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Intrinsics.checkNotNull(global);
            Object info = global.getClass().getMethod("getDisplayInfo", Integer.TYPE).invoke(global, Integer.valueOf(displayId));
            Intrinsics.checkNotNull(info);
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(info.getClass().getField("displayGroupId").getInt(info)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Integer) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    private final boolean ownDisplay(int displayId) {
        boolean zContainsKey;
        synchronized (this.displays) {
            zContainsKey = this.displays.containsKey(Integer.valueOf(displayId));
        }
        return zContainsKey;
    }

    @Override // com.mibot.shell.IMikaShell
    public void releaseDisplay(int displayId) {
        Pair pair;
        getAwake().stop(displayId);
        synchronized (this.displays) {
            VirtualDisplay virtualDisplayRemove = this.displays.remove(Integer.valueOf(displayId));
            DisplayOrientationWatch displayOrientationWatch = null;
            if (this.displays.isEmpty()) {
                DisplayOrientationWatch displayOrientationWatch2 = this.orientationWatch;
                this.orientationWatch = null;
                displayOrientationWatch = displayOrientationWatch2;
            }
            pair = TuplesKt.to(virtualDisplayRemove, displayOrientationWatch);
        }
        VirtualDisplay vd = (VirtualDisplay) pair.component1();
        DisplayOrientationWatch watch = (DisplayOrientationWatch) pair.component2();
        if (watch != null) {
            watch.close();
        }
        if (watch != null) {
            this.requestedOrientations.clear();
        }
        if (vd != null) {
            vd.release();
        }
    }

    private final void ensureOrientationWatch() {
        boolean z;
        Object objM13175constructorimpl;
        if (Build.VERSION.SDK_INT >= 34) {
            synchronized (this.displays) {
                z = this.orientationWatch != null;
            }
            if (z) {
                return;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                final ShellService $this$ensureOrientationWatch_u24lambda_u2420 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(new DisplayOrientationWatch($this$ensureOrientationWatch_u24lambda_u2420.getTaskManager(), new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ShellService.ensureOrientationWatch$lambda$20$lambda$17(this.f$0));
                    }
                }, new Function2() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShellService.ensureOrientationWatch$lambda$20$lambda$18(this.f$0, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                }, new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShellService.ensureOrientationWatch$lambda$20$lambda$19(this.f$0, ((Integer) obj).intValue());
                    }
                }, new ShellService$ensureOrientationWatch$watch$1$4($this$ensureOrientationWatch_u24lambda_u2420)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.w(TAG, "display orientation watcher unavailable", it);
            }
            DisplayOrientationWatch displayOrientationWatch = null;
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            DisplayOrientationWatch watch = (DisplayOrientationWatch) objM13175constructorimpl;
            if (watch == null) {
                return;
            }
            synchronized (this.displays) {
                if (this.orientationWatch != null || this.displays.isEmpty()) {
                    displayOrientationWatch = watch;
                } else {
                    this.orientationWatch = watch;
                }
            }
            DisplayOrientationWatch spare = displayOrientationWatch;
            if (spare != null) {
                spare.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ensureOrientationWatch$lambda$20$lambda$17(ShellService $this_runCatching) {
        boolean z;
        synchronized ($this_runCatching.displays) {
            z = !$this_runCatching.displays.isEmpty();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureOrientationWatch$lambda$20$lambda$18(ShellService $this_runCatching, int taskId, int orientation) {
        $this_runCatching.requestedOrientations.put(Integer.valueOf(taskId), Integer.valueOf(orientation));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureOrientationWatch$lambda$20$lambda$19(ShellService $this_runCatching, int taskId) {
        $this_runCatching.requestedOrientations.remove(Integer.valueOf(taskId));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:149:0x0323 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x0300 A[SYNTHETIC] */
    public final void syncDisplayOrientations() throws IllegalAccessException, InvocationTargetException {
        Map map;
        Object objM13175constructorimpl;
        Throwable it;
        Object task;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        Object objM13175constructorimpl4;
        Object objM13175constructorimpl5;
        int iIntValue;
        Object wm;
        Object objInvoke;
        Object answer$iv$iv$iv;
        this = this;
        synchronized (this.displays) {
            map = MapsKt.toMap(this.displays);
        }
        Map ours = map;
        if (ours.isEmpty()) {
            return;
        }
        Iterable $this$groupBy$iv = allTasks();
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            Integer numValueOf = Integer.valueOf(INSTANCE.getTASK_INFO().getField("displayId").getInt(element$iv$iv));
            Object value$iv$iv$iv = destination$iv$iv.get(numValueOf);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(numValueOf, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
        }
        Map top = destination$iv$iv;
        Iterator it2 = ours.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            int id = ((Number) entry.getKey()).intValue();
            VirtualDisplay vd = (VirtualDisplay) entry.getValue();
            try {
                Result.Companion companion = Result.INSTANCE;
                ShellService $this$syncDisplayOrientations_u24lambda_u2431 = this;
                List list = (List) top.get(Integer.valueOf(id));
                if (list == null || (task = CollectionsKt.firstOrNull((List<? extends Object>) list)) == null) {
                    ours = ours;
                    top = top;
                    it2 = it2;
                } else {
                    int taskId = INSTANCE.getTASK_INFO().getField("taskId").getInt(task);
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(INSTANCE.getTASK_INFO().getField("appCompatTaskInfo").get(task));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                        objM13175constructorimpl2 = null;
                    }
                    if (objM13175constructorimpl2 == null) {
                        objM13175constructorimpl2 = task;
                    }
                    Object compat = objM13175constructorimpl2;
                    Class<?> cls = compat.getClass();
                    try {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl3 = Result.m13175constructorimpl(Boolean.valueOf(cls.getField("topActivityBoundsLetterboxed").getBoolean(compat)));
                    } catch (Throwable th2) {
                        Result.Companion companion5 = Result.INSTANCE;
                        objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                        objM13175constructorimpl3 = true;
                    }
                    if (((Boolean) objM13175constructorimpl3).booleanValue()) {
                        try {
                            Result.Companion companion6 = Result.INSTANCE;
                            objM13175constructorimpl4 = Result.m13175constructorimpl(Integer.valueOf(cls.getField("topActivityLetterboxWidth").getInt(compat)));
                        } catch (Throwable th3) {
                            Result.Companion companion7 = Result.INSTANCE;
                            objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl4)) {
                            objM13175constructorimpl4 = 0;
                        }
                        int width = ((Number) objM13175constructorimpl4).intValue();
                        try {
                            Result.Companion companion8 = Result.INSTANCE;
                            objM13175constructorimpl5 = Result.m13175constructorimpl(Integer.valueOf(cls.getField("topActivityLetterboxHeight").getInt(compat)));
                        } catch (Throwable th4) {
                            Result.Companion companion9 = Result.INSTANCE;
                            objM13175constructorimpl5 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl5)) {
                            objM13175constructorimpl5 = 0;
                        }
                        int height = ((Number) objM13175constructorimpl5).intValue();
                        Display display = vd.getDisplay();
                        Display.Mode mode = display.getMode();
                        DisplayOrientation displayOrientation = DisplayOrientation.INSTANCE;
                        int physicalWidth = mode.getPhysicalWidth();
                        int physicalHeight = mode.getPhysicalHeight();
                        int rotation = display.getRotation();
                        Integer num = $this$syncDisplayOrientations_u24lambda_u2431.requestedOrientations.get(Integer.valueOf(taskId));
                        if (num != null) {
                            try {
                                iIntValue = num.intValue();
                            } catch (Throwable th5) {
                                th = th5;
                                ours = ours;
                                top = top;
                                it2 = it2;
                                Result.Companion companion10 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (it != null) {
                                    Log.w(TAG, "orientation sync failed on display " + id, it);
                                }
                            }
                        } else {
                            iIntValue = -1;
                        }
                        Integer numRotation = displayOrientation.rotation(physicalWidth, physicalHeight, rotation, width, height, iIntValue);
                        if (numRotation != null) {
                            int rotation2 = numRotation.intValue();
                            if ($this$syncDisplayOrientations_u24lambda_u2431.ownDisplay(id)) {
                                try {
                                    Result.Companion companion11 = Result.INSTANCE;
                                    ours = ours;
                                    top = top;
                                    try {
                                        Object wm2 = Class.forName("android.view.WindowManagerGlobal").getMethod("getWindowManagerService", new Class[0]).invoke(null, new Object[0]);
                                        Intrinsics.checkNotNull(wm2);
                                        Object[] methods = wm2.getClass().getMethods();
                                        Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                                        Object[] $this$first$iv = methods;
                                        int length = $this$first$iv.length;
                                        int $i$f$first = 0;
                                        while (true) {
                                            if ($i$f$first >= length) {
                                                it2 = it2;
                                                throw new NoSuchElementException("Array contains no element matching the predicate.");
                                            }
                                            Object element$iv = $this$first$iv[$i$f$first];
                                            Object[] $this$first$iv2 = $this$first$iv;
                                            int i = length;
                                            if (Intrinsics.areEqual(((Method) element$iv).getName(), "freezeDisplayRotation")) {
                                                Method method = (Method) element$iv;
                                                if (method.getParameterTypes().length == 3) {
                                                    it2 = it2;
                                                    try {
                                                        objInvoke = method.invoke(wm2, Integer.valueOf(id), Integer.valueOf(rotation2), "mika");
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        Result.Companion companion12 = Result.INSTANCE;
                                                        wm = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                    }
                                                } else {
                                                    it2 = it2;
                                                    objInvoke = method.invoke(wm2, Integer.valueOf(id), Integer.valueOf(rotation2));
                                                }
                                                wm = Result.m13175constructorimpl(objInvoke);
                                                break;
                                            }
                                            $i$f$first++;
                                            $this$first$iv = $this$first$iv2;
                                            length = i;
                                            th = th6;
                                            Result.Companion companion13 = Result.INSTANCE;
                                            wm = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        it2 = it2;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    ours = ours;
                                    top = top;
                                    it2 = it2;
                                }
                                boolean ok = Result.m13182isSuccessimpl(wm);
                                if (!ok) {
                                    $this$syncDisplayOrientations_u24lambda_u2431.exec("wm", "user-rotation", "-d", String.valueOf(id), "lock", String.valueOf(rotation2));
                                }
                            } else {
                                ours = ours;
                                top = top;
                                it2 = it2;
                            }
                        } else {
                            ours = ours;
                            top = top;
                            it2 = it2;
                        }
                    } else {
                        ours = ours;
                        top = top;
                        it2 = it2;
                    }
                }
                try {
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion14 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
                ours = ours;
                top = top;
                it2 = it2;
                Result.Companion companion15 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it != null) {
                    Log.w(TAG, "orientation sync failed on display " + id, it);
                }
            }
            it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.w(TAG, "orientation sync failed on display " + id, it);
            }
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public int startApp(int displayId, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return start(displayId, packageName, this.myUser);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b0  */
    private final int start(int displayId, String packageName, int userId) {
        boolean z;
        String component;
        String[] user;
        boolean z2;
        boolean z3;
        synchronized (this.launchLock) {
            if (!ownDisplay(displayId)) {
                return 3;
            }
            try {
                if (inUseOnMainScreen(packageName, Integer.valueOf(userId))) {
                    return 1;
                }
                if (onOtherOwnDisplay(CollectionsKt.listOf(packageName), displayId, Integer.valueOf(userId))) {
                    return 7;
                }
                if (resumeKept(displayId, packageName, userId)) {
                    return 0;
                }
                Intent intent = launchIntent(packageName, userId);
                if (intent == null) {
                    return 2;
                }
                intent.addFlags(268435456);
                Bundle options = ActivityOptions.makeBasic().setLaunchDisplayId(displayId).toBundle();
                ComponentName component2 = intent.getComponent();
                if (userId != this.myUser && component2 != null) {
                    Intrinsics.checkNotNull(options);
                    if (startAsLauncher(component2, userId, options)) {
                        return 0;
                    }
                }
                try {
                    Object[] methods = getTaskManager().getClass().getMethods();
                    Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                    Object[] $this$first$iv = methods;
                    int length = $this$first$iv.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            throw new NoSuchElementException("Array contains no element matching the predicate.");
                        }
                        Object element$iv = $this$first$iv[i];
                        Method it = (Method) element$iv;
                        if (Intrinsics.areEqual(it.getName(), "startActivityAsUser")) {
                            try {
                                if (it.getParameterTypes().length == 12) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } catch (Throwable th) {
                                t = th;
                            }
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            Method start = (Method) element$iv;
                            Object objInvoke = start.invoke(getTaskManager(), null, ShellContext.SHELL_PACKAGE, null, intent, null, null, null, 0, 0, null, options, Integer.valueOf(userId == this.myUser ? -2 : userId));
                            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                            int result = ((Integer) objInvoke).intValue();
                            if (result < 0) {
                                Log.w(TAG, "startActivityAsUser(" + packageName + ", user " + userId + ") -> " + result);
                            }
                            if (result < 0) {
                                z = false;
                                break;
                            }
                            z = true;
                            break;
                        }
                        try {
                            i++;
                        } catch (Throwable th2) {
                            t = th2;
                        }
                        Log.w(TAG, "startActivityAsUser unavailable, falling back to am start", t);
                        ComponentName component3 = intent.getComponent();
                        if (component3 != null && (component = component3.flattenToShortString()) != null) {
                            if (userId == this.myUser) {
                                user = new String[0];
                                z2 = true;
                            } else {
                                z2 = true;
                                user = new String[]{"--user", String.valueOf(userId)};
                            }
                            SpreadBuilder spreadBuilder = new SpreadBuilder(7);
                            spreadBuilder.add("am");
                            spreadBuilder.add(RootControl.KEY_START);
                            spreadBuilder.addSpread(user);
                            spreadBuilder.add("--display");
                            spreadBuilder.add(String.valueOf(displayId));
                            spreadBuilder.add("-n");
                            spreadBuilder.add(component);
                            if (exec((String[]) spreadBuilder.toArray(new String[spreadBuilder.size()])) != 0) {
                                z2 = false;
                            }
                            z = z2;
                        }
                        return 2;
                    }
                } catch (Throwable th3) {
                    t = th3;
                }
                boolean ok = z;
                return ok ? 0 : 3;
            } catch (Throwable t) {
                Log.e(TAG, "cannot inspect main-screen tasks", t);
                return 3;
            }
        }
    }

    private final Object getLauncherApps() {
        return this.launcherApps.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object launcherApps_delegate$lambda$37(ShellService this$0) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object binder = Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "launcherapps");
            objM13175constructorimpl = Result.m13175constructorimpl(Class.forName("android.content.pm.ILauncherApps$Stub").getMethod("asInterface", IBinder.class).invoke(null, binder));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "launcherapps service unavailable", it);
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            return null;
        }
        return objM13175constructorimpl;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    private final boolean startAsLauncher(ComponentName component, int userId, Bundle options) {
        boolean z;
        try {
            Object la = getLauncherApps();
            if (la != null) {
                UserHandle user = UserHandle.getUserHandleForUid(100000 * userId);
                Object[] methods = la.getClass().getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                Object[] $this$first$iv = methods;
                for (Object element$iv : $this$first$iv) {
                    Method it = (Method) element$iv;
                    if (!Intrinsics.areEqual(it.getName(), "startActivityAsUser")) {
                        z = false;
                    } else {
                        int length = it.getParameterTypes().length;
                        if (6 <= length && length < 8) {
                            Class<?>[] parameterTypes = it.getParameterTypes();
                            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                            if (ArraysKt.contains(parameterTypes, ComponentName.class)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        Method m = (Method) element$iv;
                        Object[] args = m.getParameterTypes().length == 7 ? new Object[]{null, ShellContext.SHELL_PACKAGE, null, component, null, options, user} : new Object[]{null, ShellContext.SHELL_PACKAGE, component, null, options, user};
                        m.invoke(la, Arrays.copyOf(args, args.length));
                        return true;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
            throw new IllegalStateException("no launcherapps service");
        } catch (Throwable t) {
            Log.w(TAG, "launcher-style start of " + component.flattenToShortString() + " in user " + userId + " failed", t);
            return false;
        }
    }

    private final Intent launchIntent(String packageName, int userId) throws InterruptedException {
        List found;
        String p0;
        Object element$iv;
        if (userId == this.myUser) {
            return this.context.getPackageManager().getLaunchIntentForPackage(packageName);
        }
        Intent query = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(packageName);
        Intrinsics.checkNotNullExpressionValue(query, "setPackage(...)");
        try {
            PackageManager pm = this.context.getPackageManager();
            Method m = pm.getClass().getMethod("queryIntentActivitiesAsUser", Intent.class, Integer.TYPE, Integer.TYPE);
            Object objInvoke = m.invoke(pm, query, 0, Integer.valueOf(userId));
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<*>");
            Iterable $this$filterIsInstance$iv = (List) objInvoke;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof ResolveInfo) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ResolveInfo it = (ResolveInfo) item$iv$iv;
                destination$iv$iv2.add(TuplesKt.to(it.activityInfo.packageName, it.activityInfo.name));
                pm = pm;
                m = m;
            }
            found = (List) destination$iv$iv2;
        } catch (Throwable t) {
            Log.w(TAG, "queryIntentActivitiesAsUser failed, asking the package service", t);
            Collection args = ActivityQuery.INSTANCE.args("android.intent.action.MAIN", (32 & 2) != 0 ? null : null, (32 & 4) != 0 ? null : null, (32 & 8) != 0 ? null : "android.intent.category.LAUNCHER", (32 & 16) == 0 ? packageName : null, (32 & 32) != 0 ? "current" : String.valueOf(userId));
            Collection $this$toTypedArray$iv = args;
            String[] strArr = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
            Pair<Integer, String> pairSh = sh((String[]) Arrays.copyOf(strArr, strArr.length));
            if (!(pairSh.getFirst().intValue() == 0)) {
                pairSh = null;
            }
            found = (pairSh == null || (p0 = pairSh.getSecond()) == null) ? null : ActivityQuery.INSTANCE.parse(p0);
        }
        if (found != null) {
            List $this$firstOrNull$iv = found;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
            } while (!Intrinsics.areEqual(((Pair) element$iv).getFirst(), packageName));
            Pair pair = (Pair) element$iv;
            if (pair != null) {
                String pkg = (String) pair.component1();
                String cls = (String) pair.component2();
                return new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setComponent(new ComponentName(pkg, cls));
            }
        }
        return null;
    }

    static /* synthetic */ boolean onOtherOwnDisplay$default(ShellService shellService, Collection collection, int i, Integer num, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        return shellService.onOtherOwnDisplay(collection, i, num);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b1 A[LOOP:0: B:16:0x0052->B:39:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae A[SYNTHETIC] */
    private final boolean onOtherOwnDisplay(Collection<String> packages, int displayId, Integer userId) throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        Set set;
        boolean z;
        boolean z2;
        synchronized (this.displays) {
            Set<Integer> setKeySet = this.displays.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            set = CollectionsKt.toSet(setKeySet);
        }
        Set others = SetsKt.minus((Set<? extends Integer>) set, Integer.valueOf(displayId));
        boolean z3 = false;
        if (others.isEmpty()) {
            return false;
        }
        Field displayField = INSTANCE.getTASK_INFO().getField("displayId");
        Iterable $this$any$iv = allTasks();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            if (others.contains(Integer.valueOf(displayField.getInt(element$iv)))) {
                Collection<String> $this$any$iv2 = packages;
                if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
                    Iterator it = $this$any$iv2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = false;
                            break;
                        }
                        String it2 = (String) it.next();
                        if (isCopy(element$iv, it2, userId)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = z3;
                }
                z = z2;
                if (z) {
                    return true;
                }
                z3 = false;
            }
            if (z) {
                return true;
            }
            z3 = false;
        }
        return false;
    }

    private final boolean isCopy(Object task, String packageName, Integer userId) throws IllegalAccessException {
        Object objM13175constructorimpl;
        Companion companion = INSTANCE;
        List<String> listPackagesOf = packagesOf(task);
        try {
            Result.Companion companion2 = Result.INSTANCE;
            ShellService shellService = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(INSTANCE.getTASK_INFO().getField("userId").getInt(task)));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return companion.sameCopy$app_githubDebug(listPackagesOf, (Integer) objM13175constructorimpl, packageName, userId);
    }

    @Override // com.mibot.shell.IMikaShell
    public int restartApp(int displayId, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return restart(displayId, packageName, this.myUser);
    }

    private final int restart(int displayId, String packageName, int userId) {
        synchronized (this.launchLock) {
            if (!ownDisplay(displayId)) {
                return 3;
            }
            try {
                if (onOtherOwnDisplay(CollectionsKt.listOf(packageName), displayId, Integer.valueOf(userId))) {
                    return 7;
                }
                dropKept(packageName, userId);
                Field displayField = INSTANCE.getTASK_INFO().getField("displayId");
                Iterable $this$filter$iv = allTasks();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    if (isCopy(element$iv$iv, packageName, Integer.valueOf(userId))) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable $this$map$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    destination$iv$iv2.add(Integer.valueOf(displayField.getInt(item$iv$iv)));
                }
                List taskDisplays = (List) destination$iv$iv2;
                ColdStart decision = ColdStart.INSTANCE.decide(taskDisplays, displayId, inUseOnMainScreen(packageName, Integer.valueOf(userId)));
                if (launchIntent(packageName, userId) == null) {
                    return 2;
                }
                int iStart = 1;
                switch (WhenMappings.$EnumSwitchMapping$0[decision.ordinal()]) {
                    case 1:
                        break;
                    case 2:
                        int it = start(displayId, packageName, userId);
                        iStart = it != 0 ? it : 4;
                        break;
                    case 3:
                        String user = userId == this.myUser ? "current" : String.valueOf(userId);
                        if (exec("am", "force-stop", "--user", user, packageName) != 0) {
                            return 3;
                        }
                        iStart = start(displayId, packageName, userId);
                        break;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                return iStart;
            } catch (Throwable t) {
                Log.e(TAG, "cannot inspect tasks", t);
                return 3;
            }
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public int startAppInUser(int displayId, String packageName, int userId, boolean cold) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (userId == this.myUser) {
            return cold ? restartApp(displayId, packageName) : startApp(displayId, packageName);
        }
        if (!ownDisplay(displayId)) {
            return 3;
        }
        List<Integer> listUsable = null;
        try {
            List<AppCopies.User> listUsers = users();
            if (listUsers != null) {
                listUsable = AppCopies.INSTANCE.usable(this.myUser, listUsers);
            }
        } catch (Throwable t) {
            Log.e(TAG, "cannot read users", t);
        }
        if (listUsable == null) {
            return 3;
        }
        if (listUsable.contains(Integer.valueOf(userId))) {
            return cold ? restart(displayId, packageName, userId) : start(displayId, packageName, userId);
        }
        Log.w(TAG, "refused to start " + packageName + " in user " + userId);
        return 8;
    }

    @Override // com.mibot.shell.IMikaShell
    public Bundle appCopyUsers() {
        try {
            List<AppCopies.User> listUsers = users();
            if (listUsers == null) {
                return null;
            }
            Bundle $this$appCopyUsers_u24lambda_u2452_u24lambda_u2451 = new Bundle();
            $this$appCopyUsers_u24lambda_u2452_u24lambda_u2451.putIntArray(KEY_COPY_USERS, CollectionsKt.toIntArray(AppCopies.INSTANCE.usable(this.myUser, listUsers)));
            $this$appCopyUsers_u24lambda_u2452_u24lambda_u2451.putString(KEY_COPY_SUMMARY, AppCopies.INSTANCE.summary(this.myUser, listUsers));
            return $this$appCopyUsers_u24lambda_u2452_u24lambda_u2451;
        } catch (Throwable t) {
            Log.e(TAG, "appCopyUsers failed", t);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0236  */
    /* JADX WARN: Code duplicated, block: B:113:0x0266  */
    /* JADX WARN: Code duplicated, block: B:117:0x0288 A[Catch: all -> 0x0291, TryCatch #5 {all -> 0x0291, blocks: (B:115:0x0271, B:117:0x0288, B:119:0x028c), top: B:190:0x0271 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x028b  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:137:0x02de  */
    /* JADX WARN: Code duplicated, block: B:138:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:145:0x030c  */
    /* JADX WARN: Code duplicated, block: B:148:0x031e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0323  */
    /* JADX WARN: Code duplicated, block: B:152:0x032f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0332  */
    /* JADX WARN: Code duplicated, block: B:155:0x0335  */
    /* JADX WARN: Code duplicated, block: B:157:0x0340  */
    /* JADX WARN: Code duplicated, block: B:158:0x0342  */
    /* JADX WARN: Code duplicated, block: B:160:0x034a  */
    /* JADX WARN: Code duplicated, block: B:166:0x0364  */
    /* JADX WARN: Code duplicated, block: B:169:0x0368  */
    /* JADX WARN: Code duplicated, block: B:171:0x036b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0385 A[PHI: r0
      0x0385: PHI (r0v99 java.lang.Integer) = (r0v98 java.lang.Integer), (r0v104 java.lang.Integer) binds: [B:170:0x0369, B:174:0x037d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:202:0x02ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private final List<AppCopies.User> users() throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        List list;
        Iterable $this$map$iv;
        int $i$f$map;
        Object objM13175constructorimpl4;
        Iterable $this$mapTo$iv$iv;
        List<String> flagNames;
        Object objM13175constructorimpl5;
        Integer numValueOf;
        Object objM13175constructorimpl6;
        boolean running;
        Object objM13175constructorimpl7;
        Object objM13175constructorimpl8;
        boolean z;
        Object objM13175constructorimpl9;
        Object objUsers$lambda$74$prop;
        Boolean bool;
        Object objUsers$lambda$74$prop2;
        Integer num;
        Boolean boolValueOf;
        Integer numValueOf2;
        int it;
        int it2;
        Integer num2;
        AppCopies.Dumped dumped;
        boolean z2;
        Object obj;
        String str;
        Object objM13175constructorimpl10;
        final ShellService shellService = this;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService $this$users_u24lambda_u2453 = shellService;
            objM13175constructorimpl = Result.m13175constructorimpl((UserManager) $this$users_u24lambda_u2453.context.getSystemService(UserManager.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        UserManager userManager = (UserManager) objM13175constructorimpl;
        if (userManager == null) {
            Object objInvoke = UserManager.class.getMethod("get", Context.class).invoke(null, shellService.context);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.os.UserManager");
            userManager = (UserManager) objInvoke;
        }
        UserManager um = userManager;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(um.getClass().getMethod("getAliveUsers", new Class[0]).invoke(um, new Object[0]));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        if (objM13175constructorimpl2 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(um.getClass().getMethod("getUsers", new Class[0]).invoke(um, new Object[0]));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = null;
            }
        }
        List list2 = objM13175constructorimpl2 instanceof List ? (List) objM13175constructorimpl2 : null;
        if (list2 == null) {
            return null;
        }
        List list3 = list2;
        Class<?> cls = Class.forName("android.content.pm.UserInfo");
        try {
            Result.Companion companion7 = Result.INSTANCE;
            objM13175constructorimpl3 = Result.m13175constructorimpl(cls.getMethod("flagsToString", Integer.TYPE));
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
            objM13175constructorimpl3 = null;
        }
        Method flagsToString = (Method) objM13175constructorimpl3;
        Lazy dumped$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.users$lambda$59(this.f$0);
            }
        });
        Iterable $this$map$iv2 = CollectionsKt.filterNotNull(list3);
        int $i$f$map2 = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        Iterable $this$mapTo$iv$iv2 = $this$map$iv2;
        for (Object item$iv$iv : $this$mapTo$iv$iv2) {
            int id = cls.getField("id").getInt(item$iv$iv);
            int flags = cls.getField("flags").getInt(item$iv$iv);
            UserHandle handle = UserHandle.getUserHandleForUid(100000 * id);
            try {
                Result.Companion companion9 = Result.INSTANCE;
                list = list3;
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map2;
                try {
                    objM13175constructorimpl4 = Result.m13175constructorimpl(um.getClass().getMethod("getUserProperties", UserHandle.class).invoke(um, handle));
                } catch (Throwable th5) {
                    th = th5;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th6) {
                th = th6;
                list = list3;
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map2;
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl4)) {
                objM13175constructorimpl4 = null;
            }
            Object props = objM13175constructorimpl4;
            try {
                try {
                    try {
                        try {
                            if (flagsToString != null) {
                                try {
                                    Result.Companion companion11 = Result.INSTANCE;
                                    ShellService $this$users_u24lambda_u2474_u24lambda_u2466_u24lambda_u2465 = shellService;
                                    try {
                                        $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                                        try {
                                            Object objInvoke2 = flagsToString.invoke(null, Integer.valueOf(flags));
                                            String p0 = objInvoke2 instanceof String ? (String) objInvoke2 : null;
                                            objM13175constructorimpl10 = Result.m13175constructorimpl(p0 != null ? $this$users_u24lambda_u2474_u24lambda_u2466_u24lambda_u2465.flagNames(p0) : null);
                                        } catch (Throwable th7) {
                                            th = th7;
                                            Result.Companion companion12 = Result.INSTANCE;
                                            objM13175constructorimpl10 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                                }
                                if (Result.m13181isFailureimpl(objM13175constructorimpl10)) {
                                    objM13175constructorimpl10 = null;
                                }
                                List<String> list4 = (List) objM13175constructorimpl10;
                                if (list4 != null) {
                                    flagNames = list4;
                                }
                                Result.Companion companion13 = Result.INSTANCE;
                                objM13175constructorimpl5 = Result.m13175constructorimpl(Integer.valueOf(cls.getField("profileGroupId").getInt(item$iv$iv)));
                                numValueOf = Integer.valueOf(AppCopies.NO_PROFILE_GROUP);
                                if (Result.m13181isFailureimpl(objM13175constructorimpl5)) {
                                    objM13175constructorimpl5 = numValueOf;
                                }
                                int group = ((Number) objM13175constructorimpl5).intValue();
                                Result.Companion companion14 = Result.INSTANCE;
                                objM13175constructorimpl6 = Result.m13175constructorimpl(Boolean.valueOf(um.isUserRunning(handle)));
                                if (Result.m13181isFailureimpl(objM13175constructorimpl6)) {
                                    objM13175constructorimpl6 = false;
                                }
                                running = ((Boolean) objM13175constructorimpl6).booleanValue();
                                Result.Companion companion15 = Result.INSTANCE;
                                obj = cls.getField("userType").get(item$iv$iv);
                                if (obj instanceof String) {
                                    str = (String) obj;
                                } else {
                                    str = null;
                                }
                                objM13175constructorimpl7 = Result.m13175constructorimpl(str);
                                if (Result.m13181isFailureimpl(objM13175constructorimpl7)) {
                                    objM13175constructorimpl7 = null;
                                }
                                String str2 = (String) objM13175constructorimpl7;
                                if (running) {
                                    try {
                                        Result.Companion companion16 = Result.INSTANCE;
                                        objM13175constructorimpl8 = Result.m13175constructorimpl(Boolean.valueOf(um.isUserUnlocked(handle)));
                                    } catch (Throwable th10) {
                                        Result.Companion companion17 = Result.INSTANCE;
                                        objM13175constructorimpl8 = Result.m13175constructorimpl(ResultKt.createFailure(th10));
                                    }
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl8)) {
                                        objM13175constructorimpl8 = false;
                                    }
                                    if (((Boolean) objM13175constructorimpl8).booleanValue()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                                Result.Companion companion18 = Result.INSTANCE;
                                objM13175constructorimpl9 = Result.m13175constructorimpl(Boolean.valueOf(um.isQuietModeEnabled(handle)));
                                if (Result.m13181isFailureimpl(objM13175constructorimpl9)) {
                                    objM13175constructorimpl9 = false;
                                }
                                boolean zBooleanValue = ((Boolean) objM13175constructorimpl9).booleanValue();
                                objUsers$lambda$74$prop = users$lambda$74$prop(props, shellService, "isMediaSharedWithParent");
                                if (objUsers$lambda$74$prop instanceof Boolean) {
                                    bool = (Boolean) objUsers$lambda$74$prop;
                                } else {
                                    bool = null;
                                }
                                objUsers$lambda$74$prop2 = users$lambda$74$prop(props, shellService, "getProfileApiVisibility");
                                if (objUsers$lambda$74$prop2 instanceof Integer) {
                                    num = (Integer) objUsers$lambda$74$prop2;
                                } else {
                                    num = null;
                                }
                                if (num != null) {
                                    if (num.intValue() == 1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolValueOf = Boolean.valueOf(z2);
                                } else {
                                    boolValueOf = null;
                                }
                                numValueOf2 = Integer.valueOf(group);
                                it = numValueOf2.intValue();
                                if (it != id || it == -10000) {
                                    it2 = 0;
                                } else {
                                    it2 = 1;
                                }
                                if (it2 == 0) {
                                    numValueOf2 = null;
                                }
                                if (numValueOf2 != null) {
                                    num2 = numValueOf2;
                                } else if (flagsToString == null || (dumped = users$lambda$60(dumped$delegate).get(Integer.valueOf(id))) == null) {
                                    num2 = null;
                                } else {
                                    numValueOf2 = dumped.getParentId();
                                    num2 = numValueOf2;
                                }
                                destination$iv$iv.add(new AppCopies.User(id, flags, str2, group, running, z, zBooleanValue, bool, boolValueOf, flagNames, num2));
                                shellService = this;
                                list3 = list;
                                $this$map$iv2 = $this$map$iv;
                                $i$f$map2 = $i$f$map;
                                $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                            } else {
                                $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                            }
                            Result.Companion companion19 = Result.INSTANCE;
                            objM13175constructorimpl5 = Result.m13175constructorimpl(Integer.valueOf(cls.getField("profileGroupId").getInt(item$iv$iv)));
                        } catch (Throwable th11) {
                            Result.Companion companion20 = Result.INSTANCE;
                            objM13175constructorimpl5 = Result.m13175constructorimpl(ResultKt.createFailure(th11));
                        }
                        Result.Companion companion110 = Result.INSTANCE;
                        objM13175constructorimpl9 = Result.m13175constructorimpl(Boolean.valueOf(um.isQuietModeEnabled(handle)));
                    } catch (Throwable th12) {
                        Result.Companion companion21 = Result.INSTANCE;
                        objM13175constructorimpl9 = Result.m13175constructorimpl(ResultKt.createFailure(th12));
                    }
                    Result.Companion companion111 = Result.INSTANCE;
                    obj = cls.getField("userType").get(item$iv$iv);
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    objM13175constructorimpl7 = Result.m13175constructorimpl(str);
                } catch (Throwable th13) {
                    Result.Companion companion22 = Result.INSTANCE;
                    objM13175constructorimpl7 = Result.m13175constructorimpl(ResultKt.createFailure(th13));
                }
                Result.Companion companion112 = Result.INSTANCE;
                objM13175constructorimpl6 = Result.m13175constructorimpl(Boolean.valueOf(um.isUserRunning(handle)));
            } catch (Throwable th14) {
                Result.Companion companion23 = Result.INSTANCE;
                objM13175constructorimpl6 = Result.m13175constructorimpl(ResultKt.createFailure(th14));
            }
            AppCopies.Dumped dumped2 = users$lambda$60(dumped$delegate).get(Integer.valueOf(id));
            flagNames = dumped2 != null ? dumped2.getFlagNames() : null;
            numValueOf = Integer.valueOf(AppCopies.NO_PROFILE_GROUP);
            if (Result.m13181isFailureimpl(objM13175constructorimpl5)) {
                objM13175constructorimpl5 = numValueOf;
            }
            int group2 = ((Number) objM13175constructorimpl5).intValue();
            if (Result.m13181isFailureimpl(objM13175constructorimpl6)) {
                objM13175constructorimpl6 = false;
            }
            running = ((Boolean) objM13175constructorimpl6).booleanValue();
            if (Result.m13181isFailureimpl(objM13175constructorimpl7)) {
                objM13175constructorimpl7 = null;
            }
            String str3 = (String) objM13175constructorimpl7;
            if (running) {
                Result.Companion companion113 = Result.INSTANCE;
                objM13175constructorimpl8 = Result.m13175constructorimpl(Boolean.valueOf(um.isUserUnlocked(handle)));
                if (Result.m13181isFailureimpl(objM13175constructorimpl8)) {
                    objM13175constructorimpl8 = false;
                }
                if (((Boolean) objM13175constructorimpl8).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl9)) {
                objM13175constructorimpl9 = false;
            }
            boolean zBooleanValue2 = ((Boolean) objM13175constructorimpl9).booleanValue();
            objUsers$lambda$74$prop = users$lambda$74$prop(props, shellService, "isMediaSharedWithParent");
            if (objUsers$lambda$74$prop instanceof Boolean) {
                bool = (Boolean) objUsers$lambda$74$prop;
            } else {
                bool = null;
            }
            objUsers$lambda$74$prop2 = users$lambda$74$prop(props, shellService, "getProfileApiVisibility");
            if (objUsers$lambda$74$prop2 instanceof Integer) {
                num = (Integer) objUsers$lambda$74$prop2;
            } else {
                num = null;
            }
            if (num != null) {
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf = Boolean.valueOf(z2);
            } else {
                boolValueOf = null;
            }
            numValueOf2 = Integer.valueOf(group2);
            it = numValueOf2.intValue();
            if (it != id) {
                it2 = 0;
            } else {
                it2 = 0;
            }
            if (it2 == 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                num2 = numValueOf2;
            } else {
                if (flagsToString == null) {
                }
                num2 = null;
            }
            destination$iv$iv.add(new AppCopies.User(id, flags, str3, group2, running, z, zBooleanValue2, bool, boolValueOf, flagNames, num2));
            shellService = this;
            list3 = list;
            $this$map$iv2 = $this$map$iv;
            $i$f$map2 = $i$f$map;
            $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map users$lambda$59(ShellService this$0) throws InterruptedException {
        String p0;
        Pair<Integer, String> pairSh = this$0.sh("dumpsys", "user");
        Map<Integer, AppCopies.Dumped> dumpsys = null;
        if (!(pairSh.getFirst().intValue() == 0)) {
            pairSh = null;
        }
        if (pairSh != null && (p0 = pairSh.getSecond()) != null) {
            dumpsys = AppCopies.INSTANCE.parseDumpsys(p0);
        }
        return dumpsys == null ? MapsKt.emptyMap() : dumpsys;
    }

    private static final Map<Integer, AppCopies.Dumped> users$lambda$60(Lazy<? extends Map<Integer, AppCopies.Dumped>> lazy) {
        return lazy.getValue();
    }

    private static final Object users$lambda$74$prop(Object props, ShellService this$0, String name) {
        Object objM13175constructorimpl;
        if (props != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(props.getClass().getMethod(name, new Class[0]).invoke(props, new Object[0]));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                return null;
            }
            return objM13175constructorimpl;
        }
        return null;
    }

    private final List<String> flagNames(String s) {
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) StringsKt.trim(s, AbstractJsonLexerKt.BEGIN_OBJ, AbstractJsonLexerKt.END_OBJ, ' '), new char[]{'|', ' ', AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) p0).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String p1 = (String) element$iv$iv;
            if (p1.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x01b9 A[PHI: r13
      0x01b9: PHI (r13v20 ??) = (r13v23 ??), (r13v24 ??) binds: [B:79:0x01a4, B:82:0x01ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v6, types: [int] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object[], java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object[], java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // com.mibot.shell.IMikaShell
    public int startView(int displayId, String action, String uri, String packageName) throws Throwable {
        ?? r13;
        ?? r6;
        int i;
        boolean z;
        List listPlus;
        int length;
        synchronized (this.launchLock) {
            try {
                if (!ownDisplay(displayId)) {
                    return 3;
                }
                Integer numRefuse = ShellLinks.INSTANCE.refuse(action, uri, packageName);
                if (numRefuse != null) {
                    return numRefuse.intValue();
                }
                Intent intentAddFlags = new Intent(action == null ? "android.intent.action.VIEW" : action).addFlags(268435456);
                Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
                if (uri != null) {
                    intentAddFlags.setData(Uri.parse(uri));
                }
                if (packageName != null) {
                    intentAddFlags.setPackage(packageName);
                }
                if (action == null) {
                    intentAddFlags.addCategory("android.intent.category.BROWSABLE");
                }
                List<Pair<String, String>> listActivitiesFor = activitiesFor(intentAddFlags, null);
                if (listActivitiesFor == null) {
                    return 3;
                }
                if (listActivitiesFor.isEmpty()) {
                    return 5;
                }
                try {
                    try {
                        List<Object> listTasksOn = tasksOn(0);
                        ArrayList arrayList = new ArrayList();
                        Iterator it = listTasksOn.iterator();
                        while (it.hasNext()) {
                            try {
                                CollectionsKt.addAll(arrayList, packagesOf(it.next()));
                            } catch (Throwable th) {
                                th = th;
                            }
                        }
                        Set<String> set = CollectionsKt.toSet(arrayList);
                        ShellLinks shellLinks = ShellLinks.INSTANCE;
                        List<Pair<String, String>> list = listActivitiesFor;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add((String) ((Pair) it2.next()).getFirst());
                        }
                        if (shellLinks.inUse(CollectionsKt.distinct(arrayList2), set)) {
                            return 1;
                        }
                        List<Pair<String, String>> list2 = listActivitiesFor;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add((String) ((Pair) it3.next()).getFirst());
                        }
                        char c = 5;
                        if (onOtherOwnDisplay$default(this, CollectionsKt.distinct(arrayList3), displayId, null, 4, null)) {
                            return 7;
                        }
                        Pair pair = (Pair) CollectionsKt.singleOrNull((List) listActivitiesFor);
                        if (pair != null) {
                            intentAddFlags.setComponent(new ComponentName((String) pair.component1(), (String) pair.component2()));
                        }
                        Bundle bundle = ActivityOptions.makeBasic().setLaunchDisplayId(displayId).toBundle();
                        try {
                            Method[] methods = getTaskManager().getClass().getMethods();
                            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                            Method[] methodArr = methods;
                            int length2 = methodArr.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length2) {
                                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                                }
                                Method method = methodArr[i2];
                                Method method2 = method;
                                try {
                                    boolean zAreEqual = Intrinsics.areEqual(method2.getName(), "startActivityAsUser");
                                    ?? r14 = zAreEqual;
                                    if (zAreEqual) {
                                        try {
                                            length = method2.getParameterTypes().length;
                                            r14 = length;
                                            if (length == 12) {
                                                r6 = 1;
                                            } else {
                                                r6 = 0;
                                                r13 = r14;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r6 = 0;
                                            r13 = 5;
                                        }
                                    } else {
                                        r6 = 0;
                                        r13 = r14;
                                    }
                                    if (r6 != 0) {
                                        r13 = length;
                                        Object objInvoke = method.invoke(getTaskManager(), null, ShellContext.SHELL_PACKAGE, null, intentAddFlags, null, null, null, 0, 0, null, bundle, -2);
                                        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                                        int iIntValue = ((Integer) objInvoke).intValue();
                                        if (iIntValue < 0) {
                                            Log.w(TAG, "startActivityAsUser(link) -> " + iIntValue);
                                        }
                                        z = iIntValue >= 0;
                                        i = 0;
                                        break;
                                    }
                                    try {
                                        r13 = length;
                                        i2++;
                                        c = 5;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    r6 = 0;
                                    r13 = 5;
                                }
                                Log.w(TAG, "startActivityAsUser unavailable, falling back to am start", th);
                                ComponentName component = r15.getComponent();
                                if (component == null || (listPlus = CollectionsKt.listOf((Object[]) new String[]{"-n", component.flattenToShortString()})) == null) {
                                    String action2 = intentAddFlags.getAction();
                                    Intrinsics.checkNotNull(action2);
                                    List listListOf = CollectionsKt.listOf((Object[]) new String[]{"-a", action2});
                                    ?? r4 = new String[2];
                                    r4[0] = uri != null ? "-d" : r6;
                                    r4[1] = uri;
                                    List listPlus2 = CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt.listOfNotNull((Object[]) r4));
                                    ?? r5 = new String[2];
                                    r5[0] = packageName != null ? "-p" : r6;
                                    r5[1] = packageName;
                                    listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listPlus2, (Iterable) CollectionsKt.listOfNotNull((Object[]) r5)), (Iterable) (action == null ? CollectionsKt.listOf((Object[]) new String[]{"-c", "android.intent.category.BROWSABLE"}) : CollectionsKt.emptyList()));
                                }
                                SpreadBuilder spreadBuilder = new SpreadBuilder(r13);
                                spreadBuilder.add("am");
                                spreadBuilder.add(RootControl.KEY_START);
                                spreadBuilder.add("--display");
                                spreadBuilder.add(String.valueOf(displayId));
                                i = 0;
                                spreadBuilder.addSpread(listPlus.toArray(new String[0]));
                                z = exec((String[]) spreadBuilder.toArray(new String[spreadBuilder.size()])) == 0;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            r13 = c;
                            r6 = 0;
                        }
                        if (!z) {
                            i = 3;
                        }
                        return i;
                    } catch (Throwable th6) {
                        th = th6;
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
                Log.e(TAG, "cannot inspect main-screen tasks", th);
                return 3;
            } catch (Throwable th8) {
                th = th8;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c6 A[PHI: r13
      0x00c6: PHI (r13v18 ??) = (r13v19 ??), (r13v20 ??) binds: [B:41:0x00b3, B:44:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v6, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.mibot.cap.phone.shell.ShareIntent] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.mibot.shell.IMikaShell
    public int startShare(int displayId, String packageName, String text) {
        ?? r6;
        ?? r13;
        int length;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(text, "text");
        synchronized (this.launchLock) {
            if (!ownDisplay(displayId)) {
                return 3;
            }
            Intent intentOf = ShareIntent.INSTANCE.of(packageName, text);
            List<Pair<String, String>> listActivitiesFor = activitiesFor(intentOf, "text/plain");
            if (listActivitiesFor == null) {
                return 3;
            }
            if (listActivitiesFor.isEmpty()) {
                return 5;
            }
            Object obj = null;
            try {
                boolean z = true;
                if (inUseOnMainScreen$default(this, packageName, null, 2, null)) {
                    return 1;
                }
                if (onOtherOwnDisplay$default(this, CollectionsKt.listOf(packageName), displayId, null, 4, null)) {
                    return 7;
                }
                Pair pair = (Pair) CollectionsKt.singleOrNull((List) listActivitiesFor);
                if (pair != null) {
                    intentOf.setComponent(new ComponentName((String) pair.component1(), (String) pair.component2()));
                }
                Bundle bundle = ActivityOptions.makeBasic().setLaunchDisplayId(displayId).toBundle();
                try {
                    Method[] methods = getTaskManager().getClass().getMethods();
                    Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                    Method[] methodArr = methods;
                    int length2 = methodArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length2) {
                            throw new NoSuchElementException("Array contains no element matching the predicate.");
                        }
                        Method method = methodArr[i];
                        Method method2 = method;
                        try {
                            boolean zAreEqual = Intrinsics.areEqual(method2.getName(), "startActivityAsUser");
                            ?? r14 = zAreEqual;
                            if (zAreEqual) {
                                try {
                                    length = method2.getParameterTypes().length;
                                    r14 = length;
                                    if (length == 12) {
                                        r6 = 1;
                                    } else {
                                        r6 = 0;
                                        r13 = r14;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    r13 = intentOf;
                                    r6 = 0;
                                }
                            } else {
                                r6 = 0;
                                r13 = r14;
                            }
                            if (r6 != 0) {
                                r13 = length;
                                Object objInvoke = method.invoke(getTaskManager(), null, ShellContext.SHELL_PACKAGE, null, intentOf, "text/plain", null, null, 0, 0, null, bundle, -2);
                                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                                int iIntValue = ((Integer) objInvoke).intValue();
                                if (iIntValue < 0) {
                                    Log.w(TAG, "startActivityAsUser(share) -> " + iIntValue);
                                }
                                if (iIntValue < 0) {
                                    z = false;
                                    break;
                                }
                                break;
                            }
                            try {
                                r13 = length;
                                i++;
                                obj = null;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r13 = intentOf;
                            r6 = 0;
                        }
                        Log.w(TAG, "startActivityAsUser unavailable, falling back to am start", th);
                        ?? r2 = ShareIntent.INSTANCE;
                        ComponentName component = r13.getComponent();
                        String[] strArr = (String[]) r2.amArgs(displayId, packageName, text, component != null ? component.flattenToShortString() : r6).toArray(new String[0]);
                        if (exec((String[]) Arrays.copyOf(strArr, strArr.length)) != 0) {
                            z = false;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r6 = obj;
                    r13 = intentOf;
                }
                return z ? 0 : 3;
            } catch (Throwable th5) {
                Log.e(TAG, "cannot inspect main-screen tasks", th5);
                return 3;
            }
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public int startSystemAction(int displayId, Intent intent, PendingIntent asMika) throws Throwable {
        Object obj;
        int i;
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Object obj2 = this.launchLock;
        synchronized (obj2) {
            try {
                int i5 = 3;
                if (!ownDisplay(displayId)) {
                    return 3;
                }
                ComponentName component = intent.getComponent();
                if (Intrinsics.areEqual(component != null ? component.getClassName() : null, SystemIntents.OWN_PAGE_CLASS)) {
                    return startOwnPage(displayId, intent);
                }
                if (!SystemIntents.INSTANCE.allowed(intent.getAction(), intent.getDataString())) {
                    return 6;
                }
                intent.addFlags(268435456);
                List<Pair<String, String>> listActivitiesFor = activitiesFor(intent, intent.getType());
                if (listActivitiesFor == null) {
                    return 3;
                }
                if (listActivitiesFor.isEmpty()) {
                    return 5;
                }
                try {
                    try {
                        Iterable $this$flatMap$iv = tasksOn(0);
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$flatMap$iv) {
                            Iterable list$iv$iv = packagesOf(element$iv$iv);
                            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
                        }
                        Set<String> set = CollectionsKt.toSet((List) destination$iv$iv);
                        ShellLinks shellLinks = ShellLinks.INSTANCE;
                        List<Pair<String, String>> $this$map$iv = listActivitiesFor;
                        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            destination$iv$iv2.add((String) ((Pair) item$iv$iv).getFirst());
                        }
                        if (shellLinks.inUse(CollectionsKt.distinct((List) destination$iv$iv2), set)) {
                            return 1;
                        }
                        List<Pair<String, String>> $this$map$iv2 = listActivitiesFor;
                        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        for (Object item$iv$iv2 : $this$map$iv2) {
                            destination$iv$iv3.add((String) ((Pair) item$iv$iv2).getFirst());
                        }
                        if (onOtherOwnDisplay$default(this, CollectionsKt.distinct((List) destination$iv$iv3), displayId, null, 4, null)) {
                            return 7;
                        }
                        try {
                            ActivityOptions options = ActivityOptions.makeBasic().setLaunchDisplayId(displayId);
                            try {
                                Object[] methods = getTaskManager().getClass().getMethods();
                                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                                Object[] $this$first$iv = methods;
                                int length = $this$first$iv.length;
                                int i6 = 0;
                                while (true) {
                                    if (i6 < length) {
                                        Object element$iv = $this$first$iv[i6];
                                        Method it = (Method) element$iv;
                                        if (Intrinsics.areEqual(it.getName(), "startActivityAsUser") && it.getParameterTypes().length == 12) {
                                            try {
                                                Method start = (Method) element$iv;
                                                try {
                                                    i2 = 0;
                                                    i4 = 1;
                                                    obj = obj2;
                                                    try {
                                                        Object objInvoke = start.invoke(getTaskManager(), null, ShellContext.SHELL_PACKAGE, null, intent, intent.getType(), null, null, 0, 0, null, options.toBundle(), -2);
                                                        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                                                        int result = ((Integer) objInvoke).intValue();
                                                        if (result < 0) {
                                                            Log.w(TAG, "startActivityAsUser(" + intent.getAction() + ") -> " + result);
                                                        }
                                                        i3 = result >= 0 ? 1 : 0;
                                                        i = 1;
                                                        break;
                                                    } catch (Throwable th) {
                                                        t = th;
                                                        i = i4;
                                                        Log.w(TAG, "startActivityAsUser(" + intent.getAction() + ") refused as shell", t);
                                                        i3 = i2;
                                                    }
                                                } catch (Throwable th2) {
                                                    t = th2;
                                                    i2 = 0;
                                                    i4 = 1;
                                                    obj = obj2;
                                                }
                                            } catch (Throwable th3) {
                                                t = th3;
                                                i4 = 1;
                                                obj = obj2;
                                                i2 = 0;
                                            }
                                        } else {
                                            i6++;
                                        }
                                    } else {
                                        i = 1;
                                        obj = obj2;
                                        i2 = 0;
                                        try {
                                            throw new NoSuchElementException("Array contains no element matching the predicate.");
                                        } catch (Throwable th4) {
                                            t = th4;
                                        }
                                    }
                                    Log.w(TAG, "startActivityAsUser(" + intent.getAction() + ") refused as shell", t);
                                    i3 = i2;
                                }
                            } catch (Throwable th5) {
                                t = th5;
                                i = 1;
                                obj = obj2;
                                i2 = 0;
                            }
                            if (i3 != 0) {
                                return i2;
                            }
                            if (asMika == null) {
                                return 3;
                            }
                            if (Build.VERSION.SDK_INT >= 34) {
                                options.setPendingIntentBackgroundActivityStartMode(i);
                            }
                            try {
                                asMika.send(this.context, 0, null, null, null, null, options.toBundle());
                                i5 = i2;
                            } catch (Throwable t) {
                                Log.w(TAG, "sending " + intent.getAction() + " as Mika failed", t);
                            }
                            return i5;
                        } catch (Throwable th6) {
                            th = th6;
                            obj = obj2;
                            throw th;
                        }
                    } catch (Throwable t2) {
                        Log.e(TAG, "cannot inspect main-screen tasks", t2);
                        return 3;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        }
    }

    private final int startOwnPage(int displayId, Intent intent) {
        Object objM13175constructorimpl;
        ComponentName component = intent.getComponent();
        if (component == null) {
            return 6;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService $this$startOwnPage_u24lambda_u2497 = this;
            String[] packagesForUid = $this$startOwnPage_u24lambda_u2497.context.getPackageManager().getPackagesForUid($this$startOwnPage_u24lambda_u2497.allowedUid);
            objM13175constructorimpl = Result.m13175constructorimpl(packagesForUid != null ? ArraysKt.toList(packagesForUid) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List mine = (List) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        if (mine == null) {
            mine = CollectionsKt.emptyList();
        }
        if (!Intrinsics.areEqual(component.getClassName(), SystemIntents.OWN_PAGE_CLASS)) {
            return 6;
        }
        if (!mine.isEmpty() && !mine.contains(component.getPackageName())) {
            return 6;
        }
        Intent page = new Intent().setComponent(component).addFlags(268468224);
        Intrinsics.checkNotNullExpressionValue(page, "addFlags(...)");
        Bundle options = ActivityOptions.makeBasic().setLaunchDisplayId(displayId).toBundle();
        boolean z = true;
        try {
            Object[] methods = getTaskManager().getClass().getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            Object[] $this$first$iv = methods;
            int length = $this$first$iv.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                }
                Object element$iv = $this$first$iv[i];
                Method it = (Method) element$iv;
                if (Intrinsics.areEqual(it.getName(), "startActivityAsUser") && it.getParameterTypes().length == 12) {
                    Method start = (Method) element$iv;
                    Object objInvoke = start.invoke(getTaskManager(), null, ShellContext.SHELL_PACKAGE, null, page, null, null, null, 0, 0, null, options, -2);
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                    int result = ((Integer) objInvoke).intValue();
                    if (result < 0) {
                        Log.w(TAG, "startActivityAsUser(own page) -> " + result);
                    }
                    if (result < 0) {
                        z = false;
                        break;
                    }
                    break;
                }
                i++;
            }
        } catch (Throwable t) {
            Log.w(TAG, "startActivityAsUser unavailable, falling back to am start", t);
            if (exec("am", RootControl.KEY_START, "--display", String.valueOf(displayId), "--activity-clear-task", "-n", component.flattenToShortString()) != 0) {
                z = false;
            }
        }
        boolean ok = z;
        return ok ? 0 : 3;
    }

    private final List<Pair<String, String>> activitiesFor(Intent intent, String type) throws InterruptedException {
        String p0;
        try {
            Iterable iterableQueryIntentActivities = this.context.getPackageManager().queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(iterableQueryIntentActivities, "queryIntentActivities(...)");
            Iterable $this$map$iv = iterableQueryIntentActivities;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ResolveInfo it = (ResolveInfo) item$iv$iv;
                destination$iv$iv.add(TuplesKt.to(it.activityInfo.packageName, it.activityInfo.name));
            }
            return (List) destination$iv$iv;
        } catch (Throwable t) {
            Log.w(TAG, "queryIntentActivities failed, asking the package service", t);
            ActivityQuery activityQuery = ActivityQuery.INSTANCE;
            String action = intent.getAction();
            Intrinsics.checkNotNull(action);
            String dataString = intent.getDataString();
            Set<String> categories = intent.getCategories();
            Collection args = activityQuery.args(action, (32 & 2) != 0 ? null : type, (32 & 4) != 0 ? null : dataString, (32 & 8) != 0 ? null : categories != null ? (String) CollectionsKt.firstOrNull(categories) : null, (32 & 16) == 0 ? intent.getPackage() : null, (32 & 32) != 0 ? "current" : null);
            Collection $this$toTypedArray$iv = args;
            String[] strArr = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
            Pair<Integer, String> pairSh = sh((String[]) Arrays.copyOf(strArr, strArr.length));
            if (!(pairSh.getFirst().intValue() == 0)) {
                pairSh = null;
            }
            List<Pair<String, String>> list = (pairSh == null || (p0 = pairSh.getSecond()) == null) ? null : ActivityQuery.INSTANCE.parse(p0);
            if (list == null) {
                Log.e(TAG, "cannot resolve " + intent.getAction());
            }
            return list;
        }
    }

    private final List<String> packagesOf(Object task) throws IllegalAccessException {
        Iterable $this$mapNotNull$iv = CollectionsKt.listOf((Object[]) new String[]{"baseActivity", "topActivity"});
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            Object obj = INSTANCE.getTASK_INFO().getField(it).get(task);
            ComponentName componentName = obj instanceof ComponentName ? (ComponentName) obj : null;
            String packageName = componentName != null ? componentName.getPackageName() : null;
            if (packageName != null) {
                destination$iv$iv.add(packageName);
            }
        }
        return (List) destination$iv$iv;
    }

    static /* synthetic */ boolean inUseOnMainScreen$default(ShellService shellService, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return shellService.inUseOnMainScreen(str, num);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    private final boolean inUseOnMainScreen(String packageName, Integer userId) throws IllegalAccessException {
        Object objM13175constructorimpl;
        boolean z;
        boolean z2;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            objM13175constructorimpl = Result.m13175constructorimpl(INSTANCE.getTASK_INFO().getField("isVisible"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Field visibleField = (Field) objM13175constructorimpl;
        Iterable $this$any$iv = CollectionsKt.withIndex(tasksOn(0));
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            IndexedValue indexedValue = (IndexedValue) element$iv;
            int index = indexedValue.getIndex();
            Object task = indexedValue.component2();
            if (isCopy(task, packageName, userId)) {
                if (visibleField != null) {
                    z2 = visibleField.getBoolean(task);
                } else {
                    z2 = index == 0;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    private final List<Object> tasksOn(int displayId) throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        Object element$iv;
        Object element$iv2;
        Method it;
        Object objInvoke;
        Method it2;
        Method[] methods = getTaskManager().getClass().getMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
        Collection destination$iv$iv = new ArrayList();
        for (Method method : methods) {
            Method it3 = method;
            if (Intrinsics.areEqual(it3.getName(), "getTasks")) {
                destination$iv$iv.add(method);
            }
        }
        Iterable methods2 = (List) destination$iv$iv;
        Iterable $this$firstOrNull$iv = methods2;
        Iterator it4 = $this$firstOrNull$iv.iterator();
        do {
            if (!it4.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it4.next();
            it2 = (Method) element$iv;
        } while (!(it2.getParameterTypes().length == 4));
        Method withDisplay = (Method) element$iv;
        if (withDisplay != null) {
            objInvoke = withDisplay.invoke(getTaskManager(), 100, false, false, Integer.valueOf(displayId));
        } else {
            Iterable $this$first$iv = methods2;
            Iterator it5 = $this$first$iv.iterator();
            do {
                if (!it5.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                element$iv2 = it5.next();
                it = (Method) element$iv2;
            } while (!(it.getParameterTypes().length == 3));
            objInvoke = ((Method) element$iv2).invoke(getTaskManager(), 100, false, false);
        }
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<*>");
        List tasks = (List) objInvoke;
        Field displayField = INSTANCE.getTASK_INFO().getField("displayId");
        Iterable $this$filter$iv = CollectionsKt.filterNotNull(tasks);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (displayField.getInt(element$iv$iv) == displayId) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }

    private final List<Object> allTasks() throws IllegalAccessException, InvocationTargetException {
        Object element$iv;
        Object objInvoke;
        Method it;
        Method[] methods = getTaskManager().getClass().getMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
        Collection destination$iv$iv = new ArrayList();
        for (Method method : methods) {
            Method it2 = method;
            if (Intrinsics.areEqual(it2.getName(), "getTasks")) {
                destination$iv$iv.add(method);
            }
        }
        Iterable methods2 = (List) destination$iv$iv;
        Iterable $this$firstOrNull$iv = methods2;
        Iterator it3 = $this$firstOrNull$iv.iterator();
        do {
            if (!it3.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it3.next();
            it = (Method) element$iv;
        } while (!(it.getParameterTypes().length == 4));
        Method withDisplay = (Method) element$iv;
        if (withDisplay != null) {
            objInvoke = withDisplay.invoke(getTaskManager(), 100, false, false, -1);
        } else {
            Iterable $this$first$iv = methods2;
            for (Object element$iv2 : $this$first$iv) {
                Method it4 = (Method) element$iv2;
                if (it4.getParameterTypes().length == 3) {
                    objInvoke = ((Method) element$iv2).invoke(getTaskManager(), 100, false, false);
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<*>");
        List tasks = (List) objInvoke;
        return CollectionsKt.filterNotNull(tasks);
    }

    private final Object task(int taskId) throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        Field idField = INSTANCE.getTASK_INFO().getField("taskId");
        Iterable $this$firstOrNull$iv = allTasks();
        for (Object element$iv : $this$firstOrNull$iv) {
            if (idField.getInt(element$iv) == taskId) {
                return element$iv;
            }
        }
        return null;
    }

    @Override // com.mibot.shell.IMikaShell
    public int displayOfTask(int taskId) {
        try {
            Object it = task(taskId);
            if (it == null) {
                return -1;
            }
            return INSTANCE.getTASK_INFO().getField("displayId").getInt(it);
        } catch (Throwable t) {
            Log.e(TAG, "displayOfTask failed", t);
            return -1;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public int displayOfPackage(String packageName) {
        Set ours;
        Object element$iv;
        int it;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            synchronized (this.displays) {
                Set<Integer> setKeySet = this.displays.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                ours = CollectionsKt.toSet(setKeySet);
            }
            Field displayField = INSTANCE.getTASK_INFO().getField("displayId");
            Iterable $this$filter$iv = allTasks();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (packagesOf(element$iv$iv).contains(packageName)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv2.add(Integer.valueOf(displayField.getInt(item$iv$iv)));
            }
            Iterable $this$firstOrNull$iv = (List) destination$iv$iv2;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = ((Number) element$iv).intValue();
            } while (!ours.contains(Integer.valueOf(it)));
            Integer num = (Integer) element$iv;
            if (num != null) {
                return num.intValue();
            }
            return -1;
        } catch (Throwable t) {
            Log.e(TAG, "displayOfPackage failed", t);
            return -1;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public int displayOfPackageInUser(String packageName, int userId) {
        Set ours;
        Object element$iv;
        int it;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            synchronized (this.displays) {
                Set<Integer> setKeySet = this.displays.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                ours = CollectionsKt.toSet(setKeySet);
            }
            Field displayField = INSTANCE.getTASK_INFO().getField("displayId");
            Iterable $this$filter$iv = allTasks();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (isCopy(element$iv$iv, packageName, Integer.valueOf(userId))) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv2.add(Integer.valueOf(displayField.getInt(item$iv$iv)));
            }
            Iterable $this$firstOrNull$iv = (List) destination$iv$iv2;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = ((Number) element$iv).intValue();
            } while (!ours.contains(Integer.valueOf(it)));
            Integer num = (Integer) element$iv;
            if (num != null) {
                return num.intValue();
            }
            return -1;
        } catch (Throwable t) {
            Log.e(TAG, "displayOfPackageInUser failed", t);
            return -1;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public String packageOfTask(int taskId) {
        try {
            Object t = task(taskId);
            if (t != null) {
                for (String it : CollectionsKt.listOf((Object[]) new String[]{"topActivity", "baseActivity"})) {
                    Object obj = INSTANCE.getTASK_INFO().getField(it).get(t);
                    ComponentName componentName = obj instanceof ComponentName ? (ComponentName) obj : null;
                    String packageName = componentName != null ? componentName.getPackageName() : null;
                    if (packageName != null) {
                        return packageName;
                    }
                }
                return null;
            }
            return null;
        } catch (Throwable t2) {
            Log.e(TAG, "packageOfTask failed", t2);
            return null;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public int topTaskId(int displayId) {
        try {
            Object it = CollectionsKt.firstOrNull((List<? extends Object>) tasksOn(displayId));
            if (it == null) {
                return -1;
            }
            return INSTANCE.getTASK_INFO().getField("taskId").getInt(it);
        } catch (Throwable t) {
            Log.e(TAG, "topTaskId failed", t);
            return -1;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public String topActivity(int displayId) {
        Object it;
        String className = null;
        try {
            if (ownDisplay(displayId) && (it = CollectionsKt.firstOrNull((List<? extends Object>) tasksOn(displayId))) != null) {
                Object obj = INSTANCE.getTASK_INFO().getField("topActivity").get(it);
                ComponentName componentName = obj instanceof ComponentName ? (ComponentName) obj : null;
                if (componentName != null) {
                    className = componentName.getClassName();
                }
            }
        } catch (Throwable t) {
            Log.e(TAG, "topActivity failed", t);
        }
        return className;
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean moveTask(int taskId, int displayId) {
        try {
            getTaskManager().getClass().getMethod("moveRootTaskToDisplay", Integer.TYPE, Integer.TYPE).invoke(getTaskManager(), Integer.valueOf(taskId), Integer.valueOf(displayId));
            return true;
        } catch (Throwable t) {
            Log.w(TAG, "moveRootTaskToDisplay unavailable, falling back to am", t);
            return exec("am", "display", "move-stack", String.valueOf(taskId), String.valueOf(displayId)) == 0;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public Bundle finishDisplay(int displayId, String[] keep, String[] close) {
        Bundle bundleCloseOut;
        synchronized (this.launchLock) {
            if (!ownDisplay(displayId)) {
                return null;
            }
            Sorting sorting = sortAndMove(displayId, keep, close);
            Iterable $this$mapTo$iv = sorting.getMoved();
            Collection destination$iv = new LinkedHashSet();
            for (Object item$iv : $this$mapTo$iv) {
                AppsAfterTask.Fate it = (AppsAfterTask.Fate) item$iv;
                destination$iv.add(Integer.valueOf(it.getTask().getId()));
            }
            SettleBehind.Plan.Done settled = settleBehind((Set) destination$iv);
            synchronized (this.launchLock) {
                bundleCloseOut = closeOut(displayId, sorting, settled);
            }
            return bundleCloseOut;
        }
    }

    /* JADX INFO: compiled from: ShellService.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellService$Sorting;", "", "moved", "", "Lcom/mibot/cap/phone/shell/AppsAfterTask$Fate;", AppsAfterTask.KEY_CLOSED, "", "notes", "", "hidden", "", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Set;Ljava/util/Set;)V", "getMoved", "()Ljava/util/List;", "getClosed", "getNotes", "()Ljava/util/Set;", "getHidden", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Sorting {
        private final List<String> closed;
        private final Set<Integer> hidden;
        private final List<AppsAfterTask.Fate> moved;
        private final Set<String> notes;

        public Sorting(List<AppsAfterTask.Fate> moved, List<String> closed, Set<String> notes, Set<Integer> hidden) {
            Intrinsics.checkNotNullParameter(moved, "moved");
            Intrinsics.checkNotNullParameter(closed, "closed");
            Intrinsics.checkNotNullParameter(notes, "notes");
            Intrinsics.checkNotNullParameter(hidden, "hidden");
            this.moved = moved;
            this.closed = closed;
            this.notes = notes;
            this.hidden = hidden;
        }

        public final List<AppsAfterTask.Fate> getMoved() {
            return this.moved;
        }

        public final List<String> getClosed() {
            return this.closed;
        }

        public final Set<String> getNotes() {
            return this.notes;
        }

        public final Set<Integer> getHidden() {
            return this.hidden;
        }
    }

    private final Sorting sortAndMove(int displayId, String[] keep, String[] close) {
        ArrayList closed = new ArrayList();
        LinkedHashSet notes = new LinkedHashSet();
        ArrayList moved = new ArrayList();
        HashSet hidden = new HashSet();
        try {
            Map<Integer, Set<String>> mapPlayingUids = playingUids();
            if (mapPlayingUids == null) {
                notes.add(AppsAfterTask.NOTE_PLAYBACK_UNKNOWN);
            }
            List rows = tasksOn(displayId);
            Field idField = INSTANCE.getTASK_INFO().getField("taskId");
            List $this$associateBy$iv = rows;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            for (Object it : $this$associateBy$iv) {
                destination$iv$iv.put(Integer.valueOf(idField.getInt(it)), it);
                idField = idField;
            }
            Map byId = destination$iv$iv;
            AppsAfterTask appsAfterTask = AppsAfterTask.INSTANCE;
            List $this$map$iv = rows;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv2.add(afterTaskRow(item$iv$iv, mapPlayingUids));
                $this$map$iv = $this$map$iv;
                rows = rows;
            }
            try {
                try {
                    List<AppsAfterTask.Fate> listDecide = appsAfterTask.decide((List) destination$iv$iv2, AppsAfterTask.INSTANCE.normalize(keep, this.myUser), AppsAfterTask.INSTANCE.normalize(close, this.myUser));
                    boolean supported = true;
                    for (AppsAfterTask.Fate f : listDecide) {
                        if (!f.getKeep()) {
                            closed.add(AppsAfterTask.INSTANCE.closedEntry(f));
                        } else if (supported) {
                            switch (WhenMappings.$EnumSwitchMapping$1[keepBehind(MapsKt.getValue(byId, Integer.valueOf(f.getTask().getId()))).ordinal()]) {
                                case 1:
                                    moved.add(f);
                                    break;
                                case 2:
                                    moved.add(f);
                                    hidden.add(Integer.valueOf(f.getTask().getId()));
                                    break;
                                case 3:
                                    supported = false;
                                    notes.add(AppsAfterTask.NOTE_MOVE_UNSUPPORTED);
                                    closed.add(AppsAfterTask.INSTANCE.closedEntry(AppsAfterTask.Fate.copy$default(f, null, false, AppsAfterTask.Why.MoveUnsupported, 1, null)));
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            closed.add(AppsAfterTask.INSTANCE.closedEntry(AppsAfterTask.Fate.copy$default(f, null, false, AppsAfterTask.Why.MoveUnsupported, 1, null)));
                        }
                    }
                    Map<Integer, Set<String>> mapPlayingUids2 = moved.isEmpty() ? null : playingUids();
                    ArrayList $this$map$iv2 = moved;
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        AppsAfterTask.Fate f2 = (AppsAfterTask.Fate) item$iv$iv2;
                        Map<Integer, Set<String>> map = mapPlayingUids;
                        AppsAfterTask appsAfterTask2 = AppsAfterTask.INSTANCE;
                        List<AppsAfterTask.Fate> list = listDecide;
                        Object it2 = task(f2.getTask().getId());
                        destination$iv$iv3.add(appsAfterTask2.recheck(f2, it2 != null ? playingIn(it2, mapPlayingUids2) : null));
                        mapPlayingUids = map;
                        byId = byId;
                        listDecide = list;
                    }
                    Iterable $this$filter$iv = (List) destination$iv$iv3;
                    Collection destination$iv$iv4 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        if (!((AppsAfterTask.Fate) element$iv$iv).getKeep()) {
                            destination$iv$iv4.add(element$iv$iv);
                        }
                    }
                    List<AppsAfterTask.Fate> nowLoud = (List) destination$iv$iv4;
                    for (final AppsAfterTask.Fate f3 : nowLoud) {
                        try {
                            sendBackToClose(f3.getTask().getId(), displayId);
                            CollectionsKt.removeAll((List) moved, new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(ShellService.sortAndMove$lambda$135(f3, (AppsAfterTask.Fate) obj));
                                }
                            });
                            closed.add(AppsAfterTask.INSTANCE.closedEntry(f3));
                        } catch (Throwable th) {
                            t = th;
                            Log.e(TAG, "finishDisplay: cannot inspect tasks, closing the rest with the display", t);
                            notes.add("error " + t.getClass().getSimpleName());
                            return new Sorting(moved, closed, notes, hidden);
                        }
                    }
                } catch (Throwable th2) {
                    t = th2;
                }
            } catch (Throwable th3) {
                t = th3;
                Log.e(TAG, "finishDisplay: cannot inspect tasks, closing the rest with the display", t);
                notes.add("error " + t.getClass().getSimpleName());
                return new Sorting(moved, closed, notes, hidden);
            }
        } catch (Throwable th4) {
            t = th4;
        }
        return new Sorting(moved, closed, notes, hidden);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sortAndMove$lambda$135(AppsAfterTask.Fate $f, AppsAfterTask.Fate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTask().getId() == $f.getTask().getId();
    }

    private final Bundle closeOut(int displayId, Sorting sorting, SettleBehind.Plan.Done settled) {
        int count$iv;
        Triple triple = new Triple(sorting.getMoved(), sorting.getClosed(), sorting.getNotes());
        List moved = (List) triple.component1();
        Collection closed = (List) triple.component2();
        Set notes = (Set) triple.component3();
        if (settled == null) {
            notes.add(AppsAfterTask.NOTE_SETTLE_UNKNOWN);
        } else {
            try {
                List $this$mapTo$iv = moved;
                Collection destination$iv = new LinkedHashSet();
                for (Object item$iv : $this$mapTo$iv) {
                    AppsAfterTask.Fate it = (AppsAfterTask.Fate) item$iv;
                    destination$iv.add(Integer.valueOf(it.getTask().getId()));
                }
                LinkedHashSet ids = (LinkedHashSet) destination$iv;
                final SettleBehind.Plan.Done doneCloseOut = SettleBehind.INSTANCE.closeOut(ids, settled.getFallback(), seenOnMain(ids));
                List $this$filter$iv = moved;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    AppsAfterTask.Fate it2 = (AppsAfterTask.Fate) element$iv$iv;
                    LinkedHashSet ids2 = ids;
                    Iterable $this$filter$iv2 = $this$filter$iv;
                    if (doneCloseOut.getFallback().contains(Integer.valueOf(it2.getTask().getId()))) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    ids = ids2;
                    $this$filter$iv = $this$filter$iv2;
                }
                for (AppsAfterTask.Fate f : (List) destination$iv$iv) {
                    Log.w(TAG, "task " + f.getTask().getId() + " is still in front on the main screen, closing it with display " + displayId);
                    sendBackToClose(f.getTask().getId(), displayId);
                    closed.add(AppsAfterTask.INSTANCE.closedEntry(AppsAfterTask.Fate.copy$default(f, null, false, AppsAfterTask.Why.StillInFront, 1, null)));
                }
                if (!doneCloseOut.getFallback().isEmpty()) {
                    notes.add(AppsAfterTask.NOTE_STILL_IN_FRONT);
                }
                if (!doneCloseOut.getGone().isEmpty()) {
                    Log.i(TAG, "tasks " + doneCloseOut.getGone() + " left the main screen while settling; not keeping them");
                }
                Boolean.valueOf(CollectionsKt.removeAll(moved, new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ShellService.closeOut$lambda$138(doneCloseOut, (AppsAfterTask.Fate) obj));
                    }
                }));
            } catch (Throwable t) {
                Log.e(TAG, "finishDisplay: cannot recheck the main screen", t);
                notes.add("error " + t.getClass().getSimpleName());
                Unit unit = Unit.INSTANCE;
            }
        }
        List $this$count$iv = moved;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                AppsAfterTask.Fate it3 = (AppsAfterTask.Fate) element$iv;
                if (sorting.getHidden().contains(Integer.valueOf(it3.getTask().getId())) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int $i$f$count = count$iv;
        if ($i$f$count > 0) {
            notes.add($i$f$count + " left hidden on main");
        }
        synchronized (this.kept) {
            int i = 0;
            List $this$forEach$iv = moved;
            for (Object element$iv2 : $this$forEach$iv) {
                AppsAfterTask.Fate it4 = (AppsAfterTask.Fate) element$iv2;
                this.kept.put(Integer.valueOf(it4.getTask().getId()), it4.getKey());
                i = i;
            }
            Unit unit2 = Unit.INSTANCE;
        }
        releaseDisplay(displayId);
        Bundle $this$closeOut_u24lambda_u24144 = new Bundle();
        List $this$map$iv = moved;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AppsAfterTask.Fate it5 = (AppsAfterTask.Fate) item$iv$iv;
            destination$iv$iv2.add(it5.getKey());
        }
        Collection $this$toTypedArray$iv = (List) destination$iv$iv2;
        $this$closeOut_u24lambda_u24144.putStringArray(AppsAfterTask.KEY_KEPT, (String[]) $this$toTypedArray$iv.toArray(new String[0]));
        Collection $this$toTypedArray$iv2 = closed;
        $this$closeOut_u24lambda_u24144.putStringArray(AppsAfterTask.KEY_CLOSED, (String[]) $this$toTypedArray$iv2.toArray(new String[0]));
        String strJoinToString$default = CollectionsKt.joinToString$default(notes, ReadableCore.clauseSeparatorKey, null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = null;
        }
        $this$closeOut_u24lambda_u24144.putString(AppsAfterTask.KEY_NOTE, strJoinToString$default);
        return $this$closeOut_u24lambda_u24144;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean closeOut$lambda$138(SettleBehind.Plan.Done $final, AppsAfterTask.Fate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !$final.getKept().contains(Integer.valueOf(it.getTask().getId()));
    }

    private final void sendBackToClose(int taskId, int displayId) {
        if (!moveRoot(taskId, displayId)) {
            removeTask(taskId);
        }
    }

    /* JADX INFO: compiled from: ShellService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellService$Behind;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "HIDDEN", "UNSUPPORTED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum Behind {
        OK,
        HIDDEN,
        UNSUPPORTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Behind> getEntries() {
            return $ENTRIES;
        }
    }

    private final AppsAfterTask.Task afterTaskRow(Object t, Map<Integer, ? extends Set<String>> playing) throws IllegalAccessException {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        boolean z;
        boolean z2;
        ShellService shellService = this;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(INSTANCE.getTASK_INFO().getField("userId").getInt(t)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Integer numValueOf = Integer.valueOf(shellService.myUser);
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = numValueOf;
        }
        int user = ((Number) objM13175constructorimpl).intValue();
        Iterable pkgs = CollectionsKt.distinct(packagesOf(t));
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(Integer.valueOf(INSTANCE.getTASK_INFO().getField("topActivityType").getInt(t)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        Integer type = (Integer) objM13175constructorimpl2;
        int i = INSTANCE.getTASK_INFO().getField("taskId").getInt(t);
        Iterable $this$map$iv = pkgs;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(AppsAfterTask.INSTANCE.keyOf(it, user, shellService.myUser));
            $this$map$iv = $this$map$iv;
        }
        ArrayList arrayList = (List) destination$iv$iv;
        boolean z3 = type == null || type.intValue() == 0 || type.intValue() == 1;
        Iterable $this$any$iv = pkgs;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it2 = $this$any$iv.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it2.next();
                String it3 = (String) element$iv;
                if (getOwnPackages().contains(it3)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        Boolean boolPlayingIn = playingIn(t, playing);
        synchronized (shellService.muted) {
            int i2 = 0;
            Iterable $this$any$iv2 = pkgs;
            if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                z2 = false;
            } else {
                for (Object element$iv2 : $this$any$iv2) {
                    String it4 = (String) element$iv2;
                    int i3 = i2;
                    if (shellService.muted.contains(AppsAfterTask.INSTANCE.keyOf(it4, user, shellService.myUser))) {
                        z2 = true;
                    } else {
                        shellService = this;
                        i2 = i3;
                    }
                }
                z2 = false;
            }
        }
        return new AppsAfterTask.Task(i, arrayList, z3, z, boolPlayingIn, z2);
    }

    private final Set<String> getOwnPackages() {
        return (Set) this.ownPackages.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set ownPackages_delegate$lambda$152(ShellService this$0) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String[] packagesForUid = this$0.context.getPackageManager().getPackagesForUid(this$0.allowedUid);
            objM13175constructorimpl = Result.m13175constructorimpl(packagesForUid != null ? ArraysKt.toSet(packagesForUid) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Set set = (Set) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        return set == null ? SetsKt.emptySet() : set;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b6  */
    private final Boolean playingIn(Object task, Map<Integer, ? extends Set<String>> playing) throws IllegalAccessException {
        Object objM13175constructorimpl;
        boolean z;
        boolean z2;
        boolean z3;
        if (playing == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            try {
                objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(INSTANCE.getTASK_INFO().getField("userId").getInt(task)));
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Integer user = (Integer) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        Iterable iterablePackagesOf = packagesOf(task);
        if (playing.isEmpty()) {
            z = false;
        } else {
            for (Map.Entry<Integer, ? extends Set<String>> entry : playing.entrySet()) {
                int uid = entry.getKey().intValue();
                Set<String> value = entry.getValue();
                if (user == null || uid / 100000 == user.intValue()) {
                    Iterable $this$any$iv = iterablePackagesOf;
                    if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                        Iterator it = $this$any$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            Object element$iv = it.next();
                            String it2 = (String) element$iv;
                            if (value.contains(it2)) {
                                z2 = true;
                                break;
                            }
                        }
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                if (z3) {
                    z = true;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    private final Map<Integer, Set<String>> playingUids() throws InterruptedException {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        String p0;
        boolean z;
        Set set;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService $this$playingUids_u24lambda_u24160 = this;
            Iterable activePlaybackConfigurations = ((AudioManager) $this$playingUids_u24lambda_u24160.context.getSystemService(AudioManager.class)).getActivePlaybackConfigurations();
            Intrinsics.checkNotNullExpressionValue(activePlaybackConfigurations, "getActivePlaybackConfigurations(...)");
            Method uidOf = AudioPlaybackConfiguration.class.getMethod("getClientUid", new Class[0]);
            Method stateOf = AudioPlaybackConfiguration.class.getMethod("getPlayerState", new Class[0]);
            Iterable $this$map$iv = activePlaybackConfigurations;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                AudioPlaybackConfiguration it = (AudioPlaybackConfiguration) item$iv$iv;
                Object objInvoke = uidOf.invoke(it, new Object[0]);
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                Object objInvoke2 = stateOf.invoke(it, new Object[0]);
                Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.Int");
                destination$iv$iv.add(TuplesKt.to((Integer) objInvoke, (Integer) objInvoke2));
            }
            Iterable rows = (List) destination$iv$iv;
            Iterable $this$any$iv = rows;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it2.next();
                    if (((Number) ((Pair) element$iv).getFirst()).intValue() < 0) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                set = null;
            } else {
                Iterable $this$filter$iv = rows;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    if (((Number) ((Pair) element$iv$iv).getSecond()).intValue() == 2) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                Iterable $this$map$iv2 = (List) destination$iv$iv2;
                Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    destination$iv$iv3.add(Integer.valueOf(((Number) ((Pair) item$iv$iv2).getFirst()).intValue()));
                }
                set = CollectionsKt.toSet((List) destination$iv$iv3);
            }
            objM13175constructorimpl = Result.m13175constructorimpl(set);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it3 != null) {
            Log.w(TAG, "playback configurations unavailable", it3);
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Iterable iterablePlayingUids = (Set) objM13175constructorimpl;
        if (iterablePlayingUids == null) {
            Pair<Integer, String> pairSh = sh("dumpsys", "audio");
            if (!(pairSh.getFirst().intValue() == 0)) {
                pairSh = null;
            }
            iterablePlayingUids = (pairSh == null || (p0 = pairSh.getSecond()) == null) ? null : AppsAfterTask.INSTANCE.playingUids(p0);
            if (iterablePlayingUids == null) {
                return null;
            }
        }
        Iterable $this$associateWith$iv = iterablePlayingUids;
        LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
        for (Object element$iv$iv2 : $this$associateWith$iv) {
            LinkedHashMap linkedHashMap = result$iv;
            int uid = ((Number) element$iv$iv2).intValue();
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ShellService $this$playingUids_u24lambda_u24165_u24lambda_u24164 = this;
                String[] packagesForUid = $this$playingUids_u24lambda_u24165_u24lambda_u24164.context.getPackageManager().getPackagesForUid(uid);
                objM13175constructorimpl2 = Result.m13175constructorimpl(packagesForUid != null ? ArraysKt.toSet(packagesForUid) : null);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = null;
            }
            Set setEmptySet = (Set) objM13175constructorimpl2;
            if (setEmptySet == null) {
                setEmptySet = SetsKt.emptySet();
            }
            linkedHashMap.put(element$iv$iv2, setEmptySet);
        }
        return result$iv;
    }

    private final Behind keepBehind(Object row) throws IllegalAccessException {
        final Object token;
        int id = INSTANCE.getTASK_INFO().getField("taskId").getInt(row);
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            token = Result.m13175constructorimpl(INSTANCE.getTASK_INFO().getField(HelperHandoff.KEY_TOKEN).get(row));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            token = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(token)) {
            token = null;
        }
        if (token != null && transact(new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShellService.keepBehind$lambda$167(this.f$0, token, obj);
            }
        })) {
            if (!moveRoot(id, 0)) {
                transact(new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShellService.keepBehind$lambda$168(this.f$0, token, obj);
                    }
                });
                return Behind.UNSUPPORTED;
            }
            boolean placed = transact(new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ShellService.keepBehind$lambda$169(this.f$0, token, obj);
                }
            });
            if (!placed && !transact(new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ShellService.keepBehind$lambda$170(this.f$0, token, obj);
                }
            })) {
                Log.w(TAG, "task " + id + " is still hidden on the main screen; resumeKept will unhide it");
                return Behind.HIDDEN;
            }
            return Behind.OK;
        }
        return Behind.UNSUPPORTED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit keepBehind$lambda$167(ShellService this$0, Object $token, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        this$0.wctCall(wct, "setHidden", $token, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit keepBehind$lambda$168(ShellService this$0, Object $token, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        this$0.wctCall(wct, "setHidden", $token, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit keepBehind$lambda$169(ShellService this$0, Object $token, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        this$0.wctCall(wct, "reorder", $token, false);
        this$0.wctCall(wct, "setHidden", $token, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit keepBehind$lambda$170(ShellService this$0, Object $token, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        this$0.wctCall(wct, "setHidden", $token, false);
        return Unit.INSTANCE;
    }

    private final List<SettleBehind.Seen> seenOnMain(Set<Integer> ids) throws IllegalAccessException, NoSuchFieldException {
        Object objM13175constructorimpl;
        SettleBehind.Seen seen;
        Field visibleField;
        boolean z;
        if (ids.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Field idField = INSTANCE.getTASK_INFO().getField("taskId");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            objM13175constructorimpl = Result.m13175constructorimpl(INSTANCE.getTASK_INFO().getField("isVisible"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Field visibleField2 = (Field) objM13175constructorimpl;
        Iterable $this$mapNotNull$iv = CollectionsKt.withIndex(tasksOn(0));
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            IndexedValue indexedValue = (IndexedValue) element$iv$iv$iv;
            int index = indexedValue.getIndex();
            Object row = indexedValue.component2();
            int id = idField.getInt(row);
            Field idField2 = idField;
            if (ids.contains(Integer.valueOf(id))) {
                if (visibleField2 != null) {
                    visibleField = visibleField2;
                    z = visibleField2.getBoolean(row);
                } else {
                    visibleField = visibleField2;
                    z = index == 0;
                }
                seen = new SettleBehind.Seen(id, true, z);
            } else {
                visibleField = visibleField2;
                seen = null;
            }
            if (seen != null) {
                destination$iv$iv.add(seen);
            }
            idField = idField2;
            visibleField2 = visibleField;
        }
        return (List) destination$iv$iv;
    }

    private final SettleBehind.Plan.Done settleBehind(Set<Integer> moved) {
        Long lValueOf;
        try {
            long start = SystemClock.uptimeMillis();
            Long lastReorder = null;
            Set<Integer> setMinus = moved;
            LinkedHashSet gone = new LinkedHashSet();
            SettleBehind.Plan.Done done = null;
            while (done == null) {
                long now = SystemClock.uptimeMillis();
                SettleBehind settleBehind = SettleBehind.INSTANCE;
                List<SettleBehind.Seen> listSeenOnMain = seenOnMain(setMinus);
                long j = now - start;
                if (lastReorder == null) {
                    lValueOf = null;
                } else {
                    long it = lastReorder.longValue();
                    lValueOf = Long.valueOf(now - it);
                }
                SettleBehind.Plan plan = settleBehind.plan(setMinus, listSeenOnMain, j, lValueOf);
                if (plan instanceof SettleBehind.Plan.Done) {
                    done = SettleBehind.Plan.Done.copy$default((SettleBehind.Plan.Done) plan, null, null, SetsKt.plus((Set) ((SettleBehind.Plan.Done) plan).getGone(), (Iterable) gone), 3, null);
                } else {
                    if (!(plan instanceof SettleBehind.Plan.Wait)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CollectionsKt.addAll(gone, ((SettleBehind.Plan.Wait) plan).getGone());
                    setMinus = SetsKt.minus((Set) setMinus, (Iterable) ((SettleBehind.Plan.Wait) plan).getGone());
                    if (!((SettleBehind.Plan.Wait) plan).getReorder().isEmpty()) {
                        lastReorder = Long.valueOf(now);
                        sendToBack(((SettleBehind.Plan.Wait) plan).getReorder());
                    }
                    Thread.sleep(100L);
                }
            }
            if (!done.getFallback().isEmpty()) {
                Log.w(TAG, "moved tasks " + done.getFallback() + " are still visible on the main screen after 2000ms");
            }
            return done;
        } catch (Throwable t) {
            Log.e(TAG, "cannot watch moved tasks settle on the main screen", t);
            return null;
        }
    }

    private final void sendToBack(Set<Integer> ids) throws IllegalAccessException, NoSuchFieldException {
        final Object token;
        Field idField = INSTANCE.getTASK_INFO().getField("taskId");
        for (Object row : tasksOn(0)) {
            int id = idField.getInt(row);
            if (ids.contains(Integer.valueOf(id))) {
                Log.w(TAG, "moved task " + id + " is still visible on the main screen, sending it back");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ShellService shellService = this;
                    token = Result.m13175constructorimpl(INSTANCE.getTASK_INFO().getField(HelperHandoff.KEY_TOKEN).get(row));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    token = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(token)) {
                    token = null;
                }
                if (token != null) {
                    transact(new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ShellService.sendToBack$lambda$175(this.f$0, token, obj);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendToBack$lambda$175(ShellService this$0, Object $token, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        this$0.wctCall(wct, "reorder", $token, false);
        return Unit.INSTANCE;
    }

    private final boolean moveRoot(int taskId, int displayId) {
        return moveTask(taskId, displayId);
    }

    private final boolean removeTask(int taskId) {
        try {
            Object objInvoke = getTaskManager().getClass().getMethod("removeTask", Integer.TYPE).invoke(getTaskManager(), Integer.valueOf(taskId));
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Throwable t) {
            Log.w(TAG, "removeTask unavailable, falling back to am", t);
            return exec("am", "stack", "remove", String.valueOf(taskId)) == 0;
        }
    }

    private final boolean transact(Function1<Object, Unit> build) {
        try {
            Object wct = INSTANCE.getWCT().getConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(wct);
            build.invoke(wct);
            Object controller = getTaskManager().getClass().getMethod("getWindowOrganizerController", new Class[0]).invoke(getTaskManager(), new Object[0]);
            Intrinsics.checkNotNull(controller);
            Object[] methods = controller.getClass().getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            Object[] $this$first$iv = methods;
            for (Object element$iv : $this$first$iv) {
                Method it = (Method) element$iv;
                if (Intrinsics.areEqual(it.getName(), "applyTransaction") && it.getParameterTypes().length == 1) {
                    ((Method) element$iv).invoke(controller, wct);
                    return true;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Throwable t) {
            Log.w(TAG, "window container transaction failed", t);
            return false;
        }
    }

    private final void wctCall(Object wct, String method, Object token, boolean flag) throws IllegalAccessException, InvocationTargetException {
        INSTANCE.getWCT().getMethod(method, Class.forName("android.window.WindowContainerToken"), Boolean.TYPE).invoke(wct, token, Boolean.valueOf(flag));
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011a  */
    private final List<Object> keptOnMain(String packageName, int userId) throws Throwable {
        Set ids;
        Object objM13175constructorimpl;
        Iterable $this$filter$iv;
        Field idField;
        boolean z;
        synchronized (this.kept) {
            Set<Integer> setKeySet = this.kept.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            ids = CollectionsKt.toSet(setKeySet);
        }
        if (ids.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Field idField2 = INSTANCE.getTASK_INFO().getField("taskId");
        Field displayField = INSTANCE.getTASK_INFO().getField("displayId");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            objM13175constructorimpl = Result.m13175constructorimpl(INSTANCE.getTASK_INFO().getField("isVisible"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Field visibleField = (Field) objM13175constructorimpl;
        Iterable iterableAllTasks = allTasks();
        synchronized (this.kept) {
            int i = 0;
            try {
                Set<Integer> setKeySet2 = this.kept.keySet();
                Iterable $this$map$iv = iterableAllTasks;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    try {
                        int i2 = i;
                        destination$iv$iv.add(Integer.valueOf(idField2.getInt(item$iv$iv)));
                        i = i2;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                setKeySet2.retainAll(CollectionsKt.toSet((List) destination$iv$iv));
                Iterable $this$filter$iv2 = iterableAllTasks;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv2) {
                    boolean z2 = false;
                    if (ids.contains(Integer.valueOf(idField2.getInt(element$iv$iv))) && displayField.getInt(element$iv$iv) == 0) {
                        idField = idField2;
                        if (isCopy(element$iv$iv, packageName, Integer.valueOf(userId))) {
                            if (visibleField != null) {
                                $this$filter$iv = $this$filter$iv2;
                                z = visibleField.getBoolean(element$iv$iv);
                                if (!z) {
                                    z2 = true;
                                }
                            } else {
                                $this$filter$iv = $this$filter$iv2;
                            }
                            if (!z) {
                                z2 = true;
                            }
                        } else {
                            $this$filter$iv = $this$filter$iv2;
                        }
                    } else {
                        $this$filter$iv = $this$filter$iv2;
                        idField = idField2;
                    }
                    if (z2) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                    idField2 = idField;
                    $this$filter$iv2 = $this$filter$iv;
                }
                return (List) destination$iv$iv2;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    private final boolean resumeKept(int displayId, String packageName, int userId) throws IllegalAccessException {
        Object row;
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService $this$resumeKept_u24lambda_u24182 = this;
            row = Result.m13175constructorimpl(CollectionsKt.firstOrNull((List) $this$resumeKept_u24lambda_u24182.keptOnMain(packageName, userId)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            row = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(row)) {
            row = null;
        }
        if (row == null) {
            return false;
        }
        int id = INSTANCE.getTASK_INFO().getField("taskId").getInt(row);
        if (!moveRoot(id, displayId)) {
            return false;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            ShellService shellService = this;
            objM13175constructorimpl = Result.m13175constructorimpl(INSTANCE.getTASK_INFO().getField(HelperHandoff.KEY_TOKEN).get(row));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        final Object token = Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl;
        if (token != null && !transact(new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShellService.resumeKept$lambda$184(this.f$0, token, obj);
            }
        })) {
            Log.w(TAG, "task " + id + " is still hidden after moving it back to display " + displayId);
        }
        synchronized (this.kept) {
            this.kept.remove(Integer.valueOf(id));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resumeKept$lambda$184(ShellService this$0, Object $token, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        this$0.wctCall(wct, "setHidden", $token, false);
        return Unit.INSTANCE;
    }

    private final void dropKept(String packageName, int userId) throws Throwable {
        Iterable $this$forEach$iv = keptOnMain(packageName, userId);
        for (Object element$iv : $this$forEach$iv) {
            int id = INSTANCE.getTASK_INFO().getField("taskId").getInt(element$iv);
            if (removeTask(id)) {
                synchronized (this.kept) {
                    this.kept.remove(Integer.valueOf(id));
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    private final MainScreenWatch getMainWatch() {
        return (MainScreenWatch) this.mainWatch.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MainScreenWatch mainWatch_delegate$lambda$189(final ShellService this$0) {
        return new MainScreenWatch(new Function0() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getTaskManager();
            }
        }, new ShellService$mainWatch$2$2(this$0));
    }

    @Override // com.mibot.shell.IMikaShell
    public int watchMainScreen(int windowMs) {
        try {
            return getMainWatch().watch(windowMs);
        } catch (Throwable t) {
            Log.e(TAG, "watchMainScreen failed", t);
            return -1;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public Bundle mainArrivals(long sinceUptimeMs) {
        try {
            return getMainWatch().arrivals(sinceUptimeMs);
        } catch (Throwable t) {
            Log.e(TAG, "mainArrivals failed", t);
            return null;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public int userOfTask(int taskId) {
        try {
            Object it = task(taskId);
            if (it == null) {
                return -1;
            }
            return INSTANCE.getTASK_INFO().getField("userId").getInt(it);
        } catch (Throwable t) {
            Log.e(TAG, "userOfTask failed", t);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MainScreenLog.Task> taskRows() throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        String packageName;
        int it;
        String packageName2;
        Field id = INSTANCE.getTASK_INFO().getField("taskId");
        Field display = INSTANCE.getTASK_INFO().getField("displayId");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            objM13175constructorimpl = Result.m13175constructorimpl(INSTANCE.getTASK_INFO().getField("userId"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Field user = (Field) objM13175constructorimpl;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            ShellService shellService2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(INSTANCE.getTASK_INFO().getField("topActivityType"));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        Field type = (Field) objM13175constructorimpl2;
        Iterable $this$map$iv = allTasks();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Object obj = INSTANCE.getTASK_INFO().getField("topActivity").get(item$iv$iv);
            ComponentName top = obj instanceof ComponentName ? (ComponentName) obj : null;
            int i = id.getInt(item$iv$iv);
            int i2 = display.getInt(item$iv$iv);
            if (top == null || (packageName2 = top.getPackageName()) == null) {
                Object obj2 = INSTANCE.getTASK_INFO().getField("baseActivity").get(item$iv$iv);
                ComponentName componentName = obj2 instanceof ComponentName ? (ComponentName) obj2 : null;
                packageName = componentName != null ? componentName.getPackageName() : null;
            } else {
                packageName = packageName2;
            }
            int i3 = user != null ? user.getInt(item$iv$iv) : -1;
            String className = top != null ? top.getClassName() : null;
            boolean z = true;
            if (type != null && (it = type.getInt(item$iv$iv)) != 0 && it != 1) {
                z = false;
            }
            destination$iv$iv.add(new MainScreenLog.Task(i, i2, packageName, i3, className, z));
        }
        return (List) destination$iv$iv;
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean injectKey(int displayId, int keyCode) {
        if (!PressKeys.INSTANCE.isAllowed(keyCode)) {
            Log.w(TAG, "refused key " + keyCode);
            return false;
        }
        long now = SystemClock.uptimeMillis();
        KeyEvent down = new KeyEvent(now, now, 0, keyCode, 0, 0, -1, 0, 0, 257);
        InputEvent up = KeyEvent.changeAction(down, 1);
        Intrinsics.checkNotNull(up);
        InputEvent up$iv = up;
        Companion companion = INSTANCE;
        if (inject$default(this, down, displayId, false, 4, null)) {
            return inject$default(this, up$iv, displayId, false, 4, null) || inject$default(this, up$iv, displayId, false, 4, null);
        }
        return exec("input", "-d", String.valueOf(displayId), "keyevent", String.valueOf(keyCode)) == 0;
    }

    @Override // com.mibot.shell.IMikaShell
    public int injectCtrlKey(int displayId, int keyCode) throws Throwable {
        int i;
        int i2;
        if (!ownDisplay(displayId)) {
            return 0;
        }
        if (keyCode != 29 && keyCode != 50) {
            Log.w(TAG, "refused ctrl key " + keyCode);
            return 0;
        }
        long now = SystemClock.uptimeMillis();
        boolean modifierDown = false;
        int i3 = 113;
        int i4 = 1;
        try {
            try {
                if (!inject$default(this, injectCtrlKey$event(now, 113, 0, 0), displayId, false, 4, null)) {
                    return 0;
                }
                modifierDown = true;
                if (!inject$default(this, injectCtrlKey$event(now, keyCode, 0, 12288), displayId, false, 4, null)) {
                    KeyEvent up = injectCtrlKey$event(now, 113, 1, 0);
                    if (ownDisplay(displayId) && !inject$default(this, up, displayId, false, 4, null) && !inject$default(this, up, displayId, false, 4, null)) {
                        Log.w(TAG, "could not release Ctrl on display " + displayId);
                    }
                    return 0;
                }
                i4 = 1;
                i3 = 113;
                KeyEvent up2 = injectCtrlKey$event(now, keyCode, 1, 12288);
                i2 = 113;
                try {
                    int i5 = (inject$default(this, up2, displayId, false, 4, null) || inject$default(this, up2, displayId, false, 4, null)) ? 1 : 2;
                    KeyEvent up3 = injectCtrlKey$event(now, 113, 1, 0);
                    if (ownDisplay(displayId) && !inject$default(this, up3, displayId, false, 4, null) && !inject$default(this, up3, displayId, false, 4, null)) {
                        Log.w(TAG, "could not release Ctrl on display " + displayId);
                    }
                    return i5;
                } catch (Throwable th) {
                    th = th;
                    i = 1;
                }
            } catch (Throwable th2) {
                th = th2;
                i = 1;
                i2 = 113;
            }
        } catch (Throwable th3) {
            th = th3;
            i = i4;
            i2 = i3;
        }
        if (modifierDown) {
            KeyEvent up4 = injectCtrlKey$event(now, i2, i, 0);
            if (ownDisplay(displayId) && !inject$default(this, up4, displayId, false, 4, null) && !inject$default(this, up4, displayId, false, 4, null)) {
                Log.w(TAG, "could not release Ctrl on display " + displayId);
            }
        }
        throw th;
    }

    private static final KeyEvent injectCtrlKey$event(long now, int code, int action, int modifiers) {
        return new KeyEvent(now, SystemClock.uptimeMillis(), action, code, 0, modifiers, -1, 0, 0, 257);
    }

    @Override // com.mibot.shell.IMikaShell
    public int injectAsciiText(int displayId, int taskId, String packageName, String text) {
        Object objM13175constructorimpl;
        boolean sent;
        Integer uid;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(text, "text");
        if (displayId <= 0 || !ownDisplay(displayId) || taskId < 0 || !AsciiTextKeys.INSTANCE.supports(text)) {
            return 0;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService $this$injectAsciiText_u24lambda_u24198 = this;
            Object task = CollectionsKt.firstOrNull((List<? extends Object>) $this$injectAsciiText_u24lambda_u24198.tasksOn(displayId));
            if (task == null) {
                return 0;
            }
            Object obj = INSTANCE.getTASK_INFO().getField("topActivity").get(task);
            ComponentName top = obj instanceof ComponentName ? (ComponentName) obj : null;
            if (INSTANCE.getTASK_INFO().getField("taskId").getInt(task) == taskId) {
                if (Intrinsics.areEqual(top != null ? top.getPackageName() : null, packageName)) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        int user = INSTANCE.getTASK_INFO().getField("userId").getInt(task);
                        PackageManager pm = $this$injectAsciiText_u24lambda_u24198.context.getPackageManager();
                        Object objInvoke = pm.getClass().getMethod("getPackageUidAsUser", String.class, Integer.TYPE, Integer.TYPE).invoke(pm, packageName, 0, Integer.valueOf(user));
                        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                        Integer num = (Integer) objInvoke;
                        if ((num.intValue() >= 0 ? 1 : 0) == 0) {
                            num = null;
                        }
                        if (num == null) {
                            return 0;
                        }
                        uid = Integer.valueOf(num.intValue());
                    } else {
                        uid = null;
                    }
                    KeyCharacterMap keyCharacterMapLoad = KeyCharacterMap.load(-1);
                    char[] charArray = text.toCharArray();
                    Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                    KeyEvent[] it = keyCharacterMapLoad.getEvents(charArray);
                    if (it != null) {
                        KeyEvent[] keyEventArr = !(it.length == 0) ? it : null;
                        if (keyEventArr != null) {
                            KeyEvent[] keys = keyEventArr;
                            objM13175constructorimpl = Result.m13175constructorimpl(TuplesKt.to(keys, uid));
                        }
                    }
                    return 0;
                }
            }
            return 0;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            return 0;
        }
        Pair pair = (Pair) objM13175constructorimpl;
        KeyEvent[] events = (KeyEvent[]) pair.component1();
        Integer targetUid = (Integer) pair.component2();
        for (KeyEvent event : events) {
            if (!ownDisplay(displayId)) {
                return 2;
            }
            if (targetUid == null && topTaskId(displayId) != taskId) {
                return 2;
            }
            event.setSource(257);
            if (targetUid != null) {
                Intrinsics.checkNotNull(event);
                sent = injectTo(event, displayId, targetUid.intValue());
            } else {
                Intrinsics.checkNotNull(event);
                sent = inject(event, displayId, true);
            }
            if (!sent) {
                return 2;
            }
        }
        return 1;
    }

    @Override // com.mibot.shell.IMikaShell
    public String listUsers() throws InterruptedException {
        Pair<Integer, String> pairSh = sh("pm", "list", KEY_COPY_USERS);
        if (!(pairSh.getFirst().intValue() == 0)) {
            pairSh = null;
        }
        if (pairSh != null) {
            return pairSh.getSecond();
        }
        return null;
    }

    @Override // com.mibot.shell.IMikaShell
    public String listPackages(int userId) throws InterruptedException {
        Pair<Integer, String> pairSh = sh("pm", "list", "packages", "--user", String.valueOf(userId));
        if (!(pairSh.getFirst().intValue() == 0)) {
            pairSh = null;
        }
        if (pairSh != null) {
            return pairSh.getSecond();
        }
        return null;
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean isSystemPackage(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            int flags = this.context.getPackageManager().getApplicationInfo(packageName, 0).flags;
            return (flags & 129) != 0;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean injectTap(int displayId, int x, int y) throws Throwable {
        long now = SystemClock.uptimeMillis();
        MotionEvent down = MotionEvent.obtain(now, now, 0, x, y, 0);
        MotionEvent up = MotionEvent.obtain(now, now + 50, 1, x, y, 0);
        try {
            down.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
            up.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
            Intrinsics.checkNotNull(down);
            MotionEvent down$iv = down;
            Intrinsics.checkNotNull(up);
            MotionEvent up$iv = up;
            Companion companion = INSTANCE;
            boolean z = true;
            if (!inject$default(this, down$iv, displayId, false, 4, null)) {
                try {
                    if (exec("input", "-d", String.valueOf(displayId), "tap", String.valueOf(x), String.valueOf(y)) != 0) {
                        z = false;
                    }
                } catch (Throwable th) {
                    th = th;
                    down.recycle();
                    up.recycle();
                    throw th;
                }
            } else if (!inject$default(this, up$iv, displayId, false, 4, null) && !inject$default(this, up$iv, displayId, false, 4, null)) {
                z = false;
            }
            down.recycle();
            up.recycle();
            return z;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean injectStroke(int displayId, int[] xs, int[] ys, long[] times) {
        int n;
        boolean z;
        Intrinsics.checkNotNullParameter(xs, "xs");
        Intrinsics.checkNotNullParameter(ys, "ys");
        Intrinsics.checkNotNullParameter(times, "times");
        if (ownDisplay(displayId) && (n = times.length) >= 2 && n <= 1024 && xs.length == n && ys.length == n && times[0] == 0 && ArraysKt.last(times) <= 10000) {
            Iterable $this$any$iv = RangesKt.until(1, n);
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        int element$iv = ((IntIterator) it).nextInt();
                        int it2 = times[element$iv] < times[element$iv + (-1)] ? 1 : 0;
                        if (it2 != 0) {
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
            if (!z) {
                long down = SystemClock.uptimeMillis();
                if (!injectStroke$send(down, times, this, displayId, xs, ys, 0, 0)) {
                    return false;
                }
                for (int i = 1; i < n; i++) {
                    injectStroke$send(down, times, this, displayId, xs, ys, i, 2);
                }
                return injectStroke$send(down, times, this, displayId, xs, ys, n + (-1), 1) || injectStroke$send(down, times, this, displayId, xs, ys, n + (-1), 1);
            }
        }
        return false;
    }

    private static final MotionEvent injectStroke$event$206(long down, long[] $times, int[] $xs, int[] $ys, int i, int action) {
        MotionEvent.PointerProperties props = new MotionEvent.PointerProperties();
        props.id = 0;
        props.toolType = 1;
        MotionEvent.PointerCoords coords = new MotionEvent.PointerCoords();
        coords.x = $xs[i];
        coords.y = $ys[i];
        coords.pressure = 1.0f;
        coords.size = 1.0f;
        MotionEvent motionEventObtain = MotionEvent.obtain(down, down + $times[i], action, 1, new MotionEvent.PointerProperties[]{props}, new MotionEvent.PointerCoords[]{coords}, 0, 0, 1.0f, 1.0f, 0, 0, InputDeviceCompat.SOURCE_TOUCHSCREEN, 0);
        Intrinsics.checkNotNullExpressionValue(motionEventObtain, "obtain(...)");
        return motionEventObtain;
    }

    private static final boolean injectStroke$send(long down, long[] $times, ShellService this$0, int $displayId, int[] $xs, int[] $ys, int i, int action) {
        long wait = ($times[i] + down) - SystemClock.uptimeMillis();
        if (wait > 0) {
            SystemClock.sleep(wait);
        }
        MotionEvent e = injectStroke$event$206(down, $times, $xs, $ys, i, action);
        try {
            return inject$default(this$0, e, $displayId, false, 4, null);
        } finally {
            e.recycle();
        }
    }

    private final boolean injectPair(InputEvent down, InputEvent up, int displayId, Function0<Boolean> fallback) {
        Companion companion = INSTANCE;
        if (inject$default(this, down, displayId, false, 4, null)) {
            return inject$default(this, up, displayId, false, 4, null) || inject$default(this, up, displayId, false, 4, null);
        }
        return fallback.invoke().booleanValue();
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean setAudioMuted(String packageName, boolean muted) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return audioMuted(packageName, null, muted);
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean setAudioMutedInUser(String packageName, int userId, boolean muted) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (userId == this.myUser) {
            return audioMuted(packageName, null, muted);
        }
        Integer numOtherUser = otherUser(userId);
        if (numOtherUser != null) {
            return audioMuted(packageName, Integer.valueOf(numOtherUser.intValue()), muted);
        }
        return false;
    }

    private final boolean audioMuted(String packageName, Integer user, boolean muted) {
        synchronized (this.muted) {
            String key = AppAudioKey.INSTANCE.of(packageName, user);
            boolean ok = true;
            if (muted) {
                if (!this.muted.contains(key)) {
                    Pair pairAppops$default = appops$default(this, "get", packageName, user, null, 8, null);
                    int code = ((Number) pairAppops$default.component1()).intValue();
                    String out = (String) pairAppops$default.component2();
                    if (code != 0) {
                        return false;
                    }
                    this.muted.put(key, INSTANCE.parsePlayAudioMode$app_githubDebug(out));
                }
                if (appops("set", packageName, user, "ignore").getFirst().intValue() != 0) {
                    ok = false;
                }
            } else {
                if (appops("set", packageName, user, AudioMuteLedger.INSTANCE.restoreMode(this.muted.get(key))).getFirst().intValue() != 0) {
                    ok = false;
                }
                if (ok) {
                    this.muted.remove(key);
                }
            }
            return ok;
        }
    }

    public final void recoverMuted() {
        synchronized (this.muted) {
            this.muted.restoreAll(new ShellService$recoverMuted$1$1(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean writeRecorded(String key, String mode) {
        Pair<String, Integer> pair = AppAudioKey.INSTANCE.parse(key);
        if (pair == null) {
            return true;
        }
        String pkg = pair.component1();
        Integer user = pair.component2();
        return appops("set", pkg, user, mode).getFirst().intValue() == 0;
    }

    static /* synthetic */ Pair appops$default(ShellService shellService, String str, String str2, Integer num, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return shellService.appops(str, str2, num, str3);
    }

    private final Pair<Integer, String> appops(String verb, String packageName, Integer user, String mode) {
        String u = String.valueOf(user != null ? user.intValue() : this.myUser);
        return mode == null ? sh("appops", verb, "--user", u, packageName, "PLAY_AUDIO") : sh("appops", verb, "--user", u, packageName, "PLAY_AUDIO", mode);
    }

    private final Integer otherUser(int userId) {
        Integer numValueOf = Integer.valueOf(userId);
        int it = numValueOf.intValue();
        if (it >= 0 && it != this.myUser) {
            return numValueOf;
        }
        return null;
    }

    @Override // com.mibot.shell.IMikaShell
    public String getAudioMode(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return audioMode(packageName, null);
    }

    @Override // com.mibot.shell.IMikaShell
    public String getAudioModeInUser(String packageName, int userId) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (userId == this.myUser) {
            return audioMode(packageName, null);
        }
        Integer numOtherUser = otherUser(userId);
        if (numOtherUser != null) {
            return audioMode(packageName, Integer.valueOf(numOtherUser.intValue()));
        }
        return null;
    }

    private final String audioMode(String packageName, Integer user) {
        Pair pairAppops$default = appops$default(this, "get", packageName, user, null, 8, null);
        int code = ((Number) pairAppops$default.component1()).intValue();
        String out = (String) pairAppops$default.component2();
        if (code == 0) {
            return INSTANCE.parsePlayAudioMode$app_githubDebug(out);
        }
        return null;
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean setAudioMode(String packageName, String mode) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return audioMode(packageName, null, mode);
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean setAudioModeInUser(String packageName, int userId, String mode) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (userId == this.myUser) {
            return audioMode(packageName, null, mode);
        }
        Integer numOtherUser = otherUser(userId);
        if (numOtherUser != null) {
            return audioMode(packageName, Integer.valueOf(numOtherUser.intValue()), mode);
        }
        return false;
    }

    private final boolean audioMode(String packageName, Integer user, String mode) {
        if (!MODE_RE.matches(mode)) {
            return false;
        }
        boolean ok = appops("set", packageName, user, AudioMuteLedger.INSTANCE.restoreMode(mode)).getFirst().intValue() == 0;
        if (ok) {
            synchronized (this.muted) {
                this.muted.remove(AppAudioKey.INSTANCE.of(packageName, user));
                Unit unit = Unit.INSTANCE;
            }
        }
        return ok;
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean visibleOnMainScreen(String packageName, int userId) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            return inUseOnMainScreen(packageName, Integer.valueOf(userId));
        } catch (Throwable t) {
            Log.e(TAG, "cannot inspect main-screen tasks", t);
            return true;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public int setClipText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        synchronized (this.clipLock) {
            int i = 2;
            try {
                if (this.clipSaved && !restoreClip()) {
                    return 1;
                }
                if (!this.clipSaved) {
                    if (!canReadClipboard()) {
                        return 1;
                    }
                    ClipData prior = this.clipboard.getPrimaryClip();
                    switch (WhenMappings.$EnumSwitchMapping$2[ShellClip.INSTANCE.read(prior != null, this.clipboard.hasPrimaryClip(), this.clipboard.getPrimaryClipDescription() != null).ordinal()]) {
                        case 1:
                            Log.i(TAG, "setClipText: clip present but unreadable, not replacing");
                            return 1;
                        case 2:
                            Log.i(TAG, "setClipText: user clipboard was empty");
                            break;
                        case 3:
                            Log.i(TAG, "setClipText: user clipboard saved");
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    this.savedClip = prior;
                    this.clipSaved = true;
                }
                ClipData clip = ClipData.newPlainText("Omega", text);
                Intrinsics.checkNotNull(clip);
                suppressOverlay(clip);
                markSensitive(clip);
                this.clipboard.setPrimaryClip(clip);
                this.ourText = text;
                if (nowState(text) == ShellClip.Now.Ours) {
                    i = 0;
                }
                return i;
            } catch (Throwable t) {
                Log.w(TAG, "setClipText failed", t);
            }
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean restoreClip() {
        Object objM13175constructorimpl;
        synchronized (this.clipLock) {
            boolean z = true;
            if (!this.clipSaved) {
                return true;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                ShellService $this$restoreClip_u24lambda_u24216_u24lambda_u24214 = this;
                ClipData prior = $this$restoreClip_u24lambda_u24216_u24lambda_u24214.savedClip;
                ShellClip.Now now = $this$restoreClip_u24lambda_u24216_u24lambda_u24214.nowState($this$restoreClip_u24lambda_u24216_u24lambda_u24214.ourText);
                ShellClip.Restore action = ShellClip.INSTANCE.restore(prior == null, now);
                Log.i(TAG, "restoreClip: now=" + now + " action=" + action);
                switch (WhenMappings.$EnumSwitchMapping$3[action.ordinal()]) {
                    case 1:
                        ShellClipboard shellClipboard = $this$restoreClip_u24lambda_u24216_u24lambda_u24214.clipboard;
                        Intrinsics.checkNotNull(prior);
                        shellClipboard.setPrimaryClip($this$restoreClip_u24lambda_u24216_u24lambda_u24214.suppressOverlay(prior));
                        break;
                    case 2:
                        $this$restoreClip_u24lambda_u24216_u24lambda_u24214.clipboard.clearPrimaryClip();
                        break;
                    case 3:
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                ShellClip.Now after = $this$restoreClip_u24lambda_u24216_u24lambda_u24214.nowState($this$restoreClip_u24lambda_u24216_u24lambda_u24214.ourText);
                if (after == ShellClip.Now.Ours || after == ShellClip.Now.Unreadable) {
                    z = false;
                }
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.w(TAG, "restoreClip failed", it);
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            boolean finished = ((Boolean) objM13175constructorimpl).booleanValue();
            if (finished) {
                this.savedClip = null;
                this.clipSaved = false;
                this.ourText = null;
            }
            return finished;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0038  */
    @Override // com.mibot.shell.IMikaShell
    public String savedClipText() {
        Object objM13175constructorimpl;
        String string;
        ClipData.Item itemAt;
        CharSequence text;
        synchronized (this.clipLock) {
            Object obj = null;
            if (!this.clipSaved) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                ShellService $this$savedClipText_u24lambda_u24219_u24lambda_u24218 = this;
                ClipData it = $this$savedClipText_u24lambda_u24219_u24lambda_u24218.savedClip;
                if (it == null) {
                    string = null;
                } else {
                    if (!(it.getItemCount() > 0)) {
                        it = null;
                    }
                    if (it == null || (itemAt = it.getItemAt(0)) == null || (text = itemAt.getText()) == null) {
                        string = null;
                    } else {
                        string = text.toString();
                    }
                }
                objM13175constructorimpl = Result.m13175constructorimpl(string);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m13181isFailureimpl(objM13175constructorimpl)) {
                obj = objM13175constructorimpl;
            }
            String str = (String) obj;
            if (str == null) {
                str = "";
            }
            return str;
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean restoreClipText(String original, String ours) {
        Object objM13175constructorimpl;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(ours, "ours");
        synchronized (this.clipLock) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ShellService $this$restoreClipText_u24lambda_u24222_u24lambda_u24220 = this;
                ShellClip.Now now = $this$restoreClipText_u24lambda_u24222_u24lambda_u24220.nowState(ours);
                boolean z = true;
                ShellClip.Restore action = ShellClip.INSTANCE.restore(original.length() == 0, now);
                Log.i(TAG, "restoreClipText: now=" + now + " action=" + action);
                switch (WhenMappings.$EnumSwitchMapping$3[action.ordinal()]) {
                    case 1:
                        ShellClipboard shellClipboard = $this$restoreClipText_u24lambda_u24222_u24lambda_u24220.clipboard;
                        ClipData clipDataNewPlainText = ClipData.newPlainText("", original);
                        Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
                        shellClipboard.setPrimaryClip($this$restoreClipText_u24lambda_u24222_u24lambda_u24220.suppressOverlay(clipDataNewPlainText));
                        break;
                    case 2:
                        $this$restoreClipText_u24lambda_u24222_u24lambda_u24220.clipboard.clearPrimaryClip();
                        break;
                    case 3:
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                ShellClip.Now after = $this$restoreClipText_u24lambda_u24222_u24lambda_u24220.nowState(ours);
                if (after == ShellClip.Now.Ours || after == ShellClip.Now.Unreadable) {
                    z = false;
                }
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.w(TAG, "restoreClipText failed", it);
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            zBooleanValue = ((Boolean) objM13175constructorimpl).booleanValue();
        }
        return zBooleanValue;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    private final ShellClip.Now nowState(String ours) {
        boolean z;
        ClipData now = this.clipboard.getPrimaryClip();
        switch (WhenMappings.$EnumSwitchMapping$2[ShellClip.INSTANCE.read(now != null, this.clipboard.hasPrimaryClip(), this.clipboard.getPrimaryClipDescription() != null).ordinal()]) {
            case 1:
                return ShellClip.Now.Unreadable;
            case 2:
                return ShellClip.Now.Empty;
            case 3:
                Intrinsics.checkNotNull(now);
                if (Intrinsics.areEqual(now.getDescription().getLabel(), "Omega") && now.getItemCount() == 1 && ours != null) {
                    CharSequence text = now.getItemAt(0).getText();
                    z = Intrinsics.areEqual(text != null ? text.toString() : null, ours);
                }
                boolean ourClip = z;
                return ourClip ? ShellClip.Now.Ours : ShellClip.Now.Other;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final boolean canReadClipboard() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService $this$canReadClipboard_u24lambda_u24223 = this;
            boolean z = true;
            boolean granted = $this$canReadClipboard_u24lambda_u24223.context.checkPermission(READ_CLIPBOARD_IN_BACKGROUND, Process.myPid(), Process.myUid()) == 0;
            AppOpsManager ops = (AppOpsManager) $this$canReadClipboard_u24lambda_u24223.context.getSystemService(AppOpsManager.class);
            if (!granted || ops.unsafeCheckOpNoThrow(OPSTR_READ_CLIPBOARD, Process.myUid(), ShellContext.SHELL_PACKAGE) != 0) {
                z = false;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    private final ClipData suppressOverlay(ClipData clip) {
        PersistableBundle it = clip.getDescription().getExtras();
        PersistableBundle extras = it != null ? new PersistableBundle(it) : new PersistableBundle();
        extras.putBoolean(EXTRA_SUPPRESS_CLIPBOARD_OVERLAY, true);
        clip.getDescription().setExtras(extras);
        return clip;
    }

    private final ClipData markSensitive(ClipData clip) {
        if (Build.VERSION.SDK_INT < 33) {
            return clip;
        }
        PersistableBundle it = clip.getDescription().getExtras();
        PersistableBundle extras = it != null ? new PersistableBundle(it) : new PersistableBundle();
        extras.putBoolean(EXTRA_IS_SENSITIVE, true);
        clip.getDescription().setExtras(extras);
        return clip;
    }

    @Override // com.mibot.shell.IMikaShell.Stub, android.os.Binder
    public boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
        Intrinsics.checkNotNullParameter(data, "data");
        boolean z = false;
        if (1 <= code && code < 16777216) {
            z = true;
        }
        if (z && Binder.getCallingUid() != this.allowedUid) {
            throw new SecurityException("caller " + Binder.getCallingUid() + " is not allowed");
        }
        return super.onTransact(code, data, reply, flags);
    }

    @Override // com.mibot.shell.IMikaShell
    public int[] identity() {
        return new int[]{Process.myUid(), Process.myPid()};
    }

    @Override // com.mibot.shell.IMikaShell
    public Bundle runSystemCommand(int displayId, String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return !ownDisplay(displayId) ? commandResult(-1, "No task display is active.") : exec(command, Integer.valueOf(displayId));
    }

    @Override // com.mibot.shell.IMikaShell
    public Bundle runCommand(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return exec(command, null);
    }

    public final Function1<Integer, Unit> getOnRestoreWish() {
        return this.onRestoreWish;
    }

    public final void setOnRestoreWish(Function1<? super Integer, Unit> function1) {
        this.onRestoreWish = function1;
    }

    @Override // com.mibot.shell.IMikaShell
    public void setRestoreWish(int flags) {
        Function1<? super Integer, Unit> function1 = this.onRestoreWish;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(flags));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeviceUnlockInput deviceUnlock_delegate$lambda$229(final ShellService this$0) {
        return new DeviceUnlockInput(this$0.context, new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ShellService.deviceUnlock_delegate$lambda$229$lambda$226(this.f$0, (InputEvent) obj));
            }
        }, new Function2() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ShellService.deviceUnlock_delegate$lambda$229$lambda$227(this.f$0, (InputEvent) obj, ((Integer) obj2).intValue()));
            }
        }, new Function1() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ShellService.deviceUnlock_delegate$lambda$229$lambda$228(this.f$0, (List) obj));
            }
        });
    }

    private final DeviceUnlockInput getDeviceUnlock() {
        return (DeviceUnlockInput) this.deviceUnlock.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deviceUnlock_delegate$lambda$229$lambda$226(ShellService this$0, InputEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.inject(it, 0, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deviceUnlock_delegate$lambda$229$lambda$227(ShellService this$0, InputEvent event, int uid) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this$0.injectTo(event, 0, uid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deviceUnlock_delegate$lambda$229$lambda$228(ShellService this$0, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List $this$toTypedArray$iv = it;
        String[] strArr = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
        return this$0.exec((String[]) Arrays.copyOf(strArr, strArr.length)) == 0;
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean wakeDevice() {
        return getDeviceUnlock().wake();
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean dismissDeviceKeyguard() {
        return getDeviceUnlock().dismiss();
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean revealDeviceCredential() {
        return getDeviceUnlock().reveal();
    }

    @Override // com.mibot.shell.IMikaShell
    public boolean enterDeviceCredential(int kind, byte[] credential) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        return getDeviceUnlock().enter(kind, credential);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle commandResult(int code, String output) {
        Bundle $this$commandResult_u24lambda_u24230 = new Bundle();
        $this$commandResult_u24lambda_u24230.putInt("exitCode", code);
        $this$commandResult_u24lambda_u24230.putString("output", output);
        return $this$commandResult_u24lambda_u24230;
    }

    private final Bundle exec(String command, Integer displayId) throws InterruptedException, UnsupportedEncodingException {
        if (StringsKt.isBlank(command) || command.length() > 4000) {
            return commandResult(-1, "Invalid command length.");
        }
        try {
            ProcessBuilder $this$exec_u24lambda_u24231 = new ProcessBuilder("/system/bin/sh", "-c", command).redirectErrorStream(true);
            if (displayId != null) {
                Map<String, String> mapEnvironment = $this$exec_u24lambda_u24231.environment();
                Intrinsics.checkNotNullExpressionValue(mapEnvironment, "environment(...)");
                mapEnvironment.put("MIKA_DISPLAY_ID", displayId.toString());
            }
            final Process process = $this$exec_u24lambda_u24231.start();
            final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            Thread reader = new Thread(new Runnable() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    ShellService.exec$lambda$234(this.f$0, process, bytes);
                }
            });
            reader.setDaemon(true);
            reader.start();
            boolean finished = process.waitFor(CMD_TIMEOUT_S, TimeUnit.SECONDS);
            if (!finished) {
                process.destroyForcibly();
            }
            reader.join(1000L);
            String output = bytes.toString(Charsets.UTF_8.name()) + (bytes.size() >= 65536 ? "\n[output truncated]" : "");
            return commandResult(finished ? process.exitValue() : -1, output);
        } catch (Throwable t) {
            String message = t.getMessage();
            if (message == null) {
                message = "Command could not start.";
            }
            return commandResult(-1, message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exec$lambda$234(ShellService this$0, Process $process, ByteArrayOutputStream $bytes) {
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStream = $process.getInputStream();
            try {
                InputStream input = inputStream;
                byte[] buffer = new byte[4096];
                while (true) {
                    int count = input.read(buffer);
                    if (count < 0) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStream, null);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        return;
                    } else if ($bytes.size() < 65536) {
                        $bytes.write(buffer, 0, Math.min(count, 65536 - $bytes.size()));
                    }
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
    }

    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:568)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:594)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    @Override // com.mibot.shell.IMikaShell
    public ParcelFileDescriptor openDevtoolsSocket(String name) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(name, "name");
        Integer numPidOf = DevtoolsSocket.INSTANCE.pidOf(name);
        ParcelFileDescriptor parcelFileDescriptorDup = null;
        if (numPidOf == null) {
            return null;
        }
        int pid = numPidOf.intValue();
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            objM13175constructorimpl = Result.m13175constructorimpl(DevtoolsSocket.INSTANCE.procUid(FilesKt.readText$default(new File("/proc/" + pid + "/status"), null, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Integer uid = (Integer) objM13175constructorimpl;
        int i = this.allowedUid;
        if (uid == null || uid.intValue() != i) {
            Log.w(TAG, "devtools socket refused: pid " + pid + " is not Mika's (uid " + uid + ")");
            return null;
        }
        LocalSocket socket = new LocalSocket();
        try {
            try {
                socket.connect(new LocalSocketAddress(name, LocalSocketAddress.Namespace.ABSTRACT));
                parcelFileDescriptorDup = ParcelFileDescriptor.dup(socket.getFileDescriptor());
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    ShellService shellService2 = this;
                    socket.close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th3) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    socket.close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th4));
                }
                throw th3;
            }
        } catch (Exception e) {
            Log.w(TAG, "devtools socket " + name + ": " + e.getMessage());
            try {
                Result.Companion companion7 = Result.INSTANCE;
                socket.close();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th5) {
                th = th5;
                Result.Companion companion8 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        return parcelFileDescriptorDup;
    }

    @Override // com.mibot.shell.IMikaShell
    public void releaseAll() {
        Iterable iterablePackages;
        Pair pair;
        restoreClip();
        synchronized (this.muted) {
            iterablePackages = this.muted.packages();
        }
        Iterable $this$forEach$iv = iterablePackages;
        for (Object element$iv : $this$forEach$iv) {
            String key = (String) element$iv;
            Pair<String, Integer> pair2 = AppAudioKey.INSTANCE.parse(key);
            if (pair2 != null) {
                String pkg = pair2.component1();
                Integer user = pair2.component2();
                audioMuted(pkg, user, false);
            } else {
                synchronized (this.muted) {
                    this.muted.remove(key);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        getAwake().stopAll();
        synchronized (this.displays) {
            Collection<VirtualDisplay> collectionValues = this.displays.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            List list = CollectionsKt.toList(collectionValues);
            this.displays.clear();
            DisplayOrientationWatch displayOrientationWatch = this.orientationWatch;
            this.orientationWatch = null;
            pair = TuplesKt.to(list, displayOrientationWatch);
        }
        Iterable all = (List) pair.component1();
        DisplayOrientationWatch watch = (DisplayOrientationWatch) pair.component2();
        if (watch != null) {
            watch.close();
        }
        Iterable $this$forEach$iv2 = all;
        for (Object element$iv2 : $this$forEach$iv2) {
            VirtualDisplay it = (VirtualDisplay) element$iv2;
            it.release();
        }
    }

    @Override // com.mibot.shell.IMikaShell
    public void destroy() {
        releaseAll();
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private final void setFullscreenWindowingMode(int displayId) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            Object wm = Class.forName("android.view.WindowManagerGlobal").getMethod("getWindowManagerService", new Class[0]).invoke(null, new Object[0]);
            Intrinsics.checkNotNull(wm);
            objM13175constructorimpl = Result.m13175constructorimpl(wm.getClass().getMethod("setWindowingMode", Integer.TYPE, Integer.TYPE).invoke(wm, Integer.valueOf(displayId), 1));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "setWindowingMode failed, falling back to wm", it);
            if (exec("wm", "set-display-windowing-mode", "-d", String.valueOf(displayId), "1") != 0) {
                Log.w(TAG, "could not set fullscreen windowing mode on display " + displayId);
            }
        }
    }

    private final void setImePolicy(int displayId) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            Object wm = Class.forName("android.view.WindowManagerGlobal").getMethod("getWindowManagerService", new Class[0]).invoke(null, new Object[0]);
            Intrinsics.checkNotNull(wm);
            objM13175constructorimpl = Result.m13175constructorimpl(wm.getClass().getMethod("setDisplayImePolicy", Integer.TYPE, Integer.TYPE).invoke(wm, Integer.valueOf(displayId), 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "setDisplayImePolicy failed", it);
        }
    }

    static /* synthetic */ boolean inject$default(ShellService shellService, InputEvent inputEvent, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return shellService.inject(inputEvent, i, z);
    }

    private final boolean inject(InputEvent event, int displayId, boolean waitForFinish) {
        try {
            event.getClass().getMethod("setDisplayId", Integer.TYPE).invoke(event, Integer.valueOf(displayId));
            Object manager = inputManager();
            Object objInvoke = manager.getClass().getMethod("injectInputEvent", InputEvent.class, Integer.TYPE).invoke(manager, event, Integer.valueOf(INSTANCE.injectMode$app_githubDebug(event instanceof KeyEvent, waitForFinish)));
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Throwable t) {
            Log.w(TAG, "injectInputEvent failed", t);
            return false;
        }
    }

    private final boolean injectTo(InputEvent event, int displayId, int targetUid) {
        try {
            event.getClass().getMethod("setDisplayId", Integer.TYPE).invoke(event, Integer.valueOf(displayId));
            Object manager = inputManager();
            Object objInvoke = manager.getClass().getMethod("injectInputEvent", InputEvent.class, Integer.TYPE, Integer.TYPE).invoke(manager, event, 2, Integer.valueOf(targetUid));
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Throwable t) {
            Throwable cause = t.getCause();
            if (cause == null) {
                cause = t;
            }
            Log.w(TAG, "targeted injectInputEvent failed: " + cause.getClass().getSimpleName());
            return false;
        }
    }

    private final Object inputManager() throws IllegalAccessException, InvocationTargetException {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Class.forName("android.hardware.input.InputManagerGlobal").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        if (objM13175constructorimpl != null) {
            return objM13175constructorimpl;
        }
        Object objInvoke = Class.forName("android.hardware.input.InputManager").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        Intrinsics.checkNotNull(objInvoke);
        return objInvoke;
    }

    private final int exec(String... cmd) {
        return sh((String[]) Arrays.copyOf(cmd, cmd.length)).getFirst().intValue();
    }

    private final Pair<Integer, String> sh(String... cmd) throws InterruptedException {
        try {
            final Process p = new ProcessBuilder((String[]) Arrays.copyOf(cmd, cmd.length)).redirectErrorStream(true).start();
            final AtomicReference output = new AtomicReference("");
            Thread $this$sh_u24lambda_u24253 = new Thread(new Runnable() { // from class: com.mibot.cap.phone.shell.ShellService$$ExternalSyntheticLambda20
                @Override // java.lang.Runnable
                public final void run() {
                    ShellService.sh$lambda$252(output, this, p);
                }
            });
            $this$sh_u24lambda_u24253.setDaemon(true);
            $this$sh_u24lambda_u24253.start();
            if (!p.waitFor(CMD_TIMEOUT_S, TimeUnit.SECONDS)) {
                p.destroyForcibly();
                Log.w(TAG, "exec " + ArraysKt.joinToString$default(cmd, StringUtils.SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + " timed out");
                return TuplesKt.to(-1, "");
            }
            $this$sh_u24lambda_u24253.join(1000L);
            return TuplesKt.to(Integer.valueOf(p.exitValue()), output.get());
        } catch (Throwable t) {
            Log.w(TAG, "exec " + ArraysKt.joinToString$default(cmd, StringUtils.SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + " failed", t);
            return TuplesKt.to(-1, "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh$lambda$252(AtomicReference $output, ShellService this$0, Process $p) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStream = $p.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            objM13175constructorimpl = Result.m13175constructorimpl(TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = "";
        }
        $output.set(objM13175constructorimpl);
    }

    /* JADX INFO: compiled from: ShellService.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020BH\u0000¢\u0006\u0002\bCJ\u001d\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020B2\u0006\u0010F\u001a\u00020BH\u0000¢\u0006\u0002\bGJ;\u0010H\u001a\u00020B2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020B0J2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020B0J2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020B0JH\u0080\bø\u0001\u0000¢\u0006\u0002\bMJ\u0015\u0010N\u001a\u00020B2\u0006\u0010O\u001a\u00020PH\u0000¢\u0006\u0002\bQJ9\u0010U\u001a\u00020B2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00050W2\b\u0010X\u001a\u0004\u0018\u00010\u00072\u0006\u0010Y\u001a\u00020\u00052\b\u0010Z\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b[\u0010\\J\u0015\u0010]\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\u0005H\u0000¢\u0006\u0002\b_R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001f\u0010$\u001a\u0006\u0012\u0002\b\u00030%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010'R\u001f\u0010*\u001a\u0006\u0012\u0002\b\u00030%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b+\u0010'R\u000e\u0010-\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006`"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellService$Companion;", "", "<init>", "()V", "TAG", "", "MAX_TASKS", "", "TAP_MS", "", "STROKE_MAX_POINTS", "STROKE_MAX_MS", "CMD_TIMEOUT_S", "COMMAND_OUTPUT_MAX", "READER_JOIN_MS", "MODE_RE", "Lkotlin/text/Regex;", "PER_USER_RANGE", "START_OK", "START_IN_USE_ON_MAIN", "START_NOT_FOUND", "START_ERROR", "START_OK_COLD_IGNORED", "START_UNRESOLVED", "START_INVALID_LINK", "START_IN_USE_BY_OTHER", "START_USER_NOT_ALLOWED", "KEY_COPY_USERS", "KEY_COPY_SUMMARY", "PROFILE_API_VISIBILITY_HIDDEN", "CLIP_SET", "CLIP_UNREADABLE", "CLIP_FAILED", "CLIP_LABEL", "OPSTR_READ_CLIPBOARD", "READ_CLIPBOARD_IN_BACKGROUND", "TASK_INFO", "Ljava/lang/Class;", "getTASK_INFO", "()Ljava/lang/Class;", "TASK_INFO$delegate", "Lkotlin/Lazy;", "WCT", "getWCT", "WCT$delegate", "INJECT_MODE_ASYNC", "INJECT_MODE_WAIT_FOR_RESULT", "INJECT_MODE_WAIT_FOR_FINISH", "VIRTUAL_KEYBOARD", "USER_CURRENT", "ACTIVITY_TYPE_UNDEFINED", "ACTIVITY_TYPE_STANDARD", "FLAG_PUBLIC", "FLAG_OWN_CONTENT_ONLY", "FLAG_SUPPORTS_TOUCH", "FLAG_ROTATES_WITH_CONTENT", "FLAG_DESTROY_CONTENT_ON_REMOVAL", "FLAG_TRUSTED", "FLAG_OWN_DISPLAY_GROUP", "FLAG_ALWAYS_UNLOCKED", "FLAG_TOUCH_FEEDBACK_DISABLED", "FLAG_OWN_FOCUS", "FLAG_STEAL_TOP_FOCUS_DISABLED", "displayFlags", "sdk", "trusted", "", "displayFlags$app_githubDebug", "injectMode", "key", "waitForFinish", "injectMode$app_githubDebug", "sendPair", "down", "Lkotlin/Function0;", "up", "fallback", "sendPair$app_githubDebug", "retryWithoutTrust", "t", "", "retryWithoutTrust$app_githubDebug", "IME_POLICY", "EXTRA_IS_SENSITIVE", "EXTRA_SUPPRESS_CLIPBOARD_OVERLAY", "sameCopy", "taskPackages", "", "taskUser", "packageName", "userId", "sameCopy$app_githubDebug", "(Ljava/util/Collection;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Z", "parsePlayAudioMode", "output", "parsePlayAudioMode$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class<?> getTASK_INFO() {
            Object value = ShellService.TASK_INFO$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Class) value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class<?> getWCT() {
            Object value = ShellService.WCT$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Class) value;
        }

        public final int displayFlags$app_githubDebug(int sdk, boolean trusted) {
            int flags = 457;
            if (sdk >= 33) {
                flags = 457 | 8192;
                if (trusted) {
                    flags = flags | 1024 | 2048 | 4096;
                }
            }
            if (sdk >= 34 && trusted) {
                return flags | 16384 | 65536;
            }
            return flags;
        }

        public final int injectMode$app_githubDebug(boolean key, boolean waitForFinish) {
            if (waitForFinish) {
                return 2;
            }
            return key ? 1 : 0;
        }

        public final boolean sendPair$app_githubDebug(Function0<Boolean> down, Function0<Boolean> up, Function0<Boolean> fallback) {
            Intrinsics.checkNotNullParameter(down, "down");
            Intrinsics.checkNotNullParameter(up, "up");
            Intrinsics.checkNotNullParameter(fallback, "fallback");
            if (down.invoke().booleanValue()) {
                return up.invoke().booleanValue() || up.invoke().booleanValue();
            }
            return fallback.invoke().booleanValue();
        }

        public final boolean retryWithoutTrust$app_githubDebug(Throwable t) {
            Intrinsics.checkNotNullParameter(t, "t");
            return t instanceof SecurityException;
        }

        public final boolean sameCopy$app_githubDebug(Collection<String> taskPackages, Integer taskUser, String packageName, Integer userId) {
            Intrinsics.checkNotNullParameter(taskPackages, "taskPackages");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return taskPackages.contains(packageName) && (userId == null || taskUser == null || Intrinsics.areEqual(taskUser, userId));
        }

        public final String parsePlayAudioMode$app_githubDebug(String output) {
            Intrinsics.checkNotNullParameter(output, "output");
            String setMode = AudioMuteLedger.INSTANCE.parseSetMode(output);
            return setMode == null ? "default" : setMode;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class TASK_INFO_delegate$lambda$254() {
        return Class.forName("android.app.TaskInfo");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class WCT_delegate$lambda$255() {
        return Class.forName("android.window.WindowContainerTransaction");
    }
}
