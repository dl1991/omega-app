package com.omega.ext.voice;

import android.content.Context;
import android.content.SharedPreferences;

import com.omega.ext.core.Secrets;

/** 语音服务配置：OpenAI 兼容地址 + 识别模型 + 对话模型；密钥在 Secrets（Keystore 加密）。 */
public final class VoiceConfig {
    public String baseUrl, asrModel, chatModel, systemPrompt;

    public static VoiceConfig load(Context c) {
        SharedPreferences p = c.getSharedPreferences("omega_ext", 0);
        VoiceConfig v = new VoiceConfig();
        v.baseUrl = p.getString("voice_base", "");
        v.asrModel = p.getString("voice_asr_model", "whisper-1");
        v.chatModel = p.getString("voice_chat_model", "");
        v.systemPrompt = p.getString("voice_system", "你是 Omega。语音对话：用简短口语回答，一两句话，不用列表和符号。");
        return v;
    }

    public void save(Context c, String key) {
        c.getSharedPreferences("omega_ext", 0).edit().putString("voice_base", baseUrl).putString("voice_asr_model", asrModel)
                .putString("voice_chat_model", chatModel).putString("voice_system", systemPrompt).apply();
        if (key != null) Secrets.put(c, "voice_key", key);
    }

    public boolean ready(Context c) {
        return baseUrl != null && !baseUrl.isEmpty() && chatModel != null && !chatModel.isEmpty() && Secrets.has(c, "voice_key");
    }
}
