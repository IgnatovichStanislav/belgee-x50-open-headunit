package com.andrerinas.openheadunit.automation

import com.andrerinas.openheadunit.contract.HeadUnitCommand
import org.junit.Assert.assertEquals
import org.junit.Test
import org.w3c.dom.Element
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory

class UsbProjectionManifestTest {
    @Test fun exposesOnlyProjectionAndCarHomeCommands() {
        val doc = DocumentBuilderFactory.newInstance().newDocumentBuilder()
            .parse(File("src/main/AndroidManifest.xml"))
        fun names(parent: Element, tag: String): List<String> {
            val nodes = parent.getElementsByTagName(tag)
            return (0 until nodes.length).map { (nodes.item(it) as Element).getAttribute("android:name") }
        }
        assertEquals(listOf(".aap.AapProjectionActivity"), names(doc.documentElement, "activity"))
        assertEquals(emptyList<String>(), names(doc.documentElement, "activity-alias"))
        val receivers = doc.getElementsByTagName("receiver")
        val automation = (0 until receivers.length).map { receivers.item(it) as Element }
            .single { it.getAttribute("android:name") == ".automation.AutomationReceiver" }
        assertEquals(setOf(HeadUnitCommand.ACTION_QUERY_STATE, HeadUnitCommand.ACTION_RAISE_PROJECTION),
            names(automation, "action").toSet())
    }
}
