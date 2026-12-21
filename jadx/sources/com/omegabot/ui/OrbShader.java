package com.omegabot.ui;

import android.graphics.RuntimeShader;
import kotlin.Metadata;

/* JADX INFO: compiled from: OmegaComponents.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/omegabot/ui/OrbShader;", "", "<init>", "()V", "shader", "Landroid/graphics/RuntimeShader;", "getShader", "()Landroid/graphics/RuntimeShader;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class OrbShader {
    private final RuntimeShader shader = new RuntimeShader("\nuniform float2 res;\nuniform float time;\nuniform float energy;\nlayout(color) uniform half4 c1;\nlayout(color) uniform half4 c2;\nfloat hash(float2 p){ return fract(sin(dot(p, float2(127.1,311.7)))*43758.5453); }\nfloat noise(float2 p){ float2 i=floor(p); float2 f=fract(p); float2 u=f*f*(3.0-2.0*f);\n  return mix(mix(hash(i),hash(i+float2(1,0)),u.x), mix(hash(i+float2(0,1)),hash(i+float2(1,1)),u.x), u.y); }\nhalf4 main(float2 fc){\n  float2 uv=(fc - res*0.5)/(res.y*0.5);\n  float r=length(uv);\n  float ang=atan(uv.y, uv.x);\n  float n = noise(uv*2.4 + float2(time*0.35, -time*0.28)) + 0.5*noise(uv*5.0 - time*0.6*energy);\n  float edge = 0.86 + 0.06*sin(ang*3.0 + time*1.3*energy) + 0.05*(n-0.7);\n  float body = smoothstep(edge, edge-0.06, r);\n  float mixv = clamp(0.5 + 0.5*sin(ang + time*0.7*energy + n*2.5), 0.0, 1.0);\n  half3 col = mix(c1.rgb, c2.rgb, half(mixv));\n  col += half3(0.9)*half(pow(max(0.0, 1.0 - length(uv - float2(-0.28,-0.32))*1.9), 3.0))*0.55;\n  float glow = smoothstep(0.99, 0.80, r)*0.30;\n  half a = half(max(body, glow*(1.0-body)));\n  return half4(col*a, a);\n}\n");

    public final RuntimeShader getShader() {
        return this.shader;
    }
}
