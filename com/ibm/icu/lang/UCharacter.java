package com.ibm.icu.lang;

// Декомпилировано с демаппингом из: com/ibm/icu/lang/UCharacter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UCharacter implements com.ibm.icu.lang.UCharacterEnums$ECharacterCategory, com.ibm.icu.lang.UCharacterEnums$ECharacterDirection {

    // ========== ПОЛЯ ==========
    public static final int MIN_VALUE = 0;
    public static final int MAX_VALUE = 1114111;
    public static final int SUPPLEMENTARY_MIN_VALUE = 65536;
    public static final int REPLACEMENT_CHAR = 65533;
    public static final double NO_NUMERIC_VALUE = -1.23456789E8;
    public static final int MIN_RADIX = 2;
    public static final int MAX_RADIX = 36;
    public static final int TITLECASE_NO_LOWERCASE = 256;
    public static final int TITLECASE_NO_BREAK_ADJUSTMENT = 512;
    public static final int FOLD_CASE_DEFAULT = 0;
    public static final int FOLD_CASE_EXCLUDE_SPECIAL_I = 1;
    public static final char MIN_HIGH_SURROGATE = 55296;
    public static final char MAX_HIGH_SURROGATE = 56319;
    public static final char MIN_LOW_SURROGATE = 56320;
    public static final char MAX_LOW_SURROGATE = 57343;
    public static final char MIN_SURROGATE = 55296;
    public static final char MAX_SURROGATE = 57343;
    public static final int MIN_SUPPLEMENTARY_CODE_POINT = 65536;
    public static final int MAX_CODE_POINT = 1114111;
    public static final int MIN_CODE_POINT = 0;
    private static final int LAST_CHAR_MASK_ = 65535;
    private static final int NO_BREAK_SPACE_ = 160;
    private static final int FIGURE_SPACE_ = 8199;
    private static final int NARROW_NO_BREAK_SPACE_ = 8239;
    private static final int IDEOGRAPHIC_NUMBER_ZERO_ = 12295;
    private static final int CJK_IDEOGRAPH_FIRST_ = 19968;
    private static final int CJK_IDEOGRAPH_SECOND_ = 20108;
    private static final int CJK_IDEOGRAPH_THIRD_ = 19977;
    private static final int CJK_IDEOGRAPH_FOURTH_ = 22235;
    private static final int CJK_IDEOGRAPH_FIFTH_ = 20116;
    private static final int CJK_IDEOGRAPH_SIXTH_ = 20845;
    private static final int CJK_IDEOGRAPH_SEVENTH_ = 19971;
    private static final int CJK_IDEOGRAPH_EIGHTH_ = 20843;
    private static final int CJK_IDEOGRAPH_NINETH_ = 20061;
    private static final int APPLICATION_PROGRAM_COMMAND_ = 159;
    private static final int UNIT_SEPARATOR_ = 31;
    private static final int DELETE_ = 127;
    private static final int CJK_IDEOGRAPH_COMPLEX_ZERO_ = 38646;
    private static final int CJK_IDEOGRAPH_COMPLEX_ONE_ = 22777;
    private static final int CJK_IDEOGRAPH_COMPLEX_TWO_ = 36019;
    private static final int CJK_IDEOGRAPH_COMPLEX_THREE_ = 21443;
    private static final int CJK_IDEOGRAPH_COMPLEX_FOUR_ = 32902;
    private static final int CJK_IDEOGRAPH_COMPLEX_FIVE_ = 20237;
    private static final int CJK_IDEOGRAPH_COMPLEX_SIX_ = 38520;
    private static final int CJK_IDEOGRAPH_COMPLEX_SEVEN_ = 26578;
    private static final int CJK_IDEOGRAPH_COMPLEX_EIGHT_ = 25420;
    private static final int CJK_IDEOGRAPH_COMPLEX_NINE_ = 29590;
    private static final int CJK_IDEOGRAPH_TEN_ = 21313;
    private static final int CJK_IDEOGRAPH_COMPLEX_TEN_ = 25342;
    private static final int CJK_IDEOGRAPH_HUNDRED_ = 30334;
    private static final int CJK_IDEOGRAPH_COMPLEX_HUNDRED_ = 20336;
    private static final int CJK_IDEOGRAPH_THOUSAND_ = 21315;
    private static final int CJK_IDEOGRAPH_COMPLEX_THOUSAND_ = 20191;
    private static final int CJK_IDEOGRAPH_TEN_THOUSAND_ = 33356;
    private static final int CJK_IDEOGRAPH_HUNDRED_MILLION_ = 20740;

    // ========== МЕТОДЫ ==========

    public static int digit(int arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.lang.UCharacter.digit, com.ibm.icu.impl.UCharacterProperty.getEuropeanDigit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int digit(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.digit
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getNumericValue(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getNumericValue
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static double getUnicodeNumericValue(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getUnicodeNumericValue
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static boolean isSpace(int arg0) {
        // Байткод инструкций: 25
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int getType(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getType
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isDefined(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isDigit(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isISOControl(int arg0) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isLetter(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isLetterOrDigit(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isJavaLetter(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.lang.UCharacter.isJavaIdentifierStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isJavaLetterOrDigit(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.lang.UCharacter.isJavaIdentifierPart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isJavaIdentifierStart(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Character.isJavaIdentifierStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isJavaIdentifierPart(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Character.isJavaIdentifierPart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isLowerCase(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isWhitespace(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isSpaceChar(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isTitleCase(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUnicodeIdentifierPart(int arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 4196222
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType, com.ibm.icu.lang.UCharacter.isIdentifierIgnorable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUnicodeIdentifierStart(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isIdentifierIgnorable(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.lang.UCharacter.isISOControl, com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUpperCase(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int toLowerCase(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UCaseProps.tolower
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String toString(int arg0) {
        // Байткод инструкций: 23
        // Числовые константы: 1114111, 65536
        // Вызовы методов: java.lang.String.valueOf, java.lang.Character.toChars, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int toTitleCase(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UCaseProps.totitle
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int toUpperCase(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UCaseProps.toupper
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isSupplementary(int arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 65536, 1114111
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isBMP(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 65535
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isPrintable(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isBaseForm(int arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int getDirection(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UBiDiProps.getClass
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isMirrored(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UBiDiProps.isMirrored
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int getMirror(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UBiDiProps.getMirror
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getBidiPairedBracket(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UBiDiProps.getPairedBracket
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getCombiningClass(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.Normalizer2.getNFDInstance, com.ibm.icu.text.Normalizer2.getCombiningClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isLegal(int arg0) {
        // Байткод инструкций: 32
        // Числовые константы: 55296, 57343, 1114111
        // Вызовы методов: com.ibm.icu.impl.UCharacterUtility.isNonCharacter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isLegal(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.length, java.lang.String.codePointAt, com.ibm.icu.lang.UCharacter.isLegal, java.lang.Character.charCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.ibm.icu.util.VersionInfo getUnicodeVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE, com.ibm.icu.impl.UCharacterProperty.m_unicodeVersion_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getName(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getName
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getName(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.lang.UCharacter.getName, java.lang.StringBuilder.<init>, java.lang.String.codePointAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getName1_0(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getExtendedName(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getName
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getNameAlias(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getName
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getISOComment(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getCharFromName(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getCharFromName
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getCharFromName1_0(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getCharFromExtendedName(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getCharFromName
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getCharFromNameAlias(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getCharFromName
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String getPropertyName(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UPropertyAliases.getPropertyName
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getPropertyEnum(java.lang.CharSequence arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Invalid name: "
        // Вызовы методов: com.ibm.icu.impl.UPropertyAliases.getPropertyEnum, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.IllegalIcuArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String getPropertyValueName(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getIntPropertyMinValue, com.ibm.icu.lang.UCharacter.getIntPropertyMaxValue, com.ibm.icu.impl.UPropertyAliases.getPropertyValueName
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getPropertyValueEnum(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Invalid name: "
        // Вызовы методов: com.ibm.icu.impl.UPropertyAliases.getPropertyValueEnum, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.IllegalIcuArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getPropertyValueEnumNoThrow(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UPropertyAliases.getPropertyValueEnumNoThrow
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getCodePoint(char arg0, char arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Illegal surrogate characters"
        // Вызовы методов: java.lang.Character.isSurrogatePair, java.lang.Character.toCodePoint, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getCodePoint(char arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "Illegal codepoint"
        // Вызовы методов: com.ibm.icu.lang.UCharacter.isLegal, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String toUpperCase(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getDefaultCaseLocale, com.ibm.icu.impl.CaseMapImpl.toUpper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toLowerCase(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getDefaultCaseLocale, com.ibm.icu.impl.CaseMapImpl.toLower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toTitleCase(java.lang.String arg0, com.ibm.icu.text.BreakIterator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Locale.getDefault, com.ibm.icu.lang.UCharacter.toTitleCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int getDefaultCaseLocale() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.Locale.getDefault, com.ibm.icu.impl.UCaseProps.getCaseLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getCaseLocale(java.util.Locale arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Locale.getDefault, com.ibm.icu.impl.UCaseProps.getCaseLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getCaseLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.impl.UCaseProps.getCaseLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String toUpperCase(java.util.Locale arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getCaseLocale, com.ibm.icu.impl.CaseMapImpl.toUpper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toUpperCase(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getCaseLocale, com.ibm.icu.impl.CaseMapImpl.toUpper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toLowerCase(java.util.Locale arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getCaseLocale, com.ibm.icu.impl.CaseMapImpl.toLower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toLowerCase(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getCaseLocale, com.ibm.icu.impl.CaseMapImpl.toLower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toTitleCase(java.util.Locale arg0, java.lang.String arg1, com.ibm.icu.text.BreakIterator arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.lang.UCharacter.toTitleCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toTitleCase(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, com.ibm.icu.text.BreakIterator arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.lang.UCharacter.toTitleCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toTitleCase(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, com.ibm.icu.text.BreakIterator arg2, int arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.impl.CaseMapImpl.getTitleBreakIterator, com.ibm.icu.text.BreakIterator.setText, com.ibm.icu.lang.UCharacter.getCaseLocale, com.ibm.icu.impl.CaseMapImpl.toTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toTitleCase(java.util.Locale arg0, java.lang.String arg1, com.ibm.icu.text.BreakIterator arg2, int arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Locale.getDefault, com.ibm.icu.impl.CaseMapImpl.getTitleBreakIterator, com.ibm.icu.text.BreakIterator.setText, com.ibm.icu.lang.UCharacter.getCaseLocale, com.ibm.icu.impl.CaseMapImpl.toTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int foldCase(int arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.lang.UCharacter.foldCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String foldCase(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.lang.UCharacter.foldCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int foldCase(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UCaseProps.fold
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final java.lang.String foldCase(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.CaseMapImpl.fold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getHanNumericValue(int arg0) {
        // Байткод инструкций: 50
        // Числовые константы: 100000000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.ibm.icu.util.RangeValueIterator getTypeIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.lang.UCharacter$UCharacterTypeIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ValueIterator getNameIterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.lang.UCharacterNameIterator.<init>
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ValueIterator getName1_0Iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.lang.UCharacter$DummyValueIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ValueIterator getExtendedNameIterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.lang.UCharacterNameIterator.<init>
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.VersionInfo getAge(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Codepoint out of bounds"
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.UCharacterProperty.getAge
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean hasBinaryProperty(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.hasBinaryProperty
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUAlphabetic(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.lang.UCharacter.hasBinaryProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isULowercase(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.lang.UCharacter.hasBinaryProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUUppercase(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.lang.UCharacter.hasBinaryProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUWhiteSpace(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.lang.UCharacter.hasBinaryProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int getIntPropertyValue(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getIntPropertyValue
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String getStringPropertyValue(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 101
        // Строковые константы: "Illegal Property Enum"
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getIntPropertyValue, com.ibm.icu.lang.UCharacter.getPropertyValueName, com.ibm.icu.lang.UCharacter.getUnicodeNumericValue, java.lang.String.valueOf, com.ibm.icu.lang.UCharacter.getAge и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getIntPropertyMinValue(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getIntPropertyMaxValue(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getIntPropertyMaxValue
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static char forDigit(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Character.forDigit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static final boolean isValidCodePoint(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 1114111
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isSupplementaryCodePoint(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Character.isSupplementaryCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isHighSurrogate(char arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Character.isHighSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isLowSurrogate(char arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Character.isLowSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isSurrogatePair(char arg0, char arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Character.isSurrogatePair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int charCount(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Character.charCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int toCodePoint(char arg0, char arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Character.toCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int codePointAt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.lang.UCharacter.isHighSurrogate, java.lang.CharSequence.length, com.ibm.icu.lang.UCharacter.isLowSurrogate, com.ibm.icu.lang.UCharacter.toCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int codePointAt(char[] arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.lang.UCharacter.isHighSurrogate, com.ibm.icu.lang.UCharacter.isLowSurrogate, com.ibm.icu.lang.UCharacter.toCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int codePointAt(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, com.ibm.icu.lang.UCharacter.isHighSurrogate, com.ibm.icu.lang.UCharacter.isLowSurrogate, com.ibm.icu.lang.UCharacter.toCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int codePointBefore(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.lang.UCharacter.isLowSurrogate, com.ibm.icu.lang.UCharacter.isHighSurrogate, com.ibm.icu.lang.UCharacter.toCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int codePointBefore(char[] arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.lang.UCharacter.isLowSurrogate, com.ibm.icu.lang.UCharacter.isHighSurrogate, com.ibm.icu.lang.UCharacter.toCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int codePointBefore(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, com.ibm.icu.lang.UCharacter.isLowSurrogate, com.ibm.icu.lang.UCharacter.isHighSurrogate, com.ibm.icu.lang.UCharacter.toCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int toChars(int arg0, char[] arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Character.toChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final char[] toChars(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Character.toChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte getDirectionality(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getDirection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int codePointCount(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 73
        // Строковые константы: "start (", ") or limit (", ") invalid or out of range 0, "
        // Числовые константы: 56320, 57343, 55296, 56319
        // Вызовы методов: java.lang.CharSequence.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int codePointCount(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 73
        // Строковые константы: "start (", ") or limit (", ") invalid or out of range 0, "
        // Числовые константы: 56320, 57343, 55296, 56319
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int offsetByCodePoints(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 113
        // Строковые константы: "index ( ", ") out of range 0, "
        // Числовые константы: 56320, 57343, 55296, 56319, 55296 и еще 3
        // Вызовы методов: java.lang.CharSequence.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int offsetByCodePoints(char[] arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 173
        // Строковые константы: "index ( ", ") out of range ", ", " и еще 7
        // Числовые константы: 56320, 57343, 55296, 56319, 55296 и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private UCharacter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
