package com.omegabot.next.connect

// 【新增】密钥按号加密：每个账号一把 Android Keystore AES-256-GCM 密钥（alias = omega.acct.<id>）。
//  • 删号 = 删 key（crypto-shredding），密文即使残留也无法解开 → 天然防“串号”。
//  • key 不可导出（硬件 TEE/StrongBox 优先），App 数据被拷走也解不开。
//  • 给 AccountLedger 的宿主实现用：seal/reveal 时把 accountId 传进来即可。
//  • 不使用 EncryptedSharedPreferences 存密文本体：security-crypto 已标 deprecated，
//    且同一 master key 无法按号隔离；本类直接用 Keystore，零额外依赖。

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

object AccountKeyVault {
    private const val STORE = "AndroidKeyStore"
    private const val PREFIX = "omega.acct."
    private val ks: KeyStore by lazy { KeyStore.getInstance(STORE).apply { load(null) } }

    private fun key(accountId: String): SecretKey {
        val alias = PREFIX + accountId
        (ks.getEntry(alias, null) as? KeyStore.SecretKeyEntry)?.let { return it.secretKey }
        val gen = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, STORE)
        val spec = KeyGenParameterSpec.Builder(alias, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setKeySize(256)
            .build()
        gen.init(spec)
        return gen.generateKey()
    }

    /** 返回 "v1:<iv b64>:<ct b64>"；AAD 绑定 accountId+kind，防止把 A 号密文贴到 B 号行。 */
    fun seal(accountId: String, kind: SecretKind, plain: String): String {
        val c = Cipher.getInstance("AES/GCM/NoPadding")
        c.init(Cipher.ENCRYPT_MODE, key(accountId))
        c.updateAAD("$accountId|$kind".toByteArray())
        val ct = c.doFinal(plain.toByteArray(Charsets.UTF_8))
        return "v1:" + Base64.encodeToString(c.iv, Base64.NO_WRAP) + ":" + Base64.encodeToString(ct, Base64.NO_WRAP)
    }

    fun reveal(accountId: String, kind: SecretKind, sealed: String): String? = runCatching {
        val (v, iv, ct) = sealed.split(':')
        require(v == "v1")
        val c = Cipher.getInstance("AES/GCM/NoPadding")
        c.init(Cipher.DECRYPT_MODE, key(accountId), GCMParameterSpec(128, Base64.decode(iv, Base64.NO_WRAP)))
        c.updateAAD("$accountId|$kind".toByteArray())
        String(c.doFinal(Base64.decode(ct, Base64.NO_WRAP)), Charsets.UTF_8)
    }.getOrNull()

    fun destroy(accountId: String) { runCatching { ks.deleteEntry(PREFIX + accountId) } }
}
