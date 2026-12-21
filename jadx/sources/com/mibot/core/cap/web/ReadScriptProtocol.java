package com.mibot.core.cap.web;

import com.mibot.core.record.Redactor;
import io.opentelemetry.proto.trace.v1.SpanFlags;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ReadScript.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH\u0002J\"\u0010 \u001a\u00020\u00052\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0011H\u0002J \u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\u001cJ\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020(J\u0010\u00101\u001a\u0004\u0018\u00010\u00052\u0006\u0010.\u001a\u00020(J\u0010\u00102\u001a\u0004\u0018\u00010\u00052\u0006\u00103\u001a\u00020\u0005J\u0018\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010(2\u0006\u00107\u001a\u00020-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR#\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000500X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/mibot/core/cap/web/ReadScriptProtocol;", "", "<init>", "()V", "NETWORK_MESSAGE", "", "NETWORK_NAMES", "", "getNETWORK_NAMES", "()Ljava/util/List;", "WORLD_PREFIX", "SOURCE_URL", "PRELUDE_URL", "MASK", "PROVIDED", "getPROVIDED", "READ_METHODS", "", "getREAD_METHODS", "()Ljava/util/Map;", "GLOBAL_READ_METHODS", "getGLOBAL_READ_METHODS", "DENIED_PROPS", "getDENIED_PROPS", "SECRET_FIELD_PROPS", "getSECRET_FIELD_PROPS", "FROZEN", "LINE_OFFSET", "", "js", "v", "", "jsMap", "m", "PRELUDE", "getPRELUDE", "()Ljava/lang/String;", "run", "code", "args", "Lkotlinx/serialization/json/JsonObject;", "resultChars", "STOP", "PROBE", "fromScript", "", "params", "SCRIPT_URLS", "", "requestViolation", "originOf", "url", "result", "Lcom/mibot/core/cap/web/EvalJs;", "value", "fresh", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class ReadScriptProtocol {
    private static final List<String> FROZEN;
    private static final int LINE_OFFSET = 4;
    public static final String MASK = "***";
    public static final String NETWORK_MESSAGE = "network access is not allowed in read scripts; use web_capture to read what the page loaded";
    private static final String PRELUDE;
    public static final String PRELUDE_URL = "mika-read-prelude.js";
    public static final String PROBE = "typeof globalThis.__mikaReadRun === 'function' ? String(location.origin) : null";
    private static final Set<String> SCRIPT_URLS;
    public static final String SOURCE_URL = "mika-read.js";
    public static final String STOP = "globalThis.__mikaReadStop && globalThis.__mikaReadStop()";
    public static final String WORLD_PREFIX = "mika-read-";
    public static final ReadScriptProtocol INSTANCE = new ReadScriptProtocol();
    private static final List<String> NETWORK_NAMES = CollectionsKt.listOf(new String[]{"fetch", "sendBeacon", "XMLHttpRequest", "WebSocket", "EventSource", "Image", "Audio", "Request", "Worker", "SharedWorker", "RTCPeerConnection", "importScripts"});
    private static final List<String> PROVIDED = CollectionsKt.listOf(new String[]{"document", "window", "location", "fetch", "state", "args", "sleep", "getComputedStyle", "URL", "URLSearchParams"});
    private static final Map<String, List<String>> READ_METHODS = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("Node", CollectionsKt.listOf(new String[]{"contains", "hasChildNodes", "getRootNode", "compareDocumentPosition", "isEqualNode", "isSameNode", "lookupPrefix", "lookupNamespaceURI", "isDefaultNamespace"})), TuplesKt.to("Element", CollectionsKt.listOf(new String[]{"querySelector", "querySelectorAll", "closest", "matches", "webkitMatchesSelector", "getAttribute", "getAttributeNS", "getAttributeNames", "hasAttribute", "hasAttributeNS", "hasAttributes", "getElementsByClassName", "getElementsByTagName", "getElementsByTagNameNS", "getBoundingClientRect", "getClientRects", "checkVisibility"})), TuplesKt.to("Document", CollectionsKt.listOf(new String[]{"querySelector", "querySelectorAll", "getElementById", "getElementsByClassName", "getElementsByTagName", "getElementsByTagNameNS", "getElementsByName", "elementFromPoint", "elementsFromPoint", "hasFocus"})), TuplesKt.to("DocumentFragment", CollectionsKt.listOf(new String[]{"querySelector", "querySelectorAll", "getElementById"})), TuplesKt.to("CharacterData", CollectionsKt.listOf("substringData")), TuplesKt.to("NodeList", CollectionsKt.listOf(new String[]{"item", "forEach", "entries", "keys", "values"})), TuplesKt.to("HTMLCollection", CollectionsKt.listOf(new String[]{"item", "namedItem"})), TuplesKt.to("HTMLFormControlsCollection", CollectionsKt.listOf("namedItem")), TuplesKt.to("HTMLOptionsCollection", CollectionsKt.listOf(new String[]{"item", "namedItem"})), TuplesKt.to("HTMLSelectElement", CollectionsKt.listOf(new String[]{"item", "namedItem"})), TuplesKt.to("HTMLAnchorElement", CollectionsKt.listOf("toString")), TuplesKt.to("HTMLAreaElement", CollectionsKt.listOf("toString")), TuplesKt.to("NamedNodeMap", CollectionsKt.listOf(new String[]{"item", "getNamedItem", "getNamedItemNS"})), TuplesKt.to("DOMTokenList", CollectionsKt.listOf(new String[]{"item", "contains", "forEach", "entries", "keys", "values"})), TuplesKt.to("CSSStyleDeclaration", CollectionsKt.listOf(new String[]{"getPropertyValue", "getPropertyPriority", "item"})), TuplesKt.to("DOMRectReadOnly", CollectionsKt.listOf("toJSON")), TuplesKt.to("DOMRectList", CollectionsKt.listOf("item")), TuplesKt.to("MediaQueryList", CollectionsKt.emptyList())});
    private static final List<String> GLOBAL_READ_METHODS = CollectionsKt.listOf(new String[]{"getComputedStyle", "matchMedia"});
    private static final List<String> DENIED_PROPS = CollectionsKt.listOf(new String[]{"cookie", "localStorage", "sessionStorage", "indexedDB", "caches", "cookieStore", "credentials", "serviceWorker", "clipboard", "openDatabase"});
    private static final List<String> SECRET_FIELD_PROPS = CollectionsKt.listOf(new String[]{"type", "name", "form", "labels", "list", "placeholder", "autocomplete", "disabled", "readOnly", "required", "willValidate", "maxLength", "minLength", "size", "pattern", "min", "max", "step", "multiple", "dirName", "cols", "rows", "wrap", "formAction", "formEnctype", "formMethod", "formNoValidate", "formTarget"});

    private ReadScriptProtocol() {
    }

    static {
        Iterable $this$filter$iv = PageScriptProtocol.INSTANCE.getALLOWED_GLOBALS();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!SetsKt.setOf(new String[]{"undefined", "NaN", "Infinity"}).contains(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        FROZEN = CollectionsKt.plus((List) destination$iv$iv, CollectionsKt.listOf(new String[]{"URL", "URLSearchParams"}));
        PRELUDE = StringsKt.trimStart("\n(() => {\n  'use strict';\n  const G = globalThis, O = Object, R = Reflect;\n  if (O.prototype.hasOwnProperty.call(G, '__mikaReadRun')) return;\n  const AsyncFunction = O.getPrototypeOf(async function () {}).constructor;\n  const fnBind = G.Function.prototype.bind;\n  const apply = R.apply, rget = R.get, ownKeys = R.ownKeys, getDesc = O.getOwnPropertyDescriptor, getProto = O.getPrototypeOf;\n  const freeze = O.freeze, isArray = Array.isArray, keysOf = O.keys, define = O.defineProperty, names = O.getOwnPropertyNames;\n  const stringify = JSON.stringify, parseJson = JSON.parse, timer = G.setTimeout;\n  const URL_ = G.URL, loc = G.location, doc = G.document;\n  const Elem = G.Element, Input = G.HTMLInputElement, Area = G.HTMLTextAreaElement;\n  const MASK = '***';\n  const fixed = (o, k, v) => { try { define(o, k, { value: v, writable: false, enumerable: false, configurable: false }); } catch (e) {} };\n  const fail = (code, message) => { const e = new Error(code + ': ' + message); e.code = code; return e; };\n  const deny = (what) => { throw fail('read_only', what + ' is not allowed in a read script; it can only read the page'); };\n  const NETWORK = new Set(" + INSTANCE.js(NETWORK_NAMES) + ");\n  const offline = () => { throw fail('blocked_network', " + JsonElementKt.JsonPrimitive(NETWORK_MESSAGE) + "); };\n\n  // 把字符串当代码跑的路(会在全局作用域里跑)、调用栈 API 封掉\n  const unavailable = function () { throw fail('read_only', 'running code from strings is not available'); };\n  const fnKinds = [function () {}, async function () {}, function* () {}, async function* () {}];\n  for (const f of fnKinds) fixed(getProto(f), 'constructor', unavailable);\n  fixed(G, 'eval', unavailable);\n  fixed(G, 'Function', unavailable);\n  fixed(G.Error, 'prepareStackTrace', undefined);\n\n  // 冻住模型碰得到的内置对象\n  const ice = (x) => { if (x && (typeof x === 'object' || typeof x === 'function')) { try { freeze(x); } catch (e) {} } };\n  // 全局名也设成只读:不然模型代码改写 String 就能让下面的检查失效,之后在这个世界里跑的读脚本也一样\n  for (const n of " + INSTANCE.js(FROZEN) + ") { const v = G[n]; ice(v); if (v && typeof v === 'function') ice(v.prototype); if (v !== undefined) fixed(G, n, v); }\n  for (const f of fnKinds) ice(getProto(f));\n  const arrayIter = getProto([][Symbol.iterator]());\n  for (const p of [arrayIter, getProto(arrayIter), getProto(new Map().entries()), getProto(new Set().values()), getProto(''[Symbol.iterator]())]) ice(p);\n\n  // 能经包装调用的原生函数\n  const SAFE = new WeakSet();\n  const READ = " + INSTANCE.jsMap(READ_METHODS) + ";\n  for (const iface of keysOf(READ)) {\n    const C = G[iface];\n    const p = C && C.prototype;\n    if (!p) continue;\n    for (const k of READ[iface]) { const d = getDesc(p, k); if (d && typeof d.value === 'function') SAFE.add(d.value); }\n    const it = getDesc(p, Symbol.iterator);\n    if (it && typeof it.value === 'function') SAFE.add(it.value);\n  }\n  for (const k of " + INSTANCE.js(GLOBAL_READ_METHODS) + ") { const d = getDesc(G, k); if (d && typeof d.value === 'function') SAFE.add(d.value); }\n  for (const k of ['toString', 'valueOf']) { const d = getDesc(loc, k); if (d && typeof d.value === 'function') SAFE.add(d.value); }\n  for (const f of [Array.prototype.values, Array.prototype.keys, Array.prototype.entries, Array.prototype.forEach, arrayIter.next,\n    O.prototype.toString, O.prototype.toLocaleString, O.prototype.valueOf, O.prototype.hasOwnProperty, O.prototype.propertyIsEnumerable]) SAFE.add(f);\n  // 第一个参数是选择器的;第几个参数是属性名的\n  const SELECTORS = new WeakSet();\n  for (const iface of ['Element', 'Document', 'DocumentFragment']) {\n    const p = G[iface] && G[iface].prototype;\n    if (p) for (const k of ['querySelector', 'querySelectorAll', 'closest', 'matches', 'webkitMatchesSelector']) { const d = getDesc(p, k); if (d && typeof d.value === 'function') SELECTORS.add(d.value); }\n  }\n  const ATTRS = new WeakMap();\n  for (const [k, i] of [['getAttribute', 0], ['getAttributeNS', 1]]) { const d = Elem && getDesc(Elem.prototype, k); if (d && typeof d.value === 'function') ATTRS.set(d.value, i); }\n" + SelectorPolicy.INSTANCE.getJS() + "  const DENIED = new Set(" + INSTANCE.js(DENIED_PROPS) + ");\n\n  // 不读值的输入框:密码框、隐藏字段,autocomplete 标着密码、银行卡、一次性验证码的\n  const SECRET_AC = new Set(" + INSTANCE.js(PageScriptProtocol.INSTANCE.getSECRET_AUTOCOMPLETE()) + ");\n  const SECRET_TYPES = new Set(" + INSTANCE.js(PageScriptProtocol.INSTANCE.getSECRET_INPUT_TYPES()) + ");\n  // 节点是哪种用原生 getter 读,不用 instanceof:同源 iframe 里的节点属于那个框架自己的一套接口,instanceof 认不出,原生 getter 照样认\n  const getterOf = (C, k) => { const d = C && getDesc(C.prototype, k); return d && d.get; };\n  const nodeTypeOf = getterOf(G.Node, 'nodeType'), localNameOf = getterOf(Elem, 'localName'), shadowHostOf = getterOf(G.ShadowRoot, 'host');\n  const native = (g, x) => { if (!g || x === null || typeof x !== 'object') return undefined; try { return apply(g, x, []); } catch (e) { return undefined; } };\n  // 节点类型按对象记下来(同一个对象的类型不会变):读属性前多半要先认一次类型,不是节点的对象(集合、矩形、样式一类)上\n  // nodeType 的原生 getter 每次都抛错,同一个对象只认一次\n  const kinds = new WeakMap();\n  const typeOf = (x) => {\n    if (x === null || typeof x !== 'object') return undefined;\n    let t = kinds.get(x);\n    if (t === undefined) { t = native(nodeTypeOf, x) || 0; kinds.set(x, t); }\n    return t || undefined;\n  };\n  const tagOf = (x) => (typeOf(x) === 1 ? native(localNameOf, x) : undefined);\n  const secretNow = (el) => {\n    const tag = tagOf(el);\n    if (tag === 'input') {\n      if (SECRET_TYPES.has(String(el.type).toLowerCase())) return true;\n    } else if (tag !== 'textarea') return false;\n    const ac = el.getAttribute('autocomplete');\n    return !!ac && ac.toLowerCase().split(/\\s+/).some((t) => SECRET_AC.has(t));\n  };\n  // 曾经是秘密输入框的(如「显示密码」把 type 改成 text)也一直按秘密算:从读取世界建起时起盯着\n  const wasSecret = new WeakSet();\n  const markIn = (root) => { try { if (secretNow(root)) wasSecret.add(root); for (const x of root.querySelectorAll('input, textarea')) if (secretNow(x)) wasSecret.add(x); } catch (e) {} };\n  try {\n    new G.MutationObserver((records) => {\n      for (const r of records) {\n        if (r.type === 'attributes') { if (secretNow(r.target)) wasSecret.add(r.target); } else for (const n of r.addedNodes) if (n.nodeType === 1) markIn(n);\n      }\n    }).observe(doc, { subtree: true, childList: true, attributes: true, attributeFilter: ['type', 'autocomplete'] });\n  } catch (e) {}\n  markIn(doc);\n  const secret = (el) => secretNow(el) || (!!el && typeof el === 'object' && wasSecret.has(el));\n  const SECRET_TEXT = new Set(['value', 'defaultValue', 'textContent', 'innerText', 'outerText', 'innerHTML', 'nodeValue']);\n  // 秘密输入框自己接口上的属性:只有页面定好、不随内容变的照读,别的(含浏览器以后新加的读值接口)都是 ***\n  const FIELD_SAFE = new Set(" + INSTANCE.js(SECRET_FIELD_PROPS) + ");\n  const fieldApi = (el, k) => { const tag = tagOf(el); return !!((tag === 'input' && Input && getDesc(Input.prototype, k)) || (tag === 'textarea' && Area && getDesc(Area.prototype, k))); };\n  // innerHTML / outerHTML 会写出的输入框:template 的内容也会写出来,但 querySelectorAll 找不进去,另外进去找。\n  // 原件和副本按同一个次序列出来。不递归(template 能套很多层);只有 HTML 的 template 有内容(SVG 里同名的元素没有);\n  // 查找用原生方法(表单里有叫 querySelectorAll 的控件也照样找)\n  const contentOf = getterOf(G.HTMLTemplateElement, 'content');\n  const QSA = { 1: Elem && Elem.prototype.querySelectorAll, 9: G.Document && G.Document.prototype.querySelectorAll, 11: G.DocumentFragment && G.DocumentFragment.prototype.querySelectorAll };\n  const fields = (node, out) => {\n    const todo = [node];\n    const inner = (t) => { const c = tagOf(t) === 'template' && native(contentOf, t); if (c) todo.push(c); };\n    for (let i = 0; i < todo.length; i++) {\n      const n = todo[i], find = QSA[typeOf(n)];\n      inner(n);\n      if (find) for (const x of apply(find, n, ['input, textarea, template'])) { if (tagOf(x) === 'template') inner(x); else out.push(x); }\n    }\n    return out;\n  };\n  // HTML 里带着秘密输入框的 value 时,改在副本上打码再取。哪个框打码看原件(副本没有「曾经是秘密输入框」的记录),副本里同一位置的框打码。\n  // 副本放在一份不属于任何窗口的空文档里(建一次,以后接着用):自定义元素不构造,页面代码不跑,资源不加载。ShadowRoot 不能复制,把它的子节点放进一个 div。\n  // 这样写出来的格式和页面自己的有两处不同,不影响打码:noscript 里的内容会转义;XHTML 页面写成 HTML 的格式\n  let inert = null;\n  // 打好码的副本;v 里没有秘密输入框时为 null,副本和原件对不上时为 MASK\n  const masked = (v) => {\n    const root = typeOf(v) !== 1;\n    const orig = fields(v, root ? [] : [v]);\n    let hit = false;\n    for (const x of orig) if (secret(x)) { hit = true; break; }\n    if (!hit) return null;\n    const d = inert || (inert = doc.implementation.createHTMLDocument(''));\n    let c;\n    if (root) { c = d.createElement('div'); for (const n of v.childNodes) c.appendChild(d.importNode(n, true)); } else c = d.importNode(v, true);\n    const copy = fields(c, root ? [] : [c]);\n    if (copy.length !== orig.length) return MASK;\n    for (let i = 0; i < copy.length; i++) {\n      if (!secret(orig[i])) continue;\n      const x = copy[i];\n      if (x.hasAttribute('value')) x.setAttribute('value', MASK);\n      if (tagOf(x) === 'textarea' && x.textContent) x.textContent = MASK;\n    }\n    return c;\n  };\n  const html = (v, k) => { const c = masked(v); return c === null ? rget(v, k, v) : c === MASK ? MASK : rget(c, k, c); };\n  // 秘密 textarea 里的字就是它的初始值(页面把打进去的字写回初始值时也在这里)。外层元素、shadow root 的 textContent 带得出来;\n  // 没渲染出来的外层元素的 innerText 也是(这时 innerText 就是 textContent);textarea 在 option 里时,渲染出来的 innerText 也带\n  // (option 按它的 text 写出来);a、option 的 text,option 的 label、value,output 的 value、defaultValue 也按子孙的文字算。\n  // 这几样改在副本上打码再取。渲染出来的别的元素的 innerText 不含 textarea 里的字,照原样给\n  const textOf = getterOf(G.Node, 'textContent'), parentOf = getterOf(G.Node, 'parentNode'), closest = Elem && Elem.prototype.closest;\n  // 用 Map:属性名可以是 constructor、__proto__ 一类\n  const DESC = new Map([['text', new Set(['a', 'option'])], ['label', new Set(['option'])], ['value', new Set(['option', 'output'])], ['defaultValue', new Set(['output'])]]);\n  // v 里带字的秘密 textarea:没有为 0,有为 1,有在 option 里的为 2\n  const areasIn = (v) => {\n    const find = QSA[typeOf(v)];\n    let hit = 0;\n    if (find) for (const a of apply(find, v, ['textarea'])) if (secret(a) && native(textOf, a)) { hit = 1; if (closest && apply(closest, a, ['option'])) return 2; }\n    return hit;\n  };\n  const text = (v, k) => {\n    const x = rget(v, k, v);\n    if (!x || typeof x !== 'string') return x;\n    const hit = areasIn(v), shown = k === 'innerText' || k === 'outerText';\n    if (!hit || (shown && hit === 1 && x !== native(textOf, v))) return x;\n    const c = masked(v);\n    return c === null ? x : c === MASK ? MASK : DESC.has(k) ? rget(c, k, c) : native(textOf, c);\n  };\n  // 拿到过的秘密文字节点记下来,之后一直按秘密算:秘密 textarea 的子文本节点(XML 页面里也可能是 CDATA 段,它也是文本节点,也算在值里)、\n  // 秘密输入框的 value 属性节点。页面换掉 textarea 的字(把打进去的字写回初始值)、删掉 value 属性时,旧节点脱离文档,字还在上面。\n  // 节点在哪个框里也记下:交给模型时框还不是秘密的,后来变成秘密、字写进同一个节点、节点已不在那个框里(脱离了文档或被挪到\n  // 别的元素里)时,按那个框算\n  const held = new WeakSet(), ownerOf = new WeakMap();\n  const HELD_TEXT = new Set(['data', 'nodeValue', 'textContent', 'wholeText', 'length', 'value']);\n  const substringData = G.CharacterData && G.CharacterData.prototype.substringData;\n  const holds = (v) => {\n    if (held.has(v)) return true;\n    const t = typeOf(v);\n    let p;\n    if (t === 3 || t === 4) { p = native(parentOf, v); if (tagOf(p) !== 'textarea') p = undefined; }\n    else if (t === 2) { if (String(v.name).toLowerCase() !== 'value') return false; p = v.ownerElement; }\n    else return false;\n    if (p) ownerOf.set(v, p); else p = ownerOf.get(v);\n    if (!p || !secret(p)) return false;\n    held.add(v);\n    return true;\n  };\n  const readProp = (v, k) => {\n    if (typeof k === 'string') {\n      if (DENIED.has(k)) deny('reading ' + k);\n      if ((k === 'outerHTML' || k === 'innerHTML') && (typeOf(v) === 1 || (k === 'innerHTML' && native(shadowHostOf, v) !== undefined))) return html(v, k);\n      if (SECRET_TEXT.has(k) && secret(v)) { const x = rget(v, k, v); return x ? MASK : x; }\n      if (!FIELD_SAFE.has(k) && fieldApi(v, k) && secret(v)) { const x = rget(v, k, v); return typeof x === 'function' ? x : MASK; }\n      if (HELD_TEXT.has(k) && holds(v)) { const x = rget(v, k, v); return x ? MASK : x; }\n      if (k === 'textContent' || k === 'innerText' || k === 'outerText') return text(v, k);\n      const tags = DESC.get(k);\n      if (tags !== undefined) {\n        const tag = tagOf(v);\n        // select 的 value 是页面上选中的那个 option 的 value(副本里选中的不一定是它)\n        if (tag === 'select' && k === 'value' && areasIn(v)) { const i = rget(v, 'selectedIndex', v); return i < 0 ? '' : readProp(rget(v, 'options', v)[i], k); }\n        if (tags.has(tag)) return text(v, k);\n      }\n    }\n    return rget(v, k, v);\n  };\n\n  // 包装:模型手里只有包装,原件只交给原生函数\n  const toProxy = new WeakMap(), toReal = new WeakMap();\n  const wrap = (v, depth) => {\n    if (v === null || (typeof v !== 'object' && typeof v !== 'function')) return v;\n    if (toReal.has(v)) return v;\n    const d = (depth || 0) + 1;\n    if (d <= 4 && isArray(v)) { const out = []; for (let i = 0; i < v.length; i++) out.push(wrap(v[i], d)); return out; }\n    if (d <= 4 && typeof v === 'object') {\n      const proto = getProto(v);\n      if (proto === O.prototype || proto === null) {\n        const out = {};\n        for (const k of keysOf(v)) define(out, k, { value: wrap(v[k], d), enumerable: true, writable: true, configurable: true });\n        return out;\n      }\n    }\n    let p = toProxy.get(v);\n    if (!p) { holds(v); p = makeProxy(v); toProxy.set(v, p); toReal.set(p, v); }\n    return p;\n  };\n  const toNative = (a) => {\n    if (a === null || (typeof a !== 'object' && typeof a !== 'function')) return a;\n    const r = toReal.get(a);\n    // 包装过的函数原样交出去:谁调它都还要过检查\n    if (r !== undefined) return typeof r === 'function' ? a : r;\n    // 模型自己的回调:原生函数传给它的东西先包装\n    if (typeof a === 'function') return function () { const xs = []; for (let i = 0; i < arguments.length; i++) xs.push(wrap(arguments[i])); return toNative(apply(a, undefined, xs)); };\n    return a;\n  };\n  const nameOf = (f) => { try { return String(f.name || ''); } catch (e) { return ''; } };\n  const call = (f, self, xs) => {\n    if (!SAFE.has(f)) { if (NETWORK.has(nameOf(f))) offline(); deny('calling ' + (nameOf(f) || 'this function')); }\n    const t = toNative(self);\n    if (f === substringData && holds(t)) return MASK;\n    const args = [];\n    for (const x of xs) args.push(toNative(x));\n    // 选择器、属性名先变成字符串、只变一次:对象的 toString 每次可以给不一样的,检查的必须就是交给浏览器的那一个\n    if (SELECTORS.has(f) && args.length) {\n      args[0] = String(args[0]);\n      if (selectsByValue(args[0])) throw fail('invalid_selector', 'selecting by the value attribute is not allowed; read the value property instead');\n    }\n    const at = ATTRS.get(f);\n    if (at !== undefined && at < args.length) args[at] = String(args[at]);\n    if (at !== undefined && secret(t) && String(args[at]).toLowerCase() === 'value') { const x = apply(f, t, args); return x ? MASK : x; }\n    return wrap(apply(f, t, args));\n  };\n  const changing = () => deny('changing the page');\n  // 函数的包装用一个绑定过的普通函数当底子:能被 new(才走得到 construct,报清楚为什么不行),又没有自己的 prototype(不碍代理的约束)\n  const makeProxy = (v) => new Proxy(typeof v === 'function' ? apply(fnBind, function () {}, [undefined]) : {}, {\n    get: (_, k) => wrap(readProp(v, k)),\n    set: changing, defineProperty: changing, deleteProperty: changing, setPrototypeOf: changing, preventExtensions: changing,\n    getPrototypeOf: () => null,\n    has: (_, k) => k in v,\n    ownKeys: () => { const out = []; for (const k of ownKeys(v)) if (!(typeof k === 'string' && DENIED.has(k))) out.push(k); return out; },\n    getOwnPropertyDescriptor: (_, k) => {\n      if (typeof k === 'string' && DENIED.has(k)) return undefined;\n      const d = getDesc(v, k);\n      return d ? { value: wrap(readProp(v, k)), writable: false, enumerable: d.enumerable, configurable: true } : undefined;\n    },\n    apply: (_, self, xs) => call(v, self, xs),\n    construct: () => { if (typeof v === 'function' && NETWORK.has(nameOf(v))) offline(); deny('creating page objects'); },\n  });\n\n  // 模型代码能用的名字:纯 ECMAScript 内置 + PROVIDED,其余全局名都遮住\n  const PROVIDED = " + INSTANCE.js(PROVIDED) + ";\n  const ALLOWED = new Set(" + INSTANCE.js(PageScriptProtocol.INSTANCE.getALLOWED_GLOBALS()) + ".concat(PROVIDED));\n  const RESERVED = new Set(" + INSTANCE.js(PageScriptProtocol.INSTANCE.getRESERVED$core()) + ");\n  const hidden = new Set(['globalThis', 'self', 'top', 'parent', 'frames', 'opener', '__mikaReadRun', '__mikaReadStop']);\n  for (let o = G; o; o = getProto(o)) for (const k of names(o)) {\n    if (/^[A-Za-z_$][\\w$]*$/.test(k) && !ALLOWED.has(k) && !RESERVED.has(k)) hidden.add(k);\n  }\n  const shadow = [...hidden];\n  const blanks = shadow.map(() => undefined);\n  const params = shadow.concat(PROVIDED);\n  const state = {};\n  const pageWindow = wrap(G), pageDocument = wrap(doc), pageLocation = wrap(loc), computedStyle = wrap(G.getComputedStyle);\n  let generation = 0;\n  const STACK_LINE = /mika-read\\.js:(\\d+):\\d+/;\n  const KNOWN = new Set(['read_only', 'invalid_selector', 'blocked_network', 'limit_exceeded', 'network_error', 'too_large', 'invalid_arguments', 'script_ended']);\n  const failure = (e) => {\n    const m = STACK_LINE.exec(String((e && e.stack) || ''));\n    const line = m ? Number(m[1]) - 4 : 0;\n    const code = e && typeof e.code === 'string' && KNOWN.has(e.code) ? e.code : 'script_error';\n    return { ok: false, error: code, message: String((e && e.message) || e), line: line > 0 ? line : null };\n  };\n\n  fixed(G, '__mikaReadStop', () => { generation++; });\n  fixed(G, '__mikaReadRun', (code, args, lim) => {\n    const gen = ++generation;\n    const live = () => { if (gen !== generation) throw fail('script_ended', 'the script was stopped'); };\n    // 不碰网络:要页面背后的数据,读页面自己收到的响应(web_capture)\n    const pageFetch = () => { live(); offline(); };\n    const sleep = (ms) => { live(); return new Promise((done) => timer(done, Math.max(0, Math.min(Number(ms) || 0, lim.sleepMs)))); };\n    let fn;\n    try {\n      fn = new AsyncFunction(...params, \"'use strict';\\nreturn (\\n\" + code + '\\n);\\n//# sourceURL=mika-read.js');\n    } catch (e) {\n      try {\n        fn = new AsyncFunction(...params, \"'use strict';\\n\\n\" + code + '\\n//# sourceURL=mika-read.js');\n      } catch (e2) {\n        return Promise.resolve(failure(e2));\n      }\n    }\n    const input = args == null ? undefined : parseJson(stringify(args));\n    const ice2 = (x) => { if (x && typeof x === 'object') { for (const k of keysOf(x)) ice2(x[k]); freeze(x); } return x; };\n    let running;\n    try {\n      running = apply(fn, undefined, blanks.concat([pageDocument, pageWindow, pageLocation, pageFetch, state, ice2(input), sleep, computedStyle, URL_, G.URLSearchParams]));\n    } catch (e) {\n      return Promise.resolve(failure(e));\n    }\n    return running.then((v) => {\n      let s;\n      try { s = v === undefined ? 'null' : stringify(v); } catch (e) { return { ok: false, error: 'script_error', message: 'the result is not JSON-serializable: ' + String((e && e.message) || e), line: null }; }\n      if (s === undefined) s = 'null';\n      const max = lim.resultChars;\n      return { ok: true, json: s.length > max ? s.slice(0, max) : s, truncated: s.length > max };\n    }, failure);\n  });\n})();\n//# sourceURL=mika-read-prelude.js\n").toString();
        SCRIPT_URLS = SetsKt.setOf(new String[]{SOURCE_URL, PRELUDE_URL});
    }

    public final List<String> getNETWORK_NAMES() {
        return NETWORK_NAMES;
    }

    public final List<String> getPROVIDED() {
        return PROVIDED;
    }

    public final Map<String, List<String>> getREAD_METHODS() {
        return READ_METHODS;
    }

    public final List<String> getGLOBAL_READ_METHODS() {
        return GLOBAL_READ_METHODS;
    }

    public final List<String> getDENIED_PROPS() {
        return DENIED_PROPS;
    }

    public final List<String> getSECRET_FIELD_PROPS() {
        return SECRET_FIELD_PROPS;
    }

    private final String js(Collection<String> v) {
        return CollectionsKt.joinToString$default(v, ",", "[", "]", 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.cap.web.ReadScriptProtocol$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return ReadScriptProtocol.js$lambda$1((String) obj);
            }
        }, 24, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence js$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return JsonElementKt.JsonPrimitive(it).toString();
    }

    private final String jsMap(Map<String, ? extends List<String>> m) {
        return CollectionsKt.joinToString$default(m.entrySet(), ",", "{", "}", 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.cap.web.ReadScriptProtocol$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ReadScriptProtocol.jsMap$lambda$2((Map.Entry) obj);
            }
        }, 24, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence jsMap$lambda$2(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        String k = (String) entry.getKey();
        List v = (List) entry.getValue();
        return JsonElementKt.JsonPrimitive(k) + ":" + INSTANCE.js(v);
    }

    public final String getPRELUDE() {
        return PRELUDE;
    }

    public final String run(String code, JsonObject args, int resultChars) {
        Intrinsics.checkNotNullParameter(code, "code");
        return "globalThis.__mikaReadRun(" + JsonElementKt.JsonPrimitive(code) + ", " + (args == null ? "null" : args) + ", {resultChars: " + resultChars + ", sleepMs: 5000})";
    }

    public final boolean fromScript(JsonObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("initiator");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("stack") : null;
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
            Object obj2 = stack.get("callFrames");
            JsonArray frames = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (frames != null) {
                Iterable $this$any$iv = (Iterable) frames;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        JsonObject jsonObject2 = (JsonElement) element$iv;
                        Set<String> set = SCRIPT_URLS;
                        JsonObject jsonObject3 = jsonObject2 instanceof JsonObject ? jsonObject2 : null;
                        JsonElement jsonElement2 = jsonObject3 != null ? (JsonElement) jsonObject3.get("url") : null;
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
            Object obj3 = stack.get("parent");
            stack = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
            depth = depth2;
        }
        return false;
    }

    public final String requestViolation(JsonObject params) {
        String method;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!fromScript(params)) {
            return null;
        }
        Object obj = params.get("request");
        JsonObject request = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = request != null ? (JsonElement) request.get("url") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        String url = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        if (url == null) {
            url = "";
        }
        JsonElement jsonElement2 = request != null ? (JsonElement) request.get("method") : null;
        JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        if (jsonPrimitive2 == null || (method = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
            method = "GET";
        }
        return "the script sent a " + method + " request (" + StringsKt.take(url, 200) + "); network access is not allowed in read scripts; use web_capture to read what the page loaded";
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    public final String originOf(String url) {
        Object obj;
        String scheme;
        String host;
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.Companion;
            ReadScriptProtocol readScriptProtocol = this;
            obj = Result.constructor-impl(new URI(url));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        URI u = (URI) obj;
        if (u != null && (scheme = u.getScheme()) != null) {
            String scheme2 = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(scheme2, "toLowerCase(...)");
            if (scheme2 != null && (host = u.getHost()) != null) {
                String host2 = host.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(host2, "toLowerCase(...)");
                if (host2 != null) {
                    Integer numValueOf = Integer.valueOf(u.getPort());
                    int it = numValueOf.intValue();
                    Integer port = it >= 0 && ((!Intrinsics.areEqual(scheme2, "https") || it != 443) && (!Intrinsics.areEqual(scheme2, "http") || it != 80)) ? numValueOf : null;
                    if (port != null) {
                        str = ":" + port.intValue();
                        if (str == null) {
                            str = "";
                        }
                    } else {
                        str = "";
                    }
                    return scheme2 + "://" + host2 + str;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    public final EvalJs result(JsonObject value, boolean fresh) {
        String str;
        if (value == null) {
            return new EvalJs.Failed("script_error", "the script produced no readable result");
        }
        Object obj = value.get("ok");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        boolean z = true;
        if (!(jsonPrimitive != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), true) : false)) {
            Object obj2 = value.get("line");
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            Integer line = jsonPrimitive2 != null ? JsonElementKt.getIntOrNull(jsonPrimitive2) : null;
            String strResult$str = result$str(value, "error");
            String str2 = strResult$str != null ? strResult$str : "script_error";
            if (line != null) {
                int it = line.intValue();
                str = "line " + it + ": ";
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            String strResult$str2 = result$str(value, "message");
            return new EvalJs.Failed(str2, str + (strResult$str2 != null ? strResult$str2 : ""));
        }
        Redactor redactor = Redactor.INSTANCE;
        String strResult$str3 = result$str(value, "json");
        if (strResult$str3 == null) {
            strResult$str3 = "null";
        }
        String json = redactor.pageData(strResult$str3);
        Object obj3 = value.get("truncated");
        Integer num = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        if (!(num != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(num), true) : false) && json.length() <= 20000) {
            z = false;
        }
        boolean truncated = z;
        return new EvalJs.Ok(StringsKt.take(json, 20000), truncated, fresh);
    }

    private static final String result$str(JsonObject $value, String k) {
        Object obj = $value.get(k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.isString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }
}
