package com.omega.app.features

import java.io.File
import java.util.Base64

/** 目标：created 为 epoch 毫秒。 */
data class Goal(
    val id: String,
    val title: String,
    val done: Boolean = false,
    val created: Long = System.currentTimeMillis(),
)

/** 目标存储：持久化到 dir/goals.txt（标题 Base64），增删改列。纯 Kotlin。 */
class GoalStore(private val dir: File) {
    private val file = File(dir, "goals.txt")
    private val goals = linkedMapOf<String, Goal>()

    init {
        dir.mkdirs()
        load()
    }

    /** 按创建先后列出（UI 可自行把未完成排前）。 */
    fun list(): List<Goal> = goals.values.sortedBy { it.created }

    fun get(id: String): Goal? = goals[id]

    /** 新增；标题空白返回 null。 */
    fun add(title: String): Goal? {
        val t = title.trim()
        if (t.isEmpty()) return null
        var id = "g" + System.currentTimeMillis()
        var suffix = 0
        while (id in goals) id = "g" + System.currentTimeMillis() + "-" + (++suffix)
        val goal = Goal(id = id, title = t)
        goals[id] = goal
        save()
        return goal
    }

    /** 完成状态切换；找不到返回 null。 */
    fun toggle(id: String): Goal? {
        val cur = goals[id] ?: return null
        return update(cur.copy(done = !cur.done))
    }

    fun setDone(id: String, done: Boolean): Goal? {
        val cur = goals[id] ?: return null
        return update(cur.copy(done = done))
    }

    /** 改标题；空白标题或找不到返回 null。 */
    fun rename(id: String, title: String): Goal? {
        val t = title.trim()
        val cur = goals[id] ?: return null
        if (t.isEmpty()) return null
        return update(cur.copy(title = t))
    }

    fun remove(id: String): Boolean {
        if (goals.remove(id) == null) return false
        save()
        return true
    }

    /** 清掉已完成，返回清掉条数。 */
    fun clearDone(): Int {
        val doneIds = goals.values.filter { it.done }.map { it.id }
        doneIds.forEach { goals.remove(it) }
        if (doneIds.isNotEmpty()) save()
        return doneIds.size
    }

    private fun update(goal: Goal): Goal {
        goals[goal.id] = goal
        save()
        return goal
    }

    // ---- 持久化：每行 id\t done\t created\t title(Base64) ----

    private fun enc(s: String) = Base64.getEncoder().encodeToString(s.toByteArray(Charsets.UTF_8))
    private fun dec(s: String) = String(Base64.getDecoder().decode(s), Charsets.UTF_8)

    private fun load() {
        if (!file.exists()) return
        file.readLines().filter { it.isNotBlank() }.forEach { line ->
            runCatching {
                val p = line.split("\t")
                val goal = Goal(
                    id = p[0],
                    done = p.getOrElse(1) { "0" } == "1",
                    created = p.getOrElse(2) { "0" }.toLongOrNull() ?: 0L,
                    title = dec(p.getOrElse(3) { "" }),
                )
                if (goal.id.isNotBlank() && goal.title.isNotBlank()) goals[goal.id] = goal
            }
        }
    }

    private fun save() {
        val body = goals.values.joinToString("\n") { g ->
            listOf(g.id, if (g.done) "1" else "0", g.created.toString(), enc(g.title))
                .joinToString("\t")
        }
        val tmp = File(dir, "goals.tmp")
        tmp.writeText(if (body.isEmpty()) "" else body + "\n")
        if (!tmp.renameTo(file)) {
            file.writeText(tmp.readText()); tmp.delete()
        }
    }
}
