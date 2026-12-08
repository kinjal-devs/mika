package com.wangzan101.mika.personal

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PersonalMemorySafetyTest {
    @Test fun allowsOrdinaryPreferencesAndProjectContext() {
        assertFalse(PersonalMemorySafety.isSensitive("I prefer concise answers"))
        assertFalse(PersonalMemorySafety.isSensitive("My project uses an ESP32-C6"))
    }

    @Test fun blocksSensitivePersonalCategories() {
        assertTrue(PersonalMemorySafety.isSensitive("I have a medical condition"))
        assertTrue(PersonalMemorySafety.isSensitive("My religion is Hinduism"))
        assertTrue(PersonalMemorySafety.isSensitive("My home address is ..."))
        assertTrue(PersonalMemorySafety.isSensitive("我的出生日期"))
    }
}
