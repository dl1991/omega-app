package com.omega.app.account

import java.io.File

/**
 * 账号重整为账号层：台账与登录态打通，登录后能自动抓取。
 * 只记账号名与用途，密码永不落盘（唯一底线）。
 */
data class AccountEntry(val service: String, val account: String, val purpose: String)

class AccountLedger(home: File) {
    private val file = File(home, "accounts.txt")

    fun add(entry: AccountEntry) {
        file.appendText("${entry.service}\t${entry.account}\t${entry.purpose}\n")
    }

    fun list(): List<AccountEntry> =
        if (!file.exists()) emptyList()
        else file.readLines().filter { it.isNotBlank() }.map {
            val parts = it.split("\t")
            AccountEntry(parts.getOrElse(0) { "" }, parts.getOrElse(1) { "" }, parts.getOrElse(2) { "" })
        }
}
