#!/usr/bin/env bash
# 原版 OmegaBot 1.0.8 + omega 扩展 → 可安装 APK
#
# 需要：JDK 17、apktool 2.10.0、Android build-tools（d8 / zipalign / apksigner / aapt2）、android.jar（API 34）
# 环境变量：
#   BASE_APK        原版 1.0.8 APK（默认 base/OmegaBot-1.0.8.apk，SHA256 必须对上）
#   ANDROID_JAR     android.jar 路径
#   BUILD_TOOLS     build-tools 目录（含 lib/d8.jar、lib/apksigner.jar、zipalign、core-lambda-stubs.jar）
#   APKTOOL_JAR     apktool.jar 路径
#   AAPT2           （可选）aapt2 路径，aarch64 机器上要给
#   KEYSTORE / KS_PASS / KEY_ALIAS / KEY_PASS  皖皖签名钥匙；不给就用临时测试钥匙并在文件名里标 TESTKEY
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
OUT="$ROOT/build"
BASE_APK="${BASE_APK:-$ROOT/base/OmegaBot-1.0.8.apk}"
EXPECT_SHA=c9d6b8bbc4d6efbf5ac529e45df0452bd2a275deff7e9b97e0ff5323b8e38cfb
: "${ANDROID_JAR:?ANDROID_JAR 未设置}"
: "${BUILD_TOOLS:?BUILD_TOOLS 未设置}"
: "${APKTOOL_JAR:?APKTOOL_JAR 未设置}"

echo "== 1/7 校验原版底包"
got=$(sha256sum "$BASE_APK" | cut -d' ' -f1)
[ "$got" = "$EXPECT_SHA" ] || { echo "底包不是原版 1.0.8（$got）"; exit 1; }

mkdir -p "$OUT"
echo "== 2/7 解包（有缓存且底包没变就跳过）"
if [ ! -f "$OUT/base/.decoded-$EXPECT_SHA" ]; then
  rm -rf "$OUT/base" "$OUT/base.pristine"
  java -Xmx4g -jar "$APKTOOL_JAR" d -f -o "$OUT/base" "$BASE_APK"
  # 记下会被挂点改动的原始文件，之后每次构建先还原，保证挂点只打一次
  mkdir -p "$OUT/base.pristine"
  cp "$OUT/base/AndroidManifest.xml" "$OUT/base.pristine/"
  for rel in com/openminis/app/MinisApp.smali com/openminis/app/ui/glass/GlassTabBarKt.smali \
             com/openminis/app/ui/glass/GlassNavigationKt.smali com/openminis/app/ui/chat/ChatViewModel.smali \
             'com/openminis/app/ui/chat/ChatViewModel$executeDelegateTask$childVm$1.smali'; do
    src=$(ls "$OUT"/base/smali*/"$rel"); dst="$OUT/base.pristine/${src#$OUT/base/}"
    mkdir -p "$(dirname "$dst")"; cp "$src" "$dst"
  done
  touch "$OUT/base/.decoded-$EXPECT_SHA"
fi
cp -r "$OUT/base.pristine/." "$OUT/base/"

echo "== 3/7 打挂点 H1–H5 + Manifest + 形象资产"
python3 "$ROOT/scripts/patch_base.py" "$OUT/base" "$ROOT/ext/assets"

echo "== 4/7 编译 omega 扩展（Java → dex）"
rm -rf "$OUT/ext" && mkdir -p "$OUT/ext/classes" "$OUT/ext/dex"
javac -nowarn -encoding UTF-8 -source 8 -target 8 -bootclasspath "$ANDROID_JAR" -cp "$BUILD_TOOLS/core-lambda-stubs.jar" \
  -d "$OUT/ext/classes" $(find "$ROOT/ext/src" -name '*.java')
(cd "$OUT/ext/classes" && jar cf ../ext.jar .)
java -cp "$BUILD_TOOLS/lib/d8.jar" com.android.tools.r8.D8 --release --min-api 26 --lib "$ANDROID_JAR" --output "$OUT/ext/dex" "$OUT/ext/ext.jar"

echo "== 5/7 apktool 回包"
AOPT=()
[ -n "${AAPT2:-}" ] && AOPT=(-a "$AAPT2")
java -Xmx4g -jar "$APKTOOL_JAR" b "${AOPT[@]}" -o "$OUT/unsigned.apk" "$OUT/base"

echo "== 6/7 加入扩展 dex"
python3 - "$OUT/unsigned.apk" "$OUT/ext/dex/classes.dex" <<'PY'
import re, sys, zipfile
apk, dex = sys.argv[1], sys.argv[2]
with zipfile.ZipFile(apk) as z:
    nums = [int(m.group(1) or 1) for n in z.namelist() for m in [re.fullmatch(r"classes(\d*)\.dex", n)] if m]
name = f"classes{max(nums) + 1}.dex"
with zipfile.ZipFile(apk, "a", zipfile.ZIP_DEFLATED) as z:
    z.write(dex, name)
print("扩展 dex →", name)
PY

echo "== 7/7 对齐 + 签名"
ZIPALIGN="${ZIPALIGN:-$BUILD_TOOLS/zipalign}"
"$ZIPALIGN" -f -p 4 "$OUT/unsigned.apk" "$OUT/aligned.apk"
NAME="OmegaBot-1.0.8-ext"
if [ -z "${KEYSTORE:-}" ]; then
  echo "没有皖皖签名钥匙 → 用临时测试钥匙（只用于本地验包，不要发给主人装）"
  KEYSTORE="$OUT/testkey.jks"; KS_PASS=testtest; KEY_ALIAS=test; KEY_PASS=testtest; NAME="$NAME-TESTKEY"
  [ -f "$KEYSTORE" ] || keytool -genkeypair -keystore "$KEYSTORE" -storepass "$KS_PASS" -keypass "$KEY_PASS" -alias "$KEY_ALIAS" \
    -keyalg RSA -keysize 2048 -validity 3650 -dname "CN=omega test" >/dev/null 2>&1
fi
java -jar "$BUILD_TOOLS/lib/apksigner.jar" sign --ks "$KEYSTORE" --ks-pass "pass:$KS_PASS" --ks-key-alias "$KEY_ALIAS" \
  --key-pass "pass:$KEY_PASS" --out "$OUT/$NAME.apk" "$OUT/aligned.apk"
java -jar "$BUILD_TOOLS/lib/apksigner.jar" verify --print-certs "$OUT/$NAME.apk" | head -3
sha256sum "$OUT/$NAME.apk"
echo "完成：$OUT/$NAME.apk"
echo "注意：签名和原版（CN=Mibot Fork）不同，装之前要先卸载原版 1.0.8（数据会清空，先用原版备份功能导出）。"
