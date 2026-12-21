package com.mibot.core.cap.web;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.script.JsSource;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.mcp.oauth.MCPOAuthConfig;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: PageScripts.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0019\u001a\u00020\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0002J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005J\u0010\u0010 \u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u0005J\u000e\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020%J\u001e\u0010)\u001a\u00020'2\u0006\u0010(\u001a\u00020%2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020'J\u0010\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u0005J\u0016\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020%J\u001c\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b092\u0006\u0010:\u001a\u00020%R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u000e\u0010\u0016\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010!\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/mibot/core/cap/web/PageScriptProtocol;", "", "<init>", "()V", "SOURCE_URL", "", "PRELUDE_URL", "MAX_WAIT_MS", "", "WORLD_PREFIX", "READER_WORLD_PREFIX", "SECRET_MASK", "SECRET_AUTOCOMPLETE", "", "getSECRET_AUTOCOMPLETE", "()Ljava/util/List;", "SECRET_INPUT_TYPES", "getSECRET_INPUT_TYPES", "ALLOWED_GLOBALS", "getALLOWED_GLOBALS", "RESERVED", "getRESERVED$core", "LINE_OFFSET", "json", "Lkotlinx/serialization/json/Json;", "js", "v", "PRELUDE", "getPRELUDE", "()Ljava/lang/String;", "run", "code", "codeProblem", "READER", "getREADER", "read", "spec", "Lkotlinx/serialization/json/JsonObject;", "requestFromScript", "", "params", "navigationOutsideAction", "mainFrameId", "inAction", "SCRIPT_URLS", "", "TAKE", "parseCall", "Lcom/mibot/core/cap/web/ScriptCall;", "payload", "settle", "id", "result", "END", "STACK_LINE", "Lkotlin/text/Regex;", "error", "Lkotlin/Pair;", "details", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageScriptProtocol {
    public static final String END = "globalThis.__mikaEnd && globalThis.__mikaEnd()";
    private static final int LINE_OFFSET = 4;
    public static final int MAX_WAIT_MS = 10000;
    public static final String READER_WORLD_PREFIX = "mika-reader-";
    public static final String SECRET_MASK = "***";
    public static final String TAKE = "globalThis.__mikaTake()";
    public static final String WORLD_PREFIX = "mika-script-";
    public static final PageScriptProtocol INSTANCE = new PageScriptProtocol();
    private static final List<String> SECRET_AUTOCOMPLETE = CollectionsKt.listOf((Object[]) new String[]{"current-password", "new-password", "cc-number", "cc-csc", "cc-exp", "cc-exp-month", "cc-exp-year", "one-time-code"});
    private static final List<String> SECRET_INPUT_TYPES = CollectionsKt.listOf((Object[]) new String[]{HintConstants.AUTOFILL_HINT_PASSWORD, "hidden"});
    private static final List<String> ALLOWED_GLOBALS = CollectionsKt.listOf((Object[]) new String[]{"undefined", "NaN", "Infinity", "Object", "Array", "Number", "Boolean", "String", "Symbol", "BigInt", HttpHeaders.DATE, "RegExp", "Promise", "Map", "Set", "WeakMap", "WeakSet", "WeakRef", "JSON", "Math", "Intl", "Reflect", "Proxy", "Error", "AggregateError", "EvalError", "RangeError", "ReferenceError", "SyntaxError", "TypeError", "URIError", "ArrayBuffer", "DataView", "Int8Array", "Uint8Array", "Uint8ClampedArray", "Int16Array", "Uint16Array", "Int32Array", "Uint32Array", "Float32Array", "Float64Array", "BigInt64Array", "BigUint64Array", "parseInt", "parseFloat", "isNaN", "isFinite", "encodeURI", "encodeURIComponent", "decodeURI", "decodeURIComponent", "Iterator"});
    private static final List<String> RESERVED = CollectionsKt.listOf((Object[]) new String[]{"eval", "arguments", "break", "case", "catch", "class", "const", "continue", "debugger", "default", "delete", "do", "else", "enum", "export", "extends", "false", "finally", "for", "function", "if", "import", "in", "instanceof", "new", AbstractJsonLexerKt.NULL, "return", "super", "switch", "this", "throw", "true", "try", "typeof", "var", "void", "while", "with", "yield", "let", MCPOAuthConfig.MODE_STATIC, "implements", "interface", MainScreenWatch.KEY_PACKAGE, "private", "protected", "public", "await", "async", "mika"});
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.cap.web.PageScriptProtocol$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PageScriptProtocol.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final String PRELUDE = StringsKt.trimStart((CharSequence) ("\n(() => {\n  'use strict';\n  const G = globalThis, O = Object;\n  if (O.prototype.hasOwnProperty.call(G, '__mikaRun')) return;\n  const AsyncFunction = O.getPrototypeOf(async function () {}).constructor;\n  const stringify = JSON.stringify, apply = Reflect.apply, timer = G.setTimeout, freeze = O.freeze;\n  const fixed = (o, k, v) => { try { O.defineProperty(o, k, { value: v, writable: false, enumerable: false, configurable: false }); } catch (e) {} };\n  const unavailable = function () { throw new TypeError('not available in web_script: the script has no access to the page; use mika.*'); };\n  // 把字符串当代码跑(会在全局作用域里跑,拿得到全局对象)、调用栈 API(拿得到函数和 this)\n  for (const f of [function () {}, async function () {}, function* () {}, async function* () {}]) fixed(O.getPrototypeOf(f), 'constructor', unavailable);\n  fixed(G, 'eval', unavailable);\n  fixed(G, 'Function', unavailable);\n  fixed(G.Error, 'prepareStackTrace', undefined);\n\n  const pending = new Map();\n  let seq = 0, ended = false;\n  // 发件箱:Kotlin 挂着的 __mikaTake 等在 takers 里,来一条交一条\n  const outbox = [], takers = [];\n  const post = (s) => { const t = takers.shift(); if (t) t(s); else outbox.push(s); };\n  fixed(G, '__mikaTake', () => new Promise((r) => {\n    if (outbox.length) r(outbox.shift()); else if (ended) r(null); else takers.push(r);\n  }));\n  const call = (op, args) => new Promise((resolve, reject) => {\n    if (ended) { reject(new Error('script_ended')); return; }\n    const id = ++seq;\n    pending.set(id, { resolve, reject });\n    post(stringify({ id, op, args: args || {} }));\n  });\n  fixed(G, '__mikaSettle', (id, r) => {\n    const p = pending.get(id);\n    if (!p) return;\n    pending.delete(id);\n    if (r && r.ok) { p.resolve(r.value); return; }\n    const e = new Error(((r && r.error) || 'failed') + (r && r.message ? ': ' + r.message : ''));\n    e.code = r && r.error;\n    p.reject(e);\n  });\n  fixed(G, '__mikaEnd', () => {\n    ended = true;\n    for (const p of pending.values()) p.reject(new Error('script_ended'));\n    pending.clear();\n    for (const t of takers.splice(0)) t(null);\n  });\n  const sleep = (ms) => new Promise((r) => timer(r, ms));\n  const refOf = (r) => (r && typeof r === 'object') ? r.ref : r;\n  const str = (x) => { if (typeof x === 'string') return x; try { return stringify(x); } catch (e) { return String(x); } };\n  const mika = freeze({\n    snapshot: () => call('snapshot'),\n    read: (opts) => call('read', opts || {}),\n    query: (selector, opts) => call('query', { selector, ...(opts || {}) }),\n    queryAll: (selector, opts) => call('queryAll', { selector, ...(opts || {}) }),\n    text: (selector, opts) => call('text', { selector: selector || 'body', ...(opts || {}) }),\n    tap: (ref) => call('tap', { ref: refOf(ref) }),\n    type: (ref, text, opts) => call('type', { ref: refOf(ref), text, enter: !!(opts && opts.enter) }),\n    scroll: (direction, opts) => call('scroll', { direction, ...(opts || {}) }),\n    navigate: (url) => call('navigate', { url }),\n    wait: async (w) => {\n      if (typeof w === 'number') { await sleep(Math.max(0, Math.min(w, 10000))); return true; }\n      if (!w || typeof w.text !== 'string' || !w.text) throw new Error('invalid_arguments: mika.wait takes milliseconds or {text, timeoutMs}');\n      return call('waitText', { text: w.text, timeoutMs: w.timeoutMs });\n    },\n    log: (...xs) => { if (!ended) post(stringify({ id: 0, op: 'log', args: { text: xs.map(str).join(' ') } })); },\n  });\n\n  // 这个世界全局对象上(含原型链)的每个名字都遮住,只放行纯 ECMAScript 内置\n  const ALLOWED = new Set(" + INSTANCE.js(ALLOWED_GLOBALS) + ");\n  const RESERVED = new Set(" + INSTANCE.js(RESERVED) + ");\n  const names = new Set(['globalThis', 'window', 'self', 'document', 'location', 'top', 'parent', 'frames', 'opener']);\n  for (let o = G; o; o = O.getPrototypeOf(o)) for (const k of O.getOwnPropertyNames(o)) {\n    if (/^[A-Za-z_$][\\w$]*$/.test(k) && !ALLOWED.has(k) && !RESERVED.has(k)) names.add(k);\n  }\n  names.add('__mikaRun');\n  const shadow = [...names];\n  const blanks = shadow.map(() => undefined);\n  fixed(G, '__mikaRun', (code) => {\n    // 模型代码放在里层的箭头函数里:它声明的名字(哪怕和遮住的同名)在自己的作用域里,不和参数冲突\n    const fn = new AsyncFunction(...shadow, 'mika', \"'use strict';\\nreturn (async () => {\\n\" + code + '\\n})();\\n//# sourceURL=mika-script.js');\n    return apply(fn, undefined, [...blanks, mika]).then((r) => (r === undefined ? null : stringify(r)));\n  });\n})();\n//# sourceURL=mika-prelude.js\n")).toString();
    private static final String READER = StringsKt.trimStart((CharSequence) ("\n(() => {\n  'use strict';\n  if (Object.prototype.hasOwnProperty.call(globalThis, '__mikaRead')) return;\n  const MASK = '***';\n  const SECRET_AC = new Set(" + INSTANCE.js(SECRET_AUTOCOMPLETE) + ");\n  const SECRET_TYPES = new Set(" + INSTANCE.js(SECRET_INPUT_TYPES) + ");\n  const secret = (el) => {\n    if (el instanceof HTMLInputElement && SECRET_TYPES.has(String(el.type).toLowerCase())) return true;\n    if (!(el instanceof HTMLInputElement) && !(el instanceof HTMLTextAreaElement)) return false;\n    const ac = el.getAttribute('autocomplete');\n    return !!ac && ac.toLowerCase().split(/\\s+/).some((t) => SECRET_AC.has(t));\n  };\n  const clip = (s, n) => (s.length > n ? s.slice(0, n) : s);\n  const textOf = (el) => (secret(el) ? '' : String(el.innerText ?? el.textContent ?? '').trim());\n  const item = (el, f, n) => {\n    const o = { tag: el.tagName.toLowerCase() };\n    if (f.includes('text')) o.text = clip(textOf(el), n);\n    if (f.includes('attrs')) {\n      o.attrs = {};\n      for (const a of el.attributes) {\n        const k = a.name.toLowerCase();\n        if (k.startsWith('on')) continue;\n        o.attrs[k] = k === 'value' && secret(el) ? (a.value ? MASK : '') : clip(a.value, n);\n      }\n    }\n    if (f.includes('value')) {\n      o.value = 'value' in el ? (secret(el) ? (el.value ? MASK : '') : clip(String(el.value), n)) : null;\n      if (el instanceof HTMLInputElement && (el.type === 'checkbox' || el.type === 'radio')) o.checked = el.checked;\n      if (el instanceof HTMLSelectElement) o.selected = Array.from(el.selectedOptions, (x) => clip(x.text, n));\n    }\n    if (f.includes('box')) {\n      const r = el.getBoundingClientRect(), w = innerWidth || 1, h = innerHeight || 1;\n      o.box = { x: Math.round(r.x), y: Math.round(r.y), width: Math.round(r.width), height: Math.round(r.height),\n        center: { x: Math.round(Math.min(999, Math.max(0, (r.x + r.width / 2) / w * 999))), y: Math.round(Math.min(999, Math.max(0, (r.y + r.height / 2) / h * 999)) ) },\n        visible: r.width > 0 && r.height > 0 && r.bottom > 0 && r.right > 0 && r.top < h && r.left < w };\n    }\n    return o;\n  };\n  Object.defineProperty(globalThis, '__mikaRead', { value: (q) => {\n    if (q.mode === 'has') return { ok: true, value: String(document.body ? document.body.innerText : '').includes(q.selector) };\n    let list;\n    try { list = document.querySelectorAll(q.selector); } catch (e) { return { ok: false, error: 'invalid_selector', message: String(e.message) }; }\n    if (q.mode === 'count') return { ok: true, value: list.length };\n    if (q.mode === 'text') {\n      let t = '';\n      for (const el of list) { const s = textOf(el); if (s) t += (t ? '\\n' : '') + s; if (t.length >= q.maxChars) break; }\n      return { ok: true, value: clip(t, q.maxChars) };\n    }\n    const items = [];\n    for (let i = 0; i < list.length && items.length < q.limit; i++) items.push(item(list[i], q.fields, q.maxChars));\n    return { ok: true, value: q.mode === 'one' ? (items[0] || null) : { items, total: list.length } };\n  } });\n})();\n")).toString();
    public static final String SOURCE_URL = "mika-script.js";
    public static final String PRELUDE_URL = "mika-prelude.js";
    private static final Set<String> SCRIPT_URLS = SetsKt.setOf((Object[]) new String[]{SOURCE_URL, PRELUDE_URL});
    private static final Regex STACK_LINE = new Regex(Regex.INSTANCE.escape(SOURCE_URL) + ":(\\d+):\\d+");

    private PageScriptProtocol() {
    }

    public final List<String> getSECRET_AUTOCOMPLETE() {
        return SECRET_AUTOCOMPLETE;
    }

    public final List<String> getSECRET_INPUT_TYPES() {
        return SECRET_INPUT_TYPES;
    }

    public final List<String> getALLOWED_GLOBALS() {
        return ALLOWED_GLOBALS;
    }

    public final List<String> getRESERVED$core() {
        return RESERVED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    private final String js(List<String> v) {
        return CollectionsKt.joinToString$default(v, ",", "[", "]", 0, null, new Function1() { // from class: com.mibot.core.cap.web.PageScriptProtocol$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageScriptProtocol.js$lambda$1((String) obj);
            }
        }, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence js$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return JsonElementKt.JsonPrimitive(it).toString();
    }

    public final String getPRELUDE() {
        return PRELUDE;
    }

    public final String run(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        return "globalThis.__mikaRun(" + JsonElementKt.JsonPrimitive(code) + ")";
    }

    public final String codeProblem(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (JsSource.INSTANCE.usesImport(code)) {
            return "import is not available in page scripts (write the word only inside strings or comments)";
        }
        return null;
    }

    public final String getREADER() {
        return READER;
    }

    public final String read(JsonObject spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return "globalThis.__mikaRead(" + spec + ")";
    }

    public final boolean requestFromScript(JsonObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("initiator");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "stack") : null;
        JsonObject stack = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        int depth = 0;
        while (true) {
            boolean z = false;
            if (stack == null) {
                break;
            }
            int depth2 = depth + 1;
            if (depth >= 32) {
                break;
            }
            Object obj2 = stack.get((Object) "callFrames");
            JsonArray frames = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (frames != null) {
                JsonArray $this$any$iv = frames;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        JsonElement it = (JsonElement) element$iv;
                        Set<String> set = SCRIPT_URLS;
                        JsonObject jsonObject2 = it instanceof JsonObject ? (JsonObject) it : null;
                        JsonElement jsonElement2 = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) ImagesContract.URL) : null;
                        JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                        if (CollectionsKt.contains(set, jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    return true;
                }
            }
            Object obj3 = stack.get((Object) "parent");
            stack = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
            depth = depth2;
        }
        return false;
    }

    public final boolean navigationOutsideAction(JsonObject params, String mainFrameId, boolean inAction) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(mainFrameId, "mainFrameId");
        if (!inAction) {
            Object obj = params.get("frameId");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, mainFrameId)) {
                return true;
            }
        }
        return false;
    }

    public final ScriptCall parseCall(String payload) {
        Object objM13175constructorimpl;
        Integer intOrNull;
        String op;
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            Result.Companion companion = Result.INSTANCE;
            PageScriptProtocol pageScriptProtocol = this;
            objM13175constructorimpl = Result.m13175constructorimpl(JsonElementKt.getJsonObject(json.parseToJsonElement(payload)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JsonObject o = (JsonObject) objM13175constructorimpl;
        if (o == null) {
            return null;
        }
        Object obj = o.get((Object) "id");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            JsonPrimitive it = jsonPrimitive;
            if (it.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null && (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) != null) {
                int it2 = intOrNull.intValue();
                if (!(it2 >= 0)) {
                    intOrNull = null;
                }
                if (intOrNull != null) {
                    int id = intOrNull.intValue();
                    Object obj2 = o.get((Object) "op");
                    JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    if (jsonPrimitive2 != null) {
                        JsonPrimitive it3 = jsonPrimitive2;
                        if (!it3.getIsString()) {
                            jsonPrimitive2 = null;
                        }
                        if (jsonPrimitive2 != null && (op = jsonPrimitive2.getContent()) != null) {
                            Object obj3 = o.get((Object) "args");
                            JsonObject args = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                            if (args == null) {
                                args = new JsonObject(MapsKt.emptyMap());
                            }
                            return new ScriptCall(id, op, args);
                        }
                    }
                    return null;
                }
            }
        }
        return null;
    }

    public final String settle(int id, JsonObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return "globalThis.__mikaSettle && globalThis.__mikaSettle(" + id + ReadableCore.listSeparatorKey + result + ")";
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    public final Pair<String, Integer> error(JsonObject details) {
        String description;
        String message;
        List<String> groupValues;
        String str;
        Integer intOrNull;
        Sequence<String> sequenceLineSequence;
        Intrinsics.checkNotNullParameter(details, "details");
        Object obj = details.get("exception");
        Integer line = null;
        JsonObject exception = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = exception != null ? (JsonElement) exception.get((Object) "description") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (description = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            JsonElement jsonElement2 = exception != null ? (JsonElement) exception.get((Object) "value") : null;
            JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            description = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        }
        Object obj2 = details.get("text");
        JsonPrimitive jsonPrimitive3 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String text = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
        if (description != null && (sequenceLineSequence = StringsKt.lineSequence(description)) != null && (message = (String) SequencesKt.firstOrNull(sequenceLineSequence)) != null) {
            if (StringsKt.isBlank(message)) {
                message = null;
            }
            if (message == null) {
                if (text == null) {
                    message = "script failed";
                } else {
                    message = text;
                }
            }
        } else if (text == null) {
            message = "script failed";
        } else {
            message = text;
        }
        if (description != null) {
            String it = description;
            MatchResult matchResultFind$default = Regex.find$default(STACK_LINE, it, 0, 2, null);
            if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = groupValues.get(1)) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                int it2 = intOrNull.intValue();
                Integer numValueOf = Integer.valueOf(it2 - 4);
                int it3 = numValueOf.intValue();
                if (it3 >= 1) {
                    line = numValueOf;
                }
            }
        }
        return TuplesKt.to(message, line);
    }
}
