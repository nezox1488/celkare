package com.ibm.icu.lang;

// Декомпилировано с демаппингом из: com/ibm/icu/lang/UScript.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UScript {

    // ========== ПОЛЯ ==========
    public static final int INVALID_CODE = -1;
    public static final int COMMON = 0;
    public static final int INHERITED = 1;
    public static final int ARABIC = 2;
    public static final int ARMENIAN = 3;
    public static final int BENGALI = 4;
    public static final int BOPOMOFO = 5;
    public static final int CHEROKEE = 6;
    public static final int COPTIC = 7;
    public static final int CYRILLIC = 8;
    public static final int DESERET = 9;
    public static final int DEVANAGARI = 10;
    public static final int ETHIOPIC = 11;
    public static final int GEORGIAN = 12;
    public static final int GOTHIC = 13;
    public static final int GREEK = 14;
    public static final int GUJARATI = 15;
    public static final int GURMUKHI = 16;
    public static final int HAN = 17;
    public static final int HANGUL = 18;
    public static final int HEBREW = 19;
    public static final int HIRAGANA = 20;
    public static final int KANNADA = 21;
    public static final int KATAKANA = 22;
    public static final int KHMER = 23;
    public static final int LAO = 24;
    public static final int LATIN = 25;
    public static final int MALAYALAM = 26;
    public static final int MONGOLIAN = 27;
    public static final int MYANMAR = 28;
    public static final int OGHAM = 29;
    public static final int OLD_ITALIC = 30;
    public static final int ORIYA = 31;
    public static final int RUNIC = 32;
    public static final int SINHALA = 33;
    public static final int SYRIAC = 34;
    public static final int TAMIL = 35;
    public static final int TELUGU = 36;
    public static final int THAANA = 37;
    public static final int THAI = 38;
    public static final int TIBETAN = 39;
    public static final int CANADIAN_ABORIGINAL = 40;
    public static final int UCAS = 40;
    public static final int YI = 41;
    public static final int TAGALOG = 42;
    public static final int HANUNOO = 43;
    public static final int BUHID = 44;
    public static final int TAGBANWA = 45;
    public static final int BRAILLE = 46;
    public static final int CYPRIOT = 47;
    public static final int LIMBU = 48;
    public static final int LINEAR_B = 49;
    public static final int OSMANYA = 50;
    public static final int SHAVIAN = 51;
    public static final int TAI_LE = 52;
    public static final int UGARITIC = 53;
    public static final int KATAKANA_OR_HIRAGANA = 54;
    public static final int BUGINESE = 55;
    public static final int GLAGOLITIC = 56;
    public static final int KHAROSHTHI = 57;
    public static final int SYLOTI_NAGRI = 58;
    public static final int NEW_TAI_LUE = 59;
    public static final int TIFINAGH = 60;
    public static final int OLD_PERSIAN = 61;
    public static final int BALINESE = 62;
    public static final int BATAK = 63;
    public static final int BLISSYMBOLS = 64;
    public static final int BRAHMI = 65;
    public static final int CHAM = 66;
    public static final int CIRTH = 67;
    public static final int OLD_CHURCH_SLAVONIC_CYRILLIC = 68;
    public static final int DEMOTIC_EGYPTIAN = 69;
    public static final int HIERATIC_EGYPTIAN = 70;
    public static final int EGYPTIAN_HIEROGLYPHS = 71;
    public static final int KHUTSURI = 72;
    public static final int SIMPLIFIED_HAN = 73;
    public static final int TRADITIONAL_HAN = 74;
    public static final int PAHAWH_HMONG = 75;
    public static final int OLD_HUNGARIAN = 76;
    public static final int HARAPPAN_INDUS = 77;
    public static final int JAVANESE = 78;
    public static final int KAYAH_LI = 79;
    public static final int LATIN_FRAKTUR = 80;
    public static final int LATIN_GAELIC = 81;
    public static final int LEPCHA = 82;
    public static final int LINEAR_A = 83;
    public static final int MANDAIC = 84;
    public static final int MANDAEAN = 84;
    public static final int MAYAN_HIEROGLYPHS = 85;
    public static final int MEROITIC_HIEROGLYPHS = 86;
    public static final int MEROITIC = 86;
    public static final int NKO = 87;
    public static final int ORKHON = 88;
    public static final int OLD_PERMIC = 89;
    public static final int PHAGS_PA = 90;
    public static final int PHOENICIAN = 91;
    public static final int MIAO = 92;
    public static final int PHONETIC_POLLARD = 92;
    public static final int RONGORONGO = 93;
    public static final int SARATI = 94;
    public static final int ESTRANGELO_SYRIAC = 95;
    public static final int WESTERN_SYRIAC = 96;
    public static final int EASTERN_SYRIAC = 97;
    public static final int TENGWAR = 98;
    public static final int VAI = 99;
    public static final int VISIBLE_SPEECH = 100;
    public static final int CUNEIFORM = 101;
    public static final int UNWRITTEN_LANGUAGES = 102;
    public static final int UNKNOWN = 103;
    public static final int CARIAN = 104;
    public static final int JAPANESE = 105;
    public static final int LANNA = 106;
    public static final int LYCIAN = 107;
    public static final int LYDIAN = 108;
    public static final int OL_CHIKI = 109;
    public static final int REJANG = 110;
    public static final int SAURASHTRA = 111;
    public static final int SIGN_WRITING = 112;
    public static final int SUNDANESE = 113;
    public static final int MOON = 114;
    public static final int MEITEI_MAYEK = 115;
    public static final int IMPERIAL_ARAMAIC = 116;
    public static final int AVESTAN = 117;
    public static final int CHAKMA = 118;
    public static final int KOREAN = 119;
    public static final int KAITHI = 120;
    public static final int MANICHAEAN = 121;
    public static final int INSCRIPTIONAL_PAHLAVI = 122;
    public static final int PSALTER_PAHLAVI = 123;
    public static final int BOOK_PAHLAVI = 124;
    public static final int INSCRIPTIONAL_PARTHIAN = 125;
    public static final int SAMARITAN = 126;
    public static final int TAI_VIET = 127;
    public static final int MATHEMATICAL_NOTATION = 128;
    public static final int SYMBOLS = 129;
    public static final int BAMUM = 130;
    public static final int LISU = 131;
    public static final int NAKHI_GEBA = 132;
    public static final int OLD_SOUTH_ARABIAN = 133;
    public static final int BASSA_VAH = 134;
    public static final int DUPLOYAN = 135;
    public static final int DUPLOYAN_SHORTAND = 135;
    public static final int ELBASAN = 136;
    public static final int GRANTHA = 137;
    public static final int KPELLE = 138;
    public static final int LOMA = 139;
    public static final int MENDE = 140;
    public static final int MEROITIC_CURSIVE = 141;
    public static final int OLD_NORTH_ARABIAN = 142;
    public static final int NABATAEAN = 143;
    public static final int PALMYRENE = 144;
    public static final int KHUDAWADI = 145;
    public static final int SINDHI = 145;
    public static final int WARANG_CITI = 146;
    public static final int AFAKA = 147;
    public static final int JURCHEN = 148;
    public static final int MRO = 149;
    public static final int NUSHU = 150;
    public static final int SHARADA = 151;
    public static final int SORA_SOMPENG = 152;
    public static final int TAKRI = 153;
    public static final int TANGUT = 154;
    public static final int WOLEAI = 155;
    public static final int ANATOLIAN_HIEROGLYPHS = 156;
    public static final int KHOJKI = 157;
    public static final int TIRHUTA = 158;
    public static final int CAUCASIAN_ALBANIAN = 159;
    public static final int MAHAJANI = 160;
    public static final int AHOM = 161;
    public static final int HATRAN = 162;
    public static final int MODI = 163;
    public static final int MULTANI = 164;
    public static final int PAU_CIN_HAU = 165;
    public static final int SIDDHAM = 166;
    public static final int ADLAM = 167;
    public static final int BHAIKSUKI = 168;
    public static final int MARCHEN = 169;
    public static final int NEWA = 170;
    public static final int OSAGE = 171;
    public static final int HAN_WITH_BOPOMOFO = 172;
    public static final int JAMO = 173;
    public static final int SYMBOLS_EMOJI = 174;
    public static final int MASARAM_GONDI = 175;
    public static final int SOYOMBO = 176;
    public static final int ZANABAZAR_SQUARE = 177;
    public static final int DOGRA = 178;
    public static final int GUNJALA_GONDI = 179;
    public static final int MAKASAR = 180;
    public static final int MEDEFAIDRIN = 181;
    public static final int HANIFI_ROHINGYA = 182;
    public static final int SOGDIAN = 183;
    public static final int OLD_SOGDIAN = 184;
    public static final int ELYMAIC = 185;
    public static final int NYIAKENG_PUACHUE_HMONG = 186;
    public static final int NANDINAGARI = 187;
    public static final int WANCHO = 188;
    public static final int CHORASMIAN = 189;
    public static final int DIVES_AKURU = 190;
    public static final int KHITAN_SMALL_SCRIPT = 191;
    public static final int YEZIDI = 192;
    public static final int CODE_LIMIT = 193;
    private static final com.ibm.icu.lang.UScript$ScriptUsage[] usageValues;

    // ========== МЕТОДЫ ==========

    private static int[] getCodesFromLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 91
        // Строковые константы: "ja", "ko", "zh" и еще 1
        // Вызовы методов: com.ibm.icu.util.ULocale.getLanguage, java.lang.String.equals, com.ibm.icu.util.ULocale.getScript, java.lang.String.length, com.ibm.icu.lang.UScript.getCodeFromName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int[] findCodeFromLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.lang.UScript.getCodesFromLocale, com.ibm.icu.util.ULocale.addLikelySubtags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final int[] getCode(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.lang.UScript.findCodeFromLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final int[] getCode(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.lang.UScript.findCodeFromLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final int[] getCode(java.lang.String arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.String.indexOf, com.ibm.icu.lang.UCharacter.getPropertyValueEnumNoThrow, com.ibm.icu.util.ULocale.<init>, com.ibm.icu.lang.UScript.findCodeFromLocale и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final int getCodeFromName(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getPropertyValueEnumNoThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int getScript(int arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 1114111, 15728895, 4194304, 8388608, 12582912
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getAdditional, com.ibm.icu.impl.UCharacterProperty.mergeScriptCodeOrIndex, java.lang.Integer.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE, com.ibm.icu.impl.UCharacterProperty.m_scriptExtensions_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final boolean hasScript(int arg0, int arg1) {
        // Байткод инструкций: 65
        // Числовые константы: 15728895, 4194304, 12582912
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getAdditional, com.ibm.icu.impl.UCharacterProperty.mergeScriptCodeOrIndex и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE, com.ibm.icu.impl.UCharacterProperty.m_scriptExtensions_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final int getScriptExtensions(int arg0, java.util.BitSet arg1) {
        // Байткод инструкций: 56
        // Числовые константы: 15728895, 4194304, 12582912, 32768
        // Вызовы методов: java.util.BitSet.clear, com.ibm.icu.impl.UCharacterProperty.getAdditional, com.ibm.icu.impl.UCharacterProperty.mergeScriptCodeOrIndex, java.util.BitSet.set и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE, com.ibm.icu.impl.UCharacterProperty.m_scriptExtensions_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final java.lang.String getName(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getPropertyValueName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String getShortName(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getPropertyValueName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String getSampleString(int arg0) {
        // Байткод инструкций: 17
        // Строковые константы: ""
        // Числовые константы: 2097151
        // Вызовы методов: com.ibm.icu.lang.UScript$ScriptMetadata.access$000, java.lang.StringBuilder.<init>, java.lang.StringBuilder.appendCodePoint, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.lang.UScript$ScriptUsage getUsage(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.lang.UScript$ScriptMetadata.access$000
        // Доступ к полям: com.ibm.icu.lang.UScript.usageValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final boolean isRightToLeft(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 16777216
        // Вызовы методов: com.ibm.icu.lang.UScript$ScriptMetadata.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean breaksBetweenLetters(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 33554432
        // Вызовы методов: com.ibm.icu.lang.UScript$ScriptMetadata.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isCased(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 67108864
        // Вызовы методов: com.ibm.icu.lang.UScript$ScriptMetadata.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private UScript() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
