#!/usr/bin/env bash
# 【修改】CI 拉取 sherpa-onnx AAR → 校验 → 拆出 classes.jar + arm64 .so → ORT 隔离改名。
# 为什么要改名（2026-12-24 用 pyelftools 实查 ELF 得出）：
#   omega 实包 lib/arm64-v8a/libonnxruntime.so = ORT 1.20.0，libRealtimeCutVadLibrary.so 的 verneed 要求
#   libonnxruntime.so@VERS_1.20.0；sherpa 的 libsherpa-onnx-jni.so 要求 libonnxruntime.so@VERS_1.28.2，
#   而 1.28.2 的 verdef 只有 VERS_1.28.2。两者同名同目录只能留一个 → 留哪个另一个都会 dlopen 失败。
#   解法：把 sherpa 自带的 ORT 改名为 libonnxruntime_sherpa.so（改 SONAME），并把 sherpa 三个 .so 的 NEEDED
#   与 verneed 文件名指向它。两套 ORT 并存，宿主旧 VAD 一个字节不动。
#   另：AGP 不允许 library 模块直接依赖本地 .aar，所以拆成 classes.jar + jniLibs。
set -euo pipefail
VER=1.13.8
SHA=633c24321e06b1fe79feafa03ea16cbc0f8a286641e2da3559bac91bdb13bd96
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
TMP="$ROOT/build/sherpa"; mkdir -p "$TMP" "$ROOT/next/libs" "$ROOT/next/src/main/jniLibs/arm64-v8a"
AAR="$TMP/sherpa-onnx-${VER}.aar"
[ -f "$AAR" ] || curl -4 -fL --retry 3 -C - -o "$AAR" "https://github.com/k2-fsa/sherpa-onnx/releases/download/v${VER}/sherpa-onnx-${VER}.aar"
echo "${SHA}  ${AAR}" | sha256sum -c -
command -v patchelf >/dev/null || pip install --user patchelf==0.17.2.1 >/dev/null && export PATH="$HOME/.local/bin:$PATH"
rm -rf "$TMP/x"; mkdir "$TMP/x"; (cd "$TMP/x" && unzip -q "$AAR" classes.jar 'jni/arm64-v8a/*')
cp "$TMP/x/classes.jar" "$ROOT/next/libs/sherpa-onnx-${VER}-classes.jar"
J="$ROOT/next/src/main/jniLibs/arm64-v8a"
cp "$TMP/x/jni/arm64-v8a/libonnxruntime.so" "$J/libonnxruntime_sherpa.so"
cp "$TMP/x/jni/arm64-v8a/libsherpa-onnx-jni.so" "$TMP/x/jni/arm64-v8a/libsherpa-onnx-c-api.so" "$TMP/x/jni/arm64-v8a/libsherpa-onnx-cxx-api.so" "$J/"
patchelf --set-soname libonnxruntime_sherpa.so "$J/libonnxruntime_sherpa.so"
for f in libsherpa-onnx-jni.so libsherpa-onnx-c-api.so libsherpa-onnx-cxx-api.so; do
  patchelf --replace-needed libonnxruntime.so libonnxruntime_sherpa.so "$J/$f"
done
# 自检：NEEDED 里不应再出现 libonnxruntime.so
python3 - "$J" <<'P'
import sys,subprocess
d=sys.argv[1]
for f in ["libsherpa-onnx-jni.so","libsherpa-onnx-c-api.so","libsherpa-onnx-cxx-api.so"]:
    out=subprocess.run(["patchelf","--print-needed",f"{d}/{f}"],capture_output=True,text=True).stdout.split()
    assert "libonnxruntime.so" not in out and "libonnxruntime_sherpa.so" in out, (f,out)
print("ORT 隔离 OK")
P
