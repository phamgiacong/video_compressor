package com.cenzstudio.baseproject.ui.language

import androidx.compose.runtime.Immutable
import com.cenzstudio.baseproject.constant.AF
import com.cenzstudio.baseproject.constant.AR
import com.cenzstudio.baseproject.constant.DE
import com.cenzstudio.baseproject.constant.EN
import com.cenzstudio.baseproject.constant.EN_REGION
import com.cenzstudio.baseproject.constant.ES
import com.cenzstudio.baseproject.constant.FR
import com.cenzstudio.baseproject.constant.HA
import com.cenzstudio.baseproject.constant.HA_REGION
import com.cenzstudio.baseproject.constant.HI
import com.cenzstudio.baseproject.constant.HI_REGION
import com.cenzstudio.baseproject.constant.IN
import com.cenzstudio.baseproject.constant.IN_REGION
import com.cenzstudio.baseproject.constant.IT
import com.cenzstudio.baseproject.constant.KK
import com.cenzstudio.baseproject.constant.KK_REGION
import com.cenzstudio.baseproject.constant.KO
import com.cenzstudio.baseproject.constant.KO_REGION
import com.cenzstudio.baseproject.constant.PT
import com.cenzstudio.baseproject.constant.RU
import com.cenzstudio.baseproject.constant.TH
import com.cenzstudio.baseproject.constant.TR
import com.cenzstudio.baseproject.constant.VI
import com.cenzstudio.baseproject.constant.VI_REGION
import com.cenzstudio.baseproject.constant.ZH

@Immutable
data class Language(
    val code: String,
    val country: String,
    val displayName: String,
)

object SupportedLanguages {
    val all: List<Language> = listOf(
        Language(EN, EN_REGION, "English"),
        Language(HI, HI_REGION, "हिन्दी"),
        Language(ES, ES, "Español"),
        Language(PT, PT, "Português"),
        Language(DE, DE, "Deutsch"),
        Language(AR, AR, "العربية"),
        Language(VI, VI_REGION, "Tiếng Việt"),
        Language(FR, FR, "Français"),
        Language(HA, HA_REGION, "Hausa"),
        Language(AF, AF, "Afrikaans"),
        Language(ZH, ZH, "中文"),
        Language(TH, TH, "ไทย"),
        Language(KO, KO_REGION, "한국어"),
        Language(RU, RU, "Русский"),
        Language(IT, IT, "Italiano"),
        Language(IN, IN_REGION, "Bahasa Indonesia"),
        Language(TR, TR, "Türkçe"),
        Language(KK, KK_REGION, "Қазақша"),
    )
}
