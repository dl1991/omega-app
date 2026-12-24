# 【新增】sherpa-onnx 通过 JNI 按字段名读 Config 数据类，混淆会导致 native 读不到字段 → 必须整包保留
-keep class com.k2fsa.sherpa.onnx.** { *; }
# AppAuth 用反射读部分 JSON 模型
-keep class net.openid.appauth.** { *; }
# 宿主通过类名反射拿 omega-next 入口（hooks/挂点清单.md）
-keep class com.omegabot.next.NextEntry { *; }
