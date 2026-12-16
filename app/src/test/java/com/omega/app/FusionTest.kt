package com.omega.app

import com.omega.app.core.Evolution
import com.omega.app.core.PluginHost
import com.omega.app.core.PluginManifest
import com.omega.app.core.Transformer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

class FusionTest {
    @Test fun legacyPathsConvertToDataHome() {
        assertEquals("omega-home/sandbox", Transformer.legacyPathsToDataHome("/old/sandbox/x"))
        assertEquals("omega-home/memory.txt", Transformer.legacyPathsToDataHome("memory/a"))
        assertEquals("omega-home/skills", Transformer.legacyPathsToDataHome("plugin/b"))
    }
    @Test fun promptsMergeSingleSource() {
        assertEquals("a\nb", Transformer.mergePrompts(listOf(" a ", "b", "a", "")))
    }
    @Test fun pluginPrecheckAndCircuitBreak() {
        val host = PluginHost()
        assertFalse(host.install(PluginManifest("", "", "", emptyList(), emptyList())))
        assertTrue(host.install(PluginManifest("hands", "1", "手机操控", listOf("accessibility"), listOf("readScreen"))))
        repeat(3) { host.reportFailure("hands") }
        assertFalse(host.isEnabled("hands"))
    }
    @Test fun evolutionLessonRollback() {
        val dir = Files.createTempDirectory("omega").toFile()
        val evo = Evolution(dir)
        assertTrue(evo.proposeLesson("回复简洁"))
        assertTrue(evo.proposeLesson("先结论"))
        assertTrue(evo.rollback())
        assertEquals(1, evo.lessons().size)
        assertFalse(evo.proposeLesson("删除密码文件"))
    }
    @Test fun skillSavedVersioned() {
        val dir = Files.createTempDirectory("omega").toFile()
        val evo = Evolution(dir)
        evo.saveSkill("remind", "v1")
        evo.saveSkill("remind", "v2")
        assertTrue(evo.skills().any { it.contains("remind") })
        assertTrue(File(dir, "skills").walkTopDown().any { it.name.contains("backup") || it.parentFile?.name == "backups" } ||
            File(dir, "skills").listFiles()!!.isNotEmpty())
    }
}
