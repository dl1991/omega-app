#!/usr/bin/env bash
# 【新增】沙箱/CI 类型检查工具链：kotlinc 2.1.0 + JDK17 + android-35 + 依赖 classes.jar（不需要 Gradle/AGP）
set -e
T=${T:-/tmp/tc}; mkdir -p $T/jars; cd $T
ARCH=$(uname -m); [ "$ARCH" = aarch64 ] && JA=aarch64 || JA=x64
[ -x jdk/bin/java ] || { curl -sL -o jdk.tgz "https://api.adoptium.net/v3/binary/latest/17/ga/linux/$JA/jdk/hotspot/normal/eclipse"; mkdir -p jdk; tar xzf jdk.tgz -C jdk --strip-components=1; }
[ -x kotlinc/bin/kotlinc ] || { curl -sL -o k.zip https://github.com/JetBrains/kotlin/releases/download/v2.1.0/kotlin-compiler-2.1.0.zip; unzip -q -o k.zip; }
[ -f android-35/android.jar ] || { curl -sL -o plat.zip https://dl.google.com/android/repository/platform-35_r02.zip; unzip -q -o plat.zip '*/android.jar'; }
python3 - <<'P'
import urllib.request, zipfile, io, os
G="https://dl.google.com/android/maven2/"; M="https://repo1.maven.org/maven2/"
A=[(M,"org.jetbrains.kotlinx","kotlinx-coroutines-core-jvm","1.9.0"),(M,"org.jetbrains.kotlinx","kotlinx-coroutines-android","1.9.0"),
(M,"com.squareup.okhttp3","okhttp","4.12.0"),(M,"com.squareup.okio","okio-jvm","3.6.0"),(M,"org.apache.commons","commons-compress","1.27.1"),
(M,"com.google.guava","listenablefuture","1.0"),(G,"androidx.work","work-runtime","2.9.1"),(G,"androidx.work","work-runtime-ktx","2.9.1"),
(G,"androidx.webkit","webkit","1.12.1"),(G,"androidx.core","core","1.13.1"),(G,"androidx.core","core-ktx","1.13.1"),
(G,"androidx.lifecycle","lifecycle-common-jvm","2.8.7"),(G,"androidx.lifecycle","lifecycle-runtime-android","2.8.7"),
(G,"androidx.lifecycle","lifecycle-service","2.8.7"),(G,"androidx.lifecycle","lifecycle-process","2.8.7"),
(G,"androidx.lifecycle","lifecycle-viewmodel-android","2.8.7"),(G,"androidx.lifecycle","lifecycle-runtime-compose-android","2.8.7"),
(G,"androidx.savedstate","savedstate","1.2.1"),(G,"androidx.browser","browser","1.8.0"),(G,"androidx.annotation","annotation-jvm","1.8.0"),
(M,"net.openid","appauth","0.11.1"),(G,"androidx.collection","collection-jvm","1.5.0"),
(G,"androidx.compose.runtime","runtime-annotation-jvm","1.9.1"),
(G,"androidx.compose.material3","material3-android","1.3.2"),(G,"androidx.compose.material","material-icons-core-android","1.7.8"),
(G,"androidx.compose.material","material-ripple-android","1.9.1"),(M,"dev.chrisbanes.haze","haze-android","1.6.10")]
for a in ["ui-android","ui-graphics-android","ui-unit-android","ui-geometry-android","ui-text-android","ui-util-android"]: A.append((G,"androidx.compose.ui",a,"1.9.1"))
for a in ["foundation-android","foundation-layout-android"]: A.append((G,"androidx.compose.foundation",a,"1.9.1"))
for a in ["animation-android","animation-core-android"]: A.append((G,"androidx.compose.animation",a,"1.9.1"))
for a in ["runtime-android","runtime-saveable-android"]: A.append((G,"androidx.compose.runtime",a,"1.9.1"))
for b,g,a,v in A:
    out=f"jars/{a}-{v}.jar"
    if os.path.exists(out): continue
    for t in ["aar","jar"]:
        try: d=urllib.request.urlopen(f"{b}{g.replace('.','/')}/{a}/{v}/{a}-{v}.{t}",timeout=60).read()
        except Exception: continue
        open(out,"wb").write(zipfile.ZipFile(io.BytesIO(d)).read("classes.jar") if t=="aar" else d); break
    else: print("FAIL",a)
P
[ -f jars/sherpa.jar ] || { curl -sL -o s.aar https://github.com/k2-fsa/sherpa-onnx/releases/download/v1.13.8/sherpa-onnx-1.13.8.aar; unzip -o -q s.aar classes.jar; mv classes.jar jars/sherpa.jar; }
[ -f junit.jar ] || { curl -sL -o junit.jar https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar; curl -sL -o hamcrest.jar https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar; }
echo SETUP_OK
