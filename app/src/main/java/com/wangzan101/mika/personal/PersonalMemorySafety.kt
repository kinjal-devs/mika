package com.wangzan101.mika.personal

/**
 * ALVIS only stores ordinary preferences and project context in long-term memory.
 * Sensitive personal categories are deliberately excluded, even when explicitly requested.
 */
internal object PersonalMemorySafety {
    private val sensitive = Regex(
        """\\b(?:medical|health condition|diagnos(?:is|ed)|illness|disease|medication|prescription|therapy|mental health|religion|religious|caste|race|ethnic(?:ity)?|sexual orientation|sexuality|political affiliation|political party|immigration status|home address|street address|phone number|mobile number|date of birth|birthday|passport|national id|social security)\\b|医疗|病史|疾病|诊断|药物|处方|心理健康|宗教|种姓|种族|民族|性取向|政治立场|政党|移民身份|家庭住址|详细地址|电话号码|手机号|出生日期|生日|护照|身份证""",
        RegexOption.IGNORE_CASE,
    )

    fun isSensitive(text: String): Boolean = sensitive.containsMatchIn(text)
}
