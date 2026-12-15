package com.omega.app.core

import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Hermes 式自我进化、自我沉淀、越用越懂主人。
 * 主人选 B：低风险教训自动生效，能回滚；高风险仍审批。
 * 三层沉淀：记忆（自动记录）、教训（自动生效+备份）、技能（版本化文件）。
 */
class Evolution(private val home: File) {
    private val lessonsFile = File(home, "lessons.txt")
    private val skillsDir = File(home, "skills").apply { mkdirs() }
    private val backupDir = File(home, "backup").apply { mkdirs() }

    private fun stamp() = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.CHINA).format(Date())

    /** 提出教训：低风险自动生效并备份，高风险返回 false 待批准。 */
    fun proposeLesson(lesson: String): Boolean {
        if (OmegaCore.isHighRisk(lesson)) return false
        if (lessonsFile.exists()) {
            lessonsFile.copyTo(File(backupDir, "lessons-${stamp()}.txt"), overwrite = true)
        }
        lessonsFile.appendText("${stamp()} $lesson\n")
        return true
    }

    fun lessons(): List<String> =
        if (lessonsFile.exists()) lessonsFile.readLines().filter { it.isNotBlank() } else emptyList()

    /** 回滚到最近一次备份。 */
    fun rollback(): Boolean {
        val latest = backupDir.listFiles()?.maxByOrNull { it.lastModified() } ?: return false
        latest.copyTo(lessonsFile, overwrite = true)
        return true
    }

    /** 成功经验沉淀为技能文件，带版本，可撤销。 */
    fun saveSkill(name: String, content: String): File {
        val f = File(skillsDir, "$name.md")
        if (f.exists()) f.copyTo(File(backupDir, "$name-${stamp()}.md"), overwrite = true)
        f.writeText(content)
        return f
    }

    fun skills(): List<String> = skillsDir.listFiles()?.map { it.name } ?: emptyList()
}
