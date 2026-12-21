package com.mibot.cap.web.cdp;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: DesktopProfile.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000bJ\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bJ,\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bJ$\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017JT\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020$J\u0016\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005J\u001d\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010,\u001a\u00020-¢\u0006\u0002\u0010.J%\u0010/\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010+¢\u0006\u0002\u00101J\u0018\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\u00120\u0017J9\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\u00122\u0006\u00104\u001a\u00020$2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010+¢\u0006\u0002\u00105J\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\u0012J\u0006\u00108\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R \u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00120\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/mibot/cap/web/cdp/DesktopProfile;", "", "<init>", "()V", "WIDTH", "", "FALLBACK_HEIGHT", "HOST_WIDTH", "HOST_HEIGHT", "HOST_DPI", "NAVIGATOR_PLATFORM", "", "PLATFORM", "WINDOW_CHROME_PX", "WEBVIEW_BRAND", "CHROME", "Lkotlin/text/Regex;", "version", "Lkotlin/Pair;", "defaultUa", "userAgent", "major", "brands", "", "Lcom/mibot/cap/web/cdp/Brand;", "engine", "full", "userAgentOverride", "Lkotlinx/serialization/json/JsonObject;", "metadata", "fullVersion", "platform", "platformVersion", "architecture", "model", "mobile", "", "bitness", "wow64", "height", "viewW", "viewH", "fitScale", "", "density", "", "(IF)Ljava/lang/Double;", "metricsOverride", "scale", "(IILjava/lang/Double;)Lkotlinx/serialization/json/JsonObject;", "emulationCalls", "viewportCall", "handOperated", "(ZIILjava/lang/Double;)Lkotlin/Pair;", "clearMediaCall", "DESKTOP_MEDIA", "identityScript", "IDENTITY_SCRIPT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DesktopProfile {
    public static final int FALLBACK_HEIGHT = 800;
    public static final int HOST_DPI = 160;
    public static final int HOST_HEIGHT = 800;
    public static final int HOST_WIDTH = 1280;
    public static final String NAVIGATOR_PLATFORM = "Linux x86_64";
    public static final String PLATFORM = "Linux";
    private static final String WEBVIEW_BRAND = "Android WebView";
    public static final int WIDTH = 1280;
    public static final int WINDOW_CHROME_PX = 85;
    public static final DesktopProfile INSTANCE = new DesktopProfile();
    private static final Regex CHROME = new Regex("Chrome/(\\d+)((?:\\.\\d+)*)");
    private static final List<Pair<String, String>> DESKTOP_MEDIA = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("pointer", "fine"), TuplesKt.to("any-pointer", "fine"), TuplesKt.to("hover", "hover"), TuplesKt.to("any-hover", "hover")});
    private static final String IDENTITY_SCRIPT = "\n(function desktopIdentity(W) {\n  'use strict';\n  try { if (!W.navigator || W.navigator.maxTouchPoints === 0) return; } catch (e) { return; }\n  var FP = W.Function.prototype, readSource = FP.toString, ours = new Set(), lists = new WeakMap();\n  function ownFn(fn) { ours.add(readSource.call(fn)); return fn; }\n  function accessor(target, prop, answer) {\n    var old = target && Object.getOwnPropertyDescriptor(target, prop);\n    if (!old || typeof old.get !== 'function' || !old.configurable) return;\n    var realGet = old.get;\n    var get = ownFn(Object.getOwnPropertyDescriptor({ get [prop]() { return answer(realGet.call(this), this); } }, prop).get);\n    Object.defineProperty(target, prop, { get: get, set: old.set, enumerable: old.enumerable, configurable: true });\n  }\n  function method(target, prop, body) {\n    var old = target && Object.getOwnPropertyDescriptor(target, prop);\n    if (!old || typeof old.value !== 'function' || !old.configurable) return;\n    var real = old.value;\n    var fn = ownFn({ [prop]() { return body.call(this, real, arguments); } }[prop]);\n    Object.defineProperty(fn, 'length', { value: real.length, configurable: true });\n    Object.defineProperty(target, prop, { value: fn, writable: old.writable, enumerable: old.enumerable, configurable: true });\n  }\n  function constant(v) { return function () { return v; }; }\n\n  method(FP, 'toString', function (real, args) {\n    var text = real.apply(this, args);\n    return ours.has(text) ? 'function ' + this.name + '() { [native code] }' : text;\n  });\n\n  var nav = W.Navigator && W.Navigator.prototype;\n  accessor(nav, 'maxTouchPoints', constant(0));\n  accessor(nav, 'platform', constant('__PLATFORM__'));\n  accessor(nav, 'webdriver', constant(false));\n\n  [W, W.Document && W.Document.prototype, W.Element && W.Element.prototype,\n   W.HTMLElement && W.HTMLElement.prototype, W.SVGElement && W.SVGElement.prototype].forEach(function (o) {\n    if (!o) return;\n    ['ontouchstart', 'ontouchend', 'ontouchmove', 'ontouchcancel'].forEach(function (p) {\n      var d = Object.getOwnPropertyDescriptor(o, p);\n      if (d && d.configurable) delete o[p];\n    });\n  });\n  method(W.Document && W.Document.prototype, 'createEvent', function (real, args) {\n    if (args.length && /^\\s*touchevents?\\s*$/i.test(String(args[0]))) {\n      throw new W.DOMException(\"Failed to execute 'createEvent' on 'Document': The provided event type ('\" + args[0] + \"') is invalid.\", 'NotSupportedError');\n    }\n    return real.apply(this, args);\n  });\n\n  var FEATURE = /\\(\\s*(any-)?(pointer|hover)\\s*(?::\\s*([a-z-]+)\\s*)?\\)/gi;\n  var TRUE_Q = '(min-width: 0px)', FALSE_Q = '(max-width: 0px) and (min-width: 1px)';\n  function asMouse(all, any, feature, value) {\n    if (!value) return TRUE_Q;\n    value = value.toLowerCase();\n    return (feature.toLowerCase() === 'pointer' ? value === 'fine' : value === 'hover') ? TRUE_Q : FALSE_Q;\n  }\n  method(W, 'matchMedia', function (real, args) {\n    if (!args.length) return real.apply(this, args);\n    var query = String(args[0]);\n    FEATURE.lastIndex = 0;\n    if (!FEATURE.test(query)) return real.apply(this, args);\n    var list = real.call(this, query.replace(FEATURE, asMouse));\n    lists.set(list, real.call(this, query).media);\n    return list;\n  });\n  accessor(W.MediaQueryList && W.MediaQueryList.prototype, 'media', function (v, self) { return lists.has(self) ? lists.get(self) : v; });\n\n  accessor(W, 'outerWidth', function () { return W.innerWidth; });\n  accessor(W, 'outerHeight', function () { return W.innerHeight + __CHROME_PX__; });\n\n  var conn = W.NetworkInformation && W.NetworkInformation.prototype;\n  ['type', 'ontypechange'].forEach(function (p) {\n    var d = conn && Object.getOwnPropertyDescriptor(conn, p);\n    if (d && d.configurable) delete conn[p];\n  });\n\n  if (!('chrome' in W)) Object.defineProperty(W, 'chrome', { value: {}, writable: true, enumerable: true, configurable: true });\n\n  // 脚本里新建的 about:blank / srcdoc 框架不一定经过文档开始注入:第一次被取到时补上同一份\n  var self = desktopIdentity, source = readSource.call(self);\n  function adopt(child) {\n    try { if (!child || child === W || child.navigator.maxTouchPoints === 0) return; } catch (e) { return; }\n    try { child.Function('W', 'return (' + source + ')(W);')(child); } catch (e) { try { self(child); } catch (e2) {} }\n  }\n  var frame = W.HTMLIFrameElement && W.HTMLIFrameElement.prototype;\n  accessor(frame, 'contentWindow', function (v) { adopt(v); return v; });\n  accessor(frame, 'contentDocument', function (v) { if (v) adopt(v.defaultView); return v; });\n})(window);\n";
    public static final int $stable = 8;

    private DesktopProfile() {
    }

    public final Pair<String, String> version(String defaultUa) {
        Intrinsics.checkNotNullParameter(defaultUa, "defaultUa");
        MatchResult m = Regex.find$default(CHROME, defaultUa, 0, 2, null);
        if (m == null) {
            return null;
        }
        String str = m.getGroupValues().get(1);
        String str2 = m.getGroupValues().get(1);
        return TuplesKt.to(str, new StringBuilder().append((Object) str2).append((Object) m.getGroupValues().get(2)).toString());
    }

    public final String userAgent(String major) {
        Intrinsics.checkNotNullParameter(major, "major");
        return "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/" + major + ".0.0.0 Safari/537.36";
    }

    public final List<Brand> brands(List<Brand> engine, String major, String full) {
        boolean z;
        Intrinsics.checkNotNullParameter(major, "major");
        Intrinsics.checkNotNullParameter(full, "full");
        if (engine != null) {
            List<Brand> $this$filter$iv = engine;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Brand it = (Brand) element$iv$iv;
                if (!Intrinsics.areEqual(it.getBrand(), WEBVIEW_BRAND)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List l = (List) destination$iv$iv;
            List $this$any$iv = l;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it2.next();
                    Brand it3 = (Brand) element$iv;
                    if (Intrinsics.areEqual(it3.getBrand(), "Chromium")) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (!z) {
                l = null;
            }
            if (l != null) {
                return l;
            }
        }
        return CollectionsKt.listOf((Object[]) new Brand[]{new Brand("Chromium", major, full), new Brand("Not_A Brand", "24", "24.0.0.0")});
    }

    public final JsonObject userAgentOverride(String major, String full, List<Brand> brands) {
        Intrinsics.checkNotNullParameter(major, "major");
        Intrinsics.checkNotNullParameter(full, "full");
        Intrinsics.checkNotNullParameter(brands, "brands");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "userAgent", INSTANCE.userAgent(major));
        JsonElementBuildersKt.put(builder$iv, "platform", NAVIGATOR_PLATFORM);
        builder$iv.put("userAgentMetadata", INSTANCE.metadata(brands, full, PLATFORM, "", "x86", "", false, "64", false));
        return builder$iv.build();
    }

    public final JsonObject metadata(List<Brand> brands, String fullVersion, String platform, String platformVersion, String architecture, String model, boolean mobile, String bitness, boolean wow64) {
        Intrinsics.checkNotNullParameter(brands, "brands");
        Intrinsics.checkNotNullParameter(fullVersion, "fullVersion");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(platformVersion, "platformVersion");
        Intrinsics.checkNotNullParameter(architecture, "architecture");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(bitness, "bitness");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        List<Brand> $this$map$iv = brands;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        Iterator it = $this$mapTo$iv$iv.iterator();
        while (true) {
            Iterable $this$map$iv2 = $this$map$iv;
            if (!it.hasNext()) {
                break;
            }
            Object item$iv$iv = it.next();
            Brand b = (Brand) item$iv$iv;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, "brand", b.getBrand());
            JsonElementBuildersKt.put(builder$iv2, "version", b.getMajor());
            destination$iv$iv.add(builder$iv2.build());
            $this$map$iv = $this$map$iv2;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
        }
        builder$iv.put("brands", new JsonArray((List) destination$iv$iv));
        List<Brand> $this$map$iv3 = brands;
        int $i$f$map = 0;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv2 : $this$map$iv3) {
            Brand b2 = (Brand) item$iv$iv2;
            JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv3, "brand", b2.getBrand());
            JsonElementBuildersKt.put(builder$iv3, "version", b2.getFull());
            destination$iv$iv2.add(builder$iv3.build());
            $this$map$iv3 = $this$map$iv3;
            $i$f$map = $i$f$map;
        }
        builder$iv.put("fullVersionList", new JsonArray((List) destination$iv$iv2));
        JsonElementBuildersKt.put(builder$iv, "fullVersion", fullVersion);
        JsonElementBuildersKt.put(builder$iv, "platform", platform);
        JsonElementBuildersKt.put(builder$iv, "platformVersion", platformVersion);
        JsonElementBuildersKt.put(builder$iv, "architecture", architecture);
        JsonElementBuildersKt.put(builder$iv, "model", model);
        JsonElementBuildersKt.put(builder$iv, "mobile", Boolean.valueOf(mobile));
        JsonElementBuildersKt.put(builder$iv, "bitness", bitness);
        JsonElementBuildersKt.put(builder$iv, "wow64", Boolean.valueOf(wow64));
        return builder$iv.build();
    }

    public final int height(int viewW, int viewH) {
        if (viewW <= 0 || viewH <= 0) {
            return 800;
        }
        return MathKt.roundToInt((((double) viewH) * 1280.0d) / ((double) viewW));
    }

    public final Double fitScale(int viewW, float density) {
        if (viewW <= 0 || density <= 0.0f) {
            return null;
        }
        return Double.valueOf(((double) viewW) / (((double) 1280) * ((double) density)));
    }

    public final JsonObject metricsOverride(int viewW, int viewH, Double scale) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        int h = INSTANCE.height(viewW, viewH);
        JsonElementBuildersKt.put(builder$iv, "width", (Number) 1280);
        JsonElementBuildersKt.put(builder$iv, "height", Integer.valueOf(h));
        boolean z = true;
        JsonElementBuildersKt.put(builder$iv, "deviceScaleFactor", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "mobile", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "screenWidth", (Number) 1280);
        JsonElementBuildersKt.put(builder$iv, "screenHeight", Integer.valueOf(h + 85));
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        if (1280 < h + 85) {
            z = false;
        }
        boolean landscape = z;
        JsonElementBuildersKt.put(builder$iv2, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, landscape ? "landscapePrimary" : "portraitPrimary");
        JsonElementBuildersKt.put(builder$iv2, "angle", (Number) 0);
        Unit unit = Unit.INSTANCE;
        builder$iv.put("screenOrientation", builder$iv2.build());
        if (scale != null) {
            double it = scale.doubleValue();
            JsonElementBuildersKt.put(builder$iv, "scale", Double.valueOf(it));
        }
        return builder$iv.build();
    }

    public final List<Pair<String, JsonObject>> emulationCalls() {
        Pair[] pairArr = new Pair[3];
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "enabled", (Boolean) false);
        Unit unit = Unit.INSTANCE;
        pairArr[0] = TuplesKt.to("Emulation.setTouchEmulationEnabled", builder$iv.build());
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "enabled", (Boolean) false);
        Unit unit2 = Unit.INSTANCE;
        pairArr[1] = TuplesKt.to("Emulation.setEmitTouchEventsForMouse", builder$iv2.build());
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
        int i = 0;
        Iterable $this$map$iv = DESKTOP_MEDIA;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            String n = (String) pair.component1();
            String v = (String) pair.component2();
            JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv4, HintConstants.AUTOFILL_HINT_NAME, n);
            JsonElementBuildersKt.put(builder$iv4, "value", v);
            destination$iv$iv.add(builder$iv4.build());
            $i$f$buildJsonObject = $i$f$buildJsonObject;
            i = i;
        }
        builder$iv3.put("features", new JsonArray((List) destination$iv$iv));
        Unit unit3 = Unit.INSTANCE;
        pairArr[2] = TuplesKt.to("Emulation.setEmulatedMedia", builder$iv3.build());
        return CollectionsKt.listOf((Object[]) pairArr);
    }

    public final Pair<String, JsonObject> viewportCall(boolean handOperated, int viewW, int viewH, Double scale) {
        return handOperated ? TuplesKt.to("Emulation.clearDeviceMetricsOverride", new JsonObject(MapsKt.emptyMap())) : TuplesKt.to("Emulation.setDeviceMetricsOverride", metricsOverride(viewW, viewH, scale));
    }

    public final Pair<String, JsonObject> clearMediaCall() {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        builder$iv.put("features", new JsonArray(CollectionsKt.emptyList()));
        return TuplesKt.to("Emulation.setEmulatedMedia", builder$iv.build());
    }

    public final String identityScript() {
        return StringsKt.replace$default(StringsKt.replace$default(IDENTITY_SCRIPT, "__PLATFORM__", NAVIGATOR_PLATFORM, false, 4, (Object) null), "__CHROME_PX__", "85", false, 4, (Object) null);
    }
}
