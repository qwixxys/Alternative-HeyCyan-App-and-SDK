package com.fersaiyan.cyanbridge.shared.devices

import kotlin.test.Test
import kotlin.test.assertEquals

/** HeyCyan glasses that advertise a model name instead of "HeyCyan" (shared classifier, Android and iOS). */
class HeyCyanModelNameTest {
    @Test
    fun modelNamesFromTheFieldAreHeyCyan() {
        listOf(
            "H03_A4FF",
            "H03_1234",
            "M02S_CA12",
            "M02_1234",
            "M02_3300",
            "A02S_1234",
            "A02S_1F3B",
            "CY 01_1234",
            "CY 01_84CA",
        ).forEach { name ->
            assertEquals(DeviceClass.HEY_CYAN, BleDeviceClassifier.guessDeviceClass(name), name)
        }
    }

    @Test
    fun lookalikeNamesStayUnknown() {
        listOf("XM02S_1234", "M023_1234", "CY01 speaker", "Meta Quest 3").forEach { name ->
            assertEquals(DeviceClass.UNKNOWN, BleDeviceClassifier.guessDeviceClass(name), name)
        }
    }
}
